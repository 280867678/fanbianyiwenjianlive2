package com.qq.ssw.v2.nidongde.hongxing.api.model;

import java.util.List;
import tencent.p127dc.RandomKeywords;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: HXVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.hongxing.api.model.HXVideo */
/* loaded from: classes.dex */
public final class HXVideo {
    private final String duration;

    /* renamed from: id */
    private final int f2766id;
    private final String play_url;
    private final String score;
    private final String thumb;
    private final String title;
    private final List<String> video_tag;

    public HXVideo(String str, int i, String str2, String str3, String str4, String str5, List<String> list) {
        outline.m3608p0(str, "duration", str2, "score", str3, "title", str4, "thumb");
        this.duration = str;
        this.f2766id = i;
        this.score = str2;
        this.title = str3;
        this.thumb = str4;
        this.play_url = str5;
        this.video_tag = list;
    }

    public static /* synthetic */ HXVideo copy$default(HXVideo hXVideo, String str, int i, String str2, String str3, String str4, String str5, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = hXVideo.duration;
        }
        if ((i2 & 2) != 0) {
            i = hXVideo.f2766id;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            str2 = hXVideo.score;
        }
        String str6 = str2;
        if ((i2 & 8) != 0) {
            str3 = hXVideo.title;
        }
        String str7 = str3;
        if ((i2 & 16) != 0) {
            str4 = hXVideo.thumb;
        }
        String str8 = str4;
        if ((i2 & 32) != 0) {
            str5 = hXVideo.play_url;
        }
        String str9 = str5;
        List<String> list2 = list;
        if ((i2 & 64) != 0) {
            list2 = hXVideo.video_tag;
        }
        return hXVideo.copy(str, i3, str6, str7, str8, str9, list2);
    }

    public final String component1() {
        return this.duration;
    }

    public final int component2() {
        return this.f2766id;
    }

    public final String component3() {
        return this.score;
    }

    public final String component4() {
        return this.title;
    }

    public final String component5() {
        return this.thumb;
    }

    public final String component6() {
        return this.play_url;
    }

    public final List<String> component7() {
        return this.video_tag;
    }

    public final HXVideo copy(String str, int i, String str2, String str3, String str4, String str5, List<String> list) {
        C5964j.m2153e(str, "duration");
        C5964j.m2153e(str2, "score");
        C5964j.m2153e(str3, "title");
        C5964j.m2153e(str4, "thumb");
        return new HXVideo(str, i, str2, str3, str4, str5, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HXVideo)) {
            return false;
        }
        HXVideo hXVideo = (HXVideo) obj;
        return C5964j.m2157a(this.duration, hXVideo.duration) && this.f2766id == hXVideo.f2766id && C5964j.m2157a(this.score, hXVideo.score) && C5964j.m2157a(this.title, hXVideo.title) && C5964j.m2157a(this.thumb, hXVideo.thumb) && C5964j.m2157a(this.play_url, hXVideo.play_url) && C5964j.m2157a(this.video_tag, hXVideo.video_tag);
    }

    public final String getDuration() {
        return this.duration;
    }

    public final int getId() {
        return this.f2766id;
    }

    public final String getKw() {
        List<String> list = this.video_tag;
        if (list != null && !list.isEmpty()) {
            return this.video_tag.get(0);
        }
        String b = RandomKeywords.m9085b();
        C5964j.m2154d(b, "get()");
        return b;
    }

    public final String getPlay_url() {
        return this.play_url;
    }

    public final String getScore() {
        return this.score;
    }

    public final String getThumb() {
        return this.thumb;
    }

    public final String getTitle() {
        return this.title;
    }

    public final List<String> getVideo_tag() {
        return this.video_tag;
    }

    public int hashCode() {
        int S = outline.m3647S(this.thumb, outline.m3647S(this.title, outline.m3647S(this.score, outline.m3637b(this.f2766id, this.duration.hashCode() * 31, 31), 31), 31), 31);
        String str = this.play_url;
        int i = 0;
        int hashCode = (S + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.video_tag;
        if (list != null) {
            i = list.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("HXVideo(duration=");
        T.append(this.duration);
        T.append(", id=");
        T.append(this.f2766id);
        T.append(", score=");
        T.append(this.score);
        T.append(", title=");
        T.append(this.title);
        T.append(", thumb=");
        T.append(this.thumb);
        T.append(", play_url=");
        T.append((Object) this.play_url);
        T.append(", video_tag=");
        return outline.m3651O(T, this.video_tag, ')');
    }
}
