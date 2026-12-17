package ritaj.d.crocheterapp.repositories;

import android.app.Application;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.List;

import ritaj.d.crocheterapp.model.AppDataBase;
import ritaj.d.crocheterapp.model.MyTaskTable.MyTask;
import ritaj.d.crocheterapp.model.MyTaskTable.MyTaskQuery;
import ritaj.d.crocheterapp.model.MyUserTable.MyUser;
import ritaj.d.crocheterapp.model.MyUserTable.MyUserQuery;
public class UserRepository{
    /**
     * كائن Firebase Authentication المسؤول عن تسجيل الدخول وإنشاء الحسابات. */
    private final FirebaseAuth mAuth;
    /**
     * كائن Firebase Firestore المسؤول عن قراءة وكتابة بيانات المستخدمين في قاعدة البيانات السحابية.   */
    private final FirebaseFirestore db;
    /**
     * المُنشئ (Constructor) - يهيئ اتصالات Firebase.
     *
     * @param application كائن التطبيق (Application) - غير مستخدم حالياً لكن يُحفظ ليتوافق مع نمط المستودعات.
     */
    public UserRepository(Application application) {
        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();
    }
    /** تسجيل مستخدم جديد في التطبيق */
    public LiveData<MyUser> registerUser(MyUser user) {// insert(MyUser user) او
        // المرحلة 1: إنشاء كائن LiveData قابل للتعديل لإرسال النتيجة لاحقاً
        MutableLiveData<MyUser> userLiveData = new MutableLiveData<>();
        // المرحلة 3: إنشاء حساب في Firebase Authentication بالبريد وكلمة المرور
        mAuth.createUserWithEmailAndPassword(user.getEmail(), user.getPassw())
                .addOnCompleteListener(task -> { //هل تم التسجيل بنجاح
                    if (task.isSuccessful() && mAuth.getCurrentUser() != null) {
                        // المرحلة 4: استخراج UID الخاص بالمستخدم الجديد من Firebase Auth
                        FirebaseUser firebaseUser = mAuth.getCurrentUser();
                        String uid = firebaseUser.getUid();
                        user.setFirestoreUid(uid); // حفظ الـ UID داخل كائن المستخدم
                        // المرحلة 5: حفظ بيانات المستخدم كاملة في Firestore ضمن مجموعة "users"
                        // المستند يُنشأ بنفس الـ UID لضمان الربط بين Auth و Firestore
                        db.collection("users").document(uid).set(user)
                                .addOnSuccessListener(aVoid -> userLiveData.setValue(user)) // نجاح الحفظ
                                .addOnFailureListener(e -> userLiveData.setValue(null));     // فشل الحفظ
                    } else {
                        userLiveData.setValue(null);// فشل إنشاء الحساب في Authentication (بريد مكرر، كلمة مرور ضعيفة...)
                    }
                });
        // المرحلة 6: إرجاع LiveData فوراً - النتيجة ستصل لاحقاً عند اكتمال العمليات السحابية
        return userLiveData;
    }
    /** * تسجيل الدخول لمستخدم موجود*/
    public LiveData<MyUser> login(String email, String password) {
        // المرحلة 1: إنشاء كائن LiveData قابل للتعديل لإرسال النتيجة لاحقاً
        MutableLiveData<MyUser> userLiveData = new MutableLiveData<>();
        // المرحلة 3: محاولة تسجيل الدخول في Firebase Authentication
        mAuth.signInWithEmailAndPassword(email, password).addOnCompleteListener(task -> {
                    //هل تم الدخول بنجاح؟
                    if (task.isSuccessful() && mAuth.getCurrentUser() != null) {
                        // المرحلة 4: استخراج UID الخاص بالمستخدم الذي سجل دخوله بنجاح
                        String uid = mAuth.getCurrentUser().getUid();
                        // المرحلة 5: جلب بيانات المستخدم الكاملة من Firestore
                        // المستند يُقرأ من مجموعة "users" باستخدام الـ UID كمعرّف
                        db.collection("users").document(uid).get()
                                .addOnCompleteListener(firestoreTask -> {
                                    if (firestoreTask.isSuccessful() && firestoreTask.getResult() != null &&
                                            firestoreTask.getResult().exists()) {
                                        // المرحلة 6أ: المستند موجود - تحويله إلى كائن MyUser وإرساله
                                        MyUser fetchedUser = firestoreTask.getResult().toObject(MyUser.class);
                                        userLiveData.setValue(fetchedUser);//هذه النتيجة ستصل لجواب ال observe
                                    } else {
                                        // المرحلة 6ب: فشل الجلب أو المستند غير موجود - إرسال null
                                        userLiveData.setValue(null);//هذه النتيجة ستصل لجواب ال observe


                                    }
                                });
                        return userLiveData;
                    }
                    public FirebaseUser getCurrent () {
                        return mAuth.getCurrentUser();
                    }
                    public void logout () {
                        mAuth.signOut();
                    }
                }










/**
 * منشئ الكلاس (Constructor).
 * يقوم بتهيئة قاعدة البيانات واسترجاع كائن الـ DAO الخاص بالمهام.
 *
 * @param application سياق التطبيق (Application Context) المستخدم لإنشاء قاعدة البيانات.
 *
public UserRepository(Application application) {
    AppDataBase db = AppDataBase.getDB(application);
    userQuery = db.getMyUserQuery();
    allUsers = userQuery.getAll();
}
/**
 *LiveData جلب جميع المهام الموجودة في قاعدة البيانات كـ.
 *
 * @return قائمة بجميع المهام المحدثة تلقائياً.
 *
public LiveData<List<MyUser>> getAllTasks() {
    return allUsers;
}


/**
 * جلب المهام المرتبطة بمعرف مستخدم معين (User ID).
 *
 * @param keyId معرف المستخدم المراد جلب مهامه.
 * @return قائمة المهام الخاصة بالمستخدم المحدد.
 *
public LiveData<List<MyUser>> getTasksByUserId(long keyId) {
    return userQuery.getUsersByKeyId(keyId);

}
/**
 * جلب مهمة معينة بناءً على معرفها الفريد (Task ID).
 *
 * @param fullName معرف المهمة الفريد.
 * @return كائن المهمة المطلوب.
 *
public LiveData<MyUser> getUserById(String fullName) {
    return userQuery.getUsersByfullName(fullName);
}


/**
 * البحث عن المهام التي تتطابق عناوينها مع النص المدخل.
 *
 * @param email النص أو الكلمة المراد البحث عنها في العنوان.
 * @return قائمة المهام المطابقة.
 *
public LiveData<List<MyUser>> getTasksByTitle(String email) {
    return userQuery.getUsersByemail(email);
}


/**
 * البحث عن المهام التي تتطابق أوصافها مع النص المدخل.
 *
 * @param phone النص أو الكلمة المراد البحث عنها في الوصف.
 * @return قائمة المهام المطابقة.
 *
public LiveData<List<MyUser>> getTasksByDescription( String phone) {
    return userQuery.getUsersByphone(phone);
}


/**
 * جلب المهام المفلترة حسب مستوى الأولوية.
 *
 * @param passw مستوى الأولوية المطلوب.
 * @return قائمة المهام ذات الأولوية المحددة.
 *
public LiveData<List<MyUser>> getTasksByPriority(String passw) {
    return userQuery.getUserBypassw(passw);
}


/**
 * تحديث بيانات مهمة محددة (العنوان، الوصف، والأولوية) باستخدام معرف المهمة.
 *
 * @param
 */
/**
 * جلب المهام الخاصة بمستخدم معين والتي تتطابق مع عنوان معين.
 public void updateTask(MyTask myTask)
 {

 taskQuery.updateTask(myTask);
 }
 *

public LiveData<List<MyUser>> getTasksByUserIdAndTitle(long keyId, String fullname) {
    return userQuery.getUsersByKeyIdAndfullname(keyId, fullname);
}


/**
 * إدراج مهمة أو عدة مهمات جديدة في قاعدة البيانات.
 *
 * @param users المهام المراد إضافتها.
 *
public void insert(MyUser... users) {

    userQuery.insertAll(users);
}


/**
 * تحديث مهمة أو عدة مهمات في قاعدة البيانات.
 *
 * @param users المهام المراد تحديثها.
 *
public void update(MyUser... users) {

    userQuery.update(users);
}


/**
 * تحديث بيانات مهمة محددة (العنوان، الوصف، والأولوية) باستخدام معرف المهمة.
 *
 * @param keyId      معرف المهمة المراد تعديلها.
 * @param fullname       العنوان الجديد.
 * @param email الوصف الجديد.
 * @param phone    الأولوية الجديدة.
 * @param passw
 *
public void updateTask(long keyId, String fullname, String email, String phone, String passw) {
    userQuery.updateUser(keyId, fullname, email, phone, passw);
}


/**
 * حذف مهمة أو عدة مهمات من قاعدة البيانات.
 *
 * @param users المهام المراد حذفها.
 *
public void delete(MyUser... users) {
    userQuery.delete(users);
}


/**
 * حذف مهمة محددة باستخدام معرفها الفريد (Task ID).
 *
 * @param keyId معرف المهمة المراد حذفها.
 *
public void deleteTaskById(long keyId) {

    userQuery.deleteUserById(keyId);
}

}

*/