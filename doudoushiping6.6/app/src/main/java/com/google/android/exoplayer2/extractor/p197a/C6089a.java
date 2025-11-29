package com.google.android.exoplayer2.extractor.p197a;

import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.AbstractC6138e;
import com.google.android.exoplayer2.extractor.AbstractC6140f;
import com.google.android.exoplayer2.extractor.AbstractC6187g;
import com.google.android.exoplayer2.extractor.AbstractC6193h;
import com.google.android.exoplayer2.extractor.AbstractC6199m;
import com.google.android.exoplayer2.extractor.AbstractC6234o;
import com.google.android.exoplayer2.extractor.C6198l;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6828n;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.extractor.a.a */
/* loaded from: classes4.dex */
public final class C6089a implements AbstractC6138e {

    /* renamed from: d */
    public static final AbstractC6193h f17972d = new AbstractC6193h() { // from class: com.google.android.exoplayer2.extractor.a.a.1
        @Override // com.google.android.exoplayer2.extractor.AbstractC6193h
        /* renamed from: a */
        public AbstractC6138e[] mo50174a() {
            return new AbstractC6138e[]{new C6089a()};
        }
    };

    /* renamed from: e */
    private static final int[] f17973e = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* renamed from: f */
    private static final int[] f17974f = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};

    /* renamed from: g */
    private static final byte[] f17975g = C6812ad.m47741c("#!AMR\n");

    /* renamed from: h */
    private static final byte[] f17976h = C6812ad.m47741c("#!AMR-WB\n");

    /* renamed from: i */
    private static final int f17977i = f17974f[8];

    /* renamed from: j */
    private static final int f17978j = 16000;

    /* renamed from: k */
    private static final int f17979k = 8000;

    /* renamed from: l */
    private static final int f17980l = 20000;

    /* renamed from: m */
    private final byte[] f17981m = new byte[1];

    /* renamed from: n */
    private boolean f17982n;

    /* renamed from: o */
    private long f17983o;

    /* renamed from: p */
    private int f17984p;

    /* renamed from: q */
    private int f17985q;

    /* renamed from: r */
    private AbstractC6234o f17986r;

    /* renamed from: s */
    private boolean f17987s;

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: c */
    public void mo49128c() {
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public boolean mo49131a(AbstractC6140f fVar) throws IOException, InterruptedException {
        return m50608b(fVar);
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public void mo49129a(AbstractC6187g gVar) {
        gVar.mo49036a(new AbstractC6199m.C6201b(C6011c.f17743b));
        this.f17986r = gVar.mo49039a(0, 1);
        gVar.mo49041a();
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public int mo49130a(AbstractC6140f fVar, C6198l lVar) throws IOException, InterruptedException {
        if (fVar.mo50436c() != 0 || m50608b(fVar)) {
            m50605d();
            return m50606c(fVar);
        }
        throw new ParserException("Could not find AMR header.");
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public void mo49132a(long j, long j2) {
        this.f17983o = 0L;
        this.f17984p = 0;
        this.f17985q = 0;
    }

    /* renamed from: a */
    static int m50612a(int i) {
        return f17973e[i];
    }

    /* renamed from: b */
    static int m50609b(int i) {
        return f17974f[i];
    }

    /* renamed from: a */
    static byte[] m50613a() {
        byte[] bArr = f17975g;
        return Arrays.copyOf(bArr, bArr.length);
    }

    /* renamed from: b */
    static byte[] m50610b() {
        byte[] bArr = f17976h;
        return Arrays.copyOf(bArr, bArr.length);
    }

    /* renamed from: b */
    private boolean m50608b(AbstractC6140f fVar) throws IOException, InterruptedException {
        if (m50611a(fVar, f17975g)) {
            this.f17982n = false;
            fVar.mo50440b(f17975g.length);
            return true;
        } else if (!m50611a(fVar, f17976h)) {
            return false;
        } else {
            this.f17982n = true;
            fVar.mo50440b(f17976h.length);
            return true;
        }
    }

    /* renamed from: a */
    private boolean m50611a(AbstractC6140f fVar, byte[] bArr) throws IOException, InterruptedException {
        fVar.mo50447a();
        byte[] bArr2 = new byte[bArr.length];
        fVar.mo50434c(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    /* renamed from: d */
    private void m50605d() {
        if (!this.f17987s) {
            this.f17987s = true;
            this.f17986r.mo48808a(Format.m51132a((String) null, this.f17982n ? C6828n.f22543J : "audio/3gpp", (String) null, -1, f17977i, 1, this.f17982n ? 16000 : 8000, -1, (List<byte[]>) null, (DrmInitData) null, 0, (String) null));
        }
    }

    /* renamed from: c */
    private int m50606c(AbstractC6140f fVar) throws IOException, InterruptedException {
        if (this.f17985q == 0) {
            try {
                this.f17984p = m50603d(fVar);
                this.f17985q = this.f17984p;
            } catch (EOFException unused) {
                return -1;
            }
        }
        int a = this.f17986r.mo48805a(fVar, this.f17985q, true);
        if (a == -1) {
            return -1;
        }
        this.f17985q -= a;
        if (this.f17985q > 0) {
            return 0;
        }
        this.f17986r.mo48812a(this.f17983o, 1, this.f17984p, 0, null);
        this.f17983o += 20000;
        return 0;
    }

    /* renamed from: d */
    private int m50603d(AbstractC6140f fVar) throws IOException, InterruptedException {
        fVar.mo50447a();
        fVar.mo50434c(this.f17981m, 0, 1);
        byte b = this.f17981m[0];
        if ((b & 131) <= 0) {
            return m50607c((b >> 3) & 15);
        }
        throw new ParserException("Invalid padding bits for frame header " + ((int) b));
    }

    /* renamed from: c */
    private int m50607c(int i) throws ParserException {
        if (m50604d(i)) {
            return this.f17982n ? f17974f[i] : f17973e[i];
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Illegal AMR ");
        sb.append(this.f17982n ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw new ParserException(sb.toString());
    }

    /* renamed from: d */
    private boolean m50604d(int i) {
        return i >= 0 && i <= 15 && (m50602e(i) || m50601f(i));
    }

    /* renamed from: e */
    private boolean m50602e(int i) {
        return this.f17982n && (i < 10 || i > 13);
    }

    /* renamed from: f */
    private boolean m50601f(int i) {
        return !this.f17982n && (i < 12 || i > 14);
    }
}
