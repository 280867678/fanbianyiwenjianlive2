package com.applandeo.materialcalendarview.adapters;

import android.content.Context;
import android.support.p019v4.view.PagerAdapter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import com.applandeo.materialcalendarview.C3232R;
import com.applandeo.materialcalendarview.extensions.CalendarGridView;
import com.applandeo.materialcalendarview.p096b.C3245a;
import com.applandeo.materialcalendarview.p097c.C3258b;
import com.applandeo.materialcalendarview.p097c.C3263g;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/* loaded from: classes2.dex */
public class CalendarPageAdapter extends PagerAdapter {

    /* renamed from: a */
    public static final int f9706a = 2401;

    /* renamed from: b */
    private Context f9707b;

    /* renamed from: c */
    private CalendarGridView f9708c;

    /* renamed from: d */
    private List<C3263g> f9709d = new ArrayList();

    /* renamed from: e */
    private C3258b f9710e;

    /* renamed from: f */
    private int f9711f;

    @Override // android.support.p019v4.view.PagerAdapter
    public int getCount() {
        return f9706a;
    }

    @Override // android.support.p019v4.view.PagerAdapter
    public int getItemPosition(Object obj) {
        return -2;
    }

    @Override // android.support.p019v4.view.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    public CalendarPageAdapter(Context context, C3258b bVar) {
        this.f9707b = context;
        this.f9710e = bVar;
        if (this.f9710e.m61197a() == 1) {
            m61254a(new C3263g(bVar.m61158r()));
        }
    }

    @Override // android.support.p019v4.view.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        this.f9708c = (CalendarGridView) ((LayoutInflater) this.f9707b.getSystemService("layout_inflater")).inflate(C3232R.C3236layout.calendar_view_grid, (ViewGroup) null);
        m61255a(i);
        this.f9708c.setOnItemClickListener(new C3245a(this, this.f9710e, this.f9711f));
        viewGroup.addView(this.f9708c);
        return this.f9708c;
    }

    /* renamed from: a */
    public void m61254a(C3263g gVar) {
        if (!this.f9709d.contains(gVar)) {
            this.f9709d.add(gVar);
            m61251c();
            return;
        }
        this.f9709d.remove(gVar);
        m61251c();
    }

    /* renamed from: a */
    public List<C3263g> m61256a() {
        return this.f9709d;
    }

    /* renamed from: b */
    public C3263g m61253b() {
        return this.f9709d.get(0);
    }

    /* renamed from: b */
    public void m61252b(C3263g gVar) {
        this.f9709d.clear();
        this.f9709d.add(gVar);
        m61251c();
    }

    /* renamed from: c */
    private void m61251c() {
        if (this.f9710e.m61165m() != null) {
            this.f9710e.m61165m().mo61115a(this.f9709d.size() > 0);
        }
    }

    /* renamed from: a */
    private void m61255a(int i) {
        ArrayList arrayList = new ArrayList();
        Calendar calendar = (Calendar) this.f9710e.m61159q().clone();
        calendar.add(2, i);
        calendar.set(5, 1);
        int i2 = calendar.get(7);
        calendar.add(5, -(i2 + (i2 == 1 ? 5 : -2)));
        while (arrayList.size() < 42) {
            arrayList.add(calendar.getTime());
            calendar.add(5, 1);
        }
        this.f9711f = calendar.get(2) - 1;
        this.f9708c.setAdapter((ListAdapter) new C3239a(this, this.f9707b, this.f9710e, arrayList, this.f9711f));
    }

    @Override // android.support.p019v4.view.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        viewGroup.removeView((View) obj);
    }
}
