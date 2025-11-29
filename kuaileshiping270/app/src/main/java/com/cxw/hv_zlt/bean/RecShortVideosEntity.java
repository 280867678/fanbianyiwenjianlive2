package com.cxw.hv_zlt.bean;

import com.google.android.exoplayer2.extractor.flv.ScriptTagPayloadReader;
import com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes6.dex */
public final class RecShortVideosEntity {
    public final String count_down;
    public final int currentPage;
    public final int hasNextPage;
    public final List<C1037T> list;
    public final int totalPage;

    /* renamed from: com.cxw.hv_zlt.bean.RecShortVideosEntity$T */
    /* loaded from: classes6.dex */
    public static final class C1037T {
        public final String author_uuid;
        public final int comment_num;
        public final String domain_uuid;
        public final String duration;
        public final int durationInt;
        public final String encryption_video_url;
        public final String img;
        public final int img_height;
        public final int img_width;
        public final int isBuy;
        public final int is_anti;
        public final int is_follow;
        public final int is_star;
        public final int member_price;
        public final String name;
        public final int payment_type;
        public final int price;
        public final String related_video_time;
        public final String related_video_uuid;
        public final String release_date;
        public final int screen_type;
        public final int star_num;
        public final String tag_uuid;
        public final String title;
        public final String value_uuid;
        public final String video_key_uuid;
        public final String video_uuid;
        public final String webm;
        public final String webm_key;
        public final String webm_link;

        public C1037T(String str, int i, String str2, String str3, int i2, String str4, String str5, int i3, int i4, int i5, int i6, int i7, int i8, int i9, String str6, int i10, int i11, String str7, String str8, String str9, int i12, int i13, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17) {
            C1907tw.OooO0o0(str, "author_uuid");
            C1907tw.OooO0o0(str2, "domain_uuid");
            C1907tw.OooO0o0(str3, ScriptTagPayloadReader.KEY_DURATION);
            C1907tw.OooO0o0(str4, "encryption_video_url");
            C1907tw.OooO0o0(str5, "img");
            C1907tw.OooO0o0(str6, "name");
            C1907tw.OooO0o0(str7, "related_video_time");
            C1907tw.OooO0o0(str8, "related_video_uuid");
            C1907tw.OooO0o0(str9, "release_date");
            C1907tw.OooO0o0(str10, "tag_uuid");
            C1907tw.OooO0o0(str11, "title");
            C1907tw.OooO0o0(str12, "value_uuid");
            C1907tw.OooO0o0(str13, "video_key_uuid");
            C1907tw.OooO0o0(str14, "video_uuid");
            C1907tw.OooO0o0(str15, MatroskaExtractor.DOC_TYPE_WEBM);
            C1907tw.OooO0o0(str16, "webm_key");
            C1907tw.OooO0o0(str17, "webm_link");
            this.author_uuid = str;
            this.comment_num = i;
            this.domain_uuid = str2;
            this.duration = str3;
            this.durationInt = i2;
            this.encryption_video_url = str4;
            this.img = str5;
            this.img_height = i3;
            this.img_width = i4;
            this.isBuy = i5;
            this.is_anti = i6;
            this.is_follow = i7;
            this.is_star = i8;
            this.member_price = i9;
            this.name = str6;
            this.payment_type = i10;
            this.price = i11;
            this.related_video_time = str7;
            this.related_video_uuid = str8;
            this.release_date = str9;
            this.screen_type = i12;
            this.star_num = i13;
            this.tag_uuid = str10;
            this.title = str11;
            this.value_uuid = str12;
            this.video_key_uuid = str13;
            this.video_uuid = str14;
            this.webm = str15;
            this.webm_key = str16;
            this.webm_link = str17;
        }

        public final String component1() {
            return this.author_uuid;
        }

        public final int component10() {
            return this.isBuy;
        }

        public final int component11() {
            return this.is_anti;
        }

        public final int component12() {
            return this.is_follow;
        }

        public final int component13() {
            return this.is_star;
        }

        public final int component14() {
            return this.member_price;
        }

        public final String component15() {
            return this.name;
        }

        public final int component16() {
            return this.payment_type;
        }

        public final int component17() {
            return this.price;
        }

