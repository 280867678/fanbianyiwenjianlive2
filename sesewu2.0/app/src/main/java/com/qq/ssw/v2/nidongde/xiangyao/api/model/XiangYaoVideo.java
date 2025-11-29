package com.qq.ssw.v2.nidongde.xiangyao.api.model;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: XiangYaoVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiangyao.api.model.XiangYaoVideo */
/* loaded from: classes.dex */
public final class XiangYaoVideo {
    private final String avatar;
    private final String cover;

    /* renamed from: id */
    private final int f3031id;
    private final String nickname;
    private final String play_url;
    private final List<XiangYaoTag> tags;
    private final String title;
    private final int user_id;
    private int videoPage;

    public XiangYaoVideo(int i, int i2, String str, String str2, String str3, List<XiangYaoTag> list, String str4, int i3, String str5) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "cover");
        C5964j.m2153e(str3, "play_url");
        C5964j.m2153e(list, "tags");
        C5964j.m2153e(str4, "avatar");
        C5964j.m2153e(str5, "nickname");
        this.f3031id = i;
        this.user_id = i2;
        this.title = str;
        this.cover = str2;
        this.play_url = str3;
        this.tags = list;
        this.avatar = str4;
        this.videoPage = i3;
        this.nickname = str5;
    }

    public final int component1() {
        return this.f3031id;
    }

    public final int component2() {
        return this.user_id;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.cover;
    }

    public final String component5() {
        return this.play_url;
    }

    public final List<XiangYaoTag> component6() {
        return this.tags;
    }

    public final String component7() {
        return this.avatar;
    }

    public final int component8() {
        return this.videoPage;
    }

    public final String component9() {
        return this.nickname;
    }

    public final XiangYaoVideo copy(int i, int i2, String str, String str2, String str3, List<XiangYaoTag> list, String str4, int i3, String str5) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "cover");
        C5964j.m2153e(str3, "play_url");
        C5964j.m2153e(list, "tags");
        C5964j.m2153e(str4, "avatar");
        C5964j.m2153e(str5, "nickname");
        return new XiangYaoVideo(i, i2, str, str2, str3, list, str4, i3, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XiangYaoVideo)) {
            return false;
        }
        XiangYaoVideo xiangYaoVideo = (XiangYaoVideo) obj;
        return this.f3031id == xiangYaoVideo.f3031id && this.user_id == xiangYaoVideo.user_id && C5964j.m2157a(this.title, xiangYaoVideo.title) && C5964j.m2157a(this.cover, xiangYaoVideo.cover) && C5964j.m2157a(this.play_url, xiangYaoVideo.play_url) && C5964j.m2157a(this.tags, xiangYaoVideo.tags) && C5964j.m2157a(this.avatar, xiangYaoVideo.avatar) && this.videoPage == xiangYaoVideo.videoPage && C5964j.m2157a(this.nickname, xiangYaoVideo.nickname);
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getCover() {
        return this.cover;
    }

    public final int getId() {
        return this.f3031id;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getPlay_url() {
        return this.play_url;
    }

    public final List<XiangYaoTag> getTags() {
        return this.tags;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getUser_id() {
        return this.user_id;
    }

    public final int getVideoPage() {
        return this.videoPage;
    }

    public int hashCode() {
        return this.nickname.hashCode() + outline.m3637b(this.videoPage, outline.m3647S(this.avatar, outline.m3632d0(this.tags, outline.m3647S(this.play_url, outline.m3647S(this.cover, outline.m3647S(this.title, outline.m3637b(this.user_id, Integer.hashCode(this.f3031id) * 31, 31), 31), 31), 31), 31), 31), 31);
    }

    public final void setVideoPage(int i) {
        this.videoPage = i;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("XiangYaoVideo(id=");
        T.append(this.f3031id);
        T.append(", user_id=");
        T.append(this.user_id);
        T.append(", title=");
        T.append(this.title);
        T.append(", cover=");
        T.append(this.cover);
        T.append(", play_url=");
        T.append(this.play_url);
        T.append(", tags=");
        T.append(this.tags);
        T.append(", avatar=");
        T.append(this.avatar);
        T.append(", videoPage=");
        T.append(this.videoPage);
        T.append(", nickname=");
        return outline.m3654L(T, this.nickname, ')');
    }

    public /* synthetic */ XiangYaoVideo(int i, int i2, String str, String str2, String str3, List list, String str4, int i3, String str5, int i4, DefaultConstructorMarker fVar) {
        this(i, i2, str, str2, str3, list, str4, (i4 & RecyclerView.AbstractC0155d0.FLAG_IGNORE) != 0 ? -1 : i3, str5);
    }
}
