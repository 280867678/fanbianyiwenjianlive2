package com.cxw.hv_hhlz.bean;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class ComicContentEntity {
    public final Advert advert;
    public final String chapter_id;
    public final String chapter_title;
    public final String comic_id;
    public final String comic_name;
    public final String coupon_pay_price;
    public final int display_order;
    public final List<Image> image_list;
    public final int is_album;
    public final String is_book_coupon_pay;
    public final String is_limited_free;
    public final int is_preview;
    public final int is_vip;
    public final String last_chapter;
    public final String next_chapter;
    public final String small_cover;
    public final String total_comment;
    public final String update_time;

    /* loaded from: classes4.dex */
    public static final class Advert {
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

        public Advert(String str, int i, String str2, String str3, String str4, String str5, String str6, int i2, int i3, int i4, int i5) {
            C1907tw.OooO0o0(str, "ad_android_key");
            C1907tw.OooO0o0(str2, "ad_image");
            C1907tw.OooO0o0(str3, "ad_key");
            C1907tw.OooO0o0(str4, "ad_skip_url");
            C1907tw.OooO0o0(str5, "ad_subtitle");
            C1907tw.OooO0o0(str6, "ad_title");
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

        public final int component2() {
            return this.ad_height;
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

        public final Advert copy(String str, int i, String str2, String str3, String str4, String str5, String str6, int i2, int i3, int i4, int i5) {
            C1907tw.OooO0o0(str, "ad_android_key");
            C1907tw.OooO0o0(str2, "ad_image");
            C1907tw.OooO0o0(str3, "ad_key");
            C1907tw.OooO0o0(str4, "ad_skip_url");
            C1907tw.OooO0o0(str5, "ad_subtitle");
            C1907tw.OooO0o0(str6, "ad_title");
            return new Advert(str, i, str2, str3, str4, str5, str6, i2, i3, i4, i5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Advert)) {
                return false;
            }
            Advert advert = (Advert) obj;
            return C1907tw.OooO00o(this.ad_android_key, advert.ad_android_key) && this.ad_height == advert.ad_height && C1907tw.OooO00o(this.ad_image, advert.ad_image) && C1907tw.OooO00o(this.ad_key, advert.ad_key) && C1907tw.OooO00o(this.ad_skip_url, advert.ad_skip_url) && C1907tw.OooO00o(this.ad_subtitle, advert.ad_subtitle) && C1907tw.OooO00o(this.ad_title, advert.ad_title) && this.ad_type == advert.ad_type && this.ad_url_type == advert.ad_url_type && this.ad_width == advert.ad_width && this.advert_id == advert.advert_id;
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
            if (str6 != null) {
                i = str6.hashCode();
            }
            return ((((((((hashCode5 + i) * 31) + this.ad_type) * 31) + this.ad_url_type) * 31) + this.ad_width) * 31) + this.advert_id;
        }

        public String toString() {
            return "Advert(ad_android_key=" + this.ad_android_key + ", ad_height=" + this.ad_height + ", ad_image=" + this.ad_image + ", ad_key=" + this.ad_key + ", ad_skip_url=" + this.ad_skip_url + ", ad_subtitle=" + this.ad_subtitle + ", ad_title=" + this.ad_title + ", ad_type=" + this.ad_type + ", ad_url_type=" + this.ad_url_type + ", ad_width=" + this.ad_width + ", advert_id=" + this.advert_id + ")";
        }
    }

    /* loaded from: classes4.dex */
    public static final class Image {
        public final String comic_chapter_id;
        public final String comic_id;
        public final String created_at;
        public final String deleted_at;
        public final String display_order;
        public final String height;

        /* renamed from: id */
        public final String f357id;
        public final String image;
        public final String image_id;
        public final String img;
        public final String img_type;
        public boolean isLoad;
        public final int is_new_content;
        public final String subhead;
        public final String total_tucao;
        public final String update_time;
        public final String updated_at;
        public final String width;

        public Image(boolean z, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i, String str12, String str13, String str14, String str15, String str16) {
            C1907tw.OooO0o0(str, "comic_chapter_id");
            C1907tw.OooO0o0(str2, "comic_id");
            C1907tw.OooO0o0(str3, "created_at");
            C1907tw.OooO0o0(str4, "deleted_at");
            C1907tw.OooO0o0(str5, "display_order");
            C1907tw.OooO0o0(str6, "height");
            C1907tw.OooO0o0(str7, "id");
            C1907tw.OooO0o0(str8, TtmlNode.TAG_IMAGE);
            C1907tw.OooO0o0(str9, "image_id");
            C1907tw.OooO0o0(str10, "img");
            C1907tw.OooO0o0(str11, "img_type");
            C1907tw.OooO0o0(str12, "subhead");
            C1907tw.OooO0o0(str13, "total_tucao");
            C1907tw.OooO0o0(str14, "update_time");
            C1907tw.OooO0o0(str15, "updated_at");
            C1907tw.OooO0o0(str16, "width");
            this.isLoad = z;
            this.comic_chapter_id = str;
            this.comic_id = str2;
            this.created_at = str3;
            this.deleted_at = str4;
            this.display_order = str5;
            this.height = str6;
            this.f357id = str7;
            this.image = str8;
            this.image_id = str9;
            this.img = str10;
            this.img_type = str11;
            this.is_new_content = i;
            this.subhead = str12;
            this.total_tucao = str13;
            this.update_time = str14;
            this.updated_at = str15;
            this.width = str16;
        }

        public final boolean component1() {
            return this.isLoad;
        }

        public final String component10() {
            return this.image_id;
        }

        public final String component11() {
            return this.img;
        }

        public final String component12() {
            return this.img_type;
        }

        public final int component13() {
            return this.is_new_content;
        }

        public final String component14() {
            return this.subhead;
        }

        public final String component15() {
            return this.total_tucao;
        }

        public final String component16() {
            return this.update_time;
        }

        public final String component17() {
            return this.updated_at;
        }

        public final String component18() {
            return this.width;
        }

        public final String component2() {
            return this.comic_chapter_id;
        }

        public final String component3() {
            return this.comic_id;
        }

        public final String component4() {
            return this.created_at;
        }

        public final String component5() {
            return this.deleted_at;
        }

        public final String component6() {
            return this.display_order;
        }

        public final String component7() {
            return this.height;
        }

        public final String component8() {
            return this.f357id;
        }

        public final String component9() {
            return this.image;
        }

        public final Image copy(boolean z, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i, String str12, String str13, String str14, String str15, String str16) {
            C1907tw.OooO0o0(str, "comic_chapter_id");
            C1907tw.OooO0o0(str2, "comic_id");
            C1907tw.OooO0o0(str3, "created_at");
            C1907tw.OooO0o0(str4, "deleted_at");
            C1907tw.OooO0o0(str5, "display_order");
            C1907tw.OooO0o0(str6, "height");
            C1907tw.OooO0o0(str7, "id");
            C1907tw.OooO0o0(str8, TtmlNode.TAG_IMAGE);
            C1907tw.OooO0o0(str9, "image_id");
            C1907tw.OooO0o0(str10, "img");
            C1907tw.OooO0o0(str11, "img_type");
            C1907tw.OooO0o0(str12, "subhead");
            C1907tw.OooO0o0(str13, "total_tucao");
            C1907tw.OooO0o0(str14, "update_time");
            C1907tw.OooO0o0(str15, "updated_at");
            C1907tw.OooO0o0(str16, "width");
            return new Image(z, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, i, str12, str13, str14, str15, str16);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Image)) {
                return false;
            }
            Image image = (Image) obj;
            return this.isLoad == image.isLoad && C1907tw.OooO00o(this.comic_chapter_id, image.comic_chapter_id) && C1907tw.OooO00o(this.comic_id, image.comic_id) && C1907tw.OooO00o(this.created_at, image.created_at) && C1907tw.OooO00o(this.deleted_at, image.deleted_at) && C1907tw.OooO00o(this.display_order, image.display_order) && C1907tw.OooO00o(this.height, image.height) && C1907tw.OooO00o(this.f357id, image.f357id) && C1907tw.OooO00o(this.image, image.image) && C1907tw.OooO00o(this.image_id, image.image_id) && C1907tw.OooO00o(this.img, image.img) && C1907tw.OooO00o(this.img_type, image.img_type) && this.is_new_content == image.is_new_content && C1907tw.OooO00o(this.subhead, image.subhead) && C1907tw.OooO00o(this.total_tucao, image.total_tucao) && C1907tw.OooO00o(this.update_time, image.update_time) && C1907tw.OooO00o(this.updated_at, image.updated_at) && C1907tw.OooO00o(this.width, image.width);
        }

        public final String getComic_chapter_id() {
            return this.comic_chapter_id;
        }

        public final String getComic_id() {
            return this.comic_id;
        }

        public final String getCreated_at() {
            return this.created_at;
        }

        public final String getDeleted_at() {
            return this.deleted_at;
        }

        public final String getDisplay_order() {
            return this.display_order;
        }

        public final String getHeight() {
            return this.height;
        }

        public final String getId() {
            return this.f357id;
        }

        public final String getImage() {
            return this.image;
        }

        public final String getImage_id() {
            return this.image_id;
        }

        public final String getImg() {
            return this.img;
        }

        public final String getImg_type() {
            return this.img_type;
        }

        public final String getSubhead() {
            return this.subhead;
        }

        public final String getTotal_tucao() {
            return this.total_tucao;
        }

        public final String getUpdate_time() {
            return this.update_time;
        }

        public final String getUpdated_at() {
            return this.updated_at;
        }

        public final String getWidth() {
            return this.width;
        }

        public int hashCode() {
            boolean z = this.isLoad;
            if (z) {
                z = true;
            }
            int i = z ? 1 : 0;
            int i2 = z ? 1 : 0;
            int i3 = i * 31;
            String str = this.comic_chapter_id;
            int i4 = 0;
            int hashCode = (i3 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.comic_id;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.created_at;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.deleted_at;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.display_order;
            int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.height;
            int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.f357id;
            int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.image;
            int hashCode8 = (hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
            String str9 = this.image_id;
            int hashCode9 = (hashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
            String str10 = this.img;
            int hashCode10 = (hashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
            String str11 = this.img_type;
            int hashCode11 = (((hashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31) + this.is_new_content) * 31;
            String str12 = this.subhead;
            int hashCode12 = (hashCode11 + (str12 != null ? str12.hashCode() : 0)) * 31;
            String str13 = this.total_tucao;
            int hashCode13 = (hashCode12 + (str13 != null ? str13.hashCode() : 0)) * 31;
            String str14 = this.update_time;
            int hashCode14 = (hashCode13 + (str14 != null ? str14.hashCode() : 0)) * 31;
            String str15 = this.updated_at;
            int hashCode15 = (hashCode14 + (str15 != null ? str15.hashCode() : 0)) * 31;
            String str16 = this.width;
            if (str16 != null) {
                i4 = str16.hashCode();
            }
            return hashCode15 + i4;
        }

        public final boolean isLoad() {
            return this.isLoad;
        }

        public final int is_new_content() {
            return this.is_new_content;
        }

        public final void setLoad(boolean z) {
            this.isLoad = z;
        }

        public String toString() {
            return "Image(isLoad=" + this.isLoad + ", comic_chapter_id=" + this.comic_chapter_id + ", comic_id=" + this.comic_id + ", created_at=" + this.created_at + ", deleted_at=" + this.deleted_at + ", display_order=" + this.display_order + ", height=" + this.height + ", id=" + this.f357id + ", image=" + this.image + ", image_id=" + this.image_id + ", img=" + this.img + ", img_type=" + this.img_type + ", is_new_content=" + this.is_new_content + ", subhead=" + this.subhead + ", total_tucao=" + this.total_tucao + ", update_time=" + this.update_time + ", updated_at=" + this.updated_at + ", width=" + this.width + ")";
        }
    }

    public ComicContentEntity(Advert advert, String str, String str2, String str3, String str4, String str5, int i, List<Image> list, int i2, String str6, String str7, int i3, int i4, String str8, String str9, String str10, String str11, String str12) {
        C1907tw.OooO0o0(advert, "advert");
        C1907tw.OooO0o0(str, "chapter_id");
        C1907tw.OooO0o0(str2, "chapter_title");
        C1907tw.OooO0o0(str3, "comic_id");
        C1907tw.OooO0o0(str4, "comic_name");
        C1907tw.OooO0o0(str5, "coupon_pay_price");
        C1907tw.OooO0o0(list, "image_list");
        C1907tw.OooO0o0(str6, "is_book_coupon_pay");
        C1907tw.OooO0o0(str7, "is_limited_free");
        C1907tw.OooO0o0(str8, "last_chapter");
        C1907tw.OooO0o0(str9, "next_chapter");
        C1907tw.OooO0o0(str10, "small_cover");
        C1907tw.OooO0o0(str11, "total_comment");
        C1907tw.OooO0o0(str12, "update_time");
        this.advert = advert;
        this.chapter_id = str;
        this.chapter_title = str2;
        this.comic_id = str3;
        this.comic_name = str4;
        this.coupon_pay_price = str5;
        this.display_order = i;
        this.image_list = list;
        this.is_album = i2;
        this.is_book_coupon_pay = str6;
        this.is_limited_free = str7;
        this.is_preview = i3;
        this.is_vip = i4;
        this.last_chapter = str8;
        this.next_chapter = str9;
        this.small_cover = str10;
        this.total_comment = str11;
        this.update_time = str12;
    }

    public final Advert component1() {
        return this.advert;
    }

    public final String component10() {
        return this.is_book_coupon_pay;
    }

    public final String component11() {
        return this.is_limited_free;
    }

    public final int component12() {
        return this.is_preview;
    }

    public final int component13() {
        return this.is_vip;
    }

    public final String component14() {
        return this.last_chapter;
    }

    public final String component15() {
        return this.next_chapter;
    }

    public final String component16() {
        return this.small_cover;
    }

    public final String component17() {
        return this.total_comment;
    }

    public final String component18() {
        return this.update_time;
    }

    public final String component2() {
        return this.chapter_id;
    }

    public final String component3() {
        return this.chapter_title;
    }

    public final String component4() {
        return this.comic_id;
    }

    public final String component5() {
        return this.comic_name;
    }

    public final String component6() {
        return this.coupon_pay_price;
    }

    public final int component7() {
        return this.display_order;
    }

    public final List<Image> component8() {
        return this.image_list;
    }

    public final int component9() {
        return this.is_album;
    }

    public final ComicContentEntity copy(Advert advert, String str, String str2, String str3, String str4, String str5, int i, List<Image> list, int i2, String str6, String str7, int i3, int i4, String str8, String str9, String str10, String str11, String str12) {
        C1907tw.OooO0o0(advert, "advert");
        C1907tw.OooO0o0(str, "chapter_id");
        C1907tw.OooO0o0(str2, "chapter_title");
        C1907tw.OooO0o0(str3, "comic_id");
        C1907tw.OooO0o0(str4, "comic_name");
        C1907tw.OooO0o0(str5, "coupon_pay_price");
        C1907tw.OooO0o0(list, "image_list");
        C1907tw.OooO0o0(str6, "is_book_coupon_pay");
        C1907tw.OooO0o0(str7, "is_limited_free");
        C1907tw.OooO0o0(str8, "last_chapter");
        C1907tw.OooO0o0(str9, "next_chapter");
        C1907tw.OooO0o0(str10, "small_cover");
        C1907tw.OooO0o0(str11, "total_comment");
        C1907tw.OooO0o0(str12, "update_time");
        return new ComicContentEntity(advert, str, str2, str3, str4, str5, i, list, i2, str6, str7, i3, i4, str8, str9, str10, str11, str12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ComicContentEntity)) {
            return false;
        }
        ComicContentEntity comicContentEntity = (ComicContentEntity) obj;
        return C1907tw.OooO00o(this.advert, comicContentEntity.advert) && C1907tw.OooO00o(this.chapter_id, comicContentEntity.chapter_id) && C1907tw.OooO00o(this.chapter_title, comicContentEntity.chapter_title) && C1907tw.OooO00o(this.comic_id, comicContentEntity.comic_id) && C1907tw.OooO00o(this.comic_name, comicContentEntity.comic_name) && C1907tw.OooO00o(this.coupon_pay_price, comicContentEntity.coupon_pay_price) && this.display_order == comicContentEntity.display_order && C1907tw.OooO00o(this.image_list, comicContentEntity.image_list) && this.is_album == comicContentEntity.is_album && C1907tw.OooO00o(this.is_book_coupon_pay, comicContentEntity.is_book_coupon_pay) && C1907tw.OooO00o(this.is_limited_free, comicContentEntity.is_limited_free) && this.is_preview == comicContentEntity.is_preview && this.is_vip == comicContentEntity.is_vip && C1907tw.OooO00o(this.last_chapter, comicContentEntity.last_chapter) && C1907tw.OooO00o(this.next_chapter, comicContentEntity.next_chapter) && C1907tw.OooO00o(this.small_cover, comicContentEntity.small_cover) && C1907tw.OooO00o(this.total_comment, comicContentEntity.total_comment) && C1907tw.OooO00o(this.update_time, comicContentEntity.update_time);
    }

    public final Advert getAdvert() {
        return this.advert;
    }

    public final String getChapter_id() {
        return this.chapter_id;
    }

    public final String getChapter_title() {
        return this.chapter_title;
    }

    public final String getComic_id() {
        return this.comic_id;
    }

    public final String getComic_name() {
        return this.comic_name;
    }

    public final String getCoupon_pay_price() {
        return this.coupon_pay_price;
    }

    public final int getDisplay_order() {
        return this.display_order;
    }

    public final List<Image> getImage_list() {
        return this.image_list;
    }

    public final String getLast_chapter() {
        return this.last_chapter;
    }

    public final String getNext_chapter() {
        return this.next_chapter;
    }

    public final String getSmall_cover() {
        return this.small_cover;
    }

    public final String getTotal_comment() {
        return this.total_comment;
    }

    public final String getUpdate_time() {
        return this.update_time;
    }

    public int hashCode() {
        Advert advert = this.advert;
        int i = 0;
        int hashCode = (advert != null ? advert.hashCode() : 0) * 31;
        String str = this.chapter_id;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.chapter_title;
        int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.comic_id;
        int hashCode4 = (hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.comic_name;
        int hashCode5 = (hashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.coupon_pay_price;
        int hashCode6 = (((hashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.display_order) * 31;
        List<Image> list = this.image_list;
        int hashCode7 = (((hashCode6 + (list != null ? list.hashCode() : 0)) * 31) + this.is_album) * 31;
        String str6 = this.is_book_coupon_pay;
        int hashCode8 = (hashCode7 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.is_limited_free;
        int hashCode9 = (((((hashCode8 + (str7 != null ? str7.hashCode() : 0)) * 31) + this.is_preview) * 31) + this.is_vip) * 31;
        String str8 = this.last_chapter;
        int hashCode10 = (hashCode9 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.next_chapter;
        int hashCode11 = (hashCode10 + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.small_cover;
        int hashCode12 = (hashCode11 + (str10 != null ? str10.hashCode() : 0)) * 31;
        String str11 = this.total_comment;
        int hashCode13 = (hashCode12 + (str11 != null ? str11.hashCode() : 0)) * 31;
        String str12 = this.update_time;
        if (str12 != null) {
            i = str12.hashCode();
        }
        return hashCode13 + i;
    }

    public final int is_album() {
        return this.is_album;
    }

    public final String is_book_coupon_pay() {
        return this.is_book_coupon_pay;
    }

    public final String is_limited_free() {
        return this.is_limited_free;
    }

    public final int is_preview() {
        return this.is_preview;
    }

    public final int is_vip() {
        return this.is_vip;
    }

    public String toString() {
        return "ComicContentEntity(advert=" + this.advert + ", chapter_id=" + this.chapter_id + ", chapter_title=" + this.chapter_title + ", comic_id=" + this.comic_id + ", comic_name=" + this.comic_name + ", coupon_pay_price=" + this.coupon_pay_price + ", display_order=" + this.display_order + ", image_list=" + this.image_list + ", is_album=" + this.is_album + ", is_book_coupon_pay=" + this.is_book_coupon_pay + ", is_limited_free=" + this.is_limited_free + ", is_preview=" + this.is_preview + ", is_vip=" + this.is_vip + ", last_chapter=" + this.last_chapter + ", next_chapter=" + this.next_chapter + ", small_cover=" + this.small_cover + ", total_comment=" + this.total_comment + ", update_time=" + this.update_time + ")";
    }
}
