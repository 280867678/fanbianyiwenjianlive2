package com.qq.ssw.v2.nidongde.p014mt.api.model.response;

import java.util.List;
import tencent.p499pa.SerializedName;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MTV2NavInfoResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.mt.api.model.response.MTV2NavInfoResponse */
/* loaded from: classes.dex */
public final class MTV2NavInfoResponse {
    @SerializedName("class")
    private final List<MTV2NavInfo> navInfo;

    public MTV2NavInfoResponse(List<MTV2NavInfo> list) {
        C5964j.m2153e(list, "navInfo");
        this.navInfo = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MTV2NavInfoResponse copy$default(MTV2NavInfoResponse mTV2NavInfoResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = mTV2NavInfoResponse.navInfo;
        }
        return mTV2NavInfoResponse.copy(list);
    }

    public final List<MTV2NavInfo> component1() {
        return this.navInfo;
    }

    public final MTV2NavInfoResponse copy(List<MTV2NavInfo> list) {
        C5964j.m2153e(list, "navInfo");
        return new MTV2NavInfoResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MTV2NavInfoResponse) && C5964j.m2157a(this.navInfo, ((MTV2NavInfoResponse) obj).navInfo);
    }

    public final List<MTV2NavInfo> getNavInfo() {
        return this.navInfo;
    }

    public int hashCode() {
        return this.navInfo.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("MTV2NavInfoResponse(navInfo="), this.navInfo, ')');
    }
}
