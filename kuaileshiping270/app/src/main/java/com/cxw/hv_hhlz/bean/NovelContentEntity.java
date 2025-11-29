package com.cxw.hv_hhlz.bean;

import com.google.android.exoplayer2.upstream.DefaultDataSource;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes4.dex */
public final class NovelContentEntity {
    public final Book book;
    public final int chapter_id;
    public final String chapter_title;
    public final String content;
    public final String coupon_pay_price;
    public final int is_book_coupon_pay;
    public final int is_new_content;
    public final int is_preview;
    public final int is_vip;
    public final String last_chapter;
    public final String next_chapter;
    public final int update_time;

    /* loaded from: classes4.dex */
    public static final class Book {
        public final String book_id;
        public final int is_finished;
        public final String is_limited_free;
        public final String name;

        public Book(String str, int i, String str2, String str3) {
            C1907tw.OooO0o0(str, "book_id");
            C1907tw.OooO0o0(str2, "is_limited_free");
            C1907tw.OooO0o0(str3, "name");
            this.book_id = str;
            this.is_finished = i;
            this.is_limited_free = str2;
            this.name = str3;
        }

        public static /* synthetic */ Book copy$default(Book book, String str, int i, String str2, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = book.book_id;
            }
            if ((i2 & 2) != 0) {
                i = book.is_finished;
            }
            if ((i2 & 4) != 0) {
                str2 = book.is_limited_free;
            }
            if ((i2 & 8) != 0) {
                str3 = book.name;
            }
            return book.copy(str, i, str2, str3);
        }

        public final String component1() {
            return this.book_id;
        }

        public final int component2() {
            return this.is_finished;
        }

        public final String component3() {
            return this.is_limited_free;
        }

        public final String component4() {
            return this.name;
        }

