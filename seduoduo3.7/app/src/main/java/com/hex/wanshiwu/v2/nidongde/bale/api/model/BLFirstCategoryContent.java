package com.hex.wanshiwu.v2.nidongde.bale.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BLFirstCategoryContent.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.bale.api.model.BLFirstCategoryContent */
/* loaded from: classes2.dex */
public final class BLFirstCategoryContent {

    /* renamed from: id */
    public final int f29477id;
    public final boolean isAd;
    @NotNull
    public final List<BLVideo> list;
    @NotNull
    public final String name;

    public BLFirstCategoryContent(boolean z, @NotNull String name, int i, @NotNull List<BLVideo> list) {
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(list, "list");
        this.isAd = z;
        this.name = name;
        this.f29477id = i;
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BLFirstCategoryContent copy$default(BLFirstCategoryContent bLFirstCategoryContent, boolean z, String str, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = bLFirstCategoryContent.isAd;
        }
        if ((i2 & 2) != 0) {
            str = bLFirstCategoryContent.name;
        }
        if ((i2 & 4) != 0) {
            i = bLFirstCategoryContent.f29477id;
        }
        if ((i2 & 8) != 0) {
            list = bLFirstCategoryContent.list;
        }
        return bLFirstCategoryContent.copy(z, str, i, list);
    }

    public final boolean component1() {
        return this.isAd;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    public final int component3() {
        return this.f29477id;
    }

    @NotNull
    public final List<BLVideo> component4() {
        return this.list;
    }

    @NotNull
    public final BLFirstCategoryContent copy(boolean z, @NotNull String name, int i, @NotNull List<BLVideo> list) {
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(list, "list");
        return new BLFirstCategoryContent(z, name, i, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BLFirstCategoryContent)) {
            return false;
        }
        BLFirstCategoryContent bLFirstCategoryContent = (BLFirstCategoryContent) obj;
        return this.isAd == bLFirstCategoryContent.isAd && Intrinsics.m3933a((Object) this.name, (Object) bLFirstCategoryContent.name) && this.f29477id == bLFirstCategoryContent.f29477id && Intrinsics.m3933a(this.list, bLFirstCategoryContent.list);
    }

    public final int getId() {
        return this.f29477id;
    }

    @NotNull
    public final List<BLVideo> getList() {
        return this.list;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int hashCode;
        boolean z = this.isAd;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        hashCode = Integer.valueOf(this.f29477id).hashCode();
        return (((((i * 31) + this.name.hashCode()) * 31) + hashCode) * 31) + this.list.hashCode();
    }

    public final boolean isAd() {
        return this.isAd;
    }

    @NotNull
    public String toString() {
        return "BLFirstCategoryContent(isAd=" + this.isAd + ", name=" + this.name + ", id=" + this.f29477id + ", list=" + this.list + ')';
    }
}
