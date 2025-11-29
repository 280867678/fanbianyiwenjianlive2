package com.beloo.widget.chipslayoutmanager.p124b.p126b;

import com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.b.n */
/* loaded from: classes.dex */
abstract class FinishingCriteriaDecorator implements IFinishingCriteria {

    /* renamed from: a */
    private IFinishingCriteria f11837a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FinishingCriteriaDecorator(IFinishingCriteria pVar) {
        this.f11837a = pVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.p126b.IFinishingCriteria
    /* renamed from: a */
    public boolean mo32172a(AbstractLayouter aVar) {
        return this.f11837a.mo32172a(aVar);
    }
}
