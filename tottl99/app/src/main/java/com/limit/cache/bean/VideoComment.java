package com.limit.cache.bean;

import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class VideoComment {
    private final String comment_num;
    private final String comment_time;
    private final String content;

    /* renamed from: id */
    private final String f20713id;
    private final int is_super_vip;
    private final int is_vip;
    private final String like_num;
    private final String nick_name;
    private final int self_like;
    private final int sex;
    private final String user_header;
    private final String user_id;

    public VideoComment(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, int i2, int i3, int i4) {
        C7234l.m30617e(str, "id");
        C7234l.m30617e(str2, "content");
        C7234l.m30617e(str3, "like_num");
        C7234l.m30617e(str4, "comment_num");
        C7234l.m30617e(str5, "user_id");
        C7234l.m30617e(str6, "nick_name");
        C7234l.m30617e(str7, "user_header");
        C7234l.m30617e(str8, "comment_time");
        this.f20713id = str;
        this.content = str2;
        this.like_num = str3;
        this.comment_num = str4;
        this.user_id = str5;
        this.nick_name = str6;
        this.user_header = str7;
        this.comment_time = str8;
        this.sex = i;
        this.is_vip = i2;
        this.is_super_vip = i3;
        this.self_like = i4;
    }

    public final String component1() {
        return this.f20713id;
    }

    public final int component10() {
        return this.is_vip;
    }

    public final int component11() {
        return this.is_super_vip;
    }

    public final int component12() {
        return this.self_like;
    }

    public final String component2() {
        return this.content;
    }

    public final String component3() {
        return this.like_num;
    }

    public final String component4() {
        return this.comment_num;
    }

    public final String component5() {
        return this.user_id;
    }

    public final String component6() {
        return this.nick_name;
    }

    public final String component7() {
        return this.user_header;
    }

    public final String component8() {
        return this.comment_time;
    }

    public final int component9() {
        return this.sex;
    }

    public final VideoComment copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, int i2, int i3, int i4) {
        C7234l.m30617e(str, "id");
        C7234l.m30617e(str2, "content");
        C7234l.m30617e(str3, "like_num");
        C7234l.m30617e(str4, "comment_num");
        C7234l.m30617e(str5, "user_id");
        C7234l.m30617e(str6, "nick_name");
        C7234l.m30617e(str7, "user_header");
        C7234l.m30617e(str8, "comment_time");
        return new VideoComment(str, str2, str3, str4, str5, str6, str7, str8, i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoComment)) {
            return false;
        }
        VideoComment videoComment = (VideoComment) obj;
        return C7234l.m30613a(this.f20713id, videoComment.f20713id) && C7234l.m30613a(this.content, videoComment.content) && C7234l.m30613a(this.like_num, videoComment.like_num) && C7234l.m30613a(this.comment_num, videoComment.comment_num) && C7234l.m30613a(this.user_id, videoComment.user_id) && C7234l.m30613a(this.nick_name, videoComment.nick_name) && C7234l.m30613a(this.user_header, videoComment.user_header) && C7234l.m30613a(this.comment_time, videoComment.comment_time) && this.sex == videoComment.sex && this.is_vip == videoComment.is_vip && this.is_super_vip == videoComment.is_super_vip && this.self_like == videoComment.self_like;
    }

    public final String getComment_num() {
        return this.comment_num;
    }

    public final String getComment_time() {
        return this.comment_time;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getId() {
        return this.f20713id;
    }

    public final String getLike_num() {
        return this.like_num;
    }

    public final String getNick_name() {
        return this.nick_name;
    }

    public final int getSelf_like() {
        return this.self_like;
    }

    public final int getSex() {
        return this.sex;
    }

    public final String getUser_header() {
        return this.user_header;
    }

    public final String getUser_id() {
        return this.user_id;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.f20713id.hashCode() * 31) + this.content.hashCode()) * 31) + this.like_num.hashCode()) * 31) + this.comment_num.hashCode()) * 31) + this.user_id.hashCode()) * 31) + this.nick_name.hashCode()) * 31) + this.user_header.hashCode()) * 31) + this.comment_time.hashCode()) * 31) + this.sex) * 31) + this.is_vip) * 31) + this.is_super_vip) * 31) + this.self_like;
    }

    public final int is_super_vip() {
        return this.is_super_vip;
    }

    public final int is_vip() {
        return this.is_vip;
    }

    public String toString() {
        return "VideoComment(id=" + this.f20713id + ", content=" + this.content + ", like_num=" + this.like_num + ", comment_num=" + this.comment_num + ", user_id=" + this.user_id + ", nick_name=" + this.nick_name + ", user_header=" + this.user_header + ", comment_time=" + this.comment_time + ", sex=" + this.sex + ", is_vip=" + this.is_vip + ", is_super_vip=" + this.is_super_vip + ", self_like=" + this.self_like + ')';
    }
}
