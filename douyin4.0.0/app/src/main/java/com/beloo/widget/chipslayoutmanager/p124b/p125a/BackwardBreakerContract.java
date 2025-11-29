package com.beloo.widget.chipslayoutmanager.p124b.p125a;

import com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.a.a */
/* loaded from: classes.dex */
class BackwardBreakerContract extends RowBreakerDecorator {

    /* renamed from: a */
    private IRowBreaker f11804a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public BackwardBreakerContract(IRowBreaker iVar, ILayoutRowBreaker hVar) {
        super(hVar);
        this.f11804a = iVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.p125a.RowBreakerDecorator, com.beloo.widget.chipslayoutmanager.p124b.p125a.ILayoutRowBreaker
    /* renamed from: a */
    public boolean mo32179a(AbstractLayouter aVar) {
        return super.mo32179a(aVar) || this.f11804a.mo32182a(aVar.m32216h());
    }
}
