package com.limit.shortvideo.p348dc;

import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.shortvideo.dc.MyShortVideoData */
/* loaded from: classes.dex */
public final class MyShortVideoData {
    private final String address;
    private final int comment;
    private final String create_time;

    /* renamed from: id */
    private final String f22475id;
    private int is_top;
    private final int like;
    private final String name;
    private final String nick_name;
    private final String reject_cause;
    private final int status;
    private final String update_time;
    private final String url_path;
    private final String user_id;
    private final String video_img;
    private final String video_time;
    private final int video_type;

    public MyShortVideoData(String str, String str2, String str3, String str4, String str5, String str6, int i, String str7, String str8, int i2, String str9, int i3, int i4, int i5, String str10, String str11) {
        C7234l.m30617e(str, "id");
        C7234l.m30617e(str2, "name");
        C7234l.m30617e(str3, "nick_name");
        C7234l.m30617e(str5, "user_id");
        C7234l.m30617e(str6, "address");
        C7234l.m30617e(str7, "video_time");
        C7234l.m30617e(str9, "reject_cause");
        C7234l.m30617e(str10, "create_time");
        C7234l.m30617e(str11, "update_time");
        this.f22475id = str;
        this.name = str2;
        this.nick_name = str3;
        this.video_img = str4;
        this.user_id = str5;
        this.address = str6;
        this.is_top = i;
        this.video_time = str7;
        this.url_path = str8;
        this.status = i2;
        this.reject_cause = str9;
        this.video_type = i3;
        this.like = i4;
        this.comment = i5;
        this.create_time = str10;
        this.update_time = str11;
    }

    public final String component1() {
        return this.f22475id;
    }

    public final int component10() {
        return this.status;
    }

    public final String component11() {
        return this.reject_cause;
    }

    public final int component12() {
        return this.video_type;
    }

    public final int component13() {
        return this.like;
    }

    public final int component14() {
        return this.comment;
    }

    public final String component15() {
        return this.create_time;
    }

    public final String component16() {
        return this.update_time;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.nick_name;
    }

    public final String component4() {
        return this.video_img;
    }

    public final String component5() {
        return this.user_id;
    }

    public final String component6() {
        return this.address;
    }

    public final int component7() {
        return this.is_top;
    }

    public final String component8() {
        return this.video_time;
    }

    public final String component9() {
        return this.url_path;
    }

    public final MyShortVideoData copy(String str, String str2, String str3, String str4, String str5, String str6, int i, String str7, String str8, int i2, String str9, int i3, int i4, int i5, String str10, String str11) {
        C7234l.m30617e(str, "id");
        C7234l.m30617e(str2, "name");
        C7234l.m30617e(str3, "nick_name");
        C7234l.m30617e(str5, "user_id");
        C7234l.m30617e(str6, "address");
        C7234l.m30617e(str7, "video_time");
        C7234l.m30617e(str9, "reject_cause");
        C7234l.m30617e(str10, "create_time");
        C7234l.m30617e(str11, "update_time");
        return new MyShortVideoData(str, str2, str3, str4, str5, str6, i, str7, str8, i2, str9, i3, i4, i5, str10, str11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MyShortVideoData)) {
            return false;
        }
        MyShortVideoData myShortVideoData = (MyShortVideoData) obj;
        return C7234l.m30613a(this.f22475id, myShortVideoData.f22475id) && C7234l.m30613a(this.name, myShortVideoData.name) && C7234l.m30613a(this.nick_name, myShortVideoData.nick_name) && C7234l.m30613a(this.video_img, myShortVideoData.video_img) && C7234l.m30613a(this.user_id, myShortVideoData.user_id) && C7234l.m30613a(this.address, myShortVideoData.address) && this.is_top == myShortVideoData.is_top && C7234l.m30613a(this.video_time, myShortVideoData.video_time) && C7234l.m30613a(this.url_path, myShortVideoData.url_path) && this.status == myShortVideoData.status && C7234l.m30613a(this.reject_cause, myShortVideoData.reject_cause) && this.video_type == myShortVideoData.video_type && this.like == myShortVideoData.like && this.comment == myShortVideoData.comment && C7234l.m30613a(this.create_time, myShortVideoData.create_time) && C7234l.m30613a(this.update_time, myShortVideoData.update_time);
    }

    public final String getAddress() {
        return this.address;
    }

    public final int getComment() {
        return this.comment;
    }

    public final String getCreate_time() {
        return this.create_time;
    }

    public final String getId() {
        return this.f22475id;
    }

    public final int getLike() {
        return this.like;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNick_name() {
        return this.nick_name;
    }

    public final String getReject_cause() {
        return this.reject_cause;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getUpdate_time() {
        return this.update_time;
    }

    public final String getUrl_path() {
        return this.url_path;
    }

    public final String getUser_id() {
        return this.user_id;
    }

    public final String getVideo_img() {
        return this.video_img;
    }

    public final String getVideo_time() {
        return this.video_time;
    }

    public final int getVideo_type() {
        return this.video_type;
    }

    public int hashCode() {
        int hashCode = ((((this.f22475id.hashCode() * 31) + this.name.hashCode()) * 31) + this.nick_name.hashCode()) * 31;
        String str = this.video_img;
        int i = 0;
        int hashCode2 = (((((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.user_id.hashCode()) * 31) + this.address.hashCode()) * 31) + this.is_top) * 31) + this.video_time.hashCode()) * 31;
        String str2 = this.url_path;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return ((((((((((((((hashCode2 + i) * 31) + this.status) * 31) + this.reject_cause.hashCode()) * 31) + this.video_type) * 31) + this.like) * 31) + this.comment) * 31) + this.create_time.hashCode()) * 31) + this.update_time.hashCode();
    }

    public final int is_top() {
        return this.is_top;
    }

    public final void set_top(int i) {
        this.is_top = i;
    }

    public String toString() {
        return "MyShortVideoData(id=" + this.f22475id + ", name=" + this.name + ", nick_name=" + this.nick_name + ", video_img=" + ((Object) this.video_img) + ", user_id=" + this.user_id + ", address=" + this.address + ", is_top=" + this.is_top + ", video_time=" + this.video_time + ", url_path=" + ((Object) this.url_path) + ", status=" + this.status + ", reject_cause=" + this.reject_cause + ", video_type=" + this.video_type + ", like=" + this.like + ", comment=" + this.comment + ", create_time=" + this.create_time + ", update_time=" + this.update_time + ')';
    }
}
