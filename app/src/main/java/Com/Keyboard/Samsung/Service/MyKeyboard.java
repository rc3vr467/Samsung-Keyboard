package Com.Keyboard.Samsung.Service;

import Com.Keyboard.Samsung.ApplicationR;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.inputmethodservice.Keyboard;
import android.os.Build;
import android.preference.PreferenceManager;

public class MyKeyboard extends Keyboard {

    static class MyKeyboards extends Key {
        int[] a = new int[]{16842915};
        int[] b = new int[]{16842919, 16842915};
        int[] c = new int[]{16842919, 16842915};
        int[] d = new int[]{16842919};
        int[] e = new int[]{16842919, 16842911};
        int[] f = new int[]{16842919, 16842911, 16842912};
        int[] g = new int[]{16842911};
        int[] h = new int[]{16842911, 16842912};

        public int[] getCurrentDrawableState() {
            if (this.on) {
                if (this.pressed) {
                    return this.f;
                }
                return this.h;
            } else if (this.sticky) {
                if (this.pressed) {
                    return this.e;
                }
                return this.g;
            } else if (this.modifier) {
                if (this.pressed) {
                    return this.b;
                }
                return this.a;
            } else if (this.pressed) {
                return this.d;
            } else {
                return (int[]) null;
            }
        }

        public MyKeyboards(Resources resources, Row row, int i, int i2, XmlResourceParser xmlResourceParser) {
            super(resources, row, i, i2, xmlResourceParser);
        }
    }
	
    
    public MyKeyboard(Context context, int xmlLayoutResId) {
        super(context, xmlLayoutResId);
    }

	public Key createKeyFromXml(Resources resources, Row row, int i, int i2, XmlResourceParser xmlResourceParser) {
		
        // Build each key only once. The previous implementation created an
        // unused Key before returning MyKeyboards, adding avoidable work.
        SharedPreferences sharedPref = PreferenceManager.getDefaultSharedPreferences(ApplicationR.context);
        row.verticalGap = getPrefInt(sharedPref, "Vertical", 2);
        row.horizontalGap = getPrefInt(sharedPref, "Horizontal", 1);
        Key key = new MyKeyboards(resources, row, i, i2, xmlResourceParser);
		
		int ramin = ApplicationR.context.getResources().getConfiguration().orientation;
        boolean customHeight = sharedPref.getBoolean("Height", true);
        if (ramin == Configuration.ORIENTATION_LANDSCAPE) {
            if (customHeight) {
				row.defaultHeight=getPrefInt(sharedPref,"Height_2", 70) ;
				key.height=getPrefInt(sharedPref,"Height_2", 70) ;
			} else {

			}
        } else {
            if (customHeight) {
				row.defaultHeight=getPrefInt(sharedPref,"Height_1", 110) ;
				key.height=getPrefInt(sharedPref,"Height_1", 110) ;
			} else {

			}
		}

        
        return key;
    }

    // Preference values are stored as strings by the legacy SeekBarPreference.
    // Parse without compiling a regular expression for every key.
    static int getPrefInt(SharedPreferences prefs, String prefName, int defVal) {
        String value = prefs.getString(prefName, Integer.toString(defVal));
        if (value == null || value.length() == 0) return defVal;
        int end = 0;
        while (end < value.length() && Character.isDigit(value.charAt(end))) end++;
        if (end == 0) return defVal;
        try {
            return Integer.parseInt(value.substring(0, end));
        } catch (NumberFormatException ignored) {
            return defVal;
        }
    }
}

