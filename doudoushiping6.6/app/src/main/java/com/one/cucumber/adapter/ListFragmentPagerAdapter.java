package com.one.cucumber.adapter;

import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentManager;
import android.support.p019v4.app.FragmentPagerAdapter;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes4.dex */
public class ListFragmentPagerAdapter<F extends Fragment> extends FragmentPagerAdapter {

    /* renamed from: a */
    private final ArrayList<F> f28174a = new ArrayList<>();

    /* renamed from: b */
    private final ArrayList<String> f28175b = new ArrayList<>();

    public ListFragmentPagerAdapter(FragmentManager fragmentManager) {
        super(fragmentManager);
    }

    /* renamed from: a */
    public void m41859a(Collection<String> collection) {
        if (collection != null && !collection.isEmpty()) {
            this.f28175b.addAll(collection);
        }
    }

    /* renamed from: b */
    public void m41858b(Collection<F> collection) {
        boolean z = !this.f28174a.isEmpty();
        this.f28174a.clear();
        if (collection != null && !collection.isEmpty()) {
            this.f28174a.addAll(collection);
            z = true;
        }
        if (z) {
            notifyDataSetChanged();
        }
    }

    @Override // android.support.p019v4.app.FragmentPagerAdapter
    public F getItem(int i) {
        return this.f28174a.get(i);
    }

    @Override // android.support.p019v4.view.PagerAdapter
    public int getCount() {
        return this.f28174a.size();
    }

    /* renamed from: a */
    public boolean m41860a() {
        return this.f28174a.isEmpty();
    }

    @Override // android.support.p019v4.view.PagerAdapter
    @AbstractC0209ag
    public CharSequence getPageTitle(int i) {
        if (i < 0 || i >= this.f28175b.size()) {
            return null;
        }
        return this.f28175b.get(i);
    }
}
