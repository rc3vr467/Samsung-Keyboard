package Com.Keyboard.Samsung.Activity;

import Com.Keyboard.Samsung.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Random;

public class Splash extends Activity {
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		requestWindowFeature(Window.FEATURE_NO_TITLE);
		setContentView(R.layout.splash);
        
		Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    finish(); 
					startActivity(new Intent(Splash.this, Activation.class));
					}}, 3000);
					
					
		String text = "کاری از تیم برنامه نویسی آپاچی ...";
		LinearLayout LinearLayouts = findViewById(R.id.LinearLayout);
		LinearLayouts.addView(new AutoType(Splash.this));
		((AutoType)LinearLayouts.getChildAt(0)).setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT,LinearLayout.LayoutParams.MATCH_PARENT));
		((AutoType)LinearLayouts.getChildAt(0)).setTypingSpeed(82);
		((AutoType)LinearLayouts.getChildAt(0)).setTextAutoTyping(text);
		((AutoType)LinearLayouts.getChildAt(0)).setTextColor(0xFF00BFA5);
		((AutoType)LinearLayouts.getChildAt(0)).setTextSize((float)30);
	}
	
	public class AutoType extends TextView {

		public int PRECISSION_LOW = 8;
		public int PRECISSION_MED = 9;
		public int PRECISSION_HIGH = 11;

		private int decryptionSpeed = 10;
		private int encryptionSpeed = 10;
		private int typingSpeed =100;
		private int precision = 5;
		private String animateEncryption = "";
		private String animateDecryption = "";
		private String animateTextTyping = "";
		private String animateTextTypingWithMistakes = "";

		private Handler handler;
		private int counter=0;
		private boolean misstakeFound = false;
		private boolean executed = false;
		private Random ran = new Random();
		public String misstakeValues = "MrRamin";
		private String encryptedText;
		private int countLetter=0;
		private int cocatation=0;

		public AutoType(Context context) {
			super(context);
		}

		public AutoType(Context context, AttributeSet attrs) {
			super(context, attrs);
		}

		 void setupAttributes() {
			if(animateTextTyping!=null)
				setTextAutoTyping(animateTextTyping);

			if(animateTextTypingWithMistakes!=null) {
				if (precision < 6)
					precision = 6;
				setTextAutoTypingWithMistakes(animateTextTypingWithMistakes, precision);
			}

			if(animateDecryption!=null)
				animateDecryption(animateDecryption);

			if(animateEncryption!=null)
				animateEncryption(animateEncryption);
		}

		public void setTextAutoTyping(final String text) {
			if(!executed) {
				executed = true;
				counter = 0;
				handler = new Handler();
				handler.postDelayed(new Runnable() {
						@Override
						public void run() {
							setText(text.substring(0, counter));
							counter++;
							if (text.length() >= counter) {
								postDelayed(this, getTypingSpeed());
							} else {
								executed = false;
							}
						}
					}, getTypingSpeed());
			}
		}

		public void setTextAutoTypingWithMistakes(final String text, final int precission) {
			if(!executed) {
				executed = true;
				counter = 0;
				handler = new Handler();
				ran = new Random();
				handler.postDelayed(new Runnable() {
						@Override
						public void run() {
							int num = ran.nextInt(10) + 1;
							if (num > precission && counter > 1 && !misstakeFound) {
								setText(chooseTypeOfMistake(text, counter));
								counter--;
							} else {
								counter++;
								setText(text.substring(0, counter));
								misstakeFound = false;
							}
							if (text.length() > counter) {
								postDelayed(this, getTypingSpeed());
							} else {
								executed = false;
							}
						}
					}, getTypingSpeed());
			}
		}

		public void animateDecryption(final String text) {
			encryptedText = text;
			ran = new Random();
			handler = new Handler();
			cocatation = ran.nextInt(10);
			counter = 0;
			countLetter = 0;
			if(!executed) {
				executed = true;
				for(int i=0; i<text.length(); i++) {
					encryptedText = replaceCharAt(encryptedText, i, misstakeValues.charAt(ran.nextInt(misstakeValues.length())));
					setText(encryptedText);
				}
				handler = new Handler();
				handler.postDelayed(new Runnable() {
						@Override
						public void run() {
							if(counter <= cocatation) {
								encryptedText = replaceCharAt(encryptedText,countLetter,misstakeValues.charAt(ran.nextInt(misstakeValues.length())));
								setText(encryptedText);
								counter++;
							} else {
								encryptedText = replaceCharAt(encryptedText, countLetter, text.charAt(countLetter));
								setText(encryptedText);
								countLetter++;
								cocatation = ran.nextInt(10);
								counter = 0;
							}
							if(text.length() > countLetter) {
								postDelayed(this, getDecryptionSpeed());
							} else {
								executed = false;
							}
						}
					}, getDecryptionSpeed());
			}
		}

		public void animateEncryption(final String text) {
			encryptedText = text;
			ran = new Random();
			handler = new Handler();
			cocatation = ran.nextInt(10);
			counter = 0;
			countLetter = 0;
			if(!executed) {
				executed = true;
				handler = new Handler();
				handler.postDelayed(new Runnable() {
						@Override
						public void run() {
							if(counter <= cocatation) {
								encryptedText = replaceCharAt(encryptedText,countLetter,misstakeValues.charAt(ran.nextInt(misstakeValues.length())));
								setText(encryptedText);
								counter++;
							} else {
								countLetter++;
								cocatation = ran.nextInt(10);
								counter = 0;
							}
							if(text.length() > countLetter) {
								postDelayed(this, getDecryptionSpeed());
							} else {
								executed = false;
							}
						}
					}, getDecryptionSpeed());
			}
		}

		private String chooseTypeOfMistake(String text, int counter) {
			int misstake = ran.nextInt(3)+1;
			String result = text.substring(0,counter);
			switch(misstake) {
				case 1 :
					result = text.substring(0,counter-1) + randomChar();
					break;
				case 2 :
					switch (ran.nextInt(2)+1) {
						case 1:
							result = text.substring(0, counter - 1) + String.valueOf(text.charAt(counter)).toLowerCase();
							break;
						case 2:
							result = text.substring(0, counter-1) + String.valueOf(text.charAt(counter)).toUpperCase();
							break;
					}
					break;
				case 3 :
					result = text.substring(0, counter-1);
					break;
			}
			misstakeFound = true;
			return result;
		}

		private char randomChar() {
			return misstakeValues.charAt(ran.nextInt(misstakeValues.length()));
		}

		public String replaceCharAt(String text, int pos, char c) {
			return text.substring(0, pos) + c + text.substring(pos + 1);
		}

		public int getTypingSpeed() {
			return typingSpeed;
		}

		public void setTypingSpeed(int typingSpeed) {
			this.typingSpeed = typingSpeed;
		}

		public int getDecryptionSpeed() {
			return decryptionSpeed;
		}

		public void setDecryptionSpeed(int decryptionSpeed) {
			this.decryptionSpeed = decryptionSpeed;
		}

		public int getEncryptionSpeed() {
			return encryptionSpeed;
		}

		public void setEncryptionSpeed(int encryptionSpeed) {
			this.encryptionSpeed = encryptionSpeed;
		}

		public boolean isRunning() {
			return executed;
		}
	}
	
}
