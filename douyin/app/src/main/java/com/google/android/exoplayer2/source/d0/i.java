package com.google.android.exoplayer2.source.d0;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.e0.b;
import com.google.android.exoplayer2.e0.e;
import com.google.android.exoplayer2.e0.l;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.h;
import com.google.android.exoplayer2.util.a;
import com.google.android.exoplayer2.util.b0;
import java.io.IOException;

/* compiled from: ContainerMediaChunk.java */
/* loaded from: classes.dex */
public class i extends a {
    private final int m;
    private final long n;
    private final d o;
    private volatile int p;
    private volatile boolean q;
    private volatile boolean r;

    public i(h hVar, DataSpec dataSpec, Format format, int i, Object obj, long j, long j2, long j3, long j4, int i2, long j5, d dVar) {
        super(hVar, dataSpec, format, i, obj, j, j2, j3, j4);
        this.m = i2;
        this.n = j5;
        this.o = dVar;
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.google.android.exoplayer2.upstream.Loader.c
    public final void a() throws IOException, InterruptedException {
        DataSpec a2 = this.f5094a.a(this.p);
        try {
            b bVar = new b(this.h, a2.f5502c, this.h.a(a2));
            if (this.p == 0) {
                b g = g();
                g.a(this.n);
                this.o.a(g, this.j == C.f4435b ? 0L : this.j - this.n);
            }
            e eVar = this.o.o0;
            boolean z = false;
            int i = 0;
            while (i == 0 && !this.q) {
                i = eVar.a(bVar, (l) null);
            }
            if (i != 1) {
                z = true;
            }
            a.b(z);
            this.p = (int) (bVar.getPosition() - this.f5094a.f5502c);
            b0.a(this.h);
            this.r = true;
        } catch (Throwable th) {
            b0.a(this.h);
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.c
    public final void b() {
        this.q = true;
    }

    @Override // com.google.android.exoplayer2.source.d0.c
    public final long c() {
        return this.p;
    }

    @Override // com.google.android.exoplayer2.source.d0.l
    public long e() {
        return this.i + this.m;
    }

    @Override // com.google.android.exoplayer2.source.d0.l
    public boolean f() {
        return this.r;
    }
}
