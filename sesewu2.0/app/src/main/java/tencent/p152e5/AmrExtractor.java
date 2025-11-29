package tencent.p152e5;

import java.io.EOFException;
import java.util.Arrays;
import tencent.p120d5.ConstantBitrateSeekMap;
import tencent.p120d5.Extractor;
import tencent.p120d5.ExtractorInput;
import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.PositionHolder;
import tencent.p120d5.SeekMap;
import tencent.p120d5.TrackOutput;
import tencent.p679v4.Format;
import tencent.p679v4.ParserException;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.e5.b */
/* loaded from: classes.dex */
public final class AmrExtractor implements Extractor {

    /* renamed from: p */
    public static final int[] f8240p;

    /* renamed from: s */
    public static final int f8243s;

    /* renamed from: a */
    public final byte[] f8244a;

    /* renamed from: b */
    public boolean f8245b;

    /* renamed from: c */
    public long f8246c;

    /* renamed from: d */
    public int f8247d;

    /* renamed from: e */
    public int f8248e;

    /* renamed from: f */
    public boolean f8249f;

    /* renamed from: g */
    public long f8250g;

    /* renamed from: h */
    public int f8251h;

    /* renamed from: i */
    public int f8252i;

    /* renamed from: j */
    public long f8253j;

    /* renamed from: k */
    public ExtractorOutput f8254k;

    /* renamed from: l */
    public TrackOutput f8255l;

    /* renamed from: m */
    public SeekMap f8256m;

    /* renamed from: n */
    public boolean f8257n;

    /* renamed from: o */
    public static final int[] f8239o = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* renamed from: q */
    public static final byte[] f8241q = C6958m0.m649D("#!AMR\n");

    /* renamed from: r */
    public static final byte[] f8242r = C6958m0.m649D("#!AMR-WB\n");

    static {
        C1708a aVar = C1708a.f8238a;
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        f8240p = iArr;
        f8243s = iArr[8];
    }

