package com.hex.wanshiwu.v2.nidongde.bale.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BLHotWordsResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.bale.api.model.BLHotWordsResponse */
/* loaded from: classes2.dex */
public final class BLHotWordsResponse {
    @NotNull
    public final List<BLHotWord> hot;
    @NotNull
    public final List<BLHotWord> recommend;

    public BLHotWordsResponse(@NotNull List<BLHotWord> hot, @NotNull List<BLHotWord> recommend) {
        Intrinsics.m3923c(hot, "hot");
        Intrinsics.m3923c(recommend, "recommend");
        this.hot = hot;
        this.recommend = recommend;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BLHotWordsResponse copy$default(BLHotWordsResponse bLHotWordsResponse, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = bLHotWordsResponse.hot;
        }
        if ((i & 2) != 0) {
            list2 = bLHotWordsResponse.recommend;
        }
        return bLHotWordsResponse.copy(list, list2);
    }

    @NotNull
    public final List<BLHotWord> component1() {
        return this.hot;
    }

    @NotNull
    public final List<BLHotWord> component2() {
        return this.recommend;
    }

    @NotNull
    public final BLHotWordsResponse copy(@NotNull List<BLHotWord> hot, @NotNull List<BLHotWord> recommend) {
        Intrinsics.m3923c(hot, "hot");
        Intrinsics.m3923c(recommend, "recommend");
        return new BLHotWordsResponse(hot, recommend);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BLHotWordsResponse)) {
            return false;
        }
        BLHotWordsResponse bLHotWordsResponse = (BLHotWordsResponse) obj;
        return Intrinsics.m3933a(this.hot, bLHotWordsResponse.hot) && Intrinsics.m3933a(this.recommend, bLHotWordsResponse.recommend);
    }

    @NotNull
    public final List<BLHotWord> getHot() {
        return this.hot;
    }

    @NotNull
    public final List<BLHotWord> getRecommend() {
        return this.recommend;
    }

    public int hashCode() {
        return (this.hot.hashCode() * 31) + this.recommend.hashCode();
    }

    @NotNull
    public String toString() {
        return "BLHotWordsResponse(hot=" + this.hot + ", recommend=" + this.recommend + ')';
    }
}
