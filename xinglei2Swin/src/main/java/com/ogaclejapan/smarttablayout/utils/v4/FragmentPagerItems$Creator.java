package com.ogaclejapan.smarttablayout.utils.v4;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.StringRes;
import androidx.fragment.app.Fragment;

public class FragmentPagerItems$Creator {
    private final FragmentPagerItems items;

    public FragmentPagerItems$Creator(Context context) {
        this.items = new FragmentPagerItems(context);
    }

    public FragmentPagerItems$Creator add(@StringRes int i, Class<? extends Fragment> cls) {
        return add(FragmentPagerItem.of(this.items.getContext().getString(i), cls));
    }

    public FragmentPagerItems$Creator add(@StringRes int i, Class<? extends Fragment> cls, Bundle bundle) {
        return add(FragmentPagerItem.of(this.items.getContext().getString(i), cls, bundle));
    }

    public FragmentPagerItems$Creator add(@StringRes int i, float f, Class<? extends Fragment> cls) {
        return add(FragmentPagerItem.of(this.items.getContext().getString(i), f, cls));
    }

    public FragmentPagerItems$Creator add(@StringRes int i, float f, Class<? extends Fragment> cls, Bundle bundle) {
        return add(FragmentPagerItem.of(this.items.getContext().getString(i), f, cls, bundle));
    }

    public FragmentPagerItems$Creator add(CharSequence charSequence, Class<? extends Fragment> cls) {
        return add(FragmentPagerItem.of(charSequence, cls));
    }

    public FragmentPagerItems$Creator add(CharSequence charSequence, Class<? extends Fragment> cls, Bundle bundle) {
        return add(FragmentPagerItem.of(charSequence, cls, bundle));
    }

    public FragmentPagerItems$Creator add(FragmentPagerItem fragmentPagerItem) {
        this.items.add(fragmentPagerItem);
        return this;
    }

    public FragmentPagerItems create() {
        return this.items;
    }
}
