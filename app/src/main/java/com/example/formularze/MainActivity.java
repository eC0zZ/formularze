package com.example.formularze;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    Spinner spinner;
    Spinner spinner2;

    SeekBar seekBar;
    TextView textView4;
    Button button;
    ArrayAdapter<String> arrayAdapterModel;

    RadioGroup radioGroup = findViewById(R.id.radioGroup);

    CheckBox checkBox;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        spinner = findViewById(R.id.spinner);
        spinner2 = findViewById(R.id.spinner2);
        ArrayList<String> modeleBMW = new ArrayList<>();

        modeleBMW.add("X3");
        modeleBMW.add("Seria 7");
        modeleBMW.add("Seria 3");
        ArrayList<String> modeleToyota = new ArrayList<>();
        modeleToyota.add("Yaris");
        modeleToyota.add("Trueno");
        modeleToyota.add("Avensis");
        ArrayList<String> modeleAudi = new ArrayList<>();
        modeleAudi.add("A3");
        modeleAudi.add("A4");
        modeleAudi.add("A5");
        ArrayList<String> [] modele = new ArrayList[3];
        modele[2] = modeleAudi;
        modele[1] = modeleToyota;
        modele[0] = modeleBMW;

        spinner.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                        // String wybranaMarka = adapterView.getSelectedItem().toString();
                        arrayAdapterModel = new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_list_item_1, modele[i]);
                        checkBox = findViewById(R.id.checkBox);
                        ArrayList<samochod> samochody = new ArrayList<>();
                        button = findViewById(R.id.button);
                        button.setOnClickListener(
                                new View.OnClickListener() {
                                    @Override
                                    public void onClick(View view) {
                                        samochod a = new samochod(arrayAdapterModel.getItem(i).toString(), "jakas", radioGroup.getCheckedRadioButtonId().toString())
                                        samochody.add()
                                    }
                                }
                        );
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> adapterView) {

                    }
                }
        );

        seekBar = findViewById(R.id.seekBar);
        textView4 = findViewById(R.id.textView4);
        seekBar.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {
                    @Override
                    public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                        textView4.setText("Rocznik: " + i);
                    }

                    @Override
                    public void onStartTrackingTouch(SeekBar seekBar) {

                    }

                    @Override
                    public void onStopTrackingTouch(SeekBar seekBar) {

                    }
                }
        );

    }
}