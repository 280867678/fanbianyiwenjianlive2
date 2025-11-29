package com.google.android.exoplayer2.extractor.p164a;

import com.google.android.exoplayer2.C2061C;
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
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.extractor.a.a */
/* loaded from: classes.dex */
public final class AmrExtractor implements Extractor {

    /* renamed from: d */
    public static final ExtractorsFactory f13828d = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.a.a.1
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* renamed from: a */
        public Extractor[] mo22803a() {
            return new Extractor[]{new AmrExtractor()};
        }
    };

    /* renamed from: e */
    private static final int[] f13829e = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* renamed from: f */
    private static final int[] f13830f = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};

    /* renamed from: g */
    private static final byte[] f13831g = C2493ab.m20333c("#!AMR\n");

    /* renamed from: h */
    private static final byte[] f13832h = C2493ab.m20333c("#!AMR-WB\n");

    /* renamed from: i */
    private static final int f13833i = f13830f[8];

    /* renamed from: j */
    private static final int f13834j = 16000;

    /* renamed from: k */
    private static final int f13835k = 8000;

    /* renamed from: l */
    private static final int f13836l = 20000;

    /* renamed from: m */
    private final byte[] f13837m = new byte[1];

    /* renamed from: n */
    private boolean f13838n;

    /* renamed from: o */
    private long f13839o;

    /* renamed from: p */
    private int f13840p;

    /* renamed from: q */
    private int f13841q;

    /* renamed from: r */
    private TrackOutput f13842r;

    /* renamed from: s */
    private boolean f13843s;

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: c */
    public void mo21704c() {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo21707a(ExtractorInput fVar) throws IOException, InterruptedException {
        return m23243b(fVar);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo21705a(ExtractorOutput gVar) {
        gVar.mo21612a(new SeekMap.C2159b(C2061C.f13111b));
        this.f13842r = gVar.mo21615a(0, 1);
        gVar.mo21617a();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo21706a(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException {
        if (fVar.mo23128c() != 0 || m23243b(fVar)) {
            m23240d();
            return m23241c(fVar);
        }
        throw new ParserException("Could not find AMR header.");
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo21708a(long j, long j2) {
        this.f13839o = 0L;
        this.f13840p = 0;
        this.f13841q = 0;
    }

    /* renamed from: a */
    static int m23247a(int i) {
        return f13829e[i];
    }

    /* renamed from: b */
    static int m23244b(int i) {
        return f13830f[i];
    }

    /* renamed from: a */
    static byte[] m23248a() {
        byte[] bArr = f13831g;
        return Arrays.copyOf(bArr, bArr.length);
    }

    /* renamed from: b */
    static byte[] m23245b() {
        byte[] bArr = f13832h;
        return Arrays.copyOf(bArr, bArr.length);
    }

    /* renamed from: b */
    private boolean m23243b(ExtractorInput fVar) throws IOException, InterruptedException {
        if (m23246a(fVar, f13831g)) {
            this.f13838n = false;
            fVar.mo23132b(f13831g.length);
            return true;
        } else if (!m23246a(fVar, f13832h)) {
            return false;
        } else {
            this.f13838n = true;
            fVar.mo23132b(f13832h.length);
            return true;
        }
    }

    /* renamed from: a */
    private boolean m23246a(ExtractorInput fVar, byte[] bArr) throws IOException, InterruptedException {
        fVar.mo23139a();
        byte[] bArr2 = new byte[bArr.length];
        fVar.mo23126c(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    /* renamed from: d */
    private void m23240d() {
        if (!this.f13843s) {
            this.f13843s = true;
            this.f13842r.mo21383a(Format.m23782a((String) null, this.f13838n ? MimeTypes.f18398J : MimeTypes.f18397I, (String) null, -1, f13833i, 1, this.f13838n ? f13834j : 8000, -1, (List<byte[]>) null, (DrmInitData) null, 0, (String) null));
        }
    }

    /* renamed from: c */
    private int m23241c(ExtractorInput fVar) throws IOException, InterruptedException {
        if (this.f13841q == 0) {
            try {
                this.f13840p = m23238d(fVar);
                this.f13841q = this.f13840p;
            } catch (EOFException unused) {
                return -1;
            }
        }
        int a = this.f13842r.mo21380a(fVar, this.f13841q, true);
        if (a == -1) {
            return -1;
        }
        this.f13841q -= a;
        if (this.f13841q > 0) {
            return 0;
        }
        this.f13842r.mo21387a(this.f13839o, 1, this.f13840p, 0, null);
        this.f13839o += 20000;
        return 0;
    }

    /* renamed from: d */
    private int m23238d(ExtractorInput fVar) throws IOException, InterruptedException {
        fVar.mo23139a();
        fVar.mo23126c(this.f13837m, 0, 1);
        byte b = this.f13837m[0];
        if ((b & 131) <= 0) {
            return m23242c((b >> 3) & 15);
        }
        throw new ParserException("Invalid padding bits for frame header " + ((int) b));
    }

    /* renamed from: c */
    private int m23242c(int i) throws ParserException {
        if (m23239d(i)) {
            return this.f13838n ? f13830f[i] : f13829e[i];
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Illegal AMR ");
        sb.append(this.f13838n ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw new ParserException(sb.toString());
    }

    /* renamed from: d */
    private boolean m23239d(int i) {
        return i >= 0 && i <= 15 && (m23237e(i) || m23236f(i));
    }

    /* renamed from: e */
    private boolean m23237e(int i) {
        return this.f13838n && (i < 10 || i > 13);
    }

    /* renamed from: f */
    private boolean m23236f(int i) {
        return !this.f13838n && (i < 12 || i > 14);
    }
}
