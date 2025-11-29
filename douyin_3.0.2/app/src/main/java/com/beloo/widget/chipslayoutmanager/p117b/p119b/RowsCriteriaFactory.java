package com.beloo.widget.chipslayoutmanager.p117b.p119b;

import androidx.annotation.NonNull;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.b.t */
/* loaded from: classes.dex */
public class RowsCriteriaFactory extends AbstractCriteriaFactory implements ICriteriaFactory {
    @Override // com.beloo.widget.chipslayoutmanager.p117b.p119b.ICriteriaFactory
    @NonNull
    /* renamed from: a */
    public IFinishingCriteria mo28323a() {
        CriteriaUpLayouterFinished lVar = new CriteriaUpLayouterFinished();
        return this.f10296a != 0 ? new CriteriaUpAdditionalHeight(lVar, this.f10296a) : lVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.p119b.ICriteriaFactory
    @NonNull
    /* renamed from: b */
    public IFinishingCriteria mo28322b() {
        IFinishingCriteria eVar = new CriteriaDownLayouterFinished();
        if (this.f10296a != 0) {
            eVar = new CriteriaDownAdditionalHeight(eVar, this.f10296a);
        }
        return this.f10297b != 0 ? new CriteriaAdditionalRow(eVar, this.f10297b) : eVar;
    }
}
