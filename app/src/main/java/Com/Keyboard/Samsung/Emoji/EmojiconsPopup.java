package Com.Keyboard.Samsung.Emoji;

import Com.Keyboard.Samsung.Emoji.String.E_A;
import Com.Keyboard.Samsung.Emoji.String.E_B;
import Com.Keyboard.Samsung.Emoji.String.E_C;
import Com.Keyboard.Samsung.Emoji.String.E_D;
import Com.Keyboard.Samsung.Emoji.String.E_E;
import Com.Keyboard.Samsung.Emoji.String.E_F;
import Com.Keyboard.Samsung.Emoji.String.E_G;
import Com.Keyboard.Samsung.Emoji.String.E_H;
import Com.Keyboard.Samsung.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.preference.PreferenceManager;
import android.support.v4.view.PagerAdapter;
import android.support.v4.view.ViewPager;
import android.util.DisplayMetrics;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.view.WindowManager;
import android.view.WindowManager.LayoutParams;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import java.util.Arrays;
import java.util.List;
import Com.Keyboard.Samsung.ApplicationR;

public class EmojiconsPopup extends PopupWindow implements ViewPager.OnPageChangeListener, EmojiconRecents {
    private int mEmojiTabLastSelectedIndex = -1;
    private View[] mEmojiTabs;
    private PagerAdapter mEmojisAdapter;
    private EmojiconRecentsManager mRecentsManager;
    private int keyBoardHeight = 0;
    private Boolean pendingOpen = false;
    private Boolean isOpened = false;
    public EmojiconGridView.OnEmojiconClickedListener onEmojiconClickedListener;
    OnEmojiconBackspaceClickedListener onEmojiconBackspaceClickedListener;
    OnSoftKeyboardOpenCloseListener onSoftKeyboardOpenCloseListener;
    View rootView;
    Context mContext;
    boolean mUseSystemDefault=false;
    View view;
    int positionPager=0;
    boolean setColor=false;
    String iconPressedColor="#495C66";
    String tabsColor="#DCE1E2";
    String backgroundColor="#E6EBEF";
	private ViewPager emojisPager;

	public EmojiconsPopup(View rootView, Context mContext){
		super(mContext);
		this.mContext = mContext;
		this.rootView = rootView;
		View customView = createCustomView();
		setContentView(customView);
		setSoftInputMode(LayoutParams.SOFT_INPUT_STATE_ALWAYS_VISIBLE);
		setSize((int) mContext.getResources().getDimension(R.dimen.keyboard_height), LayoutParams.MATCH_PARENT);
	}
	
	public EmojiconsPopup(View rootView, Context mContext,boolean useSystemDefault, String iconPressedColor,String tabsColor,String backgroundColor){
        super(mContext);
        this.setColor=true;
        this.backgroundColor=backgroundColor;
        this.iconPressedColor=iconPressedColor;
        this.tabsColor=tabsColor;
        this.mUseSystemDefault=useSystemDefault;
        this.mContext = mContext;
        this.rootView = rootView;
        View customView = createCustomView();
        setContentView(customView);
        setSoftInputMode(LayoutParams.SOFT_INPUT_STATE_ALWAYS_VISIBLE);
        setSize(LayoutParams.MATCH_PARENT, 255);
        setBackgroundDrawable(null);


    }

    public EmojiconsPopup(View rootView, Context mContext,boolean useSystemDefault){
        super(mContext);
        this.mUseSystemDefault=useSystemDefault;
        this.mContext = mContext;
        this.rootView = rootView;
        View customView = createCustomView();
        setContentView(customView);
        setSoftInputMode(LayoutParams.SOFT_INPUT_STATE_ALWAYS_VISIBLE);
        setSize(LayoutParams.MATCH_PARENT, 255);
        setBackgroundDrawable(null);

    }

    public void setOnSoftKeyboardOpenCloseListener(OnSoftKeyboardOpenCloseListener listener){
        this.onSoftKeyboardOpenCloseListener = listener;
    }

    public void setOnEmojiconClickedListener(EmojiconGridView.OnEmojiconClickedListener listener){
        this.onEmojiconClickedListener = listener;
    }

