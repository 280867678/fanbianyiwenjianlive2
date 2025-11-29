package com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XiaoHuangShuHotWordsResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuHotWordsResponse */
/* loaded from: classes.dex */
public final class XiaoHuangShuHotWordsResponse {
    private final List<XiaoHuangShuHotWord> list;

    public XiaoHuangShuHotWordsResponse(List<XiaoHuangShuHotWord> list) {
        C5964j.m2153e(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XiaoHuangShuHotWordsResponse copy$default(XiaoHuangShuHotWordsResponse xiaoHuangShuHotWordsResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = xiaoHuangShuHotWordsResponse.list;
        }
        return xiaoHuangShuHotWordsResponse.copy(list);
    }

    public final List<XiaoHuangShuHotWord> component1() {
        return this.list;
    }

    public final XiaoHuangShuHotWordsResponse copy(List<XiaoHuangShuHotWord> list) {
        C5964j.m2153e(list, "list");
        return new XiaoHuangShuHotWordsResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XiaoHuangShuHotWordsResponse) && C5964j.m2157a(this.list, ((XiaoHuangShuHotWordsResponse) obj).list);
    }

    public final List<XiaoHuangShuHotWord> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("XiaoHuangShuHotWordsResponse(list="), this.list, ')');
    }
}
