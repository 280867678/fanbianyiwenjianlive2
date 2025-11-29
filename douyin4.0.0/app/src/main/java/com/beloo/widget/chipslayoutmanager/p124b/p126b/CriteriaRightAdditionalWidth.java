package com.beloo.widget.chipslayoutmanager.p124b.p126b;

import com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.b.i */
/* loaded from: classes.dex */
class CriteriaRightAdditionalWidth extends FinishingCriteriaDecorator {

    /* renamed from: a */
    private int f11835a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CriteriaRightAdditionalWidth(IFinishingCriteria pVar, int i) {
        super(pVar);
        this.f11835a = i;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.p126b.FinishingCriteriaDecorator, com.beloo.widget.chipslayoutmanager.p124b.p126b.IFinishingCriteria
    /* renamed from: a */
    public boolean mo32172a(AbstractLayouter aVar) {
        return super.mo32172a(aVar) && aVar.m32210y() > aVar.mo31996a() + this.f11835a;
    }
}
