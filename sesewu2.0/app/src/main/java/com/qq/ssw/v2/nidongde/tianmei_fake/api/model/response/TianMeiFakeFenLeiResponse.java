package com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: TianMeiFakeFenLeiResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeFenLeiResponse */
/* loaded from: classes.dex */
public final class TianMeiFakeFenLeiResponse {
    private final List<TianMeiFakeFenLei> cates;

    public TianMeiFakeFenLeiResponse(List<TianMeiFakeFenLei> list) {
        C5964j.m2153e(list, "cates");
        this.cates = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TianMeiFakeFenLeiResponse copy$default(TianMeiFakeFenLeiResponse tianMeiFakeFenLeiResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = tianMeiFakeFenLeiResponse.cates;
        }
        return tianMeiFakeFenLeiResponse.copy(list);
    }

    public final List<TianMeiFakeFenLei> component1() {
        return this.cates;
    }

    public final TianMeiFakeFenLeiResponse copy(List<TianMeiFakeFenLei> list) {
        C5964j.m2153e(list, "cates");
        return new TianMeiFakeFenLeiResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TianMeiFakeFenLeiResponse) && C5964j.m2157a(this.cates, ((TianMeiFakeFenLeiResponse) obj).cates);
    }

    public final List<TianMeiFakeFenLei> getCates() {
        return this.cates;
    }

    public int hashCode() {
        return this.cates.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("TianMeiFakeFenLeiResponse(cates="), this.cates, ')');
    }
}
