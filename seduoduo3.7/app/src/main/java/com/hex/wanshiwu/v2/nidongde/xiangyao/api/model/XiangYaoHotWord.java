package com.hex.wanshiwu.v2.nidongde.xiangyao.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XiangYaoHotWord.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangyao.api.model.XiangYaoHotWord */
/* loaded from: classes2.dex */
public final class XiangYaoHotWord {
    @NotNull
    public final String name;

    public XiangYaoHotWord(@NotNull String name) {
        Intrinsics.m3923c(name, "name");
        this.name = name;
    }

    public static /* synthetic */ XiangYaoHotWord copy$default(XiangYaoHotWord xiangYaoHotWord, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xiangYaoHotWord.name;
        }
        return xiangYaoHotWord.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final XiangYaoHotWord copy(@NotNull String name) {
        Intrinsics.m3923c(name, "name");
        return new XiangYaoHotWord(name);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XiangYaoHotWord) && Intrinsics.m3933a((Object) this.name, (Object) ((XiangYaoHotWord) obj).name);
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
        return "XiangYaoHotWord(name=" + this.name + ')';
    }
}
