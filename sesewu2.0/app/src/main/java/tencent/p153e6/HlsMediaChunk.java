package tencent.p153e6;

import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import tencent.p056b5.DrmInitData;
import tencent.p057b6.MediaChunk;
import tencent.p092c9.AbstractIndexedListIterator;
import tencent.p092c9.ImmutableList;
import tencent.p092c9.RegularImmutableList;
import tencent.p120d5.DefaultExtractorInput;
import tencent.p120d5.Extractor;
import tencent.p153e6.HlsSampleStreamWrapper;
import tencent.p308j5.Mp3Extractor;
import tencent.p339k5.FragmentedMp4Extractor;
import tencent.p432n5.Ac3Extractor;
import tencent.p432n5.Ac4Extractor;
import tencent.p432n5.AdtsExtractor;
import tencent.p432n5.DefaultTsPayloadReaderFactory;
import tencent.p432n5.TsExtractor;
import tencent.p525q5.Metadata;
import tencent.p679v4.Format;
import tencent.p680v5.Id3Decoder;
import tencent.p680v5.PrivFrame;
import tencent.p681v6.C5817h0;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p712w6.AbstractC6127k;
import tencent.p712w6.DataSpec;
import tencent.p774y6.C6958m0;
import tencent.p774y6.MimeTypes;
import tencent.p774y6.ParsableByteArray;
import tencent.p774y6.TimestampAdjuster;

/* renamed from: tencent.e6.m */
/* loaded from: classes.dex */
public final class HlsMediaChunk extends MediaChunk {

    /* renamed from: L */
    public static final AtomicInteger f8302L = new AtomicInteger();

    /* renamed from: A */
    public final boolean f8303A;

    /* renamed from: B */
    public final boolean f8304B;

    /* renamed from: C */
    public HlsMediaChunkExtractor f8305C;

    /* renamed from: D */
    public HlsSampleStreamWrapper f8306D;

    /* renamed from: E */
    public int f8307E;

    /* renamed from: F */
    public boolean f8308F;

    /* renamed from: G */
    public volatile boolean f8309G;

    /* renamed from: H */
    public boolean f8310H;

    /* renamed from: I */
    public ImmutableList<Integer> f8311I;

    /* renamed from: J */
    public boolean f8312J;

    /* renamed from: K */
    public boolean f8313K;

    /* renamed from: k */
    public final int f8314k;

    /* renamed from: l */
    public final int f8315l;

    /* renamed from: m */
    public final Uri f8316m;

    /* renamed from: n */
    public final boolean f8317n;

    /* renamed from: o */
    public final int f8318o;

    /* renamed from: p */
    public final AbstractC6127k f8319p;

    /* renamed from: q */
    public final DataSpec f8320q;

    /* renamed from: r */
    public final HlsMediaChunkExtractor f8321r;

    /* renamed from: s */
    public final boolean f8322s;

    /* renamed from: t */
    public final boolean f8323t;

    /* renamed from: u */
    public final TimestampAdjuster f8324u;

    /* renamed from: v */
    public final HlsExtractorFactory f8325v;

    /* renamed from: w */
    public final List<Format> f8326w;

    /* renamed from: x */
    public final DrmInitData f8327x;

    /* renamed from: y */
    public final Id3Decoder f8328y;

    /* renamed from: z */
    public final ParsableByteArray f8329z;

    public HlsMediaChunk(HlsExtractorFactory kVar, AbstractC6127k kVar2, DataSpec mVar, Format y0Var, boolean z, AbstractC6127k kVar3, DataSpec mVar2, boolean z2, Uri uri, List<Format> list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, TimestampAdjuster l0Var, DrmInitData uVar, HlsMediaChunkExtractor nVar, Id3Decoder hVar, ParsableByteArray b0Var, boolean z6) {
        super(kVar2, mVar, y0Var, i, obj, j, j2, j3);
        this.f8303A = z;
        this.f8318o = i2;
        this.f8313K = z3;
        this.f8315l = i3;
        this.f8320q = mVar2;
        this.f8319p = kVar3;
        this.f8308F = mVar2 != null;
        this.f8304B = z2;
        this.f8316m = uri;
        this.f8322s = z5;
        this.f8324u = l0Var;
        this.f8323t = z4;
        this.f8325v = kVar;
        this.f8326w = list;
        this.f8327x = uVar;
        this.f8321r = nVar;
        this.f8328y = hVar;
        this.f8329z = b0Var;
        this.f8317n = z6;
        AbstractIndexedListIterator<Object> aVar = ImmutableList.f6743b;
        this.f8311I = RegularImmutableList.f6711e;
        this.f8314k = f8302L.getAndIncrement();
    }

