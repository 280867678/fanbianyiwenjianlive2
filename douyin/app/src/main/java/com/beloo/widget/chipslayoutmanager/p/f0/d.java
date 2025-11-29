package com.beloo.widget.chipslayoutmanager.p.f0;

import com.beloo.widget.chipslayoutmanager.p.a;

/* compiled from: CriteriaDownAdditionalHeight.java */
/* loaded from: classes.dex */
class d extends n {

    /* renamed from: b  reason: collision with root package name */
    private int f3305b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(p pVar, int i) {
        super(pVar);
        this.f3305b = i;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.f0.n, com.beloo.widget.chipslayoutmanager.p.f0.p
    public boolean a(a aVar) {
        return super.a(aVar) && aVar.t() > aVar.e() + this.f3305b;
    }
}
