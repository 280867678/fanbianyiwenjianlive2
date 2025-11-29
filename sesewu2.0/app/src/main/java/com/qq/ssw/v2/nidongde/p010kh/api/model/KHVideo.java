package com.qq.ssw.v2.nidongde.p010kh.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: KHVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kh.api.model.KHVideo */
/* loaded from: classes.dex */
public final class KHVideo {
    private final String channelId;
    private final String cover;
    private final String createTime;

    /* renamed from: id */
    private final String f2771id;
    private final List<KHVideoLabel> lableList;
    private final String times;
    private final String title;
    private final String url;
    private final String visits;

    public KHVideo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List<KHVideoLabel> list) {
        C5964j.m2153e(str, "channelId");
        C5964j.m2153e(str2, "cover");
        C5964j.m2153e(str3, "createTime");
        C5964j.m2153e(str4, "id");
        C5964j.m2153e(str5, "times");
        C5964j.m2153e(str6, "title");
        C5964j.m2153e(str7, "visits");
        C5964j.m2153e(str8, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        this.channelId = str;
        this.cover = str2;
        this.createTime = str3;
        this.f2771id = str4;
        this.times = str5;
        this.title = str6;
        this.visits = str7;
        this.url = str8;
        this.lableList = list;
    }

    public final String component1() {
        return this.channelId;
    }

    public final String component2() {
        return this.cover;
    }

    public final String component3() {
        return this.createTime;
    }

    public final String component4() {
        return this.f2771id;
    }

    public final String component5() {
        return this.times;
    }

    public final String component6() {
        return this.title;
    }

    public final String component7() {
        return this.visits;
    }

    public final String component8() {
        return this.url;
    }

    public final List<KHVideoLabel> component9() {
        return this.lableList;
    }

    public final KHVideo copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List<KHVideoLabel> list) {
        C5964j.m2153e(str, "channelId");
        C5964j.m2153e(str2, "cover");
        C5964j.m2153e(str3, "createTime");
        C5964j.m2153e(str4, "id");
        C5964j.m2153e(str5, "times");
        C5964j.m2153e(str6, "title");
        C5964j.m2153e(str7, "visits");
        C5964j.m2153e(str8, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        return new KHVideo(str, str2, str3, str4, str5, str6, str7, str8, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KHVideo)) {
            return false;
        }
        KHVideo kHVideo = (KHVideo) obj;
        return C5964j.m2157a(this.channelId, kHVideo.channelId) && C5964j.m2157a(this.cover, kHVideo.cover) && C5964j.m2157a(this.createTime, kHVideo.createTime) && C5964j.m2157a(this.f2771id, kHVideo.f2771id) && C5964j.m2157a(this.times, kHVideo.times) && C5964j.m2157a(this.title, kHVideo.title) && C5964j.m2157a(this.visits, kHVideo.visits) && C5964j.m2157a(this.url, kHVideo.url) && C5964j.m2157a(this.lableList, kHVideo.lableList);
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final String getCover() {
        return this.cover;
    }

    public final String getCreateTime() {
        return this.createTime;
    }

    public final String getId() {
        return this.f2771id;
    }

    public final List<KHVideoLabel> getLableList() {
        return this.lableList;
    }

    public final String getTimes() {
        return this.times;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getVisits() {
        return this.visits;
    }

    public int hashCode() {
        int S = outline.m3647S(this.url, outline.m3647S(this.visits, outline.m3647S(this.title, outline.m3647S(this.times, outline.m3647S(this.f2771id, outline.m3647S(this.createTime, outline.m3647S(this.cover, this.channelId.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31);
        List<KHVideoLabel> list = this.lableList;
        return S + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        StringBuilder T = outline.m3646T("KHVideo(channelId=");
        T.append(this.channelId);
        T.append(", cover=");
        T.append(this.cover);
        T.append(", createTime=");
        T.append(this.createTime);
        T.append(", id=");
        T.append(this.f2771id);
        T.append(", times=");
        T.append(this.times);
        T.append(", title=");
        T.append(this.title);
        T.append(", visits=");
        T.append(this.visits);
        T.append(", url=");
        T.append(this.url);
        T.append(", lableList=");
        return outline.m3651O(T, this.lableList, ')');
    }
}
