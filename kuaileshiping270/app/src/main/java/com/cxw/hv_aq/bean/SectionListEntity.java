package com.cxw.hv_aq.bean;

import com.google.android.exoplayer2.database.VersionTable;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.upstream.DefaultDataSource;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.ArrayList;
import java.util.List;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes3.dex */
public final class SectionListEntity extends ArrayList<Data> {

    /* loaded from: classes3.dex */
    public static final class Data {
        public final Adv adv;
        public final int classify_id;
        public final String content;
        public final String createtime;

        /* renamed from: id */
        public final int f182id;
        public final int list_style;
        public final List<Movy> movies;
        public final String name;
        public final int order_type;
        public final int recommend;
        public final int show_num;
        public final int sort;
        public final int status;
        public final String updatetime;

        /* loaded from: classes3.dex */
        public static final class Adv {
            public final int adv_type;
            public final Object contact_mobile;
            public final Object contact_name;
            public final String createtime;
            public final String desc;
            public final Object endtime;

            /* renamed from: id */
            public final int f183id;
            public final String image;
            public final int item_id;
            public final int pos_id;
            public final Object remark;
            public final Object starttime;
            public final int status;
            public final String title;
            public final Object type;
            public final String updatetime;
            public final String url;

            public Adv(int i, Object obj, Object obj2, String str, String str2, Object obj3, int i2, String str3, int i3, int i4, Object obj4, Object obj5, int i5, String str4, Object obj6, String str5, String str6) {
                C1907tw.OooO0o0(obj, "contact_mobile");
                C1907tw.OooO0o0(obj2, "contact_name");
                C1907tw.OooO0o0(str, "createtime");
                C1907tw.OooO0o0(str2, "desc");
                C1907tw.OooO0o0(obj3, "endtime");
                C1907tw.OooO0o0(str3, TtmlNode.TAG_IMAGE);
                C1907tw.OooO0o0(obj4, "remark");
                C1907tw.OooO0o0(obj5, "starttime");
                C1907tw.OooO0o0(str4, "title");
                C1907tw.OooO0o0(obj6, "type");
                C1907tw.OooO0o0(str5, "updatetime");
                C1907tw.OooO0o0(str6, "url");
                this.adv_type = i;
                this.contact_mobile = obj;
                this.contact_name = obj2;
                this.createtime = str;
                this.desc = str2;
                this.endtime = obj3;
                this.f183id = i2;
                this.image = str3;
                this.item_id = i3;
                this.pos_id = i4;
                this.remark = obj4;
                this.starttime = obj5;
                this.status = i5;
                this.title = str4;
                this.type = obj6;
                this.updatetime = str5;
                this.url = str6;
            }

            public final int component1() {
                return this.adv_type;
            }

            public final int component10() {
                return this.pos_id;
            }

            public final Object component11() {
                return this.remark;
            }

            public final Object component12() {
                return this.starttime;
            }

            public final int component13() {
                return this.status;
            }

            public final String component14() {
                return this.title;
            }

            public final Object component15() {
                return this.type;
            }

            public final String component16() {
                return this.updatetime;
            }

            public final String component17() {
                return this.url;
            }

            public final Object component2() {
                return this.contact_mobile;
            }

            public final Object component3() {
                return this.contact_name;
            }

            public final String component4() {
                return this.createtime;
            }

            public final String component5() {
                return this.desc;
            }

            public final Object component6() {
                return this.endtime;
            }

            public final int component7() {
                return this.f183id;
            }

            public final String component8() {
                return this.image;
            }

            public final int component9() {
                return this.item_id;
            }

            public final Adv copy(int i, Object obj, Object obj2, String str, String str2, Object obj3, int i2, String str3, int i3, int i4, Object obj4, Object obj5, int i5, String str4, Object obj6, String str5, String str6) {
                C1907tw.OooO0o0(obj, "contact_mobile");
                C1907tw.OooO0o0(obj2, "contact_name");
                C1907tw.OooO0o0(str, "createtime");
                C1907tw.OooO0o0(str2, "desc");
                C1907tw.OooO0o0(obj3, "endtime");
                C1907tw.OooO0o0(str3, TtmlNode.TAG_IMAGE);
                C1907tw.OooO0o0(obj4, "remark");
                C1907tw.OooO0o0(obj5, "starttime");
                C1907tw.OooO0o0(str4, "title");
                C1907tw.OooO0o0(obj6, "type");
                C1907tw.OooO0o0(str5, "updatetime");
                C1907tw.OooO0o0(str6, "url");
                return new Adv(i, obj, obj2, str, str2, obj3, i2, str3, i3, i4, obj4, obj5, i5, str4, obj6, str5, str6);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Adv)) {
                    return false;
                }
                Adv adv = (Adv) obj;
                return this.adv_type == adv.adv_type && C1907tw.OooO00o(this.contact_mobile, adv.contact_mobile) && C1907tw.OooO00o(this.contact_name, adv.contact_name) && C1907tw.OooO00o(this.createtime, adv.createtime) && C1907tw.OooO00o(this.desc, adv.desc) && C1907tw.OooO00o(this.endtime, adv.endtime) && this.f183id == adv.f183id && C1907tw.OooO00o(this.image, adv.image) && this.item_id == adv.item_id && this.pos_id == adv.pos_id && C1907tw.OooO00o(this.remark, adv.remark) && C1907tw.OooO00o(this.starttime, adv.starttime) && this.status == adv.status && C1907tw.OooO00o(this.title, adv.title) && C1907tw.OooO00o(this.type, adv.type) && C1907tw.OooO00o(this.updatetime, adv.updatetime) && C1907tw.OooO00o(this.url, adv.url);
            }

