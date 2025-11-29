package com.slzhibo.library.p018ui.view.gift.giftpanel;

import android.support.p001v4.view.PagerAdapter;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.gift.giftpanel.ViewPagerAdapter */
/* loaded from: classes2.dex */
public class ViewPagerAdapter extends PagerAdapter {

    /* renamed from: a */
    public List<View> f7802a;

    public ViewPagerAdapter(List<View> list) {
        this.f7802a = list;
    }

    @Override // android.support.p001v4.view.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        if (i < this.f7802a.size()) {
            viewGroup.removeView(this.f7802a.get(i));
        }
    }

    @Override // android.support.p001v4.view.PagerAdapter
    public int getCount() {
        List<View> list = this.f7802a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // android.support.p001v4.view.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        if (i < this.f7802a.size()) {
            viewGroup.addView(this.f7802a.get(i), 0);
        }
        return this.f7802a.get(i);
    }

    @Override // android.support.p001v4.view.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }
}
