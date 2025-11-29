package com.limit.shortvideo.p348dc;

import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.shortvideo.dc.Comment */
/* loaded from: classes.dex */
public final class Comment {
    private final String avatar;
    private final String content;
    private final String create_time;
    private final String nick_name;
    private final String user_id;
    private final String video_id;
    private final int vip;

    public Comment(String str, String str2, String str3, String str4, String str5, int i, String str6) {
        C7234l.m30617e(str, "video_id");
        C7234l.m30617e(str2, "user_id");
        C7234l.m30617e(str3, "nick_name");
        C7234l.m30617e(str4, "content");
        C7234l.m30617e(str5, "avatar");
        C7234l.m30617e(str6, "create_time");
        this.video_id = str;
        this.user_id = str2;
        this.nick_name = str3;
        this.content = str4;
        this.avatar = str5;
        this.vip = i;
        this.create_time = str6;
    }

    public static /* synthetic */ Comment copy$default(Comment comment, String str, String str2, String str3, String str4, String str5, int i, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = comment.video_id;
        }
        if ((i2 & 2) != 0) {
            str2 = comment.user_id;
        }
        String str7 = str2;
        if ((i2 & 4) != 0) {
            str3 = comment.nick_name;
        }
        String str8 = str3;
        if ((i2 & 8) != 0) {
            str4 = comment.content;
        }
        String str9 = str4;
        if ((i2 & 16) != 0) {
            str5 = comment.avatar;
        }
        String str10 = str5;
        if ((i2 & 32) != 0) {
            i = comment.vip;
        }
        int i3 = i;
        if ((i2 & 64) != 0) {
            str6 = comment.create_time;
        }
        return comment.copy(str, str7, str8, str9, str10, i3, str6);
    }

    public final String component1() {
        return this.video_id;
    }

    public final String component2() {
        return this.user_id;
    }

    public final String component3() {
        return this.nick_name;
    }

    public final String component4() {
        return this.content;
    }

    public final String component5() {
        return this.avatar;
    }

    public final int component6() {
        return this.vip;
    }

    public final String component7() {
        return this.create_time;
    }

    public final Comment copy(String str, String str2, String str3, String str4, String str5, int i, String str6) {
        C7234l.m30617e(str, "video_id");
        C7234l.m30617e(str2, "user_id");
        C7234l.m30617e(str3, "nick_name");
        C7234l.m30617e(str4, "content");
        C7234l.m30617e(str5, "avatar");
        C7234l.m30617e(str6, "create_time");
        return new Comment(str, str2, str3, str4, str5, i, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Comment)) {
            return false;
        }
        Comment comment = (Comment) obj;
        return C7234l.m30613a(this.video_id, comment.video_id) && C7234l.m30613a(this.user_id, comment.user_id) && C7234l.m30613a(this.nick_name, comment.nick_name) && C7234l.m30613a(this.content, comment.content) && C7234l.m30613a(this.avatar, comment.avatar) && this.vip == comment.vip && C7234l.m30613a(this.create_time, comment.create_time);
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getCreate_time() {
        return this.create_time;
    }

    public final String getNick_name() {
        return this.nick_name;
    }

    public final String getUser_id() {
        return this.user_id;
    }

    public final String getVideo_id() {
        return this.video_id;
    }

    public final int getVip() {
        return this.vip;
    }

    public int hashCode() {
        return (((((((((((this.video_id.hashCode() * 31) + this.user_id.hashCode()) * 31) + this.nick_name.hashCode()) * 31) + this.content.hashCode()) * 31) + this.avatar.hashCode()) * 31) + this.vip) * 31) + this.create_time.hashCode();
    }

    public String toString() {
        return "Comment(video_id=" + this.video_id + ", user_id=" + this.user_id + ", nick_name=" + this.nick_name + ", content=" + this.content + ", avatar=" + this.avatar + ", vip=" + this.vip + ", create_time=" + this.create_time + ')';
    }
}
