package com.example.zakatgoldcalc;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri; // <-- Make sure this is imported
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class MainActivity extends AppCompatActivity {

    // Declare UI elements
    Toolbar myToolbar;
    TextView tvOutput1, tvOutput2, tvOutput3;
    TextView tvLearnMore; // <-- 1. Declare the new TextView
    EditText etValue1, etValue2;
    RadioButton rbKeep, rbWear;
    RadioGroup radioGroup;
    Button btnCalc, btnReset;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // --- Toolbar Setup ---
        myToolbar = findViewById(R.id.my_toolbar);
        setSupportActionBar(myToolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(R.string.app_name);
        }

        // --- Initialize all views from the layout ---
        tvOutput1 = findViewById(R.id.tvOutput1);
        tvOutput2 = findViewById(R.id.tvOutput2);
        tvOutput3 = findViewById(R.id.tvOutput3);
        tvLearnMore = findViewById(R.id.tvWebsite); // <-- 2. Initialize the TextView
        etValue1 = findViewById(R.id.etValue1);
        etValue2 = findViewById(R.id.etValue2);
        btnCalc = findViewById(R.id.btnCalc);
        btnReset = findViewById(R.id.btnReset);
        rbKeep = findViewById(R.id.rbKeep);
        rbWear = findViewById(R.id.rbWear);
        radioGroup = findViewById(R.id.radioGroup);

        radioGroup.clearCheck();

        // --- 3. Set up the click listener for the link ---
        if (tvLearnMore != null) {
            tvLearnMore.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // This is the URL that will be opened
                    String url = "https://www.islamic-relief.org/zakat/zakat-on-gold-and-jewellery/";

                    // Create an Intent to open the URL in a web browser
                    Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                    startActivity(browserIntent);
                }
            });
        }


        // --- Set up button click listeners ---
        btnCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // ... (your existing calculation logic remains the same)
                String weightStr = etValue1.getText().toString();
                String priceStr = etValue2.getText().toString();

                if (weightStr.isEmpty() || priceStr.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please enter both gold weight and price", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (radioGroup.getCheckedRadioButtonId() == -1) {
                    Toast.makeText(MainActivity.this, "Please select the type of gold", Toast.LENGTH_SHORT).show();
                    return;
                }
                double value1 = Double.parseDouble(weightStr);
                double value2 = Double.parseDouble(priceStr);
                double output1, output2, output3;
                double nisab;
                if (rbKeep.isChecked()) {
                    nisab = 85;
                } else {
                    nisab = 200;
                }
                output1 = value1 * value2;
                double zakatableWeight = value1 - nisab;
                if (zakatableWeight < 0) {
                    zakatableWeight = 0;
                }
                output2 = zakatableWeight * value2;
                output3 = output2 * 0.025;
                tvOutput1.setText("RM " + String.format("%.2f", output1));
                tvOutput2.setText("RM " + String.format("%.2f", output2));
                tvOutput3.setText("RM " + String.format("%.2f", output3));
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // ... (your existing reset logic remains the same)
                etValue1.setText("");
                etValue2.setText("");
                tvOutput1.setText("RM 0.00");
                tvOutput2.setText("RM 0.00");
                tvOutput3.setText("RM 0.00");
                radioGroup.clearCheck();
                etValue1.requestFocus();
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        // ... (your existing menu logic remains the same)
        if (item.getItemId() == R.id.item_share) {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, "Calculate your gold zakat with this app: https://github.com/2023644436/ZakatGoldCalculate");
            shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Zakat Gold Calculator");
            startActivity(Intent.createChooser(shareIntent, "Share App"));
            return true;
        } else if (item.getItemId() == R.id.item_about) {
            Intent aboutIntent = new Intent(MainActivity.this, AboutActivity.class);
            startActivity(aboutIntent);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
