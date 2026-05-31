package com.izzahiskandar.goldzakatcalculator;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etWeight, etPrice;
    RadioButton rbKeep, rbWear;
    Button btnCalculate;
    TextView tvTotalValue, tvZakatValue, tvZakat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect Views
        etWeight = findViewById(R.id.etWeight);
        etPrice = findViewById(R.id.etPrice);

        rbKeep = findViewById(R.id.rbKeep);
        rbWear = findViewById(R.id.rbWear);

        btnCalculate = findViewById(R.id.btnCalculate);

        tvTotalValue = findViewById(R.id.tvTotalValue);
        tvZakatValue = findViewById(R.id.tvZakatValue);
        tvZakat = findViewById(R.id.tvZakat);

        // Calculate Button
        btnCalculate.setOnClickListener(v -> {

            // Validation
            if (etWeight.getText().toString().trim().isEmpty()) {
                etWeight.setError("Please enter gold weight");
                return;
            }

            if (etPrice.getText().toString().trim().isEmpty()) {
                etPrice.setError("Please enter gold value per gram");
                return;
            }

            double weight = Double.parseDouble(
                    etWeight.getText().toString());

            double price = Double.parseDouble(
                    etPrice.getText().toString());

            int nisab;

            if (rbKeep.isChecked()) {
                nisab = 85;
            } else {
                nisab = 200;
            }

            double totalValue = weight * price;

            double zakatWeight = weight - nisab;

            if (zakatWeight < 0) {
                zakatWeight = 0;
            }

            double zakatValue = zakatWeight * price;

            double zakat = zakatValue * 0.025;

            tvTotalValue.setText(
                    "Total Gold Value = RM " +
                            String.format("%,.2f", totalValue));

            tvZakatValue.setText(
                    "Zakatable Value = RM " +
                            String.format("%,.2f", zakatValue));

            tvZakat.setText(
                    "Total Zakat = RM " +
                            String.format("%,.2f", zakat));
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        getMenuInflater().inflate(
                R.menu.menu_main,
                menu);

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.menu_about) {

            Intent intent = new Intent(
                    MainActivity.this,
                    AboutActivity.class);

            startActivity(intent);

            return true;
        }

        if (id == R.id.menu_share) {

            Intent shareIntent =
                    new Intent(Intent.ACTION_SEND);

            shareIntent.setType("text/plain");

            shareIntent.putExtra(
                    Intent.EXTRA_TEXT,
                    "Check out my Gold Zakat Calculator App:\n" +
                            "https://github.com/IzzahIskandar/gold-zakat-calculator.git");

            startActivity(
                    Intent.createChooser(
                            shareIntent,
                            "Share via"));

            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}