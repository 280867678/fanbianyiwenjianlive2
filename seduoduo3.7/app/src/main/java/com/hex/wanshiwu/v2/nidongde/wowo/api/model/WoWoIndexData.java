package com.hex.wanshiwu.v2.nidongde.wowo.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: WoWoHomeIndexResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wowo.api.model.WoWoIndexData */
/* loaded from: classes2.dex */
public final class WoWoIndexData {
    @NotNull
    public final List<WoWoClassifyCollectionContent> classifyListCollect;
    @NotNull
    public final List<WoWoVideo> mostVideoList;
    @NotNull
    public final List<WoWoVideo> newVideoList;

    public WoWoIndexData(@NotNull List<WoWoVideo> mostVideoList, @NotNull List<WoWoClassifyCollectionContent> classifyListCollect, @NotNull List<WoWoVideo> newVideoList) {
        Intrinsics.m3923c(mostVideoList, "mostVideoList");
        Intrinsics.m3923c(classifyListCollect, "classifyListCollect");
        Intrinsics.m3923c(newVideoList, "newVideoList");
        this.mostVideoList = mostVideoList;
        this.classifyListCollect = classifyListCollect;
        this.newVideoList = newVideoList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WoWoIndexData copy$default(WoWoIndexData woWoIndexData, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = woWoIndexData.mostVideoList;
        }
        if ((i & 2) != 0) {
            list2 = woWoIndexData.classifyListCollect;
        }
        if ((i & 4) != 0) {
            list3 = woWoIndexData.newVideoList;
        }
        return woWoIndexData.copy(list, list2, list3);
    }

    @NotNull
    public final List<WoWoVideo> component1() {
        return this.mostVideoList;
    }

    @NotNull
    public final List<WoWoClassifyCollectionContent> component2() {
        return this.classifyListCollect;
    }

    @NotNull
    public final List<WoWoVideo> component3() {
        return this.newVideoList;
    }

    @NotNull
    public final WoWoIndexData copy(@NotNull List<WoWoVideo> mostVideoList, @NotNull List<WoWoClassifyCollectionContent> classifyListCollect, @NotNull List<WoWoVideo> newVideoList) {
        Intrinsics.m3923c(mostVideoList, "mostVideoList");
        Intrinsics.m3923c(classifyListCollect, "classifyListCollect");
        Intrinsics.m3923c(newVideoList, "newVideoList");
        return new WoWoIndexData(mostVideoList, classifyListCollect, newVideoList);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WoWoIndexData)) {
            return false;
        }
        WoWoIndexData woWoIndexData = (WoWoIndexData) obj;
        return Intrinsics.m3933a(this.mostVideoList, woWoIndexData.mostVideoList) && Intrinsics.m3933a(this.classifyListCollect, woWoIndexData.classifyListCollect) && Intrinsics.m3933a(this.newVideoList, woWoIndexData.newVideoList);
    }

    @NotNull
    public final List<WoWoClassifyCollectionContent> getClassifyListCollect() {
        return this.classifyListCollect;
    }

    @NotNull
    public final List<WoWoVideo> getMostVideoList() {
        return this.mostVideoList;
    }

    @NotNull
    public final List<WoWoVideo> getNewVideoList() {
        return this.newVideoList;
    }

    public int hashCode() {
        return (((this.mostVideoList.hashCode() * 31) + this.classifyListCollect.hashCode()) * 31) + this.newVideoList.hashCode();
    }

    @NotNull
    public String toString() {
        return "WoWoIndexData(mostVideoList=" + this.mostVideoList + ", classifyListCollect=" + this.classifyListCollect + ", newVideoList=" + this.newVideoList + ')';
    }
}
