package com.qq.ssw.v2.nidongde.manmanlu.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ManManLuNovelCategoryResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuNovelCategoryResponse */
/* loaded from: classes.dex */
public final class ManManLuNovelCategoryResponse {
    private final List<ManManLuCategory> data;

    public ManManLuNovelCategoryResponse(List<ManManLuCategory> list) {
        C5964j.m2153e(list, "data");
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ManManLuNovelCategoryResponse copy$default(ManManLuNovelCategoryResponse manManLuNovelCategoryResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = manManLuNovelCategoryResponse.data;
        }
        return manManLuNovelCategoryResponse.copy(list);
    }

    public final List<ManManLuCategory> component1() {
        return this.data;
    }

    public final ManManLuNovelCategoryResponse copy(List<ManManLuCategory> list) {
        C5964j.m2153e(list, "data");
        return new ManManLuNovelCategoryResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ManManLuNovelCategoryResponse) && C5964j.m2157a(this.data, ((ManManLuNovelCategoryResponse) obj).data);
    }

    public final List<ManManLuCategory> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("ManManLuNovelCategoryResponse(data="), this.data, ')');
    }
}
