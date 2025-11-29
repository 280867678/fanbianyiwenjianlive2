package com.wuhenzhizao.titlebar.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.os.Build.VERSION;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextUtils.TruncateAt;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.View.OnFocusChangeListener;
import android.view.ViewGroup.LayoutParams;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.TextView.OnEditorActionListener;
import com.wuhenzhizao.titlebar.R;
import com.wuhenzhizao.titlebar.statusbar.StatusBarUtils;
import com.wuhenzhizao.titlebar.utils.ScreenUtils;

public class CommonTitleBar extends RelativeLayout implements OnClickListener {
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
    private final int MATCH_PARENT = -1;
    private int PADDING_12;
    private int PADDING_5;
    private final int WRAP_CONTENT = -2;
    private int bottomLineColor;
    private float bottomShadowHeight;
    private ImageButton btnLeft;
    private ImageButton btnRight;
    private View centerCustomView;
    private int centerCustomViewRes;
    private int centerSearchBgResource;
    private boolean centerSearchEditable;
    private int centerSearchRightType;
    private TextWatcher centerSearchWatcher = new TextWatcher() {
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public void afterTextChanged(Editable editable) {
            if (CommonTitleBar.this.centerSearchRightType == 0) {
                if (TextUtils.isEmpty(editable) != null) {
                    CommonTitleBar.this.ivVoice.setImageResource(R.drawable.comm_titlebar_voice);
                } else {
                    CommonTitleBar.this.ivVoice.setImageResource(R.drawable.comm_titlebar_delete_normal);
                }
            } else if (TextUtils.isEmpty(editable) != null) {
                CommonTitleBar.this.ivVoice.setVisibility(8);
            } else {
                CommonTitleBar.this.ivVoice.setVisibility(0);
            }
        }
    };
    private String centerSubText;
    private int centerSubTextColor;
    private float centerSubTextSize;
    private String centerText;
    private int centerTextColor;
    private boolean centerTextMarquee;
    private float centerTextSize;
    private int centerType;
    private OnTitleBarDoubleClickListener doubleClickListener;
    private OnEditorActionListener editorActionListener = new OnEditorActionListener() {
        public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            if (CommonTitleBar.this.listener != null && i == 3) {
                CommonTitleBar.this.listener.onClicked(textView, 6, CommonTitleBar.this.etSearchHint.getText().toString());
            }
            return null;
        }
    };
    private EditText etSearchHint;
    private boolean fillStatusBar;
    private OnFocusChangeListener focusChangeListener = new OnFocusChangeListener() {
        public void onFocusChange(View view, boolean z) {
            if (CommonTitleBar.this.centerSearchRightType == 1) {
                view = CommonTitleBar.this.etSearchHint.getText().toString();
                if (z && TextUtils.isEmpty(view) == null) {
                    CommonTitleBar.this.ivVoice.setVisibility(false);
                } else {
                    CommonTitleBar.this.ivVoice.setVisibility(true);
                }
            }
        }
    };
    private ImageView ivSearch;
    private ImageView ivVoice;
    private long lastClickMillis = 0;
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

    public interface OnTitleBarDoubleClickListener {
        void onClicked(View view);
    }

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
        attributeSet = context.obtainStyledAttributes(attributeSet, R.styleable.CommonTitleBar);
        if (VERSION.SDK_INT >= 19) {
            this.fillStatusBar = attributeSet.getBoolean(R.styleable.CommonTitleBar_fillStatusBar, true);
        }
        String str = "#ffffff";
        this.titleBarColor = attributeSet.getColor(R.styleable.CommonTitleBar_titleBarColor, Color.parseColor(str));
        this.titleBarHeight = (int) attributeSet.getDimension(R.styleable.CommonTitleBar_titleBarHeight, (float) ScreenUtils.dp2PxInt(context, 44.0f));
        this.statusBarColor = attributeSet.getColor(R.styleable.CommonTitleBar_statusBarColor, Color.parseColor(str));
        this.statusBarMode = attributeSet.getInt(R.styleable.CommonTitleBar_statusBarMode, 0);
        this.showBottomLine = attributeSet.getBoolean(R.styleable.CommonTitleBar_showBottomLine, false);
        this.bottomLineColor = attributeSet.getColor(R.styleable.CommonTitleBar_bottomLineColor, Color.parseColor("#dddddd"));
        this.bottomShadowHeight = attributeSet.getDimension(R.styleable.CommonTitleBar_bottomShadowHeight, (float) ScreenUtils.dp2PxInt(context, 0.0f));
        this.leftType = attributeSet.getInt(R.styleable.CommonTitleBar_leftType, 0);
        int i = this.leftType;
        if (i == 1) {
            this.leftText = attributeSet.getString(R.styleable.CommonTitleBar_leftText);
            this.leftTextColor = attributeSet.getColor(R.styleable.CommonTitleBar_leftTextColor, getResources().getColor(R.color.comm_titlebar_text_selector));
            this.leftTextSize = attributeSet.getDimension(R.styleable.CommonTitleBar_leftTextSize, (float) ScreenUtils.dp2PxInt(context, 16.0f));
            this.leftDrawable = attributeSet.getResourceId(R.styleable.CommonTitleBar_leftDrawable, 0);
            this.leftDrawablePadding = attributeSet.getDimension(R.styleable.CommonTitleBar_leftDrawablePadding, 5.0f);
        } else if (i == 2) {
            this.leftImageResource = attributeSet.getResourceId(R.styleable.CommonTitleBar_leftImageResource, 0);
        } else if (i == 3) {
            this.leftCustomViewRes = attributeSet.getResourceId(R.styleable.CommonTitleBar_leftCustomView, 0);
        }
        this.rightType = attributeSet.getInt(R.styleable.CommonTitleBar_rightType, 0);
        int i2 = this.rightType;
        if (i2 == 1) {
            this.rightText = attributeSet.getString(R.styleable.CommonTitleBar_rightText);
            this.rightTextColor = attributeSet.getColor(R.styleable.CommonTitleBar_rightTextColor, getResources().getColor(R.color.comm_titlebar_text_selector));
            this.rightTextSize = attributeSet.getDimension(R.styleable.CommonTitleBar_rightTextSize, (float) ScreenUtils.dp2PxInt(context, 16.0f));
        } else if (i2 == 2) {
            this.rightImageResource = attributeSet.getResourceId(R.styleable.CommonTitleBar_rightImageResource, 0);
        } else if (i2 == 3) {
            this.rightCustomViewRes = attributeSet.getResourceId(R.styleable.CommonTitleBar_rightCustomView, 0);
        }
        this.centerType = attributeSet.getInt(R.styleable.CommonTitleBar_centerType, 0);
        i2 = this.centerType;
        if (i2 == 1) {
            this.centerText = attributeSet.getString(R.styleable.CommonTitleBar_centerText);
            this.centerTextColor = attributeSet.getColor(R.styleable.CommonTitleBar_centerTextColor, Color.parseColor("#333333"));
            this.centerTextSize = attributeSet.getDimension(R.styleable.CommonTitleBar_centerTextSize, (float) ScreenUtils.dp2PxInt(context, 18.0f));
            this.centerTextMarquee = attributeSet.getBoolean(R.styleable.CommonTitleBar_centerTextMarquee, true);
            this.centerSubText = attributeSet.getString(R.styleable.CommonTitleBar_centerSubText);
            this.centerSubTextColor = attributeSet.getColor(R.styleable.CommonTitleBar_centerSubTextColor, Color.parseColor("#666666"));
            this.centerSubTextSize = attributeSet.getDimension(R.styleable.CommonTitleBar_centerSubTextSize, (float) ScreenUtils.dp2PxInt(context, 11.0f));
        } else if (i2 == 2) {
            this.centerSearchEditable = attributeSet.getBoolean(R.styleable.CommonTitleBar_centerSearchEditable, true);
            this.centerSearchBgResource = attributeSet.getResourceId(R.styleable.CommonTitleBar_centerSearchBg, R.drawable.comm_titlebar_search_gray_shape);
            this.centerSearchRightType = attributeSet.getInt(R.styleable.CommonTitleBar_centerSearchRightType, 0);
        } else if (i2 == 3) {
            this.centerCustomViewRes = attributeSet.getResourceId(R.styleable.CommonTitleBar_centerCustomView, 0);
        }
        attributeSet.recycle();
    }

    private void initGlobalViews(Context context) {
        removeAllViews();
        setLayoutParams(new LayoutParams(-1, -2));
        StatusBarUtils.supportTransparentStatusBar();
        int statusBarHeight = StatusBarUtils.getStatusBarHeight(context);
        if (this.fillStatusBar) {
            this.viewStatusBarFill = new View(context);
            this.viewStatusBarFill.setId(StatusBarUtils.generateViewId());
            this.viewStatusBarFill.setBackgroundColor(this.statusBarColor);
            LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, statusBarHeight);
            layoutParams.addRule(10);
            addView(this.viewStatusBarFill, layoutParams);
        }
        this.rlMain = new RelativeLayout(context);
        this.rlMain.setId(StatusBarUtils.generateViewId());
        this.rlMain.setBackgroundColor(this.titleBarColor);
        LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, this.titleBarHeight);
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
            layoutParams2 = new RelativeLayout.LayoutParams(-1, Math.max(1, ScreenUtils.dp2PxInt(context, 0.4f)));
            layoutParams2.addRule(3, this.rlMain.getId());
            addView(this.viewBottomLine, layoutParams2);
        } else if (this.bottomShadowHeight != 0.0f) {
            this.viewBottomShadow = new View(context);
            this.viewBottomShadow.setBackgroundResource(R.drawable.comm_titlebar_bottom_shadow);
            layoutParams2 = new RelativeLayout.LayoutParams(-1, ScreenUtils.dp2PxInt(context, this.bottomShadowHeight));
            layoutParams2.addRule(3, this.rlMain.getId());
            addView(this.viewBottomShadow, layoutParams2);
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
        LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams.addRule(20);
        layoutParams.addRule(15);
        int i = this.leftType;
        int i2;
        if (i == 1) {
            this.tvLeft = new TextView(context);
            this.tvLeft.setId(StatusBarUtils.generateViewId());
            this.tvLeft.setText(this.leftText);
            this.tvLeft.setTextColor(this.leftTextColor);
            this.tvLeft.setTextSize(0, this.leftTextSize);
            this.tvLeft.setGravity(8388627);
            this.tvLeft.setSingleLine(true);
            this.tvLeft.setOnClickListener(this);
            if (this.leftDrawable != null) {
                this.tvLeft.setCompoundDrawablePadding((int) this.leftDrawablePadding);
                if (VERSION.SDK_INT >= 17) {
                    this.tvLeft.setCompoundDrawablesRelativeWithIntrinsicBounds(this.leftDrawable, 0, 0, 0);
                } else {
                    this.tvLeft.setCompoundDrawablesWithIntrinsicBounds(this.leftDrawable, 0, 0, 0);
                }
            }
            context = this.tvLeft;
            i2 = this.PADDING_12;
            context.setPadding(i2, 0, i2, 0);
            this.rlMain.addView(this.tvLeft, layoutParams);
        } else if (i == 2) {
            this.btnLeft = new ImageButton(context);
            this.btnLeft.setId(StatusBarUtils.generateViewId());
            this.btnLeft.setBackgroundColor(0);
            this.btnLeft.setImageResource(this.leftImageResource);
            context = this.btnLeft;
            i2 = this.PADDING_12;
            context.setPadding(i2, 0, i2, 0);
            this.btnLeft.setOnClickListener(this);
            this.rlMain.addView(this.btnLeft, layoutParams);
        } else if (i == 3) {
            this.viewCustomLeft = LayoutInflater.from(context).inflate(this.leftCustomViewRes, this.rlMain, false);
            if (this.viewCustomLeft.getId() == -1) {
                this.viewCustomLeft.setId(StatusBarUtils.generateViewId());
            }
            this.rlMain.addView(this.viewCustomLeft, layoutParams);
        }
    }

    private void initMainRightViews(Context context) {
        LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams.addRule(21);
        layoutParams.addRule(15);
        int i = this.rightType;
        int i2;
        if (i == 1) {
            this.tvRight = new TextView(context);
            this.tvRight.setId(StatusBarUtils.generateViewId());
            this.tvRight.setText(this.rightText);
            this.tvRight.setTextColor(this.rightTextColor);
            this.tvRight.setTextSize(0, this.rightTextSize);
            this.tvRight.setGravity(8388629);
            this.tvRight.setSingleLine(true);
            context = this.tvRight;
            i2 = this.PADDING_12;
            context.setPadding(i2, 0, i2, 0);
            this.tvRight.setOnClickListener(this);
            this.rlMain.addView(this.tvRight, layoutParams);
        } else if (i == 2) {
            this.btnRight = new ImageButton(context);
            this.btnRight.setId(StatusBarUtils.generateViewId());
            this.btnRight.setImageResource(this.rightImageResource);
            this.btnRight.setBackgroundColor(0);
            this.btnRight.setScaleType(ScaleType.CENTER_INSIDE);
            context = this.btnRight;
            i2 = this.PADDING_12;
            context.setPadding(i2, 0, i2, 0);
            this.btnRight.setOnClickListener(this);
            this.rlMain.addView(this.btnRight, layoutParams);
        } else if (i == 3) {
            this.viewCustomRight = LayoutInflater.from(context).inflate(this.rightCustomViewRes, this.rlMain, false);
            if (this.viewCustomRight.getId() == -1) {
                this.viewCustomRight.setId(StatusBarUtils.generateViewId());
            }
            this.rlMain.addView(this.viewCustomRight, layoutParams);
        }
    }

    private void initMainCenterViews(Context context) {
        Context context2 = context;
        int i = this.centerType;
        LayoutParams layoutParams;
        LayoutParams layoutParams2;
        if (i == 1) {
            r0.llMainCenter = new LinearLayout(context2);
            r0.llMainCenter.setId(StatusBarUtils.generateViewId());
            r0.llMainCenter.setGravity(17);
            r0.llMainCenter.setOrientation(1);
            r0.llMainCenter.setOnClickListener(r0);
            layoutParams = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams.setMarginStart(r0.PADDING_12);
            layoutParams.setMarginEnd(r0.PADDING_12);
            layoutParams.addRule(13);
            r0.rlMain.addView(r0.llMainCenter, layoutParams);
            r0.tvCenter = new TextView(context2);
            r0.tvCenter.setText(r0.centerText);
            r0.tvCenter.setTextColor(r0.centerTextColor);
            r0.tvCenter.setTextSize(0, r0.centerTextSize);
            r0.tvCenter.setGravity(17);
            r0.tvCenter.setSingleLine(true);
            TextView textView = r0.tvCenter;
            double d = (double) (ScreenUtils.getScreenPixelSize(context)[0] * 3);
            Double.isNaN(d);
            textView.setMaxWidth((int) (d / 5.0d));
            if (r0.centerTextMarquee) {
                r0.tvCenter.setEllipsize(TruncateAt.MARQUEE);
                r0.tvCenter.setMarqueeRepeatLimit(-1);
                r0.tvCenter.requestFocus();
                r0.tvCenter.setSelected(true);
            }
            r0.llMainCenter.addView(r0.tvCenter, new LinearLayout.LayoutParams(-2, -2));
            r0.progressCenter = new ProgressBar(context2);
            r0.progressCenter.setIndeterminateDrawable(getResources().getDrawable(R.drawable.comm_titlebar_progress_draw));
            r0.progressCenter.setVisibility(8);
            i = ScreenUtils.dp2PxInt(context2, 18.0f);
            layoutParams2 = new RelativeLayout.LayoutParams(i, i);
            layoutParams2.addRule(15);
            layoutParams2.addRule(16, r0.llMainCenter.getId());
            r0.rlMain.addView(r0.progressCenter, layoutParams2);
            r0.tvCenterSub = new TextView(context2);
            r0.tvCenterSub.setText(r0.centerSubText);
            r0.tvCenterSub.setTextColor(r0.centerSubTextColor);
            r0.tvCenterSub.setTextSize(0, r0.centerSubTextSize);
            r0.tvCenterSub.setGravity(17);
            r0.tvCenterSub.setSingleLine(true);
            if (TextUtils.isEmpty(r0.centerSubText)) {
                r0.tvCenterSub.setVisibility(8);
            }
            r0.llMainCenter.addView(r0.tvCenterSub, new LinearLayout.LayoutParams(-2, -2));
        } else if (i == 2) {
            r0.rlMainCenterSearch = new RelativeLayout(context2);
            r0.rlMainCenterSearch.setBackgroundResource(r0.centerSearchBgResource);
            layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.topMargin = ScreenUtils.dp2PxInt(context2, 7.0f);
            layoutParams.bottomMargin = ScreenUtils.dp2PxInt(context2, 7.0f);
            int i2 = r0.leftType;
            if (i2 == 1) {
                layoutParams.addRule(17, r0.tvLeft.getId());
                layoutParams.setMarginStart(r0.PADDING_5);
            } else if (i2 == 2) {
                layoutParams.addRule(17, r0.btnLeft.getId());
                layoutParams.setMarginStart(r0.PADDING_5);
            } else if (i2 == 3) {
                layoutParams.addRule(17, r0.viewCustomLeft.getId());
                layoutParams.setMarginStart(r0.PADDING_5);
            } else {
                layoutParams.setMarginStart(r0.PADDING_12);
            }
            i2 = r0.rightType;
            if (i2 == 1) {
                layoutParams.addRule(16, r0.tvRight.getId());
                layoutParams.setMarginEnd(r0.PADDING_5);
            } else if (i2 == 2) {
                layoutParams.addRule(16, r0.btnRight.getId());
                layoutParams.setMarginEnd(r0.PADDING_5);
            } else if (i2 == 3) {
                layoutParams.addRule(16, r0.viewCustomRight.getId());
                layoutParams.setMarginEnd(r0.PADDING_5);
            } else {
                layoutParams.setMarginEnd(r0.PADDING_12);
            }
            r0.rlMain.addView(r0.rlMainCenterSearch, layoutParams);
            r0.ivSearch = new ImageView(context2);
            r0.ivSearch.setId(StatusBarUtils.generateViewId());
            r0.ivSearch.setOnClickListener(r0);
            i = ScreenUtils.dp2PxInt(context2, 15.0f);
            layoutParams2 = new RelativeLayout.LayoutParams(i, i);
            layoutParams2.addRule(15);
            layoutParams2.addRule(20);
            layoutParams2.setMarginStart(r0.PADDING_12);
            r0.rlMainCenterSearch.addView(r0.ivSearch, layoutParams2);
            r0.ivSearch.setImageResource(R.drawable.comm_titlebar_search_normal);
            r0.ivVoice = new ImageView(context2);
            r0.ivVoice.setId(StatusBarUtils.generateViewId());
            r0.ivVoice.setOnClickListener(r0);
            layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(15);
            layoutParams.addRule(21);
            layoutParams.setMarginEnd(r0.PADDING_12);
            r0.rlMainCenterSearch.addView(r0.ivVoice, layoutParams);
            if (r0.centerSearchRightType == 0) {
                r0.ivVoice.setImageResource(R.drawable.comm_titlebar_voice);
            } else {
                r0.ivVoice.setImageResource(R.drawable.comm_titlebar_delete_normal);
                r0.ivVoice.setVisibility(8);
            }
            r0.etSearchHint = new EditText(context2);
            r0.etSearchHint.setBackgroundColor(0);
            r0.etSearchHint.setGravity(8388627);
            r0.etSearchHint.setHint(getResources().getString(R.string.titlebar_search_hint));
            r0.etSearchHint.setTextColor(Color.parseColor("#666666"));
            r0.etSearchHint.setHintTextColor(Color.parseColor("#999999"));
            r0.etSearchHint.setTextSize(0, (float) ScreenUtils.dp2PxInt(context2, 14.0f));
            EditText editText = r0.etSearchHint;
            i = r0.PADDING_5;
            editText.setPadding(i, 0, i, 0);
            if (!r0.centerSearchEditable) {
                r0.etSearchHint.setCursorVisible(false);
                r0.etSearchHint.clearFocus();
                r0.etSearchHint.setFocusable(false);
                r0.etSearchHint.setOnClickListener(r0);
            }
            r0.etSearchHint.setCursorVisible(false);
            r0.etSearchHint.setSingleLine(true);
            r0.etSearchHint.setEllipsize(TruncateAt.END);
            r0.etSearchHint.setImeOptions(3);
            r0.etSearchHint.addTextChangedListener(r0.centerSearchWatcher);
            r0.etSearchHint.setOnFocusChangeListener(r0.focusChangeListener);
            r0.etSearchHint.setOnEditorActionListener(r0.editorActionListener);
            r0.etSearchHint.setOnClickListener(new OnClickListener() {
                public void onClick(View view) {
                    CommonTitleBar.this.etSearchHint.setCursorVisible(true);
                }
            });
            r1 = new RelativeLayout.LayoutParams(-1, -1);
            r1.addRule(17, r0.ivSearch.getId());
            r1.addRule(16, r0.ivVoice.getId());
            r1.addRule(15);
            r1.setMarginStart(r0.PADDING_5);
            r1.setMarginEnd(r0.PADDING_5);
            r0.rlMainCenterSearch.addView(r0.etSearchHint, r1);
        } else if (i == 3) {
            r0.centerCustomView = LayoutInflater.from(context).inflate(r0.centerCustomViewRes, r0.rlMain, false);
            if (r0.centerCustomView.getId() == -1) {
                r0.centerCustomView.setId(StatusBarUtils.generateViewId());
            }
            r1 = new RelativeLayout.LayoutParams(-2, -1);
            r1.setMarginStart(r0.PADDING_12);
            r1.setMarginEnd(r0.PADDING_12);
            r1.addRule(13);
            r0.rlMain.addView(r0.centerCustomView, r1);
        }
    }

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
        return activity != null ? activity.getWindow() : null;
    }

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
            } else {
                if (!view.equals(this.etSearchHint)) {
                    if (!view.equals(this.ivSearch)) {
                        if (view.equals(this.ivVoice)) {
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
                this.listener.onClicked(view, 5, null);
            }
        }
    }

    public void setBackgroundColor(int i) {
        View view = this.viewStatusBarFill;
        if (view != null) {
            view.setBackgroundColor(i);
        }
        this.rlMain.setBackgroundColor(i);
    }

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
            view.setVisibility(z ? false : true);
        }
    }

    public void toggleStatusBarMode() {
        Window window = getWindow();
        if (window != null) {
            StatusBarUtils.transparentStatusBar(window);
            if (this.statusBarMode == 0) {
                this.statusBarMode = 1;
                StatusBarUtils.setLightMode(window);
            } else {
                this.statusBarMode = 0;
                StatusBarUtils.setDarkMode(window);
            }
        }
    }

    public void setStatusBarMode(boolean z) {
        Window window = getWindow();
        if (window != null) {
            if (z) {
                this.statusBarMode = true;
                StatusBarUtils.setLightMode(window);
            } else {
                this.statusBarMode = false;
                StatusBarUtils.setDarkMode(window);
            }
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
        LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams.addRule(20);
        layoutParams.addRule(15);
        this.rlMain.addView(view, layoutParams);
    }

    public void setCenterView(View view) {
        if (view.getId() == -1) {
            view.setId(StatusBarUtils.generateViewId());
        }
        LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams.addRule(13);
        layoutParams.addRule(15);
        this.rlMain.addView(view, layoutParams);
    }

    public void setRightView(View view) {
        if (view.getId() == -1) {
            view.setId(StatusBarUtils.generateViewId());
        }
        LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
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
        if (this.centerSearchEditable && z) {
            this.etSearchHint.setFocusable(true);
            this.etSearchHint.setFocusableInTouchMode(true);
            this.etSearchHint.requestFocus();
            ScreenUtils.showSoftInputKeyBoard(getContext(), this.etSearchHint);
            return;
        }
        ScreenUtils.hideSoftInputKeyBoard(getContext(), this.etSearchHint);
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
