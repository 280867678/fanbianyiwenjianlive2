package com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XiaoHuangShuFetchVideosByTagResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuFetchVideosByTagResponse */
/* loaded from: classes.dex */
public final class XiaoHuangShuFetchVideosByTagResponse {
    private final List<XiaoHuangShuVideo> note_list;

    public XiaoHuangShuFetchVideosByTagResponse(List<XiaoHuangShuVideo> list) {
        C5964j.m2153e(list, "note_list");
        this.note_list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XiaoHuangShuFetchVideosByTagResponse copy$default(XiaoHuangShuFetchVideosByTagResponse xiaoHuangShuFetchVideosByTagResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = xiaoHuangShuFetchVideosByTagResponse.note_list;
        }
        return xiaoHuangShuFetchVideosByTagResponse.copy(list);
    }

    public final List<XiaoHuangShuVideo> component1() {
        return this.note_list;
    }

    public final XiaoHuangShuFetchVideosByTagResponse copy(List<XiaoHuangShuVideo> list) {
        C5964j.m2153e(list, "note_list");
        return new XiaoHuangShuFetchVideosByTagResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XiaoHuangShuFetchVideosByTagResponse) && C5964j.m2157a(this.note_list, ((XiaoHuangShuFetchVideosByTagResponse) obj).note_list);
    }

    public final List<XiaoHuangShuVideo> getNote_list() {
        return this.note_list;
    }

    public int hashCode() {
        return this.note_list.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("XiaoHuangShuFetchVideosByTagResponse(note_list="), this.note_list, ')');
    }
}
