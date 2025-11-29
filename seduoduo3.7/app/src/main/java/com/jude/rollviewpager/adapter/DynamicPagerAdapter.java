package com.jude.rollviewpager.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;

/* loaded from: classes2.dex */
public abstract class DynamicPagerAdapter extends PagerAdapter {
    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public void mo8666a(ViewGroup viewGroup, int i, Object obj) {
        viewGroup.removeView((View) obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public boolean mo8668a(View view, Object obj) {
        return view == obj;
    }

    /* renamed from: b */
    public abstract View m8678b(ViewGroup viewGroup, int i);

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public int mo8665a(Object obj) {
        return super.mo8665a(obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public Object mo8667a(ViewGroup viewGroup, int i) {
        View b = m8678b(viewGroup, i);
        viewGroup.addView(b);
        return b;
    }
}
