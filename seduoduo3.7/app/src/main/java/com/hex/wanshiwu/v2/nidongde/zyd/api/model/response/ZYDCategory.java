package com.hex.wanshiwu.v2.nidongde.zyd.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ZYDCategory.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zyd.api.model.response.ZYDCategory */
/* loaded from: classes2.dex */
public final class ZYDCategory {

    /* renamed from: id */
    public final int f32183id;
    @NotNull
    public final String thumb;
    @NotNull
    public final String title;

    public ZYDCategory(int i, @NotNull String thumb, @NotNull String title) {
        Intrinsics.m3923c(thumb, "thumb");
        Intrinsics.m3923c(title, "title");
        this.f32183id = i;
        this.thumb = thumb;
        this.title = title;
    }

    public static /* synthetic */ ZYDCategory copy$default(ZYDCategory zYDCategory, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = zYDCategory.f32183id;
        }
        if ((i2 & 2) != 0) {
            str = zYDCategory.thumb;
        }
        if ((i2 & 4) != 0) {
            str2 = zYDCategory.title;
        }
        return zYDCategory.copy(i, str, str2);
    }

    public final int component1() {
        return this.f32183id;
    }

    @NotNull
    public final String component2() {
        return this.thumb;
    }

    @NotNull
    public final String component3() {
        return this.title;
    }

    @NotNull
    public final ZYDCategory copy(int i, @NotNull String thumb, @NotNull String title) {
        Intrinsics.m3923c(thumb, "thumb");
        Intrinsics.m3923c(title, "title");
        return new ZYDCategory(i, thumb, title);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZYDCategory)) {
            return false;
        }
        ZYDCategory zYDCategory = (ZYDCategory) obj;
        return this.f32183id == zYDCategory.f32183id && Intrinsics.m3933a((Object) this.thumb, (Object) zYDCategory.thumb) && Intrinsics.m3933a((Object) this.title, (Object) zYDCategory.title);
    }

    public final int getId() {
        return this.f32183id;
    }

    @NotNull
    public final String getThumb() {
        return this.thumb;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f32183id).hashCode();
        return (((hashCode * 31) + this.thumb.hashCode()) * 31) + this.title.hashCode();
    }

    @NotNull
    public String toString() {
        return "ZYDCategory(id=" + this.f32183id + ", thumb=" + this.thumb + ", title=" + this.title + ')';
    }
}