        public final Book copy(String str, int i, String str2, String str3) {
            C1907tw.OooO0o0(str, "book_id");
            C1907tw.OooO0o0(str2, "is_limited_free");
            C1907tw.OooO0o0(str3, "name");
            return new Book(str, i, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Book)) {
                return false;
            }
            Book book = (Book) obj;
            return C1907tw.OooO00o(this.book_id, book.book_id) && this.is_finished == book.is_finished && C1907tw.OooO00o(this.is_limited_free, book.is_limited_free) && C1907tw.OooO00o(this.name, book.name);
        }

        public final String getBook_id() {
            return this.book_id;
        }

        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            String str = this.book_id;
            int i = 0;
            int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.is_finished) * 31;
            String str2 = this.is_limited_free;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.name;
            if (str3 != null) {
                i = str3.hashCode();
            }
            return hashCode2 + i;
        }

        public final int is_finished() {
            return this.is_finished;
        }

        public final String is_limited_free() {
            return this.is_limited_free;
        }

        public String toString() {
            return "Book(book_id=" + this.book_id + ", is_finished=" + this.is_finished + ", is_limited_free=" + this.is_limited_free + ", name=" + this.name + ")";
        }
    }

    public NovelContentEntity(Book book, int i, String str, String str2, String str3, int i2, int i3, int i4, int i5, String str4, String str5, int i6) {
        C1907tw.OooO0o0(book, "book");
        C1907tw.OooO0o0(str, "chapter_title");
        C1907tw.OooO0o0(str2, DefaultDataSource.SCHEME_CONTENT);
        C1907tw.OooO0o0(str3, "coupon_pay_price");
        C1907tw.OooO0o0(str4, "last_chapter");
        C1907tw.OooO0o0(str5, "next_chapter");
        this.book = book;
        this.chapter_id = i;
        this.chapter_title = str;
        this.content = str2;
        this.coupon_pay_price = str3;
        this.is_book_coupon_pay = i2;
        this.is_new_content = i3;
        this.is_preview = i4;
        this.is_vip = i5;
        this.last_chapter = str4;
        this.next_chapter = str5;
        this.update_time = i6;
    }

    public final Book component1() {
        return this.book;
    }

    public final String component10() {
        return this.last_chapter;
    }

    public final String component11() {
        return this.next_chapter;
    }

    public final int component12() {
        return this.update_time;
    }

    public final int component2() {
        return this.chapter_id;
    }

    public final String component3() {
        return this.chapter_title;
    }

    public final String component4() {
        return this.content;
    }

    public final String component5() {
        return this.coupon_pay_price;
    }

    public final int component6() {
        return this.is_book_coupon_pay;
    }

    public final int component7() {
        return this.is_new_content;
    }

    public final int component8() {
        return this.is_preview;
    }

    public final int component9() {
        return this.is_vip;
    }

    public final NovelContentEntity copy(Book book, int i, String str, String str2, String str3, int i2, int i3, int i4, int i5, String str4, String str5, int i6) {
        C1907tw.OooO0o0(book, "book");
        C1907tw.OooO0o0(str, "chapter_title");
        C1907tw.OooO0o0(str2, DefaultDataSource.SCHEME_CONTENT);
        C1907tw.OooO0o0(str3, "coupon_pay_price");
        C1907tw.OooO0o0(str4, "last_chapter");
        C1907tw.OooO0o0(str5, "next_chapter");
        return new NovelContentEntity(book, i, str, str2, str3, i2, i3, i4, i5, str4, str5, i6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NovelContentEntity)) {
            return false;
        }
        NovelContentEntity novelContentEntity = (NovelContentEntity) obj;
        return C1907tw.OooO00o(this.book, novelContentEntity.book) && this.chapter_id == novelContentEntity.chapter_id && C1907tw.OooO00o(this.chapter_title, novelContentEntity.chapter_title) && C1907tw.OooO00o(this.content, novelContentEntity.content) && C1907tw.OooO00o(this.coupon_pay_price, novelContentEntity.coupon_pay_price) && this.is_book_coupon_pay == novelContentEntity.is_book_coupon_pay && this.is_new_content == novelContentEntity.is_new_content && this.is_preview == novelContentEntity.is_preview && this.is_vip == novelContentEntity.is_vip && C1907tw.OooO00o(this.last_chapter, novelContentEntity.last_chapter) && C1907tw.OooO00o(this.next_chapter, novelContentEntity.next_chapter) && this.update_time == novelContentEntity.update_time;
    }

    public final Book getBook() {
        return this.book;
    }

    public final int getChapter_id() {
        return this.chapter_id;
    }

    public final String getChapter_title() {
        return this.chapter_title;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getCoupon_pay_price() {
        return this.coupon_pay_price;
    }

    public final String getLast_chapter() {
        return this.last_chapter;
    }

    public final String getNext_chapter() {
        return this.next_chapter;
    }

    public final int getUpdate_time() {
        return this.update_time;
    }

    public int hashCode() {
        Book book = this.book;
        int i = 0;
        int hashCode = (((book != null ? book.hashCode() : 0) * 31) + this.chapter_id) * 31;
        String str = this.chapter_title;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.content;
        int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.coupon_pay_price;
        int hashCode4 = (((((((((hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.is_book_coupon_pay) * 31) + this.is_new_content) * 31) + this.is_preview) * 31) + this.is_vip) * 31;
        String str4 = this.last_chapter;
        int hashCode5 = (hashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.next_chapter;
        if (str5 != null) {
            i = str5.hashCode();
        }
        return ((hashCode5 + i) * 31) + this.update_time;
    }

    public final int is_book_coupon_pay() {
        return this.is_book_coupon_pay;
    }

    public final int is_new_content() {
        return this.is_new_content;
    }

    public final int is_preview() {
        return this.is_preview;
    }

    public final int is_vip() {
        return this.is_vip;
    }

    public String toString() {
        return "NovelContentEntity(book=" + this.book + ", chapter_id=" + this.chapter_id + ", chapter_title=" + this.chapter_title + ", content=" + this.content + ", coupon_pay_price=" + this.coupon_pay_price + ", is_book_coupon_pay=" + this.is_book_coupon_pay + ", is_new_content=" + this.is_new_content + ", is_preview=" + this.is_preview + ", is_vip=" + this.is_vip + ", last_chapter=" + this.last_chapter + ", next_chapter=" + this.next_chapter + ", update_time=" + this.update_time + ")";
    }
}
