package com.ogaclejapan.smarttablayout.utils;

import android.content.Context;
import androidx.annotation.LayoutRes;
import androidx.annotation.StringRes;

public class ViewPagerItems$Creator {
    private final ViewPagerItems items;

    public ViewPagerItems$Creator(Context context) {
        this.items = new ViewPagerItems(context);
    }

    public ViewPagerItems$Creator add(@StringRes int i, @LayoutRes int i2) {
        return add(ViewPagerItem.of(this.items.getContext().getString(i), i2));
    }

    public ViewPagerItems$Creator add(@StringRes int i, float f, @LayoutRes int i2) {
        return add(ViewPagerItem.of(this.items.getContext().getString(i), f, i2));
    }

    public ViewPagerItems$Creator add(CharSequence charSequence, @LayoutRes int i) {
        return add(ViewPagerItem.of(charSequence, i));
    }

    public ViewPagerItems$Creator add(ViewPagerItem viewPagerItem) {
        this.items.add(viewPagerItem);
        return this;
    }

    public ViewPagerItems create() {
        return this.items;
    }
}
