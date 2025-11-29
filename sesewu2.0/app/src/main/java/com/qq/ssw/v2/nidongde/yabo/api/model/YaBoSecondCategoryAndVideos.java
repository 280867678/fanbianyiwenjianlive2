package com.qq.ssw.v2.nidongde.yabo.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: YaBoSecondCategoryAndVideos.kt */
/* renamed from: com.qq.ssw.v2.nidongde.yabo.api.model.YaBoSecondCategoryAndVideos */
/* loaded from: classes.dex */
public final class YaBoSecondCategoryAndVideos {

    /* renamed from: id */
    private final int f3075id;
    private final boolean isAd;
    private final List<YaBoVideo> list;
    private final String name;

    public YaBoSecondCategoryAndVideos(boolean z, String str, int i, List<YaBoVideo> list) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(list, "list");
        this.isAd = z;
        this.name = str;
        this.f3075id = i;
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
            i = yaBoSecondCategoryAndVideos.f3075id;
        }
        if ((i2 & 8) != 0) {
            list = yaBoSecondCategoryAndVideos.list;
        }
        return yaBoSecondCategoryAndVideos.copy(z, str, i, list);
    }

    public final boolean component1() {
        return this.isAd;
    }

    public final String component2() {
        return this.name;
    }

    public final int component3() {
        return this.f3075id;
    }

    public final List<YaBoVideo> component4() {
        return this.list;
    }

    public final YaBoSecondCategoryAndVideos copy(boolean z, String str, int i, List<YaBoVideo> list) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(list, "list");
        return new YaBoSecondCategoryAndVideos(z, str, i, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YaBoSecondCategoryAndVideos)) {
            return false;
        }
        YaBoSecondCategoryAndVideos yaBoSecondCategoryAndVideos = (YaBoSecondCategoryAndVideos) obj;
        return this.isAd == yaBoSecondCategoryAndVideos.isAd && C5964j.m2157a(this.name, yaBoSecondCategoryAndVideos.name) && this.f3075id == yaBoSecondCategoryAndVideos.f3075id && C5964j.m2157a(this.list, yaBoSecondCategoryAndVideos.list);
    }

    public final int getId() {
        return this.f3075id;
    }

    public final List<YaBoVideo> getList() {
        return this.list;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        boolean z = this.isAd;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        return this.list.hashCode() + outline.m3637b(this.f3075id, outline.m3647S(this.name, i * 31, 31), 31);
    }

    public final boolean isAd() {
        return this.isAd;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("YaBoSecondCategoryAndVideos(isAd=");
        T.append(this.isAd);
        T.append(", name=");
        T.append(this.name);
        T.append(", id=");
        T.append(this.f3075id);
        T.append(", list=");
        return outline.m3651O(T, this.list, ')');
    }
}
