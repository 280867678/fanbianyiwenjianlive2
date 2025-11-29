package com.qq.ssw.v2.nidongde.madou.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MDVideoListResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.madou.api.model.response.MDVideoListResponse */
/* loaded from: classes.dex */
public final class MDVideoListResponse {
    private final List<MDVideo> vodlist;

    public MDVideoListResponse(List<MDVideo> list) {
        C5964j.m2153e(list, "vodlist");
        this.vodlist = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MDVideoListResponse copy$default(MDVideoListResponse mDVideoListResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = mDVideoListResponse.vodlist;
        }
        return mDVideoListResponse.copy(list);
    }

    public final List<MDVideo> component1() {
        return this.vodlist;
    }

    public final MDVideoListResponse copy(List<MDVideo> list) {
        C5964j.m2153e(list, "vodlist");
        return new MDVideoListResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MDVideoListResponse) && C5964j.m2157a(this.vodlist, ((MDVideoListResponse) obj).vodlist);
    }

    public final List<MDVideo> getVodlist() {
        return this.vodlist;
    }

    public int hashCode() {
        return this.vodlist.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("MDVideoListResponse(vodlist="), this.vodlist, ')');
    }
}
