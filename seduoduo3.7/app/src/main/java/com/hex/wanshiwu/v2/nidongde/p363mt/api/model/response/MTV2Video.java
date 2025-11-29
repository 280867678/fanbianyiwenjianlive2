package com.hex.wanshiwu.v2.nidongde.p363mt.api.model.response;

import com.hex.wanshiwu.v2.config.RandomKeywords;
import kotlin.collections.CollectionsJVM;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MTV2Video.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.mt.api.model.response.MTV2Video */
/* loaded from: classes2.dex */
public final class MTV2Video {
    @NotNull
    public final String vod_class;
    @NotNull
    public final String vod_name;
    @NotNull
    public final String vod_pic;
    @NotNull
    public final String vod_play_url;
    public final int void_id;

    public MTV2Video(int i, @NotNull String vod_name, @NotNull String vod_pic, @NotNull String vod_play_url, @NotNull String vod_class) {
        Intrinsics.m3923c(vod_name, "vod_name");
        Intrinsics.m3923c(vod_pic, "vod_pic");
        Intrinsics.m3923c(vod_play_url, "vod_play_url");
        Intrinsics.m3923c(vod_class, "vod_class");
        this.void_id = i;
        this.vod_name = vod_name;
        this.vod_pic = vod_pic;
        this.vod_play_url = vod_play_url;
        this.vod_class = vod_class;
    }

    public static /* synthetic */ MTV2Video copy$default(MTV2Video mTV2Video, int i, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = mTV2Video.void_id;
        }
        if ((i2 & 2) != 0) {
            str = mTV2Video.vod_name;
        }
        String str5 = str;
        if ((i2 & 4) != 0) {
            str2 = mTV2Video.vod_pic;
        }
        String str6 = str2;
        if ((i2 & 8) != 0) {
            str3 = mTV2Video.vod_play_url;
        }
        String str7 = str3;
        if ((i2 & 16) != 0) {
            str4 = mTV2Video.vod_class;
        }
        return mTV2Video.copy(i, str5, str6, str7, str4);
    }

    public final int component1() {
        return this.void_id;
    }

    @NotNull
    public final String component2() {
        return this.vod_name;
    }

    @NotNull
    public final String component3() {
        return this.vod_pic;
    }

    @NotNull
    public final String component4() {
        return this.vod_play_url;
    }

    @NotNull
    public final String component5() {
        return this.vod_class;
    }

    @NotNull
    public final MTV2Video copy(int i, @NotNull String vod_name, @NotNull String vod_pic, @NotNull String vod_play_url, @NotNull String vod_class) {
        Intrinsics.m3923c(vod_name, "vod_name");
        Intrinsics.m3923c(vod_pic, "vod_pic");
        Intrinsics.m3923c(vod_play_url, "vod_play_url");
        Intrinsics.m3923c(vod_class, "vod_class");
        return new MTV2Video(i, vod_name, vod_pic, vod_play_url, vod_class);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MTV2Video)) {
            return false;
        }
        MTV2Video mTV2Video = (MTV2Video) obj;
        return this.void_id == mTV2Video.void_id && Intrinsics.m3933a((Object) this.vod_name, (Object) mTV2Video.vod_name) && Intrinsics.m3933a((Object) this.vod_pic, (Object) mTV2Video.vod_pic) && Intrinsics.m3933a((Object) this.vod_play_url, (Object) mTV2Video.vod_play_url) && Intrinsics.m3933a((Object) this.vod_class, (Object) mTV2Video.vod_class);
    }

    @NotNull
    public final String getKw() {
        if (!(this.vod_class.length() == 0)) {
            return (String) CollectionsJVM.m4216a((Iterable) StringsKt__StringsKt.m3686a((CharSequence) this.vod_class, new String[]{","}, false, 0, 6, (Object) null)).get(0);
        }
        String b = RandomKeywords.m14654b();
        Intrinsics.m3926b(b, "{\n                RandomKeywords.get()\n            }");
        return b;
    }

    @NotNull
    public final String getVod_class() {
        return this.vod_class;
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
    public final String getVod_play_url() {
        return this.vod_play_url;
    }

    public final int getVoid_id() {
        return this.void_id;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.void_id).hashCode();
        return (((((((hashCode * 31) + this.vod_name.hashCode()) * 31) + this.vod_pic.hashCode()) * 31) + this.vod_play_url.hashCode()) * 31) + this.vod_class.hashCode();
    }

    @NotNull
    public String toString() {
        return "MTV2Video(void_id=" + this.void_id + ", vod_name=" + this.vod_name + ", vod_pic=" + this.vod_pic + ", vod_play_url=" + this.vod_play_url + ", vod_class=" + this.vod_class + ')';
    }
}
