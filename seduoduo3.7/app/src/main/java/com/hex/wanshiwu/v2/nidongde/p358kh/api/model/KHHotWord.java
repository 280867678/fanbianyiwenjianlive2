package com.hex.wanshiwu.v2.nidongde.p358kh.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: KHHotWord.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.api.model.KHHotWord */
/* loaded from: classes2.dex */
public final class KHHotWord {
    @NotNull
    public final String keyWord;

    public KHHotWord(@NotNull String keyWord) {
        Intrinsics.m3923c(keyWord, "keyWord");
        this.keyWord = keyWord;
    }

    public static /* synthetic */ KHHotWord copy$default(KHHotWord kHHotWord, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kHHotWord.keyWord;
        }
        return kHHotWord.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.keyWord;
    }

    @NotNull
    public final KHHotWord copy(@NotNull String keyWord) {
        Intrinsics.m3923c(keyWord, "keyWord");
        return new KHHotWord(keyWord);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof KHHotWord) && Intrinsics.m3933a((Object) this.keyWord, (Object) ((KHHotWord) obj).keyWord);
    }

    @NotNull
    public final String getKeyWord() {
        return this.keyWord;
    }

    public int hashCode() {
        return this.keyWord.hashCode();
    }

    @NotNull
    public String toString() {
        return "KHHotWord(keyWord=" + this.keyWord + ')';
    }
}
