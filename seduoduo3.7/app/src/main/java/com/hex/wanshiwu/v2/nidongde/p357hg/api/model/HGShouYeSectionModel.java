package com.hex.wanshiwu.v2.nidongde.p357hg.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: HGShouYeSectionModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hg.api.model.HGShouYeSectionModel */
/* loaded from: classes2.dex */
public final class HGShouYeSectionModel {
    public final int clsId;
    public final int movCount;
    @NotNull
    public final List<HGVideo> movList;
    @NotNull
    public final String name;
    public final int navId;
    public final int selectionType;

    public HGShouYeSectionModel(@NotNull String name, int i, int i2, int i3, @NotNull List<HGVideo> movList, int i4) {
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(movList, "movList");
        this.name = name;
        this.navId = i;
        this.movCount = i2;
        this.selectionType = i3;
        this.movList = movList;
        this.clsId = i4;
    }

    public static /* synthetic */ HGShouYeSectionModel copy$default(HGShouYeSectionModel hGShouYeSectionModel, String str, int i, int i2, int i3, List list, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = hGShouYeSectionModel.name;
        }
        if ((i5 & 2) != 0) {
            i = hGShouYeSectionModel.navId;
        }
        int i6 = i;
        if ((i5 & 4) != 0) {
            i2 = hGShouYeSectionModel.movCount;
        }
        int i7 = i2;
        if ((i5 & 8) != 0) {
            i3 = hGShouYeSectionModel.selectionType;
        }
        int i8 = i3;
        List<HGVideo> list2 = list;
        if ((i5 & 16) != 0) {
            list2 = hGShouYeSectionModel.movList;
        }
        List list3 = list2;
        if ((i5 & 32) != 0) {
            i4 = hGShouYeSectionModel.clsId;
        }
        return hGShouYeSectionModel.copy(str, i6, i7, i8, list3, i4);
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    public final int component2() {
        return this.navId;
    }

    public final int component3() {
        return this.movCount;
    }

    public final int component4() {
        return this.selectionType;
    }

    @NotNull
    public final List<HGVideo> component5() {
        return this.movList;
    }

    public final int component6() {
        return this.clsId;
    }

    @NotNull
    public final HGShouYeSectionModel copy(@NotNull String name, int i, int i2, int i3, @NotNull List<HGVideo> movList, int i4) {
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(movList, "movList");
        return new HGShouYeSectionModel(name, i, i2, i3, movList, i4);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HGShouYeSectionModel)) {
            return false;
        }
        HGShouYeSectionModel hGShouYeSectionModel = (HGShouYeSectionModel) obj;
        return Intrinsics.m3933a((Object) this.name, (Object) hGShouYeSectionModel.name) && this.navId == hGShouYeSectionModel.navId && this.movCount == hGShouYeSectionModel.movCount && this.selectionType == hGShouYeSectionModel.selectionType && Intrinsics.m3933a(this.movList, hGShouYeSectionModel.movList) && this.clsId == hGShouYeSectionModel.clsId;
    }

    public final int getClsId() {
        return this.clsId;
    }

    public final int getMovCount() {
        return this.movCount;
    }

    @NotNull
    public final List<HGVideo> getMovList() {
        return this.movList;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getNavId() {
        return this.navId;
    }

    public final int getSelectionType() {
        return this.selectionType;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        hashCode = Integer.valueOf(this.navId).hashCode();
        hashCode2 = Integer.valueOf(this.movCount).hashCode();
        hashCode3 = Integer.valueOf(this.selectionType).hashCode();
        hashCode4 = Integer.valueOf(this.clsId).hashCode();
        return (((((((((this.name.hashCode() * 31) + hashCode) * 31) + hashCode2) * 31) + hashCode3) * 31) + this.movList.hashCode()) * 31) + hashCode4;
    }

    @NotNull
    public String toString() {
        return "HGShouYeSectionModel(name=" + this.name + ", navId=" + this.navId + ", movCount=" + this.movCount + ", selectionType=" + this.selectionType + ", movList=" + this.movList + ", clsId=" + this.clsId + ')';
    }
}
