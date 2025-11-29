package com.qq.ssw.v2.nidongde.p012ks.api.model.response;

import java.util.ArrayList;
import java.util.List;
import tencent.p127dc.RandomKeywords;
import tencent.p331js.RxJavaPlugins;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: KSVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.ks.api.model.response.KSVideo */
/* loaded from: classes.dex */
public final class KSVideo {
    private final int coins;
    private final String durationStr;
    private final boolean hasLongVideo;

    /* renamed from: id */
    private final int f2787id;
    private int is_ad;
    private final int like;
    private final String playURL;
    private final List<String> tags;
    private final String thumbImg;
    private final String title;
    private final KSUser user;
    private int videoPage;

    public KSVideo(int i, String str, int i2, String str2, List<String> list, String str3, String str4, boolean z, int i3, KSUser kSUser, int i4, int i5) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "durationStr");
        C5964j.m2153e(list, "tags");
        C5964j.m2153e(str3, "thumbImg");
        C5964j.m2153e(str4, "playURL");
        this.f2787id = i;
        this.title = str;
        this.like = i2;
        this.durationStr = str2;
        this.tags = list;
        this.thumbImg = str3;
        this.playURL = str4;
        this.hasLongVideo = z;
        this.coins = i3;
        this.user = kSUser;
        this.videoPage = i4;
        this.is_ad = i5;
    }

    public final int component1() {
        return this.f2787id;
    }

    public final KSUser component10() {
        return this.user;
    }

    public final int component11() {
        return this.videoPage;
    }

    public final int component12() {
        return this.is_ad;
    }

    public final String component2() {
        return this.title;
    }

    public final int component3() {
        return this.like;
    }

    public final String component4() {
        return this.durationStr;
    }

    public final List<String> component5() {
        return this.tags;
    }

    public final String component6() {
        return this.thumbImg;
    }

    public final String component7() {
        return this.playURL;
    }

    public final boolean component8() {
        return this.hasLongVideo;
    }

    public final int component9() {
        return this.coins;
    }

    public final KSVideo copy(int i, String str, int i2, String str2, List<String> list, String str3, String str4, boolean z, int i3, KSUser kSUser, int i4, int i5) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "durationStr");
        C5964j.m2153e(list, "tags");
        C5964j.m2153e(str3, "thumbImg");
        C5964j.m2153e(str4, "playURL");
        return new KSVideo(i, str, i2, str2, list, str3, str4, z, i3, kSUser, i4, i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KSVideo)) {
            return false;
        }
        KSVideo kSVideo = (KSVideo) obj;
        return this.f2787id == kSVideo.f2787id && C5964j.m2157a(this.title, kSVideo.title) && this.like == kSVideo.like && C5964j.m2157a(this.durationStr, kSVideo.durationStr) && C5964j.m2157a(this.tags, kSVideo.tags) && C5964j.m2157a(this.thumbImg, kSVideo.thumbImg) && C5964j.m2157a(this.playURL, kSVideo.playURL) && this.hasLongVideo == kSVideo.hasLongVideo && this.coins == kSVideo.coins && C5964j.m2157a(this.user, kSVideo.user) && this.videoPage == kSVideo.videoPage && this.is_ad == kSVideo.is_ad;
    }

    public final boolean getCanPlayLongVideo() {
        return this.hasLongVideo && this.coins == 0;
    }

    public final int getCoins() {
        return this.coins;
    }

    public final String getDurationStr() {
        return this.durationStr;
    }

    public final boolean getHasLongVideo() {
        return this.hasLongVideo;
    }

    public final int getId() {
        return this.f2787id;
    }

    public final String getKw() {
        if (!this.tags.isEmpty()) {
            return (String) ((ArrayList) RxJavaPlugins.m7677n(this.tags)).get(0);
        }
        String b = RandomKeywords.m9085b();
        C5964j.m2154d(b, "get()");
        return b;
    }

    public final int getLike() {
        return this.like;
    }

    public final String getPlayURL() {
        return this.playURL;
    }

    public final List<String> getTags() {
        return this.tags;
    }

    public final String getThumbImg() {
        return this.thumbImg;
    }

    public final String getTitle() {
        return this.title;
    }

    public final KSUser getUser() {
        return this.user;
    }

    public final int getVideoPage() {
        return this.videoPage;
    }

    public final String getVideoUrl() {
        return this.coins != 0 ? this.playURL : "";
    }

    public int hashCode() {
        int S = outline.m3647S(this.playURL, outline.m3647S(this.thumbImg, outline.m3632d0(this.tags, outline.m3647S(this.durationStr, outline.m3637b(this.like, outline.m3647S(this.title, Integer.hashCode(this.f2787id) * 31, 31), 31), 31), 31), 31), 31);
        boolean z = this.hasLongVideo;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        int b = outline.m3637b(this.coins, (S + i) * 31, 31);
        KSUser kSUser = this.user;
        return Integer.hashCode(this.is_ad) + outline.m3637b(this.videoPage, (b + (kSUser == null ? 0 : kSUser.hashCode())) * 31, 31);
    }

    public final int is_ad() {
        return this.is_ad;
    }

    public final void setVideoPage(int i) {
        this.videoPage = i;
    }

    public final void set_ad(int i) {
        this.is_ad = i;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("KSVideo(id=");
        T.append(this.f2787id);
        T.append(", title=");
        T.append(this.title);
        T.append(", like=");
        T.append(this.like);
        T.append(", durationStr=");
        T.append(this.durationStr);
        T.append(", tags=");
        T.append(this.tags);
        T.append(", thumbImg=");
        T.append(this.thumbImg);
        T.append(", playURL=");
        T.append(this.playURL);
        T.append(", hasLongVideo=");
        T.append(this.hasLongVideo);
        T.append(", coins=");
        T.append(this.coins);
        T.append(", user=");
        T.append(this.user);
        T.append(", videoPage=");
        T.append(this.videoPage);
        T.append(", is_ad=");
        return outline.m3658H(T, this.is_ad, ')');
    }

    public /* synthetic */ KSVideo(int i, String str, int i2, String str2, List list, String str3, String str4, boolean z, int i3, KSUser kSUser, int i4, int i5, int i6, DefaultConstructorMarker fVar) {
        this(i, str, i2, str2, list, str3, str4, z, i3, kSUser, (i6 & 1024) != 0 ? -1 : i4, (i6 & 2048) != 0 ? 0 : i5);
    }
}
