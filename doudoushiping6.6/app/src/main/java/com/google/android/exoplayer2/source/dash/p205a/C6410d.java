package com.google.android.exoplayer2.source.dash.p205a;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.util.C6812ad;

/* renamed from: com.google.android.exoplayer2.source.dash.a.d */
/* loaded from: classes4.dex */
public final class C6410d {
    @AbstractC0208af

    /* renamed from: a */
    public final String f20139a;
    @AbstractC0209ag

    /* renamed from: b */
    public final String f20140b;
    @AbstractC0209ag

    /* renamed from: c */
    public final String f20141c;

    public C6410d(@AbstractC0208af String str, @AbstractC0209ag String str2, @AbstractC0209ag String str3) {
        this.f20139a = str;
        this.f20140b = str2;
        this.f20141c = str3;
    }

    public boolean equals(@AbstractC0209ag Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C6410d dVar = (C6410d) obj;
        return C6812ad.m47778a((Object) this.f20139a, (Object) dVar.f20139a) && C6812ad.m47778a((Object) this.f20140b, (Object) dVar.f20140b) && C6812ad.m47778a((Object) this.f20141c, (Object) dVar.f20141c);
    }

    public int hashCode() {
        String str = this.f20139a;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f20140b;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f20141c;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }
}
