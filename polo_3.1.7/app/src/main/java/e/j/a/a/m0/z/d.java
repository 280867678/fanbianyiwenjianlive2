package e.j.a.a.m0.z;

import com.google.android.exoplayer2.ParserException;
import com.lzy.okgo.cache.CacheEntity;
import e.j.a.a.i0.y;
import e.j.a.a.m0.h;
import e.j.a.a.w0.e;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.o;
import e.j.a.a.w0.v;
import java.io.IOException;

/* compiled from: WavHeaderReader.java */
/* loaded from: classes.dex */
public final class d {

    /* compiled from: WavHeaderReader.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f9784a;

        /* renamed from: b  reason: collision with root package name */
        public final long f9785b;

        public a(int i2, long j) {
            this.f9784a = i2;
            this.f9785b = j;
        }

        public static a a(h hVar, v vVar) throws IOException, InterruptedException {
            hVar.a(vVar.f10906a, 0, 8);
            vVar.e(0);
            return new a(vVar.i(), vVar.n());
        }
    }

    public static c a(h hVar) throws IOException, InterruptedException {
        e.a(hVar);
        v vVar = new v(16);
        if (a.a(hVar, vVar).f9784a != y.f9071a) {
            return null;
        }
        hVar.a(vVar.f10906a, 0, 4);
        vVar.e(0);
        int i2 = vVar.i();
        if (i2 != y.f9072b) {
            o.b("WavHeaderReader", "Unsupported RIFF format: " + i2);
            return null;
        }
        a a2 = a.a(hVar, vVar);
        while (a2.f9784a != y.f9073c) {
            hVar.a((int) a2.f9785b);
            a2 = a.a(hVar, vVar);
        }
        e.b(a2.f9785b >= 16);
        hVar.a(vVar.f10906a, 0, 16);
        vVar.e(0);
        int p = vVar.p();
        int p2 = vVar.p();
        int o = vVar.o();
        int o2 = vVar.o();
        int p3 = vVar.p();
        int p4 = vVar.p();
        int i3 = (p2 * p4) / 8;
        if (p3 == i3) {
            int a3 = y.a(p, p4);
            if (a3 == 0) {
                o.b("WavHeaderReader", "Unsupported WAV format: " + p4 + " bit/sample, type " + p);
                return null;
            }
            hVar.a(((int) a2.f9785b) - 16);
            return new c(p2, o, o2, p3, p4, a3);
        }
        throw new ParserException("Expected block alignment: " + i3 + "; got: " + p3);
    }

    public static void a(h hVar, c cVar) throws IOException, InterruptedException {
        e.a(hVar);
        e.a(cVar);
        hVar.c();
        v vVar = new v(8);
        a a2 = a.a(hVar, vVar);
        while (a2.f9784a != i0.b(CacheEntity.DATA)) {
            o.d("WavHeaderReader", "Ignoring unknown WAV chunk: " + a2.f9784a);
            long j = a2.f9785b + 8;
            if (a2.f9784a == i0.b("RIFF")) {
                j = 12;
            }
            if (j <= 2147483647L) {
                hVar.c((int) j);
                a2 = a.a(hVar, vVar);
            } else {
                throw new ParserException("Chunk is too large (~2GB+) to skip; id: " + a2.f9784a);
            }
        }
        hVar.c(8);
        cVar.a(hVar.getPosition(), a2.f9785b);
    }
}
