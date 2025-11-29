package com.beloo.widget.chipslayoutmanager.p117b.p119b;

import com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.b.e */
/* loaded from: classes.dex */
class CriteriaDownLayouterFinished implements IFinishingCriteria {

    /* renamed from: a */
    private boolean f10301a;

    @Override // com.beloo.widget.chipslayoutmanager.p117b.p119b.IFinishingCriteria
    /* renamed from: a */
    public boolean mo28324a(AbstractLayouter aVar) {
        this.f10301a = this.f10301a || aVar.mo28290s() >= aVar.mo28146b();
        return this.f10301a;
    }
}
