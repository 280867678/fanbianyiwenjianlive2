package com.hex.wanshiwu.v2.nidongde.madou.api.model.response;

import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import kotlin.collections.CollectionsJVM;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MDVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDVideo */
/* loaded from: classes2.dex */
public final class MDVideo {
    @Nullable
    public final String vod_keywords;
    @NotNull
    public final String vod_length;
    @NotNull
    public final String vod_name;
    @NotNull
    public final String vod_pic;
    @NotNull
    public final String vod_url;
    public final int void_id;

    public MDVideo(int i, @NotNull String vod_name, @Nullable String str, @NotNull String vod_pic, @NotNull String vod_url, @NotNull String vod_length) {
        Intrinsics.m3923c(vod_name, "vod_name");
        Intrinsics.m3923c(vod_pic, "vod_pic");
        Intrinsics.m3923c(vod_url, "vod_url");
        Intrinsics.m3923c(vod_length, "vod_length");
        this.void_id = i;
        this.vod_name = vod_name;
        this.vod_keywords = str;
        this.vod_pic = vod_pic;
        this.vod_url = vod_url;
        this.vod_length = vod_length;
    }

    public static /* synthetic */ MDVideo copy$default(MDVideo mDVideo, int i, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = mDVideo.void_id;
        }
        if ((i2 & 2) != 0) {
            str = mDVideo.vod_name;
        }
        String str6 = str;
        if ((i2 & 4) != 0) {
            str2 = mDVideo.vod_keywords;
        }
        String str7 = str2;
        if ((i2 & 8) != 0) {
            str3 = mDVideo.vod_pic;
        }
        String str8 = str3;
        if ((i2 & 16) != 0) {
            str4 = mDVideo.vod_url;
        }
        String str9 = str4;
        if ((i2 & 32) != 0) {
            str5 = mDVideo.vod_length;
        }
        return mDVideo.copy(i, str6, str7, str8, str9, str5);
    }

    public final int component1() {
        return this.void_id;
    }

    @NotNull
    public final String component2() {
        return this.vod_name;
    }

    @Nullable
    public final String component3() {
        return this.vod_keywords;
    }

    @NotNull
    public final String component4() {
        return this.vod_pic;
    }

    @NotNull
    public final String component5() {
        return this.vod_url;
    }

    @NotNull
    public final String component6() {
        return this.vod_length;
    }

    @NotNull
    public final MDVideo copy(int i, @NotNull String vod_name, @Nullable String str, @NotNull String vod_pic, @NotNull String vod_url, @NotNull String vod_length) {
        Intrinsics.m3923c(vod_name, "vod_name");
        Intrinsics.m3923c(vod_pic, "vod_pic");
        Intrinsics.m3923c(vod_url, "vod_url");
        Intrinsics.m3923c(vod_length, "vod_length");
        return new MDVideo(i, vod_name, str, vod_pic, vod_url, vod_length);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MDVideo)) {
            return false;
        }
        MDVideo mDVideo = (MDVideo) obj;
        return this.void_id == mDVideo.void_id && Intrinsics.m3933a((Object) this.vod_name, (Object) mDVideo.vod_name) && Intrinsics.m3933a((Object) this.vod_keywords, (Object) mDVideo.vod_keywords) && Intrinsics.m3933a((Object) this.vod_pic, (Object) mDVideo.vod_pic) && Intrinsics.m3933a((Object) this.vod_url, (Object) mDVideo.vod_url) && Intrinsics.m3933a((Object) this.vod_length, (Object) mDVideo.vod_length);
    }

    @NotNull
    public final String getImageUrl() {
        return "MDMD:" + ((Object) AppConst.MDConfig.f28843d) + this.vod_pic;
    }

    @NotNull
    public final String getKeyword() {
        String str = this.vod_keywords;
        if (str != null) {
            if (!(str.length() == 0)) {
                return (String) CollectionsJVM.m4216a((Iterable) StringsKt__StringsKt.m3686a((CharSequence) this.vod_keywords, new String[]{","}, false, 0, 6, (Object) null)).get(0);
            }
        }
        String b = RandomKeywords.m14654b();
        Intrinsics.m3926b(b, "get()");
        return b;
    }

    @NotNull
    public final String getVideoUrl() {
        return Intrinsics.m3930a(AppConst.MDConfig.f28849j, (Object) this.vod_url);
    }

    @Nullable
    public final String getVod_keywords() {
        return this.vod_keywords;
    }

    @NotNull
    public final String getVod_length() {
        return this.vod_length;
    }

    @NotNull
    public final String getVod_name() {
        return this.vod_name;
    }

    @NotNull
    public final String getVod_pic() {
        return this.vod_pic;
    }

    @NotNull
    public final String getVod_url() {
        return this.vod_url;
    }

    public final int getVoid_id() {
        return this.void_id;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.void_id).hashCode();
        int hashCode2 = ((hashCode * 31) + this.vod_name.hashCode()) * 31;
        String str = this.vod_keywords;
        return ((((((hashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.vod_pic.hashCode()) * 31) + this.vod_url.hashCode()) * 31) + this.vod_length.hashCode();
    }

    @NotNull
    public String toString() {
        return "MDVideo(void_id=" + this.void_id + ", vod_name=" + this.vod_name + ", vod_keywords=" + ((Object) this.vod_keywords) + ", vod_pic=" + this.vod_pic + ", vod_url=" + this.vod_url + ", vod_length=" + this.vod_length + ')';
    }
}
