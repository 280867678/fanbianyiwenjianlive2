package com.beloo.widget.chipslayoutmanager.p.f0;

import androidx.annotation.NonNull;

/* compiled from: RowsCriteriaFactory.java */
/* loaded from: classes.dex */
public class t extends a implements o {
    @Override // com.beloo.widget.chipslayoutmanager.p.f0.o
    @NonNull
    public p a() {
        l lVar = new l();
        int i = this.f3301a;
        return i != 0 ? new k(lVar, i) : lVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.f0.o
    @NonNull
    public p b() {
        p eVar = new e();
        int i = this.f3301a;
        if (i != 0) {
            eVar = new d(eVar, i);
        }
        int i2 = this.f3302b;
        return i2 != 0 ? new c(eVar, i2) : eVar;
    }
}
