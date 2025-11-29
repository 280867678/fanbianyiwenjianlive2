package com.google.android.exoplayer2.source.dash.p205a;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;

/* renamed from: com.google.android.exoplayer2.source.dash.a.i */
/* loaded from: classes4.dex */
public final class C6418i implements Comparable<C6418i> {

    /* renamed from: a */
    public final int f20169a;

    /* renamed from: b */
    public final int f20170b;

    /* renamed from: c */
    public final int f20171c;

    public C6418i(int i, int i2, int i3) {
        this.f20169a = i;
        this.f20170b = i2;
        this.f20171c = i3;
    }

    public String toString() {
        return this.f20169a + "." + this.f20170b + "." + this.f20171c;
    }

    public boolean equals(@AbstractC0209ag Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C6418i iVar = (C6418i) obj;
        return this.f20169a == iVar.f20169a && this.f20170b == iVar.f20170b && this.f20171c == iVar.f20171c;
    }

    public int hashCode() {
        return (((this.f20169a * 31) + this.f20170b) * 31) + this.f20171c;
    }

    /* renamed from: a */
    public int compareTo(@AbstractC0208af C6418i iVar) {
        int i = this.f20169a - iVar.f20169a;
        if (i != 0) {
            return i;
        }
        int i2 = this.f20170b - iVar.f20170b;
        return i2 == 0 ? this.f20171c - iVar.f20171c : i2;
    }
}
