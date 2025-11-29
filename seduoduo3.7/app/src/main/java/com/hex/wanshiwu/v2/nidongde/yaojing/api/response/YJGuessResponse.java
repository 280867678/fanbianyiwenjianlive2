package com.hex.wanshiwu.v2.nidongde.yaojing.api.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YJGuessResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yaojing.api.response.YJGuessResponse */
/* loaded from: classes2.dex */
public final class YJGuessResponse {
    @NotNull
    public final List<YJVideo> vodList;

    public YJGuessResponse(@NotNull List<YJVideo> vodList) {
        Intrinsics.m3923c(vodList, "vodList");
        this.vodList = vodList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ YJGuessResponse copy$default(YJGuessResponse yJGuessResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = yJGuessResponse.vodList;
        }
        return yJGuessResponse.copy(list);
    }

    @NotNull
    public final List<YJVideo> component1() {
        return this.vodList;
    }

    @NotNull
    public final YJGuessResponse copy(@NotNull List<YJVideo> vodList) {
        Intrinsics.m3923c(vodList, "vodList");
        return new YJGuessResponse(vodList);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof YJGuessResponse) && Intrinsics.m3933a(this.vodList, ((YJGuessResponse) obj).vodList);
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
        return "YJGuessResponse(vodList=" + this.vodList + ')';
    }
}
