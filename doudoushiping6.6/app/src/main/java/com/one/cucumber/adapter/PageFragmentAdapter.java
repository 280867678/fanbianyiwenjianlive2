package com.one.cucumber.adapter;

import android.content.Context;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentManager;
import android.support.p019v4.app.FragmentPagerAdapter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.p292ui.classify.ClassifyListFragment;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class PageFragmentAdapter extends FragmentPagerAdapter {

    /* renamed from: a */
    Context f28187a;

    /* renamed from: b */
    private ArrayList<ClassifyListFragment> f28188b;

    /* renamed from: c */
    private ArrayList<String> f28189c;

    public PageFragmentAdapter(FragmentManager fragmentManager, Context context) {
        super(fragmentManager);
        this.f28187a = context;
    }

    /* renamed from: a */
    public ArrayList<String> m41846a() {
        return this.f28189c;
    }

    /* renamed from: a */
    public void m41844a(ArrayList<String> arrayList) {
        this.f28189c = arrayList;
    }

    /* renamed from: b */
    public ArrayList<ClassifyListFragment> m41843b() {
        return this.f28188b;
    }

    /* renamed from: b */
    public void m41842b(ArrayList<ClassifyListFragment> arrayList) {
        this.f28188b = arrayList;
    }

    public PageFragmentAdapter(FragmentManager fragmentManager) {
        super(fragmentManager);
    }

    @Override // android.support.p019v4.app.FragmentPagerAdapter
    public Fragment getItem(int i) {
        return this.f28188b.get(i);
    }

    @Override // android.support.p019v4.view.PagerAdapter
    public int getCount() {
        ArrayList<ClassifyListFragment> arrayList = this.f28188b;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    /* renamed from: a */
    public View m41845a(String str) {
        View inflate = LayoutInflater.from(this.f28187a).inflate(C8607R.C8611layout.classify_textview, (ViewGroup) null);
        ((TextView) inflate.findViewById(C8607R.C8610id.tab_item)).setText(str);
        return inflate;
    }
}
