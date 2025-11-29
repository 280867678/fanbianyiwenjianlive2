package com.beloo.widget.chipslayoutmanager.p124b.p126b;

import com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter;
import com.beloo.widget.chipslayoutmanager.p124b.ILayouter;
import com.beloo.widget.chipslayoutmanager.p124b.ILayouterListener;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.b.c */
/* loaded from: classes.dex */
class CriteriaAdditionalRow extends FinishingCriteriaDecorator implements IFinishingCriteria, ILayouterListener {

    /* renamed from: a */
    private int f11828a;

    /* renamed from: b */
    private int f11829b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CriteriaAdditionalRow(IFinishingCriteria pVar, int i) {
        super(pVar);
        this.f11828a = i;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.p126b.FinishingCriteriaDecorator, com.beloo.widget.chipslayoutmanager.p124b.p126b.IFinishingCriteria
    /* renamed from: a */
    public boolean mo32172a(AbstractLayouter aVar) {
        aVar.mo32146a((ILayouterListener) this);
        return super.mo32172a(aVar) && this.f11829b >= this.f11828a;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ILayouterListener
    /* renamed from: a */
    public void mo32135a(ILayouter hVar) {
        if (super.mo32172a((AbstractLayouter) hVar)) {
            this.f11829b++;
        }
    }
}
