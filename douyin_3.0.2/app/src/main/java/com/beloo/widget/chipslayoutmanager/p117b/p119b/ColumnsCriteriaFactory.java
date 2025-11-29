package com.beloo.widget.chipslayoutmanager.p117b.p119b;

import androidx.annotation.NonNull;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.b.b */
/* loaded from: classes.dex */
public class ColumnsCriteriaFactory extends AbstractCriteriaFactory {
    @Override // com.beloo.widget.chipslayoutmanager.p117b.p119b.ICriteriaFactory
    @NonNull
    /* renamed from: a */
    public IFinishingCriteria mo28323a() {
        CriteriaLeftLayouterFinished gVar = new CriteriaLeftLayouterFinished();
        return this.f10296a != 0 ? new CriteriaLeftAdditionalWidth(gVar, this.f10296a) : gVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.p119b.ICriteriaFactory
    @NonNull
    /* renamed from: b */
    public IFinishingCriteria mo28322b() {
        IFinishingCriteria jVar = new CriteriaRightLayouterFinished();
        if (this.f10296a != 0) {
            jVar = new CriteriaRightAdditionalWidth(jVar, this.f10296a);
        }
        return this.f10297b != 0 ? new CriteriaAdditionalRow(jVar, this.f10297b) : jVar;
    }
}
