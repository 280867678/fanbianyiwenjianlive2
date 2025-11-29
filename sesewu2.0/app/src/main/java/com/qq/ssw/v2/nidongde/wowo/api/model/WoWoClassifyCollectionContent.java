package com.qq.ssw.v2.nidongde.wowo.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: WoWoHomeIndexResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.wowo.api.model.WoWoClassifyCollectionContent */
/* loaded from: classes.dex */
public final class WoWoClassifyCollectionContent {

    /* renamed from: id */
    private final int f3013id;
    private final String name;
    private final List<WoWoVideo> videoList;

    public WoWoClassifyCollectionContent(List<WoWoVideo> list, int i, String str) {
        C5964j.m2153e(list, "videoList");
        C5964j.m2153e(str, "name");
        this.videoList = list;
        this.f3013id = i;
        this.name = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WoWoClassifyCollectionContent copy$default(WoWoClassifyCollectionContent woWoClassifyCollectionContent, List list, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = woWoClassifyCollectionContent.videoList;
        }
        if ((i2 & 2) != 0) {
            i = woWoClassifyCollectionContent.f3013id;
        }
        if ((i2 & 4) != 0) {
            str = woWoClassifyCollectionContent.name;
        }
        return woWoClassifyCollectionContent.copy(list, i, str);
    }

    public final List<WoWoVideo> component1() {
        return this.videoList;
    }

    public final int component2() {
        return this.f3013id;
    }

    public final String component3() {
        return this.name;
    }

    public final WoWoClassifyCollectionContent copy(List<WoWoVideo> list, int i, String str) {
        C5964j.m2153e(list, "videoList");
        C5964j.m2153e(str, "name");
        return new WoWoClassifyCollectionContent(list, i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WoWoClassifyCollectionContent)) {
            return false;
        }
        WoWoClassifyCollectionContent woWoClassifyCollectionContent = (WoWoClassifyCollectionContent) obj;
        return C5964j.m2157a(this.videoList, woWoClassifyCollectionContent.videoList) && this.f3013id == woWoClassifyCollectionContent.f3013id && C5964j.m2157a(this.name, woWoClassifyCollectionContent.name);
    }

    public final int getId() {
        return this.f3013id;
    }

    public final String getName() {
        return this.name;
    }

    public final List<WoWoVideo> getVideoList() {
        return this.videoList;
    }

    public int hashCode() {
        return this.name.hashCode() + outline.m3637b(this.f3013id, this.videoList.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("WoWoClassifyCollectionContent(videoList=");
        T.append(this.videoList);
        T.append(", id=");
        T.append(this.f3013id);
        T.append(", name=");
        return outline.m3654L(T, this.name, ')');
    }
}
