package com.hex.wanshiwu.v2.nidongde.wowo.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: WoWoCategoryListResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wowo.api.model.WoWoCategory */
/* loaded from: classes2.dex */
public final class WoWoCategory {

    /* renamed from: id */
    public final int f31618id;
    @NotNull
    public final String name;

    public WoWoCategory(@NotNull String name, int i) {
        Intrinsics.m3923c(name, "name");
        this.name = name;
        this.f31618id = i;
    }

    public static /* synthetic */ WoWoCategory copy$default(WoWoCategory woWoCategory, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = woWoCategory.name;
        }
        if ((i2 & 2) != 0) {
            i = woWoCategory.f31618id;
        }
        return woWoCategory.copy(str, i);
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    public final int component2() {
        return this.f31618id;
    }

    @NotNull
    public final WoWoCategory copy(@NotNull String name, int i) {
        Intrinsics.m3923c(name, "name");
        return new WoWoCategory(name, i);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WoWoCategory)) {
            return false;
        }
        WoWoCategory woWoCategory = (WoWoCategory) obj;
        return Intrinsics.m3933a((Object) this.name, (Object) woWoCategory.name) && this.f31618id == woWoCategory.f31618id;
    }

    public final int getId() {
        return this.f31618id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f31618id).hashCode();
        return (this.name.hashCode() * 31) + hashCode;
    }

    @NotNull
    public String toString() {
        return "WoWoCategory(name=" + this.name + ", id=" + this.f31618id + ')';
    }
}
