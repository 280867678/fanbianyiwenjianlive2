package com.hex.wanshiwu.v2.nidongde.engine.wowoshequ.model.response.detail;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: WoWoDetailResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.wowoshequ.model.response.detail.WoWoDetailData */
/* loaded from: classes2.dex */
public final class WoWoDetailData {
    @NotNull
    public final String classifyName;

    /* renamed from: id */
    public final int f29677id;
    @NotNull
    public final String videoName;
    @NotNull
    public final String videoUrl;

    public WoWoDetailData(@NotNull String videoUrl, @NotNull String videoName, @NotNull String classifyName, int i) {
        Intrinsics.m3923c(videoUrl, "videoUrl");
        Intrinsics.m3923c(videoName, "videoName");
        Intrinsics.m3923c(classifyName, "classifyName");
        this.videoUrl = videoUrl;
        this.videoName = videoName;
        this.classifyName = classifyName;
        this.f29677id = i;
    }

    public static /* synthetic */ WoWoDetailData copy$default(WoWoDetailData woWoDetailData, String str, String str2, String str3, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = woWoDetailData.videoUrl;
        }
        if ((i2 & 2) != 0) {
            str2 = woWoDetailData.videoName;
        }
        if ((i2 & 4) != 0) {
            str3 = woWoDetailData.classifyName;
        }
        if ((i2 & 8) != 0) {
            i = woWoDetailData.f29677id;
        }
        return woWoDetailData.copy(str, str2, str3, i);
    }

    @NotNull
    public final String component1() {
        return this.videoUrl;
    }

    @NotNull
    public final String component2() {
        return this.videoName;
    }

    @NotNull
    public final String component3() {
        return this.classifyName;
    }

    public final int component4() {
        return this.f29677id;
    }

    @NotNull
    public final WoWoDetailData copy(@NotNull String videoUrl, @NotNull String videoName, @NotNull String classifyName, int i) {
        Intrinsics.m3923c(videoUrl, "videoUrl");
        Intrinsics.m3923c(videoName, "videoName");
        Intrinsics.m3923c(classifyName, "classifyName");
        return new WoWoDetailData(videoUrl, videoName, classifyName, i);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WoWoDetailData)) {
            return false;
        }
        WoWoDetailData woWoDetailData = (WoWoDetailData) obj;
        return Intrinsics.m3933a((Object) this.videoUrl, (Object) woWoDetailData.videoUrl) && Intrinsics.m3933a((Object) this.videoName, (Object) woWoDetailData.videoName) && Intrinsics.m3933a((Object) this.classifyName, (Object) woWoDetailData.classifyName) && this.f29677id == woWoDetailData.f29677id;
    }

    @NotNull
    public final String getClassifyName() {
        return this.classifyName;
    }

    public final int getId() {
        return this.f29677id;
    }

    @NotNull
    public final String getVideoName() {
        return this.videoName;
    }

    @NotNull
    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f29677id).hashCode();
        return (((((this.videoUrl.hashCode() * 31) + this.videoName.hashCode()) * 31) + this.classifyName.hashCode()) * 31) + hashCode;
    }

    @NotNull
    public String toString() {
        return "WoWoDetailData(videoUrl=" + this.videoUrl + ", videoName=" + this.videoName + ", classifyName=" + this.classifyName + ", id=" + this.f29677id + ')';
    }

    public /* synthetic */ WoWoDetailData(String str, String str2, String str3, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? "" : str3, i);
    }
}
