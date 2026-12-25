package Com.Keyboard.Samsung.Activity;

import Com.Keyboard.Samsung.R;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class TestMe extends Activity {
    
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.test_activity);
        final EditText editText1 = (EditText) findViewById(R.id.editText1);
        ((Button) findViewById(R.id.button1)).setOnClickListener(new View.OnClickListener() {
				public void onClick(View arg0) {
					if (!editText1.getText().toString().equals("")) {
						TestMe.this.startActivity(new Intent(TestMe.this, Setting.class));
						TestMe.this.finish();
						return;
					}
					Toast.makeText(TestMe.this.getApplicationContext(), "لطفا چند کلمه وارد کنید...", 0).show();
				}
			});
    }
}

