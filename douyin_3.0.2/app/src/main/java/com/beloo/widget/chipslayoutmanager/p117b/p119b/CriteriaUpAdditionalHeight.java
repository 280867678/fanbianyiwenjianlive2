package com.beloo.widget.chipslayoutmanager.p117b.p119b;

import com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.b.k */
/* loaded from: classes.dex */
class CriteriaUpAdditionalHeight extends FinishingCriteriaDecorator {

    /* renamed from: a */
    private int f10306a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CriteriaUpAdditionalHeight(IFinishingCriteria pVar, int i) {
        super(pVar);
        this.f10306a = i;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.p119b.FinishingCriteriaDecorator, com.beloo.widget.chipslayoutmanager.p117b.p119b.IFinishingCriteria
    /* renamed from: a */
    public boolean mo28324a(AbstractLayouter aVar) {
        return super.mo28324a(aVar) && aVar.mo28288w() < aVar.mo28144d() - this.f10306a;
    }
}
