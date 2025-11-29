package e.j.a.a.r0.i0;

import com.google.android.exoplayer2.Format;
import e.j.a.a.m0.d;
import e.j.a.a.m0.g;
import e.j.a.a.m0.n;
import e.j.a.a.v0.j;
import e.j.a.a.v0.l;
import e.j.a.a.w0.e;
import e.j.a.a.w0.i0;
import java.io.IOException;

/* compiled from: ContainerMediaChunk.java */
/* loaded from: classes.dex */
public class i extends a {
    public static final n t = new n();
    public final int n;
    public final long o;
    public final e p;
    public long q;
    public volatile boolean r;
    public boolean s;

    public i(j jVar, l lVar, Format format, int i2, Object obj, long j, long j2, long j3, long j4, long j5, int i3, long j6, e eVar) {
        super(jVar, lVar, format, i2, obj, j, j2, j3, j4, j5);
        this.n = i3;
        this.o = j6;
        this.p = eVar;
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public final void a() throws IOException, InterruptedException {
        l a2 = this.f9922a.a(this.q);
        try {
            d dVar = new d(this.f9929h, a2.f10753d, this.f9929h.a(a2));
            if (this.q == 0) {
                c i2 = i();
                i2.a(this.o);
                this.p.a(i2, this.j == -9223372036854775807L ? -9223372036854775807L : this.j - this.o, this.k == -9223372036854775807L ? -9223372036854775807L : this.k - this.o);
            }
            g gVar = this.p.f9930b;
            boolean z = false;
            int i3 = 0;
            while (i3 == 0 && !this.r) {
                i3 = gVar.a(dVar, t);
            }
            if (i3 != 1) {
                z = true;
            }
            e.b(z);
            this.q = dVar.getPosition() - this.f9922a.f10753d;
            i0.a((j) this.f9929h);
            this.s = true;
        } catch (Throwable th) {
            i0.a((j) this.f9929h);
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public final void b() {
        this.r = true;
    }

    @Override // e.j.a.a.r0.i0.l
    public long g() {
        return this.f9962i + this.n;
    }

    @Override // e.j.a.a.r0.i0.l
    public boolean h() {
        return this.s;
    }
}
