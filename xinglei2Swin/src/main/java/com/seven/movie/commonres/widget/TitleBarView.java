package com.seven.movie.commonres.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import com.common.use.util.StringUtils;
import com.google.android.material.badge.BadgeDrawable;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.commonres.R$color;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$mipmap;
import com.seven.movie.commonres.widget.TitleTheme.TitleThemeClick;
import com.seven.movie.commonres.widget.badgeview.QBadgeView;
import com.wuhenzhizao.titlebar.widget.CommonTitleBar;
import com.wuhenzhizao.titlebar.widget.CommonTitleBar.OnTitleBarListener;

public class TitleBarView implements TitleTheme {
    public static final int GREY = 2;
    public static final int TRANSPARENT = 3;
    public static final int WHITE = 1;
    private boolean hasTitle = true;
    private boolean isImmersive;
    private boolean isLight = true;
    private boolean isLine;
    private int leftResId;
    private CommonTitleBar mCommonTitleBar;
    private Context mContext;
    private boolean mHasBack;
    private String mRightTxt;
    private String mTitle;
    private TitleThemeClick mTitleThemeClick;
    private View mTvDiv;
    private QBadgeView qBadgeView;
    private Drawable rightDrawable;
    private Drawable rightDrawable2;
    private int rightTextColor;
    private View title;
    private int titleBarbg;
    private int titleColor;
    private int type = 1;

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
                    commonTitleBar.getRightTextView().setCompoundDrawablesWithIntrinsicBounds(TitleBarView.this.rightDrawable, null, null, null);
                    commonTitleBar.getRightTextView().setCompoundDrawablePadding(10);
                }
                if (TitleBarView.this.rightDrawable2 != null) {
                    commonTitleBar.getRightTextView().setCompoundDrawablesWithIntrinsicBounds(null, null, TitleBarView.this.rightDrawable2, null);
                    commonTitleBar.getRightTextView().setCompoundDrawablePadding(0);
                }
            }
            if (this.mHasBack) {
                commonTitleBar.getLeftImageButton().setImageResource(R$mipmap.common_nav_back_white);
            }
            if (this.isImmersive) {
                commonTitleBar.setTitleBarColor(ArmsUtils.getColor(TitleBarView.this.mContext, R$color.black_transparent_0));
                commonTitleBar.setStatusBarColor(ArmsUtils.getColor(TitleBarView.this.mContext, R$color.black_transparent_0));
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
                    commonTitleBar.getLeftImageButton().setImageResource(R$mipmap.common_nav_back_black);
                }
                commonTitleBar.getCenterTextView().setTextColor(ArmsUtils.getColor(TitleBarView.this.mContext, R$color.text_title));
                commonTitleBar.getRightTextView().setTextColor(ArmsUtils.getColor(TitleBarView.this.mContext, R$color.text_title));
                commonTitleBar.setBackgroundColor(ArmsUtils.getColor(TitleBarView.this.mContext, R$color.public_white));
                commonTitleBar.setStatusBarMode(false);
                View access$300 = TitleBarView.this.mTvDiv;
                if (!this.isLine) {
                    i = 8;
                }
                access$300.setVisibility(i);
                ImmersionBar.with(AppManager.getAppManager().getTopActivity()).statusBarDarkFont(true, 0.2f).init();
            } else if (TitleBarView.this.type == 2) {
                if (this.mHasBack) {
                    commonTitleBar.getLeftImageButton().setImageResource(R$mipmap.common_nav_back_black);
                }
                commonTitleBar.getCenterTextView().setTextColor(ArmsUtils.getColor(TitleBarView.this.mContext, R$color.text_title));
                commonTitleBar.getRightTextView().setTextColor(ArmsUtils.getColor(TitleBarView.this.mContext, R$color.text_title));
                commonTitleBar.setBackgroundColor(ArmsUtils.getColor(TitleBarView.this.mContext, R$color.bg_color));
                commonTitleBar.setStatusBarMode(false);
                ImmersionBar.with(AppManager.getAppManager().getTopActivity()).statusBarDarkFont(true, 0.2f).init();
            } else if (TitleBarView.this.type == 3) {
                if (this.mHasBack) {
                    commonTitleBar.getLeftImageButton().setImageResource(R$mipmap.common_nav_back_white);
                }
                commonTitleBar.getCenterTextView().setTextColor(ArmsUtils.getColor(TitleBarView.this.mContext, R$color.public_white));
                commonTitleBar.getRightTextView().setTextColor(ArmsUtils.getColor(TitleBarView.this.mContext, R$color.public_white));
            }
            commonTitleBar.setListener(new OnTitleBarListener() {
                public void onClicked(View view, int i, String str) {
                    if (i == 2) {
                        if (TitleBarView.this.mTitleThemeClick != null) {
                            TitleBarView.this.mTitleThemeClick.onLeftClick();
                        }
                    } else if (i == 3) {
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

    static /* synthetic */ void lambda$provideTitleBarView$0(View view) {
    }

    public TitleBarView(Context context) {
        this.mContext = context;
    }

    public View provideTitleBarView() {
        if (!this.hasTitle) {
            return null;
        }
        this.title = LayoutInflater.from(this.mContext).inflate(R$layout.common_title, null);
        this.mCommonTitleBar = (CommonTitleBar) this.title.findViewById(R$id.titlebar);
        this.mTvDiv = this.title.findViewById(R$id.tv_div);
        this.title.setOnClickListener(-$$Lambda$TitleBarView$jx9OSTL4bDEvuwwFlaetN0R3oFM.INSTANCE);
        new TitleBuilder().setmTitle(this.mTitle).setmRightTxt(this.mRightTxt).setImmersive(this.isImmersive).setmHasBack(this.mHasBack).setTitleColor(this.titleColor).setRightTextColor(this.rightTextColor).setTitleBarbg(this.titleBarbg).setLeftResId(this.leftResId).isLight(this.isLight).isLine(this.isLine).build(this.mCommonTitleBar);
        return this.title;
    }

    public void hasNoTitle() {
        this.hasTitle = false;
    }

    public void hasOnlyTitle(String str) {
        this.mTitle = str;
    }

    public void hasBackAndTitle(String str) {
        this.mTitle = str;
        this.mHasBack = true;
    }

    public void hasBackAndTitleAndRTxt(String str, String str2) {
        this.mTitle = str;
        this.mHasBack = true;
        this.mRightTxt = str2;
    }

    public void hasTitleAndRTxt(String str, String str2) {
        this.mTitle = str;
        this.mHasBack = null;
        this.mRightTxt = str2;
    }

    public void updateRightTxt(String str) {
        this.mCommonTitleBar.getRightTextView().setText(str);
    }

    public void updateRightTxtColor(int i) {
        this.mCommonTitleBar.getRightTextView().setTextColor(ArmsUtils.getColor(this.mContext, i));
    }

    public void updateTitle(String str) {
        this.mCommonTitleBar.getCenterTextView().setText(StringUtils.emptyString(str));
    }

    public void updateLeftRes(int i) {
        this.mCommonTitleBar.getLeftImageButton().setImageResource(i);
    }

    public int getTitleHeight() {
        return this.mCommonTitleBar.getMeasuredHeight();
    }

    public void updateRightTextAndDrawable(String str, Drawable drawable) {
        this.mCommonTitleBar.getRightTextView().setText(str);
        this.mCommonTitleBar.getRightTextView().setCompoundDrawablesWithIntrinsicBounds(drawable, null, null, null);
        this.mCommonTitleBar.getRightTextView().setCompoundDrawablePadding(null);
    }

    public void setTitleThemeClick(TitleThemeClick titleThemeClick) {
        this.mTitleThemeClick = titleThemeClick;
    }

    public void setRightTxtDrawable(Drawable drawable) {
        this.rightDrawable = drawable;
    }

    public void setRightTxtDrawable2(Drawable drawable) {
        this.rightDrawable2 = drawable;
    }

    public void hideRightTxt() {
        this.mCommonTitleBar.getRightTextView().setVisibility(4);
    }

    public void setImmersiveTitle() {
        this.isImmersive = true;
    }

    public void setTitleColor(int i) {
        this.titleColor = i;
    }

    public void setRightTextColor(int i) {
        this.rightTextColor = i;
    }

    public void setTitleBarBg(int i) {
        this.titleBarbg = i;
    }

    public void setLeftResId(int i) {
        this.leftResId = i;
    }

    public void chooseWhiteTheme() {
        this.type = 1;
    }

    public void chooseGreyTheme() {
        this.type = 2;
    }

    public void chooseTransparentTheme() {
        this.type = 3;
    }

    public void isLight(boolean z) {
        this.isLight = z;
    }

    public void isLine(boolean z) {
        this.isLine = z;
    }

    public void upDataTitleBg(int i) {
        this.mCommonTitleBar.setBackgroundColor(ArmsUtils.getColor(this.mContext, i));
    }

    public void upDataTitleResIdBg(int i) {
        this.mCommonTitleBar.setBackgroundResource(i);
    }

    public void setRightRedPoint(int i) {
        if (this.qBadgeView == null) {
            this.qBadgeView = new QBadgeView(this.mContext);
        }
        this.qBadgeView.bindTarget(this.mCommonTitleBar.getRightTextView()).setBadgeGravity(BadgeDrawable.TOP_END).setBadgeTextSize(10.0f, true).setGravityOffset(3.0f, 0.0f, true).setBadgeNumber(i);
    }

    public void showRightText(boolean z) {
        this.mCommonTitleBar.getRightTextView().setVisibility(z ? false : true);
    }
}
