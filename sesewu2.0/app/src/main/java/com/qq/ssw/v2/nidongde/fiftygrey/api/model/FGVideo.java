package com.qq.ssw.v2.nidongde.fiftygrey.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: FGVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGVideo */
/* loaded from: classes.dex */
public final class FGVideo {
    private final String count_play_str;
    private final String duration_str;

    /* renamed from: id */
    private final int f2749id;
    private final int isfree;
    private final int mv_type;
    private final String source_240;
    private final List<String> tags;
    private final String thumb_cover;
    private final String title;

    public FGVideo(int i, String str, int i2, List<String> list, String str2, int i3, String str3, String str4, String str5) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(list, "tags");
        C5964j.m2153e(str2, "thumb_cover");
        C5964j.m2153e(str3, "duration_str");
        C5964j.m2153e(str4, "count_play_str");
        C5964j.m2153e(str5, "source_240");
        this.f2749id = i;
        this.title = str;
        this.mv_type = i2;
        this.tags = list;
        this.thumb_cover = str2;
        this.isfree = i3;
        this.duration_str = str3;
        this.count_play_str = str4;
        this.source_240 = str5;
    }

    public final int component1() {
        return this.f2749id;
    }

    public final String component2() {
        return this.title;
    }

    public final int component3() {
        return this.mv_type;
    }

    public final List<String> component4() {
        return this.tags;
    }

    public final String component5() {
        return this.thumb_cover;
    }

    public final int component6() {
        return this.isfree;
    }

    public final String component7() {
        return this.duration_str;
    }

    public final String component8() {
        return this.count_play_str;
    }

    public final String component9() {
        return this.source_240;
    }

    public final FGVideo copy(int i, String str, int i2, List<String> list, String str2, int i3, String str3, String str4, String str5) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(list, "tags");
        C5964j.m2153e(str2, "thumb_cover");
        C5964j.m2153e(str3, "duration_str");
        C5964j.m2153e(str4, "count_play_str");
        C5964j.m2153e(str5, "source_240");
        return new FGVideo(i, str, i2, list, str2, i3, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FGVideo)) {
            return false;
        }
        FGVideo fGVideo = (FGVideo) obj;
        return this.f2749id == fGVideo.f2749id && C5964j.m2157a(this.title, fGVideo.title) && this.mv_type == fGVideo.mv_type && C5964j.m2157a(this.tags, fGVideo.tags) && C5964j.m2157a(this.thumb_cover, fGVideo.thumb_cover) && this.isfree == fGVideo.isfree && C5964j.m2157a(this.duration_str, fGVideo.duration_str) && C5964j.m2157a(this.count_play_str, fGVideo.count_play_str) && C5964j.m2157a(this.source_240, fGVideo.source_240);
    }

    public final String fetchKw() {
        return this.tags.isEmpty() ? "" : this.tags.get(0);
    }

    public final String getCount_play_str() {
        return this.count_play_str;
    }

    public final String getDuration_str() {
        return this.duration_str;
    }

    public final int getId() {
        return this.f2749id;
    }

    public final int getIsfree() {
        return this.isfree;
    }

    public final int getMv_type() {
        return this.mv_type;
    }

    public final String getSource_240() {
        return this.source_240;
    }

    public final List<String> getTags() {
        return this.tags;
    }

    public final String getThumb_cover() {
        return this.thumb_cover;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.source_240.hashCode() + outline.m3647S(this.count_play_str, outline.m3647S(this.duration_str, outline.m3637b(this.isfree, outline.m3647S(this.thumb_cover, outline.m3632d0(this.tags, outline.m3637b(this.mv_type, outline.m3647S(this.title, Integer.hashCode(this.f2749id) * 31, 31), 31), 31), 31), 31), 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("FGVideo(id=");
        T.append(this.f2749id);
        T.append(", title=");
        T.append(this.title);
        T.append(", mv_type=");
        T.append(this.mv_type);
        T.append(", tags=");
        T.append(this.tags);
        T.append(", thumb_cover=");
        T.append(this.thumb_cover);
        T.append(", isfree=");
        T.append(this.isfree);
        T.append(", duration_str=");
        T.append(this.duration_str);
        T.append(", count_play_str=");
        T.append(this.count_play_str);
        T.append(", source_240=");
        return outline.m3654L(T, this.source_240, ')');
    }
}
