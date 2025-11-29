package com.beloo.widget.chipslayoutmanager.p117b.p118a;

import com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.a.p */
/* loaded from: classes.dex */
class RTLBackwardRowBreaker implements ILayoutRowBreaker {
    @Override // com.beloo.widget.chipslayoutmanager.p117b.p118a.ILayoutRowBreaker
    /* renamed from: a */
    public boolean mo28331a(AbstractLayouter aVar) {
        return aVar.m28362y() + aVar.m28376A() > aVar.mo28147a() && aVar.m28362y() > aVar.mo28145c();
    }
}
