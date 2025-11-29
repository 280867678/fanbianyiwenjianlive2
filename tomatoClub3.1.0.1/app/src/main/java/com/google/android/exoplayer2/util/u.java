package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.b;
import com.google.android.exoplayer2.s;

/* compiled from: StandaloneMediaClock.java */
/* loaded from: classes.dex */
public final class u implements j {
    private final b a;
    private boolean b;
    private long c;
    private long d;
    private s e = s.e;

    public u(b bVar) {
        this.a = bVar;
    }

    public void a() {
        if (!this.b) {
            this.d = this.a.b();
            this.b = true;
        }
    }

    @Override // com.google.android.exoplayer2.util.j
    public s b() {
        return this.e;
    }

    public void c() {
        if (this.b) {
            a(e());
            this.b = false;
        }
    }

    @Override // com.google.android.exoplayer2.util.j
    public long e() {
        long j;
        long j2 = this.c;
        if (!this.b) {
            return j2;
        }
        long b = this.a.b() - this.d;
        s sVar = this.e;
        if (sVar.a == 1.0f) {
            j = b.a(b);
        } else {
            j = sVar.a(b);
        }
        return j2 + j;
    }

    public void a(long j) {
        this.c = j;
        if (this.b) {
            this.d = this.a.b();
        }
    }

    @Override // com.google.android.exoplayer2.util.j
    public s a(s sVar) {
        if (this.b) {
            a(e());
        }
        this.e = sVar;
        return sVar;
    }
}
