package com.beloo.widget.chipslayoutmanager.p117b.p119b;

import androidx.annotation.NonNull;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.b.s */
/* loaded from: classes.dex */
public class PreLayoutCriteriaFactory implements ICriteriaFactory {

    /* renamed from: a */
    private int f10308a;

    /* renamed from: b */
    private int f10309b;

    public PreLayoutCriteriaFactory(int i, int i2) {
        this.f10308a = i;
        this.f10309b = i2;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.p119b.ICriteriaFactory
    @NonNull
    /* renamed from: a */
    public IFinishingCriteria mo28323a() {
        return new CriteriaUpAdditionalHeight(new CriteriaUpLayouterFinished(), this.f10308a);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.p119b.ICriteriaFactory
    @NonNull
    /* renamed from: b */
    public IFinishingCriteria mo28322b() {
        return new CriteriaAdditionalRow(new CriteriaDownAdditionalHeight(new CriteriaDownLayouterFinished(), this.f10308a), this.f10309b);
    }
}
