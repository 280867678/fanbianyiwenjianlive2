package com.cxw.hv_aq.bean;

import com.google.android.exoplayer2.database.VersionTable;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.upstream.DefaultDataSource;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes3.dex */
public final class FindListEntity {
    public final List<C0982T> data;

    /* renamed from: com.cxw.hv_aq.bean.FindListEntity$T */
    /* loaded from: classes3.dex */
    public static final class C0982T {
        public final String actor;
        public final int adv_type;
        public final Object classify_extra_ids;
        public final int classify_id;
        public final Object classify_jq_ids;
        public final String classify_zt_ids;
        public final int comment_count;
        public final Object company;
        public final Object contact_mobile;
        public final Object contact_name;
        public final String content;
        public final String cover;
        public final String cover_big;
        public final String createtime;
        public final String data_type;
        public final String desc;
        public final String director;
        public final Object douban_score;
        public final String en_title;
        public final Object endtime;
        public final Object hit;
        public final Object hit_day;
        public final Object hit_month;
        public final Object hit_week;

        /* renamed from: id */
        public final int f174id;
        public final String image;
        public final Object imdb_score;
        public final int is_collect;
        public final int is_vip;
        public final int item_id;
        public final String keywords;
        public final Object language;
        public final int laud_count;
        public final String name;
        public final String other_name;
        public final Object password;
        public final Object photos;
        public final int play_count;
        public final String point;
        public final int pos_id;
        public final Object publish_area;
        public final Object publish_year;
        public final Object remark;
        public final Object reweek;
        public final String score;
        public final String sets;
        public final Object shiguang_score;
        public final int sort;
        public final int stamp_count;
        public final Object star;
        public final Object starttime;
        public final int status;
        public final Object time_len;
        public final String title;
        public final int top_count;
        public final Object tvs;
        public final Object type;
        public final String updatetime;
        public final String url;
        public final Object version;
        public final String video_url;

