package com.limit.cache.bean;

import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class Quality {
    private final boolean isVip;
    private final String name;
    private final String url;

    public Quality(String str, String str2, boolean z) {
        C7234l.m30617e(str2, "name");
        this.url = str;
        this.name = str2;
        this.isVip = z;
    }

    public static /* synthetic */ Quality copy$default(Quality quality, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = quality.url;
        }
        if ((i & 2) != 0) {
            str2 = quality.name;
        }
        if ((i & 4) != 0) {
            z = quality.isVip;
        }
        return quality.copy(str, str2, z);
    }

    public final String component1() {
        return this.url;
    }

    public final String component2() {
        return this.name;
    }

    public final boolean component3() {
        return this.isVip;
    }

    public final Quality copy(String str, String str2, boolean z) {
        C7234l.m30617e(str2, "name");
        return new Quality(str, str2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Quality)) {
            return false;
        }
        Quality quality = (Quality) obj;
        return C7234l.m30613a(this.url, quality.url) && C7234l.m30613a(this.name, quality.name) && this.isVip == quality.isVip;
    }

    public final String getName() {
        return this.name;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.url;
        int hashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.name.hashCode()) * 31;
        boolean z = this.isVip;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        return hashCode + i;
    }

    public final boolean isVip() {
        return this.isVip;
    }

    public String toString() {
        return "Quality(url=" + ((Object) this.url) + ", name=" + this.name + ", isVip=" + this.isVip + ')';
    }
}
