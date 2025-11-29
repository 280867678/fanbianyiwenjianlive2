package p067e.p170j.p171a.p172a.p179m0.p187y;

import java.io.IOException;
import p067e.p170j.p171a.p172a.p179m0.Extractor;
import p067e.p170j.p171a.p172a.p179m0.ExtractorInput;
import p067e.p170j.p171a.p172a.p179m0.ExtractorOutput;
import p067e.p170j.p171a.p172a.p179m0.PositionHolder;
import p067e.p170j.p171a.p172a.p179m0.SeekMap;
import p067e.p170j.p171a.p172a.p179m0.p187y.TsPayloadReader;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.y.e */
/* loaded from: classes.dex */
public final class Ac3Extractor implements Extractor {

    /* renamed from: e */
    public static final int f14515e = C4643i0.m6238b("ID3");

    /* renamed from: a */
    public final long f14516a;

    /* renamed from: b */
    public final Ac3Reader f14517b;

    /* renamed from: c */
    public final ParsableByteArray f14518c;

    /* renamed from: d */
    public boolean f14519d;

    static {
        C4453a aVar = C4453a.f14469a;
    }

    public Ac3Extractor() {
        this(0L);
    }

    /* renamed from: a */
    public static /* synthetic */ Extractor[] m7941a() {
        return new Extractor[]{new Ac3Extractor()};
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    public void release() {
    }

    public Ac3Extractor(long j) {
        this.f14516a = j;
        this.f14517b = new Ac3Reader();
        this.f14518c = new ParsableByteArray(2786);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003b, code lost:
        if ((r4 - r3) < 8192) goto L_0x003e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003d, code lost:
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0032, code lost:
        r8.mo8290c();
        r4 = r4 + 1;
     */
    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo7235a(p067e.p170j.p171a.p172a.p179m0.ExtractorInput r8) throws java.io.IOException, java.lang.InterruptedException {
        /*
            r7 = this;
            e.j.a.a.w0.v r0 = new e.j.a.a.w0.v
            r1 = 10
            r0.<init>(r1)
            r2 = 0
            r3 = 0
        L_0x0009:
            byte[] r4 = r0.f16474a
            r8.mo8295a(r4, r2, r1)
            r0.m6115e(r2)
            int r4 = r0.m6095x()
            int r5 = p067e.p170j.p171a.p172a.p179m0.p187y.Ac3Extractor.f14515e
            if (r4 == r5) goto L_0x0058
            r8.mo8290c()
            r8.mo8297a(r3)
            r4 = r3
        L_0x0020:
            r1 = 0
        L_0x0021:
            byte[] r5 = r0.f16474a
            r6 = 6
            r8.mo8295a(r5, r2, r6)
            r0.m6115e(r2)
            int r5 = r0.m6132A()
            r6 = 2935(0xb77, float:4.113E-42)
            if (r5 == r6) goto L_0x0042
            r8.mo8290c()
            int r4 = r4 + 1
            int r1 = r4 - r3
            r5 = 8192(0x2000, float:1.14794E-41)
            if (r1 < r5) goto L_0x003e
            return r2
        L_0x003e:
            r8.mo8297a(r4)
            goto L_0x0020
        L_0x0042:
            r5 = 1
            int r1 = r1 + r5
            r6 = 4
            if (r1 < r6) goto L_0x0048
            return r5
        L_0x0048:
            byte[] r5 = r0.f16474a
            int r5 = p067e.p170j.p171a.p172a.p174i0.Ac3Util.m8680a(r5)
            r6 = -1
            if (r5 != r6) goto L_0x0052
            return r2
        L_0x0052:
            int r5 = r5 + (-6)
            r8.mo8297a(r5)
            goto L_0x0021
        L_0x0058:
            r4 = 3
            r0.m6113f(r4)
            int r4 = r0.m6099t()
            int r5 = r4 + 10
            int r3 = r3 + r5
            r8.mo8297a(r4)
            goto L_0x0009
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p170j.p171a.p172a.p179m0.p187y.Ac3Extractor.mo7235a(e.j.a.a.m0.h):boolean");
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public void mo7233a(ExtractorOutput iVar) {
        this.f14517b.mo7853a(iVar, new TsPayloadReader.C4463d(0, 1));
        iVar.mo7100a();
        iVar.mo7091a(new SeekMap.C4410b(-9223372036854775807L));
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public void mo7236a(long j, long j2) {
        this.f14519d = false;
        this.f14517b.mo7855a();
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public int mo7234a(ExtractorInput hVar, PositionHolder nVar) throws IOException, InterruptedException {
        int read = hVar.read(this.f14518c.f16474a, 0, 2786);
        if (read == -1) {
            return -1;
        }
        this.f14518c.m6115e(0);
        this.f14518c.m6117d(read);
        if (!this.f14519d) {
            this.f14517b.mo7854a(this.f14516a, 4);
            this.f14519d = true;
        }
        this.f14517b.mo7852a(this.f14518c);
        return 0;
    }
}
