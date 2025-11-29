package p067e.p170j.p171a.p172a.p179m0.p187y;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.ParserException;
import io.agora.rtc.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p067e.p170j.p171a.p172a.p179m0.BinarySearchSeeker;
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
import p067e.p170j.p171a.p172a.p219w0.TimestampAdjuster;

/* renamed from: e.j.a.a.m0.y.d0 */
/* loaded from: classes.dex */
public final class TsExtractor implements Extractor {

    /* renamed from: s */
    public static final long f14487s = C4643i0.m6238b("AC-3");

    /* renamed from: t */
    public static final long f14488t = C4643i0.m6238b("EAC3");

    /* renamed from: u */
    public static final long f14489u = C4643i0.m6238b("HEVC");

    /* renamed from: a */
    public final int f14490a;

    /* renamed from: b */
    public final List<TimestampAdjuster> f14491b;

    /* renamed from: c */
    public final ParsableByteArray f14492c;

    /* renamed from: d */
    public final SparseIntArray f14493d;

    /* renamed from: e */
    public final TsPayloadReader.AbstractC4462c f14494e;

    /* renamed from: f */
    public final SparseArray<TsPayloadReader> f14495f;

    /* renamed from: g */
    public final SparseBooleanArray f14496g;

    /* renamed from: h */
    public final SparseBooleanArray f14497h;

    /* renamed from: i */
    public final TsDurationReader f14498i;

    /* renamed from: j */
    public TsBinarySearchSeeker f14499j;

    /* renamed from: k */
    public ExtractorOutput f14500k;

    /* renamed from: l */
    public int f14501l;

    /* renamed from: m */
    public boolean f14502m;

    /* renamed from: n */
    public boolean f14503n;

    /* renamed from: o */
    public boolean f14504o;

    /* renamed from: p */
    public TsPayloadReader f14505p;

    /* renamed from: q */
    public int f14506q;

    /* renamed from: r */
    public int f14507r;

    /* compiled from: TsExtractor.java */
    /* renamed from: e.j.a.a.m0.y.d0$a */
    /* loaded from: classes.dex */
    public class C4458a implements SectionPayloadReader {

        /* renamed from: a */
        public final ParsableBitArray f14508a = new ParsableBitArray(new byte[4]);

