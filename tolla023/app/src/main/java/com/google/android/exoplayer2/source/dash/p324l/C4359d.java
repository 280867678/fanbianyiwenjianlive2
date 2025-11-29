package com.google.android.exoplayer2.source.dash.p324l;

import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: com.google.android.exoplayer2.source.dash.l.d */
/* loaded from: classes.dex */
public final class C4359d {

    /* renamed from: a */
    public final String f16251a;

    /* renamed from: b */
    public final String f16252b;

    /* renamed from: c */
    public final String f16253c;

    public C4359d(String str, String str2, String str3) {
        this.f16251a = str;
        this.f16252b = str2;
        this.f16253c = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4359d.class != obj.getClass()) {
            return false;
        }
        C4359d c4359d = (C4359d) obj;
        return C2500p0.m18408b(this.f16251a, c4359d.f16251a) && C2500p0.m18408b(this.f16252b, c4359d.f16252b) && C2500p0.m18408b(this.f16253c, c4359d.f16253c);
    }

    public int hashCode() {
        int hashCode = this.f16251a.hashCode() * 31;
        String str = this.f16252b;
        int i = 0;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f16253c;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode2 + i;
    }
}
