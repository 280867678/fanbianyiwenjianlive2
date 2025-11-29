package com.beloo.widget.chipslayoutmanager.p124b.p126b;

import com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.b.e */
/* loaded from: classes.dex */
class CriteriaDownLayouterFinished implements IFinishingCriteria {

    /* renamed from: a */
    private boolean f11831a;

    @Override // com.beloo.widget.chipslayoutmanager.p124b.p126b.IFinishingCriteria
    /* renamed from: a */
    public boolean mo32172a(AbstractLayouter aVar) {
        this.f11831a = this.f11831a || aVar.mo32138s() >= aVar.mo31995b();
        return this.f11831a;
    }
}
