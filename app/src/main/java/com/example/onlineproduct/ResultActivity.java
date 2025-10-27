package com.example.onlineproduct;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        TextView textSummary = findViewById(R.id.textSummary);
        TextView textTracking = findViewById(R.id.textTracking);
        Button btnBack = findViewById(R.id.btnBack);

        String product = getIntent().getStringExtra("product");
        String quantity = getIntent().getStringExtra("quantity");
        String address = getIntent().getStringExtra("address");
        String email = getIntent().getStringExtra("email");
        String phone = getIntent().getStringExtra("phone");
        String payment = getIntent().getStringExtra("payment");

        textSummary.setText("✅ Thank you for your order!\n\nProduct: " + product +
                "\nQuantity: " + quantity + "\nPayment: " + payment +
                "\n📍 Delivery to: " + address +
                "\n📧 " + email + "\n📞 " + phone);

        btnBack.setOnClickListener(v -> finish());
    }
}
