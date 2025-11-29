package com.beloo.widget.chipslayoutmanager.p117b.p118a;

import com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.a.o */
/* loaded from: classes.dex */
public class MaxViewsBreaker extends RowBreakerDecorator {

    /* renamed from: a */
    private int f10281a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MaxViewsBreaker(int i, ILayoutRowBreaker hVar) {
        super(hVar);
        this.f10281a = i;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.p118a.RowBreakerDecorator, com.beloo.widget.chipslayoutmanager.p117b.p118a.ILayoutRowBreaker
    /* renamed from: a */
    public boolean mo28331a(AbstractLayouter aVar) {
        return super.mo28331a(aVar) || aVar.mo28291r() >= this.f10281a;
    }
}
