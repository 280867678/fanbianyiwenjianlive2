package com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XiaoHuangShuDSPCommonResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuDSPCommonResponse */
/* loaded from: classes.dex */
public final class XiaoHuangShuDSPCommonResponse {
    private final List<XiaoHuangShuVideo> list;

    public XiaoHuangShuDSPCommonResponse(List<XiaoHuangShuVideo> list) {
        C5964j.m2153e(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XiaoHuangShuDSPCommonResponse copy$default(XiaoHuangShuDSPCommonResponse xiaoHuangShuDSPCommonResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = xiaoHuangShuDSPCommonResponse.list;
        }
        return xiaoHuangShuDSPCommonResponse.copy(list);
    }

    public final List<XiaoHuangShuVideo> component1() {
        return this.list;
    }

    public final XiaoHuangShuDSPCommonResponse copy(List<XiaoHuangShuVideo> list) {
        C5964j.m2153e(list, "list");
        return new XiaoHuangShuDSPCommonResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XiaoHuangShuDSPCommonResponse) && C5964j.m2157a(this.list, ((XiaoHuangShuDSPCommonResponse) obj).list);
    }

    public final List<XiaoHuangShuVideo> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("XiaoHuangShuDSPCommonResponse(list="), this.list, ')');
    }
}
