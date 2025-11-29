package com.beloo.widget.chipslayoutmanager.p117b.p119b;

import com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.b.f */
/* loaded from: classes.dex */
class CriteriaLeftAdditionalWidth extends FinishingCriteriaDecorator {

    /* renamed from: a */
    private int f10302a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CriteriaLeftAdditionalWidth(IFinishingCriteria pVar, int i) {
        super(pVar);
        this.f10302a = i;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.p119b.FinishingCriteriaDecorator, com.beloo.widget.chipslayoutmanager.p117b.p119b.IFinishingCriteria
    /* renamed from: a */
    public boolean mo28324a(AbstractLayouter aVar) {
        return super.mo28324a(aVar) && aVar.m28361z() < aVar.mo28145c() - this.f10302a;
    }
}
