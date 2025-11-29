package com.limit.cache.bean;

import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class Pic {

    /* renamed from: id */
    private final int f22849id;
    private final String pic_url;
    private final int star_id;

    public Pic(int i, String str, int i2) {
        C7261l.m1863e(str, "pic_url");
        this.f22849id = i;
        this.pic_url = str;
        this.star_id = i2;
    }

    public static /* synthetic */ Pic copy$default(Pic pic, int i, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = pic.f22849id;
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
        return this.f22849id;
    }

    public final String component2() {
        return this.pic_url;
    }

    public final int component3() {
        return this.star_id;
    }

    public final Pic copy(int i, String str, int i2) {
        C7261l.m1863e(str, "pic_url");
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
        return this.f22849id == pic.f22849id && C7261l.m1867a(this.pic_url, pic.pic_url) && this.star_id == pic.star_id;
    }

    public final int getId() {
        return this.f22849id;
    }

    public final String getPic_url() {
        return this.pic_url;
    }

    public final int getStar_id() {
        return this.star_id;
    }

    public int hashCode() {
        return (((this.f22849id * 31) + this.pic_url.hashCode()) * 31) + this.star_id;
    }

    public String toString() {
        return "Pic(id=" + this.f22849id + ", pic_url=" + this.pic_url + ", star_id=" + this.star_id + ')';
    }
}