            public final int getAdv_type() {
                return this.adv_type;
            }

            public final Object getContact_mobile() {
                return this.contact_mobile;
            }

            public final Object getContact_name() {
                return this.contact_name;
            }

            public final String getCreatetime() {
                return this.createtime;
            }

            public final String getDesc() {
                return this.desc;
            }

            public final Object getEndtime() {
                return this.endtime;
            }

            public final int getId() {
                return this.f183id;
            }

            public final String getImage() {
                return this.image;
            }

            public final int getItem_id() {
                return this.item_id;
            }

            public final int getPos_id() {
                return this.pos_id;
            }

            public final Object getRemark() {
                return this.remark;
            }

            public final Object getStarttime() {
                return this.starttime;
            }

            public final int getStatus() {
                return this.status;
            }

            public final String getTitle() {
                return this.title;
            }

            public final Object getType() {
                return this.type;
            }

            public final String getUpdatetime() {
                return this.updatetime;
            }

            public final String getUrl() {
                return this.url;
            }

            public int hashCode() {
                int i = this.adv_type * 31;
                Object obj = this.contact_mobile;
                int i2 = 0;
                int hashCode = (i + (obj != null ? obj.hashCode() : 0)) * 31;
                Object obj2 = this.contact_name;
                int hashCode2 = (hashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31;
                String str = this.createtime;
                int hashCode3 = (hashCode2 + (str != null ? str.hashCode() : 0)) * 31;
                String str2 = this.desc;
                int hashCode4 = (hashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
                Object obj3 = this.endtime;
                int hashCode5 = (((hashCode4 + (obj3 != null ? obj3.hashCode() : 0)) * 31) + this.f183id) * 31;
                String str3 = this.image;
                int hashCode6 = (((((hashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.item_id) * 31) + this.pos_id) * 31;
                Object obj4 = this.remark;
                int hashCode7 = (hashCode6 + (obj4 != null ? obj4.hashCode() : 0)) * 31;
                Object obj5 = this.starttime;
                int hashCode8 = (((hashCode7 + (obj5 != null ? obj5.hashCode() : 0)) * 31) + this.status) * 31;
                String str4 = this.title;
                int hashCode9 = (hashCode8 + (str4 != null ? str4.hashCode() : 0)) * 31;
                Object obj6 = this.type;
                int hashCode10 = (hashCode9 + (obj6 != null ? obj6.hashCode() : 0)) * 31;
                String str5 = this.updatetime;
                int hashCode11 = (hashCode10 + (str5 != null ? str5.hashCode() : 0)) * 31;
                String str6 = this.url;
                if (str6 != null) {
                    i2 = str6.hashCode();
                }
                return hashCode11 + i2;
            }

            public String toString() {
                return "Adv(adv_type=" + this.adv_type + ", contact_mobile=" + this.contact_mobile + ", contact_name=" + this.contact_name + ", createtime=" + this.createtime + ", desc=" + this.desc + ", endtime=" + this.endtime + ", id=" + this.f183id + ", image=" + this.image + ", item_id=" + this.item_id + ", pos_id=" + this.pos_id + ", remark=" + this.remark + ", starttime=" + this.starttime + ", status=" + this.status + ", title=" + this.title + ", type=" + this.type + ", updatetime=" + this.updatetime + ", url=" + this.url + ")";
            }
        }

        /* loaded from: classes3.dex */
        public static final class Movy {
            public final String actor;
            public final Object classify_extra_ids;
            public final int classify_id;
            public final Object classify_jq_ids;
            public final String classify_zt_ids;
            public final int comment_count;
            public final Object company;
            public final String content;
            public final String cover;
            public final String cover_big;
            public final String createtime;
            public final String desc;
            public final String director;
            public final Object douban_score;
            public final String en_title;
            public final Object hit;
            public final Object hit_day;
            public final Object hit_month;
            public final Object hit_week;

            /* renamed from: id */
            public final int f184id;
            public final Object imdb_score;
            public final int is_vip;
            public final String keywords;
            public final Object language;
            public final int laud_count;
            public final String name;
            public final String other_name;
            public final Object password;
            public final Object photos;
            public final int play_count;
            public final String point;
            public final Object publish_area;
            public final Object publish_year;
            public final Object reweek;
            public final String score;
            public final String sets;
            public final Object shiguang_score;
            public final int sort;
            public final int stamp_count;
            public final Object star;
            public final int status;
            public final Object time_len;
            public final int top_count;
            public final Object tvs;
            public final String updatetime;
            public final Object version;
            public final String video_url;

            public Movy(String str, Object obj, int i, Object obj2, String str2, int i2, Object obj3, String str3, String str4, String str5, String str6, String str7, String str8, Object obj4, String str9, Object obj5, Object obj6, Object obj7, Object obj8, int i3, Object obj9, int i4, String str10, Object obj10, int i5, String str11, String str12, Object obj11, Object obj12, int i6, String str13, Object obj13, Object obj14, Object obj15, String str14, String str15, Object obj16, int i7, int i8, Object obj17, int i9, Object obj18, int i10, Object obj19, String str16, Object obj20, String str17) {
                C1907tw.OooO0o0(str, "actor");
                C1907tw.OooO0o0(obj, "classify_extra_ids");
                C1907tw.OooO0o0(obj2, "classify_jq_ids");
                C1907tw.OooO0o0(str2, "classify_zt_ids");
                C1907tw.OooO0o0(obj3, "company");
                C1907tw.OooO0o0(str3, DefaultDataSource.SCHEME_CONTENT);
                C1907tw.OooO0o0(str4, "cover");
                C1907tw.OooO0o0(str5, "cover_big");
                C1907tw.OooO0o0(str6, "createtime");
                C1907tw.OooO0o0(str7, "desc");
                C1907tw.OooO0o0(str8, "director");
                C1907tw.OooO0o0(obj4, "douban_score");
                C1907tw.OooO0o0(str9, "en_title");
                C1907tw.OooO0o0(obj5, "hit");
                C1907tw.OooO0o0(obj6, "hit_day");
                C1907tw.OooO0o0(obj7, "hit_month");
                C1907tw.OooO0o0(obj8, "hit_week");
                C1907tw.OooO0o0(obj9, "imdb_score");
                C1907tw.OooO0o0(str10, "keywords");
                C1907tw.OooO0o0(obj10, IjkMediaMeta.IJKM_KEY_LANGUAGE);
                C1907tw.OooO0o0(str11, "name");
                C1907tw.OooO0o0(str12, "other_name");
                C1907tw.OooO0o0(obj11, "password");
                C1907tw.OooO0o0(obj12, "photos");
                C1907tw.OooO0o0(str13, "point");
                C1907tw.OooO0o0(obj13, "publish_area");
                C1907tw.OooO0o0(obj14, "publish_year");
                C1907tw.OooO0o0(obj15, "reweek");
                C1907tw.OooO0o0(str14, "score");
                C1907tw.OooO0o0(str15, "sets");
                C1907tw.OooO0o0(obj16, "shiguang_score");
                C1907tw.OooO0o0(obj17, "star");
                C1907tw.OooO0o0(obj18, "time_len");
                C1907tw.OooO0o0(obj19, "tvs");
                C1907tw.OooO0o0(str16, "updatetime");
                C1907tw.OooO0o0(obj20, VersionTable.COLUMN_VERSION);
                C1907tw.OooO0o0(str17, "video_url");
                this.actor = str;
                this.classify_extra_ids = obj;
                this.classify_id = i;
                this.classify_jq_ids = obj2;
                this.classify_zt_ids = str2;
                this.comment_count = i2;
                this.company = obj3;
                this.content = str3;
                this.cover = str4;
                this.cover_big = str5;
                this.createtime = str6;
                this.desc = str7;
                this.director = str8;
                this.douban_score = obj4;
                this.en_title = str9;
                this.hit = obj5;
                this.hit_day = obj6;
                this.hit_month = obj7;
                this.hit_week = obj8;
                this.f184id = i3;
                this.imdb_score = obj9;
                this.is_vip = i4;
                this.keywords = str10;
                this.language = obj10;
                this.laud_count = i5;
                this.name = str11;
                this.other_name = str12;
                this.password = obj11;
                this.photos = obj12;
                this.play_count = i6;
                this.point = str13;
                this.publish_area = obj13;
                this.publish_year = obj14;
                this.reweek = obj15;
                this.score = str14;
                this.sets = str15;
                this.shiguang_score = obj16;
                this.sort = i7;
                this.stamp_count = i8;
                this.star = obj17;
                this.status = i9;
                this.time_len = obj18;
                this.top_count = i10;
                this.tvs = obj19;
                this.updatetime = str16;
                this.version = obj20;
                this.video_url = str17;
            }

            public final String component1() {
                return this.actor;
            }

            public final String component10() {
                return this.cover_big;
            }

            public final String component11() {
                return this.createtime;
            }

            public final String component12() {
                return this.desc;
            }

            public final String component13() {
                return this.director;
            }

            public final Object component14() {
                return this.douban_score;
            }

            public final String component15() {
                return this.en_title;
            }

            public final Object component16() {
                return this.hit;
            }

            public final Object component17() {
                return this.hit_day;
            }

            public final Object component18() {
                return this.hit_month;
            }

            public final Object component19() {
                return this.hit_week;
            }

            public final Object component2() {
                return this.classify_extra_ids;
            }

            public final int component20() {
                return this.f184id;
            }

            public final Object component21() {
                return this.imdb_score;
            }

            public final int component22() {
                return this.is_vip;
            }

            public final String component23() {
                return this.keywords;
            }

            public final Object component24() {
                return this.language;
            }

            public final int component25() {
                return this.laud_count;
            }

            public final String component26() {
                return this.name;
            }

            public final String component27() {
                return this.other_name;
            }

            public final Object component28() {
                return this.password;
            }

            public final Object component29() {
                return this.photos;
            }

            public final int component3() {
                return this.classify_id;
            }

            public final int component30() {
                return this.play_count;
            }

            public final String component31() {
                return this.point;
            }

            public final Object component32() {
                return this.publish_area;
            }

            public final Object component33() {
                return this.publish_year;
            }

            public final Object component34() {
                return this.reweek;
            }

            public final String component35() {
                return this.score;
            }

            public final String component36() {
                return this.sets;
            }

            public final Object component37() {
                return this.shiguang_score;
            }

            public final int component38() {
                return this.sort;
            }

            public final int component39() {
                return this.stamp_count;
            }

            public final Object component4() {
                return this.classify_jq_ids;
            }

            public final Object component40() {
                return this.star;
            }

            public final int component41() {
                return this.status;
            }

            public final Object component42() {
                return this.time_len;
            }

            public final int component43() {
                return this.top_count;
            }

            public final Object component44() {
                return this.tvs;
            }

            public final String component45() {
                return this.updatetime;
            }

            public final Object component46() {
                return this.version;
            }

            public final String component47() {
                return this.video_url;
            }

            public final String component5() {
                return this.classify_zt_ids;
            }

            public final int component6() {
                return this.comment_count;
            }

            public final Object component7() {
                return this.company;
            }

            public final String component8() {
                return this.content;
            }

            public final String component9() {
                return this.cover;
            }

            public final Movy copy(String str, Object obj, int i, Object obj2, String str2, int i2, Object obj3, String str3, String str4, String str5, String str6, String str7, String str8, Object obj4, String str9, Object obj5, Object obj6, Object obj7, Object obj8, int i3, Object obj9, int i4, String str10, Object obj10, int i5, String str11, String str12, Object obj11, Object obj12, int i6, String str13, Object obj13, Object obj14, Object obj15, String str14, String str15, Object obj16, int i7, int i8, Object obj17, int i9, Object obj18, int i10, Object obj19, String str16, Object obj20, String str17) {
                C1907tw.OooO0o0(str, "actor");
                C1907tw.OooO0o0(obj, "classify_extra_ids");
                C1907tw.OooO0o0(obj2, "classify_jq_ids");
                C1907tw.OooO0o0(str2, "classify_zt_ids");
                C1907tw.OooO0o0(obj3, "company");
                C1907tw.OooO0o0(str3, DefaultDataSource.SCHEME_CONTENT);
                C1907tw.OooO0o0(str4, "cover");
                C1907tw.OooO0o0(str5, "cover_big");
                C1907tw.OooO0o0(str6, "createtime");
                C1907tw.OooO0o0(str7, "desc");
                C1907tw.OooO0o0(str8, "director");
                C1907tw.OooO0o0(obj4, "douban_score");
                C1907tw.OooO0o0(str9, "en_title");
                C1907tw.OooO0o0(obj5, "hit");
                C1907tw.OooO0o0(obj6, "hit_day");
                C1907tw.OooO0o0(obj7, "hit_month");
                C1907tw.OooO0o0(obj8, "hit_week");
                C1907tw.OooO0o0(obj9, "imdb_score");
                C1907tw.OooO0o0(str10, "keywords");
                C1907tw.OooO0o0(obj10, IjkMediaMeta.IJKM_KEY_LANGUAGE);
                C1907tw.OooO0o0(str11, "name");
                C1907tw.OooO0o0(str12, "other_name");
                C1907tw.OooO0o0(obj11, "password");
                C1907tw.OooO0o0(obj12, "photos");
                C1907tw.OooO0o0(str13, "point");
                C1907tw.OooO0o0(obj13, "publish_area");
                C1907tw.OooO0o0(obj14, "publish_year");
                C1907tw.OooO0o0(obj15, "reweek");
                C1907tw.OooO0o0(str14, "score");
                C1907tw.OooO0o0(str15, "sets");
                C1907tw.OooO0o0(obj16, "shiguang_score");
                C1907tw.OooO0o0(obj17, "star");
                C1907tw.OooO0o0(obj18, "time_len");
                C1907tw.OooO0o0(obj19, "tvs");
                C1907tw.OooO0o0(str16, "updatetime");
                C1907tw.OooO0o0(obj20, VersionTable.COLUMN_VERSION);
                C1907tw.OooO0o0(str17, "video_url");
                return new Movy(str, obj, i, obj2, str2, i2, obj3, str3, str4, str5, str6, str7, str8, obj4, str9, obj5, obj6, obj7, obj8, i3, obj9, i4, str10, obj10, i5, str11, str12, obj11, obj12, i6, str13, obj13, obj14, obj15, str14, str15, obj16, i7, i8, obj17, i9, obj18, i10, obj19, str16, obj20, str17);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Movy)) {
                    return false;
                }
                Movy movy = (Movy) obj;
                return C1907tw.OooO00o(this.actor, movy.actor) && C1907tw.OooO00o(this.classify_extra_ids, movy.classify_extra_ids) && this.classify_id == movy.classify_id && C1907tw.OooO00o(this.classify_jq_ids, movy.classify_jq_ids) && C1907tw.OooO00o(this.classify_zt_ids, movy.classify_zt_ids) && this.comment_count == movy.comment_count && C1907tw.OooO00o(this.company, movy.company) && C1907tw.OooO00o(this.content, movy.content) && C1907tw.OooO00o(this.cover, movy.cover) && C1907tw.OooO00o(this.cover_big, movy.cover_big) && C1907tw.OooO00o(this.createtime, movy.createtime) && C1907tw.OooO00o(this.desc, movy.desc) && C1907tw.OooO00o(this.director, movy.director) && C1907tw.OooO00o(this.douban_score, movy.douban_score) && C1907tw.OooO00o(this.en_title, movy.en_title) && C1907tw.OooO00o(this.hit, movy.hit) && C1907tw.OooO00o(this.hit_day, movy.hit_day) && C1907tw.OooO00o(this.hit_month, movy.hit_month) && C1907tw.OooO00o(this.hit_week, movy.hit_week) && this.f184id == movy.f184id && C1907tw.OooO00o(this.imdb_score, movy.imdb_score) && this.is_vip == movy.is_vip && C1907tw.OooO00o(this.keywords, movy.keywords) && C1907tw.OooO00o(this.language, movy.language) && this.laud_count == movy.laud_count && C1907tw.OooO00o(this.name, movy.name) && C1907tw.OooO00o(this.other_name, movy.other_name) && C1907tw.OooO00o(this.password, movy.password) && C1907tw.OooO00o(this.photos, movy.photos) && this.play_count == movy.play_count && C1907tw.OooO00o(this.point, movy.point) && C1907tw.OooO00o(this.publish_area, movy.publish_area) && C1907tw.OooO00o(this.publish_year, movy.publish_year) && C1907tw.OooO00o(this.reweek, movy.reweek) && C1907tw.OooO00o(this.score, movy.score) && C1907tw.OooO00o(this.sets, movy.sets) && C1907tw.OooO00o(this.shiguang_score, movy.shiguang_score) && this.sort == movy.sort && this.stamp_count == movy.stamp_count && C1907tw.OooO00o(this.star, movy.star) && this.status == movy.status && C1907tw.OooO00o(this.time_len, movy.time_len) && this.top_count == movy.top_count && C1907tw.OooO00o(this.tvs, movy.tvs) && C1907tw.OooO00o(this.updatetime, movy.updatetime) && C1907tw.OooO00o(this.version, movy.version) && C1907tw.OooO00o(this.video_url, movy.video_url);
            }

            public final String getActor() {
                return this.actor;
            }

            public final Object getClassify_extra_ids() {
                return this.classify_extra_ids;
            }

            public final int getClassify_id() {
                return this.classify_id;
            }

            public final Object getClassify_jq_ids() {
                return this.classify_jq_ids;
            }

            public final String getClassify_zt_ids() {
                return this.classify_zt_ids;
            }

            public final int getComment_count() {
                return this.comment_count;
            }

            public final Object getCompany() {
                return this.company;
            }

            public final String getContent() {
                return this.content;
            }

            public final String getCover() {
                return this.cover;
            }

            public final String getCover_big() {
                return this.cover_big;
            }

            public final String getCreatetime() {
                return this.createtime;
            }

            public final String getDesc() {
                return this.desc;
            }

            public final String getDirector() {
                return this.director;
            }

            public final Object getDouban_score() {
                return this.douban_score;
            }

            public final String getEn_title() {
                return this.en_title;
            }

            public final Object getHit() {
                return this.hit;
            }

            public final Object getHit_day() {
                return this.hit_day;
            }

            public final Object getHit_month() {
                return this.hit_month;
            }

            public final Object getHit_week() {
                return this.hit_week;
            }

            public final int getId() {
                return this.f184id;
            }

            public final Object getImdb_score() {
                return this.imdb_score;
            }

            public final String getKeywords() {
                return this.keywords;
            }

            public final Object getLanguage() {
                return this.language;
            }

            public final int getLaud_count() {
                return this.laud_count;
            }

            public final String getName() {
                return this.name;
            }

            public final String getOther_name() {
                return this.other_name;
            }

            public final Object getPassword() {
                return this.password;
            }

            public final Object getPhotos() {
                return this.photos;
            }

            public final int getPlay_count() {
                return this.play_count;
            }

            public final String getPoint() {
                return this.point;
            }

            public final Object getPublish_area() {
                return this.publish_area;
            }

            public final Object getPublish_year() {
                return this.publish_year;
            }

            public final Object getReweek() {
                return this.reweek;
            }

            public final String getScore() {
                return this.score;
            }

            public final String getSets() {
                return this.sets;
            }

            public final Object getShiguang_score() {
                return this.shiguang_score;
            }

            public final int getSort() {
                return this.sort;
            }

            public final int getStamp_count() {
                return this.stamp_count;
            }

            public final Object getStar() {
                return this.star;
            }

            public final int getStatus() {
                return this.status;
            }

            public final Object getTime_len() {
                return this.time_len;
            }

            public final int getTop_count() {
                return this.top_count;
            }

            public final Object getTvs() {
                return this.tvs;
            }

            public final String getUpdatetime() {
                return this.updatetime;
            }

            public final Object getVersion() {
                return this.version;
            }

            public final String getVideo_url() {
                return this.video_url;
            }

            public int hashCode() {
                String str = this.actor;
                int i = 0;
                int hashCode = (str != null ? str.hashCode() : 0) * 31;
                Object obj = this.classify_extra_ids;
                int hashCode2 = (((hashCode + (obj != null ? obj.hashCode() : 0)) * 31) + this.classify_id) * 31;
                Object obj2 = this.classify_jq_ids;
                int hashCode3 = (hashCode2 + (obj2 != null ? obj2.hashCode() : 0)) * 31;
                String str2 = this.classify_zt_ids;
                int hashCode4 = (((hashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.comment_count) * 31;
                Object obj3 = this.company;
                int hashCode5 = (hashCode4 + (obj3 != null ? obj3.hashCode() : 0)) * 31;
                String str3 = this.content;
                int hashCode6 = (hashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31;
                String str4 = this.cover;
                int hashCode7 = (hashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31;
                String str5 = this.cover_big;
                int hashCode8 = (hashCode7 + (str5 != null ? str5.hashCode() : 0)) * 31;
                String str6 = this.createtime;
                int hashCode9 = (hashCode8 + (str6 != null ? str6.hashCode() : 0)) * 31;
                String str7 = this.desc;
                int hashCode10 = (hashCode9 + (str7 != null ? str7.hashCode() : 0)) * 31;
                String str8 = this.director;
                int hashCode11 = (hashCode10 + (str8 != null ? str8.hashCode() : 0)) * 31;
                Object obj4 = this.douban_score;
                int hashCode12 = (hashCode11 + (obj4 != null ? obj4.hashCode() : 0)) * 31;
                String str9 = this.en_title;
                int hashCode13 = (hashCode12 + (str9 != null ? str9.hashCode() : 0)) * 31;
                Object obj5 = this.hit;
                int hashCode14 = (hashCode13 + (obj5 != null ? obj5.hashCode() : 0)) * 31;
                Object obj6 = this.hit_day;
                int hashCode15 = (hashCode14 + (obj6 != null ? obj6.hashCode() : 0)) * 31;
                Object obj7 = this.hit_month;
                int hashCode16 = (hashCode15 + (obj7 != null ? obj7.hashCode() : 0)) * 31;
                Object obj8 = this.hit_week;
                int hashCode17 = (((hashCode16 + (obj8 != null ? obj8.hashCode() : 0)) * 31) + this.f184id) * 31;
                Object obj9 = this.imdb_score;
                int hashCode18 = (((hashCode17 + (obj9 != null ? obj9.hashCode() : 0)) * 31) + this.is_vip) * 31;
                String str10 = this.keywords;
                int hashCode19 = (hashCode18 + (str10 != null ? str10.hashCode() : 0)) * 31;
                Object obj10 = this.language;
                int hashCode20 = (((hashCode19 + (obj10 != null ? obj10.hashCode() : 0)) * 31) + this.laud_count) * 31;
                String str11 = this.name;
                int hashCode21 = (hashCode20 + (str11 != null ? str11.hashCode() : 0)) * 31;
                String str12 = this.other_name;
                int hashCode22 = (hashCode21 + (str12 != null ? str12.hashCode() : 0)) * 31;
                Object obj11 = this.password;
                int hashCode23 = (hashCode22 + (obj11 != null ? obj11.hashCode() : 0)) * 31;
                Object obj12 = this.photos;
                int hashCode24 = (((hashCode23 + (obj12 != null ? obj12.hashCode() : 0)) * 31) + this.play_count) * 31;
                String str13 = this.point;
                int hashCode25 = (hashCode24 + (str13 != null ? str13.hashCode() : 0)) * 31;
                Object obj13 = this.publish_area;
                int hashCode26 = (hashCode25 + (obj13 != null ? obj13.hashCode() : 0)) * 31;
                Object obj14 = this.publish_year;
                int hashCode27 = (hashCode26 + (obj14 != null ? obj14.hashCode() : 0)) * 31;
                Object obj15 = this.reweek;
                int hashCode28 = (hashCode27 + (obj15 != null ? obj15.hashCode() : 0)) * 31;
                String str14 = this.score;
                int hashCode29 = (hashCode28 + (str14 != null ? str14.hashCode() : 0)) * 31;
                String str15 = this.sets;
                int hashCode30 = (hashCode29 + (str15 != null ? str15.hashCode() : 0)) * 31;
                Object obj16 = this.shiguang_score;
                int hashCode31 = (((((hashCode30 + (obj16 != null ? obj16.hashCode() : 0)) * 31) + this.sort) * 31) + this.stamp_count) * 31;
                Object obj17 = this.star;
                int hashCode32 = (((hashCode31 + (obj17 != null ? obj17.hashCode() : 0)) * 31) + this.status) * 31;
                Object obj18 = this.time_len;
                int hashCode33 = (((hashCode32 + (obj18 != null ? obj18.hashCode() : 0)) * 31) + this.top_count) * 31;
                Object obj19 = this.tvs;
                int hashCode34 = (hashCode33 + (obj19 != null ? obj19.hashCode() : 0)) * 31;
                String str16 = this.updatetime;
                int hashCode35 = (hashCode34 + (str16 != null ? str16.hashCode() : 0)) * 31;
                Object obj20 = this.version;
                int hashCode36 = (hashCode35 + (obj20 != null ? obj20.hashCode() : 0)) * 31;
                String str17 = this.video_url;
                if (str17 != null) {
                    i = str17.hashCode();
                }
                return hashCode36 + i;
            }

            public final int is_vip() {
                return this.is_vip;
            }

            public String toString() {
                return "Movy(actor=" + this.actor + ", classify_extra_ids=" + this.classify_extra_ids + ", classify_id=" + this.classify_id + ", classify_jq_ids=" + this.classify_jq_ids + ", classify_zt_ids=" + this.classify_zt_ids + ", comment_count=" + this.comment_count + ", company=" + this.company + ", content=" + this.content + ", cover=" + this.cover + ", cover_big=" + this.cover_big + ", createtime=" + this.createtime + ", desc=" + this.desc + ", director=" + this.director + ", douban_score=" + this.douban_score + ", en_title=" + this.en_title + ", hit=" + this.hit + ", hit_day=" + this.hit_day + ", hit_month=" + this.hit_month + ", hit_week=" + this.hit_week + ", id=" + this.f184id + ", imdb_score=" + this.imdb_score + ", is_vip=" + this.is_vip + ", keywords=" + this.keywords + ", language=" + this.language + ", laud_count=" + this.laud_count + ", name=" + this.name + ", other_name=" + this.other_name + ", password=" + this.password + ", photos=" + this.photos + ", play_count=" + this.play_count + ", point=" + this.point + ", publish_area=" + this.publish_area + ", publish_year=" + this.publish_year + ", reweek=" + this.reweek + ", score=" + this.score + ", sets=" + this.sets + ", shiguang_score=" + this.shiguang_score + ", sort=" + this.sort + ", stamp_count=" + this.stamp_count + ", star=" + this.star + ", status=" + this.status + ", time_len=" + this.time_len + ", top_count=" + this.top_count + ", tvs=" + this.tvs + ", updatetime=" + this.updatetime + ", version=" + this.version + ", video_url=" + this.video_url + ")";
            }
        }

        public Data(Adv adv, int i, String str, String str2, int i2, int i3, List<Movy> list, String str3, int i4, int i5, int i6, int i7, int i8, String str4) {
            C1907tw.OooO0o0(adv, "adv");
            C1907tw.OooO0o0(str, DefaultDataSource.SCHEME_CONTENT);
            C1907tw.OooO0o0(str2, "createtime");
            C1907tw.OooO0o0(list, "movies");
            C1907tw.OooO0o0(str3, "name");
            C1907tw.OooO0o0(str4, "updatetime");
            this.adv = adv;
            this.classify_id = i;
            this.content = str;
            this.createtime = str2;
            this.f182id = i2;
            this.list_style = i3;
            this.movies = list;
            this.name = str3;
            this.order_type = i4;
            this.recommend = i5;
            this.show_num = i6;
            this.sort = i7;
            this.status = i8;
            this.updatetime = str4;
        }

        public final Adv component1() {
            return this.adv;
        }

        public final int component10() {
            return this.recommend;
        }

        public final int component11() {
            return this.show_num;
        }

        public final int component12() {
            return this.sort;
        }

        public final int component13() {
            return this.status;
        }

        public final String component14() {
            return this.updatetime;
        }

        public final int component2() {
            return this.classify_id;
        }

        public final String component3() {
            return this.content;
        }

        public final String component4() {
            return this.createtime;
        }

        public final int component5() {
            return this.f182id;
        }

        public final int component6() {
            return this.list_style;
        }

        public final List<Movy> component7() {
            return this.movies;
        }

        public final String component8() {
            return this.name;
        }

        public final int component9() {
            return this.order_type;
        }

        public final Data copy(Adv adv, int i, String str, String str2, int i2, int i3, List<Movy> list, String str3, int i4, int i5, int i6, int i7, int i8, String str4) {
            C1907tw.OooO0o0(adv, "adv");
            C1907tw.OooO0o0(str, DefaultDataSource.SCHEME_CONTENT);
            C1907tw.OooO0o0(str2, "createtime");
            C1907tw.OooO0o0(list, "movies");
            C1907tw.OooO0o0(str3, "name");
            C1907tw.OooO0o0(str4, "updatetime");
            return new Data(adv, i, str, str2, i2, i3, list, str3, i4, i5, i6, i7, i8, str4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Data)) {
                return false;
            }
            Data data = (Data) obj;
            return C1907tw.OooO00o(this.adv, data.adv) && this.classify_id == data.classify_id && C1907tw.OooO00o(this.content, data.content) && C1907tw.OooO00o(this.createtime, data.createtime) && this.f182id == data.f182id && this.list_style == data.list_style && C1907tw.OooO00o(this.movies, data.movies) && C1907tw.OooO00o(this.name, data.name) && this.order_type == data.order_type && this.recommend == data.recommend && this.show_num == data.show_num && this.sort == data.sort && this.status == data.status && C1907tw.OooO00o(this.updatetime, data.updatetime);
        }

        public final Adv getAdv() {
            return this.adv;
        }

        public final int getClassify_id() {
            return this.classify_id;
        }

        public final String getContent() {
            return this.content;
        }

        public final String getCreatetime() {
            return this.createtime;
        }

        public final int getId() {
            return this.f182id;
        }

        public final int getList_style() {
            return this.list_style;
        }

        public final List<Movy> getMovies() {
            return this.movies;
        }

        public final String getName() {
            return this.name;
        }

        public final int getOrder_type() {
            return this.order_type;
        }

        public final int getRecommend() {
            return this.recommend;
        }

        public final int getShow_num() {
            return this.show_num;
        }

        public final int getSort() {
            return this.sort;
        }

        public final int getStatus() {
            return this.status;
        }

        public final String getUpdatetime() {
            return this.updatetime;
        }

        public int hashCode() {
            Adv adv = this.adv;
            int i = 0;
            int hashCode = (((adv != null ? adv.hashCode() : 0) * 31) + this.classify_id) * 31;
            String str = this.content;
            int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.createtime;
            int hashCode3 = (((((hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f182id) * 31) + this.list_style) * 31;
            List<Movy> list = this.movies;
            int hashCode4 = (hashCode3 + (list != null ? list.hashCode() : 0)) * 31;
            String str3 = this.name;
            int hashCode5 = (((((((((((hashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.order_type) * 31) + this.recommend) * 31) + this.show_num) * 31) + this.sort) * 31) + this.status) * 31;
            String str4 = this.updatetime;
            if (str4 != null) {
                i = str4.hashCode();
            }
            return hashCode5 + i;
        }

        public String toString() {
            return "Data(adv=" + this.adv + ", classify_id=" + this.classify_id + ", content=" + this.content + ", createtime=" + this.createtime + ", id=" + this.f182id + ", list_style=" + this.list_style + ", movies=" + this.movies + ", name=" + this.name + ", order_type=" + this.order_type + ", recommend=" + this.recommend + ", show_num=" + this.show_num + ", sort=" + this.sort + ", status=" + this.status + ", updatetime=" + this.updatetime + ")";
        }
    }

    public /* bridge */ boolean contains(Data data) {
        return super.contains((Object) data);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ int indexOf(Data data) {
        return super.indexOf((Object) data);
    }

    public /* bridge */ int lastIndexOf(Data data) {
        return super.lastIndexOf((Object) data);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ Data remove(int i) {
        return removeAt(i);
    }

    public /* bridge */ Data removeAt(int i) {
        return (Data) super.remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Data) {
            return contains((Data) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Data) {
            return indexOf((Data) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Data) {
            return lastIndexOf((Data) obj);
        }
        return -1;
    }

    public /* bridge */ boolean remove(Data data) {
        return super.remove((Object) data);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof Data) {
            return remove((Data) obj);
        }
        return false;
    }
}
