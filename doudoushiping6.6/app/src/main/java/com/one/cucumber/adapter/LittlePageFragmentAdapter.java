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
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class LittlePageFragmentAdapter extends FragmentPagerAdapter {

    /* renamed from: a */
    Context f28176a;

    /* renamed from: b */
    private ArrayList f28177b;

    /* renamed from: c */
    private ArrayList<String> f28178c;

    public LittlePageFragmentAdapter(FragmentManager fragmentManager, Context context) {
        super(fragmentManager);
        this.f28176a = context;
    }

    /* renamed from: a */
    public ArrayList<String> m41857a() {
        return this.f28178c;
    }

    /* renamed from: a */
    public void m41855a(ArrayList<String> arrayList) {
        this.f28178c = arrayList;
    }

    /* renamed from: b */
    public ArrayList m41854b() {
        return this.f28177b;
    }

    /* renamed from: b */
    public void m41853b(ArrayList arrayList) {
        this.f28177b = arrayList;
    }

    public LittlePageFragmentAdapter(FragmentManager fragmentManager) {
        super(fragmentManager);
    }

    @Override // android.support.p019v4.app.FragmentPagerAdapter
    public Fragment getItem(int i) {
        return (Fragment) this.f28177b.get(i);
    }

    @Override // android.support.p019v4.view.PagerAdapter
    public int getCount() {
        ArrayList arrayList = this.f28177b;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    /* renamed from: a */
    public View m41856a(String str) {
        View inflate = LayoutInflater.from(this.f28176a).inflate(C8607R.C8611layout.classify_textview, (ViewGroup) null);
        ((TextView) inflate.findViewById(C8607R.C8610id.tab_item)).setText(str);
        return inflate;
    }
}
