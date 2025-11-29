package com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: TianMeiFakeRecommendVideosResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeRecommendVideosResponse */
/* loaded from: classes2.dex */
public final class TianMeiFakeRecommendVideosResponse {
    @NotNull
    public final List<TianMeiFakeVideo> list;

    public TianMeiFakeRecommendVideosResponse(@NotNull List<TianMeiFakeVideo> list) {
        Intrinsics.m3923c(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TianMeiFakeRecommendVideosResponse copy$default(TianMeiFakeRecommendVideosResponse tianMeiFakeRecommendVideosResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = tianMeiFakeRecommendVideosResponse.list;
        }
        return tianMeiFakeRecommendVideosResponse.copy(list);
    }

    @NotNull
    public final List<TianMeiFakeVideo> component1() {
        return this.list;
    }

    @NotNull
    public final TianMeiFakeRecommendVideosResponse copy(@NotNull List<TianMeiFakeVideo> list) {
        Intrinsics.m3923c(list, "list");
        return new TianMeiFakeRecommendVideosResponse(list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TianMeiFakeRecommendVideosResponse) && Intrinsics.m3933a(this.list, ((TianMeiFakeRecommendVideosResponse) obj).list);
    }

    @NotNull
    public final List<TianMeiFakeVideo> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    @NotNull
    public String toString() {
        return "TianMeiFakeRecommendVideosResponse(list=" + this.list + ')';
    }
}
