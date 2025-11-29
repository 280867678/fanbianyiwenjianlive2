package com.wasai.apk.p426a;

import android.support.p025v4.app.Fragment;
import android.support.p025v4.app.FragmentManager;
import android.support.p025v4.app.FragmentStatePagerAdapter;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.w */
/* loaded from: classes2.dex */
public class HomeFragmentAdapter extends FragmentStatePagerAdapter {

    /* renamed from: a */
    private List<Fragment> f20026a = new ArrayList();

    @Override // android.support.p025v4.view.PagerAdapter
    public int getItemPosition(Object obj) {
        return -2;
    }

    public HomeFragmentAdapter(FragmentManager jVar) {
        super(jVar);
    }

    /* renamed from: a */
    public void m4816a(List<Fragment> list) {
        this.f20026a = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p025v4.app.FragmentStatePagerAdapter
    /* renamed from: a */
    public Fragment mo4300a(int i) {
        List<Fragment> list = this.f20026a;
        if (list != null) {
            return list.get(i);
        }
        return null;
    }

    @Override // android.support.p025v4.view.PagerAdapter
    public int getCount() {
        List<Fragment> list = this.f20026a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }
}
