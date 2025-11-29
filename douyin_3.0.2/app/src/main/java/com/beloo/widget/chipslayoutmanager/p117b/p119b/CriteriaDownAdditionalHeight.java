package com.beloo.widget.chipslayoutmanager.p117b.p119b;

import com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.b.d */
/* loaded from: classes.dex */
class CriteriaDownAdditionalHeight extends FinishingCriteriaDecorator {

    /* renamed from: a */
    private int f10300a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CriteriaDownAdditionalHeight(IFinishingCriteria pVar, int i) {
        super(pVar);
        this.f10300a = i;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.p119b.FinishingCriteriaDecorator, com.beloo.widget.chipslayoutmanager.p117b.p119b.IFinishingCriteria
    /* renamed from: a */
    public boolean mo28324a(AbstractLayouter aVar) {
        return super.mo28324a(aVar) && aVar.mo28290s() > aVar.mo28146b() + this.f10300a;
    }
}
