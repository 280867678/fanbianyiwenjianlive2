package com.hex.wanshiwu.v2.nidongde.xiangyao.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XiangYaoTag.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangyao.api.model.XiangYaoTag */
/* loaded from: classes2.dex */
public final class XiangYaoTag {

    /* renamed from: id */
    public final int f31781id;
    @NotNull
    public final String name;

    public XiangYaoTag(int i, @NotNull String name) {
        Intrinsics.m3923c(name, "name");
        this.f31781id = i;
        this.name = name;
    }

    public static /* synthetic */ XiangYaoTag copy$default(XiangYaoTag xiangYaoTag, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = xiangYaoTag.f31781id;
        }
        if ((i2 & 2) != 0) {
            str = xiangYaoTag.name;
        }
        return xiangYaoTag.copy(i, str);
    }

    public final int component1() {
        return this.f31781id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final XiangYaoTag copy(int i, @NotNull String name) {
        Intrinsics.m3923c(name, "name");
        return new XiangYaoTag(i, name);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XiangYaoTag)) {
            return false;
        }
        XiangYaoTag xiangYaoTag = (XiangYaoTag) obj;
        return this.f31781id == xiangYaoTag.f31781id && Intrinsics.m3933a((Object) this.name, (Object) xiangYaoTag.name);
    }

    public final int getId() {
        return this.f31781id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f31781id).hashCode();
        return (hashCode * 31) + this.name.hashCode();
    }

    @NotNull
    public String toString() {
        return "XiangYaoTag(id=" + this.f31781id + ", name=" + this.name + ')';
    }
}
