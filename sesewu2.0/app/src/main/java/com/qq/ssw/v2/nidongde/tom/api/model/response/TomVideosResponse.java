package com.qq.ssw.v2.nidongde.tom.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: TomVideosResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.tom.api.model.response.TomVideosResponse */
/* loaded from: classes.dex */
public final class TomVideosResponse {
    private final List<TomVideo> currentMovies;

    public TomVideosResponse(List<TomVideo> list) {
        C5964j.m2153e(list, "currentMovies");
        this.currentMovies = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TomVideosResponse copy$default(TomVideosResponse tomVideosResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = tomVideosResponse.currentMovies;
        }
        return tomVideosResponse.copy(list);
    }

    public final List<TomVideo> component1() {
        return this.currentMovies;
    }

    public final TomVideosResponse copy(List<TomVideo> list) {
        C5964j.m2153e(list, "currentMovies");
        return new TomVideosResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TomVideosResponse) && C5964j.m2157a(this.currentMovies, ((TomVideosResponse) obj).currentMovies);
    }

    public final List<TomVideo> getCurrentMovies() {
        return this.currentMovies;
    }

    public int hashCode() {
        return this.currentMovies.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("TomVideosResponse(currentMovies="), this.currentMovies, ')');
    }
}
