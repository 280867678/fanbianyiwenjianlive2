package com.qq.ssw.v2.nidongde.zyd.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ZYDCatesResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDCatesResponse */
/* loaded from: classes.dex */
public final class ZYDCatesResponse {
    private final List<ZYDCategory> cateList;

    public ZYDCatesResponse(List<ZYDCategory> list) {
        C5964j.m2153e(list, "cateList");
        this.cateList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ZYDCatesResponse copy$default(ZYDCatesResponse zYDCatesResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = zYDCatesResponse.cateList;
        }
        return zYDCatesResponse.copy(list);
    }

    public final List<ZYDCategory> component1() {
        return this.cateList;
    }

    public final ZYDCatesResponse copy(List<ZYDCategory> list) {
        C5964j.m2153e(list, "cateList");
        return new ZYDCatesResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZYDCatesResponse) && C5964j.m2157a(this.cateList, ((ZYDCatesResponse) obj).cateList);
    }

    public final List<ZYDCategory> getCateList() {
        return this.cateList;
    }

    public int hashCode() {
        return this.cateList.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("ZYDCatesResponse(cateList="), this.cateList, ')');
    }
}
