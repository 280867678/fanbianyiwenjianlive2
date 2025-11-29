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
import com.one.cucumber.p292ui.classify.RecyclerClassifyGridFragment;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class PageFragmentAdapter2 extends FragmentPagerAdapter {

    /* renamed from: a */
    Context f28190a;

    /* renamed from: b */
    private ArrayList<RecyclerClassifyGridFragment> f28191b;

    /* renamed from: c */
    private ArrayList<String> f28192c;

    public PageFragmentAdapter2(FragmentManager fragmentManager, Context context) {
        super(fragmentManager);
        this.f28190a = context;
    }

    /* renamed from: a */
    public ArrayList<String> m41841a() {
        return this.f28192c;
    }

    /* renamed from: a */
    public void m41839a(ArrayList<String> arrayList) {
        this.f28192c = arrayList;
    }

    /* renamed from: b */
    public ArrayList<RecyclerClassifyGridFragment> m41838b() {
        return this.f28191b;
    }

    /* renamed from: b */
    public void m41837b(ArrayList<RecyclerClassifyGridFragment> arrayList) {
        this.f28191b = arrayList;
    }

    public PageFragmentAdapter2(FragmentManager fragmentManager) {
        super(fragmentManager);
    }

    @Override // android.support.p019v4.app.FragmentPagerAdapter
    public Fragment getItem(int i) {
        return this.f28191b.get(i);
    }

    @Override // android.support.p019v4.view.PagerAdapter
    public int getCount() {
        ArrayList<RecyclerClassifyGridFragment> arrayList = this.f28191b;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    /* renamed from: a */
    public View m41840a(String str) {
        View inflate = LayoutInflater.from(this.f28190a).inflate(C8607R.C8611layout.classify_textview, (ViewGroup) null);
        ((TextView) inflate.findViewById(C8607R.C8610id.tab_item)).setText(str);
        return inflate;
    }
}
