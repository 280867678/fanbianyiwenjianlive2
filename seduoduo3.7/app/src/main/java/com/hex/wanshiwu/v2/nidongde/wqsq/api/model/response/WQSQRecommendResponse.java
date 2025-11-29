package com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: WQSQRecommendResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQRecommendResponse */
/* loaded from: classes2.dex */
public final class WQSQRecommendResponse {
    @NotNull
    public final List<WQSQRecommendSection> recommend_list;

    public WQSQRecommendResponse(@NotNull List<WQSQRecommendSection> recommend_list) {
        Intrinsics.m3923c(recommend_list, "recommend_list");
        this.recommend_list = recommend_list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WQSQRecommendResponse copy$default(WQSQRecommendResponse wQSQRecommendResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = wQSQRecommendResponse.recommend_list;
        }
        return wQSQRecommendResponse.copy(list);
    }

    @NotNull
    public final List<WQSQRecommendSection> component1() {
        return this.recommend_list;
    }

    @NotNull
    public final WQSQRecommendResponse copy(@NotNull List<WQSQRecommendSection> recommend_list) {
        Intrinsics.m3923c(recommend_list, "recommend_list");
        return new WQSQRecommendResponse(recommend_list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WQSQRecommendResponse) && Intrinsics.m3933a(this.recommend_list, ((WQSQRecommendResponse) obj).recommend_list);
    }

    @NotNull
    public final List<WQSQRecommendSection> getRecommend_list() {
        return this.recommend_list;
    }

    public int hashCode() {
        return this.recommend_list.hashCode();
    }

    @NotNull
    public String toString() {
        return "WQSQRecommendResponse(recommend_list=" + this.recommend_list + ')';
    }
}
