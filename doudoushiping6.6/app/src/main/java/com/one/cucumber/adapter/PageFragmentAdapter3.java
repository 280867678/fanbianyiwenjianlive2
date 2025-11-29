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
import com.one.cucumber.p292ui.avstar.AvClassifyGridFragment;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class PageFragmentAdapter3 extends FragmentPagerAdapter {

    /* renamed from: a */
    Context f28193a;

    /* renamed from: b */
    private ArrayList<AvClassifyGridFragment> f28194b;

    /* renamed from: c */
    private ArrayList<String> f28195c;

    public PageFragmentAdapter3(FragmentManager fragmentManager, Context context) {
        super(fragmentManager);
        this.f28193a = context;
    }

    /* renamed from: a */
    public ArrayList<String> m41836a() {
        return this.f28195c;
    }

    /* renamed from: a */
    public void m41834a(ArrayList<String> arrayList) {
        this.f28195c = arrayList;
    }

    /* renamed from: b */
    public ArrayList<AvClassifyGridFragment> m41833b() {
        return this.f28194b;
    }

    /* renamed from: b */
    public void m41832b(ArrayList<AvClassifyGridFragment> arrayList) {
        this.f28194b = arrayList;
    }

    public PageFragmentAdapter3(FragmentManager fragmentManager) {
        super(fragmentManager);
    }

    @Override // android.support.p019v4.app.FragmentPagerAdapter
    public Fragment getItem(int i) {
        return this.f28194b.get(i);
    }

    @Override // android.support.p019v4.view.PagerAdapter
    public int getCount() {
        ArrayList<AvClassifyGridFragment> arrayList = this.f28194b;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    /* renamed from: a */
    public View m41835a(String str) {
        View inflate = LayoutInflater.from(this.f28193a).inflate(C8607R.C8611layout.classify_textview, (ViewGroup) null);
        ((TextView) inflate.findViewById(C8607R.C8610id.tab_item)).setText(str);
        return inflate;
    }
}