        public final String component18() {
            return this.related_video_time;
        }

        public final String component19() {
            return this.related_video_uuid;
        }

        public final int component2() {
            return this.comment_num;
        }

        public final String component20() {
            return this.release_date;
        }

        public final int component21() {
            return this.screen_type;
        }

        public final int component22() {
            return this.star_num;
        }

        public final String component23() {
            return this.tag_uuid;
        }

        public final String component24() {
            return this.title;
        }

        public final String component25() {
            return this.value_uuid;
        }

        public final String component26() {
            return this.video_key_uuid;
        }

        public final String component27() {
            return this.video_uuid;
        }

        public final String component28() {
            return this.webm;
        }

        public final String component29() {
            return this.webm_key;
        }

        public final String component3() {
            return this.domain_uuid;
        }

        public final String component30() {
            return this.webm_link;
        }

        public final String component4() {
            return this.duration;
        }

        public final int component5() {
            return this.durationInt;
        }

        public final String component6() {
            return this.encryption_video_url;
        }

        public final String component7() {
            return this.img;
        }

        public final int component8() {
            return this.img_height;
        }

        public final int component9() {
            return this.img_width;
        }

        public final C1037T copy(String str, int i, String str2, String str3, int i2, String str4, String str5, int i3, int i4, int i5, int i6, int i7, int i8, int i9, String str6, int i10, int i11, String str7, String str8, String str9, int i12, int i13, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17) {
            C1907tw.OooO0o0(str, "author_uuid");
            C1907tw.OooO0o0(str2, "domain_uuid");
            C1907tw.OooO0o0(str3, ScriptTagPayloadReader.KEY_DURATION);
            C1907tw.OooO0o0(str4, "encryption_video_url");
            C1907tw.OooO0o0(str5, "img");
            C1907tw.OooO0o0(str6, "name");
            C1907tw.OooO0o0(str7, "related_video_time");
            C1907tw.OooO0o0(str8, "related_video_uuid");
            C1907tw.OooO0o0(str9, "release_date");
            C1907tw.OooO0o0(str10, "tag_uuid");
            C1907tw.OooO0o0(str11, "title");
            C1907tw.OooO0o0(str12, "value_uuid");
            C1907tw.OooO0o0(str13, "video_key_uuid");
            C1907tw.OooO0o0(str14, "video_uuid");
            C1907tw.OooO0o0(str15, MatroskaExtractor.DOC_TYPE_WEBM);
            C1907tw.OooO0o0(str16, "webm_key");
            C1907tw.OooO0o0(str17, "webm_link");
            return new C1037T(str, i, str2, str3, i2, str4, str5, i3, i4, i5, i6, i7, i8, i9, str6, i10, i11, str7, str8, str9, i12, i13, str10, str11, str12, str13, str14, str15, str16, str17);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1037T)) {
                return false;
            }
            C1037T t = (C1037T) obj;
            return C1907tw.OooO00o(this.author_uuid, t.author_uuid) && this.comment_num == t.comment_num && C1907tw.OooO00o(this.domain_uuid, t.domain_uuid) && C1907tw.OooO00o(this.duration, t.duration) && this.durationInt == t.durationInt && C1907tw.OooO00o(this.encryption_video_url, t.encryption_video_url) && C1907tw.OooO00o(this.img, t.img) && this.img_height == t.img_height && this.img_width == t.img_width && this.isBuy == t.isBuy && this.is_anti == t.is_anti && this.is_follow == t.is_follow && this.is_star == t.is_star && this.member_price == t.member_price && C1907tw.OooO00o(this.name, t.name) && this.payment_type == t.payment_type && this.price == t.price && C1907tw.OooO00o(this.related_video_time, t.related_video_time) && C1907tw.OooO00o(this.related_video_uuid, t.related_video_uuid) && C1907tw.OooO00o(this.release_date, t.release_date) && this.screen_type == t.screen_type && this.star_num == t.star_num && C1907tw.OooO00o(this.tag_uuid, t.tag_uuid) && C1907tw.OooO00o(this.title, t.title) && C1907tw.OooO00o(this.value_uuid, t.value_uuid) && C1907tw.OooO00o(this.video_key_uuid, t.video_key_uuid) && C1907tw.OooO00o(this.video_uuid, t.video_uuid) && C1907tw.OooO00o(this.webm, t.webm) && C1907tw.OooO00o(this.webm_key, t.webm_key) && C1907tw.OooO00o(this.webm_link, t.webm_link);
        }

        public final String getAuthor_uuid() {
            return this.author_uuid;
        }

        public final int getComment_num() {
            return this.comment_num;
        }

        public final String getDomain_uuid() {
            return this.domain_uuid;
        }

        public final String getDuration() {
            return this.duration;
        }

        public final int getDurationInt() {
            return this.durationInt;
        }

        public final String getEncryption_video_url() {
            return this.encryption_video_url;
        }

        public final String getImg() {
            return this.img;
        }

        public final int getImg_height() {
            return this.img_height;
        }

        public final int getImg_width() {
            return this.img_width;
        }

        public final int getMember_price() {
            return this.member_price;
        }

        public final String getName() {
            return this.name;
        }

        public final int getPayment_type() {
            return this.payment_type;
        }

        public final int getPrice() {
            return this.price;
        }

        public final String getRelated_video_time() {
            return this.related_video_time;
        }

        public final String getRelated_video_uuid() {
            return this.related_video_uuid;
        }

        public final String getRelease_date() {
            return this.release_date;
        }

        public final int getScreen_type() {
            return this.screen_type;
        }

        public final int getStar_num() {
            return this.star_num;
        }

        public final String getTag_uuid() {
            return this.tag_uuid;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getValue_uuid() {
            return this.value_uuid;
        }

        public final String getVideo_key_uuid() {
            return this.video_key_uuid;
        }

        public final String getVideo_uuid() {
            return this.video_uuid;
        }

        public final String getWebm() {
            return this.webm;
        }

        public final String getWebm_key() {
            return this.webm_key;
        }

        public final String getWebm_link() {
            return this.webm_link;
        }

        public int hashCode() {
            String str = this.author_uuid;
            int i = 0;
            int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.comment_num) * 31;
            String str2 = this.domain_uuid;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.duration;
            int hashCode3 = (((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.durationInt) * 31;
            String str4 = this.encryption_video_url;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.img;
            int hashCode5 = (((((((((((((((hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.img_height) * 31) + this.img_width) * 31) + this.isBuy) * 31) + this.is_anti) * 31) + this.is_follow) * 31) + this.is_star) * 31) + this.member_price) * 31;
            String str6 = this.name;
            int hashCode6 = (((((hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.payment_type) * 31) + this.price) * 31;
            String str7 = this.related_video_time;
            int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.related_video_uuid;
            int hashCode8 = (hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
            String str9 = this.release_date;
            int hashCode9 = (((((hashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31) + this.screen_type) * 31) + this.star_num) * 31;
            String str10 = this.tag_uuid;
            int hashCode10 = (hashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
            String str11 = this.title;
            int hashCode11 = (hashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31;
            String str12 = this.value_uuid;
            int hashCode12 = (hashCode11 + (str12 != null ? str12.hashCode() : 0)) * 31;
            String str13 = this.video_key_uuid;
            int hashCode13 = (hashCode12 + (str13 != null ? str13.hashCode() : 0)) * 31;
            String str14 = this.video_uuid;
            int hashCode14 = (hashCode13 + (str14 != null ? str14.hashCode() : 0)) * 31;
            String str15 = this.webm;
            int hashCode15 = (hashCode14 + (str15 != null ? str15.hashCode() : 0)) * 31;
            String str16 = this.webm_key;
            int hashCode16 = (hashCode15 + (str16 != null ? str16.hashCode() : 0)) * 31;
            String str17 = this.webm_link;
            if (str17 != null) {
                i = str17.hashCode();
            }
            return hashCode16 + i;
        }

        public final int isBuy() {
            return this.isBuy;
        }

        public final int is_anti() {
            return this.is_anti;
        }

        public final int is_follow() {
            return this.is_follow;
        }

        public final int is_star() {
            return this.is_star;
        }

        public String toString() {
            return "T(author_uuid=" + this.author_uuid + ", comment_num=" + this.comment_num + ", domain_uuid=" + this.domain_uuid + ", duration=" + this.duration + ", durationInt=" + this.durationInt + ", encryption_video_url=" + this.encryption_video_url + ", img=" + this.img + ", img_height=" + this.img_height + ", img_width=" + this.img_width + ", isBuy=" + this.isBuy + ", is_anti=" + this.is_anti + ", is_follow=" + this.is_follow + ", is_star=" + this.is_star + ", member_price=" + this.member_price + ", name=" + this.name + ", payment_type=" + this.payment_type + ", price=" + this.price + ", related_video_time=" + this.related_video_time + ", related_video_uuid=" + this.related_video_uuid + ", release_date=" + this.release_date + ", screen_type=" + this.screen_type + ", star_num=" + this.star_num + ", tag_uuid=" + this.tag_uuid + ", title=" + this.title + ", value_uuid=" + this.value_uuid + ", video_key_uuid=" + this.video_key_uuid + ", video_uuid=" + this.video_uuid + ", webm=" + this.webm + ", webm_key=" + this.webm_key + ", webm_link=" + this.webm_link + ")";
        }
    }

    public RecShortVideosEntity(String str, int i, int i2, List<C1037T> list, int i3) {
        C1907tw.OooO0o0(str, "count_down");
        C1907tw.OooO0o0(list, "list");
        this.count_down = str;
        this.currentPage = i;
        this.hasNextPage = i2;
        this.list = list;
        this.totalPage = i3;
    }

    public static /* synthetic */ RecShortVideosEntity copy$default(RecShortVideosEntity recShortVideosEntity, String str, int i, int i2, List list, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = recShortVideosEntity.count_down;
        }
        if ((i4 & 2) != 0) {
            i = recShortVideosEntity.currentPage;
        }
        int i5 = i;
        if ((i4 & 4) != 0) {
            i2 = recShortVideosEntity.hasNextPage;
        }
        int i6 = i2;
        List<C1037T> list2 = list;
        if ((i4 & 8) != 0) {
            list2 = recShortVideosEntity.list;
        }
        List list3 = list2;
        if ((i4 & 16) != 0) {
            i3 = recShortVideosEntity.totalPage;
        }
        return recShortVideosEntity.copy(str, i5, i6, list3, i3);
    }

    public final String component1() {
        return this.count_down;
    }

    public final int component2() {
        return this.currentPage;
    }

    public final int component3() {
        return this.hasNextPage;
    }

    public final List<C1037T> component4() {
        return this.list;
    }

    public final int component5() {
        return this.totalPage;
    }

    public final RecShortVideosEntity copy(String str, int i, int i2, List<C1037T> list, int i3) {
        C1907tw.OooO0o0(str, "count_down");
        C1907tw.OooO0o0(list, "list");
        return new RecShortVideosEntity(str, i, i2, list, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecShortVideosEntity)) {
            return false;
        }
        RecShortVideosEntity recShortVideosEntity = (RecShortVideosEntity) obj;
        return C1907tw.OooO00o(this.count_down, recShortVideosEntity.count_down) && this.currentPage == recShortVideosEntity.currentPage && this.hasNextPage == recShortVideosEntity.hasNextPage && C1907tw.OooO00o(this.list, recShortVideosEntity.list) && this.totalPage == recShortVideosEntity.totalPage;
    }

    public final String getCount_down() {
        return this.count_down;
    }

    public final int getCurrentPage() {
        return this.currentPage;
    }

    public final int getHasNextPage() {
        return this.hasNextPage;
    }

    public final List<C1037T> getList() {
        return this.list;
    }

    public final int getTotalPage() {
        return this.totalPage;
    }

    public int hashCode() {
        String str = this.count_down;
        int i = 0;
        int hashCode = (((((str != null ? str.hashCode() : 0) * 31) + this.currentPage) * 31) + this.hasNextPage) * 31;
        List<C1037T> list = this.list;
        if (list != null) {
            i = list.hashCode();
        }
        return ((hashCode + i) * 31) + this.totalPage;
    }

    public String toString() {
        return "RecShortVideosEntity(count_down=" + this.count_down + ", currentPage=" + this.currentPage + ", hasNextPage=" + this.hasNextPage + ", list=" + this.list + ", totalPage=" + this.totalPage + ")";
    }
}
