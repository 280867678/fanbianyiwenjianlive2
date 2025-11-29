package com.flyco.tablayout.p171b;

import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentManager;
import android.support.p019v4.app.FragmentTransaction;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.flyco.tablayout.b.a */
/* loaded from: classes4.dex */
public class C5153a {

    /* renamed from: a */
    private FragmentManager f15336a;

    /* renamed from: b */
    private int f15337b;

    /* renamed from: c */
    private ArrayList<Fragment> f15338c;

    /* renamed from: d */
    private int f15339d;

    public C5153a(FragmentManager fragmentManager, int i, ArrayList<Fragment> arrayList) {
        this.f15336a = fragmentManager;
        this.f15337b = i;
        this.f15338c = arrayList;
        m52423c();
    }

    /* renamed from: c */
    private void m52423c() {
        Iterator<Fragment> it2 = this.f15338c.iterator();
        while (it2.hasNext()) {
            Fragment next = it2.next();
            this.f15336a.beginTransaction().add(this.f15337b, next).hide(next).commit();
        }
        m52425a(0);
    }

    /* renamed from: a */
    public void m52425a(int i) {
        for (int i2 = 0; i2 < this.f15338c.size(); i2++) {
            FragmentTransaction beginTransaction = this.f15336a.beginTransaction();
            Fragment fragment = this.f15338c.get(i2);
            if (i2 == i) {
                beginTransaction.show(fragment);
            } else {
                beginTransaction.hide(fragment);
            }
            beginTransaction.commit();
        }
        this.f15339d = i;
    }

    /* renamed from: a */
    public int m52426a() {
        return this.f15339d;
    }

    /* renamed from: b */
    public Fragment m52424b() {
        return this.f15338c.get(this.f15339d);
    }
}
