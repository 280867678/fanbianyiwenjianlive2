package com.ashokvarma.bottomnavigation;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.support.annotation.ColorRes;
import android.support.annotation.DrawableRes;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.StringRes;
import android.support.v4.content.ContextCompat;
import android.text.TextUtils;

public class BottomNavigationItem {
    private boolean inActiveIconAvailable = false;
    private int mActiveColor;
    private String mActiveColorCode;
    private int mActiveColorResource;
    private BadgeItem mBadgeItem;
    private Drawable mIcon;
    private int mIconResource;
    private int mInActiveColor;
    private String mInActiveColorCode;
    private int mInActiveColorResource;
    private Drawable mInactiveIcon;
    private int mInactiveIconResource;
    private String mTitle;
    private int mTitleResource;

    public BottomNavigationItem(@DrawableRes int i, @NonNull String str) {
        this.mIconResource = i;
        this.mTitle = str;
    }

    public BottomNavigationItem(Drawable drawable, @NonNull String str) {
        this.mIcon = drawable;
        this.mTitle = str;
    }

    public BottomNavigationItem(Drawable drawable, @StringRes int i) {
        this.mIcon = drawable;
        this.mTitleResource = i;
    }

    public BottomNavigationItem(@DrawableRes int i, @StringRes int i2) {
        this.mIconResource = i;
        this.mTitleResource = i2;
    }

    public BottomNavigationItem setInactiveIcon(Drawable drawable) {
        if (drawable != null) {
            this.mInactiveIcon = drawable;
            this.inActiveIconAvailable = true;
        }
        return this;
    }

    public BottomNavigationItem setInactiveIconResource(@DrawableRes int i) {
        this.mInactiveIconResource = i;
        this.inActiveIconAvailable = true;
        return this;
    }

    public BottomNavigationItem setActiveColorResource(@ColorRes int i) {
        this.mActiveColorResource = i;
        return this;
    }

    public BottomNavigationItem setActiveColor(@Nullable String str) {
        this.mActiveColorCode = str;
        return this;
    }

    public BottomNavigationItem setActiveColor(int i) {
        this.mActiveColor = i;
        return this;
    }

    public BottomNavigationItem setInActiveColorResource(@ColorRes int i) {
        this.mInActiveColorResource = i;
        return this;
    }

    public BottomNavigationItem setInActiveColor(@Nullable String str) {
        this.mInActiveColorCode = str;
        return this;
    }

    public BottomNavigationItem setInActiveColor(int i) {
        this.mInActiveColor = i;
        return this;
    }

    public BottomNavigationItem setBadgeItem(@Nullable ShapeBadgeItem shapeBadgeItem) {
        this.mBadgeItem = shapeBadgeItem;
        return this;
    }

    public BottomNavigationItem setBadgeItem(@Nullable TextBadgeItem textBadgeItem) {
        this.mBadgeItem = textBadgeItem;
        return this;
    }

    /* access modifiers changed from: package-private */
    public Drawable getIcon(Context context) {
        int i = this.mIconResource;
        if (i != 0) {
            return ContextCompat.getDrawable(context, i);
        }
        return this.mIcon;
    }

    /* access modifiers changed from: package-private */
    public String getTitle(Context context) {
        int i = this.mTitleResource;
        if (i != 0) {
            return context.getString(i);
        }
        return this.mTitle;
    }

    /* access modifiers changed from: package-private */
    public Drawable getInactiveIcon(Context context) {
        int i = this.mInactiveIconResource;
        if (i != 0) {
            return ContextCompat.getDrawable(context, i);
        }
        return this.mInactiveIcon;
    }

    /* access modifiers changed from: package-private */
    public boolean isInActiveIconAvailable() {
        return this.inActiveIconAvailable;
    }

    /* access modifiers changed from: package-private */
    public int getActiveColor(Context context) {
        int i = this.mActiveColorResource;
        if (i != 0) {
            return ContextCompat.getColor(context, i);
        }
        if (!TextUtils.isEmpty(this.mActiveColorCode)) {
            return Color.parseColor(this.mActiveColorCode);
        }
        int i2 = this.mActiveColor;
        if (i2 != 0) {
            return i2;
        }
        return 0;
    }

    /* access modifiers changed from: package-private */
    public int getInActiveColor(Context context) {
        int i = this.mInActiveColorResource;
        if (i != 0) {
            return ContextCompat.getColor(context, i);
        }
        if (!TextUtils.isEmpty(this.mInActiveColorCode)) {
            return Color.parseColor(this.mInActiveColorCode);
        }
        int i2 = this.mInActiveColor;
        if (i2 != 0) {
            return i2;
        }
        return 0;
    }

    /* access modifiers changed from: package-private */
    public BadgeItem getBadgeItem() {
        return this.mBadgeItem;
    }
}
