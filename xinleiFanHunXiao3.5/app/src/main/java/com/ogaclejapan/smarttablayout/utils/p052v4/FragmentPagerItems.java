package com.ogaclejapan.smarttablayout.utils.p052v4;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.StringRes;
import androidx.fragment.app.Fragment;
import com.ogaclejapan.smarttablayout.utils.PagerItems;

/* renamed from: com.ogaclejapan.smarttablayout.utils.v4.FragmentPagerItems */
/* loaded from: classes8.dex */
public class FragmentPagerItems extends PagerItems<FragmentPagerItem> {
    public FragmentPagerItems(Context context) {
        super(context);
    }

    public static Creator with(Context context) {
        return new Creator(context);
    }

    /* renamed from: com.ogaclejapan.smarttablayout.utils.v4.FragmentPagerItems$Creator */
    /* loaded from: classes8.dex */
    public static class Creator {
        private final FragmentPagerItems items;

        public Creator(Context context) {
            this.items = new FragmentPagerItems(context);
        }

        public Creator add(@StringRes int i, Class<? extends Fragment> cls) {
            return add(FragmentPagerItem.m1306of(this.items.getContext().getString(i), cls));
        }

        public Creator add(@StringRes int i, Class<? extends Fragment> cls, Bundle bundle) {
            return add(FragmentPagerItem.m1305of(this.items.getContext().getString(i), cls, bundle));
        }

        public Creator add(@StringRes int i, float f, Class<? extends Fragment> cls) {
            return add(FragmentPagerItem.m1308of(this.items.getContext().getString(i), f, cls));
        }

        public Creator add(@StringRes int i, float f, Class<? extends Fragment> cls, Bundle bundle) {
            return add(FragmentPagerItem.m1307of(this.items.getContext().getString(i), f, cls, bundle));
        }

        public Creator add(CharSequence charSequence, Class<? extends Fragment> cls) {
            return add(FragmentPagerItem.m1306of(charSequence, cls));
        }

        public Creator add(CharSequence charSequence, Class<? extends Fragment> cls, Bundle bundle) {
            return add(FragmentPagerItem.m1305of(charSequence, cls, bundle));
        }

        public Creator add(FragmentPagerItem fragmentPagerItem) {
            this.items.add(fragmentPagerItem);
            return this;
        }

        public FragmentPagerItems create() {
            return this.items;
        }
    }
}
