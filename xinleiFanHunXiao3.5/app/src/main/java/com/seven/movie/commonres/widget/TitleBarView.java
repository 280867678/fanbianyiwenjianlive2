package com.seven.movie.commonres.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.common.use.util.StringUtils;
import com.google.android.material.badge.BadgeDrawable;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.widget.TitleTheme;
import com.seven.movie.commonres.widget.badgeview.QBadgeView;
import com.wuhenzhizao.titlebar.widget.CommonTitleBar;

/* loaded from: classes10.dex */
public class TitleBarView implements TitleTheme {
    public static final int GREY = 2;
    public static final int TRANSPARENT = 3;
    public static final int WHITE = 1;
    private boolean isImmersive;
    private boolean isLine;
    private int leftResId;
    private CommonTitleBar mCommonTitleBar;
    private Context mContext;
    private boolean mHasBack;
    private String mRightTxt;
    private String mTitle;
    private TitleTheme.TitleThemeClick mTitleThemeClick;
    private View mTvDiv;
    private QBadgeView qBadgeView;
    private Drawable rightDrawable;
    private Drawable rightDrawable2;
    private int rightTextColor;
    private View title;
    private int titleBarbg;
    private int titleColor;
    private boolean hasTitle = true;
    private int type = 1;
    private boolean isLight = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$provideTitleBarView$0(View view) {
    }

    public TitleBarView(Context context) {
        this.mContext = context;
    }

    @Override // com.seven.movie.commonres.widget.TitleTheme
    public View provideTitleBarView() {
        if (!this.hasTitle) {
            return null;
        }
        this.title = LayoutInflater.from(this.mContext).inflate(C4053R.C4060layout.common_title, (ViewGroup) null);
        this.mCommonTitleBar = (CommonTitleBar) this.title.findViewById(C4053R.C4058id.titlebar);
        this.mTvDiv = this.title.findViewById(C4053R.C4058id.tv_div);
        this.title.setOnClickListener($$Lambda$TitleBarView$jx9OSTL4bDEvuwwFlaetN0R3oFM.INSTANCE);
        new TitleBuilder().setmTitle(this.mTitle).setmRightTxt(this.mRightTxt).setImmersive(this.isImmersive).setmHasBack(this.mHasBack).setTitleColor(this.titleColor).setRightTextColor(this.rightTextColor).setTitleBarbg(this.titleBarbg).setLeftResId(this.leftResId).isLight(this.isLight).isLine(this.isLine).build(this.mCommonTitleBar);
        return this.title;
    }

    @Override // com.seven.movie.commonres.widget.TitleTheme
    public void hasNoTitle() {
        this.hasTitle = false;
    }

    @Override // com.seven.movie.commonres.widget.TitleTheme
    public void hasOnlyTitle(String str) {
        this.mTitle = str;
    }

    @Override // com.seven.movie.commonres.widget.TitleTheme
    public void hasBackAndTitle(String str) {
        this.mTitle = str;
        this.mHasBack = true;
    }

    @Override // com.seven.movie.commonres.widget.TitleTheme
    public void hasBackAndTitleAndRTxt(String str, String str2) {
        this.mTitle = str;
        this.mHasBack = true;
        this.mRightTxt = str2;
    }

    @Override // com.seven.movie.commonres.widget.TitleTheme
    public void hasTitleAndRTxt(String str, String str2) {
        this.mTitle = str;
        this.mHasBack = false;
        this.mRightTxt = str2;
    }

    @Override // com.seven.movie.commonres.widget.TitleTheme
    public void updateRightTxt(String str) {
        this.mCommonTitleBar.getRightTextView().setText(str);
    }

    @Override // com.seven.movie.commonres.widget.TitleTheme
    public void updateRightTxtColor(int i) {
        this.mCommonTitleBar.getRightTextView().setTextColor(ArmsUtils.getColor(this.mContext, i));
    }

    @Override // com.seven.movie.commonres.widget.TitleTheme
    public void updateTitle(String str) {
        this.mCommonTitleBar.getCenterTextView().setText(StringUtils.emptyString(str));
    }

    @Override // com.seven.movie.commonres.widget.TitleTheme
    public void updateLeftRes(int i) {
        this.mCommonTitleBar.getLeftImageButton().setImageResource(i);
    }

    @Override // com.seven.movie.commonres.widget.TitleTheme
    public int getTitleHeight() {
        return this.mCommonTitleBar.getMeasuredHeight();
    }

    @Override // com.seven.movie.commonres.widget.TitleTheme
    public void updateRightTextAndDrawable(String str, Drawable drawable) {
        this.mCommonTitleBar.getRightTextView().setText(str);
        this.mCommonTitleBar.getRightTextView().setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        this.mCommonTitleBar.getRightTextView().setCompoundDrawablePadding(0);
    }

    @Override // com.seven.movie.commonres.widget.TitleTheme
    public void setTitleThemeClick(TitleTheme.TitleThemeClick titleThemeClick) {
        this.mTitleThemeClick = titleThemeClick;
    }

