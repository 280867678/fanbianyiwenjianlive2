package com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: TianMeiFakeCommonVideosResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeCommonVideosResponse */
/* loaded from: classes.dex */
public final class TianMeiFakeCommonVideosResponse {
    private final List<TianMeiFakeVideo> vdieos;

    public TianMeiFakeCommonVideosResponse(List<TianMeiFakeVideo> list) {
        C5964j.m2153e(list, "vdieos");
        this.vdieos = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TianMeiFakeCommonVideosResponse copy$default(TianMeiFakeCommonVideosResponse tianMeiFakeCommonVideosResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = tianMeiFakeCommonVideosResponse.vdieos;
        }
        return tianMeiFakeCommonVideosResponse.copy(list);
    }

    public final List<TianMeiFakeVideo> component1() {
        return this.vdieos;
    }

    public final TianMeiFakeCommonVideosResponse copy(List<TianMeiFakeVideo> list) {
        C5964j.m2153e(list, "vdieos");
        return new TianMeiFakeCommonVideosResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TianMeiFakeCommonVideosResponse) && C5964j.m2157a(this.vdieos, ((TianMeiFakeCommonVideosResponse) obj).vdieos);
    }

    public final List<TianMeiFakeVideo> getVdieos() {
        return this.vdieos;
    }

    public int hashCode() {
        return this.vdieos.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("TianMeiFakeCommonVideosResponse(vdieos="), this.vdieos, ')');
    }
}
