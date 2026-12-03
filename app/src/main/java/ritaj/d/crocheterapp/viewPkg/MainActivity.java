package ritaj.d.crocheterapp.viewPkg;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import ritaj.d.crocheterapp.R;
import ritaj.d.crocheterapp.model.AppDataBase;
import ritaj.d.crocheterapp.model.mySubjectTable.MySubject;
import ritaj.d.crocheterapp.model.mySubjectTable.MySubjectQuery;

public class MainActivity extends AppCompatActivity {
    private Button btnAddTaskScreen;
    private Button btnRegisterScreen;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        AppDataBase db=AppDataBase.getDB(getApplicationContext());
        MySubjectQuery subjectQuery= db.getMySubjectQuery();
        MySubject s1=new MySubject();
        s1.setTitle("Math");
        MySubject s2=new MySubject();
        s2.title="Computers";
        subjectQuery.insert(s1);
        subjectQuery.insert(s2);


        setContentView(R.layout.activity_main);
        btnAddTaskScreen=findViewById(R.id.btnAddTaskScreen);
        btnAddTaskScreen.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View view){
                Intent i=new Intent(MainActivity.this, AddTaskActivity1.class);
                startActivity(i);
            }
        });
        btnRegisterScreen=findViewById(R.id.btnRegisterScreen);
        btnRegisterScreen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(MainActivity.this, RegisterActivity.class);
                startActivity(i);
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public boolean onCreateOptionsMenu(Menu menu){
        getMenuInflater().inflate(R.menu.main_menu,menu);
        return true;
    }

    //معالجة حدث اختيار عنصر من القائمة
    @Override
    public boolean onOptionsItemSelected( MenuItem item) {
        if (item.getItemId() == R.id.itmSettings) {
            Toast.makeText(this, " Settings", Toast.LENGTH_SHORT).show();
            Intent i = new Intent(MainActivity.this, Settings.class);
            startActivity(i);
        }

        if(item.getItemId()==R.id.itmSignOut) {

                Toast.makeText(this, "Sign out", Toast.LENGTH_SHORT).show();
            Intent i = new Intent(MainActivity.this, SignOut.class);
            startActivity(i);
            }

            if (item.getItemId() == R.id.itmHistory) {
                Toast.makeText(this, "History", Toast.LENGTH_SHORT).show();
                Intent i = new Intent(MainActivity.this, History.class);
                startActivity(i);
            }
            return true;


           }
    public void showYesNoDialog() {

        AlertDialog.Builder builder = new AlertDialog.Builder(this);

        builder.setTitle("Log out");
        builder.setMessage("Are you sure?");

        builder.setPositiveButton("Yes", (dialog, which) -> {
            // تسجيل الخروج
            finish();
        });

        builder.setNegativeButton("No", (dialog, which) -> {
            // إغلاق مربع الحوار فقط
            dialog.dismiss();
        });

        AlertDialog dialog = builder.create();
        dialog.show();
    }

    {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);

        builder.setTitle("Log out");
        builder.setMessage("Are you sure?");

        builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {

                Toast.makeText(MainActivity.this,
                        "Signing out",
                        Toast.LENGTH_SHORT).show();

                finish();
            }
        });

        AlertDialog dialog = builder.create();
        dialog.show();
    }

    {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);

        builder.setTitle("Log out");
        builder.setMessage("Are you sure?");

        // زر Yes
        builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {

                Toast.makeText(MainActivity.this,
                        "Signing out", Toast.LENGTH_SHORT).show();

                finish();
            }
        });

        // زر No
        builder.setNegativeButton("No", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {

                Toast.makeText(MainActivity.this,
                        "Signing out", Toast.LENGTH_SHORT).show();
            }
        });

        AlertDialog dialog = builder.create();
        dialog.show();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        // عرض الصفحة الرئيسية صفحة افتراضية عند بدء التطبيق لأول مرة
        if (savedInstanceState == null) {
            replaceFragment(new HomeFragment());
        }
        bottomNav.setOnItemSelectedListener(item -> { // معالج الحدث عند اختيار عنصر من عناصر الشريط السفلي
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                replaceFragment(new HomeFragment());
                return true;
            } else if (itemId == R.id.nav_dashboard) {
                replaceFragment(new DashboardFragment());
                return true;
            } else if (itemId == R.id.nav_settings) {
                replaceFragment(new SettingsFragment());
                return true;
            }
            return false;
        });
    }

    // دالة مساعدة لتبديل محتوى الـ FrameLayout
    private void replaceFragment(Fragment fragment) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }

        //spnr1 تعريف صفة للكائن المرئي
        // spnr1 تعريف صفة للكائن المرئي
        private Spinner spnrOperations;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        // spnr2 وضع مؤشر الصفة على الكائن المرئي الموجود بواجهة المستعمل
        spnrOperations = findViewById(R.id.spnrOperations);
        // spnr3 بناء الوسيط وتحديد واجهة تنسيق لمعطى واحد
        ArrayAdapter<String> adapter = new ArrayAdapter<>(getApplicationContext(),
                android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        // spnr4 data source مصدر معطيات (ممكن ان يكون قائمة من قاعدة بيانات مثلا)
        String[] ar = {"قسمة", "ضرب", "طرح", "جمع"};
        // spnr5 تحديد المعطيات للوسيط
        adapter.addAll(ar);
        // spnr6 ربط الكائن المرئي بالوسيط
        spnrOperations.setAdapter(adapter);

        // معالج الحدث عند اختيار عنصر من القائمة
        spnrOperations.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selected = parent.getItemAtPosition(position).toString();
                Toast.makeText(MainActivity.this, "تم اختيار: " + selected, Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }


