package com.beloo.widget.chipslayoutmanager.p117b.p119b;

import com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter;
import com.beloo.widget.chipslayoutmanager.p117b.ILayouter;
import com.beloo.widget.chipslayoutmanager.p117b.ILayouterListener;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.b.c */
/* loaded from: classes.dex */
class CriteriaAdditionalRow extends FinishingCriteriaDecorator implements IFinishingCriteria, ILayouterListener {

    /* renamed from: a */
    private int f10298a;

    /* renamed from: b */
    private int f10299b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CriteriaAdditionalRow(IFinishingCriteria pVar, int i) {
        super(pVar);
        this.f10298a = i;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.p119b.FinishingCriteriaDecorator, com.beloo.widget.chipslayoutmanager.p117b.p119b.IFinishingCriteria
    /* renamed from: a */
    public boolean mo28324a(AbstractLayouter aVar) {
        aVar.mo28298a((ILayouterListener) this);
        return super.mo28324a(aVar) && this.f10299b >= this.f10298a;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ILayouterListener
    /* renamed from: a */
    public void mo28287a(ILayouter hVar) {
        if (super.mo28324a((AbstractLayouter) hVar)) {
            this.f10299b++;
        }
    }
}
