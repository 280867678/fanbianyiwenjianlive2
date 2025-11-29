package com.qq.ssw.v2.nidongde.yingtao.api.model.response;

import java.util.ArrayList;
import java.util.List;
import tencent.p127dc.C1564x0;
import tencent.p127dc.RandomKeywords;
import tencent.p331js.RxJavaPlugins;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: YTVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.yingtao.api.model.response.YTVideo */
/* loaded from: classes.dex */
public final class YTVideo {
    private final List<YTActress> actress;
    private final String cover;

    /* renamed from: id */
    private final int f3088id;
    private final String length;
    private final List<YTVideoPlayUrl> play;
    private final List<YTActress> tags;
    private final String title;

    public YTVideo(int i, String str, String str2, String str3, List<YTActress> list, List<YTActress> list2, List<YTVideoPlayUrl> list3) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "cover");
        C5964j.m2153e(str3, "length");
        C5964j.m2153e(list, "actress");
        C5964j.m2153e(list2, "tags");
        C5964j.m2153e(list3, "play");
        this.f3088id = i;
        this.title = str;
        this.cover = str2;
        this.length = str3;
        this.actress = list;
        this.tags = list2;
        this.play = list3;
    }

    public static /* synthetic */ YTVideo copy$default(YTVideo yTVideo, int i, String str, String str2, String str3, List list, List list2, List list3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = yTVideo.f3088id;
        }
        if ((i2 & 2) != 0) {
            str = yTVideo.title;
        }
        String str4 = str;
        if ((i2 & 4) != 0) {
            str2 = yTVideo.cover;
        }
        String str5 = str2;
        if ((i2 & 8) != 0) {
            str3 = yTVideo.length;
        }
        String str6 = str3;
        List<YTActress> list4 = list;
        if ((i2 & 16) != 0) {
            list4 = yTVideo.actress;
        }
        List list5 = list4;
        List<YTActress> list6 = list2;
        if ((i2 & 32) != 0) {
            list6 = yTVideo.tags;
        }
        List list7 = list6;
        List<YTVideoPlayUrl> list8 = list3;
        if ((i2 & 64) != 0) {
            list8 = yTVideo.play;
        }
        return yTVideo.copy(i, str4, str5, str6, list5, list7, list8);
    }

    private final String extractVideoUrl(String str) {
        C5964j.m2153e(str, "<this>");
        C5964j.m2153e("http", "prefix");
        if (str.startsWith("http")) {
            return str;
        }
        return C1564x0.f7781f + '/' + str;
    }

    public final int component1() {
        return this.f3088id;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.cover;
    }

    public final String component4() {
        return this.length;
    }

    public final List<YTActress> component5() {
        return this.actress;
    }

    public final List<YTActress> component6() {
        return this.tags;
    }

    public final List<YTVideoPlayUrl> component7() {
        return this.play;
    }

    public final YTVideo copy(int i, String str, String str2, String str3, List<YTActress> list, List<YTActress> list2, List<YTVideoPlayUrl> list3) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "cover");
        C5964j.m2153e(str3, "length");
        C5964j.m2153e(list, "actress");
        C5964j.m2153e(list2, "tags");
        C5964j.m2153e(list3, "play");
        return new YTVideo(i, str, str2, str3, list, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YTVideo)) {
            return false;
        }
        YTVideo yTVideo = (YTVideo) obj;
        return this.f3088id == yTVideo.f3088id && C5964j.m2157a(this.title, yTVideo.title) && C5964j.m2157a(this.cover, yTVideo.cover) && C5964j.m2157a(this.length, yTVideo.length) && C5964j.m2157a(this.actress, yTVideo.actress) && C5964j.m2157a(this.tags, yTVideo.tags) && C5964j.m2157a(this.play, yTVideo.play);
    }

    public final List<YTActress> getActress() {
        return this.actress;
    }

    public final String getCover() {
        return this.cover;
    }

    public final int getId() {
        return this.f3088id;
    }

    public final String getImg() {
        return C1564x0.f7780e + '/' + this.cover;
    }

    public final String getKw() {
        if (!this.tags.isEmpty()) {
            return ((YTActress) ((ArrayList) RxJavaPlugins.m7677n(this.tags)).get(0)).getTitle();
        }
        String b = RandomKeywords.m9085b();
        C5964j.m2154d(b, "get()");
        return b;
    }

    public final String getLength() {
        return this.length;
    }

    public final List<YTVideoPlayUrl> getPlay() {
        return this.play;
    }

    public final String getPlayUrl() {
        return this.play.isEmpty() ? "" : extractVideoUrl(this.play.get(0).getUrl());
    }

    public final List<YTActress> getTags() {
        return this.tags;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.play.hashCode() + outline.m3632d0(this.tags, outline.m3632d0(this.actress, outline.m3647S(this.length, outline.m3647S(this.cover, outline.m3647S(this.title, Integer.hashCode(this.f3088id) * 31, 31), 31), 31), 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("YTVideo(id=");
        T.append(this.f3088id);
        T.append(", title=");
        T.append(this.title);
        T.append(", cover=");
        T.append(this.cover);
        T.append(", length=");
        T.append(this.length);
        T.append(", actress=");
        T.append(this.actress);
        T.append(", tags=");
        T.append(this.tags);
        T.append(", play=");
        return outline.m3651O(T, this.play, ')');
    }
}
