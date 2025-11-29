package com.hex.wanshiwu.v2.nidongde.loufeng.api;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LFListResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.loufeng.api.LFInfo */
/* loaded from: classes2.dex */
public final class LFInfo {
    @NotNull
    public final String area_name;
    @NotNull
    public final String city_name;

    /* renamed from: id */
    public final int f30429id;
    @NotNull
    public final String pic;
    @NotNull
    public final String title;

    public LFInfo(int i, @NotNull String title, @NotNull String pic, @NotNull String area_name, @NotNull String city_name) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(pic, "pic");
        Intrinsics.m3923c(area_name, "area_name");
        Intrinsics.m3923c(city_name, "city_name");
        this.f30429id = i;
        this.title = title;
        this.pic = pic;
        this.area_name = area_name;
        this.city_name = city_name;
    }

    public static /* synthetic */ LFInfo copy$default(LFInfo lFInfo, int i, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = lFInfo.f30429id;
        }
        if ((i2 & 2) != 0) {
            str = lFInfo.title;
        }
        String str5 = str;
        if ((i2 & 4) != 0) {
            str2 = lFInfo.pic;
        }
        String str6 = str2;
        if ((i2 & 8) != 0) {
            str3 = lFInfo.area_name;
        }
        String str7 = str3;
        if ((i2 & 16) != 0) {
            str4 = lFInfo.city_name;
        }
        return lFInfo.copy(i, str5, str6, str7, str4);
    }

    public final int component1() {
        return this.f30429id;
    }

    @NotNull
    public final String component2() {
        return this.title;
    }

    @NotNull
    public final String component3() {
        return this.pic;
    }

    @NotNull
    public final String component4() {
        return this.area_name;
    }

    @NotNull
    public final String component5() {
        return this.city_name;
    }

    @NotNull
    public final LFInfo copy(int i, @NotNull String title, @NotNull String pic, @NotNull String area_name, @NotNull String city_name) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(pic, "pic");
        Intrinsics.m3923c(area_name, "area_name");
        Intrinsics.m3923c(city_name, "city_name");
        return new LFInfo(i, title, pic, area_name, city_name);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LFInfo)) {
            return false;
        }
        LFInfo lFInfo = (LFInfo) obj;
        return this.f30429id == lFInfo.f30429id && Intrinsics.m3933a((Object) this.title, (Object) lFInfo.title) && Intrinsics.m3933a((Object) this.pic, (Object) lFInfo.pic) && Intrinsics.m3933a((Object) this.area_name, (Object) lFInfo.area_name) && Intrinsics.m3933a((Object) this.city_name, (Object) lFInfo.city_name);
    }

    @NotNull
    public final String getArea_name() {
        return this.area_name;
    }

    @NotNull
    public final String getCity_name() {
        return this.city_name;
    }

    public final int getId() {
        return this.f30429id;
    }

    @NotNull
    public final String getPic() {
        return this.pic;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f30429id).hashCode();
        return (((((((hashCode * 31) + this.title.hashCode()) * 31) + this.pic.hashCode()) * 31) + this.area_name.hashCode()) * 31) + this.city_name.hashCode();
    }

    @NotNull
    public String toString() {
        return "LFInfo(id=" + this.f30429id + ", title=" + this.title + ", pic=" + this.pic + ", area_name=" + this.area_name + ", city_name=" + this.city_name + ')';
    }
}
