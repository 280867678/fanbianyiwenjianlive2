package com.navigationhybrid;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

public class ReactTabBar extends FrameLayout {
    private Drawable background;
    private FrameLayout mBackgroundView;
    private View mDivider;
    private FrameLayout mReactHolder;
    private boolean mSizeIndeterminate;
    private Drawable shadow;

    public ReactTabBar(Context context) {
        super(context);
        this.shadow = new ColorDrawable(Color.parseColor("#EEEEEE"));
        this.background = new ColorDrawable(-1);
        init();
    }

    public ReactTabBar(Context context, boolean z) {
        super(context);
        this.shadow = new ColorDrawable(Color.parseColor("#EEEEEE"));
        this.background = new ColorDrawable(-1);
        this.mSizeIndeterminate = z;
        init();
    }

    public ReactTabBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        init();
    }

    public ReactTabBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.shadow = new ColorDrawable(Color.parseColor("#EEEEEE"));
        this.background = new ColorDrawable(-1);
        init();
    }

    @TargetApi(21)
    public ReactTabBar(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.shadow = new ColorDrawable(Color.parseColor("#EEEEEE"));
        this.background = new ColorDrawable(-1);
        init();
    }

    private void init() {
        setLayoutParams(new ViewGroup.LayoutParams(new ViewGroup.LayoutParams(-1, -2)));
        View inflate = LayoutInflater.from(getContext()).inflate(this.mSizeIndeterminate ? R.layout.nav_tab_bar_react_indeterminate : R.layout.nav_tab_bar_react, (ViewGroup) this, true);
        this.mBackgroundView = (FrameLayout) inflate.findViewById(R.id.bottom_navigation_bar_background);
        this.mBackgroundView.setBackground(this.background);
        this.mReactHolder = (FrameLayout) inflate.findViewById(R.id.bottom_navigation_bar_react_holder);
        this.mDivider = inflate.findViewById(R.id.bottom_navigation_bar_divider);
        this.mDivider.setBackground(this.shadow);
    }

    public void setShadow(@Nullable Drawable drawable) {
        this.shadow = drawable;
        View view = this.mDivider;
        if (view != null) {
            view.setBackground(drawable);
        }
    }

    public void setRootView(View view) {
        this.mReactHolder.addView(view);
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mReactHolder.removeAllViews();
    }

    public void setTabBarBackground(Drawable drawable) {
        this.background = drawable;
        FrameLayout frameLayout = this.mBackgroundView;
        if (frameLayout != null) {
            frameLayout.setBackground(drawable);
        }
    }
}
