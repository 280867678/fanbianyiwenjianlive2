package com.limit.cache.bean;

import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class StarRecommend {
    private final String avatar;

    /* renamed from: id */
    private String f22863id;
    private final String uname;

    public StarRecommend(String str, String str2, String str3) {
        C7261l.m1863e(str2, "uname");
        this.f22863id = str;
        this.uname = str2;
        this.avatar = str3;
    }

    public /* synthetic */ StarRecommend(String str, String str2, String str3, int i, C7256g c7256g) {
        this(str, str2, (i & 4) != 0 ? null : str3);
    }

    public static /* synthetic */ StarRecommend copy$default(StarRecommend starRecommend, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = starRecommend.f22863id;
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
        return this.f22863id;
    }

    public final String component2() {
        return this.uname;
    }

    public final String component3() {
        return this.avatar;
    }

    public final StarRecommend copy(String str, String str2, String str3) {
        C7261l.m1863e(str2, "uname");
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
        return C7261l.m1867a(this.f22863id, starRecommend.f22863id) && C7261l.m1867a(this.uname, starRecommend.uname) && C7261l.m1867a(this.avatar, starRecommend.avatar);
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getId() {
        return this.f22863id;
    }

    public final String getUname() {
        return this.uname;
    }

    public int hashCode() {
        String str = this.f22863id;
        int i = 0;
        int hashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.uname.hashCode()) * 31;
        String str2 = this.avatar;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    public final void setId(String str) {
        this.f22863id = str;
    }

    public String toString() {
        return "StarRecommend(id=" + ((Object) this.f22863id) + ", uname=" + this.uname + ", avatar=" + ((Object) this.avatar) + ')';
    }
}
