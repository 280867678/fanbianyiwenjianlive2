package com.google.android.exoplayer2;

import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.util.C6808a;

/* renamed from: com.google.android.exoplayer2.v */
/* loaded from: classes4.dex */
public final class C6849v {

    /* renamed from: a */
    public static final C6849v f22666a = new C6849v(1.0f);

    /* renamed from: b */
    public final float f22667b;

    /* renamed from: c */
    public final float f22668c;

    /* renamed from: d */
    public final boolean f22669d;

    /* renamed from: e */
    private final int f22670e;

    public C6849v(float f) {
        this(f, 1.0f, false);
    }

    public C6849v(float f, float f2) {
        this(f, f2, false);
    }

    public C6849v(float f, float f2, boolean z) {
        boolean z2 = true;
        C6808a.m47824a(f > 0.0f);
        C6808a.m47824a(f2 <= 0.0f ? false : z2);
        this.f22667b = f;
        this.f22668c = f2;
        this.f22669d = z;
        this.f22670e = Math.round(f * 1000.0f);
    }

    /* renamed from: a */
    public long m47526a(long j) {
        return j * this.f22670e;
    }

    public boolean equals(@AbstractC0209ag Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C6849v vVar = (C6849v) obj;
        return this.f22667b == vVar.f22667b && this.f22668c == vVar.f22668c && this.f22669d == vVar.f22669d;
    }

    public int hashCode() {
        return ((((527 + Float.floatToRawIntBits(this.f22667b)) * 31) + Float.floatToRawIntBits(this.f22668c)) * 31) + (this.f22669d ? 1 : 0);
    }
}
