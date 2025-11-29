package com.niming.weipa.ui.main;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.g;
import androidx.fragment.app.l;
import java.util.List;

/* compiled from: MainPagerAdapter.java */
/* loaded from: classes2.dex */
public class a extends l {
    private List<Fragment> o;

    public a(g gVar) {
        super(gVar);
    }

    @Override // androidx.viewpager.widget.a
    public int a() {
        return this.o.size();
    }

    @Override // androidx.fragment.app.l
    public Fragment c(int i) {
        return this.o.get(i);
    }

    public a(g gVar, List<Fragment> list) {
        super(gVar);
        this.o = list;
    }
}
