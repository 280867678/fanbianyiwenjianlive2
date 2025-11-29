package com.hex.wanshiwu.v2.nidongde.lsj.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LSJHotWordsResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJHotWord */
/* loaded from: classes2.dex */
public final class LSJHotWord {
    @NotNull
    public final String hotTitle;

    public LSJHotWord(@NotNull String hotTitle) {
        Intrinsics.m3923c(hotTitle, "hotTitle");
        this.hotTitle = hotTitle;
    }

    public static /* synthetic */ LSJHotWord copy$default(LSJHotWord lSJHotWord, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = lSJHotWord.hotTitle;
        }
        return lSJHotWord.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.hotTitle;
    }

    @NotNull
    public final LSJHotWord copy(@NotNull String hotTitle) {
        Intrinsics.m3923c(hotTitle, "hotTitle");
        return new LSJHotWord(hotTitle);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LSJHotWord) && Intrinsics.m3933a((Object) this.hotTitle, (Object) ((LSJHotWord) obj).hotTitle);
    }

    @NotNull
    public final String getHotTitle() {
        return this.hotTitle;
    }

    public int hashCode() {
        return this.hotTitle.hashCode();
    }

    @NotNull
    public String toString() {
        return "LSJHotWord(hotTitle=" + this.hotTitle + ')';
    }
}
