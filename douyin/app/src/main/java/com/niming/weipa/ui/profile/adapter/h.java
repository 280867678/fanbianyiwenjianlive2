package com.niming.weipa.ui.profile.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.g;
import androidx.fragment.app.l;
import com.niming.weipa.base.a;
import java.util.List;

/* compiled from: PersonalHomePageFragmentAdapter.java */
/* loaded from: classes2.dex */
public class h extends l {
    private List<a> o;

    public h(g gVar, List<a> list) {
        super(gVar);
        this.o = list;
    }

    @Override // androidx.viewpager.widget.a
    public int a() {
        return this.o.size();
    }

    @Override // androidx.fragment.app.l
    public Fragment c(int i) {
        return this.o.get(i);
    }
}