        public C4458a() {
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.p187y.SectionPayloadReader
        /* renamed from: a */
        public void mo7813a(TimestampAdjuster f0Var, ExtractorOutput iVar, TsPayloadReader.C4463d dVar) {
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.p187y.SectionPayloadReader
        /* renamed from: a */
        public void mo7812a(ParsableByteArray vVar) {
            if (vVar.m6098u() == 0) {
                vVar.m6113f(7);
                int a = vVar.m6129a() / 4;
                for (int i = 0; i < a; i++) {
                    vVar.m6126a(this.f14508a, 4);
                    int a2 = this.f14508a.m6148a(16);
                    this.f14508a.m6138c(3);
                    if (a2 == 0) {
                        this.f14508a.m6138c(13);
                    } else {
                        int a3 = this.f14508a.m6148a(13);
                        TsExtractor.this.f14495f.put(a3, new SectionReader(new C4459b(a3)));
                        TsExtractor.m7952d(TsExtractor.this);
                    }
                }
                if (TsExtractor.this.f14490a != 2) {
                    TsExtractor.this.f14495f.remove(0);
                }
            }
        }
    }

    static {
        C4457d dVar = C4457d.f14486a;
    }

    public TsExtractor() {
        this(0);
    }

    /* renamed from: d */
    public static /* synthetic */ int m7952d(TsExtractor d0Var) {
        int i = d0Var.f14501l;
        d0Var.f14501l = i + 1;
        return i;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    public void release() {
    }

    public TsExtractor(int i) {
        this(1, i);
    }

    /* renamed from: f */
    public static /* synthetic */ Extractor[] m7949f() {
        return new Extractor[]{new TsExtractor()};
    }

    public TsExtractor(int i, int i2) {
        this(i, new TimestampAdjuster(0L), new DefaultTsPayloadReaderFactory(i2));
    }

    /* renamed from: b */
    public final boolean m7958b(ExtractorInput hVar) throws IOException, InterruptedException {
        ParsableByteArray vVar = this.f14492c;
        byte[] bArr = vVar.f16474a;
        if (9400 - vVar.m6120c() < 188) {
            int a = this.f14492c.m6129a();
            if (a > 0) {
                System.arraycopy(bArr, this.f14492c.m6120c(), bArr, 0, a);
            }
            this.f14492c.m6124a(bArr, a);
        }
        while (this.f14492c.m6129a() < 188) {
            int d = this.f14492c.m6118d();
            int read = hVar.read(bArr, d, 9400 - d);
            if (read == -1) {
                return false;
            }
            this.f14492c.m6117d(d + read);
        }
        return true;
    }

    public TsExtractor(int i, TimestampAdjuster f0Var, TsPayloadReader.AbstractC4462c cVar) {
        Assertions.m6345a(cVar);
        this.f14494e = cVar;
        this.f14490a = i;
        if (i == 1 || i == 2) {
            this.f14491b = Collections.singletonList(f0Var);
        } else {
            this.f14491b = new ArrayList();
            this.f14491b.add(f0Var);
        }
        this.f14492c = new ParsableByteArray(new byte[9400], 0);
        this.f14496g = new SparseBooleanArray();
        this.f14497h = new SparseBooleanArray();
        this.f14495f = new SparseArray<>();
        this.f14493d = new SparseIntArray();
        this.f14498i = new TsDurationReader();
        this.f14507r = -1;
        m7959b();
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public boolean mo7235a(ExtractorInput hVar) throws IOException, InterruptedException {
        boolean z;
        byte[] bArr = this.f14492c.f16474a;
        hVar.mo8295a(bArr, 0, 940);
        for (int i = 0; i < 188; i++) {
            int i2 = 0;
            while (true) {
                if (i2 >= 5) {
                    z = true;
                    break;
                } else if (bArr[(i2 * 188) + i] != 71) {
                    z = false;
                    break;
                } else {
                    i2++;
                }
            }
            if (z) {
                hVar.mo8289c(i);
                return true;
            }
        }
        return false;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public void mo7233a(ExtractorOutput iVar) {
        this.f14500k = iVar;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public void mo7236a(long j, long j2) {
        TsBinarySearchSeeker b0Var;
        Assertions.m6341b(this.f14490a != 2);
        int size = this.f14491b.size();
        for (int i = 0; i < size; i++) {
            TimestampAdjuster f0Var = this.f14491b.get(i);
            if ((f0Var.m6321c() == -9223372036854775807L) || !(f0Var.m6321c() == 0 || f0Var.m6325a() == j2)) {
                f0Var.m6319d();
                f0Var.m6320c(j2);
            }
        }
        if (!(j2 == 0 || (b0Var = this.f14499j) == null)) {
            b0Var.m8340b(j2);
        }
        this.f14492c.m6130C();
        this.f14493d.clear();
        for (int i2 = 0; i2 < this.f14495f.size(); i2++) {
            this.f14495f.valueAt(i2).mo7811a();
        }
        this.f14506q = 0;
    }

    /* renamed from: b */
    public final void m7959b() {
        this.f14496g.clear();
        this.f14495f.clear();
        SparseArray<TsPayloadReader> a = this.f14494e.mo7905a();
        int size = a.size();
        for (int i = 0; i < size; i++) {
            this.f14495f.put(a.keyAt(i), a.valueAt(i));
        }
        this.f14495f.put(0, new SectionReader(new C4458a()));
        this.f14505p = null;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public int mo7234a(ExtractorInput hVar, PositionHolder nVar) throws IOException, InterruptedException {
        long a = hVar.mo8298a();
        TsPayloadReader e0Var = null;
        if (this.f14502m) {
            if (((a == -1 || this.f14490a == 2) ? false : true) && !this.f14498i.m7968c()) {
                return this.f14498i.m7973a(hVar, nVar, this.f14507r);
            }
            m7964a(a);
            if (this.f14504o) {
                this.f14504o = false;
                mo7236a(0L, 0L);
                if (hVar.getPosition() != 0) {
                    nVar.f13873a = 0L;
                    return 1;
                }
            }
            TsBinarySearchSeeker b0Var = this.f14499j;
            if (b0Var != null && b0Var.m8341b()) {
                return this.f14499j.m8343a(hVar, nVar, (BinarySearchSeeker.C4404c) null);
            }
        }
        if (!m7958b(hVar)) {
            return -1;
        }
        int a2 = m7966a();
        int d = this.f14492c.m6118d();
        if (a2 > d) {
            return 0;
        }
        int i = this.f14492c.m6110i();
        if ((8388608 & i) != 0) {
            this.f14492c.m6115e(a2);
            return 0;
        }
        int i2 = ((4194304 & i) != 0 ? 1 : 0) | 0;
        int i3 = (2096896 & i) >> 8;
        boolean z = (i & 32) != 0;
        if ((i & 16) != 0) {
            e0Var = this.f14495f.get(i3);
        }
        if (e0Var == null) {
            this.f14492c.m6115e(a2);
            return 0;
        }
        if (this.f14490a != 2) {
            int i4 = i & 15;
            int i5 = this.f14493d.get(i3, i4 - 1);
            this.f14493d.put(i3, i4);
            if (i5 == i4) {
                this.f14492c.m6115e(a2);
                return 0;
            } else if (i4 != ((i5 + 1) & 15)) {
                e0Var.mo7811a();
            }
        }
        if (z) {
            int u = this.f14492c.m6098u();
            i2 |= (this.f14492c.m6098u() & 64) != 0 ? 2 : 0;
            this.f14492c.m6113f(u - 1);
        }
        boolean z2 = this.f14502m;
        if (m7965a(i3)) {
            this.f14492c.m6117d(a2);
            e0Var.mo7809a(this.f14492c, i2);
            this.f14492c.m6117d(d);
        }
        if (this.f14490a != 2 && !z2 && this.f14502m && a != -1) {
            this.f14504o = true;
        }
        this.f14492c.m6115e(a2);
        return 0;
    }

    /* compiled from: TsExtractor.java */
    /* renamed from: e.j.a.a.m0.y.d0$b */
    /* loaded from: classes.dex */
    public class C4459b implements SectionPayloadReader {

        /* renamed from: a */
        public final ParsableBitArray f14510a = new ParsableBitArray(new byte[5]);

        /* renamed from: b */
        public final SparseArray<TsPayloadReader> f14511b = new SparseArray<>();

        /* renamed from: c */
        public final SparseIntArray f14512c = new SparseIntArray();

        /* renamed from: d */
        public final int f14513d;

        public C4459b(int i) {
            this.f14513d = i;
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.p187y.SectionPayloadReader
        /* renamed from: a */
        public void mo7813a(TimestampAdjuster f0Var, ExtractorOutput iVar, TsPayloadReader.C4463d dVar) {
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.p187y.SectionPayloadReader
        /* renamed from: a */
        public void mo7812a(ParsableByteArray vVar) {
            TimestampAdjuster f0Var;
            if (vVar.m6098u() == 2) {
                int i = 0;
                if (TsExtractor.this.f14490a == 1 || TsExtractor.this.f14490a == 2 || TsExtractor.this.f14501l == 1) {
                    f0Var = (TimestampAdjuster) TsExtractor.this.f14491b.get(0);
                } else {
                    f0Var = new TimestampAdjuster(((TimestampAdjuster) TsExtractor.this.f14491b.get(0)).m6325a());
                    TsExtractor.this.f14491b.add(f0Var);
                }
                vVar.m6113f(2);
                int A = vVar.m6132A();
                int i2 = 3;
                vVar.m6113f(3);
                vVar.m6126a(this.f14510a, 2);
                this.f14510a.m6138c(3);
                int i3 = 13;
                TsExtractor.this.f14507r = this.f14510a.m6148a(13);
                vVar.m6126a(this.f14510a, 2);
                int i4 = 4;
                this.f14510a.m6138c(4);
                vVar.m6113f(this.f14510a.m6148a(12));
                if (TsExtractor.this.f14490a == 2 && TsExtractor.this.f14505p == null) {
                    TsPayloadReader.C4461b bVar = new TsPayloadReader.C4461b(21, null, null, C4643i0.f16428f);
                    TsExtractor d0Var = TsExtractor.this;
                    d0Var.f14505p = d0Var.f14494e.mo7903a(21, bVar);
                    TsExtractor.this.f14505p.mo7810a(f0Var, TsExtractor.this.f14500k, new TsPayloadReader.C4463d(A, 21, 8192));
                }
                this.f14511b.clear();
                this.f14512c.clear();
                int a = vVar.m6129a();
                while (a > 0) {
                    vVar.m6126a(this.f14510a, 5);
                    int a2 = this.f14510a.m6148a(8);
                    this.f14510a.m6138c(i2);
                    int a3 = this.f14510a.m6148a(i3);
                    this.f14510a.m6138c(i4);
                    int a4 = this.f14510a.m6148a(12);
                    TsPayloadReader.C4461b a5 = m7942a(vVar, a4);
                    if (a2 == 6) {
                        a2 = a5.f14522a;
                    }
                    a -= a4 + 5;
                    int i5 = TsExtractor.this.f14490a == 2 ? a2 : a3;
                    if (!TsExtractor.this.f14496g.get(i5)) {
                        TsPayloadReader a6 = (TsExtractor.this.f14490a == 2 && a2 == 21) ? TsExtractor.this.f14505p : TsExtractor.this.f14494e.mo7903a(a2, a5);
                        if (TsExtractor.this.f14490a != 2 || a3 < this.f14512c.get(i5, 8192)) {
                            this.f14512c.put(i5, a3);
                            this.f14511b.put(i5, a6);
                        }
                    }
                    i2 = 3;
                    i4 = 4;
                    i3 = 13;
                }
                int size = this.f14512c.size();
                for (int i6 = 0; i6 < size; i6++) {
                    int keyAt = this.f14512c.keyAt(i6);
                    int valueAt = this.f14512c.valueAt(i6);
                    TsExtractor.this.f14496g.put(keyAt, true);
                    TsExtractor.this.f14497h.put(valueAt, true);
                    TsPayloadReader valueAt2 = this.f14511b.valueAt(i6);
                    if (valueAt2 != null) {
                        if (valueAt2 != TsExtractor.this.f14505p) {
                            valueAt2.mo7810a(f0Var, TsExtractor.this.f14500k, new TsPayloadReader.C4463d(A, keyAt, 8192));
                        }
                        TsExtractor.this.f14495f.put(valueAt, valueAt2);
                    }
                }
                if (TsExtractor.this.f14490a != 2) {
                    TsExtractor.this.f14495f.remove(this.f14513d);
                    TsExtractor d0Var2 = TsExtractor.this;
                    if (d0Var2.f14490a != 1) {
                        i = TsExtractor.this.f14501l - 1;
                    }
                    d0Var2.f14501l = i;
                    if (TsExtractor.this.f14501l == 0) {
                        TsExtractor.this.f14500k.mo7100a();
                        TsExtractor.this.f14502m = true;
                    }
                } else if (!TsExtractor.this.f14502m) {
                    TsExtractor.this.f14500k.mo7100a();
                    TsExtractor.this.f14501l = 0;
                    TsExtractor.this.f14502m = true;
                }
            }
        }

        /* renamed from: a */
        public final TsPayloadReader.C4461b m7942a(ParsableByteArray vVar, int i) {
            int c = vVar.m6120c();
            int i2 = i + c;
            String str = null;
            int i3 = -1;
            ArrayList arrayList = null;
            while (vVar.m6120c() < i2) {
                int u = vVar.m6098u();
                int c2 = vVar.m6120c() + vVar.m6098u();
                if (u == 5) {
                    long w = vVar.m6096w();
                    if (w != TsExtractor.f14487s) {
                        if (w != TsExtractor.f14488t) {
                            if (w == TsExtractor.f14489u) {
                                i3 = 36;
                            }
                            vVar.m6113f(c2 - vVar.m6120c());
                        }
                        i3 = 135;
                        vVar.m6113f(c2 - vVar.m6120c());
                    }
                    i3 = Constants.ERR_WATERMARK_READ;
                    vVar.m6113f(c2 - vVar.m6120c());
                } else {
                    if (u != 106) {
                        if (u != 122) {
                            if (u == 123) {
                                i3 = 138;
                            } else if (u == 10) {
                                str = vVar.m6121b(3).trim();
                            } else if (u == 89) {
                                ArrayList arrayList2 = new ArrayList();
                                while (vVar.m6120c() < c2) {
                                    String trim = vVar.m6121b(3).trim();
                                    int u2 = vVar.m6098u();
                                    byte[] bArr = new byte[4];
                                    vVar.m6123a(bArr, 0, 4);
                                    arrayList2.add(new TsPayloadReader.C4460a(trim, u2, bArr));
                                }
                                arrayList = arrayList2;
                                i3 = 89;
                            }
                            vVar.m6113f(c2 - vVar.m6120c());
                        }
                        i3 = 135;
                        vVar.m6113f(c2 - vVar.m6120c());
                    }
                    i3 = Constants.ERR_WATERMARK_READ;
                    vVar.m6113f(c2 - vVar.m6120c());
                }
            }
            vVar.m6115e(i2);
            return new TsPayloadReader.C4461b(i3, str, arrayList, Arrays.copyOfRange(vVar.f16474a, c, i2));
        }
    }

    /* renamed from: a */
    public final void m7964a(long j) {
        if (!this.f14503n) {
            this.f14503n = true;
            if (this.f14498i.m7975a() != -9223372036854775807L) {
                this.f14499j = new TsBinarySearchSeeker(this.f14498i.m7971b(), this.f14498i.m7975a(), j, this.f14507r);
                this.f14500k.mo7091a(this.f14499j.m8347a());
                return;
            }
            this.f14500k.mo7091a(new SeekMap.C4410b(this.f14498i.m7975a()));
        }
    }

    /* renamed from: a */
    public final int m7966a() throws ParserException {
        int c = this.f14492c.m6120c();
        int d = this.f14492c.m6118d();
        int a = TsUtil.m7931a(this.f14492c.f16474a, c, d);
        this.f14492c.m6115e(a);
        int i = a + 188;
        if (i > d) {
            this.f14506q += a - c;
            if (this.f14490a == 2 && this.f14506q > 376) {
                throw new ParserException("Cannot find sync byte. Most likely not a Transport Stream.");
            }
        } else {
            this.f14506q = 0;
        }
        return i;
    }

    /* renamed from: a */
    public final boolean m7965a(int i) {
        return this.f14490a == 2 || this.f14502m || !this.f14497h.get(i, false);
    }
}