    @Override // com.seven.movie.commonres.widget.TitleTheme
    public void setRightTxtDrawable(Drawable drawable) {
        this.rightDrawable = drawable;
    }

    @Override // com.seven.movie.commonres.widget.TitleTheme
    public void setRightTxtDrawable2(Drawable drawable) {
        this.rightDrawable2 = drawable;
    }

    @Override // com.seven.movie.commonres.widget.TitleTheme
    public void hideRightTxt() {
        this.mCommonTitleBar.getRightTextView().setVisibility(4);
    }

    @Override // com.seven.movie.commonres.widget.TitleTheme
    public void setImmersiveTitle() {
        this.isImmersive = true;
    }

    @Override // com.seven.movie.commonres.widget.TitleTheme
    public void setTitleColor(int i) {
        this.titleColor = i;
    }

    @Override // com.seven.movie.commonres.widget.TitleTheme
    public void setRightTextColor(int i) {
        this.rightTextColor = i;
    }

    @Override // com.seven.movie.commonres.widget.TitleTheme
    public void setTitleBarBg(int i) {
        this.titleBarbg = i;
    }

    @Override // com.seven.movie.commonres.widget.TitleTheme
    public void setLeftResId(int i) {
        this.leftResId = i;
    }

    @Override // com.seven.movie.commonres.widget.TitleTheme
    public void chooseWhiteTheme() {
        this.type = 1;
    }

    @Override // com.seven.movie.commonres.widget.TitleTheme
    public void chooseGreyTheme() {
        this.type = 2;
    }

    @Override // com.seven.movie.commonres.widget.TitleTheme
    public void chooseTransparentTheme() {
        this.type = 3;
    }

    @Override // com.seven.movie.commonres.widget.TitleTheme
    public void isLight(boolean z) {
        this.isLight = z;
    }

    @Override // com.seven.movie.commonres.widget.TitleTheme
    public void isLine(boolean z) {
        this.isLine = z;
    }

    @Override // com.seven.movie.commonres.widget.TitleTheme
    public void upDataTitleBg(int i) {
        this.mCommonTitleBar.setBackgroundColor(ArmsUtils.getColor(this.mContext, i));
    }

    @Override // com.seven.movie.commonres.widget.TitleTheme
    public void upDataTitleResIdBg(int i) {
        this.mCommonTitleBar.setBackgroundResource(i);
    }

    @Override // com.seven.movie.commonres.widget.TitleTheme
    public void setRightRedPoint(int i) {
        if (this.qBadgeView == null) {
            this.qBadgeView = new QBadgeView(this.mContext);
        }
        this.qBadgeView.bindTarget(this.mCommonTitleBar.getRightTextView()).setBadgeGravity(BadgeDrawable.TOP_END).setBadgeTextSize(10.0f, true).setGravityOffset(3.0f, 0.0f, true).setBadgeNumber(i);
    }

    @Override // com.seven.movie.commonres.widget.TitleTheme
    public void showRightText(boolean z) {
        this.mCommonTitleBar.getRightTextView().setVisibility(z ? 0 : 8);
    }

    /* loaded from: classes10.dex */
    class TitleBuilder {
        private boolean isImmersive;
        private boolean isLight;
        private boolean isLine;
        private int leftResId;
        private boolean mHasBack;
        private String mRightTxt;
        private String mTitle;
        private int rightTextColor;
        private int titleBarbg;
        private int titleColor;

        TitleBuilder() {
        }

        public TitleBuilder setmTitle(String str) {
            this.mTitle = str;
            return this;
        }

        public TitleBuilder setmRightTxt(String str) {
            this.mRightTxt = str;
            return this;
        }

        public TitleBuilder setmHasBack(boolean z) {
            this.mHasBack = z;
            return this;
        }

        public TitleBuilder setImmersive(boolean z) {
            this.isImmersive = z;
            return this;
        }

        public TitleBuilder setTitleColor(int i) {
            this.titleColor = i;
            return this;
        }

        public TitleBuilder setRightTextColor(int i) {
            this.rightTextColor = i;
            return this;
        }

        public TitleBuilder setTitleBarbg(int i) {
            this.titleBarbg = i;
            return this;
        }

        public TitleBuilder setLeftResId(int i) {
            this.leftResId = i;
            return this;
        }

        public TitleBuilder isLight(boolean z) {
            this.isLight = z;
            return this;
        }

        public TitleBuilder isLine(boolean z) {
            this.isLine = z;
            return this;
        }