        public C0982T(String str, int i, Object obj, int i2, Object obj2, String str2, int i3, Object obj3, Object obj4, Object obj5, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Object obj6, String str10, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, int i4, String str11, Object obj12, int i5, int i6, int i7, String str12, Object obj13, int i8, String str13, String str14, Object obj14, Object obj15, int i9, String str15, int i10, Object obj16, Object obj17, Object obj18, Object obj19, String str16, String str17, Object obj20, int i11, int i12, Object obj21, Object obj22, int i13, Object obj23, String str18, int i14, Object obj24, Object obj25, String str19, String str20, Object obj26, String str21) {
            C1907tw.OooO0o0(str, "actor");
            C1907tw.OooO0o0(obj, "classify_extra_ids");
            C1907tw.OooO0o0(obj2, "classify_jq_ids");
            C1907tw.OooO0o0(str2, "classify_zt_ids");
            C1907tw.OooO0o0(obj3, "company");
            C1907tw.OooO0o0(obj4, "contact_mobile");
            C1907tw.OooO0o0(obj5, "contact_name");
            C1907tw.OooO0o0(str3, DefaultDataSource.SCHEME_CONTENT);
            C1907tw.OooO0o0(str4, "cover");
            C1907tw.OooO0o0(str5, "cover_big");
            C1907tw.OooO0o0(str6, "createtime");
            C1907tw.OooO0o0(str7, "data_type");
            C1907tw.OooO0o0(str8, "desc");
            C1907tw.OooO0o0(str9, "director");
            C1907tw.OooO0o0(obj6, "douban_score");
            C1907tw.OooO0o0(str10, "en_title");
            C1907tw.OooO0o0(obj7, "endtime");
            C1907tw.OooO0o0(obj8, "hit");
            C1907tw.OooO0o0(obj9, "hit_day");
            C1907tw.OooO0o0(obj10, "hit_month");
            C1907tw.OooO0o0(obj11, "hit_week");
            C1907tw.OooO0o0(str11, TtmlNode.TAG_IMAGE);
            C1907tw.OooO0o0(obj12, "imdb_score");
            C1907tw.OooO0o0(str12, "keywords");
            C1907tw.OooO0o0(obj13, IjkMediaMeta.IJKM_KEY_LANGUAGE);
            C1907tw.OooO0o0(str13, "name");
            C1907tw.OooO0o0(str14, "other_name");
            C1907tw.OooO0o0(obj14, "password");
            C1907tw.OooO0o0(obj15, "photos");
            C1907tw.OooO0o0(str15, "point");
            C1907tw.OooO0o0(obj16, "publish_area");
            C1907tw.OooO0o0(obj17, "publish_year");
            C1907tw.OooO0o0(obj18, "remark");
            C1907tw.OooO0o0(obj19, "reweek");
            C1907tw.OooO0o0(str16, "score");
            C1907tw.OooO0o0(str17, "sets");
            C1907tw.OooO0o0(obj20, "shiguang_score");
            C1907tw.OooO0o0(obj21, "star");
            C1907tw.OooO0o0(obj22, "starttime");
            C1907tw.OooO0o0(obj23, "time_len");
            C1907tw.OooO0o0(str18, "title");
            C1907tw.OooO0o0(obj24, "tvs");
            C1907tw.OooO0o0(obj25, "type");
            C1907tw.OooO0o0(str19, "updatetime");
            C1907tw.OooO0o0(str20, "url");
            C1907tw.OooO0o0(obj26, VersionTable.COLUMN_VERSION);
            C1907tw.OooO0o0(str21, "video_url");
            this.actor = str;
            this.adv_type = i;
            this.classify_extra_ids = obj;
            this.classify_id = i2;
            this.classify_jq_ids = obj2;
            this.classify_zt_ids = str2;
            this.comment_count = i3;
            this.company = obj3;
            this.contact_mobile = obj4;
            this.contact_name = obj5;
            this.content = str3;
            this.cover = str4;
            this.cover_big = str5;
            this.createtime = str6;
            this.data_type = str7;
            this.desc = str8;
            this.director = str9;
            this.douban_score = obj6;
            this.en_title = str10;
            this.endtime = obj7;
            this.hit = obj8;
            this.hit_day = obj9;
            this.hit_month = obj10;
            this.hit_week = obj11;
            this.f174id = i4;
            this.image = str11;
            this.imdb_score = obj12;
            this.is_collect = i5;
            this.is_vip = i6;
            this.item_id = i7;
            this.keywords = str12;
            this.language = obj13;
            this.laud_count = i8;
            this.name = str13;
            this.other_name = str14;
            this.password = obj14;
            this.photos = obj15;
            this.play_count = i9;
            this.point = str15;
            this.pos_id = i10;
            this.publish_area = obj16;
            this.publish_year = obj17;
            this.remark = obj18;
            this.reweek = obj19;
            this.score = str16;
            this.sets = str17;
            this.shiguang_score = obj20;
            this.sort = i11;
            this.stamp_count = i12;
            this.star = obj21;
            this.starttime = obj22;
            this.status = i13;
            this.time_len = obj23;
            this.title = str18;
            this.top_count = i14;
            this.tvs = obj24;
            this.type = obj25;
            this.updatetime = str19;
            this.url = str20;
            this.version = obj26;
            this.video_url = str21;
        }

        public final String component1() {
            return this.actor;
        }

        public final Object component10() {
            return this.contact_name;
        }

        public final String component11() {
            return this.content;
        }

        public final String component12() {
            return this.cover;
        }

        public final String component13() {
            return this.cover_big;
        }

        public final String component14() {
            return this.createtime;
        }

        public final String component15() {
            return this.data_type;
        }

        public final String component16() {
            return this.desc;
        }

        public final String component17() {
            return this.director;
        }

        public final Object component18() {
            return this.douban_score;
        }

        public final String component19() {
            return this.en_title;
        }

        public final int component2() {
            return this.adv_type;
        }

        public final Object component20() {
            return this.endtime;
        }

        public final Object component21() {
            return this.hit;
        }

        public final Object component22() {
            return this.hit_day;
        }

        public final Object component23() {
            return this.hit_month;
        }

        public final Object component24() {
            return this.hit_week;
        }

        public final int component25() {
            return this.f174id;
        }

        public final String component26() {
            return this.image;
        }

        public final Object component27() {
            return this.imdb_score;
        }

        public final int component28() {
            return this.is_collect;
        }