    /* renamed from: f */
    public static byte[] m8927f(String str) {
        if (AnimatorSetCompat.m2309w0(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    @Override // tencent.p712w6.Loader.AbstractC6146e
    /* renamed from: a */
    public void mo321a() {
        HlsMediaChunkExtractor nVar;
        Objects.requireNonNull(this.f8306D);
        if (this.f8305C == null && (nVar = this.f8321r) != null) {
            Extractor gVar = ((BundledHlsMediaChunkExtractor) nVar).f8266a;
            if ((gVar instanceof TsExtractor) || (gVar instanceof FragmentedMp4Extractor)) {
                this.f8305C = nVar;
                this.f8308F = false;
            }
        }
        if (this.f8308F) {
            Objects.requireNonNull(this.f8319p);
            Objects.requireNonNull(this.f8320q);
            m8928e(this.f8319p, this.f8320q, this.f8304B);
            this.f8307E = 0;
            this.f8308F = false;
        }
        if (!this.f8309G) {
            if (!this.f8323t) {
                try {
                    TimestampAdjuster l0Var = this.f8324u;
                    boolean z = this.f8322s;
                    long j = this.f5890g;
                    synchronized (l0Var) {
                        if (z && !l0Var.f26337a) {
                            l0Var.f26338b = j;
                            l0Var.f26337a = true;
                        }
                        if (!z || j != l0Var.f26338b) {
                            while (l0Var.f26340d == -9223372036854775807L) {
                                l0Var.wait();
                            }
                        }
                    }
                    m8928e(this.f5892i, this.f5885b, this.f8303A);
                } catch (InterruptedException unused) {
                    throw new InterruptedIOException();
                }
            }
            this.f8310H = !this.f8309G;
        }
    }

    @Override // tencent.p712w6.Loader.AbstractC6146e
    /* renamed from: b */
    public void mo320b() {
        this.f8309G = true;
    }

    @Override // tencent.p057b6.MediaChunk
    /* renamed from: d */
    public boolean mo8929d() {
        return this.f8310H;
    }

    @RequiresNonNull({"output"})
    /* renamed from: e */
    public final void m8928e(AbstractC6127k kVar, DataSpec mVar, boolean z) {
        DataSpec mVar2;
        boolean z2;
        long j;
        long j2;
        boolean z3;
        if (z) {
            z2 = this.f8307E != 0;
            mVar2 = mVar;
        } else {
            mVar2 = mVar.m1881d(this.f8307E);
            z2 = false;
        }
        try {
            DefaultExtractorInput h = m8925h(kVar, mVar2);
            if (z2) {
                h.mo8338k(this.f8307E);
            }
            do {
                try {
                    if (this.f8309G) {
                        break;
                    } else if (((BundledHlsMediaChunkExtractor) this.f8305C).f8266a.mo6422h(h, BundledHlsMediaChunkExtractor.f8265d) == 0) {
                        z3 = true;
                        continue;
                    } else {
                        z3 = false;
                        continue;
                    }
                } catch (EOFException e) {
                    if ((this.f5887d.f22198e & 16384) != 0) {
                        ((BundledHlsMediaChunkExtractor) this.f8305C).f8266a.mo6425a(0L, 0L);
                        j = h.f7256d;
                        j2 = mVar.f23479f;
                    } else {
                        throw e;
                    }
                }
            } while (z3);
            j = h.f7256d;
            j2 = mVar.f23479f;
            this.f8307E = (int) (j - j2);
            try {
                kVar.close();
            } catch (IOException unused) {
            }
        } catch (Throwable th) {
            if (kVar != null) {
                try {
                    kVar.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
    }

    /* renamed from: g */
    public int m8926g(int i) {
        C5817h0.m2426r(!this.f8317n);
        if (i >= this.f8311I.size()) {
            return 0;
        }
        return this.f8311I.get(i).intValue();
    }

    /* JADX WARN: Finally extract failed */
    @EnsuresNonNull({"extractor"})
    @RequiresNonNull({"output"})
    /* renamed from: h */
    public final DefaultExtractorInput m8925h(AbstractC6127k kVar, DataSpec mVar) {
        int i;
        long j;
        long j2;
        BundledHlsMediaChunkExtractor eVar;
        long j3;
        BundledHlsMediaChunkExtractor eVar2;
        ArrayList arrayList;
        Extractor gVar;
        boolean z;
        boolean z2;
        List<Format> list;
        int i2;
        Extractor gVar2;
        DefaultExtractorInput dVar = new DefaultExtractorInput(kVar, mVar.f23479f, kVar.mo226a(mVar));
        int i3 = 1;
        if (this.f8305C == null) {
            dVar.mo8339j();
            try {
                this.f8329z.m736A(10);
                dVar.mo8335r(this.f8329z.f26283a, 0, 10);
                if (this.f8329z.m709v() == 4801587) {
                    this.f8329z.m731F(3);
                    int s = this.f8329z.m712s();
                    int i4 = s + 10;
                    ParsableByteArray b0Var = this.f8329z;
                    byte[] bArr = b0Var.f26283a;
                    if (i4 > bArr.length) {
                        b0Var.m736A(i4);
                        System.arraycopy(bArr, 0, this.f8329z.f26283a, 0, 10);
                    }
                    dVar.mo8335r(this.f8329z.f26283a, 10, s);
                    Metadata d = this.f8328y.m2555d(this.f8329z.f26283a, s);
                    if (d != null) {
                        int length = d.f17734a.length;
                        for (int i5 = 0; i5 < length; i5++) {
                            Metadata.AbstractC4477b bVar = d.f17734a[i5];
                            if (bVar instanceof PrivFrame) {
                                PrivFrame lVar = (PrivFrame) bVar;
                                if ("com.apple.streaming.transportStreamTimestamp".equals(lVar.f22328b)) {
                                    System.arraycopy(lVar.f22329c, 0, this.f8329z.f26283a, 0, 8);
                                    this.f8329z.m732E(0);
                                    this.f8329z.m733D(8);
                                    j = this.f8329z.m718m() & 8589934591L;
                                    break;
                                }
                            }
                        }
                    }
                }
            } catch (EOFException unused) {
            }
            j = -9223372036854775807L;
            dVar.f7258f = 0;
            HlsMediaChunkExtractor nVar = this.f8321r;
            if (nVar != null) {
                BundledHlsMediaChunkExtractor eVar3 = (BundledHlsMediaChunkExtractor) nVar;
                Extractor gVar3 = eVar3.f8266a;
                C5817h0.m2426r(!((gVar3 instanceof TsExtractor) || (gVar3 instanceof FragmentedMp4Extractor)));
                Extractor gVar4 = eVar3.f8266a;
                if (gVar4 instanceof WebvttExtractor) {
                    gVar2 = new WebvttExtractor(eVar3.f8267b.f22196c, eVar3.f8268c);
                } else if (gVar4 instanceof AdtsExtractor) {
                    gVar2 = new AdtsExtractor(0);
                } else if (gVar4 instanceof Ac3Extractor) {
                    gVar2 = new Ac3Extractor();
                } else if (gVar4 instanceof Ac4Extractor) {
                    gVar2 = new Ac4Extractor();
                } else if (gVar4 instanceof Mp3Extractor) {
                    gVar2 = new Mp3Extractor(0, -9223372036854775807L);
                } else {
                    String simpleName = eVar3.f8266a.getClass().getSimpleName();
                    throw new IllegalStateException(simpleName.length() != 0 ? "Unexpected extractor type for recreation: ".concat(simpleName) : new String("Unexpected extractor type for recreation: "));
                }
                eVar = new BundledHlsMediaChunkExtractor(gVar2, eVar3.f8267b, eVar3.f8268c);
                i = 0;
                j2 = j;
            } else {
                HlsExtractorFactory kVar2 = this.f8325v;
                Uri uri = mVar.f23474a;
                Format y0Var = this.f5887d;
                List<Format> list2 = this.f8326w;
                TimestampAdjuster l0Var = this.f8324u;
                Map<String, List<String>> i6 = kVar.mo224i();
                Objects.requireNonNull((DefaultHlsExtractorFactory) kVar2);
                int L = C5817h0.m2505L(y0Var.f22205l);
                int M = C5817h0.m2503M(i6);
                int N = C5817h0.m2501N(uri);
                int[] iArr = DefaultHlsExtractorFactory.f8270b;
                ArrayList arrayList2 = new ArrayList(iArr.length);
                DefaultHlsExtractorFactory.m8935a(L, arrayList2);
                DefaultHlsExtractorFactory.m8935a(M, arrayList2);
                DefaultHlsExtractorFactory.m8935a(N, arrayList2);
                for (int i7 : iArr) {
                    DefaultHlsExtractorFactory.m8935a(i7, arrayList2);
                }
                dVar.mo8339j();
                int i8 = 0;
                Extractor gVar5 = null;
                while (true) {
                    if (i8 >= arrayList2.size()) {
                        j2 = j;
                        i = 0;
                        Objects.requireNonNull(gVar5);
                        eVar2 = new BundledHlsMediaChunkExtractor(gVar5, y0Var, l0Var);
                        break;
                    }
                    int intValue = ((Integer) arrayList2.get(i8)).intValue();
                    if (intValue == 0) {
                        arrayList = arrayList2;
                        j2 = j;
                        i = 0;
                        gVar = new Ac3Extractor();
                    } else if (intValue == i3) {
                        arrayList = arrayList2;
                        j2 = j;
                        i = 0;
                        gVar = new Ac4Extractor();
                    } else if (intValue == 2) {
                        arrayList = arrayList2;
                        j2 = j;
                        i = 0;
                        gVar = new AdtsExtractor(0);
                    } else if (intValue != 7) {
                        if (intValue == 8) {
                            arrayList = arrayList2;
                            j2 = j;
                            Metadata aVar = y0Var.f22203j;
                            if (aVar != null) {
                                int i9 = 0;
                                while (true) {
                                    Metadata.AbstractC4477b[] bVarArr = aVar.f17734a;
                                    if (i9 >= bVarArr.length) {
                                        break;
                                    }
                                    Metadata.AbstractC4477b bVar2 = bVarArr[i9];
                                    if (bVar2 instanceof HlsTrackMetadataEntry) {
                                        z2 = !((HlsTrackMetadataEntry) bVar2).f8417c.isEmpty();
                                        break;
                                    }
                                    i9++;
                                }
                            }
                            z2 = false;
                            gVar = new FragmentedMp4Extractor(z2 ? 4 : 0, l0Var, null, list2 != null ? list2 : Collections.emptyList());
                        } else if (intValue == 11) {
                            if (list2 != null) {
                                i2 = 48;
                                arrayList = arrayList2;
                                list = list2;
                            } else {
                                Format.C5784b bVar3 = new Format.C5784b();
                                bVar3.f22234k = "application/cea-608";
                                List<Format> singletonList = Collections.singletonList(bVar3.m2579a());
                                i2 = 16;
                                arrayList = arrayList2;
                                list = singletonList;
                            }
                            String str = y0Var.f22202i;
                            if (!TextUtils.isEmpty(str)) {
                                j2 = j;
                                if (!(MimeTypes.m575c(str, "audio/mp4a-latm") != null)) {
                                    i2 |= 2;
                                }
                                if (!(MimeTypes.m575c(str, "video/avc") != null)) {
                                    i2 |= 4;
                                }
                            } else {
                                j2 = j;
                            }
                            gVar = new TsExtractor(2, l0Var, new DefaultTsPayloadReaderFactory(i2, list), 112800);
                        } else if (intValue != 13) {
                            arrayList = arrayList2;
                            j2 = j;
                            gVar = null;
                        } else {
                            gVar = new WebvttExtractor(y0Var.f22196c, l0Var);
                            arrayList = arrayList2;
                            j2 = j;
                        }
                        i = 0;
                    } else {
                        arrayList = arrayList2;
                        j2 = j;
                        i = 0;
                        gVar = new Mp3Extractor(0, 0L);
                    }
                    Objects.requireNonNull(gVar);
                    try {
                        boolean e = gVar.mo6423e(dVar);
                        dVar.mo8339j();
                        z = e;
                    } catch (EOFException unused2) {
                        dVar.mo8339j();
                        z = i;
                    } catch (Throwable th) {
                        dVar.mo8339j();
                        throw th;
                    }
                    if (z != 0) {
                        eVar2 = new BundledHlsMediaChunkExtractor(gVar, y0Var, l0Var);
                        break;
                    }
                    if (gVar5 == null && (intValue == L || intValue == M || intValue == N || intValue == 11)) {
                        gVar5 = gVar;
                    }
                    i8++;
                    arrayList2 = arrayList;
                    j = j2;
                    i3 = 1;
                }
                eVar = eVar2;
            }
            this.f8305C = eVar;
            Extractor gVar6 = eVar.f8266a;
            if ((((gVar6 instanceof AdtsExtractor) || (gVar6 instanceof Ac3Extractor) || (gVar6 instanceof Ac4Extractor) || (gVar6 instanceof Mp3Extractor)) ? 1 : i) != 0) {
                HlsSampleStreamWrapper qVar = this.f8306D;
                if (j2 != -9223372036854775807L) {
                    j3 = this.f8324u.m657b(j2);
                } else {
                    j3 = this.f5890g;
                }
                qVar.m8910I(j3);
            } else {
                this.f8306D.m8910I(0L);
            }
            this.f8306D.f8401w.clear();
            ((BundledHlsMediaChunkExtractor) this.f8305C).f8266a.mo6424c(this.f8306D);
        } else {
            i = 0;
        }
        HlsSampleStreamWrapper qVar2 = this.f8306D;
        DrmInitData uVar = this.f8327x;
        if (!C6958m0.m628a(qVar2.f8383f0, uVar)) {
            qVar2.f8383f0 = uVar;
            int i10 = i;
            while (true) {
                HlsSampleStreamWrapper.C1721d[] dVarArr = qVar2.f8399u;
                if (i10 >= dVarArr.length) {
                    break;
                }
                if (qVar2.f8369X[i10]) {
                    HlsSampleStreamWrapper.C1721d dVar2 = dVarArr[i10];
                    dVar2.f8414J = uVar;
                    dVar2.f27120A = true;
                }
                i10++;
            }
        }
        return dVar;
    }
}
