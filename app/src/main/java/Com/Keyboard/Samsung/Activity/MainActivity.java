package Com.Keyboard.Samsung.Activity;

import Com.Keyboard.Samsung.Activity.About;
import Com.Keyboard.Samsung.Activity.MainActivity;
import Com.Keyboard.Samsung.Activity.Setting;
import Com.Keyboard.Samsung.R;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.ActivityCompat;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import android.Manifest;

public class MainActivity extends Activity {
 
	String[] requiredPermissions = new String[] {Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.WRITE_EXTERNAL_STORAGE,Manifest.permission.READ_CONTACTS};
	
	String r ;
	String n ;

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
		requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.main);
		
		r = "میتوانید با کلیک روی لینک زیر به راحتی کیبورد پیشرفته Samsung Keyboard را دانلود نمایید";
		n = "https://myket.ir/get/app?packageName=com.billboardchi.farsikeyboard";
		
		
		ActivityCompat.requestPermissions(MainActivity.this, requiredPermissions,1382/10/5);

		LinearLayout ll_1 = (LinearLayout) findViewById(R.id.linearlayout1);
		LinearLayout ll_2 = (LinearLayout) findViewById(R.id.linearlayout2);
		LinearLayout ll_3 = (LinearLayout) findViewById(R.id.linearlayout3);
		LinearLayout ll_4 = (LinearLayout) findViewById(R.id.linearlayout4);
		LinearLayout ll_5 = (LinearLayout) findViewById(R.id.linearlayout5);

		ll_1.setOnClickListener(new OnClickListener() {
				public void onClick(View View) {
					InputMethodManager i = (InputMethodManager) getSystemService("input_method");
					i.showInputMethodPicker();
				}
			});
		ll_2.setOnClickListener(new OnClickListener() {
				public void onClick(View View) {
					Intent i = new Intent("android.settings.INPUT_METHOD_SETTINGS");
					startActivity(i);
				}
			});
		ll_3.setOnClickListener(new OnClickListener() {
				public void onClick(View View) {
					startActivity(new Intent (MainActivity.this,Setting.class));
				}
			});
		ll_4.setOnClickListener(new OnClickListener() {
				public void onClick(View View) {
					startActivity(new Intent (MainActivity.this,About.class));
				}
			});
		ll_5.setOnClickListener(new OnClickListener() {
				public void onClick(View View) {
					Intent shareIntent = new Intent(Intent.ACTION_SEND);
                    shareIntent.setType("text/plain");
                    shareIntent.putExtra(Intent.EXTRA_TEXT,r+"\n"+n);
                    shareIntent.putExtra(Intent.EXTRA_SUBJECT, "");
                    startActivity(Intent.createChooser(shareIntent, ""));
				}
			});

	}
}
