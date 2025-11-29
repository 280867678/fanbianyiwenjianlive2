package com.hex.wanshiwu.v2.nidongde.zyd.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ZYDSearchHotResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zyd.api.model.response.ZYDHotWord */
/* loaded from: classes2.dex */
public final class ZYDHotWord {
    @NotNull
    public final String name;

    public ZYDHotWord(@NotNull String name) {
        Intrinsics.m3923c(name, "name");
        this.name = name;
    }

    public static /* synthetic */ ZYDHotWord copy$default(ZYDHotWord zYDHotWord, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zYDHotWord.name;
        }
        return zYDHotWord.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final ZYDHotWord copy(@NotNull String name) {
        Intrinsics.m3923c(name, "name");
        return new ZYDHotWord(name);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZYDHotWord) && Intrinsics.m3933a((Object) this.name, (Object) ((ZYDHotWord) obj).name);
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.name.hashCode();
    }

    @NotNull
    public String toString() {
        return "ZYDHotWord(name=" + this.name + ')';
    }
}
