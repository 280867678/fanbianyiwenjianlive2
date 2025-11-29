package com.beloo.widget.chipslayoutmanager.p124b.p126b;

import androidx.annotation.NonNull;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.b.t */
/* loaded from: classes.dex */
public class RowsCriteriaFactory extends AbstractCriteriaFactory implements ICriteriaFactory {
    @Override // com.beloo.widget.chipslayoutmanager.p124b.p126b.ICriteriaFactory
    @NonNull
    /* renamed from: a */
    public IFinishingCriteria mo32171a() {
        CriteriaUpLayouterFinished lVar = new CriteriaUpLayouterFinished();
        return this.f11826a != 0 ? new CriteriaUpAdditionalHeight(lVar, this.f11826a) : lVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.p126b.ICriteriaFactory
    @NonNull
    /* renamed from: b */
    public IFinishingCriteria mo32170b() {
        IFinishingCriteria eVar = new CriteriaDownLayouterFinished();
        if (this.f11826a != 0) {
            eVar = new CriteriaDownAdditionalHeight(eVar, this.f11826a);
        }
        return this.f11827b != 0 ? new CriteriaAdditionalRow(eVar, this.f11827b) : eVar;
    }
}
