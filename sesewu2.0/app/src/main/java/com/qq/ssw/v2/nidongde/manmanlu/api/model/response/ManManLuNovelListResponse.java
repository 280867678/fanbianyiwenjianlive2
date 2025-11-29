package com.qq.ssw.v2.nidongde.manmanlu.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ManManLuNovelListResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuNovelListResponse */
/* loaded from: classes.dex */
public final class ManManLuNovelListResponse {
    private final List<ManManLuNovel> data;

    public ManManLuNovelListResponse(List<ManManLuNovel> list) {
        C5964j.m2153e(list, "data");
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ManManLuNovelListResponse copy$default(ManManLuNovelListResponse manManLuNovelListResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = manManLuNovelListResponse.data;
        }
        return manManLuNovelListResponse.copy(list);
    }

    public final List<ManManLuNovel> component1() {
        return this.data;
    }

    public final ManManLuNovelListResponse copy(List<ManManLuNovel> list) {
        C5964j.m2153e(list, "data");
        return new ManManLuNovelListResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ManManLuNovelListResponse) && C5964j.m2157a(this.data, ((ManManLuNovelListResponse) obj).data);
    }

    public final List<ManManLuNovel> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("ManManLuNovelListResponse(data="), this.data, ')');
    }
}
