package com.cxw.hv_xrk.bean;

import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1766py;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.oOO0O0O;

/* loaded from: classes5.dex */
public final class ActorSection implements oOO0O0O {
    public String cover;

    /* renamed from: id */
    public int f991id;
    public String name;
    public String title;

    public ActorSection() {
        this(null, 0, null, null, 15, null);
    }

    public ActorSection(String str, int i, String str2, String str3) {
        C1907tw.OooO0o0(str, "title");
        C1907tw.OooO0o0(str2, "cover");
        C1907tw.OooO0o0(str3, "name");
        this.title = str;
        this.f991id = i;
        this.cover = str2;
        this.name = str3;
    }

    public static /* synthetic */ ActorSection copy$default(ActorSection actorSection, String str, int i, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = actorSection.title;
        }
        if ((i2 & 2) != 0) {
            i = actorSection.f991id;
        }
        if ((i2 & 4) != 0) {
            str2 = actorSection.cover;
        }
        if ((i2 & 8) != 0) {
            str3 = actorSection.name;
        }
        return actorSection.copy(str, i, str2, str3);
    }

    public final String component1() {
        return this.title;
    }

    public final int component2() {
        return this.f991id;
    }

    public final String component3() {
        return this.cover;
    }

    public final String component4() {
        return this.name;
    }

    public final ActorSection copy(String str, int i, String str2, String str3) {
        C1907tw.OooO0o0(str, "title");
        C1907tw.OooO0o0(str2, "cover");
        C1907tw.OooO0o0(str3, "name");
        return new ActorSection(str, i, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActorSection)) {
            return false;
        }
        ActorSection actorSection = (ActorSection) obj;
        return C1907tw.OooO00o(this.title, actorSection.title) && this.f991id == actorSection.f991id && C1907tw.OooO00o(this.cover, actorSection.cover) && C1907tw.OooO00o(this.name, actorSection.name);
    }

    public final String getCover() {
        return this.cover;
    }

    public final int getId() {
        return this.f991id;
    }

    @Override // com.google.android.exoplayer2.util.oOO0O0O0
    public int getItemType() {
        return oOO0O0O.OooO0O0.OooO00o(this);
    }

    public final String getName() {
        return this.name;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int i = 0;
        int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.f991id) * 31;
        String str2 = this.cover;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.name;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.android.exoplayer2.util.oOO0O0O
    public boolean isHeader() {
        return !C1766py.OooOO0o(this.title);
    }

    public final void setCover(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.cover = str;
    }

    public final void setId(int i) {
        this.f991id = i;
    }

    public final void setName(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.name = str;
    }

    public final void setTitle(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.title = str;
    }

    public String toString() {
        return "ActorSection(title=" + this.title + ", id=" + this.f991id + ", cover=" + this.cover + ", name=" + this.name + ")";
    }

    public /* synthetic */ ActorSection(String str, int i, String str2, String str3, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3);
    }
}
