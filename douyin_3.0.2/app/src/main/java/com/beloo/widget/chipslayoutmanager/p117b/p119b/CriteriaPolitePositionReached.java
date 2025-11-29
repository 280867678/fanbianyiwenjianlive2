package com.beloo.widget.chipslayoutmanager.p117b.p119b;

import com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter;
import com.beloo.widget.chipslayoutmanager.p117b.ILayouter;
import com.beloo.widget.chipslayoutmanager.p117b.ILayouterListener;
import com.beloo.widget.chipslayoutmanager.p117b.Item;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.b.h */
/* loaded from: classes.dex */
public class CriteriaPolitePositionReached extends FinishingCriteriaDecorator implements IFinishingCriteria, ILayouterListener {

    /* renamed from: a */
    private boolean f10303a;

    /* renamed from: b */
    private int f10304b;

    CriteriaPolitePositionReached(AbstractLayouter aVar, IFinishingCriteria pVar, int i) {
        super(pVar);
        this.f10304b = i;
        aVar.mo28298a((ILayouterListener) this);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.p119b.FinishingCriteriaDecorator, com.beloo.widget.chipslayoutmanager.p117b.p119b.IFinishingCriteria
    /* renamed from: a */
    public boolean mo28324a(AbstractLayouter aVar) {
        return super.mo28324a(aVar) || this.f10303a;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.ILayouterListener
    /* renamed from: a */
    public void mo28287a(ILayouter hVar) {
        if (!this.f10303a && hVar.mo28291r() != 0) {
            for (Item oVar : hVar.mo28294g()) {
                if (oVar.m28265b() == this.f10304b) {
                    this.f10303a = true;
                    return;
                }
            }
        }
    }
}
