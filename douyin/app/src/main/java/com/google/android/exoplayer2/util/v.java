package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.s;

/* compiled from: StandaloneMediaClock.java */
/* loaded from: classes.dex */
public final class v implements m {
    private final c o0;
    private boolean p0;
    private long q0;
    private long r0;
    private s s0 = s.e;

    public v(c cVar) {
        this.o0 = cVar;
    }

    public void a(long j) {
        this.q0 = j;
        if (this.p0) {
            this.r0 = this.o0.a();
        }
    }

    public void b() {
        if (!this.p0) {
            this.r0 = this.o0.a();
            this.p0 = true;
        }
    }

    @Override // com.google.android.exoplayer2.util.m
    public s c() {
        return this.s0;
    }

    public void d() {
        if (this.p0) {
            a(a());
            this.p0 = false;
        }
    }

    @Override // com.google.android.exoplayer2.util.m
    public long a() {
        long j;
        long j2 = this.q0;
        if (!this.p0) {
            return j2;
        }
        long a2 = this.o0.a() - this.r0;
        s sVar = this.s0;
        if (sVar.f5041a == 1.0f) {
            j = C.a(a2);
        } else {
            j = sVar.a(a2);
        }
        return j2 + j;
    }

    @Override // com.google.android.exoplayer2.util.m
    public s a(s sVar) {
        if (this.p0) {
            a(a());
        }
        this.s0 = sVar;
        return sVar;
    }
}