    public void setOnEmojiconBackspaceClickedListener(OnEmojiconBackspaceClickedListener listener){
        this.onEmojiconBackspaceClickedListener = listener;
    }

    public void showAtBottom(){
        showAtLocation(rootView, Gravity.BOTTOM, 0, 0);
    }

    public void showAtBottomPending(){
        if(isKeyBoardOpen())
            showAtBottom();
        else
            pendingOpen = true;
    }

    public Boolean isKeyBoardOpen(){
        return isOpened;
    }

    @Override
    public void dismiss() {
        super.dismiss();
        EmojiconRecentsManager.getInstance(mContext).saveRecents();
    }
 
    public void setSizeForSoftKeyboard(){
        rootView.getViewTreeObserver().addOnGlobalLayoutListener(new OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                Rect r = new Rect();
                rootView.getWindowVisibleDisplayFrame(r);

                int screenHeight = getUsableScreenHeight();
                int heightDifference = screenHeight
                        - (r.bottom - r.top);
                int resourceId = mContext.getResources()
                        .getIdentifier("status_bar_height",
                                "dimen", "android");
                if (resourceId > 0) {
                    heightDifference -= mContext.getResources()
                            .getDimensionPixelSize(resourceId);
                }
                if (heightDifference > 100) {
                    keyBoardHeight = heightDifference;
                    setSize(LayoutParams.MATCH_PARENT, keyBoardHeight);
                    if (isOpened == false) {
                        if (onSoftKeyboardOpenCloseListener != null)
                            onSoftKeyboardOpenCloseListener.onKeyboardOpen(keyBoardHeight);
                    }
                    isOpened = true;
                    if (pendingOpen) {
                        showAtBottom();
                        pendingOpen = false;
                    }
                } else {
                    isOpened = false;
                    if (onSoftKeyboardOpenCloseListener != null)
                        onSoftKeyboardOpenCloseListener.onKeyboardClose();
                }
            }
        });
    }

    private int getUsableScreenHeight() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
            DisplayMetrics metrics = new DisplayMetrics();

            WindowManager windowManager = (WindowManager) mContext.getSystemService(Context.WINDOW_SERVICE);
            windowManager.getDefaultDisplay().getMetrics(metrics);

            return metrics.heightPixels;

        } else {
            return rootView.getRootView().getHeight();
        }
    }

    public void setSize( int height){
        setWidth(-1);
        setHeight(height);
    }
	public void setSize(int width, int height){
        setWidth(width);
        setHeight(height);
    }
	
    public  void updateUseSystemDefault(boolean mUseSystemDefault) {
        if (view != null) {
            mEmojisAdapter=null;
            positionPager=emojisPager.getCurrentItem();
            dismiss();

            this.mUseSystemDefault = mUseSystemDefault;
            setContentView(createCustomView());
            //mEmojisAdapter.notifyDataSetChanged();
            mEmojiTabs[positionPager].setSelected(true);
            emojisPager.setCurrentItem(positionPager);
            onPageSelected(positionPager);
            if(!isShowing()){
                if(isKeyBoardOpen()){
                    showAtBottom();
                } else{
                    showAtBottomPending();
                }
            }




        }
    }
	
	int Theme;

	    private View createCustomView() {
        LayoutInflater inflater = (LayoutInflater) mContext.getSystemService(Activity.LAYOUT_INFLATER_SERVICE);
			
			Theme = Integer.parseInt(PreferenceManager.getDefaultSharedPreferences(mContext).getString("Theme", "5"));
			if (Theme==1){
				view = inflater.inflate(R.layout.emojicons_1, null, false);
			} else if (Theme==2){
				view = inflater.inflate(R.layout.emojicons_1, null, false);
			} else if (Theme==3){
				view = inflater.inflate(R.layout.emojicons_2, null, false);
			} else if (Theme==4){
				view = inflater.inflate(R.layout.emojicons_2, null, false);
			} else if (Theme==5){
				view = inflater.inflate(R.layout.emojicons_2, null, false);
			} else if (Theme==6){
				view = inflater.inflate(R.layout.emojicons_2, null, false);
			} else if (Theme==7){
				view = inflater.inflate(R.layout.emojicons_1, null, false);
			} else if (Theme==8){
				view = inflater.inflate(R.layout.emojicons_1, null, false);
			} else if (Theme==9){
				view = inflater.inflate(R.layout.emojicons_1, null, false);
			} else if (Theme==10){
				view = inflater.inflate(R.layout.emojicons_2, null, false);
			} else if (Theme==11){
				view = inflater.inflate(R.layout.emojicons_1, null, false);
			} else if (Theme==12){
				view = inflater.inflate(R.layout.emojicons_2, null, false);
			} else {
				view = inflater.inflate(R.layout.emojicons_1, null, false);
			}
		emojisPager = (ViewPager) view.findViewById(R.id.emojis_pager);
        LinearLayout tabs=(LinearLayout)view.findViewById(R.id.emojis_tab);

        emojisPager.setOnPageChangeListener(this);
        EmojiconRecents recents = this;
        mEmojisAdapter = new EmojisPagerAdapter(
                Arrays.asList(
                    new EmojiconRecentsGridView(mContext, null, null, this,mUseSystemDefault),
					new EmojiconGridView(mContext, E_A.DATA, recents, this,mUseSystemDefault),
					new EmojiconGridView(mContext, E_B.DATA, recents, this,mUseSystemDefault),
					new EmojiconGridView(mContext, E_C.DATA, recents, this,mUseSystemDefault),
					new EmojiconGridView(mContext, E_D.DATA, recents, this,mUseSystemDefault),
					new EmojiconGridView(mContext, E_E.DATA, recents, this,mUseSystemDefault),
					new EmojiconGridView(mContext, E_F.DATA, recents, this,mUseSystemDefault),
					new EmojiconGridView(mContext, E_G.DATA, recents, this,mUseSystemDefault),
					new EmojiconGridView(mContext, E_H.DATA, recents, this,mUseSystemDefault)
                )
        );
        emojisPager.setAdapter(mEmojisAdapter);
        mEmojiTabs = new View[9];

		mEmojiTabs[0] = view.findViewById(R.id.recents);
        mEmojiTabs[1] = view.findViewById(R.id.e_h);
        mEmojiTabs[2] = view.findViewById(R.id.e_g);
        mEmojiTabs[3] = view.findViewById(R.id.e_f);
        mEmojiTabs[4] = view.findViewById(R.id.e_e);
        mEmojiTabs[5] = view.findViewById(R.id.e_d);
        mEmojiTabs[6] = view.findViewById(R.id.e_c);
        mEmojiTabs[7] = view.findViewById(R.id.e_b);
        mEmojiTabs[8] = view.findViewById(R.id.e_a);
        for (int i = 0; i < mEmojiTabs.length; i++) {
            final int position = i;
            mEmojiTabs[i].setOnClickListener(new OnClickListener() {
                @Override
                public void onClick(View v) {
                    emojisPager.setCurrentItem(position);
                }
            });
        }


    ////        emojisPager.setBackgroundColor(Color.parseColor(backgroundColor));
        //    tabs.setBackgroundColor(Color.parseColor(tabsColor));
            for(int x=0;x<mEmojiTabs.length;x++)
            {
                ImageButton btn=(ImageButton)mEmojiTabs[x];
                btn.setColorFilter(Color.parseColor(iconPressedColor));
            }

			view.findViewById(R.id.emojis_openkeyboard).setOnClickListener(new View.OnClickListener(){
					public void onClick(View view) {
						EmojiconsPopup.this.dismiss();}
				});
			
            ImageButton imgBtn=(ImageButton)view.findViewById(R.id.emojis_backspace);
            imgBtn.setColorFilter(Color.parseColor(iconPressedColor));
         //   imgBtn.setBackgroundColor(Color.parseColor(backgroundColor));


        view.findViewById(R.id.emojis_backspace).setOnTouchListener(new RepeatListener(500, 50, new OnClickListener() {

            @Override
            public void onClick(View v) {
                if(onEmojiconBackspaceClickedListener != null)
                    onEmojiconBackspaceClickedListener.onEmojiconBackspaceClicked(v);
            }
        }));

        // get last selected page
        mRecentsManager = EmojiconRecentsManager.getInstance(view.getContext());
        int page = mRecentsManager.getRecentPage();
        // last page was recents, check if there are recents to use
        // if none was found, go to page 1
        if (page == 0 && mRecentsManager.size() == 0) {
            page = 1;
        }

        if (page == 0) {
            onPageSelected(page);
        }
        else {
            emojisPager.setCurrentItem(page, false);
        }
        return view;
    }

	
    @Override
    public void addRecentEmoji(Context context, Emojicon emojicon) {
        EmojiconRecentsGridView fragment = ((EmojisPagerAdapter)emojisPager.getAdapter()).getRecentFragment();
        fragment.addRecentEmoji(context, emojicon);
    }


    @Override
    public void onPageScrolled(int i, float v, int i2) {
    }

    @Override
    public void onPageSelected(int i) {
        if (mEmojiTabLastSelectedIndex == i) {
            return;
        }
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:

                if (mEmojiTabLastSelectedIndex >= 0 && mEmojiTabLastSelectedIndex < mEmojiTabs.length) {
                    mEmojiTabs[mEmojiTabLastSelectedIndex].setSelected(false);
                }
                mEmojiTabs[i].setSelected(true);
                mEmojiTabLastSelectedIndex = i;
                mRecentsManager.setRecentPage(i);
                break;
        }
    }

    @Override
    public void onPageScrollStateChanged(int i) {
    }

    private static class EmojisPagerAdapter extends PagerAdapter {
        private List<EmojiconGridView> views;
        public EmojiconRecentsGridView getRecentFragment(){
            for (EmojiconGridView it : views) {
                if(it instanceof EmojiconRecentsGridView)
                    return (EmojiconRecentsGridView)it;
            }
            return null;
        }
        public EmojisPagerAdapter(List<EmojiconGridView> views) {
            super();
            this.views = views;
        }

        @Override
        public int getCount() {
            return views.size();
        }


        @Override
        public Object instantiateItem(ViewGroup container, int position) {
            View v = views.get(position).rootView;
            ((ViewPager)container).addView(v, 0);
            return v;
        }

        @Override
        public void destroyItem(ViewGroup container, int position, Object view) {
            ((ViewPager)container).removeView((View)view);
        }

        @Override
        public boolean isViewFromObject(View view, Object key) {
            return key == view;
        }
    }

    public static class RepeatListener implements View.OnTouchListener {

        private Handler handler = new Handler();

        private int initialInterval;
        private final int normalInterval;
        private final View.OnClickListener clickListener;

        private Runnable handlerRunnable = new Runnable() {
            @Override
            public void run() {
                if (downView == null) {
                    return;
                }
                handler.removeCallbacksAndMessages(downView);
                handler.postAtTime(this, downView, SystemClock.uptimeMillis() + normalInterval);
                clickListener.onClick(downView);
            }
        };

        private View downView;

        public RepeatListener(int initialInterval, int normalInterval, OnClickListener clickListener) {
            if (clickListener == null)
                throw new IllegalArgumentException("null runnable");
            if (initialInterval < 0 || normalInterval < 0)
                throw new IllegalArgumentException("negative interval");

            this.initialInterval = initialInterval;
            this.normalInterval = normalInterval;
            this.clickListener = clickListener;
        }

        public boolean onTouch(View view, MotionEvent motionEvent) {
            switch (motionEvent.getAction()) {
                case MotionEvent.ACTION_DOWN:
                    downView = view;
                    handler.removeCallbacks(handlerRunnable);
                    handler.postAtTime(handlerRunnable, downView, SystemClock.uptimeMillis() + initialInterval);
                    clickListener.onClick(view);
                    return true;
                case MotionEvent.ACTION_UP:
                case MotionEvent.ACTION_CANCEL:
                case MotionEvent.ACTION_OUTSIDE:
                    handler.removeCallbacksAndMessages(downView);
                    downView = null;
                    return true;
            }
            return false;
        }
    }

    public interface OnEmojiconBackspaceClickedListener {
        void onEmojiconBackspaceClicked(View v);
    }

    public interface OnSoftKeyboardOpenCloseListener{
        void onKeyboardOpen(int keyBoardHeight);
        void onKeyboardClose();
    }
	
}
