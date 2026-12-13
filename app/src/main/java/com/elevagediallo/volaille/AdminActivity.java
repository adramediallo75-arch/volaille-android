package com.elevagediallo.volaille;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
public class AdminActivity extends AppCompatActivity {
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setPadding(40,40,40,40);
        TextView t = new TextView(this);
        t.setText("ADMINISTRATEUR - ELEVAGE DIALLO\n\nStock Poulets: 150\nStock Pondeuses: 80\n\nPrix Poulet: 3500 FCFA\nPrix Decoupe: 4000 FCFA\n\nCommandes aujourd'hui: 12\n\nCode Admin: 1234");
        t.setTextSize(18);
        l.addView(t);
        EditText prix = new EditText(this);
        prix.setHint("Nouveau prix poulet - ex: 3800");
        l.addView(prix);
        Button save = new Button(this);
        save.setText("Enregistrer nouveau prix");
        save.setOnClickListener(v -> Toast.makeText(this, "Prix enregistre: " + prix.getText().toString(), Toast.LENGTH_LONG).show());
        l.addView(save);
        setContentView(l);
    }
}
