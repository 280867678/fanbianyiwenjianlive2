package p067e.p170j.p171a.p172a.p179m0.p187y;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import java.io.IOException;
import p067e.p170j.p171a.p172a.p179m0.ConstantBitrateSeekMap;
import p067e.p170j.p171a.p172a.p179m0.Extractor;
import p067e.p170j.p171a.p172a.p179m0.ExtractorInput;
import p067e.p170j.p171a.p172a.p179m0.ExtractorOutput;
import p067e.p170j.p171a.p172a.p179m0.PositionHolder;
import p067e.p170j.p171a.p172a.p179m0.SeekMap;
import p067e.p170j.p171a.p172a.p179m0.p187y.TsPayloadReader;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.ParsableBitArray;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.y.g */
/* loaded from: classes.dex */
public final class AdtsExtractor implements Extractor {

    /* renamed from: n */
    public static final int f14543n = C4643i0.m6238b("ID3");

    /* renamed from: a */
    public final int f14544a;

    /* renamed from: b */
    public final AdtsReader f14545b;

    /* renamed from: c */
    public final ParsableByteArray f14546c;

    /* renamed from: d */
    public final ParsableByteArray f14547d;

    /* renamed from: e */
    public final ParsableBitArray f14548e;

    /* renamed from: f */
    public final long f14549f;
    @Nullable

    /* renamed from: g */
    public ExtractorOutput f14550g;

    /* renamed from: h */
    public long f14551h;

    /* renamed from: i */
    public long f14552i;

    /* renamed from: j */
    public int f14553j;

    /* renamed from: k */
    public boolean f14554k;

    /* renamed from: l */
    public boolean f14555l;

    /* renamed from: m */
    public boolean f14556m;

    static {
        C4454b bVar = C4454b.f14473a;
    }

    public AdtsExtractor() {
        this(0L);
    }

    /* renamed from: a */
    public static /* synthetic */ Extractor[] m7930a() {
        return new Extractor[]{new AdtsExtractor()};
    }

    /* renamed from: b */
    public final void m7926b(ExtractorInput hVar) throws IOException, InterruptedException {
        if (!this.f14554k) {
            this.f14553j = -1;
            hVar.mo8290c();
            long j = 0;
            if (hVar.getPosition() == 0) {
                m7925c(hVar);
            }
            int i = 0;
            while (true) {
                if (!hVar.mo8291b(this.f14547d.f16474a, 0, 2, true)) {
                    break;
                }
                this.f14547d.m6115e(0);
                if (!AdtsReader.m7921a(this.f14547d.m6132A())) {
                    i = 0;
                    break;
                } else if (!hVar.mo8291b(this.f14547d.f16474a, 0, 4, true)) {
                    break;
                } else {
                    this.f14548e.m6141b(14);
                    int a = this.f14548e.m6148a(13);
                    if (a > 6) {
                        j += a;
                        i++;
                        if (i != 1000) {
                            if (!hVar.mo8296a(a - 6, true)) {
                                break;
                            }
                        } else {
                            break;
                        }
                    } else {
                        this.f14554k = true;
                        throw new ParserException("Malformed ADTS stream");
                    }
                }
            }
            hVar.mo8290c();
            if (i > 0) {
                this.f14553j = (int) (j / i);
            } else {
                this.f14553j = -1;
            }
            this.f14554k = true;
        }
    }

