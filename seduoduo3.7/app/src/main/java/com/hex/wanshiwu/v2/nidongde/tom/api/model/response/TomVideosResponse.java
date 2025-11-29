package com.hex.wanshiwu.v2.nidongde.tom.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: TomVideosResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tom.api.model.response.TomVideosResponse */
/* loaded from: classes2.dex */
public final class TomVideosResponse {
    @NotNull
    public final List<TomVideo> currentMovies;

    public TomVideosResponse(@NotNull List<TomVideo> currentMovies) {
        Intrinsics.m3923c(currentMovies, "currentMovies");
        this.currentMovies = currentMovies;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TomVideosResponse copy$default(TomVideosResponse tomVideosResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = tomVideosResponse.currentMovies;
        }
        return tomVideosResponse.copy(list);
    }

    @NotNull
    public final List<TomVideo> component1() {
        return this.currentMovies;
    }

    @NotNull
    public final TomVideosResponse copy(@NotNull List<TomVideo> currentMovies) {
        Intrinsics.m3923c(currentMovies, "currentMovies");
        return new TomVideosResponse(currentMovies);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TomVideosResponse) && Intrinsics.m3933a(this.currentMovies, ((TomVideosResponse) obj).currentMovies);
    }

    @NotNull
    public final List<TomVideo> getCurrentMovies() {
        return this.currentMovies;
    }

    public int hashCode() {
        return this.currentMovies.hashCode();
    }

    @NotNull
    public String toString() {
        return "TomVideosResponse(currentMovies=" + this.currentMovies + ')';
    }
}
