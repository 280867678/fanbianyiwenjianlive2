package com.limit.shortvideo.p348dc;

import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.shortvideo.dc.HotShortVideoItem */
/* loaded from: classes.dex */
public final class HotShortVideoItem {
    private final String avatar;
    private final int comment;
    private final int is_attention;
    private final int is_like;
    private final int like;
    private Integer pool_id;
    private final Integer user_id;
    private final String username;
    private final String video_img;
    private final String video_name;
    private final String video_path;
    private final Integer video_play_count;

    public HotShortVideoItem(String str, Integer num, String str2, Integer num2, Integer num3, String str3, String str4, int i, int i2, int i3, int i4, String str5) {
        C7234l.m30617e(str, "video_name");
        C7234l.m30617e(str3, "video_img");
        C7234l.m30617e(str5, "video_path");
        this.video_name = str;
        this.pool_id = num;
        this.username = str2;
        this.user_id = num2;
        this.video_play_count = num3;
        this.video_img = str3;
        this.avatar = str4;
        this.like = i;
        this.is_like = i2;
        this.comment = i3;
        this.is_attention = i4;
        this.video_path = str5;
    }

    public final String component1() {
        return this.video_name;
    }

    public final int component10() {
        return this.comment;
    }

    public final int component11() {
        return this.is_attention;
    }

    public final String component12() {
        return this.video_path;
    }

    public final Integer component2() {
        return this.pool_id;
    }

    public final String component3() {
        return this.username;
    }

    public final Integer component4() {
        return this.user_id;
    }

    public final Integer component5() {
        return this.video_play_count;
    }

    public final String component6() {
        return this.video_img;
    }

    public final String component7() {
        return this.avatar;
    }

    public final int component8() {
        return this.like;
    }

    public final int component9() {
        return this.is_like;
    }

    public final HotShortVideoItem copy(String str, Integer num, String str2, Integer num2, Integer num3, String str3, String str4, int i, int i2, int i3, int i4, String str5) {
        C7234l.m30617e(str, "video_name");
        C7234l.m30617e(str3, "video_img");
        C7234l.m30617e(str5, "video_path");
        return new HotShortVideoItem(str, num, str2, num2, num3, str3, str4, i, i2, i3, i4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HotShortVideoItem)) {
            return false;
        }
        HotShortVideoItem hotShortVideoItem = (HotShortVideoItem) obj;
        return C7234l.m30613a(this.video_name, hotShortVideoItem.video_name) && C7234l.m30613a(this.pool_id, hotShortVideoItem.pool_id) && C7234l.m30613a(this.username, hotShortVideoItem.username) && C7234l.m30613a(this.user_id, hotShortVideoItem.user_id) && C7234l.m30613a(this.video_play_count, hotShortVideoItem.video_play_count) && C7234l.m30613a(this.video_img, hotShortVideoItem.video_img) && C7234l.m30613a(this.avatar, hotShortVideoItem.avatar) && this.like == hotShortVideoItem.like && this.is_like == hotShortVideoItem.is_like && this.comment == hotShortVideoItem.comment && this.is_attention == hotShortVideoItem.is_attention && C7234l.m30613a(this.video_path, hotShortVideoItem.video_path);
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final int getComment() {
        return this.comment;
    }

    public final int getLike() {
        return this.like;
    }

    public final Integer getPool_id() {
        return this.pool_id;
    }

    public final Integer getUser_id() {
        return this.user_id;
    }

    public final String getUsername() {
        return this.username;
    }

    public final String getVideo_img() {
        return this.video_img;
    }

    public final String getVideo_name() {
        return this.video_name;
    }

    public final String getVideo_path() {
        return this.video_path;
    }

    public final Integer getVideo_play_count() {
        return this.video_play_count;
    }

    public int hashCode() {
        int hashCode = this.video_name.hashCode() * 31;
        Integer num = this.pool_id;
        int i = 0;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.username;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.user_id;
        int hashCode4 = (hashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.video_play_count;
        int hashCode5 = (((hashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31) + this.video_img.hashCode()) * 31;
        String str2 = this.avatar;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return ((((((((((hashCode5 + i) * 31) + this.like) * 31) + this.is_like) * 31) + this.comment) * 31) + this.is_attention) * 31) + this.video_path.hashCode();
    }

    public final int is_attention() {
        return this.is_attention;
    }

    public final int is_like() {
        return this.is_like;
    }

    public final void setPool_id(Integer num) {
        this.pool_id = num;
    }

    public String toString() {
        return "HotShortVideoItem(video_name=" + this.video_name + ", pool_id=" + this.pool_id + ", username=" + ((Object) this.username) + ", user_id=" + this.user_id + ", video_play_count=" + this.video_play_count + ", video_img=" + this.video_img + ", avatar=" + ((Object) this.avatar) + ", like=" + this.like + ", is_like=" + this.is_like + ", comment=" + this.comment + ", is_attention=" + this.is_attention + ", video_path=" + this.video_path + ')';
    }
}
