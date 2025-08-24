package com.example.widgetskullanimi;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.widgetskullanimi.databinding.ActivityMainBinding;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.timepicker.MaterialTimePicker;
import com.google.android.material.timepicker.TimeFormat;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private boolean toggleStatus = false;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());

        //TEXT INPUT KULLANIMI
        binding.btnSave.setOnClickListener(view -> {
            String userName = binding.txtName.getText().toString();
            if(userName.isEmpty()){
                Toast.makeText(this,"İsim Alanı Zorunludur",Toast.LENGTH_SHORT).show();
            }else{
                binding.lblName.setText(userName);
            }
        });

        //BUTTON VE IMAGEVIEW KULLANIMI
        binding.btnHappy.setOnClickListener(view -> {
            binding.imageView.setImageResource(R.drawable.happy_image);
        });

        binding.btnPoke.setOnClickListener(view -> {
            binding.imageView.setImageResource(getResources().getIdentifier("pokemon_image","drawable",getPackageName()));
        });

        //SWİTCH KULLANIMI
        binding.btnSwitch.setOnCheckedChangeListener(((compoundButton, isChecked) -> {
            if(isChecked){
                Toast.makeText(this,"Aktif Edildi",Toast.LENGTH_SHORT).show();
            }else{
                Toast.makeText(this, "İptal Edildi", Toast.LENGTH_SHORT).show();
            }
        }));

        //TOGGLE BUTTONS KULLANIMI
        binding.toggleButton.addOnButtonCheckedListener((group,checkedId,isChecked)->{
            toggleStatus = isChecked;
            if(toggleStatus == true){
                Button selectedButton = findViewById(binding.toggleButton.getCheckedButtonId());
                String selectedText = selectedButton.getText().toString();
                Toast.makeText(this,selectedText,Toast.LENGTH_SHORT).show();
            }
        });


        //SELECTBOX KULLANIMI
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("Türkiye");
        arrayList.add("Almanya");
        arrayList.add("İtalya");

        ArrayAdapter arrayAdapter = new ArrayAdapter(this, android.R.layout.simple_list_item_1,arrayList);
        binding.slctCountries.setAdapter(arrayAdapter);

        binding.slctCountries.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long l) {
                String selectedItem = parent.getItemAtPosition(position).toString();
                Toast.makeText(binding.slctCountries.getContext(),selectedItem,Toast.LENGTH_SHORT).show();
            }
        });

        //PROGRESS BAR KULLANIMI
        binding.btnProgressShow.setOnClickListener(view->{
            binding.progressBar.setVisibility(view.VISIBLE);
        });

        binding.btnProgressHide.setOnClickListener(view -> {
            binding.progressBar.setVisibility(view.INVISIBLE);
        });

        //SLİDER KULLANIMI
        binding.sliderText.setText("" + binding.slider.getProgress());
        binding.slider.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                binding.sliderText.setText("" + i);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });

        //DATETİME PİCKER KULLANIMI
        binding.btnDate.setOnClickListener(view -> {
            MaterialDatePicker materialDatePicker = MaterialDatePicker.Builder.datePicker().setTitleText("Tarih Seç").build();
            materialDatePicker.show(getSupportFragmentManager(),"Tarih");

            materialDatePicker.addOnPositiveButtonClickListener(value -> {
                SimpleDateFormat df = new SimpleDateFormat("dd/MM/YYYY", Locale.getDefault());
                String tarih = df.format(value);
                binding.txtDate.setText(tarih);
            });
        });

        binding.btnTime.setOnClickListener( view -> {
            MaterialTimePicker materialTimePicker =  new MaterialTimePicker.Builder()
                    .setTitleText("Saat")
                    .setTimeFormat(TimeFormat.CLOCK_24H)
                    .build();
            materialTimePicker.show(getSupportFragmentManager(),"Saat");

            materialTimePicker.addOnPositiveButtonClickListener(value -> {
                binding.txtTime.setText(materialTimePicker.getHour() + ":" + materialTimePicker.getMinute());
            });

        });

        //TOAST - SNACKBAR - ALERT DİALOG KULLANIMI
        binding.btnToast.setOnClickListener(view -> {
            Toast.makeText(this,"Toast Açıldı",Toast.LENGTH_SHORT).show();
        });

        binding.btnSnackBar.setOnClickListener(view -> {
            Snackbar.make(view,"Silmek istiyormusunuz?",Snackbar.LENGTH_SHORT)
                    .setAction("Evet",actionView -> {
                        Snackbar.make(actionView,"Silme İşlemi Başarılı",Snackbar.LENGTH_SHORT)
                                .setBackgroundTint(Color.parseColor("#4ade80"))
                                .setTextColor(Color.WHITE)
                                .show();
                    })
                    .setTextColor(Color.WHITE)
                    .setActionTextColor(Color.RED)
                    .show();
        });

        binding.btnAlertDialog.setOnClickListener(view -> {
            new MaterialAlertDialogBuilder(this)
                    .setTitle("Başlık")
                    .setMessage("Mesaj")
                    .setPositiveButton("Evet",(d,i)->{
                        Snackbar.make(view,"Evet Tıklandı",Snackbar.LENGTH_SHORT).setBackgroundTint(Color.parseColor("#4ade80")).show();
                    })
                    .setNegativeButton("Hayır",(d,i)->{
                        Snackbar.make(view,"Hayır Tıklandı",Snackbar.LENGTH_SHORT).setBackgroundTint(Color.RED).show();
                    })
                    .show();
        });


        setContentView(binding.getRoot());
    }
}