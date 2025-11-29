package com.hex.wanshiwu.v2.nidongde.engine.mumu.model.home;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Data.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.mumu.model.home.Data */
/* loaded from: classes2.dex */
public final class Data {
    @NotNull
    public final Ads ads;
    @NotNull
    public final String count;
    @NotNull
    public final List<MuMuPic> list;
    public final int page;
    @NotNull
    public final String pageCount;

    public Data(@NotNull Ads ads, @NotNull String count, @NotNull List<MuMuPic> list, int i, @NotNull String pageCount) {
        Intrinsics.m3923c(ads, "ads");
        Intrinsics.m3923c(count, "count");
        Intrinsics.m3923c(list, "list");
        Intrinsics.m3923c(pageCount, "pageCount");
        this.ads = ads;
        this.count = count;
        this.list = list;
        this.page = i;
        this.pageCount = pageCount;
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

    @NotNull
    public final Ads component1() {
        return this.ads;
    }

    @NotNull
    public final String component2() {
        return this.count;
    }

    @NotNull
    public final List<MuMuPic> component3() {
        return this.list;
    }

    public final int component4() {
        return this.page;
    }

    @NotNull
    public final String component5() {
        return this.pageCount;
    }

    @NotNull
    public final Data copy(@NotNull Ads ads, @NotNull String count, @NotNull List<MuMuPic> list, int i, @NotNull String pageCount) {
        Intrinsics.m3923c(ads, "ads");
        Intrinsics.m3923c(count, "count");
        Intrinsics.m3923c(list, "list");
        Intrinsics.m3923c(pageCount, "pageCount");
        return new Data(ads, count, list, i, pageCount);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Data)) {
            return false;
        }
        Data data = (Data) obj;
        return Intrinsics.m3933a(this.ads, data.ads) && Intrinsics.m3933a((Object) this.count, (Object) data.count) && Intrinsics.m3933a(this.list, data.list) && this.page == data.page && Intrinsics.m3933a((Object) this.pageCount, (Object) data.pageCount);
    }

    @NotNull
    public final Ads getAds() {
        return this.ads;
    }

    @NotNull
    public final String getCount() {
        return this.count;
    }

    @NotNull
    public final List<MuMuPic> getList() {
        return this.list;
    }

    public final int getPage() {
        return this.page;
    }

    @NotNull
    public final String getPageCount() {
        return this.pageCount;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.page).hashCode();
        return (((((((this.ads.hashCode() * 31) + this.count.hashCode()) * 31) + this.list.hashCode()) * 31) + hashCode) * 31) + this.pageCount.hashCode();
    }

    @NotNull
    public String toString() {
        return "Data(ads=" + this.ads + ", count=" + this.count + ", list=" + this.list + ", page=" + this.page + ", pageCount=" + this.pageCount + ')';
    }
}
