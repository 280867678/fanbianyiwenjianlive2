package com.qq.ssw.v2.nidongde.manmanlu.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ManManLuChapterContentResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuChapterContentResponse */
/* loaded from: classes.dex */
public final class ManManLuChapterContentResponse {
    private final List<String> data;

    public ManManLuChapterContentResponse(List<String> list) {
        C5964j.m2153e(list, "data");
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ManManLuChapterContentResponse copy$default(ManManLuChapterContentResponse manManLuChapterContentResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = manManLuChapterContentResponse.data;
        }
        return manManLuChapterContentResponse.copy(list);
    }

    public final List<String> component1() {
        return this.data;
    }

    public final ManManLuChapterContentResponse copy(List<String> list) {
        C5964j.m2153e(list, "data");
        return new ManManLuChapterContentResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ManManLuChapterContentResponse) && C5964j.m2157a(this.data, ((ManManLuChapterContentResponse) obj).data);
    }

    public final List<String> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("ManManLuChapterContentResponse(data="), this.data, ')');
    }
}
