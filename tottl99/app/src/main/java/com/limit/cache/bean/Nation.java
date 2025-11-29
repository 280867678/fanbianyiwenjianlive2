package com.limit.cache.bean;

import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class Nation {
    private final String content;
    private final int create_time;
    private final String create_user;

    /* renamed from: id */
    private final int f20693id;
    private boolean isCheck;
    private final int movie_num;
    private final int product_num;
    private final int sort;
    private final int star_num;
    private final int status;
    private final String title;
    private final String update_time;
    private final String update_user;

    public Nation(String str, int i, String str2, int i2, int i3, int i4, int i5, int i6, int i7, String str3, String str4, String str5, boolean z) {
        C7234l.m30617e(str, "content");
        C7234l.m30617e(str2, "create_user");
        C7234l.m30617e(str3, "title");
        C7234l.m30617e(str4, "update_time");
        C7234l.m30617e(str5, "update_user");
        this.content = str;
        this.create_time = i;
        this.create_user = str2;
        this.f20693id = i2;
        this.movie_num = i3;
        this.product_num = i4;
        this.sort = i5;
        this.star_num = i6;
        this.status = i7;
        this.title = str3;
        this.update_time = str4;
        this.update_user = str5;
        this.isCheck = z;
    }

    public final String component1() {
        return this.content;
    }

    public final String component10() {
        return this.title;
    }

    public final String component11() {
        return this.update_time;
    }

    public final String component12() {
        return this.update_user;
    }

    public final boolean component13() {
        return this.isCheck;
    }

    public final int component2() {
        return this.create_time;
    }

    public final String component3() {
        return this.create_user;
    }

    public final int component4() {
        return this.f20693id;
    }

    public final int component5() {
        return this.movie_num;
    }

    public final int component6() {
        return this.product_num;
    }

    public final int component7() {
        return this.sort;
    }

    public final int component8() {
        return this.star_num;
    }

    public final int component9() {
        return this.status;
    }

    public final Nation copy(String str, int i, String str2, int i2, int i3, int i4, int i5, int i6, int i7, String str3, String str4, String str5, boolean z) {
        C7234l.m30617e(str, "content");
        C7234l.m30617e(str2, "create_user");
        C7234l.m30617e(str3, "title");
        C7234l.m30617e(str4, "update_time");
        C7234l.m30617e(str5, "update_user");
        return new Nation(str, i, str2, i2, i3, i4, i5, i6, i7, str3, str4, str5, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Nation)) {
            return false;
        }
        Nation nation = (Nation) obj;
        return C7234l.m30613a(this.content, nation.content) && this.create_time == nation.create_time && C7234l.m30613a(this.create_user, nation.create_user) && this.f20693id == nation.f20693id && this.movie_num == nation.movie_num && this.product_num == nation.product_num && this.sort == nation.sort && this.star_num == nation.star_num && this.status == nation.status && C7234l.m30613a(this.title, nation.title) && C7234l.m30613a(this.update_time, nation.update_time) && C7234l.m30613a(this.update_user, nation.update_user) && this.isCheck == nation.isCheck;
    }

    public final String getContent() {
        return this.content;
    }

    public final int getCreate_time() {
        return this.create_time;
    }

    public final String getCreate_user() {
        return this.create_user;
    }

    public final int getId() {
        return this.f20693id;
    }

    public final int getMovie_num() {
        return this.movie_num;
    }

    public final int getProduct_num() {
        return this.product_num;
    }

    public final int getSort() {
        return this.sort;
    }

    public final int getStar_num() {
        return this.star_num;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUpdate_time() {
        return this.update_time;
    }

    public final String getUpdate_user() {
        return this.update_user;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((((((((((this.content.hashCode() * 31) + this.create_time) * 31) + this.create_user.hashCode()) * 31) + this.f20693id) * 31) + this.movie_num) * 31) + this.product_num) * 31) + this.sort) * 31) + this.star_num) * 31) + this.status) * 31) + this.title.hashCode()) * 31) + this.update_time.hashCode()) * 31) + this.update_user.hashCode()) * 31;
        boolean z = this.isCheck;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        return hashCode + i;
    }

    public final boolean isCheck() {
        return this.isCheck;
    }

    public final void setCheck(boolean z) {
        this.isCheck = z;
    }

    public String toString() {
        return "Nation(content=" + this.content + ", create_time=" + this.create_time + ", create_user=" + this.create_user + ", id=" + this.f20693id + ", movie_num=" + this.movie_num + ", product_num=" + this.product_num + ", sort=" + this.sort + ", star_num=" + this.star_num + ", status=" + this.status + ", title=" + this.title + ", update_time=" + this.update_time + ", update_user=" + this.update_user + ", isCheck=" + this.isCheck + ')';
    }
}
