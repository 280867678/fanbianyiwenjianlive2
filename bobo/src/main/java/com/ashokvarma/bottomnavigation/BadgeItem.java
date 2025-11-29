package com.ashokvarma.bottomnavigation;

import android.support.v4.view.ViewCompat;
import android.support.v4.view.ViewPropertyAnimatorCompat;
import android.support.v4.view.ViewPropertyAnimatorListener;
import android.view.View;
import android.widget.FrameLayout;
import com.ashokvarma.bottomnavigation.BadgeItem;
import java.lang.ref.WeakReference;

/* access modifiers changed from: package-private */
public abstract class BadgeItem<T extends BadgeItem<T>> {
    private int mAnimationDuration = 200;
    private int mGravity = 8388661;
    private boolean mHideOnSelect;
    private boolean mIsHidden = false;
    private WeakReference<BadgeTextView> mTextViewRef;

    /* access modifiers changed from: package-private */
    public abstract void bindToBottomTabInternal(BottomNavigationTab bottomNavigationTab);

    /* access modifiers changed from: package-private */
    public abstract T getSubInstance();

    BadgeItem() {
    }

    public T setGravity(int i) {
        this.mGravity = i;
        if (isWeakReferenceValid()) {
            BadgeTextView badgeTextView = this.mTextViewRef.get();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) badgeTextView.getLayoutParams();
            layoutParams.gravity = i;
            badgeTextView.setLayoutParams(layoutParams);
        }
        return getSubInstance();
    }

    public T setHideOnSelect(boolean z) {
        this.mHideOnSelect = z;
        return getSubInstance();
    }

    public T setAnimationDuration(int i) {
        this.mAnimationDuration = i;
        return getSubInstance();
    }

    /* access modifiers changed from: package-private */
    public void bindToBottomTab(BottomNavigationTab bottomNavigationTab) {
        bottomNavigationTab.badgeView.clearPrevious();
        if (bottomNavigationTab.badgeItem != null) {
            bottomNavigationTab.badgeItem.setTextView(null);
        }
        bottomNavigationTab.setBadgeItem(this);
        setTextView(bottomNavigationTab.badgeView);
        bindToBottomTabInternal(bottomNavigationTab);
        bottomNavigationTab.badgeView.setVisibility(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) bottomNavigationTab.badgeView.getLayoutParams();
        layoutParams.gravity = getGravity();
        bottomNavigationTab.badgeView.setLayoutParams(layoutParams);
        if (isHidden()) {
            hide();
        }
    }

    private T setTextView(BadgeTextView badgeTextView) {
        this.mTextViewRef = new WeakReference<>(badgeTextView);
        return getSubInstance();
    }

    /* access modifiers changed from: package-private */
    public int getGravity() {
        return this.mGravity;
    }

    /* access modifiers changed from: package-private */
    public boolean isHideOnSelect() {
        return this.mHideOnSelect;
    }

    /* access modifiers changed from: package-private */
    public WeakReference<BadgeTextView> getTextView() {
        return this.mTextViewRef;
    }

    /* access modifiers changed from: package-private */
    public boolean isWeakReferenceValid() {
        WeakReference<BadgeTextView> weakReference = this.mTextViewRef;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    /* access modifiers changed from: package-private */
    public void select() {
        if (this.mHideOnSelect) {
            hide(true);
        }
    }

    /* access modifiers changed from: package-private */
    public void unSelect() {
        if (this.mHideOnSelect) {
            show(true);
        }
    }

    public T toggle() {
        return toggle(true);
    }

    public T toggle(boolean z) {
        if (this.mIsHidden) {
            return show(z);
        }
        return hide(z);
    }

    public T show() {
        return show(true);
    }

    public T show(boolean z) {
        this.mIsHidden = false;
        if (isWeakReferenceValid()) {
            BadgeTextView badgeTextView = this.mTextViewRef.get();
            if (z) {
                badgeTextView.setScaleX(0.0f);
                badgeTextView.setScaleY(0.0f);
                badgeTextView.setVisibility(0);
                ViewPropertyAnimatorCompat animate = ViewCompat.animate(badgeTextView);
                animate.cancel();
                animate.setDuration((long) this.mAnimationDuration);
                animate.scaleX(1.0f).scaleY(1.0f);
                animate.setListener(null);
                animate.start();
            } else {
                badgeTextView.setScaleX(1.0f);
                badgeTextView.setScaleY(1.0f);
                badgeTextView.setVisibility(0);
            }
        }
        return getSubInstance();
    }

    public T hide() {
        return hide(true);
    }

    public T hide(boolean z) {
        this.mIsHidden = true;
        if (isWeakReferenceValid()) {
            BadgeTextView badgeTextView = this.mTextViewRef.get();
            if (z) {
                ViewPropertyAnimatorCompat animate = ViewCompat.animate(badgeTextView);
                animate.cancel();
                animate.setDuration((long) this.mAnimationDuration);
                animate.scaleX(0.0f).scaleY(0.0f);
                animate.setListener(new ViewPropertyAnimatorListener() {
                    /* class com.ashokvarma.bottomnavigation.BadgeItem.AnonymousClass1 */

                    @Override // android.support.v4.view.ViewPropertyAnimatorListener
                    public void onAnimationStart(View view) {
                    }

                    @Override // android.support.v4.view.ViewPropertyAnimatorListener
                    public void onAnimationEnd(View view) {
                        view.setVisibility(8);
                    }

                    @Override // android.support.v4.view.ViewPropertyAnimatorListener
                    public void onAnimationCancel(View view) {
                        view.setVisibility(8);
                    }
                });
                animate.start();
            } else {
                badgeTextView.setVisibility(8);
            }
        }
        return getSubInstance();
    }

    public boolean isHidden() {
        return this.mIsHidden;
    }
}
