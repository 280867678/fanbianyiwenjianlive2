package com.hex.wanshiwu.v2.nidongde.wowo.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: WoWoHomeIndexResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wowo.api.model.WoWoClassifyCollectionContent */
/* loaded from: classes2.dex */
public final class WoWoClassifyCollectionContent {

    /* renamed from: id */
    public final int f31619id;
    @NotNull
    public final String name;
    @NotNull
    public final List<WoWoVideo> videoList;

    public WoWoClassifyCollectionContent(@NotNull List<WoWoVideo> videoList, int i, @NotNull String name) {
        Intrinsics.m3923c(videoList, "videoList");
        Intrinsics.m3923c(name, "name");
        this.videoList = videoList;
        this.f31619id = i;
        this.name = name;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WoWoClassifyCollectionContent copy$default(WoWoClassifyCollectionContent woWoClassifyCollectionContent, List list, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = woWoClassifyCollectionContent.videoList;
        }
        if ((i2 & 2) != 0) {
            i = woWoClassifyCollectionContent.f31619id;
        }
        if ((i2 & 4) != 0) {
            str = woWoClassifyCollectionContent.name;
        }
        return woWoClassifyCollectionContent.copy(list, i, str);
    }

    @NotNull
    public final List<WoWoVideo> component1() {
        return this.videoList;
    }

    public final int component2() {
        return this.f31619id;
    }

    @NotNull
    public final String component3() {
        return this.name;
    }

    @NotNull
    public final WoWoClassifyCollectionContent copy(@NotNull List<WoWoVideo> videoList, int i, @NotNull String name) {
        Intrinsics.m3923c(videoList, "videoList");
        Intrinsics.m3923c(name, "name");
        return new WoWoClassifyCollectionContent(videoList, i, name);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WoWoClassifyCollectionContent)) {
            return false;
        }
        WoWoClassifyCollectionContent woWoClassifyCollectionContent = (WoWoClassifyCollectionContent) obj;
        return Intrinsics.m3933a(this.videoList, woWoClassifyCollectionContent.videoList) && this.f31619id == woWoClassifyCollectionContent.f31619id && Intrinsics.m3933a((Object) this.name, (Object) woWoClassifyCollectionContent.name);
    }

    public final int getId() {
        return this.f31619id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final List<WoWoVideo> getVideoList() {
        return this.videoList;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f31619id).hashCode();
        return (((this.videoList.hashCode() * 31) + hashCode) * 31) + this.name.hashCode();
    }

    @NotNull
    public String toString() {
        return "WoWoClassifyCollectionContent(videoList=" + this.videoList + ", id=" + this.f31619id + ", name=" + this.name + ')';
    }
}