        public final int component29() {
            return this.is_vip;
        }

        public final Object component3() {
            return this.classify_extra_ids;
        }

        public final int component30() {
            return this.item_id;
        }

        public final String component31() {
            return this.keywords;
        }

        public final Object component32() {
            return this.language;
        }

        public final int component33() {
            return this.laud_count;
        }

        public final String component34() {
            return this.name;
        }

        public final String component35() {
            return this.other_name;
        }

        public final Object component36() {
            return this.password;
        }

        public final Object component37() {
            return this.photos;
        }

        public final int component38() {
            return this.play_count;
        }

        public final String component39() {
            return this.point;
        }

        public final int component4() {
            return this.classify_id;
        }

        public final int component40() {
            return this.pos_id;
        }

        public final Object component41() {
            return this.publish_area;
        }

        public final Object component42() {
            return this.publish_year;
        }

        public final Object component43() {
            return this.remark;
        }

        public final Object component44() {
            return this.reweek;
        }

        public final String component45() {
            return this.score;
        }

        public final String component46() {
            return this.sets;
        }

        public final Object component47() {
            return this.shiguang_score;
        }

        public final int component48() {
            return this.sort;
        }

        public final int component49() {
            return this.stamp_count;
        }

        public final Object component5() {
            return this.classify_jq_ids;
        }

        public final Object component50() {
            return this.star;
        }

        public final Object component51() {
            return this.starttime;
        }

        public final int component52() {
            return this.status;
        }

        public final Object component53() {
            return this.time_len;
        }

        public final String component54() {
            return this.title;
        }

        public final int component55() {
            return this.top_count;
        }

        public final Object component56() {
            return this.tvs;
        }

        public final Object component57() {
            return this.type;
        }

        public final String component58() {
            return this.updatetime;
        }

        public final String component59() {
            return this.url;
        }

        public final String component6() {
            return this.classify_zt_ids;
        }

        public final Object component60() {
            return this.version;
        }

        public final String component61() {
            return this.video_url;
        }

        public final int component7() {
            return this.comment_count;
        }

        public final Object component8() {
            return this.company;
        }

        public final Object component9() {
            return this.contact_mobile;
        }