        public void build(final CommonTitleBar commonTitleBar) {
            commonTitleBar.getCenterTextView().setTypeface(Typeface.DEFAULT_BOLD);
            commonTitleBar.getRightTextView().setTextSize(1, 14.0f);
            if (StringUtils.isNotEmpty(this.mTitle)) {
                commonTitleBar.getCenterTextView().setText(this.mTitle);
            }
            int i = 0;
            if (StringUtils.isNotEmpty(this.mRightTxt)) {
                commonTitleBar.getRightTextView().setText(this.mRightTxt);
                if (TitleBarView.this.rightDrawable != null) {
                    commonTitleBar.getRightTextView().setCompoundDrawablesWithIntrinsicBounds(TitleBarView.this.rightDrawable, (Drawable) null, (Drawable) null, (Drawable) null);
                    commonTitleBar.getRightTextView().setCompoundDrawablePadding(10);
                }
                if (TitleBarView.this.rightDrawable2 != null) {
                    commonTitleBar.getRightTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, TitleBarView.this.rightDrawable2, (Drawable) null);
                    commonTitleBar.getRightTextView().setCompoundDrawablePadding(0);
                }
            }
            if (this.mHasBack) {
                commonTitleBar.getLeftImageButton().setImageResource(C4053R.mipmap.common_nav_back_white);
            }
            if (this.isImmersive) {
                commonTitleBar.setTitleBarColor(ArmsUtils.getColor(TitleBarView.this.mContext, C4053R.C4056color.black_transparent_0));
                commonTitleBar.setStatusBarColor(ArmsUtils.getColor(TitleBarView.this.mContext, C4053R.C4056color.black_transparent_0));
            }
            if (this.leftResId != 0) {
                commonTitleBar.getLeftImageButton().setImageResource(this.leftResId);
            }
            if (this.titleColor != 0) {
                commonTitleBar.getCenterTextView().setTextColor(ArmsUtils.getColor(TitleBarView.this.mContext, this.titleColor));
            }
            if (this.rightTextColor != 0) {
                commonTitleBar.getRightTextView().setTextColor(ArmsUtils.getColor(TitleBarView.this.mContext, this.rightTextColor));
            }
            if (this.titleBarbg != 0) {
                commonTitleBar.setBackgroundColor(ArmsUtils.getColor(TitleBarView.this.mContext, this.titleBarbg));
            }
            TitleBarView.this.mTvDiv.setVisibility(this.isLine ? 0 : 8);
            commonTitleBar.setStatusBarMode(this.isLight);
            if (TitleBarView.this.type == 1) {
                if (this.mHasBack) {
                    commonTitleBar.getLeftImageButton().setImageResource(C4053R.mipmap.common_nav_back_black);
                }
                commonTitleBar.getCenterTextView().setTextColor(ArmsUtils.getColor(TitleBarView.this.mContext, C4053R.C4056color.text_title));
                commonTitleBar.getRightTextView().setTextColor(ArmsUtils.getColor(TitleBarView.this.mContext, C4053R.C4056color.text_title));
                commonTitleBar.setBackgroundColor(ArmsUtils.getColor(TitleBarView.this.mContext, C4053R.C4056color.public_white));
                commonTitleBar.setStatusBarMode(false);
                View view = TitleBarView.this.mTvDiv;
                if (!this.isLine) {
                    i = 8;
                }
                view.setVisibility(i);
                ImmersionBar.with(AppManager.getAppManager().getTopActivity()).statusBarDarkFont(true, 0.2f).init();
            } else if (TitleBarView.this.type == 2) {
                if (this.mHasBack) {
                    commonTitleBar.getLeftImageButton().setImageResource(C4053R.mipmap.common_nav_back_black);
                }
                commonTitleBar.getCenterTextView().setTextColor(ArmsUtils.getColor(TitleBarView.this.mContext, C4053R.C4056color.text_title));
                commonTitleBar.getRightTextView().setTextColor(ArmsUtils.getColor(TitleBarView.this.mContext, C4053R.C4056color.text_title));
                commonTitleBar.setBackgroundColor(ArmsUtils.getColor(TitleBarView.this.mContext, C4053R.C4056color.bg_color));
                commonTitleBar.setStatusBarMode(false);
                ImmersionBar.with(AppManager.getAppManager().getTopActivity()).statusBarDarkFont(true, 0.2f).init();
            } else if (TitleBarView.this.type == 3) {
                if (this.mHasBack) {
                    commonTitleBar.getLeftImageButton().setImageResource(C4053R.mipmap.common_nav_back_white);
                }
                commonTitleBar.getCenterTextView().setTextColor(ArmsUtils.getColor(TitleBarView.this.mContext, C4053R.C4056color.public_white));
                commonTitleBar.getRightTextView().setTextColor(ArmsUtils.getColor(TitleBarView.this.mContext, C4053R.C4056color.public_white));
            }
            commonTitleBar.setListener(new CommonTitleBar.OnTitleBarListener() { // from class: com.seven.movie.commonres.widget.TitleBarView.TitleBuilder.1
                @Override // com.wuhenzhizao.titlebar.widget.CommonTitleBar.OnTitleBarListener
                public void onClicked(View view2, int i2, String str) {
                    if (i2 == 2) {
                        if (TitleBarView.this.mTitleThemeClick != null) {
                            TitleBarView.this.mTitleThemeClick.onLeftClick();
                        }
                    } else if (i2 == 3) {
                        if (TitleBarView.this.mTitleThemeClick != null) {
                            TitleBarView.this.mTitleThemeClick.onRightClick();
                        }
                        if (TitleBarView.this.mTitleThemeClick != null) {
                            TitleBarView.this.mTitleThemeClick.onRightClick(commonTitleBar.getRightTextView());
                        }
                    }
                }
            });
        }
    }
}
