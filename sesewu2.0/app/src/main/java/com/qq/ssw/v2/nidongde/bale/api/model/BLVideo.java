package com.qq.ssw.v2.nidongde.bale.api.model;

import java.util.List;
import tencent.p049at.C0969e;
import tencent.p127dc.RandomKeywords;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: BLVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.bale.api.model.BLVideo */
/* loaded from: classes.dex */
public final class BLVideo {
    private final BLImage coverbase64;

    /* renamed from: id */
    private final int f2712id;
    private final String image;
    private final boolean isAd;
    private final int status;
    private final String tag;
    private final String title;
    private final String url;
    private final int views;
    private final int vip_only;

    public BLVideo(int i, String str, String str2, String str3, String str4, int i2, int i3, int i4, boolean z, BLImage bLImage) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C5964j.m2153e(str3, "image");
        C5964j.m2153e(bLImage, "coverbase64");
        this.f2712id = i;
        this.title = str;
        this.url = str2;
        this.image = str3;
        this.tag = str4;
        this.views = i2;
        this.vip_only = i3;
        this.status = i4;
        this.isAd = z;
        this.coverbase64 = bLImage;
    }

    public final int component1() {
        return this.f2712id;
    }

    public final BLImage component10() {
        return this.coverbase64;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.url;
    }

    public final String component4() {
        return this.image;
    }

    public final String component5() {
        return this.tag;
    }

    public final int component6() {
        return this.views;
    }

    public final int component7() {
        return this.vip_only;
    }

    public final int component8() {
        return this.status;
    }

    public final boolean component9() {
        return this.isAd;
    }

    public final BLVideo copy(int i, String str, String str2, String str3, String str4, int i2, int i3, int i4, boolean z, BLImage bLImage) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C5964j.m2153e(str3, "image");
        C5964j.m2153e(bLImage, "coverbase64");
        return new BLVideo(i, str, str2, str3, str4, i2, i3, i4, z, bLImage);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BLVideo)) {
            return false;
        }
        BLVideo bLVideo = (BLVideo) obj;
        return this.f2712id == bLVideo.f2712id && C5964j.m2157a(this.title, bLVideo.title) && C5964j.m2157a(this.url, bLVideo.url) && C5964j.m2157a(this.image, bLVideo.image) && C5964j.m2157a(this.tag, bLVideo.tag) && this.views == bLVideo.views && this.vip_only == bLVideo.vip_only && this.status == bLVideo.status && this.isAd == bLVideo.isAd && C5964j.m2157a(this.coverbase64, bLVideo.coverbase64);
    }

    public final BLImage getCoverbase64() {
        return this.coverbase64;
    }

    public final int getId() {
        return this.f2712id;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getKw() {
        String str = this.tag;
        if (str == null) {
            String b = RandomKeywords.m9085b();
            C5964j.m2154d(b, "get()");
            return b;
        }
        List p = C0969e.m9836p(str, new String[]{","}, false, 0, 6);
        if (!p.isEmpty()) {
            return (String) p.get(0);
        }
        String b2 = RandomKeywords.m9085b();
        C5964j.m2154d(b2, "get()");
        return b2;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public final int getViews() {
        return this.views;
    }

    public final int getVip_only() {
        return this.vip_only;
    }

    public int hashCode() {
        int S = outline.m3647S(this.image, outline.m3647S(this.url, outline.m3647S(this.title, Integer.hashCode(this.f2712id) * 31, 31), 31), 31);
        String str = this.tag;
        int b = outline.m3637b(this.status, outline.m3637b(this.vip_only, outline.m3637b(this.views, (S + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31);
        boolean z = this.isAd;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        return this.coverbase64.hashCode() + ((b + i) * 31);
    }

    public final boolean isAd() {
        return this.isAd;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("BLVideo(id=");
        T.append(this.f2712id);
        T.append(", title=");
        T.append(this.title);
        T.append(", url=");
        T.append(this.url);
        T.append(", image=");
        T.append(this.image);
        T.append(", tag=");
        T.append((Object) this.tag);
        T.append(", views=");
        T.append(this.views);
        T.append(", vip_only=");
        T.append(this.vip_only);
        T.append(", status=");
        T.append(this.status);
        T.append(", isAd=");
        T.append(this.isAd);
        T.append(", coverbase64=");
        T.append(this.coverbase64);
        T.append(')');
        return T.toString();
    }

    public /* synthetic */ BLVideo(int i, String str, String str2, String str3, String str4, int i2, int i3, int i4, boolean z, BLImage bLImage, int i5, DefaultConstructorMarker fVar) {
        this(i, str, str2, str3, str4, i2, i3, i4, (i5 & 256) != 0 ? false : z, bLImage);
    }
}
