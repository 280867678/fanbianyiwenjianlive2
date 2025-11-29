package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.source.r;
import com.google.android.exoplayer2.source.s;
import com.google.android.exoplayer2.trackselection.f;
import com.google.android.exoplayer2.upstream.b;
import com.google.android.exoplayer2.y;
import java.io.IOException;

/* compiled from: DeferredMediaPeriod.java */
/* loaded from: classes.dex */
public final class k implements r, r.a {
    public final s o0;
    public final s.a p0;
    private final b q0;
    private r r0;
    private r.a s0;
    private long t0;
    @Nullable
    private a u0;
    private boolean v0;
    private long w0 = C.f4435b;

    /* compiled from: DeferredMediaPeriod.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(s.a aVar, IOException iOException);
    }

    public k(s sVar, s.a aVar, b bVar) {
        this.p0 = aVar;
        this.q0 = bVar;
        this.o0 = sVar;
    }

    @Override // com.google.android.exoplayer2.source.r, com.google.android.exoplayer2.source.y
    public long b() {
        return this.r0.b();
    }

    @Override // com.google.android.exoplayer2.source.r
    public void c() throws IOException {
        try {
            if (this.r0 != null) {
                this.r0.c();
            } else {
                this.o0.a();
            }
        } catch (IOException e) {
            a aVar = this.u0;
            if (aVar == null) {
                throw e;
            } else if (!this.v0) {
                this.v0 = true;
                aVar.a(this.p0, e);
            }
        }
    }

    public void d(long j) {
        if (this.t0 == 0 && j != 0) {
            this.w0 = j;
            this.t0 = j;
        }
    }

    @Override // com.google.android.exoplayer2.source.r
    public TrackGroupArray e() {
        return this.r0.e();
    }

    @Override // com.google.android.exoplayer2.source.r, com.google.android.exoplayer2.source.y
    public long f() {
        return this.r0.f();
    }

    public void g() {
        r rVar = this.r0;
        if (rVar != null) {
            this.o0.a(rVar);
        }
    }

    public void a(a aVar) {
        this.u0 = aVar;
    }

    @Override // com.google.android.exoplayer2.source.r, com.google.android.exoplayer2.source.y
    public boolean b(long j) {
        r rVar = this.r0;
        return rVar != null && rVar.b(j);
    }

    public void a() {
        this.r0 = this.o0.a(this.p0, this.q0);
        if (this.s0 != null) {
            this.r0.a(this, this.t0);
        }
    }

    /* renamed from: b */
    public void a(r rVar) {
        this.s0.a((r.a) this);
    }

    @Override // com.google.android.exoplayer2.source.r
    public long d() {
        return this.r0.d();
    }

    @Override // com.google.android.exoplayer2.source.r
    public void a(r.a aVar, long j) {
        this.s0 = aVar;
        this.t0 = j;
        r rVar = this.r0;
        if (rVar != null) {
            rVar.a(this, j);
        }
    }

    @Override // com.google.android.exoplayer2.source.r, com.google.android.exoplayer2.source.y
    public void c(long j) {
        this.r0.c(j);
    }

    @Override // com.google.android.exoplayer2.source.r
    public long a(f[] fVarArr, boolean[] zArr, x[] xVarArr, boolean[] zArr2, long j) {
        long j2;
        long j3 = this.w0;
        if (j3 == C.f4435b || j != 0) {
            j2 = j;
        } else {
            this.w0 = C.f4435b;
            j2 = j3;
        }
        return this.r0.a(fVarArr, zArr, xVarArr, zArr2, j2);
    }

    @Override // com.google.android.exoplayer2.source.r
    public void a(long j, boolean z) {
        this.r0.a(j, z);
    }

    @Override // com.google.android.exoplayer2.source.r
    public long a(long j) {
        return this.r0.a(j);
    }

    @Override // com.google.android.exoplayer2.source.r
    public long a(long j, y yVar) {
        return this.r0.a(j, yVar);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.source.r.a
    public void a(r rVar) {
        this.s0.a((r) this);
    }
}
