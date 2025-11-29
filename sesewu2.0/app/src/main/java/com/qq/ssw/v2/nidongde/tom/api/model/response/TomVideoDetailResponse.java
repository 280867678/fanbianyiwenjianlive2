package com.qq.ssw.v2.nidongde.tom.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: TomVideoDetailResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.tom.api.model.response.TomVideoDetailResponse */
/* loaded from: classes.dex */
public final class TomVideoDetailResponse {
    private final List<TomVideo> movieDetail;
    private final List<TomVideo> recommendMovies;

    public TomVideoDetailResponse(List<TomVideo> list, List<TomVideo> list2) {
        C5964j.m2153e(list, "movieDetail");
        C5964j.m2153e(list2, "recommendMovies");
        this.movieDetail = list;
        this.recommendMovies = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TomVideoDetailResponse copy$default(TomVideoDetailResponse tomVideoDetailResponse, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = tomVideoDetailResponse.movieDetail;
        }
        if ((i & 2) != 0) {
            list2 = tomVideoDetailResponse.recommendMovies;
        }
        return tomVideoDetailResponse.copy(list, list2);
    }

    public final List<TomVideo> component1() {
        return this.movieDetail;
    }

    public final List<TomVideo> component2() {
        return this.recommendMovies;
    }

    public final TomVideoDetailResponse copy(List<TomVideo> list, List<TomVideo> list2) {
        C5964j.m2153e(list, "movieDetail");
        C5964j.m2153e(list2, "recommendMovies");
        return new TomVideoDetailResponse(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TomVideoDetailResponse)) {
            return false;
        }
        TomVideoDetailResponse tomVideoDetailResponse = (TomVideoDetailResponse) obj;
        return C5964j.m2157a(this.movieDetail, tomVideoDetailResponse.movieDetail) && C5964j.m2157a(this.recommendMovies, tomVideoDetailResponse.recommendMovies);
    }

    public final List<TomVideo> getMovieDetail() {
        return this.movieDetail;
    }

    public final List<TomVideo> getRecommendMovies() {
        return this.recommendMovies;
    }

    public int hashCode() {
        return this.recommendMovies.hashCode() + (this.movieDetail.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("TomVideoDetailResponse(movieDetail=");
        T.append(this.movieDetail);
        T.append(", recommendMovies=");
        return outline.m3651O(T, this.recommendMovies, ')');
    }
}
