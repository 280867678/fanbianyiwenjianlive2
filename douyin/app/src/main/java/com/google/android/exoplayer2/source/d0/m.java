package com.google.android.exoplayer2.source.d0;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.e0.b;
import com.google.android.exoplayer2.e0.o;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.h;
import com.google.android.exoplayer2.util.b0;
import java.io.IOException;

/* compiled from: SingleSampleMediaChunk.java */
/* loaded from: classes.dex */
public final class m extends a {
    private final int m;
    private final Format n;
    private volatile int o;
    private volatile boolean p;

    public m(h hVar, DataSpec dataSpec, Format format, int i, Object obj, long j, long j2, long j3, int i2, Format format2) {
        super(hVar, dataSpec, format, i, obj, j, j2, C.f4435b, j3);
        this.m = i2;
        this.n = format2;
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.google.android.exoplayer2.upstream.Loader.c
    public void a() throws IOException, InterruptedException {
        try {
            long a2 = this.h.a(this.f5094a.a(this.o));
            if (a2 != -1) {
                a2 += this.o;
            }
            b bVar = new b(this.h, this.o, a2);
            b g = g();
            g.a(0L);
            o a3 = g.a(0, this.m);
            a3.a(this.n);
            for (int i = 0; i != -1; i = a3.a(bVar, Integer.MAX_VALUE, true)) {
                this.o += i;
            }
            a3.a(this.f, 1, this.o, 0, null);
            b0.a(this.h);
            this.p = true;
        } catch (Throwable th) {
            b0.a(this.h);
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.c
    public void b() {
    }

    @Override // com.google.android.exoplayer2.source.d0.c
    public long c() {
        return this.o;
    }

    @Override // com.google.android.exoplayer2.source.d0.l
    public boolean f() {
        return this.p;
    }
}
