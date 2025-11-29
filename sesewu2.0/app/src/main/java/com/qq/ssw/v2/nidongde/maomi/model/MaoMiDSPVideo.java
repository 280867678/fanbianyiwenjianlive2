package com.qq.ssw.v2.nidongde.maomi.model;

import androidx.recyclerview.widget.RecyclerView;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: MaoMiDSPResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.maomi.model.MaoMiDSPVideo */
/* loaded from: classes.dex */
public final class MaoMiDSPVideo {
    private final String content;

    /* renamed from: id */
    private final int f2878id;
    private final String title;
    private final MaoMiDSPUser user;
    private final int user_id;
    private final String video;
    private int videoPage;
    private final String video_img;

    public MaoMiDSPVideo(int i, int i2, String str, String str2, String str3, String str4, MaoMiDSPUser maoMiDSPUser, int i3) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "content");
        C5964j.m2153e(str4, "video_img");
        C5964j.m2153e(maoMiDSPUser, "user");
        this.f2878id = i;
        this.user_id = i2;
        this.title = str;
        this.content = str2;
        this.video = str3;
        this.video_img = str4;
        this.user = maoMiDSPUser;
        this.videoPage = i3;
    }

    public final int component1() {
        return this.f2878id;
    }

    public final int component2() {
        return this.user_id;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.content;
    }

    public final String component5() {
        return this.video;
    }

    public final String component6() {
        return this.video_img;
    }

    public final MaoMiDSPUser component7() {
        return this.user;
    }

    public final int component8() {
        return this.videoPage;
    }

    public final MaoMiDSPVideo copy(int i, int i2, String str, String str2, String str3, String str4, MaoMiDSPUser maoMiDSPUser, int i3) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "content");
        C5964j.m2153e(str4, "video_img");
        C5964j.m2153e(maoMiDSPUser, "user");
        return new MaoMiDSPVideo(i, i2, str, str2, str3, str4, maoMiDSPUser, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaoMiDSPVideo)) {
            return false;
        }
        MaoMiDSPVideo maoMiDSPVideo = (MaoMiDSPVideo) obj;
        return this.f2878id == maoMiDSPVideo.f2878id && this.user_id == maoMiDSPVideo.user_id && C5964j.m2157a(this.title, maoMiDSPVideo.title) && C5964j.m2157a(this.content, maoMiDSPVideo.content) && C5964j.m2157a(this.video, maoMiDSPVideo.video) && C5964j.m2157a(this.video_img, maoMiDSPVideo.video_img) && C5964j.m2157a(this.user, maoMiDSPVideo.user) && this.videoPage == maoMiDSPVideo.videoPage;
    }

    public final boolean getCanPlay() {
        return this.video != null;
    }

    public final String getContent() {
        return this.content;
    }

    public final int getId() {
        return this.f2878id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final MaoMiDSPUser getUser() {
        return this.user;
    }

    public final int getUser_id() {
        return this.user_id;
    }

    public final String getVideo() {
        return this.video;
    }

    public final int getVideoPage() {
        return this.videoPage;
    }

    public final String getVideo_img() {
        return this.video_img;
    }

    public int hashCode() {
        int S = outline.m3647S(this.content, outline.m3647S(this.title, outline.m3637b(this.user_id, Integer.hashCode(this.f2878id) * 31, 31), 31), 31);
        String str = this.video;
        return Integer.hashCode(this.videoPage) + ((this.user.hashCode() + outline.m3647S(this.video_img, (S + (str == null ? 0 : str.hashCode())) * 31, 31)) * 31);
    }

    public final void setVideoPage(int i) {
        this.videoPage = i;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("MaoMiDSPVideo(id=");
        T.append(this.f2878id);
        T.append(", user_id=");
        T.append(this.user_id);
        T.append(", title=");
        T.append(this.title);
        T.append(", content=");
        T.append(this.content);
        T.append(", video=");
        T.append((Object) this.video);
        T.append(", video_img=");
        T.append(this.video_img);
        T.append(", user=");
        T.append(this.user);
        T.append(", videoPage=");
        return outline.m3658H(T, this.videoPage, ')');
    }

    public /* synthetic */ MaoMiDSPVideo(int i, int i2, String str, String str2, String str3, String str4, MaoMiDSPUser maoMiDSPUser, int i3, int i4, DefaultConstructorMarker fVar) {
        this(i, i2, str, str2, str3, str4, maoMiDSPUser, (i4 & RecyclerView.AbstractC0155d0.FLAG_IGNORE) != 0 ? -1 : i3);
    }
}