        public final C0982T copy(String str, int i, Object obj, int i2, Object obj2, String str2, int i3, Object obj3, Object obj4, Object obj5, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Object obj6, String str10, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, int i4, String str11, Object obj12, int i5, int i6, int i7, String str12, Object obj13, int i8, String str13, String str14, Object obj14, Object obj15, int i9, String str15, int i10, Object obj16, Object obj17, Object obj18, Object obj19, String str16, String str17, Object obj20, int i11, int i12, Object obj21, Object obj22, int i13, Object obj23, String str18, int i14, Object obj24, Object obj25, String str19, String str20, Object obj26, String str21) {
            C1907tw.OooO0o0(str, "actor");
            C1907tw.OooO0o0(obj, "classify_extra_ids");
            C1907tw.OooO0o0(obj2, "classify_jq_ids");
            C1907tw.OooO0o0(str2, "classify_zt_ids");
            C1907tw.OooO0o0(obj3, "company");
            C1907tw.OooO0o0(obj4, "contact_mobile");
            C1907tw.OooO0o0(obj5, "contact_name");
            C1907tw.OooO0o0(str3, DefaultDataSource.SCHEME_CONTENT);
            C1907tw.OooO0o0(str4, "cover");
            C1907tw.OooO0o0(str5, "cover_big");
            C1907tw.OooO0o0(str6, "createtime");
            C1907tw.OooO0o0(str7, "data_type");
            C1907tw.OooO0o0(str8, "desc");
            C1907tw.OooO0o0(str9, "director");
            C1907tw.OooO0o0(obj6, "douban_score");
            C1907tw.OooO0o0(str10, "en_title");
            C1907tw.OooO0o0(obj7, "endtime");
            C1907tw.OooO0o0(obj8, "hit");
            C1907tw.OooO0o0(obj9, "hit_day");
            C1907tw.OooO0o0(obj10, "hit_month");
            C1907tw.OooO0o0(obj11, "hit_week");
            C1907tw.OooO0o0(str11, TtmlNode.TAG_IMAGE);
            C1907tw.OooO0o0(obj12, "imdb_score");
            C1907tw.OooO0o0(str12, "keywords");
            C1907tw.OooO0o0(obj13, IjkMediaMeta.IJKM_KEY_LANGUAGE);
            C1907tw.OooO0o0(str13, "name");
            C1907tw.OooO0o0(str14, "other_name");
            C1907tw.OooO0o0(obj14, "password");
            C1907tw.OooO0o0(obj15, "photos");
            C1907tw.OooO0o0(str15, "point");
            C1907tw.OooO0o0(obj16, "publish_area");
            C1907tw.OooO0o0(obj17, "publish_year");
            C1907tw.OooO0o0(obj18, "remark");
            C1907tw.OooO0o0(obj19, "reweek");
            C1907tw.OooO0o0(str16, "score");
            C1907tw.OooO0o0(str17, "sets");
            C1907tw.OooO0o0(obj20, "shiguang_score");
            C1907tw.OooO0o0(obj21, "star");
            C1907tw.OooO0o0(obj22, "starttime");
            C1907tw.OooO0o0(obj23, "time_len");
            C1907tw.OooO0o0(str18, "title");
            C1907tw.OooO0o0(obj24, "tvs");
            C1907tw.OooO0o0(obj25, "type");
            C1907tw.OooO0o0(str19, "updatetime");
            C1907tw.OooO0o0(str20, "url");
            C1907tw.OooO0o0(obj26, VersionTable.COLUMN_VERSION);
            C1907tw.OooO0o0(str21, "video_url");
            return new C0982T(str, i, obj, i2, obj2, str2, i3, obj3, obj4, obj5, str3, str4, str5, str6, str7, str8, str9, obj6, str10, obj7, obj8, obj9, obj10, obj11, i4, str11, obj12, i5, i6, i7, str12, obj13, i8, str13, str14, obj14, obj15, i9, str15, i10, obj16, obj17, obj18, obj19, str16, str17, obj20, i11, i12, obj21, obj22, i13, obj23, str18, i14, obj24, obj25, str19, str20, obj26, str21);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0982T)) {
                return false;
            }
            C0982T t = (C0982T) obj;
            return C1907tw.OooO00o(this.actor, t.actor) && this.adv_type == t.adv_type && C1907tw.OooO00o(this.classify_extra_ids, t.classify_extra_ids) && this.classify_id == t.classify_id && C1907tw.OooO00o(this.classify_jq_ids, t.classify_jq_ids) && C1907tw.OooO00o(this.classify_zt_ids, t.classify_zt_ids) && this.comment_count == t.comment_count && C1907tw.OooO00o(this.company, t.company) && C1907tw.OooO00o(this.contact_mobile, t.contact_mobile) && C1907tw.OooO00o(this.contact_name, t.contact_name) && C1907tw.OooO00o(this.content, t.content) && C1907tw.OooO00o(this.cover, t.cover) && C1907tw.OooO00o(this.cover_big, t.cover_big) && C1907tw.OooO00o(this.createtime, t.createtime) && C1907tw.OooO00o(this.data_type, t.data_type) && C1907tw.OooO00o(this.desc, t.desc) && C1907tw.OooO00o(this.director, t.director) && C1907tw.OooO00o(this.douban_score, t.douban_score) && C1907tw.OooO00o(this.en_title, t.en_title) && C1907tw.OooO00o(this.endtime, t.endtime) && C1907tw.OooO00o(this.hit, t.hit) && C1907tw.OooO00o(this.hit_day, t.hit_day) && C1907tw.OooO00o(this.hit_month, t.hit_month) && C1907tw.OooO00o(this.hit_week, t.hit_week) && this.f174id == t.f174id && C1907tw.OooO00o(this.image, t.image) && C1907tw.OooO00o(this.imdb_score, t.imdb_score) && this.is_collect == t.is_collect && this.is_vip == t.is_vip && this.item_id == t.item_id && C1907tw.OooO00o(this.keywords, t.keywords) && C1907tw.OooO00o(this.language, t.language) && this.laud_count == t.laud_count && C1907tw.OooO00o(this.name, t.name) && C1907tw.OooO00o(this.other_name, t.other_name) && C1907tw.OooO00o(this.password, t.password) && C1907tw.OooO00o(this.photos, t.photos) && this.play_count == t.play_count && C1907tw.OooO00o(this.point, t.point) && this.pos_id == t.pos_id && C1907tw.OooO00o(this.publish_area, t.publish_area) && C1907tw.OooO00o(this.publish_year, t.publish_year) && C1907tw.OooO00o(this.remark, t.remark) && C1907tw.OooO00o(this.reweek, t.reweek) && C1907tw.OooO00o(this.score, t.score) && C1907tw.OooO00o(this.sets, t.sets) && C1907tw.OooO00o(this.shiguang_score, t.shiguang_score) && this.sort == t.sort && this.stamp_count == t.stamp_count && C1907tw.OooO00o(this.star, t.star) && C1907tw.OooO00o(this.starttime, t.starttime) && this.status == t.status && C1907tw.OooO00o(this.time_len, t.time_len) && C1907tw.OooO00o(this.title, t.title) && this.top_count == t.top_count && C1907tw.OooO00o(this.tvs, t.tvs) && C1907tw.OooO00o(this.type, t.type) && C1907tw.OooO00o(this.updatetime, t.updatetime) && C1907tw.OooO00o(this.url, t.url) && C1907tw.OooO00o(this.version, t.version) && C1907tw.OooO00o(this.video_url, t.video_url);
        }

        public final String getActor() {
            return this.actor;
        }

        public final int getAdv_type() {
            return this.adv_type;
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

        public final Object getContact_mobile() {
            return this.contact_mobile;
        }

        public final Object getContact_name() {
            return this.contact_name;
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

        public final String getData_type() {
            return this.data_type;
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

        public final Object getEndtime() {
            return this.endtime;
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
            return this.f174id;
        }

        public final String getImage() {
            return this.image;
        }

        public final Object getImdb_score() {
            return this.imdb_score;
        }

        public final int getItem_id() {
            return this.item_id;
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

        public final int getPos_id() {
            return this.pos_id;
        }

        public final Object getPublish_area() {
            return this.publish_area;
        }

        public final Object getPublish_year() {
            return this.publish_year;
        }

        public final Object getRemark() {
            return this.remark;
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

        public final Object getStarttime() {
            return this.starttime;
        }

        public final int getStatus() {
            return this.status;
        }

        public final Object getTime_len() {
            return this.time_len;
        }

        public final String getTitle() {
            return this.title;
        }

        public final int getTop_count() {
            return this.top_count;
        }

        public final Object getTvs() {
            return this.tvs;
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

        public final Object getVersion() {
            return this.version;
        }

        public final String getVideo_url() {
            return this.video_url;
        }

        public int hashCode() {
            String str = this.actor;
            int i = 0;
            int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.adv_type) * 31;
            Object obj = this.classify_extra_ids;
            int hashCode2 = (((hashCode + (obj != null ? obj.hashCode() : 0)) * 31) + this.classify_id) * 31;
            Object obj2 = this.classify_jq_ids;
            int hashCode3 = (hashCode2 + (obj2 != null ? obj2.hashCode() : 0)) * 31;
            String str2 = this.classify_zt_ids;
            int hashCode4 = (((hashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.comment_count) * 31;
            Object obj3 = this.company;
            int hashCode5 = (hashCode4 + (obj3 != null ? obj3.hashCode() : 0)) * 31;
            Object obj4 = this.contact_mobile;
            int hashCode6 = (hashCode5 + (obj4 != null ? obj4.hashCode() : 0)) * 31;
            Object obj5 = this.contact_name;
            int hashCode7 = (hashCode6 + (obj5 != null ? obj5.hashCode() : 0)) * 31;
            String str3 = this.content;
            int hashCode8 = (hashCode7 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.cover;
            int hashCode9 = (hashCode8 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.cover_big;
            int hashCode10 = (hashCode9 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.createtime;
            int hashCode11 = (hashCode10 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.data_type;
            int hashCode12 = (hashCode11 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.desc;
            int hashCode13 = (hashCode12 + (str8 != null ? str8.hashCode() : 0)) * 31;
            String str9 = this.director;
            int hashCode14 = (hashCode13 + (str9 != null ? str9.hashCode() : 0)) * 31;
            Object obj6 = this.douban_score;
            int hashCode15 = (hashCode14 + (obj6 != null ? obj6.hashCode() : 0)) * 31;
            String str10 = this.en_title;
            int hashCode16 = (hashCode15 + (str10 != null ? str10.hashCode() : 0)) * 31;
            Object obj7 = this.endtime;
            int hashCode17 = (hashCode16 + (obj7 != null ? obj7.hashCode() : 0)) * 31;
            Object obj8 = this.hit;
            int hashCode18 = (hashCode17 + (obj8 != null ? obj8.hashCode() : 0)) * 31;
            Object obj9 = this.hit_day;
            int hashCode19 = (hashCode18 + (obj9 != null ? obj9.hashCode() : 0)) * 31;
            Object obj10 = this.hit_month;
            int hashCode20 = (hashCode19 + (obj10 != null ? obj10.hashCode() : 0)) * 31;
            Object obj11 = this.hit_week;
            int hashCode21 = (((hashCode20 + (obj11 != null ? obj11.hashCode() : 0)) * 31) + this.f174id) * 31;
            String str11 = this.image;
            int hashCode22 = (hashCode21 + (str11 != null ? str11.hashCode() : 0)) * 31;
            Object obj12 = this.imdb_score;
            int hashCode23 = (((((((hashCode22 + (obj12 != null ? obj12.hashCode() : 0)) * 31) + this.is_collect) * 31) + this.is_vip) * 31) + this.item_id) * 31;
            String str12 = this.keywords;
            int hashCode24 = (hashCode23 + (str12 != null ? str12.hashCode() : 0)) * 31;
            Object obj13 = this.language;
            int hashCode25 = (((hashCode24 + (obj13 != null ? obj13.hashCode() : 0)) * 31) + this.laud_count) * 31;
            String str13 = this.name;
            int hashCode26 = (hashCode25 + (str13 != null ? str13.hashCode() : 0)) * 31;
            String str14 = this.other_name;
            int hashCode27 = (hashCode26 + (str14 != null ? str14.hashCode() : 0)) * 31;
            Object obj14 = this.password;
            int hashCode28 = (hashCode27 + (obj14 != null ? obj14.hashCode() : 0)) * 31;
            Object obj15 = this.photos;
            int hashCode29 = (((hashCode28 + (obj15 != null ? obj15.hashCode() : 0)) * 31) + this.play_count) * 31;
            String str15 = this.point;
            int hashCode30 = (((hashCode29 + (str15 != null ? str15.hashCode() : 0)) * 31) + this.pos_id) * 31;
            Object obj16 = this.publish_area;
            int hashCode31 = (hashCode30 + (obj16 != null ? obj16.hashCode() : 0)) * 31;
            Object obj17 = this.publish_year;
            int hashCode32 = (hashCode31 + (obj17 != null ? obj17.hashCode() : 0)) * 31;
            Object obj18 = this.remark;
            int hashCode33 = (hashCode32 + (obj18 != null ? obj18.hashCode() : 0)) * 31;
            Object obj19 = this.reweek;
            int hashCode34 = (hashCode33 + (obj19 != null ? obj19.hashCode() : 0)) * 31;
            String str16 = this.score;
            int hashCode35 = (hashCode34 + (str16 != null ? str16.hashCode() : 0)) * 31;
            String str17 = this.sets;
            int hashCode36 = (hashCode35 + (str17 != null ? str17.hashCode() : 0)) * 31;
            Object obj20 = this.shiguang_score;
            int hashCode37 = (((((hashCode36 + (obj20 != null ? obj20.hashCode() : 0)) * 31) + this.sort) * 31) + this.stamp_count) * 31;
            Object obj21 = this.star;
            int hashCode38 = (hashCode37 + (obj21 != null ? obj21.hashCode() : 0)) * 31;
            Object obj22 = this.starttime;
            int hashCode39 = (((hashCode38 + (obj22 != null ? obj22.hashCode() : 0)) * 31) + this.status) * 31;
            Object obj23 = this.time_len;
            int hashCode40 = (hashCode39 + (obj23 != null ? obj23.hashCode() : 0)) * 31;
            String str18 = this.title;
            int hashCode41 = (((hashCode40 + (str18 != null ? str18.hashCode() : 0)) * 31) + this.top_count) * 31;
            Object obj24 = this.tvs;
            int hashCode42 = (hashCode41 + (obj24 != null ? obj24.hashCode() : 0)) * 31;
            Object obj25 = this.type;
            int hashCode43 = (hashCode42 + (obj25 != null ? obj25.hashCode() : 0)) * 31;
            String str19 = this.updatetime;
            int hashCode44 = (hashCode43 + (str19 != null ? str19.hashCode() : 0)) * 31;
            String str20 = this.url;
            int hashCode45 = (hashCode44 + (str20 != null ? str20.hashCode() : 0)) * 31;
            Object obj26 = this.version;
            int hashCode46 = (hashCode45 + (obj26 != null ? obj26.hashCode() : 0)) * 31;
            String str21 = this.video_url;
            if (str21 != null) {
                i = str21.hashCode();
            }
            return hashCode46 + i;
        }

        public final int is_collect() {
            return this.is_collect;
        }

        public final int is_vip() {
            return this.is_vip;
        }

        public String toString() {
            return "T(actor=" + this.actor + ", adv_type=" + this.adv_type + ", classify_extra_ids=" + this.classify_extra_ids + ", classify_id=" + this.classify_id + ", classify_jq_ids=" + this.classify_jq_ids + ", classify_zt_ids=" + this.classify_zt_ids + ", comment_count=" + this.comment_count + ", company=" + this.company + ", contact_mobile=" + this.contact_mobile + ", contact_name=" + this.contact_name + ", content=" + this.content + ", cover=" + this.cover + ", cover_big=" + this.cover_big + ", createtime=" + this.createtime + ", data_type=" + this.data_type + ", desc=" + this.desc + ", director=" + this.director + ", douban_score=" + this.douban_score + ", en_title=" + this.en_title + ", endtime=" + this.endtime + ", hit=" + this.hit + ", hit_day=" + this.hit_day + ", hit_month=" + this.hit_month + ", hit_week=" + this.hit_week + ", id=" + this.f174id + ", image=" + this.image + ", imdb_score=" + this.imdb_score + ", is_collect=" + this.is_collect + ", is_vip=" + this.is_vip + ", item_id=" + this.item_id + ", keywords=" + this.keywords + ", language=" + this.language + ", laud_count=" + this.laud_count + ", name=" + this.name + ", other_name=" + this.other_name + ", password=" + this.password + ", photos=" + this.photos + ", play_count=" + this.play_count + ", point=" + this.point + ", pos_id=" + this.pos_id + ", publish_area=" + this.publish_area + ", publish_year=" + this.publish_year + ", remark=" + this.remark + ", reweek=" + this.reweek + ", score=" + this.score + ", sets=" + this.sets + ", shiguang_score=" + this.shiguang_score + ", sort=" + this.sort + ", stamp_count=" + this.stamp_count + ", star=" + this.star + ", starttime=" + this.starttime + ", status=" + this.status + ", time_len=" + this.time_len + ", title=" + this.title + ", top_count=" + this.top_count + ", tvs=" + this.tvs + ", type=" + this.type + ", updatetime=" + this.updatetime + ", url=" + this.url + ", version=" + this.version + ", video_url=" + this.video_url + ")";
        }
    }

    public FindListEntity(List<C0982T> list) {
        C1907tw.OooO0o0(list, "data");
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FindListEntity copy$default(FindListEntity findListEntity, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = findListEntity.data;
        }
        return findListEntity.copy(list);
    }

    public final List<C0982T> component1() {
        return this.data;
    }

    public final FindListEntity copy(List<C0982T> list) {
        C1907tw.OooO0o0(list, "data");
        return new FindListEntity(list);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof FindListEntity) && C1907tw.OooO00o(this.data, ((FindListEntity) obj).data);
        }
        return true;
    }

    public final List<C0982T> getData() {
        return this.data;
    }

    public int hashCode() {
        List<C0982T> list = this.data;
        if (list != null) {
            return list.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "FindListEntity(data=" + this.data + ")";
    }
}
