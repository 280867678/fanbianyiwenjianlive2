package p067e.p170j.p171a.p172a.p179m0.p188z;

import com.google.android.exoplayer2.ParserException;
import com.lzy.okgo.cache.CacheEntity;
import java.io.IOException;
import p067e.p170j.p171a.p172a.p174i0.WavUtil;
import p067e.p170j.p171a.p172a.p179m0.ExtractorInput;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.z.d */
/* loaded from: classes.dex */
public final class WavHeaderReader {

    /* compiled from: WavHeaderReader.java */
    /* renamed from: e.j.a.a.m0.z.d$a */
    /* loaded from: classes.dex */
    public static final class C4473a {

        /* renamed from: a */
        public final int f14804a;

        /* renamed from: b */
        public final long f14805b;

        public C4473a(int i, long j) {
            this.f14804a = i;
            this.f14805b = j;
        }

        /* renamed from: a */
        public static C4473a m7790a(ExtractorInput hVar, ParsableByteArray vVar) throws IOException, InterruptedException {
            hVar.mo8295a(vVar.f16474a, 0, 8);
            vVar.m6115e(0);
            return new C4473a(vVar.m6110i(), vVar.m6105n());
        }
    }

    /* renamed from: a */
    public static WavHeader m7792a(ExtractorInput hVar) throws IOException, InterruptedException {
        Assertions.m6345a(hVar);
        ParsableByteArray vVar = new ParsableByteArray(16);
        if (C4473a.m7790a(hVar, vVar).f14804a != WavUtil.f13642a) {
            return null;
        }
        hVar.mo8295a(vVar.f16474a, 0, 4);
        vVar.m6115e(0);
        int i = vVar.m6110i();
        if (i != WavUtil.f13643b) {
            C4646o.m6185b("WavHeaderReader", "Unsupported RIFF format: " + i);
            return null;
        }
        C4473a a = C4473a.m7790a(hVar, vVar);
        while (a.f14804a != WavUtil.f13644c) {
            hVar.mo8297a((int) a.f14805b);
            a = C4473a.m7790a(hVar, vVar);
        }
        Assertions.m6341b(a.f14805b >= 16);
        hVar.mo8295a(vVar.f16474a, 0, 16);
        vVar.m6115e(0);
        int p = vVar.m6103p();
        int p2 = vVar.m6103p();
        int o = vVar.m6104o();
        int o2 = vVar.m6104o();
        int p3 = vVar.m6103p();
        int p4 = vVar.m6103p();
        int i2 = (p2 * p4) / 8;
        if (p3 == i2) {
            int a2 = WavUtil.m8525a(p, p4);
            if (a2 == 0) {
                C4646o.m6185b("WavHeaderReader", "Unsupported WAV format: " + p4 + " bit/sample, type " + p);
                return null;
            }
            hVar.mo8297a(((int) a.f14805b) - 16);
            return new WavHeader(p2, o, o2, p3, p4, a2);
        }
        throw new ParserException("Expected block alignment: " + i2 + "; got: " + p3);
    }

    /* renamed from: a */
    public static void m7791a(ExtractorInput hVar, WavHeader cVar) throws IOException, InterruptedException {
        Assertions.m6345a(hVar);
        Assertions.m6345a(cVar);
        hVar.mo8290c();
        ParsableByteArray vVar = new ParsableByteArray(8);
        C4473a a = C4473a.m7790a(hVar, vVar);
        while (a.f14804a != C4643i0.m6238b(CacheEntity.DATA)) {
            C4646o.m6182d("WavHeaderReader", "Ignoring unknown WAV chunk: " + a.f14804a);
            long j = a.f14805b + 8;
            if (a.f14804a == C4643i0.m6238b("RIFF")) {
                j = 12;
            }
            if (j <= 2147483647L) {
                hVar.mo8289c((int) j);
                a = C4473a.m7790a(hVar, vVar);
            } else {
                throw new ParserException("Chunk is too large (~2GB+) to skip; id: " + a.f14804a);
            }
        }
        hVar.mo8289c(8);
        cVar.m7803a(hVar.getPosition(), a.f14805b);
    }
}
