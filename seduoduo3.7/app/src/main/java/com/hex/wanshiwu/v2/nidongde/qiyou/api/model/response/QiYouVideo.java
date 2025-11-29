package com.hex.wanshiwu.v2.nidongde.qiyou.api.model.response;

import com.hex.wanshiwu.v2.config.AppConst;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: QiYouVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.qiyou.api.model.response.QiYouVideo */
/* loaded from: classes2.dex */
public final class QiYouVideo {
    @NotNull
    public final String durationStr;

    /* renamed from: id */
    public final int f31138id;
    public final int isfree;
    @NotNull
    public final String playUrl;
    @NotNull
    public final String thumbImg;
    @NotNull
    public final String title;
    @NotNull
    public final String type;

    public QiYouVideo(int i, @NotNull String type, @NotNull String playUrl, @NotNull String thumbImg, @NotNull String durationStr, @NotNull String title, int i2) {
        Intrinsics.m3923c(type, "type");
        Intrinsics.m3923c(playUrl, "playUrl");
        Intrinsics.m3923c(thumbImg, "thumbImg");
        Intrinsics.m3923c(durationStr, "durationStr");
        Intrinsics.m3923c(title, "title");
        this.f31138id = i;
        this.type = type;
        this.playUrl = playUrl;
        this.thumbImg = thumbImg;
        this.durationStr = durationStr;
        this.title = title;
        this.isfree = i2;
    }

    public static /* synthetic */ QiYouVideo copy$default(QiYouVideo qiYouVideo, int i, String str, String str2, String str3, String str4, String str5, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = qiYouVideo.f31138id;
        }
        if ((i3 & 2) != 0) {
            str = qiYouVideo.type;
        }
        String str6 = str;
        if ((i3 & 4) != 0) {
            str2 = qiYouVideo.playUrl;
        }
        String str7 = str2;
        if ((i3 & 8) != 0) {
            str3 = qiYouVideo.thumbImg;
        }
        String str8 = str3;
        if ((i3 & 16) != 0) {
            str4 = qiYouVideo.durationStr;
        }
        String str9 = str4;
        if ((i3 & 32) != 0) {
            str5 = qiYouVideo.title;
        }
        String str10 = str5;
        if ((i3 & 64) != 0) {
            i2 = qiYouVideo.isfree;
        }
        return qiYouVideo.copy(i, str6, str7, str8, str9, str10, i2);
    }

    public final int component1() {
        return this.f31138id;
    }

    @NotNull
    public final String component2() {
        return this.type;
    }

    @NotNull
    public final String component3() {
        return this.playUrl;
    }

    @NotNull
    public final String component4() {
        return this.thumbImg;
    }

    @NotNull
    public final String component5() {
        return this.durationStr;
    }

    @NotNull
    public final String component6() {
        return this.title;
    }

    public final int component7() {
        return this.isfree;
    }

    @NotNull
    public final QiYouVideo copy(int i, @NotNull String type, @NotNull String playUrl, @NotNull String thumbImg, @NotNull String durationStr, @NotNull String title, int i2) {
        Intrinsics.m3923c(type, "type");
        Intrinsics.m3923c(playUrl, "playUrl");
        Intrinsics.m3923c(thumbImg, "thumbImg");
        Intrinsics.m3923c(durationStr, "durationStr");
        Intrinsics.m3923c(title, "title");
        return new QiYouVideo(i, type, playUrl, thumbImg, durationStr, title, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QiYouVideo)) {
            return false;
        }
        QiYouVideo qiYouVideo = (QiYouVideo) obj;
        return this.f31138id == qiYouVideo.f31138id && Intrinsics.m3933a((Object) this.type, (Object) qiYouVideo.type) && Intrinsics.m3933a((Object) this.playUrl, (Object) qiYouVideo.playUrl) && Intrinsics.m3933a((Object) this.thumbImg, (Object) qiYouVideo.thumbImg) && Intrinsics.m3933a((Object) this.durationStr, (Object) qiYouVideo.durationStr) && Intrinsics.m3933a((Object) this.title, (Object) qiYouVideo.title) && this.isfree == qiYouVideo.isfree;
    }

    public final boolean getCanPlay() {
        return this.isfree != 0;
    }

    @NotNull
    public final String getDurationStr() {
        return this.durationStr;
    }

    public final int getId() {
        return this.f31138id;
    }

    @NotNull
    public final String getImgUrl() {
        String str = AppConst.QiYouConfig.f28891e;
        String str2 = this.thumbImg;
        int a = StringsKt__StringsKt.m3694a((CharSequence) str2, "/", 10, false, 4, (Object) null);
        if (str2 != null) {
            String substring = str2.substring(a);
            Intrinsics.m3926b(substring, "(this as java.lang.String).substring(startIndex)");
            return Intrinsics.m3930a(str, (Object) substring);
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public final int getIsfree() {
        return this.isfree;
    }

    @NotNull
    public final String getPlayUrl() {
        return this.playUrl;
    }

    @NotNull
    public final String getThumbImg() {
        return this.thumbImg;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        hashCode = Integer.valueOf(this.f31138id).hashCode();
        hashCode2 = Integer.valueOf(this.isfree).hashCode();
        return (((((((((((hashCode * 31) + this.type.hashCode()) * 31) + this.playUrl.hashCode()) * 31) + this.thumbImg.hashCode()) * 31) + this.durationStr.hashCode()) * 31) + this.title.hashCode()) * 31) + hashCode2;
    }

    @NotNull
    public String toString() {
        return "QiYouVideo(id=" + this.f31138id + ", type=" + this.type + ", playUrl=" + this.playUrl + ", thumbImg=" + this.thumbImg + ", durationStr=" + this.durationStr + ", title=" + this.title + ", isfree=" + this.isfree + ')';
    }
}
