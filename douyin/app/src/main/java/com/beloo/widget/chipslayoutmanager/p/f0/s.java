package com.beloo.widget.chipslayoutmanager.p.f0;

import androidx.annotation.NonNull;

/* compiled from: PreLayoutCriteriaFactory.java */
/* loaded from: classes.dex */
public class s implements o {

    /* renamed from: a  reason: collision with root package name */
    private int f3313a;

    /* renamed from: b  reason: collision with root package name */
    private int f3314b;

    public s(int i, int i2) {
        this.f3313a = i;
        this.f3314b = i2;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.f0.o
    @NonNull
    public p a() {
        return new k(new l(), this.f3313a);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.f0.o
    @NonNull
    public p b() {
        return new c(new d(new e(), this.f3313a), this.f3314b);
    }
}
