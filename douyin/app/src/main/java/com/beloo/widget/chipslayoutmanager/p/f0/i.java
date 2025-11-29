package com.beloo.widget.chipslayoutmanager.p.f0;

import com.beloo.widget.chipslayoutmanager.p.a;

/* compiled from: CriteriaRightAdditionalWidth.java */
/* loaded from: classes.dex */
class i extends n {

    /* renamed from: b  reason: collision with root package name */
    private int f3310b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(p pVar, int i) {
        super(pVar);
        this.f3310b = i;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.f0.n, com.beloo.widget.chipslayoutmanager.p.f0.p
    public boolean a(a aVar) {
        return super.a(aVar) && aVar.F() > aVar.k() + this.f3310b;
    }
}
