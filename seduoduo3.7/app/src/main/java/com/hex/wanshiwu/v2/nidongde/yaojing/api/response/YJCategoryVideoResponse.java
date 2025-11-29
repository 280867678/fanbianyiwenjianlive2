package com.hex.wanshiwu.v2.nidongde.yaojing.api.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YJCategoryVideoResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yaojing.api.response.YJCategoryVideoResponse */
/* loaded from: classes2.dex */
public final class YJCategoryVideoResponse {
    @NotNull
    public final List<YJVideo> vodList;

    public YJCategoryVideoResponse(@NotNull List<YJVideo> vodList) {
        Intrinsics.m3923c(vodList, "vodList");
        this.vodList = vodList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ YJCategoryVideoResponse copy$default(YJCategoryVideoResponse yJCategoryVideoResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = yJCategoryVideoResponse.vodList;
        }
        return yJCategoryVideoResponse.copy(list);
    }

    @NotNull
    public final List<YJVideo> component1() {
        return this.vodList;
    }

    @NotNull
    public final YJCategoryVideoResponse copy(@NotNull List<YJVideo> vodList) {
        Intrinsics.m3923c(vodList, "vodList");
        return new YJCategoryVideoResponse(vodList);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof YJCategoryVideoResponse) && Intrinsics.m3933a(this.vodList, ((YJCategoryVideoResponse) obj).vodList);
    }

    @NotNull
    public final List<YJVideo> getVodList() {
        return this.vodList;
    }

    public int hashCode() {
        return this.vodList.hashCode();
    }

    @NotNull
    public String toString() {
        return "YJCategoryVideoResponse(vodList=" + this.vodList + ')';
    }
}
