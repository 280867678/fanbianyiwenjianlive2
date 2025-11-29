package com.cxw.hv_hhlz.bean;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class NovelChapterEntity {
    public final String book_id;
    public final List<Chapter> chapter_list;
    public final String coupon_pay_price;
    public final String cover;
    public final int current_page;
    public final String description;
    public final int etime;
    public final int is_limited_free;
    public final String name;
    public final int page_num;
    public final int stime;
    public final int total_chapter;
    public final int total_page;

    /* loaded from: classes4.dex */
    public static final class Chapter {
        public final int can_read;
        public final String chapter_id;
        public final String chapter_title;
        public final String display_order;
        public final String is_book_coupon_pay;
        public final boolean is_buy_status;
        public final int is_preview;
        public final String is_vip;
        public final Tag tag;
        public final String update_time;
        public final String words;

        /* loaded from: classes4.dex */
        public static final class Tag {
            public final String color;
            public final String tab;

            public Tag(String str, String str2) {
                C1907tw.OooO0o0(str, TtmlNode.ATTR_TTS_COLOR);
                C1907tw.OooO0o0(str2, "tab");
                this.color = str;
                this.tab = str2;
            }

            public static /* synthetic */ Tag copy$default(Tag tag, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = tag.color;
                }
                if ((i & 2) != 0) {
                    str2 = tag.tab;
                }
                return tag.copy(str, str2);
            }

            public final String component1() {
                return this.color;
            }

            public final String component2() {
                return this.tab;
            }

            public final Tag copy(String str, String str2) {
                C1907tw.OooO0o0(str, TtmlNode.ATTR_TTS_COLOR);
                C1907tw.OooO0o0(str2, "tab");
                return new Tag(str, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Tag)) {
                    return false;
                }
                Tag tag = (Tag) obj;
                return C1907tw.OooO00o(this.color, tag.color) && C1907tw.OooO00o(this.tab, tag.tab);
            }

            public final String getColor() {
                return this.color;
            }

            public final String getTab() {
                return this.tab;
            }

            public int hashCode() {
                String str = this.color;
                int i = 0;
                int hashCode = (str != null ? str.hashCode() : 0) * 31;
                String str2 = this.tab;
                if (str2 != null) {
                    i = str2.hashCode();
                }
                return hashCode + i;
            }

            public String toString() {
                return "Tag(color=" + this.color + ", tab=" + this.tab + ")";
            }
        }

        public Chapter(int i, String str, String str2, String str3, String str4, boolean z, int i2, String str5, Tag tag, String str6, String str7) {
            C1907tw.OooO0o0(str, "chapter_id");
            C1907tw.OooO0o0(str2, "chapter_title");
            C1907tw.OooO0o0(str3, "display_order");
            C1907tw.OooO0o0(str4, "is_book_coupon_pay");
            C1907tw.OooO0o0(str5, "is_vip");
            C1907tw.OooO0o0(tag, "tag");
            C1907tw.OooO0o0(str6, "update_time");
            C1907tw.OooO0o0(str7, "words");
            this.can_read = i;
            this.chapter_id = str;
            this.chapter_title = str2;
            this.display_order = str3;
            this.is_book_coupon_pay = str4;
            this.is_buy_status = z;
            this.is_preview = i2;
            this.is_vip = str5;
            this.tag = tag;
            this.update_time = str6;
            this.words = str7;
        }

        public final int component1() {
            return this.can_read;
        }

        public final String component10() {
            return this.update_time;
        }

        public final String component11() {
            return this.words;
        }

        public final String component2() {
            return this.chapter_id;
        }

        public final String component3() {
            return this.chapter_title;
        }

        public final String component4() {
            return this.display_order;
        }

        public final String component5() {
            return this.is_book_coupon_pay;
        }

        public final boolean component6() {
            return this.is_buy_status;
        }

        public final int component7() {
            return this.is_preview;
        }

        public final String component8() {
            return this.is_vip;
        }

        public final Tag component9() {
            return this.tag;
        }

        public final Chapter copy(int i, String str, String str2, String str3, String str4, boolean z, int i2, String str5, Tag tag, String str6, String str7) {
            C1907tw.OooO0o0(str, "chapter_id");
            C1907tw.OooO0o0(str2, "chapter_title");
            C1907tw.OooO0o0(str3, "display_order");
            C1907tw.OooO0o0(str4, "is_book_coupon_pay");
            C1907tw.OooO0o0(str5, "is_vip");
            C1907tw.OooO0o0(tag, "tag");
            C1907tw.OooO0o0(str6, "update_time");
            C1907tw.OooO0o0(str7, "words");
            return new Chapter(i, str, str2, str3, str4, z, i2, str5, tag, str6, str7);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Chapter)) {
                return false;
            }
            Chapter chapter = (Chapter) obj;
            return this.can_read == chapter.can_read && C1907tw.OooO00o(this.chapter_id, chapter.chapter_id) && C1907tw.OooO00o(this.chapter_title, chapter.chapter_title) && C1907tw.OooO00o(this.display_order, chapter.display_order) && C1907tw.OooO00o(this.is_book_coupon_pay, chapter.is_book_coupon_pay) && this.is_buy_status == chapter.is_buy_status && this.is_preview == chapter.is_preview && C1907tw.OooO00o(this.is_vip, chapter.is_vip) && C1907tw.OooO00o(this.tag, chapter.tag) && C1907tw.OooO00o(this.update_time, chapter.update_time) && C1907tw.OooO00o(this.words, chapter.words);
        }

        public final int getCan_read() {
            return this.can_read;
        }

        public final String getChapter_id() {
            return this.chapter_id;
        }

        public final String getChapter_title() {
            return this.chapter_title;
        }

        public final String getDisplay_order() {
            return this.display_order;
        }

        public final Tag getTag() {
            return this.tag;
        }

        public final String getUpdate_time() {
            return this.update_time;
        }

        public final String getWords() {
            return this.words;
        }

        public int hashCode() {
            int i = this.can_read * 31;
            String str = this.chapter_id;
            int i2 = 0;
            int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.chapter_title;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.display_order;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.is_book_coupon_pay;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            boolean z = this.is_buy_status;
            if (z) {
                z = true;
            }
            int i3 = z ? 1 : 0;
            int i4 = z ? 1 : 0;
            int i5 = (((hashCode4 + i3) * 31) + this.is_preview) * 31;
            String str5 = this.is_vip;
            int hashCode5 = (i5 + (str5 != null ? str5.hashCode() : 0)) * 31;
            Tag tag = this.tag;
            int hashCode6 = (hashCode5 + (tag != null ? tag.hashCode() : 0)) * 31;
            String str6 = this.update_time;
            int hashCode7 = (hashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.words;
            if (str7 != null) {
                i2 = str7.hashCode();
            }
            return hashCode7 + i2;
        }

        public final String is_book_coupon_pay() {
            return this.is_book_coupon_pay;
        }

        public final boolean is_buy_status() {
            return this.is_buy_status;
        }

        public final int is_preview() {
            return this.is_preview;
        }

        public final String is_vip() {
            return this.is_vip;
        }

        public String toString() {
            return "Chapter(can_read=" + this.can_read + ", chapter_id=" + this.chapter_id + ", chapter_title=" + this.chapter_title + ", display_order=" + this.display_order + ", is_book_coupon_pay=" + this.is_book_coupon_pay + ", is_buy_status=" + this.is_buy_status + ", is_preview=" + this.is_preview + ", is_vip=" + this.is_vip + ", tag=" + this.tag + ", update_time=" + this.update_time + ", words=" + this.words + ")";
        }
    }

    public NovelChapterEntity(String str, List<Chapter> list, String str2, String str3, int i, String str4, int i2, int i3, String str5, int i4, int i5, int i6, int i7) {
        C1907tw.OooO0o0(str, "book_id");
        C1907tw.OooO0o0(list, "chapter_list");
        C1907tw.OooO0o0(str2, "coupon_pay_price");
        C1907tw.OooO0o0(str3, "cover");
        C1907tw.OooO0o0(str4, "description");
        C1907tw.OooO0o0(str5, "name");
        this.book_id = str;
        this.chapter_list = list;
        this.coupon_pay_price = str2;
        this.cover = str3;
        this.current_page = i;
        this.description = str4;
        this.etime = i2;
        this.is_limited_free = i3;
        this.name = str5;
        this.page_num = i4;
        this.stime = i5;
        this.total_chapter = i6;
        this.total_page = i7;
    }

    public final String component1() {
        return this.book_id;
    }

    public final int component10() {
        return this.page_num;
    }

    public final int component11() {
        return this.stime;
    }

    public final int component12() {
        return this.total_chapter;
    }

    public final int component13() {
        return this.total_page;
    }

    public final List<Chapter> component2() {
        return this.chapter_list;
    }

    public final String component3() {
        return this.coupon_pay_price;
    }

    public final String component4() {
        return this.cover;
    }

    public final int component5() {
        return this.current_page;
    }

    public final String component6() {
        return this.description;
    }

    public final int component7() {
        return this.etime;
    }

    public final int component8() {
        return this.is_limited_free;
    }

    public final String component9() {
        return this.name;
    }

    public final NovelChapterEntity copy(String str, List<Chapter> list, String str2, String str3, int i, String str4, int i2, int i3, String str5, int i4, int i5, int i6, int i7) {
        C1907tw.OooO0o0(str, "book_id");
        C1907tw.OooO0o0(list, "chapter_list");
        C1907tw.OooO0o0(str2, "coupon_pay_price");
        C1907tw.OooO0o0(str3, "cover");
        C1907tw.OooO0o0(str4, "description");
        C1907tw.OooO0o0(str5, "name");
        return new NovelChapterEntity(str, list, str2, str3, i, str4, i2, i3, str5, i4, i5, i6, i7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NovelChapterEntity)) {
            return false;
        }
        NovelChapterEntity novelChapterEntity = (NovelChapterEntity) obj;
        return C1907tw.OooO00o(this.book_id, novelChapterEntity.book_id) && C1907tw.OooO00o(this.chapter_list, novelChapterEntity.chapter_list) && C1907tw.OooO00o(this.coupon_pay_price, novelChapterEntity.coupon_pay_price) && C1907tw.OooO00o(this.cover, novelChapterEntity.cover) && this.current_page == novelChapterEntity.current_page && C1907tw.OooO00o(this.description, novelChapterEntity.description) && this.etime == novelChapterEntity.etime && this.is_limited_free == novelChapterEntity.is_limited_free && C1907tw.OooO00o(this.name, novelChapterEntity.name) && this.page_num == novelChapterEntity.page_num && this.stime == novelChapterEntity.stime && this.total_chapter == novelChapterEntity.total_chapter && this.total_page == novelChapterEntity.total_page;
    }

    public final String getBook_id() {
        return this.book_id;
    }

    public final List<Chapter> getChapter_list() {
        return this.chapter_list;
    }

    public final String getCoupon_pay_price() {
        return this.coupon_pay_price;
    }

    public final String getCover() {
        return this.cover;
    }

    public final int getCurrent_page() {
        return this.current_page;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getEtime() {
        return this.etime;
    }

    public final String getName() {
        return this.name;
    }

    public final int getPage_num() {
        return this.page_num;
    }

    public final int getStime() {
        return this.stime;
    }

    public final int getTotal_chapter() {
        return this.total_chapter;
    }

    public final int getTotal_page() {
        return this.total_page;
    }

    public int hashCode() {
        String str = this.book_id;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        List<Chapter> list = this.chapter_list;
        int hashCode2 = (hashCode + (list != null ? list.hashCode() : 0)) * 31;
        String str2 = this.coupon_pay_price;
        int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.cover;
        int hashCode4 = (((hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.current_page) * 31;
        String str4 = this.description;
        int hashCode5 = (((((hashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.etime) * 31) + this.is_limited_free) * 31;
        String str5 = this.name;
        if (str5 != null) {
            i = str5.hashCode();
        }
        return ((((((((hashCode5 + i) * 31) + this.page_num) * 31) + this.stime) * 31) + this.total_chapter) * 31) + this.total_page;
    }

    public final int is_limited_free() {
        return this.is_limited_free;
    }

    public String toString() {
        return "NovelChapterEntity(book_id=" + this.book_id + ", chapter_list=" + this.chapter_list + ", coupon_pay_price=" + this.coupon_pay_price + ", cover=" + this.cover + ", current_page=" + this.current_page + ", description=" + this.description + ", etime=" + this.etime + ", is_limited_free=" + this.is_limited_free + ", name=" + this.name + ", page_num=" + this.page_num + ", stime=" + this.stime + ", total_chapter=" + this.total_chapter + ", total_page=" + this.total_page + ")";
    }
}
