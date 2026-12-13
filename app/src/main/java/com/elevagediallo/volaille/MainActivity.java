package com.elevagediallo.volaille;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
public class MainActivity extends AppCompatActivity {
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setPadding(40,40,40,40);
        TextView t = new TextView(this);
        t.setText("ELEVAGE DIALLO - VOLAILLE\n\nPoulets de chair - Dakar\n\n1. Poulet entier - 3500 FCFA\n2. Poulet decoupe - 4000 FCFA\n3. Pondeuses - 5000 FCFA\n\nLivraison partout a Dakar");
        t.setTextSize(18);
        l.addView(t);
        Button w = new Button(this);
        w.setText("Commander sur WhatsApp");
        w.setOnClickListener(v -> {
            String msg = "Bonjour Elevage Diallo, je veux commander des poulets";
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/221765677043?text=" + Uri.encode(msg))));
        });
        l.addView(w);
        Button c = new Button(this);
        c.setText("Appeler 76 567 70 43");
        c.setOnClickListener(v -> startActivity(new Intent(Intent.ACTION_DIAL, Uri.parse("tel:+221765677043"))));
        l.addView(c);
        Button a = new Button(this);
        a.setText("Administrateur");
        a.setOnClickListener(v -> startActivity(new Intent(this, AdminActivity.class)));
        l.addView(a);
        setContentView(l);
    }
}
