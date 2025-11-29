package com.cxw.hv_lusir.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class BaseEntity {
    public final List<C1010T> data;
    public final Page page;
    public final int status;

    /* loaded from: classes4.dex */
    public static final class Page {
        public final int pageindex;
        public final int pagesize;
        public final int total;

        public Page(int i, int i2, int i3) {
            this.pageindex = i;
            this.pagesize = i2;
            this.total = i3;
        }

        public static /* synthetic */ Page copy$default(Page page, int i, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = page.pageindex;
            }
            if ((i4 & 2) != 0) {
                i2 = page.pagesize;
            }
            if ((i4 & 4) != 0) {
                i3 = page.total;
            }
            return page.copy(i, i2, i3);
        }

        public final int component1() {
            return this.pageindex;
        }

        public final int component2() {
            return this.pagesize;
        }

        public final int component3() {
            return this.total;
        }

        public final Page copy(int i, int i2, int i3) {
            return new Page(i, i2, i3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Page)) {
                return false;
            }
            Page page = (Page) obj;
            return this.pageindex == page.pageindex && this.pagesize == page.pagesize && this.total == page.total;
        }

        public final int getPageindex() {
            return this.pageindex;
        }

        public final int getPagesize() {
            return this.pagesize;
        }

        public final int getTotal() {
            return this.total;
        }

        public int hashCode() {
            return (((this.pageindex * 31) + this.pagesize) * 31) + this.total;
        }

        public String toString() {
            return "Page(pageindex=" + this.pageindex + ", pagesize=" + this.pagesize + ", total=" + this.total + ")";
        }
    }

    /* renamed from: com.cxw.hv_lusir.bean.BaseEntity$T */
    /* loaded from: classes4.dex */
    public static final class C1010T {
        public final String _id;
        public final String _id_hash;
        public final String actors;
        public final int apptype;
        public final int belong_id;
        public final String bundle_id;
        public final String category;
        public final String cover;
        public final String cover_full;
        public final String cover_thumb;
        public final int created_at;
        public final String desc;
        public final String directors;
        public final int dislike;
        public final int duration;
        public final String good;
        public final int height;

        /* renamed from: id */
        public final int f627id;
        public final String img_url;
        public final boolean isSaved;
        public final int is_deleted;
        public final int isfree;
        public final int level;
        public final int like;
        public final String mv_share;
        public final String mv_type;
        public final String name;

        /* renamed from: new  reason: not valid java name */
        public final boolean f2190new;
        public final int onshelf_tm;
        public final int price;
        public final int proxy_channel;
        public final int proxy_level;
        public final String publisher;
        public final int rating;
        public final String refresh_at;
        public final String source_1080;
        public final String source_240;
        public final String source_480;
        public final String source_720;
        public final int status;
        public final String tags;
        public final String title;
        public final String type;
        public final String url;
        public final String v_ext;
        public final String via;
        public final boolean vote_dislike;
        public final boolean vote_like;
        public final int width;

        public C1010T(String str, String str2, String str3, String str4, int i, int i2, String str5, String str6, String str7, String str8, String str9, int i3, String str10, String str11, int i4, int i5, String str12, int i6, int i7, String str13, boolean z, int i8, int i9, int i10, int i11, String str14, String str15, boolean z2, int i12, int i13, int i14, int i15, String str16, int i16, String str17, String str18, String str19, String str20, String str21, int i17, String str22, String str23, String str24, String str25, String str26, String str27, boolean z3, boolean z4, int i18) {
            C1907tw.OooO0o0(str, "_id");
            C1907tw.OooO0o0(str2, "_id_hash");
            C1907tw.OooO0o0(str3, "name");
            C1907tw.OooO0o0(str4, "actors");
            C1907tw.OooO0o0(str5, "bundle_id");
            C1907tw.OooO0o0(str6, "category");
            C1907tw.OooO0o0(str7, "cover_full");
            C1907tw.OooO0o0(str8, "cover");
            C1907tw.OooO0o0(str9, "cover_thumb");
            C1907tw.OooO0o0(str10, "desc");
            C1907tw.OooO0o0(str11, "directors");
            C1907tw.OooO0o0(str12, "good");
            C1907tw.OooO0o0(str13, "img_url");
            C1907tw.OooO0o0(str14, "mv_share");
            C1907tw.OooO0o0(str15, "mv_type");
            C1907tw.OooO0o0(str16, "publisher");
            C1907tw.OooO0o0(str17, "refresh_at");
            C1907tw.OooO0o0(str18, "source_1080");
            C1907tw.OooO0o0(str19, "source_240");
            C1907tw.OooO0o0(str20, "source_480");
            C1907tw.OooO0o0(str21, "source_720");
            C1907tw.OooO0o0(str22, "tags");
            C1907tw.OooO0o0(str23, "title");
            C1907tw.OooO0o0(str24, "type");
            C1907tw.OooO0o0(str25, "url");
            C1907tw.OooO0o0(str26, "v_ext");
            C1907tw.OooO0o0(str27, "via");
            this._id = str;
            this._id_hash = str2;
            this.name = str3;
            this.actors = str4;
            this.apptype = i;
            this.belong_id = i2;
            this.bundle_id = str5;
            this.category = str6;
            this.cover_full = str7;
            this.cover = str8;
            this.cover_thumb = str9;
            this.created_at = i3;
            this.desc = str10;
            this.directors = str11;
            this.dislike = i4;
            this.duration = i5;
            this.good = str12;
            this.height = i6;
            this.f627id = i7;
            this.img_url = str13;
            this.isSaved = z;
            this.is_deleted = i8;
            this.isfree = i9;
            this.level = i10;
            this.like = i11;
            this.mv_share = str14;
            this.mv_type = str15;
            this.f2190new = z2;
            this.onshelf_tm = i12;
            this.price = i13;
            this.proxy_channel = i14;
            this.proxy_level = i15;
            this.publisher = str16;
            this.rating = i16;
            this.refresh_at = str17;
            this.source_1080 = str18;
            this.source_240 = str19;
            this.source_480 = str20;
            this.source_720 = str21;
            this.status = i17;
            this.tags = str22;
            this.title = str23;
            this.type = str24;
            this.url = str25;
            this.v_ext = str26;
            this.via = str27;
            this.vote_dislike = z3;
            this.vote_like = z4;
            this.width = i18;
        }

        public final String component1() {
            return this._id;
        }

        public final String component10() {
            return this.cover;
        }

        public final String component11() {
            return this.cover_thumb;
        }

        public final int component12() {
            return this.created_at;
        }

        public final String component13() {
            return this.desc;
        }

        public final String component14() {
            return this.directors;
        }

        public final int component15() {
            return this.dislike;
        }

        public final int component16() {
            return this.duration;
        }

        public final String component17() {
            return this.good;
        }

        public final int component18() {
            return this.height;
        }

        public final int component19() {
            return this.f627id;
        }

        public final String component2() {
            return this._id_hash;
        }

        public final String component20() {
            return this.img_url;
        }

        public final boolean component21() {
            return this.isSaved;
        }

        public final int component22() {
            return this.is_deleted;
        }

        public final int component23() {
            return this.isfree;
        }

        public final int component24() {
            return this.level;
        }

        public final int component25() {
            return this.like;
        }

        public final String component26() {
            return this.mv_share;
        }

        public final String component27() {
            return this.mv_type;
        }

        public final boolean component28() {
            return this.f2190new;
        }

        public final int component29() {
            return this.onshelf_tm;
        }

        public final String component3() {
            return this.name;
        }

        public final int component30() {
            return this.price;
        }

        public final int component31() {
            return this.proxy_channel;
        }

        public final int component32() {
            return this.proxy_level;
        }

        public final String component33() {
            return this.publisher;
        }

        public final int component34() {
            return this.rating;
        }

        public final String component35() {
            return this.refresh_at;
        }

        public final String component36() {
            return this.source_1080;
        }

        public final String component37() {
            return this.source_240;
        }

        public final String component38() {
            return this.source_480;
        }

        public final String component39() {
            return this.source_720;
        }

        public final String component4() {
            return this.actors;
        }

        public final int component40() {
            return this.status;
        }

        public final String component41() {
            return this.tags;
        }

        public final String component42() {
            return this.title;
        }

        public final String component43() {
            return this.type;
        }

        public final String component44() {
            return this.url;
        }

        public final String component45() {
            return this.v_ext;
        }

        public final String component46() {
            return this.via;
        }

        public final boolean component47() {
            return this.vote_dislike;
        }

        public final boolean component48() {
            return this.vote_like;
        }

        public final int component49() {
            return this.width;
        }

        public final int component5() {
            return this.apptype;
        }

        public final int component6() {
            return this.belong_id;
        }

        public final String component7() {
            return this.bundle_id;
        }

        public final String component8() {
            return this.category;
        }

        public final String component9() {
            return this.cover_full;
        }

        public final C1010T copy(String str, String str2, String str3, String str4, int i, int i2, String str5, String str6, String str7, String str8, String str9, int i3, String str10, String str11, int i4, int i5, String str12, int i6, int i7, String str13, boolean z, int i8, int i9, int i10, int i11, String str14, String str15, boolean z2, int i12, int i13, int i14, int i15, String str16, int i16, String str17, String str18, String str19, String str20, String str21, int i17, String str22, String str23, String str24, String str25, String str26, String str27, boolean z3, boolean z4, int i18) {
            C1907tw.OooO0o0(str, "_id");
            C1907tw.OooO0o0(str2, "_id_hash");
            C1907tw.OooO0o0(str3, "name");
            C1907tw.OooO0o0(str4, "actors");
            C1907tw.OooO0o0(str5, "bundle_id");
            C1907tw.OooO0o0(str6, "category");
            C1907tw.OooO0o0(str7, "cover_full");
            C1907tw.OooO0o0(str8, "cover");
            C1907tw.OooO0o0(str9, "cover_thumb");
            C1907tw.OooO0o0(str10, "desc");
            C1907tw.OooO0o0(str11, "directors");
            C1907tw.OooO0o0(str12, "good");
            C1907tw.OooO0o0(str13, "img_url");
            C1907tw.OooO0o0(str14, "mv_share");
            C1907tw.OooO0o0(str15, "mv_type");
            C1907tw.OooO0o0(str16, "publisher");
            C1907tw.OooO0o0(str17, "refresh_at");
            C1907tw.OooO0o0(str18, "source_1080");
            C1907tw.OooO0o0(str19, "source_240");
            C1907tw.OooO0o0(str20, "source_480");
            C1907tw.OooO0o0(str21, "source_720");
            C1907tw.OooO0o0(str22, "tags");
            C1907tw.OooO0o0(str23, "title");
            C1907tw.OooO0o0(str24, "type");
            C1907tw.OooO0o0(str25, "url");
            C1907tw.OooO0o0(str26, "v_ext");
            C1907tw.OooO0o0(str27, "via");
            return new C1010T(str, str2, str3, str4, i, i2, str5, str6, str7, str8, str9, i3, str10, str11, i4, i5, str12, i6, i7, str13, z, i8, i9, i10, i11, str14, str15, z2, i12, i13, i14, i15, str16, i16, str17, str18, str19, str20, str21, i17, str22, str23, str24, str25, str26, str27, z3, z4, i18);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1010T)) {
                return false;
            }
            C1010T t = (C1010T) obj;
            return C1907tw.OooO00o(this._id, t._id) && C1907tw.OooO00o(this._id_hash, t._id_hash) && C1907tw.OooO00o(this.name, t.name) && C1907tw.OooO00o(this.actors, t.actors) && this.apptype == t.apptype && this.belong_id == t.belong_id && C1907tw.OooO00o(this.bundle_id, t.bundle_id) && C1907tw.OooO00o(this.category, t.category) && C1907tw.OooO00o(this.cover_full, t.cover_full) && C1907tw.OooO00o(this.cover, t.cover) && C1907tw.OooO00o(this.cover_thumb, t.cover_thumb) && this.created_at == t.created_at && C1907tw.OooO00o(this.desc, t.desc) && C1907tw.OooO00o(this.directors, t.directors) && this.dislike == t.dislike && this.duration == t.duration && C1907tw.OooO00o(this.good, t.good) && this.height == t.height && this.f627id == t.f627id && C1907tw.OooO00o(this.img_url, t.img_url) && this.isSaved == t.isSaved && this.is_deleted == t.is_deleted && this.isfree == t.isfree && this.level == t.level && this.like == t.like && C1907tw.OooO00o(this.mv_share, t.mv_share) && C1907tw.OooO00o(this.mv_type, t.mv_type) && this.f2190new == t.f2190new && this.onshelf_tm == t.onshelf_tm && this.price == t.price && this.proxy_channel == t.proxy_channel && this.proxy_level == t.proxy_level && C1907tw.OooO00o(this.publisher, t.publisher) && this.rating == t.rating && C1907tw.OooO00o(this.refresh_at, t.refresh_at) && C1907tw.OooO00o(this.source_1080, t.source_1080) && C1907tw.OooO00o(this.source_240, t.source_240) && C1907tw.OooO00o(this.source_480, t.source_480) && C1907tw.OooO00o(this.source_720, t.source_720) && this.status == t.status && C1907tw.OooO00o(this.tags, t.tags) && C1907tw.OooO00o(this.title, t.title) && C1907tw.OooO00o(this.type, t.type) && C1907tw.OooO00o(this.url, t.url) && C1907tw.OooO00o(this.v_ext, t.v_ext) && C1907tw.OooO00o(this.via, t.via) && this.vote_dislike == t.vote_dislike && this.vote_like == t.vote_like && this.width == t.width;
        }

        public final String getActors() {
            return this.actors;
        }

        public final int getApptype() {
            return this.apptype;
        }

        public final int getBelong_id() {
            return this.belong_id;
        }

        public final String getBundle_id() {
            return this.bundle_id;
        }

        public final String getCategory() {
            return this.category;
        }

        public final String getCover() {
            return this.cover;
        }

        public final String getCover_full() {
            return this.cover_full;
        }

        public final String getCover_thumb() {
            return this.cover_thumb;
        }

        public final int getCreated_at() {
            return this.created_at;
        }

        public final String getDesc() {
            return this.desc;
        }

        public final String getDirectors() {
            return this.directors;
        }

        public final int getDislike() {
            return this.dislike;
        }

        public final int getDuration() {
            return this.duration;
        }

        public final String getGood() {
            return this.good;
        }

        public final int getHeight() {
            return this.height;
        }

        public final int getId() {
            return this.f627id;
        }

        public final String getImg_url() {
            return this.img_url;
        }

        public final int getIsfree() {
            return this.isfree;
        }

        public final int getLevel() {
            return this.level;
        }

        public final int getLike() {
            return this.like;
        }

        public final String getMv_share() {
            return this.mv_share;
        }

        public final String getMv_type() {
            return this.mv_type;
        }

        public final String getName() {
            return this.name;
        }

        public final boolean getNew() {
            return this.f2190new;
        }

        public final int getOnshelf_tm() {
            return this.onshelf_tm;
        }

        public final int getPrice() {
            return this.price;
        }

        public final int getProxy_channel() {
            return this.proxy_channel;
        }

        public final int getProxy_level() {
            return this.proxy_level;
        }

        public final String getPublisher() {
            return this.publisher;
        }

        public final int getRating() {
            return this.rating;
        }

        public final String getRefresh_at() {
            return this.refresh_at;
        }

        public final String getSource_1080() {
            return this.source_1080;
        }

        public final String getSource_240() {
            return this.source_240;
        }

        public final String getSource_480() {
            return this.source_480;
        }

        public final String getSource_720() {
            return this.source_720;
        }

        public final int getStatus() {
            return this.status;
        }

        public final String getTags() {
            return this.tags;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getType() {
            return this.type;
        }

        public final String getUrl() {
            return this.url;
        }

        public final String getV_ext() {
            return this.v_ext;
        }

        public final String getVia() {
            return this.via;
        }

        public final boolean getVote_dislike() {
            return this.vote_dislike;
        }

        public final boolean getVote_like() {
            return this.vote_like;
        }

        public final int getWidth() {
            return this.width;
        }

        public final String get_id() {
            return this._id;
        }

        public final String get_id_hash() {
            return this._id_hash;
        }

        public int hashCode() {
            String str = this._id;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this._id_hash;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.name;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.actors;
            int hashCode4 = (((((hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.apptype) * 31) + this.belong_id) * 31;
            String str5 = this.bundle_id;
            int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.category;
            int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.cover_full;
            int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.cover;
            int hashCode8 = (hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
            String str9 = this.cover_thumb;
            int hashCode9 = (((hashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31) + this.created_at) * 31;
            String str10 = this.desc;
            int hashCode10 = (hashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
            String str11 = this.directors;
            int hashCode11 = (((((hashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31) + this.dislike) * 31) + this.duration) * 31;
            String str12 = this.good;
            int hashCode12 = (((((hashCode11 + (str12 != null ? str12.hashCode() : 0)) * 31) + this.height) * 31) + this.f627id) * 31;
            String str13 = this.img_url;
            int hashCode13 = (hashCode12 + (str13 != null ? str13.hashCode() : 0)) * 31;
            boolean z = this.isSaved;
            int i2 = 1;
            if (z) {
                z = true;
            }
            int i3 = z ? 1 : 0;
            int i4 = z ? 1 : 0;
            int i5 = (((((((((hashCode13 + i3) * 31) + this.is_deleted) * 31) + this.isfree) * 31) + this.level) * 31) + this.like) * 31;
            String str14 = this.mv_share;
            int hashCode14 = (i5 + (str14 != null ? str14.hashCode() : 0)) * 31;
            String str15 = this.mv_type;
            int hashCode15 = (hashCode14 + (str15 != null ? str15.hashCode() : 0)) * 31;
            boolean z2 = this.f2190new;
            if (z2) {
                z2 = true;
            }
            int i6 = z2 ? 1 : 0;
            int i7 = z2 ? 1 : 0;
            int i8 = (((((((((hashCode15 + i6) * 31) + this.onshelf_tm) * 31) + this.price) * 31) + this.proxy_channel) * 31) + this.proxy_level) * 31;
            String str16 = this.publisher;
            int hashCode16 = (((i8 + (str16 != null ? str16.hashCode() : 0)) * 31) + this.rating) * 31;
            String str17 = this.refresh_at;
            int hashCode17 = (hashCode16 + (str17 != null ? str17.hashCode() : 0)) * 31;
            String str18 = this.source_1080;
            int hashCode18 = (hashCode17 + (str18 != null ? str18.hashCode() : 0)) * 31;
            String str19 = this.source_240;
            int hashCode19 = (hashCode18 + (str19 != null ? str19.hashCode() : 0)) * 31;
            String str20 = this.source_480;
            int hashCode20 = (hashCode19 + (str20 != null ? str20.hashCode() : 0)) * 31;
            String str21 = this.source_720;
            int hashCode21 = (((hashCode20 + (str21 != null ? str21.hashCode() : 0)) * 31) + this.status) * 31;
            String str22 = this.tags;
            int hashCode22 = (hashCode21 + (str22 != null ? str22.hashCode() : 0)) * 31;
            String str23 = this.title;
            int hashCode23 = (hashCode22 + (str23 != null ? str23.hashCode() : 0)) * 31;
            String str24 = this.type;
            int hashCode24 = (hashCode23 + (str24 != null ? str24.hashCode() : 0)) * 31;
            String str25 = this.url;
            int hashCode25 = (hashCode24 + (str25 != null ? str25.hashCode() : 0)) * 31;
            String str26 = this.v_ext;
            int hashCode26 = (hashCode25 + (str26 != null ? str26.hashCode() : 0)) * 31;
            String str27 = this.via;
            if (str27 != null) {
                i = str27.hashCode();
            }
            int i9 = (hashCode26 + i) * 31;
            boolean z3 = this.vote_dislike;
            if (z3) {
                z3 = true;
            }
            int i10 = z3 ? 1 : 0;
            int i11 = z3 ? 1 : 0;
            int i12 = (i9 + i10) * 31;
            boolean z4 = this.vote_like;
            if (!z4) {
                i2 = z4 ? 1 : 0;
            }
            return ((i12 + i2) * 31) + this.width;
        }

        public final boolean isSaved() {
            return this.isSaved;
        }

        public final int is_deleted() {
            return this.is_deleted;
        }

        public String toString() {
            return "T(_id=" + this._id + ", _id_hash=" + this._id_hash + ", name=" + this.name + ", actors=" + this.actors + ", apptype=" + this.apptype + ", belong_id=" + this.belong_id + ", bundle_id=" + this.bundle_id + ", category=" + this.category + ", cover_full=" + this.cover_full + ", cover=" + this.cover + ", cover_thumb=" + this.cover_thumb + ", created_at=" + this.created_at + ", desc=" + this.desc + ", directors=" + this.directors + ", dislike=" + this.dislike + ", duration=" + this.duration + ", good=" + this.good + ", height=" + this.height + ", id=" + this.f627id + ", img_url=" + this.img_url + ", isSaved=" + this.isSaved + ", is_deleted=" + this.is_deleted + ", isfree=" + this.isfree + ", level=" + this.level + ", like=" + this.like + ", mv_share=" + this.mv_share + ", mv_type=" + this.mv_type + ", new=" + this.f2190new + ", onshelf_tm=" + this.onshelf_tm + ", price=" + this.price + ", proxy_channel=" + this.proxy_channel + ", proxy_level=" + this.proxy_level + ", publisher=" + this.publisher + ", rating=" + this.rating + ", refresh_at=" + this.refresh_at + ", source_1080=" + this.source_1080 + ", source_240=" + this.source_240 + ", source_480=" + this.source_480 + ", source_720=" + this.source_720 + ", status=" + this.status + ", tags=" + this.tags + ", title=" + this.title + ", type=" + this.type + ", url=" + this.url + ", v_ext=" + this.v_ext + ", via=" + this.via + ", vote_dislike=" + this.vote_dislike + ", vote_like=" + this.vote_like + ", width=" + this.width + ")";
        }
    }

    public BaseEntity(List<C1010T> list, Page page, int i) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(page, "page");
        this.data = list;
        this.page = page;
        this.status = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BaseEntity copy$default(BaseEntity baseEntity, List list, Page page, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = baseEntity.data;
        }
        if ((i2 & 2) != 0) {
            page = baseEntity.page;
        }
        if ((i2 & 4) != 0) {
            i = baseEntity.status;
        }
        return baseEntity.copy(list, page, i);
    }

    public final List<C1010T> component1() {
        return this.data;
    }

    public final Page component2() {
        return this.page;
    }

    public final int component3() {
        return this.status;
    }

    public final BaseEntity copy(List<C1010T> list, Page page, int i) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(page, "page");
        return new BaseEntity(list, page, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BaseEntity)) {
            return false;
        }
        BaseEntity baseEntity = (BaseEntity) obj;
        return C1907tw.OooO00o(this.data, baseEntity.data) && C1907tw.OooO00o(this.page, baseEntity.page) && this.status == baseEntity.status;
    }

    public final List<C1010T> getData() {
        return this.data;
    }

    public final Page getPage() {
        return this.page;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        List<C1010T> list = this.data;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        Page page = this.page;
        if (page != null) {
            i = page.hashCode();
        }
        return ((hashCode + i) * 31) + this.status;
    }

    public String toString() {
        return "BaseEntity(data=" + this.data + ", page=" + this.page + ", status=" + this.status + ")";
    }
}
