package com.fanchen.imovie.base;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentStatePagerAdapter;

/* loaded from: classes.dex */
public abstract class BaseFragmentAdapter extends FragmentStatePagerAdapter {

    /* renamed from: j */
    public Fragment[] f12798j;

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public int mo8677a() {
        return m31593c().length;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: c */
    public CharSequence mo31592c(int i) {
        return m31593c()[i];
    }

    /* renamed from: c */
    public abstract String[] m31593c();

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    /* renamed from: e */
    public Fragment mo31591e(int i) {
        if (this.f12798j == null) {
            this.f12798j = new Fragment[mo8677a()];
        }
        Fragment[] fragmentArr = this.f12798j;
        if (fragmentArr[i] != null) {
            return fragmentArr[i];
        }
        Fragment f = m31590f(i);
        fragmentArr[i] = f;
        return f;
    }

    /* renamed from: f */
    public abstract Fragment m31590f(int i);
}
