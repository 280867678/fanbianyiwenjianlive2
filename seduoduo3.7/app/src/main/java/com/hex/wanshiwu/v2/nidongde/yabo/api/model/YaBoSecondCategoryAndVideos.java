package com.hex.wanshiwu.v2.nidongde.yabo.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YaBoSecondCategoryAndVideos.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yabo.api.model.YaBoSecondCategoryAndVideos */
/* loaded from: classes2.dex */
public final class YaBoSecondCategoryAndVideos {

    /* renamed from: id */
    public final int f31999id;
    public final boolean isAd;
    @NotNull
    public final List<YaBoVideo> list;
    @NotNull
    public final String name;

    public YaBoSecondCategoryAndVideos(boolean z, @NotNull String name, int i, @NotNull List<YaBoVideo> list) {
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(list, "list");
        this.isAd = z;
        this.name = name;
        this.f31999id = i;
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ YaBoSecondCategoryAndVideos copy$default(YaBoSecondCategoryAndVideos yaBoSecondCategoryAndVideos, boolean z, String str, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = yaBoSecondCategoryAndVideos.isAd;
        }
        if ((i2 & 2) != 0) {
            str = yaBoSecondCategoryAndVideos.name;
        }
        if ((i2 & 4) != 0) {
            i = yaBoSecondCategoryAndVideos.f31999id;
        }
        if ((i2 & 8) != 0) {
            list = yaBoSecondCategoryAndVideos.list;
        }
        return yaBoSecondCategoryAndVideos.copy(z, str, i, list);
    }

    public final boolean component1() {
        return this.isAd;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    public final int component3() {
        return this.f31999id;
    }

    @NotNull
    public final List<YaBoVideo> component4() {
        return this.list;
    }

    @NotNull
    public final YaBoSecondCategoryAndVideos copy(boolean z, @NotNull String name, int i, @NotNull List<YaBoVideo> list) {
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(list, "list");
        return new YaBoSecondCategoryAndVideos(z, name, i, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YaBoSecondCategoryAndVideos)) {
            return false;
        }
        YaBoSecondCategoryAndVideos yaBoSecondCategoryAndVideos = (YaBoSecondCategoryAndVideos) obj;
        return this.isAd == yaBoSecondCategoryAndVideos.isAd && Intrinsics.m3933a((Object) this.name, (Object) yaBoSecondCategoryAndVideos.name) && this.f31999id == yaBoSecondCategoryAndVideos.f31999id && Intrinsics.m3933a(this.list, yaBoSecondCategoryAndVideos.list);
    }

    public final int getId() {
        return this.f31999id;
    }

    @NotNull
    public final List<YaBoVideo> getList() {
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
        hashCode = Integer.valueOf(this.f31999id).hashCode();
        return (((((i * 31) + this.name.hashCode()) * 31) + hashCode) * 31) + this.list.hashCode();
    }

    public final boolean isAd() {
        return this.isAd;
    }

    @NotNull
    public String toString() {
        return "YaBoSecondCategoryAndVideos(isAd=" + this.isAd + ", name=" + this.name + ", id=" + this.f31999id + ", list=" + this.list + ')';
    }
}
