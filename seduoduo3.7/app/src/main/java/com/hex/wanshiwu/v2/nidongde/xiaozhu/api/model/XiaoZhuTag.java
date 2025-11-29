package com.hex.wanshiwu.v2.nidongde.xiaozhu.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XiaoZhuVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiaozhu.api.model.XiaoZhuTag */
/* loaded from: classes2.dex */
public final class XiaoZhuTag {
    @NotNull
    public final String name;

    public XiaoZhuTag(@NotNull String name) {
        Intrinsics.m3923c(name, "name");
        this.name = name;
    }

    public static /* synthetic */ XiaoZhuTag copy$default(XiaoZhuTag xiaoZhuTag, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xiaoZhuTag.name;
        }
        return xiaoZhuTag.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final XiaoZhuTag copy(@NotNull String name) {
        Intrinsics.m3923c(name, "name");
        return new XiaoZhuTag(name);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XiaoZhuTag) && Intrinsics.m3933a((Object) this.name, (Object) ((XiaoZhuTag) obj).name);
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
        return "XiaoZhuTag(name=" + this.name + ')';
    }
}
