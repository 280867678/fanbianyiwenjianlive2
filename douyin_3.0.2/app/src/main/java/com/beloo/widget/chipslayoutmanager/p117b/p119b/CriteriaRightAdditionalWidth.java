package com.beloo.widget.chipslayoutmanager.p117b.p119b;

import com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.b.i */
/* loaded from: classes.dex */
class CriteriaRightAdditionalWidth extends FinishingCriteriaDecorator {

    /* renamed from: a */
    private int f10305a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CriteriaRightAdditionalWidth(IFinishingCriteria pVar, int i) {
        super(pVar);
        this.f10305a = i;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.p119b.FinishingCriteriaDecorator, com.beloo.widget.chipslayoutmanager.p117b.p119b.IFinishingCriteria
    /* renamed from: a */
    public boolean mo28324a(AbstractLayouter aVar) {
        return super.mo28324a(aVar) && aVar.m28362y() > aVar.mo28147a() + this.f10305a;
    }
}
