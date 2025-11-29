package com.ogaclejapan.smarttablayout.utils;

import android.content.Context;
import androidx.annotation.LayoutRes;
import androidx.annotation.StringRes;

/* loaded from: classes8.dex */
public class ViewPagerItems extends PagerItems<ViewPagerItem> {
    public ViewPagerItems(Context context) {
        super(context);
    }

    public static Creator with(Context context) {
        return new Creator(context);
    }

    /* loaded from: classes8.dex */
    public static class Creator {
        private final ViewPagerItems items;

        public Creator(Context context) {
            this.items = new ViewPagerItems(context);
        }

        public Creator add(@StringRes int i, @LayoutRes int i2) {
            return add(ViewPagerItem.m1310of(this.items.getContext().getString(i), i2));
        }

        public Creator add(@StringRes int i, float f, @LayoutRes int i2) {
            return add(ViewPagerItem.m1311of(this.items.getContext().getString(i), f, i2));
        }

        public Creator add(CharSequence charSequence, @LayoutRes int i) {
            return add(ViewPagerItem.m1310of(charSequence, i));
        }

        public Creator add(ViewPagerItem viewPagerItem) {
            this.items.add(viewPagerItem);
            return this;
        }

        public ViewPagerItems create() {
            return this.items;
        }
    }
}
