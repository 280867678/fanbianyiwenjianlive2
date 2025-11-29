package com.ashokvarma.bottomnavigation;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.support.annotation.ColorRes;
import android.support.annotation.Nullable;
import android.support.v4.content.ContextCompat;
import android.support.v4.internal.view.SupportMenu;
import android.text.TextUtils;

public class TextBadgeItem extends BadgeItem<TextBadgeItem> {
    private int mBackgroundColor = SupportMenu.CATEGORY_MASK;
    private String mBackgroundColorCode;
    private int mBackgroundColorResource;
    private int mBorderColor = -1;
    private String mBorderColorCode;
    private int mBorderColorResource;
    private int mBorderWidthInPixels = 0;
    private CharSequence mText;
    private int mTextColor = -1;
    private String mTextColorCode;
    private int mTextColorResource;

    /* access modifiers changed from: package-private */
    @Override // com.ashokvarma.bottomnavigation.BadgeItem
    public TextBadgeItem getSubInstance() {
        return this;
    }

    @Override // com.ashokvarma.bottomnavigation.BadgeItem
    public /* bridge */ /* synthetic */ boolean isHidden() {
        return super.isHidden();
    }

    public TextBadgeItem setBackgroundColorResource(@ColorRes int i) {
        this.mBackgroundColorResource = i;
        refreshDrawable();
        return this;
    }

    public TextBadgeItem setBackgroundColor(@Nullable String str) {
        this.mBackgroundColorCode = str;
        refreshDrawable();
        return this;
    }

    public TextBadgeItem setBackgroundColor(int i) {
        this.mBackgroundColor = i;
        refreshDrawable();
        return this;
    }

    public TextBadgeItem setTextColorResource(@ColorRes int i) {
        this.mTextColorResource = i;
        setTextColor();
        return this;
    }

    public TextBadgeItem setTextColor(@Nullable String str) {
        this.mTextColorCode = str;
        setTextColor();
        return this;
    }

    public TextBadgeItem setTextColor(int i) {
        this.mTextColor = i;
        setTextColor();
        return this;
    }

    public TextBadgeItem setText(@Nullable CharSequence charSequence) {
        this.mText = charSequence;
        if (isWeakReferenceValid()) {
            BadgeTextView badgeTextView = getTextView().get();
            if (!TextUtils.isEmpty(charSequence)) {
                badgeTextView.setText(charSequence);
            }
        }
        return this;
    }

    public TextBadgeItem setBorderColorResource(@ColorRes int i) {
        this.mBorderColorResource = i;
        refreshDrawable();
        return this;
    }

    public TextBadgeItem setBorderColor(@Nullable String str) {
        this.mBorderColorCode = str;
        refreshDrawable();
        return this;
    }

    public TextBadgeItem setBorderColor(int i) {
        this.mBorderColor = i;
        refreshDrawable();
        return this;
    }

    public TextBadgeItem setBorderWidth(int i) {
        this.mBorderWidthInPixels = i;
        refreshDrawable();
        return this;
    }

    /* access modifiers changed from: package-private */
    @Override // com.ashokvarma.bottomnavigation.BadgeItem
    public void bindToBottomTabInternal(BottomNavigationTab bottomNavigationTab) {
        Context context = bottomNavigationTab.getContext();
        bottomNavigationTab.badgeView.setBackgroundDrawable(getBadgeDrawable(context));
        bottomNavigationTab.badgeView.setTextColor(getTextColor(context));
        bottomNavigationTab.badgeView.setText(getText());
    }

    private int getBackgroundColor(Context context) {
        int i = this.mBackgroundColorResource;
        if (i != 0) {
            return ContextCompat.getColor(context, i);
        }
        if (!TextUtils.isEmpty(this.mBackgroundColorCode)) {
            return Color.parseColor(this.mBackgroundColorCode);
        }
        return this.mBackgroundColor;
    }

    private int getTextColor(Context context) {
        int i = this.mTextColorResource;
        if (i != 0) {
            return ContextCompat.getColor(context, i);
        }
        if (!TextUtils.isEmpty(this.mTextColorCode)) {
            return Color.parseColor(this.mTextColorCode);
        }
        return this.mTextColor;
    }

    private CharSequence getText() {
        return this.mText;
    }

    private int getBorderColor(Context context) {
        int i = this.mBorderColorResource;
        if (i != 0) {
            return ContextCompat.getColor(context, i);
        }
        if (!TextUtils.isEmpty(this.mBorderColorCode)) {
            return Color.parseColor(this.mBorderColorCode);
        }
        return this.mBorderColor;
    }

    private int getBorderWidth() {
        return this.mBorderWidthInPixels;
    }

    private void refreshDrawable() {
        if (isWeakReferenceValid()) {
            BadgeTextView badgeTextView = getTextView().get();
            badgeTextView.setBackgroundDrawable(getBadgeDrawable(badgeTextView.getContext()));
        }
    }

    private void setTextColor() {
        if (isWeakReferenceValid()) {
            BadgeTextView badgeTextView = getTextView().get();
            badgeTextView.setTextColor(getTextColor(badgeTextView.getContext()));
        }
    }

    private GradientDrawable getBadgeDrawable(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius((float) context.getResources().getDimensionPixelSize(R.dimen.badge_corner_radius));
        gradientDrawable.setColor(getBackgroundColor(context));
        gradientDrawable.setStroke(getBorderWidth(), getBorderColor(context));
        return gradientDrawable;
    }
}
