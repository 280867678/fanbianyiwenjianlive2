package com.beloo.widget.chipslayoutmanager.p124b.p125a;

import com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.a.s */
/* loaded from: classes.dex */
class RowBreakerDecorator implements ILayoutRowBreaker {

    /* renamed from: a */
    private ILayoutRowBreaker f11812a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RowBreakerDecorator(ILayoutRowBreaker hVar) {
        this.f11812a = hVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.p125a.ILayoutRowBreaker
    /* renamed from: a */
    public boolean mo32179a(AbstractLayouter aVar) {
        return this.f11812a.mo32179a(aVar);
    }
}