    public AmrExtractor() {
        this.f8244a = new byte[1];
        this.f8251h = -1;
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: a */
    public void mo6425a(long j, long j2) {
        this.f8246c = 0L;
        this.f8247d = 0;
        this.f8248e = 0;
        if (j != 0) {
            SeekMap rVar = this.f8256m;
            if (rVar instanceof ConstantBitrateSeekMap) {
                ConstantBitrateSeekMap cVar = (ConstantBitrateSeekMap) rVar;
                this.f8253j = ConstantBitrateSeekMap.m9235c(j, cVar.f7248b, cVar.f7251e);
                return;
            }
        }
        this.f8253j = 0L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0039, code lost:
        if ((!r0 && (r5 < 12 || r5 > 14)) != false) goto L24;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m8937b(tencent.p120d5.ExtractorInput r5) {
        /*
            r4 = this;
            r5.mo8339j()
            byte[] r0 = r4.f8244a
            r1 = 0
            r2 = 1
            r5.mo8335r(r0, r1, r2)
            byte[] r5 = r4.f8244a
            r5 = r5[r1]
            r0 = r5 & 131(0x83, float:1.84E-43)
            if (r0 > 0) goto L7a
            int r5 = r5 >> 3
            r0 = 15
            r5 = r5 & r0
            if (r5 < 0) goto L3c
            if (r5 > r0) goto L3c
            boolean r0 = r4.f8245b
            if (r0 == 0) goto L29
            r3 = 10
            if (r5 < r3) goto L27
            r3 = 13
            if (r5 <= r3) goto L29
        L27:
            r3 = r2
            goto L2a
        L29:
            r3 = r1
        L2a:
            if (r3 != 0) goto L3b
            if (r0 != 0) goto L38
            r0 = 12
            if (r5 < r0) goto L36
            r0 = 14
            if (r5 <= r0) goto L38
        L36:
            r0 = r2
            goto L39
        L38:
            r0 = r1
        L39:
            if (r0 == 0) goto L3c
        L3b:
            r1 = r2
        L3c:
            if (r1 != 0) goto L6c
            tencent.v4.k1 r0 = new tencent.v4.k1
            boolean r1 = r4.f8245b
            if (r1 == 0) goto L47
            java.lang.String r1 = "WB"
            goto L49
        L47:
            java.lang.String r1 = "NB"
        L49:
            int r2 = r1.length()
            int r2 = r2 + 35
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r2)
            java.lang.String r2 = "Illegal AMR "
            r3.append(r2)
            r3.append(r1)
            java.lang.String r1 = " frame type "
            r3.append(r1)
            r3.append(r5)
            java.lang.String r5 = r3.toString()
            r0.<init>(r5)
            throw r0
        L6c:
            boolean r0 = r4.f8245b
            if (r0 == 0) goto L75
            int[] r0 = tencent.p152e5.AmrExtractor.f8240p
            r5 = r0[r5]
            goto L79
        L75:
            int[] r0 = tencent.p152e5.AmrExtractor.f8239o
            r5 = r0[r5]
        L79:
            return r5
        L7a:
            tencent.v4.k1 r0 = new tencent.v4.k1
            r1 = 42
            java.lang.String r2 = "Invalid padding bits for frame header "
            java.lang.String r5 = tencent.p583s1.outline.m3609p(r1, r2, r5)
            r0.<init>(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p152e5.AmrExtractor.m8937b(tencent.d5.h):int");
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: c */
    public void mo6424c(ExtractorOutput iVar) {
        this.f8254k = iVar;
        this.f8255l = iVar.mo328q(0, 1);
        iVar.mo332g();
    }

    /* renamed from: d */
    public final boolean m8936d(ExtractorInput hVar) {
        byte[] bArr = f8241q;
        hVar.mo8339j();
        byte[] bArr2 = new byte[bArr.length];
        hVar.mo8335r(bArr2, 0, bArr.length);
        if (Arrays.equals(bArr2, bArr)) {
            this.f8245b = false;
            hVar.mo8338k(bArr.length);
            return true;
        }
        byte[] bArr3 = f8242r;
        hVar.mo8339j();
        byte[] bArr4 = new byte[bArr3.length];
        hVar.mo8335r(bArr4, 0, bArr3.length);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.f8245b = true;
        hVar.mo8338k(bArr3.length);
        return true;
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: e */
    public boolean mo6423e(ExtractorInput hVar) {
        return m8936d(hVar);
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: h */
    public int mo6422h(ExtractorInput hVar, PositionHolder qVar) {
        C5817h0.m2418v(this.f8255l);
        if (hVar.mo8333t() != 0 || m8936d(hVar)) {
            if (!this.f8257n) {
                this.f8257n = true;
                boolean z = this.f8245b;
                String str = z ? "audio/amr-wb" : "audio/3gpp";
                int i = z ? 16000 : 8000;
                TrackOutput tVar = this.f8255l;
                Format.C5784b bVar = new Format.C5784b();
                bVar.f22234k = str;
                bVar.f22235l = f8243s;
                bVar.f22247x = 1;
                bVar.f22248y = i;
                tVar.mo297d(bVar.m2579a());
            }
            int i2 = -1;
            if (this.f8248e == 0) {
                try {
                    int b = m8937b(hVar);
                    this.f8247d = b;
                    this.f8248e = b;
                    if (this.f8251h == -1) {
                        this.f8250g = hVar.mo8333t();
                        this.f8251h = this.f8247d;
                    }
                    if (this.f8251h == this.f8247d) {
                        this.f8252i++;
                    }
                } catch (EOFException unused) {
                }
            }
            int f = this.f8255l.m9211f(hVar, this.f8248e, true);
            if (f != -1) {
                int i3 = this.f8248e - f;
                this.f8248e = i3;
                i2 = 0;
                if (i3 <= 0) {
                    this.f8255l.mo298c(this.f8253j + this.f8246c, 1, this.f8247d, 0, null);
                    this.f8246c += 20000;
                }
            }
            hVar.mo8343b();
            if (!this.f8249f) {
                SeekMap.C1491b bVar2 = new SeekMap.C1491b(-9223372036854775807L, 0L);
                this.f8256m = bVar2;
                this.f8254k.mo333a(bVar2);
                this.f8249f = true;
            }
            return i2;
        }
        throw new ParserException("Could not find AMR header.");
    }

    @Override // tencent.p120d5.Extractor
    public void release() {
    }

    public AmrExtractor(int i) {
        this.f8244a = new byte[1];
        this.f8251h = -1;
    }
}
