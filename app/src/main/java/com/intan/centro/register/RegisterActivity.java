package com.intan.centro.register;

import android.app.DatePickerDialog;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.intan.centro.R;
import java.util.Calendar;

public class RegisterActivity extends AppCompatActivity {

    EditText edtFullname, edtUsername, edtPassword, edtEmail, edtTanggalLahir, edtAlamat, edtNoHP;
    Spinner spinGender;
    Button btnSubmit;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register2);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Inisialisasi EditText
        edtFullname    = findViewById(R.id.edit_fullname);
        edtUsername    = findViewById(R.id.edit_username);
        edtEmail       = findViewById(R.id.edit_email);
        edtPassword    = findViewById(R.id.edit_password);
        edtTanggalLahir= findViewById(R.id.edit_TanggalLahir);
        edtAlamat      = findViewById(R.id.edit_Alamat);
        edtNoHP         = findViewById(R.id.edt_noHP);

        // Inisialisasi Spinner
        spinGender  = findViewById(R.id.spinner_Gender);

        // Inisialisasi Button
        btnSubmit   = findViewById(R.id.btn_Submit);

        // === DatePicker untuk Tanggal Lahir ===
        edtTanggalLahir.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    RegisterActivity.this,
                    (DatePicker view, int selectedYear, int selectedMonth, int selectedDay) -> {
                        String date = selectedDay + "/" + (selectedMonth + 1) + "/" + selectedYear;
                        edtTanggalLahir.setText(date);
                    },
                    year, month, day
            );
            datePickerDialog.show();
        });
        btnSubmit.setOnClickListener(this::onClick);
    }

    private void onClick(View v) {
        String fullname   = edtFullname.getText().toString();
        String username   = edtUsername.getText().toString();
        String email      = edtEmail.getText().toString();
        String password   = edtPassword.getText().toString();
        String tanggalLhr = edtTanggalLahir.getText().toString();
        String alamat     = edtAlamat.getText().toString();
        String gender     = spinGender.getSelectedItem().toString();
        String NoHP        = edtNoHP.getText().toString();

        Log.d("RegisterActivity",
                "Fullname: " + fullname +
                        ", Username: " + username +
                        ", Email: " + email +
                        ", Password: " + password +
                        ", Tanggal Lahir: " + tanggalLhr +
                        ", Alamat: " + alamat +
                        ", Gender: " + gender +
                        ", NoHP: " + NoHP);

        Toast.makeText(this,
                "NoHP: " + NoHP ,
                Toast.LENGTH_LONG).show();


    }
}
