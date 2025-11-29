package com.hex.wanshiwu.v2.nidongde.xiaozhu.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XiaoZhuGroupsResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiaozhu.api.model.XiaoZhuGroup */
/* loaded from: classes2.dex */
public final class XiaoZhuGroup {

    /* renamed from: id */
    public final int f31841id;
    @NotNull
    public final String name;

    public XiaoZhuGroup(@NotNull String name, int i) {
        Intrinsics.m3923c(name, "name");
        this.name = name;
        this.f31841id = i;
    }

    public static /* synthetic */ XiaoZhuGroup copy$default(XiaoZhuGroup xiaoZhuGroup, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = xiaoZhuGroup.name;
        }
        if ((i2 & 2) != 0) {
            i = xiaoZhuGroup.f31841id;
        }
        return xiaoZhuGroup.copy(str, i);
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    public final int component2() {
        return this.f31841id;
    }

    @NotNull
    public final XiaoZhuGroup copy(@NotNull String name, int i) {
        Intrinsics.m3923c(name, "name");
        return new XiaoZhuGroup(name, i);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XiaoZhuGroup)) {
            return false;
        }
        XiaoZhuGroup xiaoZhuGroup = (XiaoZhuGroup) obj;
        return Intrinsics.m3933a((Object) this.name, (Object) xiaoZhuGroup.name) && this.f31841id == xiaoZhuGroup.f31841id;
    }

    public final int getId() {
        return this.f31841id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f31841id).hashCode();
        return (this.name.hashCode() * 31) + hashCode;
    }

    @NotNull
    public String toString() {
        return "XiaoZhuGroup(name=" + this.name + ", id=" + this.f31841id + ')';
    }
}
