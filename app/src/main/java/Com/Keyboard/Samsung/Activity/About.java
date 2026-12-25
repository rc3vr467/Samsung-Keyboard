package Com.Keyboard.Samsung.Activity;

import Com.Keyboard.Samsung.R;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class About extends Activity {
    String appName = "کیبورد سامسونگ";
    Button mail_btn;
    TextView mail_txt;
    TextView txt1;
    TextView txt2;
    TextView txt3;
    TextView version_txt;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
		requestWindowFeature(android.view.Window.FEATURE_NO_TITLE);
        setContentView((int) R.layout.about);
        this.txt1 = (TextView) findViewById(R.id.txt1);
        this.txt2 = (TextView) findViewById(R.id.txt2);
        this.txt3 = (TextView) findViewById(R.id.txt3);
        this.version_txt = (TextView) findViewById(R.id.version_txt);
        this.mail_txt = (TextView) findViewById(R.id.mail_txt);
        this.mail_btn = (Button) findViewById(R.id.mail_btn);

        this.mail_btn.setOnClickListener(new OnClickListener() {
            public void onClick(View arg0) {
                Intent i = new Intent("android.intent.action.SENDTO");
                i.setData(Uri.parse("mailto:"));
                i.putExtra("android.intent.extra.EMAIL", new String[]{"ramyynn82@gmail.com"});
                i.putExtra("android.intent.extra.SUBJECT", About.this.appName);
                try {
                    About.this.startActivity(Intent.createChooser(i, "ارسال با..."));
                    About.this.finish();
                    Log.i("در حال ارسال...", "");
                } catch (ActivityNotFoundException e) {
                    Toast.makeText(About.this, "برنامه ارسال ایمیل وجود ندارد!", 0).show();
                }
            }
        });
        this.mail_txt.setOnClickListener(new OnClickListener() {
            public void onClick(View arg0) {
                Intent i = new Intent("android.intent.action.SENDTO");
                i.setData(Uri.parse("mailto:"));
                i.putExtra("android.intent.extra.EMAIL", new String[]{"ramyynn82@gmail.com"});
                i.putExtra("android.intent.extra.SUBJECT", About.this.appName);
                try {
                    About.this.startActivity(Intent.createChooser(i, "ارسال با..."));
                    About.this.finish();
                    Log.i("در حال ارسال...", "");
                } catch (ActivityNotFoundException e) {
                    Toast.makeText(About.this, "برنامه ارسال ایمیل وجود ندارد!", 0).show();
                }
            }
        });
    }
}
