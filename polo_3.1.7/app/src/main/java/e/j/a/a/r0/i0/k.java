package e.j.a.a.r0.i0;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import e.j.a.a.m0.d;
import e.j.a.a.m0.g;
import e.j.a.a.m0.n;
import e.j.a.a.v0.j;
import e.j.a.a.v0.l;
import e.j.a.a.w0.e;
import e.j.a.a.w0.i0;
import java.io.IOException;

/* compiled from: InitializationChunk.java */
/* loaded from: classes.dex */
public final class k extends d {
    public static final n l = new n();

    /* renamed from: i  reason: collision with root package name */
    public final e f9961i;
    public long j;
    public volatile boolean k;

    public k(j jVar, l lVar, Format format, int i2, @Nullable Object obj, e eVar) {
        super(jVar, lVar, 2, format, i2, obj, -9223372036854775807L, -9223372036854775807L);
        this.f9961i = eVar;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public void a() throws IOException, InterruptedException {
        l a2 = this.f9922a.a(this.j);
        try {
            d dVar = new d(this.f9929h, a2.f10753d, this.f9929h.a(a2));
            if (this.j == 0) {
                this.f9961i.a(null, -9223372036854775807L, -9223372036854775807L);
            }
            g gVar = this.f9961i.f9930b;
            int i2 = 0;
            while (i2 == 0 && !this.k) {
                i2 = gVar.a(dVar, l);
            }
            boolean z = true;
            if (i2 == 1) {
                z = false;
            }
            e.b(z);
            this.j = dVar.getPosition() - this.f9922a.f10753d;
        } finally {
            i0.a((j) this.f9929h);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public void b() {
        this.k = true;
    }
}
