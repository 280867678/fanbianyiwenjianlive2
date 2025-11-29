package com.one.cucumber.adapter;

import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentManager;
import android.support.p019v4.app.FragmentPagerAdapter;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class TabFragmentAdapter extends FragmentPagerAdapter {

    /* renamed from: a */
    private List<String> f28404a;

    /* renamed from: b */
    private List<Fragment> f28405b;

    public TabFragmentAdapter(FragmentManager fragmentManager, List<Fragment> list, List<String> list2) {
        super(fragmentManager);
        this.f28404a = new ArrayList();
        this.f28405b = new ArrayList();
        this.f28405b = list;
        this.f28404a = list2;
    }

    public TabFragmentAdapter(FragmentManager fragmentManager) {
        super(fragmentManager);
        this.f28404a = new ArrayList();
        this.f28405b = new ArrayList();
    }

    /* renamed from: a */
    public List<String> m41724a() {
        return this.f28404a;
    }

    /* renamed from: a */
    public void m41723a(List<String> list) {
        this.f28404a = list;
        notifyDataSetChanged();
    }

    /* renamed from: b */
    public List<Fragment> m41722b() {
        return this.f28405b;
    }

    /* renamed from: b */
    public void m41721b(List<Fragment> list) {
        this.f28405b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p019v4.app.FragmentPagerAdapter
    public Fragment getItem(int i) {
        return this.f28405b.get(i);
    }

    @Override // android.support.p019v4.view.PagerAdapter
    public int getCount() {
        return this.f28405b.size();
    }

    @Override // android.support.p019v4.view.PagerAdapter
    public CharSequence getPageTitle(int i) {
        return this.f28404a.get(i);
    }
}
