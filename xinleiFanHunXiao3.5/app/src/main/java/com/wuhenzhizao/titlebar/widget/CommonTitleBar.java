package com.wuhenzhizao.titlebar.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.wuhenzhizao.titlebar.C8851R;
import com.wuhenzhizao.titlebar.statusbar.StatusBarUtils;
import com.wuhenzhizao.titlebar.utils.ScreenUtils;

/* loaded from: classes9.dex */
public class CommonTitleBar extends RelativeLayout implements View.OnClickListener {
    public static final int ACTION_CENTER_TEXT = 9;
    public static final int ACTION_LEFT_BUTTON = 2;
    public static final int ACTION_LEFT_TEXT = 1;
    public static final int ACTION_RIGHT_BUTTON = 4;
    public static final int ACTION_RIGHT_TEXT = 3;
    public static final int ACTION_SEARCH = 5;
    public static final int ACTION_SEARCH_DELETE = 8;
    public static final int ACTION_SEARCH_SUBMIT = 6;
    public static final int ACTION_SEARCH_VOICE = 7;
    private static final int TYPE_CENTER_CUSTOM_VIEW = 3;
    private static final int TYPE_CENTER_NONE = 0;
    private static final int TYPE_CENTER_SEARCHVIEW = 2;
    private static final int TYPE_CENTER_SEARCH_RIGHT_DELETE = 1;
    private static final int TYPE_CENTER_SEARCH_RIGHT_VOICE = 0;
    private static final int TYPE_CENTER_TEXTVIEW = 1;
    private static final int TYPE_LEFT_CUSTOM_VIEW = 3;
    private static final int TYPE_LEFT_IMAGEBUTTON = 2;
    private static final int TYPE_LEFT_NONE = 0;
    private static final int TYPE_LEFT_TEXTVIEW = 1;
    private static final int TYPE_RIGHT_CUSTOM_VIEW = 3;
    private static final int TYPE_RIGHT_IMAGEBUTTON = 2;
    private static final int TYPE_RIGHT_NONE = 0;
    private static final int TYPE_RIGHT_TEXTVIEW = 1;
    private int PADDING_12;
    private int PADDING_5;
    private int bottomLineColor;
    private float bottomShadowHeight;
    private ImageButton btnLeft;
    private ImageButton btnRight;
    private View centerCustomView;
    private int centerCustomViewRes;
    private int centerSearchBgResource;
    private boolean centerSearchEditable;
    private int centerSearchRightType;
    private String centerSubText;
    private int centerSubTextColor;
    private float centerSubTextSize;
    private String centerText;
    private int centerTextColor;
    private boolean centerTextMarquee;
    private float centerTextSize;
    private int centerType;
    private OnTitleBarDoubleClickListener doubleClickListener;
    private EditText etSearchHint;
    private boolean fillStatusBar;
    private ImageView ivSearch;
    private ImageView ivVoice;
    private int leftCustomViewRes;
    private int leftDrawable;
    private float leftDrawablePadding;
    private int leftImageResource;
    private String leftText;
    private int leftTextColor;
    private float leftTextSize;
    private int leftType;
    private OnTitleBarListener listener;
    private LinearLayout llMainCenter;
    private Context mContext;
    private ProgressBar progressCenter;
    private int rightCustomViewRes;
    private int rightImageResource;
    private String rightText;
    private int rightTextColor;
    private float rightTextSize;
    private int rightType;
    private RelativeLayout rlMain;
    private RelativeLayout rlMainCenterSearch;
    private boolean showBottomLine;
    private int statusBarColor;
    private int statusBarMode;
    private int titleBarColor;
    private int titleBarHeight;
    private TextView tvCenter;
    private TextView tvCenterSub;
    private TextView tvLeft;
    private TextView tvRight;
    private View viewBottomLine;
    private View viewBottomShadow;
    private View viewCustomLeft;
    private View viewCustomRight;
    private View viewStatusBarFill;
    private final int MATCH_PARENT = -1;
    private final int WRAP_CONTENT = -2;
    private TextWatcher centerSearchWatcher = new TextWatcher() { // from class: com.wuhenzhizao.titlebar.widget.CommonTitleBar.2
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (CommonTitleBar.this.centerSearchRightType == 0) {
                if (TextUtils.isEmpty(editable)) {
                    CommonTitleBar.this.ivVoice.setImageResource(C8851R.C8854drawable.comm_titlebar_voice);
                } else {
                    CommonTitleBar.this.ivVoice.setImageResource(C8851R.C8854drawable.comm_titlebar_delete_normal);
                }
            } else if (TextUtils.isEmpty(editable)) {
                CommonTitleBar.this.ivVoice.setVisibility(8);
            } else {
                CommonTitleBar.this.ivVoice.setVisibility(0);
            }
        }
    };
    private View.OnFocusChangeListener focusChangeListener = new View.OnFocusChangeListener() { // from class: com.wuhenzhizao.titlebar.widget.CommonTitleBar.3
        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            if (CommonTitleBar.this.centerSearchRightType == 1) {
                String obj = CommonTitleBar.this.etSearchHint.getText().toString();
                if (!z || TextUtils.isEmpty(obj)) {
                    CommonTitleBar.this.ivVoice.setVisibility(8);
                } else {
                    CommonTitleBar.this.ivVoice.setVisibility(0);
                }
            }
        }
    };
    private TextView.OnEditorActionListener editorActionListener = new TextView.OnEditorActionListener() { // from class: com.wuhenzhizao.titlebar.widget.CommonTitleBar.4
        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            if (CommonTitleBar.this.listener == null || i != 3) {
                return false;
            }
            CommonTitleBar.this.listener.onClicked(textView, 6, CommonTitleBar.this.etSearchHint.getText().toString());
            return false;
        }
    };
    private long lastClickMillis = 0;

    /* loaded from: classes9.dex */
    public interface OnTitleBarDoubleClickListener {
        void onClicked(View view);
    }

    /* loaded from: classes9.dex */
    public interface OnTitleBarListener {
        void onClicked(View view, int i, String str);
    }

    public CommonTitleBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mContext = context;
        loadAttributes(context, attributeSet);
        initGlobalViews(context);
        initMainViews(context);
    }

    private void loadAttributes(Context context, AttributeSet attributeSet) {
        this.PADDING_5 = ScreenUtils.dp2PxInt(context, 5.0f);
        this.PADDING_12 = ScreenUtils.dp2PxInt(context, 12.0f);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C8851R.styleable.CommonTitleBar);
        if (Build.VERSION.SDK_INT >= 19) {
            this.fillStatusBar = obtainStyledAttributes.getBoolean(C8851R.styleable.CommonTitleBar_fillStatusBar, true);
        }
        this.titleBarColor = obtainStyledAttributes.getColor(C8851R.styleable.CommonTitleBar_titleBarColor, Color.parseColor("#ffffff"));
        this.titleBarHeight = (int) obtainStyledAttributes.getDimension(C8851R.styleable.CommonTitleBar_titleBarHeight, ScreenUtils.dp2PxInt(context, 44.0f));
        this.statusBarColor = obtainStyledAttributes.getColor(C8851R.styleable.CommonTitleBar_statusBarColor, Color.parseColor("#ffffff"));
        this.statusBarMode = obtainStyledAttributes.getInt(C8851R.styleable.CommonTitleBar_statusBarMode, 0);
        this.showBottomLine = obtainStyledAttributes.getBoolean(C8851R.styleable.CommonTitleBar_showBottomLine, false);
        this.bottomLineColor = obtainStyledAttributes.getColor(C8851R.styleable.CommonTitleBar_bottomLineColor, Color.parseColor("#dddddd"));
        this.bottomShadowHeight = obtainStyledAttributes.getDimension(C8851R.styleable.CommonTitleBar_bottomShadowHeight, ScreenUtils.dp2PxInt(context, 0.0f));
        this.leftType = obtainStyledAttributes.getInt(C8851R.styleable.CommonTitleBar_leftType, 0);
        int i = this.leftType;
        if (i == 1) {
            this.leftText = obtainStyledAttributes.getString(C8851R.styleable.CommonTitleBar_leftText);
            this.leftTextColor = obtainStyledAttributes.getColor(C8851R.styleable.CommonTitleBar_leftTextColor, getResources().getColor(C8851R.C8853color.comm_titlebar_text_selector));
            this.leftTextSize = obtainStyledAttributes.getDimension(C8851R.styleable.CommonTitleBar_leftTextSize, ScreenUtils.dp2PxInt(context, 16.0f));
            this.leftDrawable = obtainStyledAttributes.getResourceId(C8851R.styleable.CommonTitleBar_leftDrawable, 0);
            this.leftDrawablePadding = obtainStyledAttributes.getDimension(C8851R.styleable.CommonTitleBar_leftDrawablePadding, 5.0f);
        } else if (i == 2) {
            this.leftImageResource = obtainStyledAttributes.getResourceId(C8851R.styleable.CommonTitleBar_leftImageResource, 0);
        } else if (i == 3) {
            this.leftCustomViewRes = obtainStyledAttributes.getResourceId(C8851R.styleable.CommonTitleBar_leftCustomView, 0);
        }
        this.rightType = obtainStyledAttributes.getInt(C8851R.styleable.CommonTitleBar_rightType, 0);
        int i2 = this.rightType;
        if (i2 == 1) {
            this.rightText = obtainStyledAttributes.getString(C8851R.styleable.CommonTitleBar_rightText);
            this.rightTextColor = obtainStyledAttributes.getColor(C8851R.styleable.CommonTitleBar_rightTextColor, getResources().getColor(C8851R.C8853color.comm_titlebar_text_selector));
            this.rightTextSize = obtainStyledAttributes.getDimension(C8851R.styleable.CommonTitleBar_rightTextSize, ScreenUtils.dp2PxInt(context, 16.0f));
        } else if (i2 == 2) {
            this.rightImageResource = obtainStyledAttributes.getResourceId(C8851R.styleable.CommonTitleBar_rightImageResource, 0);
        } else if (i2 == 3) {
            this.rightCustomViewRes = obtainStyledAttributes.getResourceId(C8851R.styleable.CommonTitleBar_rightCustomView, 0);
        }
        this.centerType = obtainStyledAttributes.getInt(C8851R.styleable.CommonTitleBar_centerType, 0);
        int i3 = this.centerType;
        if (i3 == 1) {
            this.centerText = obtainStyledAttributes.getString(C8851R.styleable.CommonTitleBar_centerText);
            this.centerTextColor = obtainStyledAttributes.getColor(C8851R.styleable.CommonTitleBar_centerTextColor, Color.parseColor("#333333"));
            this.centerTextSize = obtainStyledAttributes.getDimension(C8851R.styleable.CommonTitleBar_centerTextSize, ScreenUtils.dp2PxInt(context, 18.0f));
            this.centerTextMarquee = obtainStyledAttributes.getBoolean(C8851R.styleable.CommonTitleBar_centerTextMarquee, true);
            this.centerSubText = obtainStyledAttributes.getString(C8851R.styleable.CommonTitleBar_centerSubText);
            this.centerSubTextColor = obtainStyledAttributes.getColor(C8851R.styleable.CommonTitleBar_centerSubTextColor, Color.parseColor("#666666"));
            this.centerSubTextSize = obtainStyledAttributes.getDimension(C8851R.styleable.CommonTitleBar_centerSubTextSize, ScreenUtils.dp2PxInt(context, 11.0f));
        } else if (i3 == 2) {
            this.centerSearchEditable = obtainStyledAttributes.getBoolean(C8851R.styleable.CommonTitleBar_centerSearchEditable, true);
            this.centerSearchBgResource = obtainStyledAttributes.getResourceId(C8851R.styleable.CommonTitleBar_centerSearchBg, C8851R.C8854drawable.comm_titlebar_search_gray_shape);
            this.centerSearchRightType = obtainStyledAttributes.getInt(C8851R.styleable.CommonTitleBar_centerSearchRightType, 0);
        } else if (i3 == 3) {
            this.centerCustomViewRes = obtainStyledAttributes.getResourceId(C8851R.styleable.CommonTitleBar_centerCustomView, 0);
        }
        obtainStyledAttributes.recycle();
    }

    private void initGlobalViews(Context context) {
        removeAllViews();
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        StatusBarUtils.supportTransparentStatusBar();
        int statusBarHeight = StatusBarUtils.getStatusBarHeight(context);
        if (this.fillStatusBar) {
            this.viewStatusBarFill = new View(context);
            this.viewStatusBarFill.setId(StatusBarUtils.generateViewId());
            this.viewStatusBarFill.setBackgroundColor(this.statusBarColor);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, statusBarHeight);
            layoutParams.addRule(10);
            addView(this.viewStatusBarFill, layoutParams);
        }
        this.rlMain = new RelativeLayout(context);
        this.rlMain.setId(StatusBarUtils.generateViewId());
        this.rlMain.setBackgroundColor(this.titleBarColor);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, this.titleBarHeight);
        layoutParams2.addRule(3, this.viewStatusBarFill.getId());
        if (this.showBottomLine) {
            layoutParams2.height = this.titleBarHeight - Math.max(1, ScreenUtils.dp2PxInt(context, 0.4f));
        } else {
            layoutParams2.height = this.titleBarHeight;
        }
        addView(this.rlMain, layoutParams2);
        if (this.showBottomLine) {
            this.viewBottomLine = new View(context);
            this.viewBottomLine.setBackgroundColor(this.bottomLineColor);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, Math.max(1, ScreenUtils.dp2PxInt(context, 0.4f)));
            layoutParams3.addRule(3, this.rlMain.getId());
            addView(this.viewBottomLine, layoutParams3);
        } else if (this.bottomShadowHeight != 0.0f) {
            this.viewBottomShadow = new View(context);
            this.viewBottomShadow.setBackgroundResource(C8851R.C8854drawable.comm_titlebar_bottom_shadow);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, ScreenUtils.dp2PxInt(context, this.bottomShadowHeight));
            layoutParams4.addRule(3, this.rlMain.getId());
            addView(this.viewBottomShadow, layoutParams4);
        }
    }

    private void initMainViews(Context context) {
        if (this.leftType != 0) {
            initMainLeftViews(context);
        }
        if (this.rightType != 0) {
            initMainRightViews(context);
        }
        if (this.centerType != 0) {
            initMainCenterViews(context);
        }
    }

    private void initMainLeftViews(Context context) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams.addRule(20);
        layoutParams.addRule(15);
        int i = this.leftType;
        if (i == 1) {
            this.tvLeft = new TextView(context);
            this.tvLeft.setId(StatusBarUtils.generateViewId());
            this.tvLeft.setText(this.leftText);
            this.tvLeft.setTextColor(this.leftTextColor);
            this.tvLeft.setTextSize(0, this.leftTextSize);
            this.tvLeft.setGravity(8388627);
            this.tvLeft.setSingleLine(true);
            this.tvLeft.setOnClickListener(this);
            if (this.leftDrawable != 0) {
                this.tvLeft.setCompoundDrawablePadding((int) this.leftDrawablePadding);
                if (Build.VERSION.SDK_INT >= 17) {
                    this.tvLeft.setCompoundDrawablesRelativeWithIntrinsicBounds(this.leftDrawable, 0, 0, 0);
                } else {
                    this.tvLeft.setCompoundDrawablesWithIntrinsicBounds(this.leftDrawable, 0, 0, 0);
                }
            }
            TextView textView = this.tvLeft;
            int i2 = this.PADDING_12;
            textView.setPadding(i2, 0, i2, 0);
            this.rlMain.addView(this.tvLeft, layoutParams);
        } else if (i == 2) {
            this.btnLeft = new ImageButton(context);
            this.btnLeft.setId(StatusBarUtils.generateViewId());
            this.btnLeft.setBackgroundColor(0);
            this.btnLeft.setImageResource(this.leftImageResource);
            ImageButton imageButton = this.btnLeft;
            int i3 = this.PADDING_12;
            imageButton.setPadding(i3, 0, i3, 0);
            this.btnLeft.setOnClickListener(this);
            this.rlMain.addView(this.btnLeft, layoutParams);
        } else if (i == 3) {
            this.viewCustomLeft = LayoutInflater.from(context).inflate(this.leftCustomViewRes, (ViewGroup) this.rlMain, false);
            if (this.viewCustomLeft.getId() == -1) {
                this.viewCustomLeft.setId(StatusBarUtils.generateViewId());
            }
            this.rlMain.addView(this.viewCustomLeft, layoutParams);
        }
    }

    private void initMainRightViews(Context context) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams.addRule(21);
        layoutParams.addRule(15);
        int i = this.rightType;
        if (i == 1) {
            this.tvRight = new TextView(context);
            this.tvRight.setId(StatusBarUtils.generateViewId());
            this.tvRight.setText(this.rightText);
            this.tvRight.setTextColor(this.rightTextColor);
            this.tvRight.setTextSize(0, this.rightTextSize);
            this.tvRight.setGravity(8388629);
            this.tvRight.setSingleLine(true);
            TextView textView = this.tvRight;
            int i2 = this.PADDING_12;
            textView.setPadding(i2, 0, i2, 0);
            this.tvRight.setOnClickListener(this);
            this.rlMain.addView(this.tvRight, layoutParams);
        } else if (i == 2) {
            this.btnRight = new ImageButton(context);
            this.btnRight.setId(StatusBarUtils.generateViewId());
            this.btnRight.setImageResource(this.rightImageResource);
            this.btnRight.setBackgroundColor(0);
            this.btnRight.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            ImageButton imageButton = this.btnRight;
            int i3 = this.PADDING_12;
            imageButton.setPadding(i3, 0, i3, 0);
            this.btnRight.setOnClickListener(this);
            this.rlMain.addView(this.btnRight, layoutParams);
        } else if (i == 3) {
            this.viewCustomRight = LayoutInflater.from(context).inflate(this.rightCustomViewRes, (ViewGroup) this.rlMain, false);
            if (this.viewCustomRight.getId() == -1) {
                this.viewCustomRight.setId(StatusBarUtils.generateViewId());
            }
            this.rlMain.addView(this.viewCustomRight, layoutParams);
        }
    }

    private void initMainCenterViews(Context context) {
        int i = this.centerType;
        if (i == 1) {
            this.llMainCenter = new LinearLayout(context);
            this.llMainCenter.setId(StatusBarUtils.generateViewId());
            this.llMainCenter.setGravity(17);
            this.llMainCenter.setOrientation(1);
            this.llMainCenter.setOnClickListener(this);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams.setMarginStart(this.PADDING_12);
            layoutParams.setMarginEnd(this.PADDING_12);
            layoutParams.addRule(13);
            this.rlMain.addView(this.llMainCenter, layoutParams);
            this.tvCenter = new TextView(context);
            this.tvCenter.setText(this.centerText);
            this.tvCenter.setTextColor(this.centerTextColor);
            this.tvCenter.setTextSize(0, this.centerTextSize);
            this.tvCenter.setGravity(17);
            this.tvCenter.setSingleLine(true);
            TextView textView = this.tvCenter;
            double d = ScreenUtils.getScreenPixelSize(context)[0] * 3;
            Double.isNaN(d);
            textView.setMaxWidth((int) (d / 5.0d));
            if (this.centerTextMarquee) {
                this.tvCenter.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                this.tvCenter.setMarqueeRepeatLimit(-1);
                this.tvCenter.requestFocus();
                this.tvCenter.setSelected(true);
            }
            this.llMainCenter.addView(this.tvCenter, new LinearLayout.LayoutParams(-2, -2));
            this.progressCenter = new ProgressBar(context);
            this.progressCenter.setIndeterminateDrawable(getResources().getDrawable(C8851R.C8854drawable.comm_titlebar_progress_draw));
            this.progressCenter.setVisibility(8);
            int dp2PxInt = ScreenUtils.dp2PxInt(context, 18.0f);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(dp2PxInt, dp2PxInt);
            layoutParams2.addRule(15);
            layoutParams2.addRule(16, this.llMainCenter.getId());
            this.rlMain.addView(this.progressCenter, layoutParams2);
            this.tvCenterSub = new TextView(context);
            this.tvCenterSub.setText(this.centerSubText);
            this.tvCenterSub.setTextColor(this.centerSubTextColor);
            this.tvCenterSub.setTextSize(0, this.centerSubTextSize);
            this.tvCenterSub.setGravity(17);
            this.tvCenterSub.setSingleLine(true);
            if (TextUtils.isEmpty(this.centerSubText)) {
                this.tvCenterSub.setVisibility(8);
            }
            this.llMainCenter.addView(this.tvCenterSub, new LinearLayout.LayoutParams(-2, -2));
        } else if (i == 2) {
            this.rlMainCenterSearch = new RelativeLayout(context);
            this.rlMainCenterSearch.setBackgroundResource(this.centerSearchBgResource);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams3.topMargin = ScreenUtils.dp2PxInt(context, 7.0f);
            layoutParams3.bottomMargin = ScreenUtils.dp2PxInt(context, 7.0f);
            int i2 = this.leftType;
            if (i2 == 1) {
                layoutParams3.addRule(17, this.tvLeft.getId());
                layoutParams3.setMarginStart(this.PADDING_5);
            } else if (i2 == 2) {
                layoutParams3.addRule(17, this.btnLeft.getId());
                layoutParams3.setMarginStart(this.PADDING_5);
            } else if (i2 == 3) {
                layoutParams3.addRule(17, this.viewCustomLeft.getId());
                layoutParams3.setMarginStart(this.PADDING_5);
            } else {
                layoutParams3.setMarginStart(this.PADDING_12);
            }
            int i3 = this.rightType;
            if (i3 == 1) {
                layoutParams3.addRule(16, this.tvRight.getId());
                layoutParams3.setMarginEnd(this.PADDING_5);
            } else if (i3 == 2) {
                layoutParams3.addRule(16, this.btnRight.getId());
                layoutParams3.setMarginEnd(this.PADDING_5);
            } else if (i3 == 3) {
                layoutParams3.addRule(16, this.viewCustomRight.getId());
                layoutParams3.setMarginEnd(this.PADDING_5);
            } else {
                layoutParams3.setMarginEnd(this.PADDING_12);
            }
            this.rlMain.addView(this.rlMainCenterSearch, layoutParams3);
            this.ivSearch = new ImageView(context);
            this.ivSearch.setId(StatusBarUtils.generateViewId());
            this.ivSearch.setOnClickListener(this);
            int dp2PxInt2 = ScreenUtils.dp2PxInt(context, 15.0f);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(dp2PxInt2, dp2PxInt2);
            layoutParams4.addRule(15);
            layoutParams4.addRule(20);
            layoutParams4.setMarginStart(this.PADDING_12);
            this.rlMainCenterSearch.addView(this.ivSearch, layoutParams4);
            this.ivSearch.setImageResource(C8851R.C8854drawable.comm_titlebar_search_normal);
            this.ivVoice = new ImageView(context);
            this.ivVoice.setId(StatusBarUtils.generateViewId());
            this.ivVoice.setOnClickListener(this);
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams5.addRule(15);
            layoutParams5.addRule(21);
            layoutParams5.setMarginEnd(this.PADDING_12);
            this.rlMainCenterSearch.addView(this.ivVoice, layoutParams5);
            if (this.centerSearchRightType == 0) {
                this.ivVoice.setImageResource(C8851R.C8854drawable.comm_titlebar_voice);
            } else {
                this.ivVoice.setImageResource(C8851R.C8854drawable.comm_titlebar_delete_normal);
                this.ivVoice.setVisibility(8);
            }
            this.etSearchHint = new EditText(context);
            this.etSearchHint.setBackgroundColor(0);
            this.etSearchHint.setGravity(8388627);
            this.etSearchHint.setHint(getResources().getString(C8851R.string.titlebar_search_hint));
            this.etSearchHint.setTextColor(Color.parseColor("#666666"));
            this.etSearchHint.setHintTextColor(Color.parseColor("#999999"));
            this.etSearchHint.setTextSize(0, ScreenUtils.dp2PxInt(context, 14.0f));
            EditText editText = this.etSearchHint;
            int i4 = this.PADDING_5;
            editText.setPadding(i4, 0, i4, 0);
            if (!this.centerSearchEditable) {
                this.etSearchHint.setCursorVisible(false);
                this.etSearchHint.clearFocus();
                this.etSearchHint.setFocusable(false);
                this.etSearchHint.setOnClickListener(this);
            }
            this.etSearchHint.setCursorVisible(false);
            this.etSearchHint.setSingleLine(true);
            this.etSearchHint.setEllipsize(TextUtils.TruncateAt.END);
            this.etSearchHint.setImeOptions(3);
            this.etSearchHint.addTextChangedListener(this.centerSearchWatcher);
            this.etSearchHint.setOnFocusChangeListener(this.focusChangeListener);
            this.etSearchHint.setOnEditorActionListener(this.editorActionListener);
            this.etSearchHint.setOnClickListener(new View.OnClickListener() { // from class: com.wuhenzhizao.titlebar.widget.CommonTitleBar.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    CommonTitleBar.this.etSearchHint.setCursorVisible(true);
                }
            });
            RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams6.addRule(17, this.ivSearch.getId());
            layoutParams6.addRule(16, this.ivVoice.getId());
            layoutParams6.addRule(15);
            layoutParams6.setMarginStart(this.PADDING_5);
            layoutParams6.setMarginEnd(this.PADDING_5);
            this.rlMainCenterSearch.addView(this.etSearchHint, layoutParams6);
        } else if (i == 3) {
            this.centerCustomView = LayoutInflater.from(context).inflate(this.centerCustomViewRes, (ViewGroup) this.rlMain, false);
            if (this.centerCustomView.getId() == -1) {
                this.centerCustomView.setId(StatusBarUtils.generateViewId());
            }
            RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams7.setMarginStart(this.PADDING_12);
            layoutParams7.setMarginEnd(this.PADDING_12);
            layoutParams7.addRule(13);
            this.rlMain.addView(this.centerCustomView, layoutParams7);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        setUpImmersionTitleBar();
    }

    private void setUpImmersionTitleBar() {
        Window window = getWindow();
        if (window != null) {
            StatusBarUtils.transparentStatusBar(window);
            if (this.statusBarMode == 0) {
                StatusBarUtils.setDarkMode(window);
            } else {
                StatusBarUtils.setLightMode(window);
            }
        }
    }

    private Window getWindow() {
        Activity activity;
        Context context = getContext();
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = (Activity) ((ContextWrapper) context).getBaseContext();
        }
        if (activity != null) {
            return activity.getWindow();
        }
        return null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.listener != null) {
            if (view.equals(this.llMainCenter) && this.doubleClickListener != null) {
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - this.lastClickMillis < 500) {
                    this.doubleClickListener.onClicked(view);
                }
                this.lastClickMillis = currentTimeMillis;
            } else if (view.equals(this.tvLeft)) {
                this.listener.onClicked(view, 1, null);
            } else if (view.equals(this.btnLeft)) {
                this.listener.onClicked(view, 2, null);
            } else if (view.equals(this.tvRight)) {
                this.listener.onClicked(view, 3, null);
            } else if (view.equals(this.btnRight)) {
                this.listener.onClicked(view, 4, null);
            } else if (view.equals(this.etSearchHint) || view.equals(this.ivSearch)) {
                this.listener.onClicked(view, 5, null);
            } else if (view.equals(this.ivVoice)) {
                this.etSearchHint.setText("");
                if (this.centerSearchRightType == 0) {
                    this.listener.onClicked(view, 7, null);
                } else {
                    this.listener.onClicked(view, 8, null);
                }
            } else if (view.equals(this.tvCenter)) {
                this.listener.onClicked(view, 9, null);
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        View view = this.viewStatusBarFill;
        if (view != null) {
            view.setBackgroundColor(i);
        }
        this.rlMain.setBackgroundColor(i);
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        setBackgroundColor(0);
        super.setBackgroundResource(i);
    }

    public void setStatusBarColor(int i) {
        View view = this.viewStatusBarFill;
        if (view != null) {
            view.setBackgroundColor(i);
        }
    }

    public void setTitleBarColor(int i) {
        RelativeLayout relativeLayout = this.rlMain;
        if (relativeLayout != null) {
            relativeLayout.setBackgroundColor(i);
        }
    }

    public void showStatusBar(boolean z) {
        View view = this.viewStatusBarFill;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    public void toggleStatusBarMode() {
        Window window = getWindow();
        if (window != null) {
            StatusBarUtils.transparentStatusBar(window);
            if (this.statusBarMode == 0) {
                this.statusBarMode = 1;
                StatusBarUtils.setLightMode(window);
                return;
            }
            this.statusBarMode = 0;
            StatusBarUtils.setDarkMode(window);
        }
    }

    public void setStatusBarMode(boolean z) {
        Window window = getWindow();
        if (window != null) {
            if (z) {
                this.statusBarMode = 1;
                StatusBarUtils.setLightMode(window);
                return;
            }
            this.statusBarMode = 0;
            StatusBarUtils.setDarkMode(window);
        }
    }

    public View getButtomLine() {
        return this.viewBottomLine;
    }

    public TextView getLeftTextView() {
        return this.tvLeft;
    }

    public ImageButton getLeftImageButton() {
        return this.btnLeft;
    }

    public TextView getRightTextView() {
        return this.tvRight;
    }

    public ImageButton getRightImageButton() {
        return this.btnRight;
    }

    public LinearLayout getCenterLayout() {
        return this.llMainCenter;
    }

    public TextView getCenterTextView() {
        return this.tvCenter;
    }

    public TextView getCenterSubTextView() {
        return this.tvCenterSub;
    }

    public RelativeLayout getCenterSearchView() {
        return this.rlMainCenterSearch;
    }

    public EditText getCenterSearchEditText() {
        return this.etSearchHint;
    }

    public ImageView getCenterSearchRightImageView() {
        return this.ivVoice;
    }

    public ImageView getCenterSearchLeftImageView() {
        return this.ivSearch;
    }

    public View getLeftCustomView() {
        return this.viewCustomLeft;
    }

    public View getRightCustomView() {
        return this.viewCustomRight;
    }

    public View getCenterCustomView() {
        return this.centerCustomView;
    }

    public void setLeftView(View view) {
        if (view.getId() == -1) {
            view.setId(StatusBarUtils.generateViewId());
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams.addRule(20);
        layoutParams.addRule(15);
        this.rlMain.addView(view, layoutParams);
    }

    public void setCenterView(View view) {
        if (view.getId() == -1) {
            view.setId(StatusBarUtils.generateViewId());
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams.addRule(13);
        layoutParams.addRule(15);
        this.rlMain.addView(view, layoutParams);
    }

    public void setRightView(View view) {
        if (view.getId() == -1) {
            view.setId(StatusBarUtils.generateViewId());
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams.addRule(21);
        layoutParams.addRule(15);
        this.rlMain.addView(view, layoutParams);
    }

    public void showCenterProgress() {
        this.progressCenter.setVisibility(0);
    }

    public void dismissCenterProgress() {
        this.progressCenter.setVisibility(8);
    }

    public void showSoftInputKeyboard(boolean z) {
        if (!this.centerSearchEditable || !z) {
            ScreenUtils.hideSoftInputKeyBoard(getContext(), this.etSearchHint);
            return;
        }
        this.etSearchHint.setFocusable(true);
        this.etSearchHint.setFocusableInTouchMode(true);
        this.etSearchHint.requestFocus();
        ScreenUtils.showSoftInputKeyBoard(getContext(), this.etSearchHint);
    }

    public void setSearchRightImageResource(int i) {
        ImageView imageView = this.ivVoice;
        if (imageView != null) {
            imageView.setImageResource(i);
        }
    }

    public String getSearchKey() {
        EditText editText = this.etSearchHint;
        return editText != null ? editText.getText().toString() : "";
    }

    public void setListener(OnTitleBarListener onTitleBarListener) {
        this.listener = onTitleBarListener;
    }

    public void setDoubleClickListener(OnTitleBarDoubleClickListener onTitleBarDoubleClickListener) {
        this.doubleClickListener = onTitleBarDoubleClickListener;
    }

    public void setFillStatusBar(boolean z) {
        this.fillStatusBar = z;
    }
}
