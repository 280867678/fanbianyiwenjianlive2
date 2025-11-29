package com.flyco.tablayout.c;

import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.g;
import androidx.fragment.app.m;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: FragmentChangeManager.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private g f4402a;

    /* renamed from: b  reason: collision with root package name */
    private int f4403b;

    /* renamed from: c  reason: collision with root package name */
    private ArrayList<Fragment> f4404c;

    /* renamed from: d  reason: collision with root package name */
    private int f4405d;

    public a(g gVar, int i, ArrayList<Fragment> arrayList) {
        this.f4402a = gVar;
        this.f4403b = i;
        this.f4404c = arrayList;
        c();
    }

    private void c() {
        Iterator<Fragment> it = this.f4404c.iterator();
        while (it.hasNext()) {
            Fragment next = it.next();
            if (this.f4402a.a(next.getClass().getSimpleName()) == null) {
                this.f4402a.a().a(this.f4403b, next, next.getClass().getSimpleName()).c(next).f();
            }
        }
        a(0);
    }

    public void a(int i) {
        long currentTimeMillis = System.currentTimeMillis();
        for (int i2 = 0; i2 < this.f4404c.size(); i2++) {
            m a2 = this.f4402a.a();
            Fragment fragment = this.f4404c.get(i2);
            if (i2 == i) {
                a2.f(fragment);
            } else {
                a2.c(fragment);
            }
            a2.g();
        }
        this.f4405d = i;
        Log.d("nimi", "==beici qiehuan time :" + (System.currentTimeMillis() - currentTimeMillis));
    }

    public int b() {
        return this.f4405d;
    }

    public Fragment a() {
        return this.f4404c.get(this.f4405d);
    }
}
