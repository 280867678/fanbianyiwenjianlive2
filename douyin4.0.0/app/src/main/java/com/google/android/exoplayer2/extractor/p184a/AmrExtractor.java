package com.google.android.exoplayer2.extractor.p184a;

import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.extractor.a.a */
/* loaded from: classes.dex */
public final class AmrExtractor implements Extractor {

    /* renamed from: d */
    public static final ExtractorsFactory f15854d = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.a.a.1
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* renamed from: a */
        public Extractor[] mo25388a() {
            return new Extractor[]{new AmrExtractor()};
        }
    };

    /* renamed from: e */
    private static final int[] f15855e = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* renamed from: f */
    private static final int[] f15856f = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};

    /* renamed from: g */
    private static final byte[] f15857g = C2855ab.m22918c("#!AMR\n");

    /* renamed from: h */
    private static final byte[] f15858h = C2855ab.m22918c("#!AMR-WB\n");

    /* renamed from: i */
    private static final int f15859i = f15856f[8];

    /* renamed from: j */
    private static final int f15860j = 16000;

    /* renamed from: k */
    private static final int f15861k = 8000;

    /* renamed from: l */
    private static final int f15862l = 20000;

    /* renamed from: m */
    private final byte[] f15863m = new byte[1];

    /* renamed from: n */
    private boolean f15864n;

    /* renamed from: o */
    private long f15865o;

    /* renamed from: p */
    private int f15866p;

    /* renamed from: q */
    private int f15867q;

    /* renamed from: r */
    private TrackOutput f15868r;

    /* renamed from: s */
    private boolean f15869s;

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: c */
    public void mo24289c() {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo24292a(ExtractorInput fVar) throws IOException, InterruptedException {
        return m25828b(fVar);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo24290a(ExtractorOutput gVar) {
        gVar.mo24197a(new SeekMap.C2521b(C2423C.f15137b));
        this.f15868r = gVar.mo24200a(0, 1);
        gVar.mo24202a();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo24291a(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException {
        if (fVar.mo25713c() != 0 || m25828b(fVar)) {
            m25825d();
            return m25826c(fVar);
        }
        throw new ParserException("Could not find AMR header.");
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo24293a(long j, long j2) {
        this.f15865o = 0L;
        this.f15866p = 0;
        this.f15867q = 0;
    }

    /* renamed from: a */
    static int m25832a(int i) {
        return f15855e[i];
    }

    /* renamed from: b */
    static int m25829b(int i) {
        return f15856f[i];
    }

    /* renamed from: a */
    static byte[] m25833a() {
        byte[] bArr = f15857g;
        return Arrays.copyOf(bArr, bArr.length);
    }

    /* renamed from: b */
    static byte[] m25830b() {
        byte[] bArr = f15858h;
        return Arrays.copyOf(bArr, bArr.length);
    }

    /* renamed from: b */
    private boolean m25828b(ExtractorInput fVar) throws IOException, InterruptedException {
        if (m25831a(fVar, f15857g)) {
            this.f15864n = false;
            fVar.mo25717b(f15857g.length);
            return true;
        } else if (!m25831a(fVar, f15858h)) {
            return false;
        } else {
            this.f15864n = true;
            fVar.mo25717b(f15858h.length);
            return true;
        }
    }

    /* renamed from: a */
    private boolean m25831a(ExtractorInput fVar, byte[] bArr) throws IOException, InterruptedException {
        fVar.mo25724a();
        byte[] bArr2 = new byte[bArr.length];
        fVar.mo25711c(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    /* renamed from: d */
    private void m25825d() {
        if (!this.f15869s) {
            this.f15869s = true;
            this.f15868r.mo23968a(Format.m26367a((String) null, this.f15864n ? MimeTypes.f20424J : MimeTypes.f20423I, (String) null, -1, f15859i, 1, this.f15864n ? f15860j : 8000, -1, (List<byte[]>) null, (DrmInitData) null, 0, (String) null));
        }
    }

    /* renamed from: c */
    private int m25826c(ExtractorInput fVar) throws IOException, InterruptedException {
        if (this.f15867q == 0) {
            try {
                this.f15866p = m25823d(fVar);
                this.f15867q = this.f15866p;
            } catch (EOFException unused) {
                return -1;
            }
        }
        int a = this.f15868r.mo23965a(fVar, this.f15867q, true);
        if (a == -1) {
            return -1;
        }
        this.f15867q -= a;
        if (this.f15867q > 0) {
            return 0;
        }
        this.f15868r.mo23972a(this.f15865o, 1, this.f15866p, 0, null);
        this.f15865o += 20000;
        return 0;
    }

    /* renamed from: d */
    private int m25823d(ExtractorInput fVar) throws IOException, InterruptedException {
        fVar.mo25724a();
        fVar.mo25711c(this.f15863m, 0, 1);
        byte b = this.f15863m[0];
        if ((b & 131) <= 0) {
            return m25827c((b >> 3) & 15);
        }
        throw new ParserException("Invalid padding bits for frame header " + ((int) b));
    }

    /* renamed from: c */
    private int m25827c(int i) throws ParserException {
        if (m25824d(i)) {
            return this.f15864n ? f15856f[i] : f15855e[i];
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Illegal AMR ");
        sb.append(this.f15864n ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw new ParserException(sb.toString());
    }

    /* renamed from: d */
    private boolean m25824d(int i) {
        return i >= 0 && i <= 15 && (m25822e(i) || m25821f(i));
    }

    /* renamed from: e */
    private boolean m25822e(int i) {
        return this.f15864n && (i < 10 || i > 13);
    }

    /* renamed from: f */
    private boolean m25821f(int i) {
        return !this.f15864n && (i < 12 || i > 14);
    }
}
