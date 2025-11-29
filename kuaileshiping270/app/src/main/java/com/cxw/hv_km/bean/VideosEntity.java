package com.cxw.hv_km.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class VideosEntity {
    public final List<C1004T> list;

    /* renamed from: com.cxw.hv_km.bean.VideosEntity$T */
    /* loaded from: classes4.dex */
    public static final class C1004T {
        public final int is_cat_ads;
        public final String mu_avatar;
        public final String mu_id;
        public final String mu_name;
        public final String mv_comment;
        public final String mv_created;
        public final String mv_id;
        public final String mv_img_url;
        public final String mv_ios_url;
        public final String mv_play_height;
        public final String mv_play_url;
        public final String mv_play_width;
        public final String mv_title;

        public C1004T(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
            C1907tw.OooO0o0(str, "mu_avatar");
            C1907tw.OooO0o0(str2, "mu_id");
            C1907tw.OooO0o0(str3, "mu_name");
            C1907tw.OooO0o0(str4, "mv_comment");
            C1907tw.OooO0o0(str5, "mv_created");
            C1907tw.OooO0o0(str6, "mv_id");
            C1907tw.OooO0o0(str7, "mv_img_url");
            C1907tw.OooO0o0(str8, "mv_ios_url");
            C1907tw.OooO0o0(str9, "mv_play_height");
            C1907tw.OooO0o0(str10, "mv_play_url");
            C1907tw.OooO0o0(str11, "mv_play_width");
            C1907tw.OooO0o0(str12, "mv_title");
            this.is_cat_ads = i;
            this.mu_avatar = str;
            this.mu_id = str2;
            this.mu_name = str3;
            this.mv_comment = str4;
            this.mv_created = str5;
            this.mv_id = str6;
            this.mv_img_url = str7;
            this.mv_ios_url = str8;
            this.mv_play_height = str9;
            this.mv_play_url = str10;
            this.mv_play_width = str11;
            this.mv_title = str12;
        }

        public final int component1() {
            return this.is_cat_ads;
        }

        public final String component10() {
            return this.mv_play_height;
        }

        public final String component11() {
            return this.mv_play_url;
        }

        public final String component12() {
            return this.mv_play_width;
        }

        public final String component13() {
            return this.mv_title;
        }

        public final String component2() {
            return this.mu_avatar;
        }

        public final String component3() {
            return this.mu_id;
        }

        public final String component4() {
            return this.mu_name;
        }

        public final String component5() {
            return this.mv_comment;
        }

        public final String component6() {
            return this.mv_created;
        }

        public final String component7() {
            return this.mv_id;
        }

        public final String component8() {
            return this.mv_img_url;
        }

        public final String component9() {
            return this.mv_ios_url;
        }

        public final C1004T copy(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
            C1907tw.OooO0o0(str, "mu_avatar");
            C1907tw.OooO0o0(str2, "mu_id");
            C1907tw.OooO0o0(str3, "mu_name");
            C1907tw.OooO0o0(str4, "mv_comment");
            C1907tw.OooO0o0(str5, "mv_created");
            C1907tw.OooO0o0(str6, "mv_id");
            C1907tw.OooO0o0(str7, "mv_img_url");
            C1907tw.OooO0o0(str8, "mv_ios_url");
            C1907tw.OooO0o0(str9, "mv_play_height");
            C1907tw.OooO0o0(str10, "mv_play_url");
            C1907tw.OooO0o0(str11, "mv_play_width");
            C1907tw.OooO0o0(str12, "mv_title");
            return new C1004T(i, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1004T)) {
                return false;
            }
            C1004T t = (C1004T) obj;
            return this.is_cat_ads == t.is_cat_ads && C1907tw.OooO00o(this.mu_avatar, t.mu_avatar) && C1907tw.OooO00o(this.mu_id, t.mu_id) && C1907tw.OooO00o(this.mu_name, t.mu_name) && C1907tw.OooO00o(this.mv_comment, t.mv_comment) && C1907tw.OooO00o(this.mv_created, t.mv_created) && C1907tw.OooO00o(this.mv_id, t.mv_id) && C1907tw.OooO00o(this.mv_img_url, t.mv_img_url) && C1907tw.OooO00o(this.mv_ios_url, t.mv_ios_url) && C1907tw.OooO00o(this.mv_play_height, t.mv_play_height) && C1907tw.OooO00o(this.mv_play_url, t.mv_play_url) && C1907tw.OooO00o(this.mv_play_width, t.mv_play_width) && C1907tw.OooO00o(this.mv_title, t.mv_title);
        }

        public final String getMu_avatar() {
            return this.mu_avatar;
        }

        public final String getMu_id() {
            return this.mu_id;
        }

        public final String getMu_name() {
            return this.mu_name;
        }

        public final String getMv_comment() {
            return this.mv_comment;
        }

        public final String getMv_created() {
            return this.mv_created;
        }

        public final String getMv_id() {
            return this.mv_id;
        }

        public final String getMv_img_url() {
            return this.mv_img_url;
        }

        public final String getMv_ios_url() {
            return this.mv_ios_url;
        }

        public final String getMv_play_height() {
            return this.mv_play_height;
        }

        public final String getMv_play_url() {
            return this.mv_play_url;
        }

        public final String getMv_play_width() {
            return this.mv_play_width;
        }

        public final String getMv_title() {
            return this.mv_title;
        }

        public int hashCode() {
            int i = this.is_cat_ads * 31;
            String str = this.mu_avatar;
            int i2 = 0;
            int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.mu_id;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.mu_name;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.mv_comment;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.mv_created;
            int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.mv_id;
            int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.mv_img_url;
            int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.mv_ios_url;
            int hashCode8 = (hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
            String str9 = this.mv_play_height;
            int hashCode9 = (hashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
            String str10 = this.mv_play_url;
            int hashCode10 = (hashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
            String str11 = this.mv_play_width;
            int hashCode11 = (hashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31;
            String str12 = this.mv_title;
            if (str12 != null) {
                i2 = str12.hashCode();
            }
            return hashCode11 + i2;
        }

        public final int is_cat_ads() {
            return this.is_cat_ads;
        }

        public String toString() {
            return "T(is_cat_ads=" + this.is_cat_ads + ", mu_avatar=" + this.mu_avatar + ", mu_id=" + this.mu_id + ", mu_name=" + this.mu_name + ", mv_comment=" + this.mv_comment + ", mv_created=" + this.mv_created + ", mv_id=" + this.mv_id + ", mv_img_url=" + this.mv_img_url + ", mv_ios_url=" + this.mv_ios_url + ", mv_play_height=" + this.mv_play_height + ", mv_play_url=" + this.mv_play_url + ", mv_play_width=" + this.mv_play_width + ", mv_title=" + this.mv_title + ")";
        }
    }

    public VideosEntity(List<C1004T> list) {
        C1907tw.OooO0o0(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VideosEntity copy$default(VideosEntity videosEntity, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = videosEntity.list;
        }
        return videosEntity.copy(list);
    }

    public final List<C1004T> component1() {
        return this.list;
    }

    public final VideosEntity copy(List<C1004T> list) {
        C1907tw.OooO0o0(list, "list");
        return new VideosEntity(list);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof VideosEntity) && C1907tw.OooO00o(this.list, ((VideosEntity) obj).list);
        }
        return true;
    }

    public final List<C1004T> getList() {
        return this.list;
    }

    public int hashCode() {
        List<C1004T> list = this.list;
        if (list != null) {
            return list.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "VideosEntity(list=" + this.list + ")";
    }
}
