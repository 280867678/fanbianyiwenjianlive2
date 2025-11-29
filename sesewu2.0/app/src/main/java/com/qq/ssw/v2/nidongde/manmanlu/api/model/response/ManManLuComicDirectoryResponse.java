package com.qq.ssw.v2.nidongde.manmanlu.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ManManLuComicDirectoryResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuComicDirectoryResponse */
/* loaded from: classes.dex */
public final class ManManLuComicDirectoryResponse {
    private final List<ManManLuComic> data;

    public ManManLuComicDirectoryResponse(List<ManManLuComic> list) {
        C5964j.m2153e(list, "data");
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ManManLuComicDirectoryResponse copy$default(ManManLuComicDirectoryResponse manManLuComicDirectoryResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = manManLuComicDirectoryResponse.data;
        }
        return manManLuComicDirectoryResponse.copy(list);
    }

    public final List<ManManLuComic> component1() {
        return this.data;
    }

    public final ManManLuComicDirectoryResponse copy(List<ManManLuComic> list) {
        C5964j.m2153e(list, "data");
        return new ManManLuComicDirectoryResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ManManLuComicDirectoryResponse) && C5964j.m2157a(this.data, ((ManManLuComicDirectoryResponse) obj).data);
    }

    public final List<ManManLuComic> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("ManManLuComicDirectoryResponse(data="), this.data, ')');
    }
}
