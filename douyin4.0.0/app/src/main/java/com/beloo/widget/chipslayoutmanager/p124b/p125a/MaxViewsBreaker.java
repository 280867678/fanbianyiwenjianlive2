package com.beloo.widget.chipslayoutmanager.p124b.p125a;

import com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.a.o */
/* loaded from: classes.dex */
public class MaxViewsBreaker extends RowBreakerDecorator {

    /* renamed from: a */
    private int f11811a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MaxViewsBreaker(int i, ILayoutRowBreaker hVar) {
        super(hVar);
        this.f11811a = i;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.p125a.RowBreakerDecorator, com.beloo.widget.chipslayoutmanager.p124b.p125a.ILayoutRowBreaker
    /* renamed from: a */
    public boolean mo32179a(AbstractLayouter aVar) {
        return super.mo32179a(aVar) || aVar.mo32139r() >= this.f11811a;
    }
}
