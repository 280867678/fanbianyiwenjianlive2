package com.beloo.widget.chipslayoutmanager.p117b.p118a;

import com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.a.s */
/* loaded from: classes.dex */
class RowBreakerDecorator implements ILayoutRowBreaker {

    /* renamed from: a */
    private ILayoutRowBreaker f10282a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RowBreakerDecorator(ILayoutRowBreaker hVar) {
        this.f10282a = hVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.p118a.ILayoutRowBreaker
    /* renamed from: a */
    public boolean mo28331a(AbstractLayouter aVar) {
        return this.f10282a.mo28331a(aVar);
    }
}
