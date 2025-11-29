package com.google.android.exoplayer2;

import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.util.C6808a;

/* renamed from: com.google.android.exoplayer2.ad */
/* loaded from: classes4.dex */
public final class C5954ad {

    /* renamed from: a */
    public static final C5954ad f17262a = new C5954ad(0, 0);

    /* renamed from: b */
    public static final C5954ad f17263b = new C5954ad(Long.MAX_VALUE, Long.MAX_VALUE);

    /* renamed from: c */
    public static final C5954ad f17264c = new C5954ad(Long.MAX_VALUE, 0);

    /* renamed from: d */
    public static final C5954ad f17265d = new C5954ad(0, Long.MAX_VALUE);

    /* renamed from: e */
    public static final C5954ad f17266e = f17262a;

    /* renamed from: f */
    public final long f17267f;

    /* renamed from: g */
    public final long f17268g;

    public C5954ad(long j, long j2) {
        boolean z = true;
        C6808a.m47824a(j >= 0);
        C6808a.m47824a(j2 < 0 ? false : z);
        this.f17267f = j;
        this.f17268g = j2;
    }

    public boolean equals(@AbstractC0209ag Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C5954ad adVar = (C5954ad) obj;
        return this.f17267f == adVar.f17267f && this.f17268g == adVar.f17268g;
    }

    public int hashCode() {
        return (((int) this.f17267f) * 31) + ((int) this.f17268g);
    }
}
