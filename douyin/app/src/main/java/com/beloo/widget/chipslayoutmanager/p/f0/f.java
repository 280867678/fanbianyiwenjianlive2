package com.beloo.widget.chipslayoutmanager.p.f0;

import com.beloo.widget.chipslayoutmanager.p.a;

/* compiled from: CriteriaLeftAdditionalWidth.java */
/* loaded from: classes.dex */
class f extends n {

    /* renamed from: b  reason: collision with root package name */
    private int f3307b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(p pVar, int i) {
        super(pVar);
        this.f3307b = i;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.f0.n, com.beloo.widget.chipslayoutmanager.p.f0.p
    public boolean a(a aVar) {
        return super.a(aVar) && aVar.G() < aVar.f() - this.f3307b;
    }
}
