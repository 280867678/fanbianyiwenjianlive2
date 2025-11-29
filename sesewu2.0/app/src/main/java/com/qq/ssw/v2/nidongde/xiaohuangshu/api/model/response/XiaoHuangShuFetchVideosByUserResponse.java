package com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XiaoHuangShuFetchVideosByUserResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuFetchVideosByUserResponse */
/* loaded from: classes.dex */
public final class XiaoHuangShuFetchVideosByUserResponse {
    private final List<XiaoHuangShuVideo> list;

    public XiaoHuangShuFetchVideosByUserResponse(List<XiaoHuangShuVideo> list) {
        C5964j.m2153e(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XiaoHuangShuFetchVideosByUserResponse copy$default(XiaoHuangShuFetchVideosByUserResponse xiaoHuangShuFetchVideosByUserResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = xiaoHuangShuFetchVideosByUserResponse.list;
        }
        return xiaoHuangShuFetchVideosByUserResponse.copy(list);
    }

    public final List<XiaoHuangShuVideo> component1() {
        return this.list;
    }

    public final XiaoHuangShuFetchVideosByUserResponse copy(List<XiaoHuangShuVideo> list) {
        C5964j.m2153e(list, "list");
        return new XiaoHuangShuFetchVideosByUserResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XiaoHuangShuFetchVideosByUserResponse) && C5964j.m2157a(this.list, ((XiaoHuangShuFetchVideosByUserResponse) obj).list);
    }

    public final List<XiaoHuangShuVideo> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("XiaoHuangShuFetchVideosByUserResponse(list="), this.list, ')');
    }
}
