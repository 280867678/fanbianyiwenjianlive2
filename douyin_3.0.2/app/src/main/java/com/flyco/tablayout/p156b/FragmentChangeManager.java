package com.flyco.tablayout.p156b;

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
    private FragmentManager f12996a;

    /* renamed from: b */
    private int f12997b;

    /* renamed from: c */
    private ArrayList<Fragment> f12998c;

    /* renamed from: d */
    private int f12999d;

    public FragmentChangeManager(FragmentManager gVar, int i, ArrayList<Fragment> arrayList) {
        this.f12996a = gVar;
        this.f12997b = i;
        this.f12998c = arrayList;
        m23843c();
    }

    /* renamed from: c */
    private void m23843c() {
        Iterator<Fragment> it = this.f12998c.iterator();
        while (it.hasNext()) {
            Fragment next = it.next();
            if (this.f12996a.mo33966a(next.getClass().getSimpleName()) == null) {
                this.f12996a.mo33999a().m33850a(this.f12997b, next, next.getClass().getSimpleName()).mo33838b(next).mo33826g();
            }
        }
        m23845a(0);
    }

    /* renamed from: a */
    public void m23845a(int i) {
        long currentTimeMillis = System.currentTimeMillis();
        for (int i2 = 0; i2 < this.f12998c.size(); i2++) {
            FragmentTransaction a = this.f12996a.mo33999a();
            Fragment fragment = this.f12998c.get(i2);
            if (i2 == i) {
                a.mo33835c(fragment);
            } else {
                a.mo33838b(fragment);
            }
            a.mo33825h();
        }
        this.f12999d = i;
        Log.d("nimi", "==beici qiehuan time :" + (System.currentTimeMillis() - currentTimeMillis));
    }

    /* renamed from: a */
    public int m23846a() {
        return this.f12999d;
    }

    /* renamed from: b */
    public Fragment m23844b() {
        return this.f12998c.get(this.f12999d);
    }
}
