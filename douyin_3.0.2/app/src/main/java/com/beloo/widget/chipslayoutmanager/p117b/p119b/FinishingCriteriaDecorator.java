package com.beloo.widget.chipslayoutmanager.p117b.p119b;

import com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.b.n */
/* loaded from: classes.dex */
abstract class FinishingCriteriaDecorator implements IFinishingCriteria {

    /* renamed from: a */
    private IFinishingCriteria f10307a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FinishingCriteriaDecorator(IFinishingCriteria pVar) {
        this.f10307a = pVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.p119b.IFinishingCriteria
    /* renamed from: a */
    public boolean mo28324a(AbstractLayouter aVar) {
        return this.f10307a.mo28324a(aVar);
    }
}
