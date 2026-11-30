package ca.uottawa.seg2505.labo10;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Calculatrice calc = new Calculatrice();
        TextView result = findViewById(R.id.result);
        result.setText("2 + 3 = " + calc.additionner(2, 3));
    }
}
