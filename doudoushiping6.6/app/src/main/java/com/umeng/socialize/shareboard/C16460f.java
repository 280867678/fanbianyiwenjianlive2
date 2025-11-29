package com.umeng.socialize.shareboard;

import android.content.Context;
import android.support.p019v4.view.PagerAdapter;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.umeng.socialize.shareboard.f */
/* loaded from: classes5.dex */
class C16460f extends PagerAdapter {

    /* renamed from: a */
    private List<C16458d[][]> f51610a;

    /* renamed from: b */
    private Context f51611b;

    /* renamed from: c */
    private C16456c f51612c;

    @Override // android.support.p019v4.view.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    public C16460f(Context context, C16455b bVar) {
        this(context, bVar, null);
    }

    public C16460f(Context context, C16455b bVar, List<C16458d> list) {
        this.f51610a = new ArrayList();
        this.f51611b = context;
        this.f51612c = new C16456c(bVar);
        m22731a(list);
    }

    /* renamed from: a */
    public void m22731a(List<C16458d> list) {
        this.f51610a.clear();
        if (list != null) {
            this.f51610a.addAll(this.f51612c.m22733a(list));
        }
        notifyDataSetChanged();
    }

    @Override // android.support.p019v4.view.PagerAdapter
    public int getCount() {
        List<C16458d[][]> list = this.f51610a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.support.p019v4.view.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        View a = this.f51612c.m22735a(this.f51611b, this.f51610a.get(i));
        viewGroup.addView(a);
        return a;
    }

    @Override // android.support.p019v4.view.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        viewGroup.removeView((View) obj);
    }
}
