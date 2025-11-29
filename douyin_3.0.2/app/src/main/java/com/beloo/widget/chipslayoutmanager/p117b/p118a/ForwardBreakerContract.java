package com.beloo.widget.chipslayoutmanager.p117b.p118a;

import com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.a.f */
/* loaded from: classes.dex */
class ForwardBreakerContract extends RowBreakerDecorator {

    /* renamed from: a */
    private IRowBreaker f10280a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ForwardBreakerContract(IRowBreaker iVar, ILayoutRowBreaker hVar) {
        super(hVar);
        this.f10280a = iVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.p118a.RowBreakerDecorator, com.beloo.widget.chipslayoutmanager.p117b.p118a.ILayoutRowBreaker
    /* renamed from: a */
    public boolean mo28331a(AbstractLayouter aVar) {
        if (!super.mo28331a(aVar)) {
            return aVar.m28368h() != 0 && this.f10280a.mo28334a(aVar.m28368h() - 1);
        }
        return true;
    }
}
