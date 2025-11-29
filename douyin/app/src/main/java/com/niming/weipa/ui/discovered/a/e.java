package com.niming.weipa.ui.discovered.a;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.g;
import androidx.fragment.app.l;
import com.niming.weipa.base.a;
import java.util.List;

/* compiled from: DiscoveredDetailFragmentAdapter.java */
/* loaded from: classes2.dex */
public class e extends l {
    private List<String> o;
    private List<a> p;

    public e(g gVar, List<String> list, List<a> list2) {
        super(gVar);
        this.o = list;
        this.p = list2;
    }

    @Override // androidx.viewpager.widget.a
    public int a() {
        return this.p.size();
    }

    @Override // androidx.fragment.app.l
    public Fragment c(int i) {
        return this.p.get(i);
    }

    @Override // androidx.viewpager.widget.a
    @Nullable
    public CharSequence a(int i) {
        return this.o.get(i);
    }
}
