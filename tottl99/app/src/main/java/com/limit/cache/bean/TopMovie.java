package com.limit.cache.bean;

import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class TopMovie {
    private final String cover_vertical;

    /* renamed from: id */
    private final int f20712id;
    private final int is_buy;
    private final int movie_id;
    private final String price;
    private final int star_id;
    private final String title;
    private final int type;

    public TopMovie(int i, int i2, int i3, String str, String str2, String str3, int i4, int i5) {
        C7234l.m30617e(str, "title");
        C7234l.m30617e(str2, "cover_vertical");
        this.f20712id = i;
        this.star_id = i2;
        this.movie_id = i3;
        this.title = str;
        this.cover_vertical = str2;
        this.price = str3;
        this.type = i4;
        this.is_buy = i5;
    }

    public final int component1() {
        return this.f20712id;
    }

    public final int component2() {
        return this.star_id;
    }

    public final int component3() {
        return this.movie_id;
    }

    public final String component4() {
        return this.title;
    }

    public final String component5() {
        return this.cover_vertical;
    }

    public final String component6() {
        return this.price;
    }

    public final int component7() {
        return this.type;
    }

    public final int component8() {
        return this.is_buy;
    }

    public final TopMovie copy(int i, int i2, int i3, String str, String str2, String str3, int i4, int i5) {
        C7234l.m30617e(str, "title");
        C7234l.m30617e(str2, "cover_vertical");
        return new TopMovie(i, i2, i3, str, str2, str3, i4, i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TopMovie)) {
            return false;
        }
        TopMovie topMovie = (TopMovie) obj;
        return this.f20712id == topMovie.f20712id && this.star_id == topMovie.star_id && this.movie_id == topMovie.movie_id && C7234l.m30613a(this.title, topMovie.title) && C7234l.m30613a(this.cover_vertical, topMovie.cover_vertical) && C7234l.m30613a(this.price, topMovie.price) && this.type == topMovie.type && this.is_buy == topMovie.is_buy;
    }

    public final String getCover_vertical() {
        return this.cover_vertical;
    }

    public final int getId() {
        return this.f20712id;
    }

    public final int getMovie_id() {
        return this.movie_id;
    }

    public final String getPrice() {
        return this.price;
    }

    public final int getStar_id() {
        return this.star_id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode = ((((((((this.f20712id * 31) + this.star_id) * 31) + this.movie_id) * 31) + this.title.hashCode()) * 31) + this.cover_vertical.hashCode()) * 31;
        String str = this.price;
        return ((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.type) * 31) + this.is_buy;
    }

    public final int is_buy() {
        return this.is_buy;
    }

    public String toString() {
        return "TopMovie(id=" + this.f20712id + ", star_id=" + this.star_id + ", movie_id=" + this.movie_id + ", title=" + this.title + ", cover_vertical=" + this.cover_vertical + ", price=" + ((Object) this.price) + ", type=" + this.type + ", is_buy=" + this.is_buy + ')';
    }
}
