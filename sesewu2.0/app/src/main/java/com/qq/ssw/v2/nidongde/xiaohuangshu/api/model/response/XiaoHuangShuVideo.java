package com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;
import tencent.p749xc.XiaoHuangShuImgUtil;

/* compiled from: XiaoHuangShuVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuVideo */
/* loaded from: classes.dex */
public final class XiaoHuangShuVideo {
    private final String note_cover;
    private final int note_id;
    private final String note_media_url;
    private final String note_thumbnail;
    private final String note_title;
    private final int note_type;
    private final Integer topic_id;
    private final String topic_title;
    private final String user_head_img;
    private final int user_id;
    private final String user_name;
    private int videoPage;

    public XiaoHuangShuVideo(String str, String str2, String str3, String str4, int i, String str5, Integer num, String str6, int i2, String str7, int i3, int i4) {
        C5964j.m2153e(str, "note_title");
        C5964j.m2153e(str3, "note_thumbnail");
        C5964j.m2153e(str4, "note_cover");
        C5964j.m2153e(str6, "user_head_img");
        C5964j.m2153e(str7, "user_name");
        this.note_title = str;
        this.note_media_url = str2;
        this.note_thumbnail = str3;
        this.note_cover = str4;
        this.note_type = i;
        this.topic_title = str5;
        this.topic_id = num;
        this.user_head_img = str6;
        this.user_id = i2;
        this.user_name = str7;
        this.note_id = i3;
        this.videoPage = i4;
    }

    public final String component1() {
        return this.note_title;
    }

    public final String component10() {
        return this.user_name;
    }

    public final int component11() {
        return this.note_id;
    }

    public final int component12() {
        return this.videoPage;
    }

    public final String component2() {
        return this.note_media_url;
    }

    public final String component3() {
        return this.note_thumbnail;
    }

    public final String component4() {
        return this.note_cover;
    }

    public final int component5() {
        return this.note_type;
    }

    public final String component6() {
        return this.topic_title;
    }

    public final Integer component7() {
        return this.topic_id;
    }

    public final String component8() {
        return this.user_head_img;
    }

    public final int component9() {
        return this.user_id;
    }

    public final XiaoHuangShuVideo copy(String str, String str2, String str3, String str4, int i, String str5, Integer num, String str6, int i2, String str7, int i3, int i4) {
        C5964j.m2153e(str, "note_title");
        C5964j.m2153e(str3, "note_thumbnail");
        C5964j.m2153e(str4, "note_cover");
        C5964j.m2153e(str6, "user_head_img");
        C5964j.m2153e(str7, "user_name");
        return new XiaoHuangShuVideo(str, str2, str3, str4, i, str5, num, str6, i2, str7, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XiaoHuangShuVideo)) {
            return false;
        }
        XiaoHuangShuVideo xiaoHuangShuVideo = (XiaoHuangShuVideo) obj;
        return C5964j.m2157a(this.note_title, xiaoHuangShuVideo.note_title) && C5964j.m2157a(this.note_media_url, xiaoHuangShuVideo.note_media_url) && C5964j.m2157a(this.note_thumbnail, xiaoHuangShuVideo.note_thumbnail) && C5964j.m2157a(this.note_cover, xiaoHuangShuVideo.note_cover) && this.note_type == xiaoHuangShuVideo.note_type && C5964j.m2157a(this.topic_title, xiaoHuangShuVideo.topic_title) && C5964j.m2157a(this.topic_id, xiaoHuangShuVideo.topic_id) && C5964j.m2157a(this.user_head_img, xiaoHuangShuVideo.user_head_img) && this.user_id == xiaoHuangShuVideo.user_id && C5964j.m2157a(this.user_name, xiaoHuangShuVideo.user_name) && this.note_id == xiaoHuangShuVideo.note_id && this.videoPage == xiaoHuangShuVideo.videoPage;
    }

    public final String getAvatar() {
        String a = XiaoHuangShuImgUtil.m1247a(this.user_head_img);
        C5964j.m2154d(a, "pack(user_head_img)");
        return a;
    }

    public final String getNote_cover() {
        return this.note_cover;
    }

    public final int getNote_id() {
        return this.note_id;
    }

    public final String getNote_media_url() {
        return this.note_media_url;
    }

    public final String getNote_thumbnail() {
        return this.note_thumbnail;
    }

    public final String getNote_title() {
        return this.note_title;
    }

    public final int getNote_type() {
        return this.note_type;
    }

    public final Integer getTopic_id() {
        return this.topic_id;
    }

    public final String getTopic_title() {
        return this.topic_title;
    }

    public final String getUser_head_img() {
        return this.user_head_img;
    }

    public final int getUser_id() {
        return this.user_id;
    }

    public final String getUser_name() {
        return this.user_name;
    }

    public final String getVideoCover() {
        String a = XiaoHuangShuImgUtil.m1247a(this.note_cover);
        C5964j.m2154d(a, "pack(note_cover)");
        return a;
    }

    public final int getVideoPage() {
        return this.videoPage;
    }

    public final String getVideoThumbnailUrl() {
        String a = XiaoHuangShuImgUtil.m1247a(this.note_thumbnail);
        C5964j.m2154d(a, "pack(note_thumbnail)");
        return a;
    }

    public int hashCode() {
        int hashCode = this.note_title.hashCode() * 31;
        String str = this.note_media_url;
        int i = 0;
        int b = outline.m3637b(this.note_type, outline.m3647S(this.note_cover, outline.m3647S(this.note_thumbnail, (hashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31);
        String str2 = this.topic_title;
        int hashCode2 = (b + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.topic_id;
        if (num != null) {
            i = num.hashCode();
        }
        return Integer.hashCode(this.videoPage) + outline.m3637b(this.note_id, outline.m3647S(this.user_name, outline.m3637b(this.user_id, outline.m3647S(this.user_head_img, (hashCode2 + i) * 31, 31), 31), 31), 31);
    }

    public final void setVideoPage(int i) {
        this.videoPage = i;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("XiaoHuangShuVideo(note_title=");
        T.append(this.note_title);
        T.append(", note_media_url=");
        T.append((Object) this.note_media_url);
        T.append(", note_thumbnail=");
        T.append(this.note_thumbnail);
        T.append(", note_cover=");
        T.append(this.note_cover);
        T.append(", note_type=");
        T.append(this.note_type);
        T.append(", topic_title=");
        T.append((Object) this.topic_title);
        T.append(", topic_id=");
        T.append(this.topic_id);
        T.append(", user_head_img=");
        T.append(this.user_head_img);
        T.append(", user_id=");
        T.append(this.user_id);
        T.append(", user_name=");
        T.append(this.user_name);
        T.append(", note_id=");
        T.append(this.note_id);
        T.append(", videoPage=");
        return outline.m3658H(T, this.videoPage, ')');
    }

    public /* synthetic */ XiaoHuangShuVideo(String str, String str2, String str3, String str4, int i, String str5, Integer num, String str6, int i2, String str7, int i3, int i4, int i5, DefaultConstructorMarker fVar) {
        this(str, str2, str3, str4, i, str5, num, str6, i2, str7, i3, (i5 & 2048) != 0 ? -1 : i4);
    }
}
