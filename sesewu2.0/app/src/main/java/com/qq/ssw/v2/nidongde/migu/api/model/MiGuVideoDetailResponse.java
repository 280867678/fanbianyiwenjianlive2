package com.qq.ssw.v2.nidongde.migu.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MiGuVideoDetailResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.migu.api.model.MiGuVideoDetailResponse */
/* loaded from: classes.dex */
public final class MiGuVideoDetailResponse {
    private final MiGuVideoDetail details;
    private final List<MiGuVIdeo> recommlist;

    public MiGuVideoDetailResponse(MiGuVideoDetail miGuVideoDetail, List<MiGuVIdeo> list) {
        C5964j.m2153e(miGuVideoDetail, "details");
        C5964j.m2153e(list, "recommlist");
        this.details = miGuVideoDetail;
        this.recommlist = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MiGuVideoDetailResponse copy$default(MiGuVideoDetailResponse miGuVideoDetailResponse, MiGuVideoDetail miGuVideoDetail, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            miGuVideoDetail = miGuVideoDetailResponse.details;
        }
        if ((i & 2) != 0) {
            list = miGuVideoDetailResponse.recommlist;
        }
        return miGuVideoDetailResponse.copy(miGuVideoDetail, list);
    }

    public final MiGuVideoDetail component1() {
        return this.details;
    }

    public final List<MiGuVIdeo> component2() {
        return this.recommlist;
    }

    public final MiGuVideoDetailResponse copy(MiGuVideoDetail miGuVideoDetail, List<MiGuVIdeo> list) {
        C5964j.m2153e(miGuVideoDetail, "details");
        C5964j.m2153e(list, "recommlist");
        return new MiGuVideoDetailResponse(miGuVideoDetail, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MiGuVideoDetailResponse)) {
            return false;
        }
        MiGuVideoDetailResponse miGuVideoDetailResponse = (MiGuVideoDetailResponse) obj;
        return C5964j.m2157a(this.details, miGuVideoDetailResponse.details) && C5964j.m2157a(this.recommlist, miGuVideoDetailResponse.recommlist);
    }

    public final MiGuVideoDetail getDetails() {
        return this.details;
    }

    public final List<MiGuVIdeo> getRecommlist() {
        return this.recommlist;
    }

    public int hashCode() {
        return this.recommlist.hashCode() + (this.details.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("MiGuVideoDetailResponse(details=");
        T.append(this.details);
        T.append(", recommlist=");
        return outline.m3651O(T, this.recommlist, ')');
    }
}
