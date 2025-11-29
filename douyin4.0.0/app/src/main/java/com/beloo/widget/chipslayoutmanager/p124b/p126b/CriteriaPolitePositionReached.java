package com.beloo.widget.chipslayoutmanager.p124b.p126b;

import com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter;
import com.beloo.widget.chipslayoutmanager.p124b.ILayouter;
import com.beloo.widget.chipslayoutmanager.p124b.ILayouterListener;
import com.beloo.widget.chipslayoutmanager.p124b.Item;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.b.h */
/* loaded from: classes.dex */
public class CriteriaPolitePositionReached extends FinishingCriteriaDecorator implements IFinishingCriteria, ILayouterListener {

    /* renamed from: a */
    private boolean f11833a;

    /* renamed from: b */
    private int f11834b;

    CriteriaPolitePositionReached(AbstractLayouter aVar, IFinishingCriteria pVar, int i) {
        super(pVar);
        this.f11834b = i;
        aVar.mo32146a((ILayouterListener) this);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.p126b.FinishingCriteriaDecorator, com.beloo.widget.chipslayoutmanager.p124b.p126b.IFinishingCriteria
    /* renamed from: a */
    public boolean mo32172a(AbstractLayouter aVar) {
        return super.mo32172a(aVar) || this.f11833a;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.ILayouterListener
    /* renamed from: a */
    public void mo32135a(ILayouter hVar) {
        if (!this.f11833a && hVar.mo32139r() != 0) {
            for (Item oVar : hVar.mo32142g()) {
                if (oVar.m32113b() == this.f11834b) {
                    this.f11833a = true;
                    return;
                }
            }
        }
    }
}
