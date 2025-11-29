package com.hex.wanshiwu.v2.nidongde.yaojing.api.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YJCategory.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yaojing.api.response.YJCategory */
/* loaded from: classes2.dex */
public final class YJCategory {
    @NotNull
    public final String cid;
    @NotNull
    public final String name;

    public YJCategory(@NotNull String name, @NotNull String cid) {
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(cid, "cid");
        this.name = name;
        this.cid = cid;
    }

    public static /* synthetic */ YJCategory copy$default(YJCategory yJCategory, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = yJCategory.name;
        }
        if ((i & 2) != 0) {
            str2 = yJCategory.cid;
        }
        return yJCategory.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final String component2() {
        return this.cid;
    }

    @NotNull
    public final YJCategory copy(@NotNull String name, @NotNull String cid) {
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(cid, "cid");
        return new YJCategory(name, cid);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YJCategory)) {
            return false;
        }
        YJCategory yJCategory = (YJCategory) obj;
        return Intrinsics.m3933a((Object) this.name, (Object) yJCategory.name) && Intrinsics.m3933a((Object) this.cid, (Object) yJCategory.cid);
    }

    @NotNull
    public final String getCid() {
        return this.cid;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + this.cid.hashCode();
    }

    @NotNull
    public String toString() {
        return "YJCategory(name=" + this.name + ", cid=" + this.cid + ')';
    }
}
