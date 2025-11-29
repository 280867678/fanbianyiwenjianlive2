package com.limit.cache.bean;

import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class StarRecommend {
    private final String avatar;

    /* renamed from: id */
    private String f20710id;
    private final String uname;

    public StarRecommend(String str, String str2, String str3) {
        C7234l.m30617e(str2, "uname");
        this.f20710id = str;
        this.uname = str2;
        this.avatar = str3;
    }

    public /* synthetic */ StarRecommend(String str, String str2, String str3, int i, C7229g c7229g) {
        this(str, str2, (i & 4) != 0 ? null : str3);
    }

    public static /* synthetic */ StarRecommend copy$default(StarRecommend starRecommend, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = starRecommend.f20710id;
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
        return this.f20710id;
    }

    public final String component2() {
        return this.uname;
    }

    public final String component3() {
        return this.avatar;
    }

    public final StarRecommend copy(String str, String str2, String str3) {
        C7234l.m30617e(str2, "uname");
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
        return C7234l.m30613a(this.f20710id, starRecommend.f20710id) && C7234l.m30613a(this.uname, starRecommend.uname) && C7234l.m30613a(this.avatar, starRecommend.avatar);
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getId() {
        return this.f20710id;
    }

    public final String getUname() {
        return this.uname;
    }

    public int hashCode() {
        String str = this.f20710id;
        int i = 0;
        int hashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.uname.hashCode()) * 31;
        String str2 = this.avatar;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    public final void setId(String str) {
        this.f20710id = str;
    }

    public String toString() {
        return "StarRecommend(id=" + ((Object) this.f20710id) + ", uname=" + this.uname + ", avatar=" + ((Object) this.avatar) + ')';
    }
}
