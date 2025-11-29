package com.hex.wanshiwu.v2.nidongde.hongxing.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: HXCategoryResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXCategory */
/* loaded from: classes2.dex */
public final class HXCategory {

    /* renamed from: id */
    public final int f29918id;
    @NotNull
    public final String title;

    public HXCategory(int i, @NotNull String title) {
        Intrinsics.m3923c(title, "title");
        this.f29918id = i;
        this.title = title;
    }

    public static /* synthetic */ HXCategory copy$default(HXCategory hXCategory, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = hXCategory.f29918id;
        }
        if ((i2 & 2) != 0) {
            str = hXCategory.title;
        }
        return hXCategory.copy(i, str);
    }

    public final int component1() {
        return this.f29918id;
    }

    @NotNull
    public final String component2() {
        return this.title;
    }

    @NotNull
    public final HXCategory copy(int i, @NotNull String title) {
        Intrinsics.m3923c(title, "title");
        return new HXCategory(i, title);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HXCategory)) {
            return false;
        }
        HXCategory hXCategory = (HXCategory) obj;
        return this.f29918id == hXCategory.f29918id && Intrinsics.m3933a((Object) this.title, (Object) hXCategory.title);
    }

    public final int getId() {
        return this.f29918id;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f29918id).hashCode();
        return (hashCode * 31) + this.title.hashCode();
    }

    @NotNull
    public String toString() {
        return "HXCategory(id=" + this.f29918id + ", title=" + this.title + ')';
    }
}
