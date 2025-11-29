package com.flyco.tablayout.p175b;

import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.flyco.tablayout.b.a */
/* loaded from: classes.dex */
public class FragmentChangeManager {

    /* renamed from: a */
    private FragmentManager f14934a;

    /* renamed from: b */
    private int f14935b;

    /* renamed from: c */
    private ArrayList<Fragment> f14936c;

    /* renamed from: d */
    private int f14937d;

    public FragmentChangeManager(FragmentManager gVar, int i, ArrayList<Fragment> arrayList) {
        this.f14934a = gVar;
        this.f14935b = i;
        this.f14936c = arrayList;
        m26526c();
    }

    /* renamed from: c */
    private void m26526c() {
        Iterator<Fragment> it = this.f14936c.iterator();
        while (it.hasNext()) {
            Fragment next = it.next();
            if (this.f14934a.mo37644a(next.getClass().getSimpleName()) == null) {
                this.f14934a.mo37677a().m37528a(this.f14935b, next, next.getClass().getSimpleName()).mo37516b(next).mo37504g();
            }
        }
        m26528a(0);
    }

    /* renamed from: a */
    public void m26528a(int i) {
        long currentTimeMillis = System.currentTimeMillis();
        for (int i2 = 0; i2 < this.f14936c.size(); i2++) {
            FragmentTransaction a = this.f14934a.mo37677a();
            Fragment fragment = this.f14936c.get(i2);
            if (i2 == i) {
                a.mo37513c(fragment);
            } else {
                a.mo37516b(fragment);
            }
            a.mo37503h();
        }
        this.f14937d = i;
        Log.d("nimi", "==beici qiehuan time :" + (System.currentTimeMillis() - currentTimeMillis));
    }

    /* renamed from: a */
    public int m26529a() {
        return this.f14937d;
    }

    /* renamed from: b */
    public Fragment m26527b() {
        return this.f14936c.get(this.f14937d);
    }
}
