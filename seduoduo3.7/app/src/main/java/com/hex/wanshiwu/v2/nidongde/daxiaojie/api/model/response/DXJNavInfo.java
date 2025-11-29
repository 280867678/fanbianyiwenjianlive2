package com.hex.wanshiwu.v2.nidongde.daxiaojie.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DXJNavInfo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.daxiaojie.api.model.response.DXJNavInfo */
/* loaded from: classes2.dex */
public final class DXJNavInfo {
    @NotNull
    public final String des;

    /* renamed from: id */
    public final int f29573id;
    @NotNull
    public final String title;

    public DXJNavInfo(int i, @NotNull String title, @NotNull String des) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(des, "des");
        this.f29573id = i;
        this.title = title;
        this.des = des;
    }

    public static /* synthetic */ DXJNavInfo copy$default(DXJNavInfo dXJNavInfo, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = dXJNavInfo.f29573id;
        }
        if ((i2 & 2) != 0) {
            str = dXJNavInfo.title;
        }
        if ((i2 & 4) != 0) {
            str2 = dXJNavInfo.des;
        }
        return dXJNavInfo.copy(i, str, str2);
    }

    public final int component1() {
        return this.f29573id;
    }

    @NotNull
    public final String component2() {
        return this.title;
    }

    @NotNull
    public final String component3() {
        return this.des;
    }

    @NotNull
    public final DXJNavInfo copy(int i, @NotNull String title, @NotNull String des) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(des, "des");
        return new DXJNavInfo(i, title, des);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DXJNavInfo)) {
            return false;
        }
        DXJNavInfo dXJNavInfo = (DXJNavInfo) obj;
        return this.f29573id == dXJNavInfo.f29573id && Intrinsics.m3933a((Object) this.title, (Object) dXJNavInfo.title) && Intrinsics.m3933a((Object) this.des, (Object) dXJNavInfo.des);
    }

    @NotNull
    public final String getDes() {
        return this.des;
    }

    public final int getId() {
        return this.f29573id;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f29573id).hashCode();
        return (((hashCode * 31) + this.title.hashCode()) * 31) + this.des.hashCode();
    }

    @NotNull
    public String toString() {
        return "DXJNavInfo(id=" + this.f29573id + ", title=" + this.title + ", des=" + this.des + ')';
    }
}
