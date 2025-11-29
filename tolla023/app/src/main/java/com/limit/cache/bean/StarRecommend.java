package com.limit.cache.bean;

import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class StarRecommend {
    private final String avatar;

    /* renamed from: id */
    private String f23132id;
    private final String uname;

    public StarRecommend(String str, String str2, String str3) {
        C7603l.m1980e(str2, "uname");
        this.f23132id = str;
        this.uname = str2;
        this.avatar = str3;
    }

    public /* synthetic */ StarRecommend(String str, String str2, String str3, int i, C7598g c7598g) {
        this(str, str2, (i & 4) != 0 ? null : str3);
    }

    public static /* synthetic */ StarRecommend copy$default(StarRecommend starRecommend, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = starRecommend.f23132id;
        }
        if ((i & 2) != 0) {
            str2 = starRecommend.uname;
        }
        if ((i & 4) != 0) {
            str3 = starRecommend.avatar;
        }
        return starRecommend.copy(str, str2, str3);
    }

    public final String component1() {
        return this.f23132id;
    }

    public final String component2() {
        return this.uname;
    }

    public final String component3() {
        return this.avatar;
    }

    public final StarRecommend copy(String str, String str2, String str3) {
        C7603l.m1980e(str2, "uname");
        return new StarRecommend(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StarRecommend)) {
            return false;
        }
        StarRecommend starRecommend = (StarRecommend) obj;
        return C7603l.m1984a(this.f23132id, starRecommend.f23132id) && C7603l.m1984a(this.uname, starRecommend.uname) && C7603l.m1984a(this.avatar, starRecommend.avatar);
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getId() {
        return this.f23132id;
    }

    public final String getUname() {
        return this.uname;
    }

    public int hashCode() {
        String str = this.f23132id;
        int i = 0;
        int hashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.uname.hashCode()) * 31;
        String str2 = this.avatar;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    public final void setId(String str) {
        this.f23132id = str;
    }

    public String toString() {
        return "StarRecommend(id=" + ((Object) this.f23132id) + ", uname=" + this.uname + ", avatar=" + ((Object) this.avatar) + ')';
    }
}
