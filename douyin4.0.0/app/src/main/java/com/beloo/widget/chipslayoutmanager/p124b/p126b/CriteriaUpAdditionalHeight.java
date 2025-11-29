package com.beloo.widget.chipslayoutmanager.p124b.p126b;

import com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.b.k */
/* loaded from: classes.dex */
class CriteriaUpAdditionalHeight extends FinishingCriteriaDecorator {

    /* renamed from: a */
    private int f11836a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CriteriaUpAdditionalHeight(IFinishingCriteria pVar, int i) {
        super(pVar);
        this.f11836a = i;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.p126b.FinishingCriteriaDecorator, com.beloo.widget.chipslayoutmanager.p124b.p126b.IFinishingCriteria
    /* renamed from: a */
    public boolean mo32172a(AbstractLayouter aVar) {
        return super.mo32172a(aVar) && aVar.mo32136w() < aVar.mo31993d() - this.f11836a;
    }
}
