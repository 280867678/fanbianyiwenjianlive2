package com.beloo.widget.chipslayoutmanager.p124b.p126b;

import androidx.annotation.NonNull;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.b.b */
/* loaded from: classes.dex */
public class ColumnsCriteriaFactory extends AbstractCriteriaFactory {
    @Override // com.beloo.widget.chipslayoutmanager.p124b.p126b.ICriteriaFactory
    @NonNull
    /* renamed from: a */
    public IFinishingCriteria mo32171a() {
        CriteriaLeftLayouterFinished gVar = new CriteriaLeftLayouterFinished();
        return this.f11826a != 0 ? new CriteriaLeftAdditionalWidth(gVar, this.f11826a) : gVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.p126b.ICriteriaFactory
    @NonNull
    /* renamed from: b */
    public IFinishingCriteria mo32170b() {
        IFinishingCriteria jVar = new CriteriaRightLayouterFinished();
        if (this.f11826a != 0) {
            jVar = new CriteriaRightAdditionalWidth(jVar, this.f11826a);
        }
        return this.f11827b != 0 ? new CriteriaAdditionalRow(jVar, this.f11827b) : jVar;
    }
}
