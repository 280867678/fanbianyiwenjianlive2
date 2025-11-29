package com.hex.wanshiwu.v2.nidongde.zyd.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ZYDVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zyd.api.model.response.ZYDVideo */
/* loaded from: classes2.dex */
public final class ZYDVideo {

    /* renamed from: id */
    public final int f32185id;
    @NotNull
    public final String path;
    @NotNull
    public final String thumb;
    @NotNull
    public final String title;
    @Nullable
    public final String total_time;

    public ZYDVideo(int i, @NotNull String title, @NotNull String thumb, @NotNull String path, @Nullable String str) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(thumb, "thumb");
        Intrinsics.m3923c(path, "path");
        this.f32185id = i;
        this.title = title;
        this.thumb = thumb;
        this.path = path;
        this.total_time = str;
    }

    public static /* synthetic */ ZYDVideo copy$default(ZYDVideo zYDVideo, int i, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = zYDVideo.f32185id;
        }
        if ((i2 & 2) != 0) {
            str = zYDVideo.title;
        }
        String str5 = str;
        if ((i2 & 4) != 0) {
            str2 = zYDVideo.thumb;
        }
        String str6 = str2;
        if ((i2 & 8) != 0) {
            str3 = zYDVideo.path;
        }
        String str7 = str3;
        if ((i2 & 16) != 0) {
            str4 = zYDVideo.total_time;
        }
        return zYDVideo.copy(i, str5, str6, str7, str4);
    }

    public final int component1() {
        return this.f32185id;
    }

    @NotNull
    public final String component2() {
        return this.title;
    }

    @NotNull
    public final String component3() {
        return this.thumb;
    }

    @NotNull
    public final String component4() {
        return this.path;
    }

    @Nullable
    public final String component5() {
        return this.total_time;
    }

    @NotNull
    public final ZYDVideo copy(int i, @NotNull String title, @NotNull String thumb, @NotNull String path, @Nullable String str) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(thumb, "thumb");
        Intrinsics.m3923c(path, "path");
        return new ZYDVideo(i, title, thumb, path, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZYDVideo)) {
            return false;
        }
        ZYDVideo zYDVideo = (ZYDVideo) obj;
        return this.f32185id == zYDVideo.f32185id && Intrinsics.m3933a((Object) this.title, (Object) zYDVideo.title) && Intrinsics.m3933a((Object) this.thumb, (Object) zYDVideo.thumb) && Intrinsics.m3933a((Object) this.path, (Object) zYDVideo.path) && Intrinsics.m3933a((Object) this.total_time, (Object) zYDVideo.total_time);
    }

    public final int getId() {
        return this.f32185id;
    }

    @NotNull
    public final String getPath() {
        return this.path;
    }

    @NotNull
    public final String getThumb() {
        return this.thumb;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getTotal_time() {
        return this.total_time;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f32185id).hashCode();
        int hashCode2 = ((((((hashCode * 31) + this.title.hashCode()) * 31) + this.thumb.hashCode()) * 31) + this.path.hashCode()) * 31;
        String str = this.total_time;
        return hashCode2 + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "ZYDVideo(id=" + this.f32185id + ", title=" + this.title + ", thumb=" + this.thumb + ", path=" + this.path + ", total_time=" + ((Object) this.total_time) + ')';
    }
}
