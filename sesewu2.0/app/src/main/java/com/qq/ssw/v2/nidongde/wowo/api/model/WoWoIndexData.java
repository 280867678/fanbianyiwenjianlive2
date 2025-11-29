package com.qq.ssw.v2.nidongde.wowo.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: WoWoHomeIndexResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.wowo.api.model.WoWoIndexData */
/* loaded from: classes.dex */
public final class WoWoIndexData {
    private final List<WoWoClassifyCollectionContent> classifyListCollect;
    private final List<WoWoVideo> mostVideoList;
    private final List<WoWoVideo> newVideoList;

    public WoWoIndexData(List<WoWoVideo> list, List<WoWoClassifyCollectionContent> list2, List<WoWoVideo> list3) {
        C5964j.m2153e(list, "mostVideoList");
        C5964j.m2153e(list2, "classifyListCollect");
        C5964j.m2153e(list3, "newVideoList");
        this.mostVideoList = list;
        this.classifyListCollect = list2;
        this.newVideoList = list3;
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

    public final List<WoWoVideo> component1() {
        return this.mostVideoList;
    }

    public final List<WoWoClassifyCollectionContent> component2() {
        return this.classifyListCollect;
    }

    public final List<WoWoVideo> component3() {
        return this.newVideoList;
    }

    public final WoWoIndexData copy(List<WoWoVideo> list, List<WoWoClassifyCollectionContent> list2, List<WoWoVideo> list3) {
        C5964j.m2153e(list, "mostVideoList");
        C5964j.m2153e(list2, "classifyListCollect");
        C5964j.m2153e(list3, "newVideoList");
        return new WoWoIndexData(list, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WoWoIndexData)) {
            return false;
        }
        WoWoIndexData woWoIndexData = (WoWoIndexData) obj;
        return C5964j.m2157a(this.mostVideoList, woWoIndexData.mostVideoList) && C5964j.m2157a(this.classifyListCollect, woWoIndexData.classifyListCollect) && C5964j.m2157a(this.newVideoList, woWoIndexData.newVideoList);
    }

    public final List<WoWoClassifyCollectionContent> getClassifyListCollect() {
        return this.classifyListCollect;
    }

    public final List<WoWoVideo> getMostVideoList() {
        return this.mostVideoList;
    }

    public final List<WoWoVideo> getNewVideoList() {
        return this.newVideoList;
    }

    public int hashCode() {
        return this.newVideoList.hashCode() + outline.m3632d0(this.classifyListCollect, this.mostVideoList.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("WoWoIndexData(mostVideoList=");
        T.append(this.mostVideoList);
        T.append(", classifyListCollect=");
        T.append(this.classifyListCollect);
        T.append(", newVideoList=");
        return outline.m3651O(T, this.newVideoList, ')');
    }
}
