package com.beloo.widget.chipslayoutmanager.p124b.p126b;

import com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.b.f */
/* loaded from: classes.dex */
class CriteriaLeftAdditionalWidth extends FinishingCriteriaDecorator {

    /* renamed from: a */
    private int f11832a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CriteriaLeftAdditionalWidth(IFinishingCriteria pVar, int i) {
        super(pVar);
        this.f11832a = i;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.p126b.FinishingCriteriaDecorator, com.beloo.widget.chipslayoutmanager.p124b.p126b.IFinishingCriteria
    /* renamed from: a */
    public boolean mo32172a(AbstractLayouter aVar) {
        return super.mo32172a(aVar) && aVar.m32209z() < aVar.mo31994c() - this.f11832a;
    }
}
