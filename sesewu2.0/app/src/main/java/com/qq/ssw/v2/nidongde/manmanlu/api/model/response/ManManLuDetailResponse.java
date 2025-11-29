package com.qq.ssw.v2.nidongde.manmanlu.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ManManLuDetailResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuDetailResponse */
/* loaded from: classes.dex */
public final class ManManLuDetailResponse {
    private final List<ManManLuComic> directory;
    private final List<ManManLuComic> samelike;

    public ManManLuDetailResponse(List<ManManLuComic> list, List<ManManLuComic> list2) {
        C5964j.m2153e(list, "directory");
        C5964j.m2153e(list2, "samelike");
        this.directory = list;
        this.samelike = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ManManLuDetailResponse copy$default(ManManLuDetailResponse manManLuDetailResponse, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = manManLuDetailResponse.directory;
        }
        if ((i & 2) != 0) {
            list2 = manManLuDetailResponse.samelike;
        }
        return manManLuDetailResponse.copy(list, list2);
    }

    public final List<ManManLuComic> component1() {
        return this.directory;
    }

    public final List<ManManLuComic> component2() {
        return this.samelike;
    }

    public final ManManLuDetailResponse copy(List<ManManLuComic> list, List<ManManLuComic> list2) {
        C5964j.m2153e(list, "directory");
        C5964j.m2153e(list2, "samelike");
        return new ManManLuDetailResponse(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ManManLuDetailResponse)) {
            return false;
        }
        ManManLuDetailResponse manManLuDetailResponse = (ManManLuDetailResponse) obj;
        return C5964j.m2157a(this.directory, manManLuDetailResponse.directory) && C5964j.m2157a(this.samelike, manManLuDetailResponse.samelike);
    }

    public final List<ManManLuComic> getDirectory() {
        return this.directory;
    }

    public final List<ManManLuComic> getSamelike() {
        return this.samelike;
    }

    public int hashCode() {
        return this.samelike.hashCode() + (this.directory.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ManManLuDetailResponse(directory=");
        T.append(this.directory);
        T.append(", samelike=");
        return outline.m3651O(T, this.samelike, ')');
    }
}
