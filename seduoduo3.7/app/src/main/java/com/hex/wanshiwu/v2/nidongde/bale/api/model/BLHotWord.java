package com.hex.wanshiwu.v2.nidongde.bale.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BLHotWordsResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.bale.api.model.BLHotWord */
/* loaded from: classes2.dex */
public final class BLHotWord {
    @NotNull
    public final String title;

    public BLHotWord(@NotNull String title) {
        Intrinsics.m3923c(title, "title");
        this.title = title;
    }

    public static /* synthetic */ BLHotWord copy$default(BLHotWord bLHotWord, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bLHotWord.title;
        }
        return bLHotWord.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.title;
    }

    @NotNull
    public final BLHotWord copy(@NotNull String title) {
        Intrinsics.m3923c(title, "title");
        return new BLHotWord(title);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BLHotWord) && Intrinsics.m3933a((Object) this.title, (Object) ((BLHotWord) obj).title);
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
        return "BLHotWord(title=" + this.title + ')';
    }
}
