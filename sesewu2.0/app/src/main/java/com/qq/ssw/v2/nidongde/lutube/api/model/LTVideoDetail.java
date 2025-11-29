package com.qq.ssw.v2.nidongde.lutube.api.model;

import java.util.ArrayList;
import java.util.List;
import tencent.p127dc.C1535j;
import tencent.p127dc.C1551r;
import tencent.p127dc.C1565y;
import tencent.p127dc.RandomKeywords;
import tencent.p331js.RxJavaPlugins;
import tencent.p444nh.LSJUtil;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p723wh.LutubeHandler;

/* compiled from: LTVideoDetail.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lutube.api.model.LTVideoDetail */
/* loaded from: classes.dex */
public final class LTVideoDetail {
    private final String cover;
    private final String thumb;
    private final List<String> video_category;
    private final long video_duration;
    private final String video_id;
    private final String video_title;
    private final LTVideoUrl video_urls;

    public LTVideoDetail(String str, String str2, String str3, String str4, long j, List<String> list, LTVideoUrl lTVideoUrl) {
        C5964j.m2153e(str, "video_id");
        C5964j.m2153e(str2, "video_title");
        C5964j.m2153e(str3, "thumb");
        C5964j.m2153e(str4, "cover");
        C5964j.m2153e(lTVideoUrl, "video_urls");
        this.video_id = str;
        this.video_title = str2;
        this.thumb = str3;
        this.cover = str4;
        this.video_duration = j;
        this.video_category = list;
        this.video_urls = lTVideoUrl;
    }

    public final String component1() {
        return this.video_id;
    }

    public final String component2() {
        return this.video_title;
    }

    public final String component3() {
        return this.thumb;
    }

    public final String component4() {
        return this.cover;
    }

    public final long component5() {
        return this.video_duration;
    }

    public final List<String> component6() {
        return this.video_category;
    }

    public final LTVideoUrl component7() {
        return this.video_urls;
    }

    public final LTVideoDetail copy(String str, String str2, String str3, String str4, long j, List<String> list, LTVideoUrl lTVideoUrl) {
        C5964j.m2153e(str, "video_id");
        C5964j.m2153e(str2, "video_title");
        C5964j.m2153e(str3, "thumb");
        C5964j.m2153e(str4, "cover");
        C5964j.m2153e(lTVideoUrl, "video_urls");
        return new LTVideoDetail(str, str2, str3, str4, j, list, lTVideoUrl);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LTVideoDetail)) {
            return false;
        }
        LTVideoDetail lTVideoDetail = (LTVideoDetail) obj;
        return C5964j.m2157a(this.video_id, lTVideoDetail.video_id) && C5964j.m2157a(this.video_title, lTVideoDetail.video_title) && C5964j.m2157a(this.thumb, lTVideoDetail.thumb) && C5964j.m2157a(this.cover, lTVideoDetail.cover) && this.video_duration == lTVideoDetail.video_duration && C5964j.m2157a(this.video_category, lTVideoDetail.video_category) && C5964j.m2157a(this.video_urls, lTVideoDetail.video_urls);
    }

    public final String getCover() {
        return this.cover;
    }

    public final String getKw() {
        List<String> list = this.video_category;
        boolean z = false;
        Object obj = "";
        Object obj2 = obj;
        if (list != null) {
            obj2 = obj;
            if (!list.isEmpty()) {
                obj2 = ((ArrayList) RxJavaPlugins.m7677n(list)).get(0);
            }
        }
        if (((CharSequence) obj2).length() == 0) {
            z = true;
        }
        if (z) {
            obj2 = RandomKeywords.m9085b();
            C5964j.m2154d(obj2, "get()");
        }
        return (String) obj2;
    }

    public final String getThumb() {
        return this.thumb;
    }

    public final String getVideoUrl() {
        if (LSJUtil.m6737w()) {
            return this.video_urls.getHighUrl() + "&token=" + ((Object) C1535j.f7614e);
        }
        LutubeHandler bVar = LutubeHandler.f23749a;
        String str = LSJUtil.m6765A(LutubeHandler.f23750b) ? C1551r.f7695d : C1565y.f7788f;
        C5964j.m2154d(str, "BASE_VIDEO_URL");
        return C5964j.m2149i(str, this.video_urls.getHighUrl());
    }

    public final List<String> getVideo_category() {
        return this.video_category;
    }

    public final long getVideo_duration() {
        return this.video_duration;
    }

    public final String getVideo_id() {
        return this.video_id;
    }

    public final String getVideo_title() {
        return this.video_title;
    }

    public final LTVideoUrl getVideo_urls() {
        return this.video_urls;
    }

    public int hashCode() {
        int hashCode = (Long.hashCode(this.video_duration) + outline.m3647S(this.cover, outline.m3647S(this.thumb, outline.m3647S(this.video_title, this.video_id.hashCode() * 31, 31), 31), 31)) * 31;
        List<String> list = this.video_category;
        return this.video_urls.hashCode() + ((hashCode + (list == null ? 0 : list.hashCode())) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("LTVideoDetail(video_id=");
        T.append(this.video_id);
        T.append(", video_title=");
        T.append(this.video_title);
        T.append(", thumb=");
        T.append(this.thumb);
        T.append(", cover=");
        T.append(this.cover);
        T.append(", video_duration=");
        T.append(this.video_duration);
        T.append(", video_category=");
        T.append(this.video_category);
        T.append(", video_urls=");
        T.append(this.video_urls);
        T.append(')');
        return T.toString();
    }
}
