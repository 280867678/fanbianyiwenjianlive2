package com.qq.ssw.v2.nidongde.lsj.api.model.response;

import java.util.ArrayList;
import java.util.List;
import tencent.p127dc.C1547p;
import tencent.p127dc.RandomKeywords;
import tencent.p331js.RxJavaPlugins;
import tencent.p486os.C4211b;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: LSJVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJVideo */
/* loaded from: classes.dex */
public final class LSJVideo {
    private final List<String> coverImg;
    private final int fakeLikes;

    /* renamed from: id */
    private final String f2830id;
    private final List<String> tagTitles;
    private final List<Integer> tags;
    private final String title;
    private final int videoId;
    private final String videoUrl;

    public LSJVideo(String str, int i, String str2, String str3, int i2, List<String> list, List<String> list2, List<Integer> list3) {
        C5964j.m2153e(str, "id");
        C5964j.m2153e(str2, "title");
        C5964j.m2153e(str3, "videoUrl");
        C5964j.m2153e(list, "coverImg");
        C5964j.m2153e(list3, "tags");
        this.f2830id = str;
        this.videoId = i;
        this.title = str2;
        this.videoUrl = str3;
        this.fakeLikes = i2;
        this.coverImg = list;
        this.tagTitles = list2;
        this.tags = list3;
    }

    public final String component1() {
        return this.f2830id;
    }

    public final int component2() {
        return this.videoId;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.videoUrl;
    }

    public final int component5() {
        return this.fakeLikes;
    }

    public final List<String> component6() {
        return this.coverImg;
    }

    public final List<String> component7() {
        return this.tagTitles;
    }

    public final List<Integer> component8() {
        return this.tags;
    }

    public final LSJVideo copy(String str, int i, String str2, String str3, int i2, List<String> list, List<String> list2, List<Integer> list3) {
        C5964j.m2153e(str, "id");
        C5964j.m2153e(str2, "title");
        C5964j.m2153e(str3, "videoUrl");
        C5964j.m2153e(list, "coverImg");
        C5964j.m2153e(list3, "tags");
        return new LSJVideo(str, i, str2, str3, i2, list, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LSJVideo)) {
            return false;
        }
        LSJVideo lSJVideo = (LSJVideo) obj;
        return C5964j.m2157a(this.f2830id, lSJVideo.f2830id) && this.videoId == lSJVideo.videoId && C5964j.m2157a(this.title, lSJVideo.title) && C5964j.m2157a(this.videoUrl, lSJVideo.videoUrl) && this.fakeLikes == lSJVideo.fakeLikes && C5964j.m2157a(this.coverImg, lSJVideo.coverImg) && C5964j.m2157a(this.tagTitles, lSJVideo.tagTitles) && C5964j.m2157a(this.tags, lSJVideo.tags);
    }

    public final List<String> getCoverImg() {
        return this.coverImg;
    }

    public final int getFakeLikes() {
        return this.fakeLikes;
    }

    public final String getId() {
        return this.f2830id;
    }

    public final String getKw() {
        List<String> list = this.tagTitles;
        if (list != null && (!list.isEmpty())) {
            return (String) ((ArrayList) RxJavaPlugins.m7677n(this.tagTitles)).get(0);
        }
        String b = RandomKeywords.m9085b();
        C5964j.m2154d(b, "get()");
        return b;
    }

    public final String getPlayUrl() {
        return C1547p.f7682i + "/api/m3u8/decode?path=" + this.videoUrl;
    }

    public final List<String> getTagTitles() {
        return this.tagTitles;
    }

    public final List<Integer> getTags() {
        return this.tags;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getVideoId() {
        return this.videoId;
    }

    public final String getVideoImg() {
        StringBuilder T = outline.m3646T("LSJ_IMG:");
        T.append((Object) C1547p.f7679f);
        T.append('/');
        T.append(C4211b.m5269b(this.coverImg));
        T.append("?m=1&w=600");
        return T.toString();
    }

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public int hashCode() {
        int d0 = outline.m3632d0(this.coverImg, outline.m3637b(this.fakeLikes, outline.m3647S(this.videoUrl, outline.m3647S(this.title, outline.m3637b(this.videoId, this.f2830id.hashCode() * 31, 31), 31), 31), 31), 31);
        List<String> list = this.tagTitles;
        return this.tags.hashCode() + ((d0 + (list == null ? 0 : list.hashCode())) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("LSJVideo(id=");
        T.append(this.f2830id);
        T.append(", videoId=");
        T.append(this.videoId);
        T.append(", title=");
        T.append(this.title);
        T.append(", videoUrl=");
        T.append(this.videoUrl);
        T.append(", fakeLikes=");
        T.append(this.fakeLikes);
        T.append(", coverImg=");
        T.append(this.coverImg);
        T.append(", tagTitles=");
        T.append(this.tagTitles);
        T.append(", tags=");
        return outline.m3651O(T, this.tags, ')');
    }
}
