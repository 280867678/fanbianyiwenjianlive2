package com.google.android.exoplayer2.extractor;

import android.support.annotation.AbstractC0209ag;

/* renamed from: com.google.android.exoplayer2.extractor.n */
/* loaded from: classes4.dex */
public final class C6233n {

    /* renamed from: a */
    public static final C6233n f19292a = new C6233n(0, 0);

    /* renamed from: b */
    public final long f19293b;

    /* renamed from: c */
    public final long f19294c;

    public C6233n(long j, long j2) {
        this.f19293b = j;
        this.f19294c = j2;
    }

    public String toString() {
        return "[timeUs=" + this.f19293b + ", position=" + this.f19294c + "]";
    }

    public boolean equals(@AbstractC0209ag Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C6233n nVar = (C6233n) obj;
        return this.f19293b == nVar.f19293b && this.f19294c == nVar.f19294c;
    }

    public int hashCode() {
        return (((int) this.f19293b) * 31) + ((int) this.f19294c);
    }
}
