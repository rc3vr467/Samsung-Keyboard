package Com.Keyboard.Samsung.Activity;

import Com.Keyboard.Samsung.Activity.MainActivity;
import Com.Keyboard.Samsung.R;
import android.Manifest;
import android.os.Bundle;
import android.preference.PreferenceActivity;
import android.support.v4.app.ActivityCompat;

public class Setting extends PreferenceActivity {
	
	String[] requiredPermissions = new String[] {Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.WRITE_EXTERNAL_STORAGE,Manifest.permission.READ_CONTACTS};
  
	@Override
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            addPreferencesFromResource(R.xml.setting);
					
			ActivityCompat.requestPermissions(Setting.this, requiredPermissions,1382/10/5);
		}
}
