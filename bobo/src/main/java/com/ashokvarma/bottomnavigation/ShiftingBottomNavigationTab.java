package com.ashokvarma.bottomnavigation;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

/* access modifiers changed from: package-private */
public class ShiftingBottomNavigationTab extends BottomNavigationTab {
    public ShiftingBottomNavigationTab(Context context) {
        super(context);
    }

    public ShiftingBottomNavigationTab(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ShiftingBottomNavigationTab(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @TargetApi(21)
    public ShiftingBottomNavigationTab(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    /* access modifiers changed from: package-private */
    @Override // com.ashokvarma.bottomnavigation.BottomNavigationTab
    public void init() {
        this.paddingTopActive = (int) getResources().getDimension(R.dimen.shifting_height_top_padding_active);
        this.paddingTopInActive = (int) getResources().getDimension(R.dimen.shifting_height_top_padding_inactive);
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.shifting_bottom_navigation_item, (ViewGroup) this, true);
        this.containerView = inflate.findViewById(R.id.shifting_bottom_navigation_container);
        this.labelView = (TextView) inflate.findViewById(R.id.shifting_bottom_navigation_title);
        this.iconView = (ImageView) inflate.findViewById(R.id.shifting_bottom_navigation_icon);
        this.iconContainerView = (FrameLayout) inflate.findViewById(R.id.shifting_bottom_navigation_icon_container);
        this.badgeView = (BadgeTextView) inflate.findViewById(R.id.shifting_bottom_navigation_badge);
        super.init();
    }

    @Override // com.ashokvarma.bottomnavigation.BottomNavigationTab
    public void select(boolean z, int i) {
        super.select(z, i);
        ResizeWidthAnimation resizeWidthAnimation = new ResizeWidthAnimation(this, this.mActiveWidth);
        long j = (long) i;
        resizeWidthAnimation.setDuration(j);
        startAnimation(resizeWidthAnimation);
        this.labelView.animate().scaleY(1.0f).scaleX(1.0f).setDuration(j).start();
    }

    @Override // com.ashokvarma.bottomnavigation.BottomNavigationTab
    public void unSelect(boolean z, int i) {
        super.unSelect(z, i);
        ResizeWidthAnimation resizeWidthAnimation = new ResizeWidthAnimation(this, this.mInActiveWidth);
        resizeWidthAnimation.setDuration((long) i);
        startAnimation(resizeWidthAnimation);
        this.labelView.animate().scaleY(0.0f).scaleX(0.0f).setDuration(0).start();
    }

    /* access modifiers changed from: protected */
    @Override // com.ashokvarma.bottomnavigation.BottomNavigationTab
    public void setNoTitleIconContainerParams(FrameLayout.LayoutParams layoutParams) {
        layoutParams.height = getContext().getResources().getDimensionPixelSize(R.dimen.shifting_no_title_icon_container_height);
        layoutParams.width = getContext().getResources().getDimensionPixelSize(R.dimen.shifting_no_title_icon_container_width);
    }

    /* access modifiers changed from: protected */
    @Override // com.ashokvarma.bottomnavigation.BottomNavigationTab
    public void setNoTitleIconParams(FrameLayout.LayoutParams layoutParams) {
        layoutParams.height = getContext().getResources().getDimensionPixelSize(R.dimen.shifting_no_title_icon_height);
        layoutParams.width = getContext().getResources().getDimensionPixelSize(R.dimen.shifting_no_title_icon_width);
    }

    private class ResizeWidthAnimation extends Animation {
        private int mStartWidth;
        private View mView;
        private int mWidth;

        public boolean willChangeBounds() {
            return true;
        }

        ResizeWidthAnimation(View view, int i) {
            this.mView = view;
            this.mWidth = i;
            this.mStartWidth = view.getWidth();
        }

        /* access modifiers changed from: protected */
        public void applyTransformation(float f, Transformation transformation) {
            ViewGroup.LayoutParams layoutParams = this.mView.getLayoutParams();
            int i = this.mStartWidth;
            layoutParams.width = i + ((int) (((float) (this.mWidth - i)) * f));
            this.mView.requestLayout();
        }
    }
}
