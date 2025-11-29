package com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XiaoHuangShuCategoryResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuCategoryResponse */
/* loaded from: classes.dex */
public final class XiaoHuangShuCategoryResponse {
    private final List<XiaoHuangShuCategory> list;

    public XiaoHuangShuCategoryResponse(List<XiaoHuangShuCategory> list) {
        C5964j.m2153e(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XiaoHuangShuCategoryResponse copy$default(XiaoHuangShuCategoryResponse xiaoHuangShuCategoryResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = xiaoHuangShuCategoryResponse.list;
        }
        return xiaoHuangShuCategoryResponse.copy(list);
    }

    public final List<XiaoHuangShuCategory> component1() {
        return this.list;
    }

    public final XiaoHuangShuCategoryResponse copy(List<XiaoHuangShuCategory> list) {
        C5964j.m2153e(list, "list");
        return new XiaoHuangShuCategoryResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XiaoHuangShuCategoryResponse) && C5964j.m2157a(this.list, ((XiaoHuangShuCategoryResponse) obj).list);
    }

    public final List<XiaoHuangShuCategory> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("XiaoHuangShuCategoryResponse(list="), this.list, ')');
    }
}
