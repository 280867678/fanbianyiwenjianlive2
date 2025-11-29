package com.beloo.widget.chipslayoutmanager.p124b.p126b;

import androidx.annotation.NonNull;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.b.s */
/* loaded from: classes.dex */
public class PreLayoutCriteriaFactory implements ICriteriaFactory {

    /* renamed from: a */
    private int f11838a;

    /* renamed from: b */
    private int f11839b;

    public PreLayoutCriteriaFactory(int i, int i2) {
        this.f11838a = i;
        this.f11839b = i2;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.p126b.ICriteriaFactory
    @NonNull
    /* renamed from: a */
    public IFinishingCriteria mo32171a() {
        return new CriteriaUpAdditionalHeight(new CriteriaUpLayouterFinished(), this.f11838a);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.p126b.ICriteriaFactory
    @NonNull
    /* renamed from: b */
    public IFinishingCriteria mo32170b() {
        return new CriteriaAdditionalRow(new CriteriaDownAdditionalHeight(new CriteriaDownLayouterFinished(), this.f11838a), this.f11839b);
    }
}
