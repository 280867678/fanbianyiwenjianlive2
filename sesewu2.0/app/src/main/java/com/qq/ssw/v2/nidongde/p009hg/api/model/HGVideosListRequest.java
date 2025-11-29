package com.qq.ssw.v2.nidongde.p009hg.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: HGVideosListRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.hg.api.model.HGVideosListRequest */
/* loaded from: classes.dex */
public final class HGVideosListRequest {
    private final String moduleId;
    private final String pageNo;
    private final String pageSize;
    private final String selectionType;

    public HGVideosListRequest(String str, String str2, String str3, String str4) {
        outline.m3608p0(str, "selectionType", str2, "pageNo", str3, "pageSize", str4, "moduleId");
        this.selectionType = str;
        this.pageNo = str2;
        this.pageSize = str3;
        this.moduleId = str4;
    }

    public static /* synthetic */ HGVideosListRequest copy$default(HGVideosListRequest hGVideosListRequest, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = hGVideosListRequest.selectionType;
        }
        if ((i & 2) != 0) {
            str2 = hGVideosListRequest.pageNo;
        }
        if ((i & 4) != 0) {
            str3 = hGVideosListRequest.pageSize;
        }
        if ((i & 8) != 0) {
            str4 = hGVideosListRequest.moduleId;
        }
        return hGVideosListRequest.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.selectionType;
    }

    public final String component2() {
        return this.pageNo;
    }

    public final String component3() {
        return this.pageSize;
    }

    public final String component4() {
        return this.moduleId;
    }

    public final HGVideosListRequest copy(String str, String str2, String str3, String str4) {
        C5964j.m2153e(str, "selectionType");
        C5964j.m2153e(str2, "pageNo");
        C5964j.m2153e(str3, "pageSize");
        C5964j.m2153e(str4, "moduleId");
        return new HGVideosListRequest(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HGVideosListRequest)) {
            return false;
        }
        HGVideosListRequest hGVideosListRequest = (HGVideosListRequest) obj;
        return C5964j.m2157a(this.selectionType, hGVideosListRequest.selectionType) && C5964j.m2157a(this.pageNo, hGVideosListRequest.pageNo) && C5964j.m2157a(this.pageSize, hGVideosListRequest.pageSize) && C5964j.m2157a(this.moduleId, hGVideosListRequest.moduleId);
    }

    public final String getModuleId() {
        return this.moduleId;
    }

    public final String getPageNo() {
        return this.pageNo;
    }

    public final String getPageSize() {
        return this.pageSize;
    }

    public final String getSelectionType() {
        return this.selectionType;
    }

    public int hashCode() {
        return this.moduleId.hashCode() + outline.m3647S(this.pageSize, outline.m3647S(this.pageNo, this.selectionType.hashCode() * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("HGVideosListRequest(selectionType=");
        T.append(this.selectionType);
        T.append(", pageNo=");
        T.append(this.pageNo);
        T.append(", pageSize=");
        T.append(this.pageSize);
        T.append(", moduleId=");
        return outline.m3654L(T, this.moduleId, ')');
    }
}
