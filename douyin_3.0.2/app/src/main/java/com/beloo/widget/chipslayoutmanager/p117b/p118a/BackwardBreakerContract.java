package com.beloo.widget.chipslayoutmanager.p117b.p118a;

import com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.a.a */
/* loaded from: classes.dex */
class BackwardBreakerContract extends RowBreakerDecorator {

    /* renamed from: a */
    private IRowBreaker f10274a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public BackwardBreakerContract(IRowBreaker iVar, ILayoutRowBreaker hVar) {
        super(hVar);
        this.f10274a = iVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.p118a.RowBreakerDecorator, com.beloo.widget.chipslayoutmanager.p117b.p118a.ILayoutRowBreaker
    /* renamed from: a */
    public boolean mo28331a(AbstractLayouter aVar) {
        return super.mo28331a(aVar) || this.f10274a.mo28334a(aVar.m28368h());
    }
}
