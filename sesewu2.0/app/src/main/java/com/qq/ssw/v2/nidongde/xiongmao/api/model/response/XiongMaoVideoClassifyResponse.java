package com.qq.ssw.v2.nidongde.xiongmao.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XiongMaoVideoClassifyResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoVideoClassifyResponse */
/* loaded from: classes.dex */
public final class XiongMaoVideoClassifyResponse {
    private final List<XiongMaoVideoClassify> list;

    public XiongMaoVideoClassifyResponse(List<XiongMaoVideoClassify> list) {
        C5964j.m2153e(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XiongMaoVideoClassifyResponse copy$default(XiongMaoVideoClassifyResponse xiongMaoVideoClassifyResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = xiongMaoVideoClassifyResponse.list;
        }
        return xiongMaoVideoClassifyResponse.copy(list);
    }

    public final List<XiongMaoVideoClassify> component1() {
        return this.list;
    }

    public final XiongMaoVideoClassifyResponse copy(List<XiongMaoVideoClassify> list) {
        C5964j.m2153e(list, "list");
        return new XiongMaoVideoClassifyResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XiongMaoVideoClassifyResponse) && C5964j.m2157a(this.list, ((XiongMaoVideoClassifyResponse) obj).list);
    }

    public final List<XiongMaoVideoClassify> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("XiongMaoVideoClassifyResponse(list="), this.list, ')');
    }
}
