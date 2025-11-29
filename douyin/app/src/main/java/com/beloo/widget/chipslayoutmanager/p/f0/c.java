package com.beloo.widget.chipslayoutmanager.p.f0;

import com.beloo.widget.chipslayoutmanager.p.a;
import com.beloo.widget.chipslayoutmanager.p.h;
import com.beloo.widget.chipslayoutmanager.p.j;

/* compiled from: CriteriaAdditionalRow.java */
/* loaded from: classes.dex */
class c extends n implements p, j {

    /* renamed from: b  reason: collision with root package name */
    private int f3303b;

    /* renamed from: c  reason: collision with root package name */
    private int f3304c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(p pVar, int i) {
        super(pVar);
        this.f3303b = i;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.f0.n, com.beloo.widget.chipslayoutmanager.p.f0.p
    public boolean a(a aVar) {
        aVar.b(this);
        return super.a(aVar) && this.f3304c >= this.f3303b;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.j
    public void a(h hVar) {
        if (super.a((a) hVar)) {
            this.f3304c++;
        }
    }
}
