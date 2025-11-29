package com.google.android.exoplayer2.source.smoothstreaming.manifest;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;

/* renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.c */
/* loaded from: classes4.dex */
public final class C6567c implements Comparable<C6567c> {

    /* renamed from: a */
    public final int f20984a;

    /* renamed from: b */
    public final int f20985b;

    public C6567c(int i, int i2) {
        this.f20984a = i;
        this.f20985b = i2;
    }

    public String toString() {
        return this.f20984a + "." + this.f20985b;
    }

    public boolean equals(@AbstractC0209ag Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C6567c cVar = (C6567c) obj;
        return this.f20984a == cVar.f20984a && this.f20985b == cVar.f20985b;
    }

    public int hashCode() {
        return (this.f20984a * 31) + this.f20985b;
    }

    /* renamed from: a */
    public int compareTo(@AbstractC0208af C6567c cVar) {
        int i = this.f20984a - cVar.f20984a;
        return i == 0 ? this.f20985b - cVar.f20985b : i;
    }
}
