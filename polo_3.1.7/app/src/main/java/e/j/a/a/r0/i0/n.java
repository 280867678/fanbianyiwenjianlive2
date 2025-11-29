package e.j.a.a.r0.i0;

import com.google.android.exoplayer2.Format;
import e.j.a.a.m0.d;
import e.j.a.a.m0.q;
import e.j.a.a.v0.j;
import e.j.a.a.v0.l;
import e.j.a.a.w0.i0;
import java.io.IOException;

/* compiled from: SingleSampleMediaChunk.java */
/* loaded from: classes.dex */
public final class n extends a {
    public final int n;
    public final Format o;
    public long p;
    public boolean q;

    public n(j jVar, l lVar, Format format, int i2, Object obj, long j, long j2, long j3, int i3, Format format2) {
        super(jVar, lVar, format, i2, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.n = i3;
        this.o = format2;
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public void a() throws IOException, InterruptedException {
        try {
            long a2 = this.f9929h.a(this.f9922a.a(this.p));
            if (a2 != -1) {
                a2 += this.p;
            }
            d dVar = new d(this.f9929h, this.p, a2);
            c i2 = i();
            i2.a(0L);
            q a3 = i2.a(0, this.n);
            a3.a(this.o);
            for (int i3 = 0; i3 != -1; i3 = a3.a(dVar, Integer.MAX_VALUE, true)) {
                this.p += i3;
            }
            a3.a(this.f9927f, 1, (int) this.p, 0, null);
            i0.a((j) this.f9929h);
            this.q = true;
        } catch (Throwable th) {
            i0.a((j) this.f9929h);
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public void b() {
    }

    @Override // e.j.a.a.r0.i0.l
    public boolean h() {
        return this.q;
    }
}
