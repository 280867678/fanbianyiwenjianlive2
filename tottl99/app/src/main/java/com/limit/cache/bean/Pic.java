package com.limit.cache.bean;

import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class Pic {

    /* renamed from: id */
    private final int f20696id;
    private final String pic_url;
    private final int star_id;

    public Pic(int i, String str, int i2) {
        C7234l.m30617e(str, "pic_url");
        this.f20696id = i;
        this.pic_url = str;
        this.star_id = i2;
    }

    public static /* synthetic */ Pic copy$default(Pic pic, int i, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = pic.f20696id;
        }
        if ((i3 & 2) != 0) {
            str = pic.pic_url;
        }
        if ((i3 & 4) != 0) {
            i2 = pic.star_id;
        }
        return pic.copy(i, str, i2);
    }

    public final int component1() {
        return this.f20696id;
    }

    public final String component2() {
        return this.pic_url;
    }

    public final int component3() {
        return this.star_id;
    }

    public final Pic copy(int i, String str, int i2) {
        C7234l.m30617e(str, "pic_url");
        return new Pic(i, str, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Pic)) {
            return false;
        }
        Pic pic = (Pic) obj;
        return this.f20696id == pic.f20696id && C7234l.m30613a(this.pic_url, pic.pic_url) && this.star_id == pic.star_id;
    }

    public final int getId() {
        return this.f20696id;
    }

    public final String getPic_url() {
        return this.pic_url;
    }

    public final int getStar_id() {
        return this.star_id;
    }

    public int hashCode() {
        return (((this.f20696id * 31) + this.pic_url.hashCode()) * 31) + this.star_id;
    }

    public String toString() {
        return "Pic(id=" + this.f20696id + ", pic_url=" + this.pic_url + ", star_id=" + this.star_id + ')';
    }
}
