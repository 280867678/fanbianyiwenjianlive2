package com.qq.ssw.v2.nidongde.p009hg.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: HGShouYeSectionModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.hg.api.model.HGShouYeSectionModel */
/* loaded from: classes.dex */
public final class HGShouYeSectionModel {
    private final int clsId;
    private final int movCount;
    private final List<HGVideo> movList;
    private final String name;
    private final int navId;
    private final int selectionType;

    public HGShouYeSectionModel(String str, int i, int i2, int i3, List<HGVideo> list, int i4) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(list, "movList");
        this.name = str;
        this.navId = i;
        this.movCount = i2;
        this.selectionType = i3;
        this.movList = list;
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

    public final List<HGVideo> component5() {
        return this.movList;
    }

    public final int component6() {
        return this.clsId;
    }

    public final HGShouYeSectionModel copy(String str, int i, int i2, int i3, List<HGVideo> list, int i4) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(list, "movList");
        return new HGShouYeSectionModel(str, i, i2, i3, list, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HGShouYeSectionModel)) {
            return false;
        }
        HGShouYeSectionModel hGShouYeSectionModel = (HGShouYeSectionModel) obj;
        return C5964j.m2157a(this.name, hGShouYeSectionModel.name) && this.navId == hGShouYeSectionModel.navId && this.movCount == hGShouYeSectionModel.movCount && this.selectionType == hGShouYeSectionModel.selectionType && C5964j.m2157a(this.movList, hGShouYeSectionModel.movList) && this.clsId == hGShouYeSectionModel.clsId;
    }

    public final int getClsId() {
        return this.clsId;
    }

    public final int getMovCount() {
        return this.movCount;
    }

    public final List<HGVideo> getMovList() {
        return this.movList;
    }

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
        return Integer.hashCode(this.clsId) + outline.m3632d0(this.movList, outline.m3637b(this.selectionType, outline.m3637b(this.movCount, outline.m3637b(this.navId, this.name.hashCode() * 31, 31), 31), 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("HGShouYeSectionModel(name=");
        T.append(this.name);
        T.append(", navId=");
        T.append(this.navId);
        T.append(", movCount=");
        T.append(this.movCount);
        T.append(", selectionType=");
        T.append(this.selectionType);
        T.append(", movList=");
        T.append(this.movList);
        T.append(", clsId=");
        return outline.m3658H(T, this.clsId, ')');
    }
}
