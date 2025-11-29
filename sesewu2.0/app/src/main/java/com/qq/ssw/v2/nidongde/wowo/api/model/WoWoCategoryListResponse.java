package com.qq.ssw.v2.nidongde.wowo.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: WoWoCategoryListResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.wowo.api.model.WoWoCategoryListResponse */
/* loaded from: classes.dex */
public final class WoWoCategoryListResponse {
    private final List<WoWoCategory> classifyList;
    private final List<WoWoVideo> data;

    public WoWoCategoryListResponse(List<WoWoCategory> list, List<WoWoVideo> list2) {
        C5964j.m2153e(list, "classifyList");
        C5964j.m2153e(list2, "data");
        this.classifyList = list;
        this.data = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WoWoCategoryListResponse copy$default(WoWoCategoryListResponse woWoCategoryListResponse, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = woWoCategoryListResponse.classifyList;
        }
        if ((i & 2) != 0) {
            list2 = woWoCategoryListResponse.data;
        }
        return woWoCategoryListResponse.copy(list, list2);
    }

    public final List<WoWoCategory> component1() {
        return this.classifyList;
    }

    public final List<WoWoVideo> component2() {
        return this.data;
    }

    public final WoWoCategoryListResponse copy(List<WoWoCategory> list, List<WoWoVideo> list2) {
        C5964j.m2153e(list, "classifyList");
        C5964j.m2153e(list2, "data");
        return new WoWoCategoryListResponse(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WoWoCategoryListResponse)) {
            return false;
        }
        WoWoCategoryListResponse woWoCategoryListResponse = (WoWoCategoryListResponse) obj;
        return C5964j.m2157a(this.classifyList, woWoCategoryListResponse.classifyList) && C5964j.m2157a(this.data, woWoCategoryListResponse.data);
    }

    public final List<WoWoCategory> getClassifyList() {
        return this.classifyList;
    }

    public final List<WoWoVideo> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode() + (this.classifyList.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("WoWoCategoryListResponse(classifyList=");
        T.append(this.classifyList);
        T.append(", data=");
        return outline.m3651O(T, this.data, ')');
    }
}
