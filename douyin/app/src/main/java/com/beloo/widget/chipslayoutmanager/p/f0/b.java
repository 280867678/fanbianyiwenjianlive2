package com.beloo.widget.chipslayoutmanager.p.f0;

import androidx.annotation.NonNull;

/* compiled from: ColumnsCriteriaFactory.java */
/* loaded from: classes.dex */
public class b extends a {
    @Override // com.beloo.widget.chipslayoutmanager.p.f0.o
    @NonNull
    public p a() {
        g gVar = new g();
        int i = this.f3301a;
        return i != 0 ? new f(gVar, i) : gVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.f0.o
    @NonNull
    public p b() {
        p jVar = new j();
        int i = this.f3301a;
        if (i != 0) {
            jVar = new i(jVar, i);
        }
        int i2 = this.f3302b;
        return i2 != 0 ? new c(jVar, i2) : jVar;
    }
}
