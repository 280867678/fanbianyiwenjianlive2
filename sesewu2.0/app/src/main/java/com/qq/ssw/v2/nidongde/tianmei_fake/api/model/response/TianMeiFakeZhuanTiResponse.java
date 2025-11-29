package com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: TianMeiFakeZhuanTiResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeZhuanTiResponse */
/* loaded from: classes.dex */
public final class TianMeiFakeZhuanTiResponse {
    private final List<TianMeiFakeZhuanTi> cates;

    public TianMeiFakeZhuanTiResponse(List<TianMeiFakeZhuanTi> list) {
        C5964j.m2153e(list, "cates");
        this.cates = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TianMeiFakeZhuanTiResponse copy$default(TianMeiFakeZhuanTiResponse tianMeiFakeZhuanTiResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = tianMeiFakeZhuanTiResponse.cates;
        }
        return tianMeiFakeZhuanTiResponse.copy(list);
    }

    public final List<TianMeiFakeZhuanTi> component1() {
        return this.cates;
    }

    public final TianMeiFakeZhuanTiResponse copy(List<TianMeiFakeZhuanTi> list) {
        C5964j.m2153e(list, "cates");
        return new TianMeiFakeZhuanTiResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TianMeiFakeZhuanTiResponse) && C5964j.m2157a(this.cates, ((TianMeiFakeZhuanTiResponse) obj).cates);
    }

    public final List<TianMeiFakeZhuanTi> getCates() {
        return this.cates;
    }

    public int hashCode() {
        return this.cates.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("TianMeiFakeZhuanTiResponse(cates="), this.cates, ')');
    }
}
