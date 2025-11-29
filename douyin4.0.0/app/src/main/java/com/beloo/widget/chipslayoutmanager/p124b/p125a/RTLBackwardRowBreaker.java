package com.beloo.widget.chipslayoutmanager.p124b.p125a;

import com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.a.p */
/* loaded from: classes.dex */
class RTLBackwardRowBreaker implements ILayoutRowBreaker {
    @Override // com.beloo.widget.chipslayoutmanager.p124b.p125a.ILayoutRowBreaker
    /* renamed from: a */
    public boolean mo32179a(AbstractLayouter aVar) {
        return aVar.m32210y() + aVar.m32224A() > aVar.mo31996a() && aVar.m32210y() > aVar.mo31994c();
    }
}
