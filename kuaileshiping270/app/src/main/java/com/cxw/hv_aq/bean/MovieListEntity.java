package com.cxw.hv_aq.bean;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.upstream.DefaultDataSource;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class MovieListEntity extends ArrayList<Data> {

    /* loaded from: classes3.dex */
    public static final class Data {
        public final String actor;
        public final int adv_type;
        public final int classify_id;
        public final String classify_zt_ids;
        public final int comment_count;
        public final String content;
        public final String cover;
        public final String cover_big;
        public final String createtime;
        public final String data_type;
        public final String desc;
        public final String director;
        public final String en_title;

        /* renamed from: id */
        public final int f176id;
        public final String image;
        public final int is_vip;
        public final int item_id;
        public final String keywords;
        public final int laud_count;
        public final String name;
        public final String other_name;
        public final int play_count;
        public final String point;
        public final int pos_id;
        public final String score;
        public final String sets;
        public final int sort;
        public final int stamp_count;
        public final int status;
        public final String title;
        public final int top_count;
        public final String updatetime;
        public final String url;
        public final String video_url;

        public Data(String str, int i, int i2, String str2, int i3, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i4, String str11, int i5, int i6, String str12, int i7, String str13, String str14, int i8, String str15, int i9, String str16, String str17, int i10, int i11, int i12, String str18, int i13, String str19, String str20, String str21) {
            C1907tw.OooO0o0(str, "actor");
            C1907tw.OooO0o0(str2, "classify_zt_ids");
            C1907tw.OooO0o0(str3, DefaultDataSource.SCHEME_CONTENT);
            C1907tw.OooO0o0(str4, "cover");
            C1907tw.OooO0o0(str5, "cover_big");
            C1907tw.OooO0o0(str6, "createtime");
            C1907tw.OooO0o0(str7, "data_type");
            C1907tw.OooO0o0(str8, "desc");
            C1907tw.OooO0o0(str9, "director");
            C1907tw.OooO0o0(str10, "en_title");
            C1907tw.OooO0o0(str11, TtmlNode.TAG_IMAGE);
            C1907tw.OooO0o0(str12, "keywords");
            C1907tw.OooO0o0(str13, "name");
            C1907tw.OooO0o0(str14, "other_name");
            C1907tw.OooO0o0(str15, "point");
            C1907tw.OooO0o0(str16, "score");
            C1907tw.OooO0o0(str17, "sets");
            C1907tw.OooO0o0(str18, "title");
            C1907tw.OooO0o0(str19, "updatetime");
            C1907tw.OooO0o0(str20, "url");
            C1907tw.OooO0o0(str21, "video_url");
            this.actor = str;
            this.adv_type = i;
            this.classify_id = i2;
            this.classify_zt_ids = str2;
            this.comment_count = i3;
            this.content = str3;
            this.cover = str4;
            this.cover_big = str5;
            this.createtime = str6;
            this.data_type = str7;
            this.desc = str8;
            this.director = str9;
            this.en_title = str10;
            this.f176id = i4;
            this.image = str11;
            this.is_vip = i5;
            this.item_id = i6;
            this.keywords = str12;
            this.laud_count = i7;
            this.name = str13;
            this.other_name = str14;
            this.play_count = i8;
            this.point = str15;
            this.pos_id = i9;
            this.score = str16;
            this.sets = str17;
            this.sort = i10;
            this.stamp_count = i11;
            this.status = i12;
            this.title = str18;
            this.top_count = i13;
            this.updatetime = str19;
            this.url = str20;
            this.video_url = str21;
        }

        public final String component1() {
            return this.actor;
        }

        public final String component10() {
            return this.data_type;
        }

        public final String component11() {
            return this.desc;
        }

        public final String component12() {
            return this.director;
        }

        public final String component13() {
            return this.en_title;
        }

        public final int component14() {
            return this.f176id;
        }

        public final String component15() {
            return this.image;
        }

        public final int component16() {
            return this.is_vip;
        }

        public final int component17() {
            return this.item_id;
        }

        public final String component18() {
            return this.keywords;
        }

        public final int component19() {
            return this.laud_count;
        }

        public final int component2() {
            return this.adv_type;
        }

        public final String component20() {
            return this.name;
        }

        public final String component21() {
            return this.other_name;
        }

        public final int component22() {
            return this.play_count;
        }

        public final String component23() {
            return this.point;
        }

        public final int component24() {
            return this.pos_id;
        }

        public final String component25() {
            return this.score;
        }

        public final String component26() {
            return this.sets;
        }

        public final int component27() {
            return this.sort;
        }

        public final int component28() {
            return this.stamp_count;
        }

        public final int component29() {
            return this.status;
        }

        public final int component3() {
            return this.classify_id;
        }

        public final String component30() {
            return this.title;
        }

        public final int component31() {
            return this.top_count;
        }

        public final String component32() {
            return this.updatetime;
        }

        public final String component33() {
            return this.url;
        }

        public final String component34() {
            return this.video_url;
        }

        public final String component4() {
            return this.classify_zt_ids;
        }

        public final int component5() {
            return this.comment_count;
        }

        public final String component6() {
            return this.content;
        }

        public final String component7() {
            return this.cover;
        }

        public final String component8() {
            return this.cover_big;
        }

        public final String component9() {
            return this.createtime;
        }

        public final Data copy(String str, int i, int i2, String str2, int i3, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i4, String str11, int i5, int i6, String str12, int i7, String str13, String str14, int i8, String str15, int i9, String str16, String str17, int i10, int i11, int i12, String str18, int i13, String str19, String str20, String str21) {
            C1907tw.OooO0o0(str, "actor");
            C1907tw.OooO0o0(str2, "classify_zt_ids");
            C1907tw.OooO0o0(str3, DefaultDataSource.SCHEME_CONTENT);
            C1907tw.OooO0o0(str4, "cover");
            C1907tw.OooO0o0(str5, "cover_big");
            C1907tw.OooO0o0(str6, "createtime");
            C1907tw.OooO0o0(str7, "data_type");
            C1907tw.OooO0o0(str8, "desc");
            C1907tw.OooO0o0(str9, "director");
            C1907tw.OooO0o0(str10, "en_title");
            C1907tw.OooO0o0(str11, TtmlNode.TAG_IMAGE);
            C1907tw.OooO0o0(str12, "keywords");
            C1907tw.OooO0o0(str13, "name");
            C1907tw.OooO0o0(str14, "other_name");
            C1907tw.OooO0o0(str15, "point");
            C1907tw.OooO0o0(str16, "score");
            C1907tw.OooO0o0(str17, "sets");
            C1907tw.OooO0o0(str18, "title");
            C1907tw.OooO0o0(str19, "updatetime");
            C1907tw.OooO0o0(str20, "url");
            C1907tw.OooO0o0(str21, "video_url");
            return new Data(str, i, i2, str2, i3, str3, str4, str5, str6, str7, str8, str9, str10, i4, str11, i5, i6, str12, i7, str13, str14, i8, str15, i9, str16, str17, i10, i11, i12, str18, i13, str19, str20, str21);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Data)) {
                return false;
            }
            Data data = (Data) obj;
            return C1907tw.OooO00o(this.actor, data.actor) && this.adv_type == data.adv_type && this.classify_id == data.classify_id && C1907tw.OooO00o(this.classify_zt_ids, data.classify_zt_ids) && this.comment_count == data.comment_count && C1907tw.OooO00o(this.content, data.content) && C1907tw.OooO00o(this.cover, data.cover) && C1907tw.OooO00o(this.cover_big, data.cover_big) && C1907tw.OooO00o(this.createtime, data.createtime) && C1907tw.OooO00o(this.data_type, data.data_type) && C1907tw.OooO00o(this.desc, data.desc) && C1907tw.OooO00o(this.director, data.director) && C1907tw.OooO00o(this.en_title, data.en_title) && this.f176id == data.f176id && C1907tw.OooO00o(this.image, data.image) && this.is_vip == data.is_vip && this.item_id == data.item_id && C1907tw.OooO00o(this.keywords, data.keywords) && this.laud_count == data.laud_count && C1907tw.OooO00o(this.name, data.name) && C1907tw.OooO00o(this.other_name, data.other_name) && this.play_count == data.play_count && C1907tw.OooO00o(this.point, data.point) && this.pos_id == data.pos_id && C1907tw.OooO00o(this.score, data.score) && C1907tw.OooO00o(this.sets, data.sets) && this.sort == data.sort && this.stamp_count == data.stamp_count && this.status == data.status && C1907tw.OooO00o(this.title, data.title) && this.top_count == data.top_count && C1907tw.OooO00o(this.updatetime, data.updatetime) && C1907tw.OooO00o(this.url, data.url) && C1907tw.OooO00o(this.video_url, data.video_url);
        }

        public final String getActor() {
            return this.actor;
        }

        public final int getAdv_type() {
            return this.adv_type;
        }

        public final int getClassify_id() {
            return this.classify_id;
        }

        public final String getClassify_zt_ids() {
            return this.classify_zt_ids;
        }

        public final int getComment_count() {
            return this.comment_count;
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

        public final String getEn_title() {
            return this.en_title;
        }

        public final int getId() {
            return this.f176id;
        }

        public final String getImage() {
            return this.image;
        }

        public final int getItem_id() {
            return this.item_id;
        }

        public final String getKeywords() {
            return this.keywords;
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

        public final int getPlay_count() {
            return this.play_count;
        }

        public final String getPoint() {
            return this.point;
        }

        public final int getPos_id() {
            return this.pos_id;
        }

        public final String getScore() {
            return this.score;
        }

        public final String getSets() {
            return this.sets;
        }

        public final int getSort() {
            return this.sort;
        }

        public final int getStamp_count() {
            return this.stamp_count;
        }

        public final int getStatus() {
            return this.status;
        }

        public final String getTitle() {
            return this.title;
        }

        public final int getTop_count() {
            return this.top_count;
        }

        public final String getUpdatetime() {
            return this.updatetime;
        }

        public final String getUrl() {
            return this.url;
        }

        public final String getVideo_url() {
            return this.video_url;
        }

        public int hashCode() {
            String str = this.actor;
            int i = 0;
            int hashCode = (((((str != null ? str.hashCode() : 0) * 31) + this.adv_type) * 31) + this.classify_id) * 31;
            String str2 = this.classify_zt_ids;
            int hashCode2 = (((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.comment_count) * 31;
            String str3 = this.content;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.cover;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.cover_big;
            int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.createtime;
            int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.data_type;
            int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.desc;
            int hashCode8 = (hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
            String str9 = this.director;
            int hashCode9 = (hashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
            String str10 = this.en_title;
            int hashCode10 = (((hashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31) + this.f176id) * 31;
            String str11 = this.image;
            int hashCode11 = (((((hashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31) + this.is_vip) * 31) + this.item_id) * 31;
            String str12 = this.keywords;
            int hashCode12 = (((hashCode11 + (str12 != null ? str12.hashCode() : 0)) * 31) + this.laud_count) * 31;
            String str13 = this.name;
            int hashCode13 = (hashCode12 + (str13 != null ? str13.hashCode() : 0)) * 31;
            String str14 = this.other_name;
            int hashCode14 = (((hashCode13 + (str14 != null ? str14.hashCode() : 0)) * 31) + this.play_count) * 31;
            String str15 = this.point;
            int hashCode15 = (((hashCode14 + (str15 != null ? str15.hashCode() : 0)) * 31) + this.pos_id) * 31;
            String str16 = this.score;
            int hashCode16 = (hashCode15 + (str16 != null ? str16.hashCode() : 0)) * 31;
            String str17 = this.sets;
            int hashCode17 = (((((((hashCode16 + (str17 != null ? str17.hashCode() : 0)) * 31) + this.sort) * 31) + this.stamp_count) * 31) + this.status) * 31;
            String str18 = this.title;
            int hashCode18 = (((hashCode17 + (str18 != null ? str18.hashCode() : 0)) * 31) + this.top_count) * 31;
            String str19 = this.updatetime;
            int hashCode19 = (hashCode18 + (str19 != null ? str19.hashCode() : 0)) * 31;
            String str20 = this.url;
            int hashCode20 = (hashCode19 + (str20 != null ? str20.hashCode() : 0)) * 31;
            String str21 = this.video_url;
            if (str21 != null) {
                i = str21.hashCode();
            }
            return hashCode20 + i;
        }

        public final int is_vip() {
            return this.is_vip;
        }

        public String toString() {
            return "Data(actor=" + this.actor + ", adv_type=" + this.adv_type + ", classify_id=" + this.classify_id + ", classify_zt_ids=" + this.classify_zt_ids + ", comment_count=" + this.comment_count + ", content=" + this.content + ", cover=" + this.cover + ", cover_big=" + this.cover_big + ", createtime=" + this.createtime + ", data_type=" + this.data_type + ", desc=" + this.desc + ", director=" + this.director + ", en_title=" + this.en_title + ", id=" + this.f176id + ", image=" + this.image + ", is_vip=" + this.is_vip + ", item_id=" + this.item_id + ", keywords=" + this.keywords + ", laud_count=" + this.laud_count + ", name=" + this.name + ", other_name=" + this.other_name + ", play_count=" + this.play_count + ", point=" + this.point + ", pos_id=" + this.pos_id + ", score=" + this.score + ", sets=" + this.sets + ", sort=" + this.sort + ", stamp_count=" + this.stamp_count + ", status=" + this.status + ", title=" + this.title + ", top_count=" + this.top_count + ", updatetime=" + this.updatetime + ", url=" + this.url + ", video_url=" + this.video_url + ")";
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
