package com.one.cucumber.adapter;

import android.support.p019v4.view.PagerAdapter;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* loaded from: classes4.dex */
public class ViewPagerListAdapter extends PagerAdapter {

    /* renamed from: a */
    private List<View> f28489a;

    @Override // android.support.p019v4.view.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    public ViewPagerListAdapter(List<View> list) {
        this.f28489a = list;
    }

    @Override // android.support.p019v4.view.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        viewGroup.removeView(this.f28489a.get(i));
    }

    @Override // android.support.p019v4.view.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        viewGroup.addView(this.f28489a.get(i), 0);
        return this.f28489a.get(i);
    }

    @Override // android.support.p019v4.view.PagerAdapter
    public int getCount() {
        return this.f28489a.size();
    }
}
