package com.hex.wanshiwu.v2.nidongde.tom.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: TomVideoDetailResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tom.api.model.response.TomVideoDetailResponse */
/* loaded from: classes2.dex */
public final class TomVideoDetailResponse {
    @NotNull
    public final List<TomVideo> movieDetail;
    @NotNull
    public final List<TomVideo> recommendMovies;

    public TomVideoDetailResponse(@NotNull List<TomVideo> movieDetail, @NotNull List<TomVideo> recommendMovies) {
        Intrinsics.m3923c(movieDetail, "movieDetail");
        Intrinsics.m3923c(recommendMovies, "recommendMovies");
        this.movieDetail = movieDetail;
        this.recommendMovies = recommendMovies;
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

    @NotNull
    public final List<TomVideo> component1() {
        return this.movieDetail;
    }

    @NotNull
    public final List<TomVideo> component2() {
        return this.recommendMovies;
    }

    @NotNull
    public final TomVideoDetailResponse copy(@NotNull List<TomVideo> movieDetail, @NotNull List<TomVideo> recommendMovies) {
        Intrinsics.m3923c(movieDetail, "movieDetail");
        Intrinsics.m3923c(recommendMovies, "recommendMovies");
        return new TomVideoDetailResponse(movieDetail, recommendMovies);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TomVideoDetailResponse)) {
            return false;
        }
        TomVideoDetailResponse tomVideoDetailResponse = (TomVideoDetailResponse) obj;
        return Intrinsics.m3933a(this.movieDetail, tomVideoDetailResponse.movieDetail) && Intrinsics.m3933a(this.recommendMovies, tomVideoDetailResponse.recommendMovies);
    }

    @NotNull
    public final List<TomVideo> getMovieDetail() {
        return this.movieDetail;
    }

    @NotNull
    public final List<TomVideo> getRecommendMovies() {
        return this.recommendMovies;
    }

    public int hashCode() {
        return (this.movieDetail.hashCode() * 31) + this.recommendMovies.hashCode();
    }

    @NotNull
    public String toString() {
        return "TomVideoDetailResponse(movieDetail=" + this.movieDetail + ", recommendMovies=" + this.recommendMovies + ')';
    }
}
