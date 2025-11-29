package com.cxw.hv_hhlz.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class ComicChapterEntity {
    public final List<Chapter> chapter_list;
    public final String coupon_pay_price;
    public final String is_limited_free;
    public final int page_num;
    public final int total_chapter;
    public final int total_page;

    /* loaded from: classes4.dex */
    public static final class Chapter {
        public final String ad_android_key;
        public final int ad_height;
        public final String ad_image;
        public final String ad_key;
        public final String ad_skip_url;
        public final String ad_subtitle;
        public final String ad_title;
        public final int ad_type;
        public final int ad_url_type;
        public final int ad_width;
        public final int advert_id;
        public final String chapter_id;
        public final String chapter_title;
        public final String display_label;
        public final String display_order;
        public final String is_book_coupon_pay;
        public final boolean is_buy_status;
        public final int is_vip;
        public final String small_cover;
        public final String subtitle;
        public final String update_time;

        public Chapter(String str, int i, String str2, String str3, String str4, String str5, String str6, int i2, int i3, int i4, int i5, String str7, String str8, String str9, String str10, String str11, boolean z, int i6, String str12, String str13, String str14) {
            C1907tw.OooO0o0(str, "ad_android_key");
            C1907tw.OooO0o0(str2, "ad_image");
            C1907tw.OooO0o0(str3, "ad_key");
            C1907tw.OooO0o0(str4, "ad_skip_url");
            C1907tw.OooO0o0(str5, "ad_subtitle");
            C1907tw.OooO0o0(str6, "ad_title");
            C1907tw.OooO0o0(str7, "chapter_id");
            C1907tw.OooO0o0(str8, "chapter_title");
            C1907tw.OooO0o0(str9, "display_label");
            C1907tw.OooO0o0(str10, "display_order");
            C1907tw.OooO0o0(str11, "is_book_coupon_pay");
            C1907tw.OooO0o0(str12, "small_cover");
            C1907tw.OooO0o0(str13, "subtitle");
            C1907tw.OooO0o0(str14, "update_time");
            this.ad_android_key = str;
            this.ad_height = i;
            this.ad_image = str2;
            this.ad_key = str3;
            this.ad_skip_url = str4;
            this.ad_subtitle = str5;
            this.ad_title = str6;
            this.ad_type = i2;
            this.ad_url_type = i3;
            this.ad_width = i4;
            this.advert_id = i5;
            this.chapter_id = str7;
            this.chapter_title = str8;
            this.display_label = str9;
            this.display_order = str10;
            this.is_book_coupon_pay = str11;
            this.is_buy_status = z;
            this.is_vip = i6;
            this.small_cover = str12;
            this.subtitle = str13;
            this.update_time = str14;
        }

        public final String component1() {
            return this.ad_android_key;
        }

        public final int component10() {
            return this.ad_width;
        }

        public final int component11() {
            return this.advert_id;
        }

        public final String component12() {
            return this.chapter_id;
        }

        public final String component13() {
            return this.chapter_title;
        }

        public final String component14() {
            return this.display_label;
        }

        public final String component15() {
            return this.display_order;
        }

        public final String component16() {
            return this.is_book_coupon_pay;
        }

        public final boolean component17() {
            return this.is_buy_status;
        }

        public final int component18() {
            return this.is_vip;
        }

        public final String component19() {
            return this.small_cover;
        }

        public final int component2() {
            return this.ad_height;
        }

        public final String component20() {
            return this.subtitle;
        }

        public final String component21() {
            return this.update_time;
        }

        public final String component3() {
            return this.ad_image;
        }

        public final String component4() {
            return this.ad_key;
        }

        public final String component5() {
            return this.ad_skip_url;
        }

        public final String component6() {
            return this.ad_subtitle;
        }

        public final String component7() {
            return this.ad_title;
        }

        public final int component8() {
            return this.ad_type;
        }

        public final int component9() {
            return this.ad_url_type;
        }

        public final Chapter copy(String str, int i, String str2, String str3, String str4, String str5, String str6, int i2, int i3, int i4, int i5, String str7, String str8, String str9, String str10, String str11, boolean z, int i6, String str12, String str13, String str14) {
            C1907tw.OooO0o0(str, "ad_android_key");
            C1907tw.OooO0o0(str2, "ad_image");
            C1907tw.OooO0o0(str3, "ad_key");
            C1907tw.OooO0o0(str4, "ad_skip_url");
            C1907tw.OooO0o0(str5, "ad_subtitle");
            C1907tw.OooO0o0(str6, "ad_title");
            C1907tw.OooO0o0(str7, "chapter_id");
            C1907tw.OooO0o0(str8, "chapter_title");
            C1907tw.OooO0o0(str9, "display_label");
            C1907tw.OooO0o0(str10, "display_order");
            C1907tw.OooO0o0(str11, "is_book_coupon_pay");
            C1907tw.OooO0o0(str12, "small_cover");
            C1907tw.OooO0o0(str13, "subtitle");
            C1907tw.OooO0o0(str14, "update_time");
            return new Chapter(str, i, str2, str3, str4, str5, str6, i2, i3, i4, i5, str7, str8, str9, str10, str11, z, i6, str12, str13, str14);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Chapter)) {
                return false;
            }
            Chapter chapter = (Chapter) obj;
            return C1907tw.OooO00o(this.ad_android_key, chapter.ad_android_key) && this.ad_height == chapter.ad_height && C1907tw.OooO00o(this.ad_image, chapter.ad_image) && C1907tw.OooO00o(this.ad_key, chapter.ad_key) && C1907tw.OooO00o(this.ad_skip_url, chapter.ad_skip_url) && C1907tw.OooO00o(this.ad_subtitle, chapter.ad_subtitle) && C1907tw.OooO00o(this.ad_title, chapter.ad_title) && this.ad_type == chapter.ad_type && this.ad_url_type == chapter.ad_url_type && this.ad_width == chapter.ad_width && this.advert_id == chapter.advert_id && C1907tw.OooO00o(this.chapter_id, chapter.chapter_id) && C1907tw.OooO00o(this.chapter_title, chapter.chapter_title) && C1907tw.OooO00o(this.display_label, chapter.display_label) && C1907tw.OooO00o(this.display_order, chapter.display_order) && C1907tw.OooO00o(this.is_book_coupon_pay, chapter.is_book_coupon_pay) && this.is_buy_status == chapter.is_buy_status && this.is_vip == chapter.is_vip && C1907tw.OooO00o(this.small_cover, chapter.small_cover) && C1907tw.OooO00o(this.subtitle, chapter.subtitle) && C1907tw.OooO00o(this.update_time, chapter.update_time);
        }

        public final String getAd_android_key() {
            return this.ad_android_key;
        }

        public final int getAd_height() {
            return this.ad_height;
        }

        public final String getAd_image() {
            return this.ad_image;
        }

        public final String getAd_key() {
            return this.ad_key;
        }

        public final String getAd_skip_url() {
            return this.ad_skip_url;
        }

        public final String getAd_subtitle() {
            return this.ad_subtitle;
        }

        public final String getAd_title() {
            return this.ad_title;
        }

        public final int getAd_type() {
            return this.ad_type;
        }

        public final int getAd_url_type() {
            return this.ad_url_type;
        }

        public final int getAd_width() {
            return this.ad_width;
        }

        public final int getAdvert_id() {
            return this.advert_id;
        }

        public final String getChapter_id() {
            return this.chapter_id;
        }

        public final String getChapter_title() {
            return this.chapter_title;
        }

        public final String getDisplay_label() {
            return this.display_label;
        }

        public final String getDisplay_order() {
            return this.display_order;
        }

        public final String getSmall_cover() {
            return this.small_cover;
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public final String getUpdate_time() {
            return this.update_time;
        }

        public int hashCode() {
            String str = this.ad_android_key;
            int i = 0;
            int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.ad_height) * 31;
            String str2 = this.ad_image;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.ad_key;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.ad_skip_url;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.ad_subtitle;
            int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.ad_title;
            int hashCode6 = (((((((((hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.ad_type) * 31) + this.ad_url_type) * 31) + this.ad_width) * 31) + this.advert_id) * 31;
            String str7 = this.chapter_id;
            int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.chapter_title;
            int hashCode8 = (hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
            String str9 = this.display_label;
            int hashCode9 = (hashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
            String str10 = this.display_order;
            int hashCode10 = (hashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
            String str11 = this.is_book_coupon_pay;
            int hashCode11 = (hashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31;
            boolean z = this.is_buy_status;
            if (z) {
                z = true;
            }
            int i2 = z ? 1 : 0;
            int i3 = z ? 1 : 0;
            int i4 = (((hashCode11 + i2) * 31) + this.is_vip) * 31;
            String str12 = this.small_cover;
            int hashCode12 = (i4 + (str12 != null ? str12.hashCode() : 0)) * 31;
            String str13 = this.subtitle;
            int hashCode13 = (hashCode12 + (str13 != null ? str13.hashCode() : 0)) * 31;
            String str14 = this.update_time;
            if (str14 != null) {
                i = str14.hashCode();
            }
            return hashCode13 + i;
        }

        public final String is_book_coupon_pay() {
            return this.is_book_coupon_pay;
        }

        public final boolean is_buy_status() {
            return this.is_buy_status;
        }

        public final int is_vip() {
            return this.is_vip;
        }

        public String toString() {
            return "Chapter(ad_android_key=" + this.ad_android_key + ", ad_height=" + this.ad_height + ", ad_image=" + this.ad_image + ", ad_key=" + this.ad_key + ", ad_skip_url=" + this.ad_skip_url + ", ad_subtitle=" + this.ad_subtitle + ", ad_title=" + this.ad_title + ", ad_type=" + this.ad_type + ", ad_url_type=" + this.ad_url_type + ", ad_width=" + this.ad_width + ", advert_id=" + this.advert_id + ", chapter_id=" + this.chapter_id + ", chapter_title=" + this.chapter_title + ", display_label=" + this.display_label + ", display_order=" + this.display_order + ", is_book_coupon_pay=" + this.is_book_coupon_pay + ", is_buy_status=" + this.is_buy_status + ", is_vip=" + this.is_vip + ", small_cover=" + this.small_cover + ", subtitle=" + this.subtitle + ", update_time=" + this.update_time + ")";
        }
    }

    public ComicChapterEntity(List<Chapter> list, String str, String str2, int i, int i2, int i3) {
        C1907tw.OooO0o0(list, "chapter_list");
        C1907tw.OooO0o0(str, "coupon_pay_price");
        C1907tw.OooO0o0(str2, "is_limited_free");
        this.chapter_list = list;
        this.coupon_pay_price = str;
        this.is_limited_free = str2;
        this.page_num = i;
        this.total_chapter = i2;
        this.total_page = i3;
    }

    public static /* synthetic */ ComicChapterEntity copy$default(ComicChapterEntity comicChapterEntity, List list, String str, String str2, int i, int i2, int i3, int i4, Object obj) {
        List<Chapter> list2 = list;
        if ((i4 & 1) != 0) {
            list2 = comicChapterEntity.chapter_list;
        }
        if ((i4 & 2) != 0) {
            str = comicChapterEntity.coupon_pay_price;
        }
        String str3 = str;
        if ((i4 & 4) != 0) {
            str2 = comicChapterEntity.is_limited_free;
        }
        String str4 = str2;
        if ((i4 & 8) != 0) {
            i = comicChapterEntity.page_num;
        }
        int i5 = i;
        if ((i4 & 16) != 0) {
            i2 = comicChapterEntity.total_chapter;
        }
        int i6 = i2;
        if ((i4 & 32) != 0) {
            i3 = comicChapterEntity.total_page;
        }
        return comicChapterEntity.copy(list2, str3, str4, i5, i6, i3);
    }

    public final List<Chapter> component1() {
        return this.chapter_list;
    }

    public final String component2() {
        return this.coupon_pay_price;
    }

    public final String component3() {
        return this.is_limited_free;
    }

    public final int component4() {
        return this.page_num;
    }

    public final int component5() {
        return this.total_chapter;
    }

    public final int component6() {
        return this.total_page;
    }

    public final ComicChapterEntity copy(List<Chapter> list, String str, String str2, int i, int i2, int i3) {
        C1907tw.OooO0o0(list, "chapter_list");
        C1907tw.OooO0o0(str, "coupon_pay_price");
        C1907tw.OooO0o0(str2, "is_limited_free");
        return new ComicChapterEntity(list, str, str2, i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ComicChapterEntity)) {
            return false;
        }
        ComicChapterEntity comicChapterEntity = (ComicChapterEntity) obj;
        return C1907tw.OooO00o(this.chapter_list, comicChapterEntity.chapter_list) && C1907tw.OooO00o(this.coupon_pay_price, comicChapterEntity.coupon_pay_price) && C1907tw.OooO00o(this.is_limited_free, comicChapterEntity.is_limited_free) && this.page_num == comicChapterEntity.page_num && this.total_chapter == comicChapterEntity.total_chapter && this.total_page == comicChapterEntity.total_page;
    }

    public final List<Chapter> getChapter_list() {
        return this.chapter_list;
    }

    public final String getCoupon_pay_price() {
        return this.coupon_pay_price;
    }

    public final int getPage_num() {
        return this.page_num;
    }

    public final int getTotal_chapter() {
        return this.total_chapter;
    }

    public final int getTotal_page() {
        return this.total_page;
    }

    public int hashCode() {
        List<Chapter> list = this.chapter_list;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        String str = this.coupon_pay_price;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.is_limited_free;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return ((((((hashCode2 + i) * 31) + this.page_num) * 31) + this.total_chapter) * 31) + this.total_page;
    }

    public final String is_limited_free() {
        return this.is_limited_free;
    }

    public String toString() {
        return "ComicChapterEntity(chapter_list=" + this.chapter_list + ", coupon_pay_price=" + this.coupon_pay_price + ", is_limited_free=" + this.is_limited_free + ", page_num=" + this.page_num + ", total_chapter=" + this.total_chapter + ", total_page=" + this.total_page + ")";
    }
}
