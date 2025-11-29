package com.hex.wanshiwu.v2.nidongde.lailiao.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LaiLiaoHotWord.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lailiao.api.model.LaiLiaoHotWord */
/* loaded from: classes2.dex */
public final class LaiLiaoHotWord {
    @NotNull
    public final String title;

    public LaiLiaoHotWord(@NotNull String title) {
        Intrinsics.m3923c(title, "title");
        this.title = title;
    }

    public static /* synthetic */ LaiLiaoHotWord copy$default(LaiLiaoHotWord laiLiaoHotWord, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = laiLiaoHotWord.title;
        }
        return laiLiaoHotWord.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.title;
    }

    @NotNull
    public final LaiLiaoHotWord copy(@NotNull String title) {
        Intrinsics.m3923c(title, "title");
        return new LaiLiaoHotWord(title);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LaiLiaoHotWord) && Intrinsics.m3933a((Object) this.title, (Object) ((LaiLiaoHotWord) obj).title);
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.title.hashCode();
    }

    @NotNull
    public String toString() {
        return "LaiLiaoHotWord(title=" + this.title + ')';
    }
}
