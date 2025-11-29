package com.jude.rollviewpager.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public abstract class StaticPagerAdapter extends PagerAdapter {

    /* renamed from: c */
    public ArrayList<View> f32501c = new ArrayList<>();

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public int mo8665a(Object obj) {
        return -2;
    }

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
    public final View m8663b(ViewGroup viewGroup, int i) {
        Iterator<View> it = this.f32501c.iterator();
        while (it.hasNext()) {
            View next = it.next();
            if (((Integer) next.getTag()).intValue() == i && next.getParent() == null) {
                return next;
            }
        }
        View c = m8662c(viewGroup, i);
        c.setTag(Integer.valueOf(i));
        this.f32501c.add(c);
        return c;
    }

    /* renamed from: b */
    public void m8664b(View view, int i) {
    }

    /* renamed from: c */
    public abstract View m8662c(ViewGroup viewGroup, int i);

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public Object mo8667a(ViewGroup viewGroup, int i) {
        View b = m8663b(viewGroup, i);
        viewGroup.addView(b);
        m8664b(b, i);
        return b;
    }
}
