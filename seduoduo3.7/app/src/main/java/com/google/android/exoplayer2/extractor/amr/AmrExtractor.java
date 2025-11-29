package com.google.android.exoplayer2.extractor.amr;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ConstantBitrateSeekMap;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.EOFException;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import p013c.p017b.p018a.p019a.p024e.p025a.C0873a;

/* loaded from: classes.dex */
public final class AmrExtractor implements Extractor {

    /* renamed from: a */
    public static final ExtractorsFactory f15126a = C0873a.f6756a;

    /* renamed from: b */
    public static final int[] f15127b = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* renamed from: c */
    public static final int[] f15128c = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};

    /* renamed from: d */
    public static final byte[] f15129d = Util.m25278c("#!AMR\n");

    /* renamed from: e */
    public static final byte[] f15130e = Util.m25278c("#!AMR-WB\n");

    /* renamed from: f */
    public static final int f15131f = f15128c[8];

    /* renamed from: g */
    public final byte[] f15132g;

    /* renamed from: h */
    public final int f15133h;

    /* renamed from: i */
    public boolean f15134i;

    /* renamed from: j */
    public long f15135j;

    /* renamed from: k */
    public int f15136k;

    /* renamed from: l */
    public int f15137l;

    /* renamed from: m */
    public boolean f15138m;

    /* renamed from: n */
    public long f15139n;

    /* renamed from: o */
    public int f15140o;

    /* renamed from: p */
    public int f15141p;

    /* renamed from: q */
    public long f15142q;

    /* renamed from: r */
    public ExtractorOutput f15143r;

    /* renamed from: s */
    public TrackOutput f15144s;

    /* renamed from: t */
    public SeekMap f15145t;

    /* renamed from: u */
    public boolean f15146u;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Flags {
    }

    public AmrExtractor() {
        this(0);
    }

    /* renamed from: b */
    public static /* synthetic */ Extractor[] m29290b() {
        return new Extractor[]{new AmrExtractor()};
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo27316a(ExtractorInput extractorInput) throws IOException {
        return m29285c(extractorInput);
    }

    /* renamed from: c */
    public final boolean m29285c(ExtractorInput extractorInput) throws IOException {
        if (m29291a(extractorInput, f15129d)) {
            this.f15134i = false;
            extractorInput.mo29320c(f15129d.length);
            return true;
        } else if (!m29291a(extractorInput, f15130e)) {
            return false;
        } else {
            this.f15134i = true;
            extractorInput.mo29320c(f15130e.length);
            return true;
        }
    }

    /* renamed from: d */
    public final int m29283d(ExtractorInput extractorInput) throws IOException {
        if (this.f15137l == 0) {
            try {
                this.f15136k = m29288b(extractorInput);
                this.f15137l = this.f15136k;
                if (this.f15140o == -1) {
                    this.f15139n = extractorInput.getPosition();
                    this.f15140o = this.f15136k;
                }
                if (this.f15140o == this.f15136k) {
                    this.f15141p++;
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int a = this.f15144s.mo27490a((DataReader) extractorInput, this.f15137l, true);
        if (a == -1) {
            return -1;
        }
        this.f15137l -= a;
        if (this.f15137l > 0) {
            return 0;
        }
        this.f15144s.mo27486a(this.f15142q + this.f15135j, 1, this.f15136k, 0, null);
        this.f15135j += 20000;
        return 0;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    public AmrExtractor(int i) {
        this.f15133h = i;
        this.f15132g = new byte[1];
        this.f15140o = -1;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo27314a(ExtractorOutput extractorOutput) {
        this.f15143r = extractorOutput;
        this.f15144s = extractorOutput.mo27185a(0, 1);
        extractorOutput.mo27186a();
    }

    /* renamed from: b */
    public final int m29288b(ExtractorInput extractorInput) throws IOException {
        extractorInput.mo29319e();
        extractorInput.mo29322b(this.f15132g, 0, 1);
        byte b = this.f15132g[0];
        if ((b & 131) <= 0) {
            return m29295a((b >> 3) & 15);
        }
        StringBuilder sb = new StringBuilder(42);
        sb.append("Invalid padding bits for frame header ");
        sb.append((int) b);
        throw new ParserException(sb.toString());
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo27315a(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        m29296a();
        if (extractorInput.getPosition() != 0 || m29285c(extractorInput)) {
            m29287c();
            int d = m29283d(extractorInput);
            m29292a(extractorInput.getLength(), d);
            return d;
        }
        throw new ParserException("Could not find AMR header.");
    }

    /* renamed from: b */
    public final boolean m29289b(int i) {
        return !this.f15134i && (i < 12 || i > 14);
    }

    /* renamed from: c */
    public final void m29287c() {
        if (!this.f15146u) {
            this.f15146u = true;
            this.f15144s.mo27492a(new Format.Builder().m30504f(this.f15134i ? "audio/amr-wb" : "audio/3gpp").m30501h(f15131f).m30515c(1).m30491m(this.f15134i ? 16000 : 8000).m30531a());
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo27317a(long j, long j2) {
        this.f15135j = 0L;
        this.f15136k = 0;
        this.f15137l = 0;
        if (j != 0) {
            SeekMap seekMap = this.f15145t;
            if (seekMap instanceof ConstantBitrateSeekMap) {
                this.f15142q = ((ConstantBitrateSeekMap) seekMap).m29375d(j);
                return;
            }
        }
        this.f15142q = 0L;
    }

    /* renamed from: d */
    public final boolean m29284d(int i) {
        return this.f15134i && (i < 10 || i > 13);
    }

    /* renamed from: a */
    public static boolean m29291a(ExtractorInput extractorInput, byte[] bArr) throws IOException {
        extractorInput.mo29319e();
        byte[] bArr2 = new byte[bArr.length];
        extractorInput.mo29322b(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    /* renamed from: c */
    public final boolean m29286c(int i) {
        return i >= 0 && i <= 15 && (m29284d(i) || m29289b(i));
    }

    /* renamed from: a */
    public final int m29295a(int i) throws ParserException {
        if (m29286c(i)) {
            return this.f15134i ? f15128c[i] : f15127b[i];
        }
        String str = this.f15134i ? "WB" : "NB";
        StringBuilder sb = new StringBuilder(str.length() + 35);
        sb.append("Illegal AMR ");
        sb.append(str);
        sb.append(" frame type ");
        sb.append(i);
        throw new ParserException(sb.toString());
    }

    /* renamed from: a */
    public final void m29292a(long j, int i) {
        int i2;
        if (!this.f15138m) {
            if ((this.f15133h & 1) == 0 || j == -1 || !((i2 = this.f15140o) == -1 || i2 == this.f15136k)) {
                this.f15145t = new SeekMap.Unseekable(-9223372036854775807L);
                this.f15143r.mo27182a(this.f15145t);
                this.f15138m = true;
            } else if (this.f15141p >= 20 || i == -1) {
                this.f15145t = m29293a(j);
                this.f15143r.mo27182a(this.f15145t);
                this.f15138m = true;
            }
        }
    }

    /* renamed from: a */
    public final SeekMap m29293a(long j) {
        return new ConstantBitrateSeekMap(j, this.f15139n, m29294a(this.f15140o, 20000L), this.f15140o);
    }

    /* renamed from: a */
    public final void m29296a() {
        Assertions.m25712b(this.f15144s);
        Util.m25335a(this.f15143r);
    }

    /* renamed from: a */
    public static int m29294a(int i, long j) {
        return (int) (((i * 8) * 1000000) / j);
    }
}
