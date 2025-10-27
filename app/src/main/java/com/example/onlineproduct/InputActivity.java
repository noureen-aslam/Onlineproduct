package com.example.onlineproduct;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class InputActivity extends AppCompatActivity {

    AutoCompleteTextView autoProduct;
    EditText editQuantity, editAddress, editEmail, editPhone;
    RadioGroup radioGroupPayment;
    Button btnSubmit;
    String[] products = {"Laptop", "Smartphone", "Headphones", "Keyboard", "Mouse", "Tablet"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_input);

        autoProduct = findViewById(R.id.autoProduct);
        editQuantity = findViewById(R.id.editQuantity);
        editAddress = findViewById(R.id.editAddress);
        editEmail = findViewById(R.id.editEmail);
        editPhone = findViewById(R.id.editPhone);
        radioGroupPayment = findViewById(R.id.radioGroupPayment);
        btnSubmit = findViewById(R.id.btnSubmit);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_dropdown_item_1line, products);
        autoProduct.setAdapter(adapter);

        btnSubmit.setOnClickListener(v -> submitOrder());
    }

    private void submitOrder() {
        String product = autoProduct.getText().toString().trim();
        String quantity = editQuantity.getText().toString().trim();
        String address = editAddress.getText().toString().trim();
        String email = editEmail.getText().toString().trim();
        String phone = editPhone.getText().toString().trim();
        int selectedId = radioGroupPayment.getCheckedRadioButtonId();

        if (product.isEmpty() || quantity.isEmpty() || address.isEmpty() ||
                email.isEmpty() || phone.isEmpty() || selectedId == -1) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        RadioButton selectedRadio = findViewById(selectedId);
        String paymentMode = selectedRadio.getText().toString();

        Intent intent = new Intent(InputActivity.this, ResultActivity.class);
        intent.putExtra("product", product);
        intent.putExtra("quantity", quantity);
        intent.putExtra("address", address);
        intent.putExtra("email", email);
        intent.putExtra("phone", phone);
        intent.putExtra("payment", paymentMode);
        startActivity(intent);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
    }
}
