package com.qq.ssw.v2.nidongde.engine.mumu.model.home;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: Data.kt */
/* renamed from: com.qq.ssw.v2.nidongde.engine.mumu.model.home.Data */
/* loaded from: classes.dex */
public final class Data {
    private final Ads ads;
    private final String count;
    private final List<MuMuPic> list;
    private final int page;
    private final String pageCount;

    public Data(Ads ads, String str, List<MuMuPic> list, int i, String str2) {
        C5964j.m2153e(ads, "ads");
        C5964j.m2153e(str, "count");
        C5964j.m2153e(list, "list");
        C5964j.m2153e(str2, "pageCount");
        this.ads = ads;
        this.count = str;
        this.list = list;
        this.page = i;
        this.pageCount = str2;
    }

    public static /* synthetic */ Data copy$default(Data data, Ads ads, String str, List list, int i, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            ads = data.ads;
        }
        if ((i2 & 2) != 0) {
            str = data.count;
        }
        String str3 = str;
        List<MuMuPic> list2 = list;
        if ((i2 & 4) != 0) {
            list2 = data.list;
        }
        List list3 = list2;
        if ((i2 & 8) != 0) {
            i = data.page;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            str2 = data.pageCount;
        }
        return data.copy(ads, str3, list3, i3, str2);
    }

    public final Ads component1() {
        return this.ads;
    }

    public final String component2() {
        return this.count;
    }

    public final List<MuMuPic> component3() {
        return this.list;
    }

    public final int component4() {
        return this.page;
    }

    public final String component5() {
        return this.pageCount;
    }

    public final Data copy(Ads ads, String str, List<MuMuPic> list, int i, String str2) {
        C5964j.m2153e(ads, "ads");
        C5964j.m2153e(str, "count");
        C5964j.m2153e(list, "list");
        C5964j.m2153e(str2, "pageCount");
        return new Data(ads, str, list, i, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Data)) {
            return false;
        }
        Data data = (Data) obj;
        return C5964j.m2157a(this.ads, data.ads) && C5964j.m2157a(this.count, data.count) && C5964j.m2157a(this.list, data.list) && this.page == data.page && C5964j.m2157a(this.pageCount, data.pageCount);
    }

    public final Ads getAds() {
        return this.ads;
    }

    public final String getCount() {
        return this.count;
    }

    public final List<MuMuPic> getList() {
        return this.list;
    }

    public final int getPage() {
        return this.page;
    }

    public final String getPageCount() {
        return this.pageCount;
    }

    public int hashCode() {
        return this.pageCount.hashCode() + outline.m3637b(this.page, outline.m3632d0(this.list, outline.m3647S(this.count, this.ads.hashCode() * 31, 31), 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Data(ads=");
        T.append(this.ads);
        T.append(", count=");
        T.append(this.count);
        T.append(", list=");
        T.append(this.list);
        T.append(", page=");
        T.append(this.page);
        T.append(", pageCount=");
        return outline.m3654L(T, this.pageCount, ')');
    }
}
