package Com.Keyboard.Samsung;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;

public class ApplicationR extends Application {

	public static Context context;
	
	public void onCreate() {
        super.onCreate();
		context = getApplicationContext();
	}

}
