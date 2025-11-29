package com.qq.ssw.v2.nidongde.manmanlu.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ManManLuHanManComicsResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuShouYeCategoryResponse */
/* loaded from: classes.dex */
public final class ManManLuShouYeCategoryResponse {
    private final List<ManManLuComic> data;
    private final ManManLuShouYeCategory info;

    public ManManLuShouYeCategoryResponse(ManManLuShouYeCategory manManLuShouYeCategory, List<ManManLuComic> list) {
        C5964j.m2153e(manManLuShouYeCategory, "info");
        C5964j.m2153e(list, "data");
        this.info = manManLuShouYeCategory;
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ManManLuShouYeCategoryResponse copy$default(ManManLuShouYeCategoryResponse manManLuShouYeCategoryResponse, ManManLuShouYeCategory manManLuShouYeCategory, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            manManLuShouYeCategory = manManLuShouYeCategoryResponse.info;
        }
        if ((i & 2) != 0) {
            list = manManLuShouYeCategoryResponse.data;
        }
        return manManLuShouYeCategoryResponse.copy(manManLuShouYeCategory, list);
    }

    public final ManManLuShouYeCategory component1() {
        return this.info;
    }

    public final List<ManManLuComic> component2() {
        return this.data;
    }

    public final ManManLuShouYeCategoryResponse copy(ManManLuShouYeCategory manManLuShouYeCategory, List<ManManLuComic> list) {
        C5964j.m2153e(manManLuShouYeCategory, "info");
        C5964j.m2153e(list, "data");
        return new ManManLuShouYeCategoryResponse(manManLuShouYeCategory, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ManManLuShouYeCategoryResponse)) {
            return false;
        }
        ManManLuShouYeCategoryResponse manManLuShouYeCategoryResponse = (ManManLuShouYeCategoryResponse) obj;
        return C5964j.m2157a(this.info, manManLuShouYeCategoryResponse.info) && C5964j.m2157a(this.data, manManLuShouYeCategoryResponse.data);
    }

    public final List<ManManLuComic> getData() {
        return this.data;
    }

    public final ManManLuShouYeCategory getInfo() {
        return this.info;
    }

    public int hashCode() {
        return this.data.hashCode() + (this.info.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ManManLuShouYeCategoryResponse(info=");
        T.append(this.info);
        T.append(", data=");
        return outline.m3651O(T, this.data, ')');
    }
}
