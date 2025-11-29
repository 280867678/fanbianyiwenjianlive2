package com.hex.wanshiwu.v2.nidongde.xfb.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XFBVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xfb.api.model.XFBVideo */
/* loaded from: classes2.dex */
public final class XFBVideo {
    @NotNull
    public final String biaoti;
    @NotNull
    public final String dizhi;
    @NotNull

    /* renamed from: id */
    public final String f31696id;
    @NotNull
    public final String leixing;
    @NotNull
    public final String tupian;

    public XFBVideo(@NotNull String id, @NotNull String tupian, @NotNull String biaoti, @NotNull String dizhi, @NotNull String leixing) {
        Intrinsics.m3923c(id, "id");
        Intrinsics.m3923c(tupian, "tupian");
        Intrinsics.m3923c(biaoti, "biaoti");
        Intrinsics.m3923c(dizhi, "dizhi");
        Intrinsics.m3923c(leixing, "leixing");
        this.f31696id = id;
        this.tupian = tupian;
        this.biaoti = biaoti;
        this.dizhi = dizhi;
        this.leixing = leixing;
    }

    public static /* synthetic */ XFBVideo copy$default(XFBVideo xFBVideo, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xFBVideo.f31696id;
        }
        if ((i & 2) != 0) {
            str2 = xFBVideo.tupian;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = xFBVideo.biaoti;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = xFBVideo.dizhi;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = xFBVideo.leixing;
        }
        return xFBVideo.copy(str, str6, str7, str8, str5);
    }

    @NotNull
    public final String component1() {
        return this.f31696id;
    }

    @NotNull
    public final String component2() {
        return this.tupian;
    }

    @NotNull
    public final String component3() {
        return this.biaoti;
    }

    @NotNull
    public final String component4() {
        return this.dizhi;
    }

    @NotNull
    public final String component5() {
        return this.leixing;
    }

    @NotNull
    public final XFBVideo copy(@NotNull String id, @NotNull String tupian, @NotNull String biaoti, @NotNull String dizhi, @NotNull String leixing) {
        Intrinsics.m3923c(id, "id");
        Intrinsics.m3923c(tupian, "tupian");
        Intrinsics.m3923c(biaoti, "biaoti");
        Intrinsics.m3923c(dizhi, "dizhi");
        Intrinsics.m3923c(leixing, "leixing");
        return new XFBVideo(id, tupian, biaoti, dizhi, leixing);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XFBVideo)) {
            return false;
        }
        XFBVideo xFBVideo = (XFBVideo) obj;
        return Intrinsics.m3933a((Object) this.f31696id, (Object) xFBVideo.f31696id) && Intrinsics.m3933a((Object) this.tupian, (Object) xFBVideo.tupian) && Intrinsics.m3933a((Object) this.biaoti, (Object) xFBVideo.biaoti) && Intrinsics.m3933a((Object) this.dizhi, (Object) xFBVideo.dizhi) && Intrinsics.m3933a((Object) this.leixing, (Object) xFBVideo.leixing);
    }

    @NotNull
    public final String getBiaoti() {
        return this.biaoti;
    }

    @NotNull
    public final String getDizhi() {
        return this.dizhi;
    }

    @NotNull
    public final String getId() {
        return this.f31696id;
    }

    @NotNull
    public final String getLeixing() {
        return this.leixing;
    }

    @NotNull
    public final String getTupian() {
        return this.tupian;
    }

    public int hashCode() {
        return (((((((this.f31696id.hashCode() * 31) + this.tupian.hashCode()) * 31) + this.biaoti.hashCode()) * 31) + this.dizhi.hashCode()) * 31) + this.leixing.hashCode();
    }

    @NotNull
    public String toString() {
        return "XFBVideo(id=" + this.f31696id + ", tupian=" + this.tupian + ", biaoti=" + this.biaoti + ", dizhi=" + this.dizhi + ", leixing=" + this.leixing + ')';
    }
}
