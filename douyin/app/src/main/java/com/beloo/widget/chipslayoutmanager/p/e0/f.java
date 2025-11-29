package com.beloo.widget.chipslayoutmanager.p.e0;

import com.beloo.widget.chipslayoutmanager.p.a;

/* compiled from: ForwardBreakerContract.java */
/* loaded from: classes.dex */
class f extends s {

    /* renamed from: b  reason: collision with root package name */
    private i f3298b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(i iVar, h hVar) {
        super(hVar);
        this.f3298b = iVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.e0.s, com.beloo.widget.chipslayoutmanager.p.e0.h
    public boolean a(a aVar) {
        if (!super.a(aVar)) {
            return aVar.y() != 0 && this.f3298b.a(aVar.y() - 1);
        }
        return true;
    }
}
