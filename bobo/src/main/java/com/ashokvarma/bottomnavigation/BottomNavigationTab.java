package com.ashokvarma.bottomnavigation;

import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.support.annotation.CallSuper;
import android.support.v4.graphics.drawable.DrawableCompat;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

/* access modifiers changed from: package-private */
public abstract class BottomNavigationTab extends FrameLayout {
    protected BadgeItem badgeItem;
    BadgeTextView badgeView;
    View containerView;
    FrameLayout iconContainerView;
    ImageView iconView;
    boolean isActive;
    protected boolean isInActiveIconSet;
    protected boolean isNoTitleMode;
    TextView labelView;
    protected int mActiveColor;
    protected int mActiveWidth;
    protected int mBackgroundColor;
    protected Drawable mCompactIcon;
    protected Drawable mCompactInActiveIcon;
    protected int mInActiveColor;
    protected int mInActiveWidth;
    protected String mLabel;
    protected int mPosition;
    protected int paddingTopActive;
    protected int paddingTopInActive;

    /* access modifiers changed from: protected */
    public abstract void setNoTitleIconContainerParams(FrameLayout.LayoutParams layoutParams);

    /* access modifiers changed from: protected */
    public abstract void setNoTitleIconParams(FrameLayout.LayoutParams layoutParams);

    public BottomNavigationTab(Context context) {
        this(context, null);
    }

    public BottomNavigationTab(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BottomNavigationTab(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isInActiveIconSet = false;
        this.isActive = false;
        init();
    }

    @TargetApi(21)
    public BottomNavigationTab(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.isInActiveIconSet = false;
        this.isActive = false;
        init();
    }

    /* access modifiers changed from: package-private */
    public void init() {
        setLayoutParams(new ViewGroup.LayoutParams(-2, -1));
    }

    public void setIsNoTitleMode(boolean z) {
        this.isNoTitleMode = z;
    }

    public boolean getIsNoTitleMode() {
        return this.isNoTitleMode;
    }

    public void setActiveWidth(int i) {
        this.mActiveWidth = i;
    }

    public void setInactiveWidth(int i) {
        this.mInActiveWidth = i;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.width = this.mInActiveWidth;
        setLayoutParams(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        this.mCompactIcon = DrawableCompat.wrap(drawable);
    }

    public void setInactiveIcon(Drawable drawable) {
        this.mCompactInActiveIcon = DrawableCompat.wrap(drawable);
        this.isInActiveIconSet = true;
    }

    public void setLabel(String str) {
        this.mLabel = str;
        this.labelView.setText(str);
    }

    public void setActiveColor(int i) {
        this.mActiveColor = i;
    }

    public int getActiveColor() {
        return this.mActiveColor;
    }

    public void setInactiveColor(int i) {
        this.mInActiveColor = i;
        this.labelView.setTextColor(i);
    }

    public void setItemBackgroundColor(int i) {
        this.mBackgroundColor = i;
    }

    public void setPosition(int i) {
        this.mPosition = i;
    }

    public void setBadgeItem(BadgeItem badgeItem2) {
        this.badgeItem = badgeItem2;
    }

    public int getPosition() {
        return this.mPosition;
    }

    public void select(boolean z, int i) {
        this.isActive = true;
        ValueAnimator ofInt = ValueAnimator.ofInt(this.containerView.getPaddingTop(), this.paddingTopActive);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            /* class com.ashokvarma.bottomnavigation.BottomNavigationTab.AnonymousClass1 */

            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                BottomNavigationTab.this.containerView.setPadding(BottomNavigationTab.this.containerView.getPaddingLeft(), ((Integer) valueAnimator.getAnimatedValue()).intValue(), BottomNavigationTab.this.containerView.getPaddingRight(), BottomNavigationTab.this.containerView.getPaddingBottom());
            }
        });
        ofInt.setDuration((long) i);
        ofInt.start();
        this.iconView.setSelected(true);
        if (z) {
            this.labelView.setTextColor(this.mActiveColor);
        } else {
            this.labelView.setTextColor(this.mBackgroundColor);
        }
        BadgeItem badgeItem2 = this.badgeItem;
        if (badgeItem2 != null) {
            badgeItem2.select();
        }
    }

    public void unSelect(boolean z, int i) {
        this.isActive = false;
        ValueAnimator ofInt = ValueAnimator.ofInt(this.containerView.getPaddingTop(), this.paddingTopInActive);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            /* class com.ashokvarma.bottomnavigation.BottomNavigationTab.AnonymousClass2 */

            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                BottomNavigationTab.this.containerView.setPadding(BottomNavigationTab.this.containerView.getPaddingLeft(), ((Integer) valueAnimator.getAnimatedValue()).intValue(), BottomNavigationTab.this.containerView.getPaddingRight(), BottomNavigationTab.this.containerView.getPaddingBottom());
            }
        });
        ofInt.setDuration((long) i);
        ofInt.start();
        this.labelView.setTextColor(this.mInActiveColor);
        this.iconView.setSelected(false);
        BadgeItem badgeItem2 = this.badgeItem;
        if (badgeItem2 != null) {
            badgeItem2.unSelect();
        }
    }

    @CallSuper
    public void initialise(boolean z) {
        this.iconView.setSelected(false);
        if (this.isInActiveIconSet) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(new int[]{16842913}, this.mCompactIcon);
            stateListDrawable.addState(new int[]{-16842913}, this.mCompactInActiveIcon);
            stateListDrawable.addState(new int[0], this.mCompactInActiveIcon);
            this.iconView.setImageDrawable(stateListDrawable);
        } else {
            if (z) {
                int i = this.mInActiveColor;
                DrawableCompat.setTintList(this.mCompactIcon, new ColorStateList(new int[][]{new int[]{16842913}, new int[]{-16842913}, new int[0]}, new int[]{this.mActiveColor, i, i}));
            } else {
                int i2 = this.mInActiveColor;
                DrawableCompat.setTintList(this.mCompactIcon, new ColorStateList(new int[][]{new int[]{16842913}, new int[]{-16842913}, new int[0]}, new int[]{this.mBackgroundColor, i2, i2}));
            }
            this.iconView.setImageDrawable(this.mCompactIcon);
        }
        if (this.isNoTitleMode) {
            this.labelView.setVisibility(8);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.iconContainerView.getLayoutParams();
            layoutParams.gravity = 17;
            setNoTitleIconContainerParams(layoutParams);
            this.iconContainerView.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.iconView.getLayoutParams();
            setNoTitleIconParams(layoutParams2);
            this.iconView.setLayoutParams(layoutParams2);
        }
    }
}
