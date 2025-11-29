package com.cxw.hv_mhsp.bean;

import com.cxw.hv_mhsp.bean.NavEntity;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1766py;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.oOO0O0O;

/* loaded from: classes7.dex */
public final class HomeNavT implements oOO0O0O {
    public int count;

    /* renamed from: id */
    public int f722id;

    /* renamed from: t */
    public NavEntity.Nav.Fnav f723t;
    public String title;

    public HomeNavT() {
        this(0, null, 0, null, 15, null);
    }

    public HomeNavT(int i, String str, int i2, NavEntity.Nav.Fnav fnav) {
        C1907tw.OooO0o0(str, "title");
        C1907tw.OooO0o0(fnav, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_START_TIME);
        this.f722id = i;
        this.title = str;
        this.count = i2;
        this.f723t = fnav;
    }

    public static /* synthetic */ HomeNavT copy$default(HomeNavT homeNavT, int i, String str, int i2, NavEntity.Nav.Fnav fnav, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = homeNavT.f722id;
        }
        if ((i3 & 2) != 0) {
            str = homeNavT.title;
        }
        if ((i3 & 4) != 0) {
            i2 = homeNavT.count;
        }
        if ((i3 & 8) != 0) {
            fnav = homeNavT.f723t;
        }
        return homeNavT.copy(i, str, i2, fnav);
    }

    public final int component1() {
        return this.f722id;
    }

    public final String component2() {
        return this.title;
    }

    public final int component3() {
        return this.count;
    }

    public final NavEntity.Nav.Fnav component4() {
        return this.f723t;
    }

    public final HomeNavT copy(int i, String str, int i2, NavEntity.Nav.Fnav fnav) {
        C1907tw.OooO0o0(str, "title");
        C1907tw.OooO0o0(fnav, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_START_TIME);
        return new HomeNavT(i, str, i2, fnav);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomeNavT)) {
            return false;
        }
        HomeNavT homeNavT = (HomeNavT) obj;
        return this.f722id == homeNavT.f722id && C1907tw.OooO00o(this.title, homeNavT.title) && this.count == homeNavT.count && C1907tw.OooO00o(this.f723t, homeNavT.f723t);
    }

    public final int getCount() {
        return this.count;
    }

    public final int getId() {
        return this.f722id;
    }

    @Override // com.google.android.exoplayer2.util.oOO0O0O0
    public int getItemType() {
        return oOO0O0O.OooO0O0.OooO00o(this);
    }

    public final NavEntity.Nav.Fnav getT() {
        return this.f723t;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int i = this.f722id * 31;
        String str = this.title;
        int i2 = 0;
        int hashCode = (((i + (str != null ? str.hashCode() : 0)) * 31) + this.count) * 31;
        NavEntity.Nav.Fnav fnav = this.f723t;
        if (fnav != null) {
            i2 = fnav.hashCode();
        }
        return hashCode + i2;
    }

    @Override // com.google.android.exoplayer2.util.oOO0O0O
    public boolean isHeader() {
        return !C1766py.OooOO0o(this.title);
    }

    public final void setCount(int i) {
        this.count = i;
    }

    public final void setId(int i) {
        this.f722id = i;
    }

    public final void setT(NavEntity.Nav.Fnav fnav) {
        C1907tw.OooO0o0(fnav, "<set-?>");
        this.f723t = fnav;
    }

    public final void setTitle(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.title = str;
    }

    public String toString() {
        return "HomeNavT(id=" + this.f722id + ", title=" + this.title + ", count=" + this.count + ", t=" + this.f723t + ")";
    }

    public /* synthetic */ HomeNavT(int i, String str, int i2, NavEntity.Nav.Fnav fnav, int i3, C1728ow owVar) {
        NavEntity.Nav.Fnav fnav2;
        HomeNavT homeNavT;
        int i4 = 0;
        int i5 = (i3 & 1) != 0 ? 0 : i;
        String str2 = (i3 & 2) != 0 ? "" : str;
        i4 = (i3 & 4) == 0 ? i2 : i4;
        if ((i3 & 8) != 0) {
            fnav2 = new NavEntity.Nav.Fnav(0, 0, 0, 0, 0, null, 0, 0, 0, 0, 0, null, null, 0, 16383, null);
            homeNavT = this;
        } else {
            homeNavT = this;
            fnav2 = fnav;
        }
        new HomeNavT(i5, str2, i4, fnav2);
    }
}
