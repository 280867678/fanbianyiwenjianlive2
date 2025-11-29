package com.beloo.widget.chipslayoutmanager.p124b.p126b;

import com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.b.d */
/* loaded from: classes.dex */
class CriteriaDownAdditionalHeight extends FinishingCriteriaDecorator {

    /* renamed from: a */
    private int f11830a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CriteriaDownAdditionalHeight(IFinishingCriteria pVar, int i) {
        super(pVar);
        this.f11830a = i;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.p126b.FinishingCriteriaDecorator, com.beloo.widget.chipslayoutmanager.p124b.p126b.IFinishingCriteria
    /* renamed from: a */
    public boolean mo32172a(AbstractLayouter aVar) {
        return super.mo32172a(aVar) && aVar.mo32138s() > aVar.mo31995b() + this.f11830a;
    }
}