    /* renamed from: c */
    public final int m7925c(ExtractorInput hVar) throws IOException, InterruptedException {
        int i = 0;
        while (true) {
            hVar.mo8295a(this.f14547d.f16474a, 0, 10);
            this.f14547d.m6115e(0);
            if (this.f14547d.m6095x() != f14543n) {
                break;
            }
            this.f14547d.m6113f(3);
            int t = this.f14547d.m6099t();
            i += t + 10;
            hVar.mo8297a(t);
        }
        hVar.mo8290c();
        hVar.mo8297a(i);
        if (this.f14552i == -1) {
            this.f14552i = i;
        }
        return i;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    public void release() {
    }

    public AdtsExtractor(long j) {
        this(j, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0021, code lost:
        r9.mo8290c();
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x002a, code lost:
        if ((r3 - r0) < 8192) goto L_0x002d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002c, code lost:
        return false;
     */
    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo7235a(p067e.p170j.p171a.p172a.p179m0.ExtractorInput r9) throws java.io.IOException, java.lang.InterruptedException {
        /*
            r8 = this;
            int r0 = r8.m7925c(r9)
            r1 = 0
            r3 = r0
        L_0x0006:
            r2 = 0
            r4 = 0
        L_0x0008:
            e.j.a.a.w0.v r5 = r8.f14547d
            byte[] r5 = r5.f16474a
            r6 = 2
            r9.mo8295a(r5, r1, r6)
            e.j.a.a.w0.v r5 = r8.f14547d
            r5.m6115e(r1)
            e.j.a.a.w0.v r5 = r8.f14547d
            int r5 = r5.m6132A()
            boolean r5 = p067e.p170j.p171a.p172a.p179m0.p187y.AdtsReader.m7921a(r5)
            if (r5 != 0) goto L_0x0031
            r9.mo8290c()
            int r3 = r3 + 1
            int r2 = r3 - r0
            r4 = 8192(0x2000, float:1.14794E-41)
            if (r2 < r4) goto L_0x002d
            return r1
        L_0x002d:
            r9.mo8297a(r3)
            goto L_0x0006
        L_0x0031:
            r5 = 1
            int r2 = r2 + r5
            r6 = 4
            if (r2 < r6) goto L_0x003b
            r7 = 188(0xbc, float:2.63E-43)
            if (r4 <= r7) goto L_0x003b
            return r5
        L_0x003b:
            e.j.a.a.w0.v r5 = r8.f14547d
            byte[] r5 = r5.f16474a
            r9.mo8295a(r5, r1, r6)
            e.j.a.a.w0.u r5 = r8.f14548e
            r6 = 14
            r5.m6141b(r6)
            e.j.a.a.w0.u r5 = r8.f14548e
            r6 = 13
            int r5 = r5.m6148a(r6)
            r6 = 6
            if (r5 > r6) goto L_0x0055
            return r1
        L_0x0055:
            int r6 = r5 + (-6)
            r9.mo8297a(r6)
            int r4 = r4 + r5
            goto L_0x0008
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p170j.p171a.p172a.p179m0.p187y.AdtsExtractor.mo7235a(e.j.a.a.m0.h):boolean");
    }

    public AdtsExtractor(long j, int i) {
        this.f14549f = j;
        this.f14551h = j;
        this.f14544a = i;
        this.f14545b = new AdtsReader(true);
        this.f14546c = new ParsableByteArray(2048);
        this.f14553j = -1;
        this.f14552i = -1L;
        this.f14547d = new ParsableByteArray(10);
        this.f14548e = new ParsableBitArray(this.f14547d.f16474a);
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public void mo7233a(ExtractorOutput iVar) {
        this.f14550g = iVar;
        this.f14545b.mo7853a(iVar, new TsPayloadReader.C4463d(0, 1));
        iVar.mo7100a();
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public void mo7236a(long j, long j2) {
        this.f14555l = false;
        this.f14545b.mo7855a();
        this.f14551h = this.f14549f + j2;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public int mo7234a(ExtractorInput hVar, PositionHolder nVar) throws IOException, InterruptedException {
        long a = hVar.mo8298a();
        boolean z = ((this.f14544a & 1) == 0 || a == -1) ? false : true;
        if (z) {
            m7926b(hVar);
        }
        int read = hVar.read(this.f14546c.f16474a, 0, 2048);
        boolean z2 = read == -1;
        m7927a(a, z, z2);
        if (z2) {
            return -1;
        }
        this.f14546c.m6115e(0);
        this.f14546c.m6117d(read);
        if (!this.f14555l) {
            this.f14545b.mo7854a(this.f14551h, 4);
            this.f14555l = true;
        }
        this.f14545b.mo7852a(this.f14546c);
        return 0;
    }

    /* renamed from: a */
    public final void m7927a(long j, boolean z, boolean z2) {
        if (!this.f14556m) {
            boolean z3 = z && this.f14553j > 0;
            if (!z3 || this.f14545b.m7915c() != -9223372036854775807L || z2) {
                ExtractorOutput iVar = this.f14550g;
                Assertions.m6345a(iVar);
                ExtractorOutput iVar2 = iVar;
                if (!z3 || this.f14545b.m7915c() == -9223372036854775807L) {
                    iVar2.mo7091a(new SeekMap.C4410b(-9223372036854775807L));
                } else {
                    iVar2.mo7091a(m7928a(j));
                }
                this.f14556m = true;
            }
        }
    }

    /* renamed from: a */
    public final SeekMap m7928a(long j) {
        return new ConstantBitrateSeekMap(j, this.f14552i, m7929a(this.f14553j, this.f14545b.m7915c()), this.f14553j);
    }

    /* renamed from: a */
    public static int m7929a(int i, long j) {
        return (int) (((i * 8) * 1000000) / j);
    }
}
