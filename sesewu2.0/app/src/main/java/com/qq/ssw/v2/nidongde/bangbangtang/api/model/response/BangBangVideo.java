package com.qq.ssw.v2.nidongde.bangbangtang.api.model.response;

import tencent.p127dc.C1522d;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: BangBangVideoResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.bangbangtang.api.model.response.BangBangVideo */
/* loaded from: classes.dex */
public final class BangBangVideo {
    private final int category_id;
    private final int duration;
    private final int film_id;
    private final int play_count;
    private final String tag;
    private final String title;

    public BangBangVideo(int i, int i2, int i3, int i4, String str, String str2) {
        C5964j.m2153e(str, "tag");
        C5964j.m2153e(str2, "title");
        this.category_id = i;
        this.duration = i2;
        this.film_id = i3;
        this.play_count = i4;
        this.tag = str;
        this.title = str2;
    }

    public static /* synthetic */ BangBangVideo copy$default(BangBangVideo bangBangVideo, int i, int i2, int i3, int i4, String str, String str2, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = bangBangVideo.category_id;
        }
        if ((i5 & 2) != 0) {
            i2 = bangBangVideo.duration;
        }
        int i6 = i2;
        if ((i5 & 4) != 0) {
            i3 = bangBangVideo.film_id;
        }
        int i7 = i3;
        if ((i5 & 8) != 0) {
            i4 = bangBangVideo.play_count;
        }
        int i8 = i4;
        if ((i5 & 16) != 0) {
            str = bangBangVideo.tag;
        }
        String str3 = str;
        if ((i5 & 32) != 0) {
            str2 = bangBangVideo.title;
        }
        return bangBangVideo.copy(i, i6, i7, i8, str3, str2);
    }

    public final int component1() {
        return this.category_id;
    }

    public final int component2() {
        return this.duration;
    }

    public final int component3() {
        return this.film_id;
    }

    public final int component4() {
        return this.play_count;
    }

    public final String component5() {
        return this.tag;
    }

    public final String component6() {
        return this.title;
    }

    public final BangBangVideo copy(int i, int i2, int i3, int i4, String str, String str2) {
        C5964j.m2153e(str, "tag");
        C5964j.m2153e(str2, "title");
        return new BangBangVideo(i, i2, i3, i4, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BangBangVideo)) {
            return false;
        }
        BangBangVideo bangBangVideo = (BangBangVideo) obj;
        return this.category_id == bangBangVideo.category_id && this.duration == bangBangVideo.duration && this.film_id == bangBangVideo.film_id && this.play_count == bangBangVideo.play_count && C5964j.m2157a(this.tag, bangBangVideo.tag) && C5964j.m2157a(this.title, bangBangVideo.title);
    }

    public final int getCategory_id() {
        return this.category_id;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final int getFilm_id() {
        return this.film_id;
    }

    public final String getImgUrl() {
        StringBuilder sb = new StringBuilder();
        sb.append(C1522d.f7553e);
        String str = "BangBangTang220406:" + outline.m3656J(sb, this.film_id, ".d0");
        C5964j.m2154d(str, "pack(AppConst.BangBangTa…MG_URL + film_id + \".d0\")");
        return str;
    }

    public final int getPlay_count() {
        return this.play_count;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getTimeDuration() {
        return (this.duration / 60) + "分钟";
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getVideoUrl() {
        StringBuilder sb = new StringBuilder();
        sb.append(C1522d.f7554f);
        return outline.m3656J(sb, this.film_id, "_h.d1");
    }

    public int hashCode() {
        return this.title.hashCode() + outline.m3647S(this.tag, outline.m3637b(this.play_count, outline.m3637b(this.film_id, outline.m3637b(this.duration, Integer.hashCode(this.category_id) * 31, 31), 31), 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("BangBangVideo(category_id=");
        T.append(this.category_id);
        T.append(", duration=");
        T.append(this.duration);
        T.append(", film_id=");
        T.append(this.film_id);
        T.append(", play_count=");
        T.append(this.play_count);
        T.append(", tag=");
        T.append(this.tag);
        T.append(", title=");
        return outline.m3654L(T, this.title, ')');
    }
}
