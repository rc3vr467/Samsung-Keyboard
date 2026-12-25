package Com.Keyboard.Samsung.Activity;

import Com.Keyboard.Samsung.R;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.TextView;

/** Entry screen: walks the user through enabling and selecting the keyboard. */
public class Activation extends Activity {

    private TextView step1Status;
    private TextView step2Status;
    private Button btnEnable;
    private Button btnPick;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activation);

        step1Status = (TextView) findViewById(R.id.step1_status);
        step2Status = (TextView) findViewById(R.id.step2_status);
        btnEnable = (Button) findViewById(R.id.btn_enable);
        btnPick = (Button) findViewById(R.id.btn_pick);

        btnEnable.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                startActivity(new Intent(Settings.ACTION_INPUT_METHOD_SETTINGS));
            }
        });
        btnPick.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                InputMethodManager imm = (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
                if (imm != null) {
                    imm.showInputMethodPicker();
                }
            }
        });
        findViewById(R.id.btn_continue).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                startActivity(new Intent(Activation.this, MainActivity.class));
                finish();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        boolean enabled = isEnabled();
        boolean selected = isSelected();
        step1Status.setText(enabled ? "✔ مرحله ۱ کامل شد: کیبورد فعال است." : "✖ مرحله ۱: کیبورد هنوز فعال نشده است.");
        step2Status.setText(selected ? "✔ مرحله ۲ کامل شد: کیبورد پیش‌فرض است." : "✖ مرحله ۲: کیبورد هنوز به عنوان پیش‌فرض انتخاب نشده است.");
    }

    private boolean isEnabled() {
        InputMethodManager imm = (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
        if (imm == null) {
            return false;
        }
        for (InputMethodInfo info : imm.getEnabledInputMethodList()) {
            if (getPackageName().equals(info.getPackageName())) {
                return true;
            }
        }
        return false;
    }

    private boolean isSelected() {
        String current = Settings.Secure.getString(getContentResolver(), Settings.Secure.DEFAULT_INPUT_METHOD);
        return current != null && current.startsWith(getPackageName() + "/");
    }
}
