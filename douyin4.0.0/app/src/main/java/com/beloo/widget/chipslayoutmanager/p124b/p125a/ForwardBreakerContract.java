package com.beloo.widget.chipslayoutmanager.p124b.p125a;

import com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.a.f */
/* loaded from: classes.dex */
class ForwardBreakerContract extends RowBreakerDecorator {

    /* renamed from: a */
    private IRowBreaker f11810a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ForwardBreakerContract(IRowBreaker iVar, ILayoutRowBreaker hVar) {
        super(hVar);
        this.f11810a = iVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.p125a.RowBreakerDecorator, com.beloo.widget.chipslayoutmanager.p124b.p125a.ILayoutRowBreaker
    /* renamed from: a */
    public boolean mo32179a(AbstractLayouter aVar) {
        if (!super.mo32179a(aVar)) {
            return aVar.m32216h() != 0 && this.f11810a.mo32182a(aVar.m32216h() - 1);
        }
        return true;
    }
}
