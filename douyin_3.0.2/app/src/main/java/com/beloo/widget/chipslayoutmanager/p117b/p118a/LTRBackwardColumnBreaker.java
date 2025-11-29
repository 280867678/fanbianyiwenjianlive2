package com.beloo.widget.chipslayoutmanager.p117b.p118a;

import com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.a.j */
/* loaded from: classes.dex */
public class LTRBackwardColumnBreaker implements ILayoutRowBreaker {
    @Override // com.beloo.widget.chipslayoutmanager.p117b.p118a.ILayoutRowBreaker
    /* renamed from: a */
    public boolean mo28331a(AbstractLayouter aVar) {
        return aVar.mo28288w() - aVar.m28375B() < aVar.mo28144d() && aVar.mo28288w() < aVar.mo28146b();
    }
}
