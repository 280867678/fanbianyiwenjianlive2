package p067e.p170j.p171a.p172a.p179m0.p180r;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import p067e.p170j.p171a.p172a.p179m0.ConstantBitrateSeekMap;
import p067e.p170j.p171a.p172a.p179m0.Extractor;
import p067e.p170j.p171a.p172a.p179m0.ExtractorInput;
import p067e.p170j.p171a.p172a.p179m0.ExtractorOutput;
import p067e.p170j.p171a.p172a.p179m0.PositionHolder;
import p067e.p170j.p171a.p172a.p179m0.SeekMap;
import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.m0.r.b */
/* loaded from: classes.dex */
public final class AmrExtractor implements Extractor {

    /* renamed from: p */
    public static final int[] f13886p = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* renamed from: q */
    public static final int[] f13887q = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};

    /* renamed from: r */
    public static final byte[] f13888r = C4643i0.m6231c("#!AMR\n");

    /* renamed from: s */
    public static final byte[] f13889s = C4643i0.m6231c("#!AMR-WB\n");

    /* renamed from: t */
    public static final int f13890t = f13887q[8];

    /* renamed from: a */
    public final byte[] f13891a;

    /* renamed from: b */
    public final int f13892b;

    /* renamed from: c */
    public boolean f13893c;

    /* renamed from: d */
    public long f13894d;

    /* renamed from: e */
    public int f13895e;

    /* renamed from: f */
    public int f13896f;

    /* renamed from: g */
    public boolean f13897g;

    /* renamed from: h */
    public long f13898h;

    /* renamed from: i */
    public int f13899i;

    /* renamed from: j */
    public int f13900j;

    /* renamed from: k */
    public long f13901k;

    /* renamed from: l */
    public ExtractorOutput f13902l;

    /* renamed from: m */
    public TrackOutput f13903m;
    @Nullable

    /* renamed from: n */
    public SeekMap f13904n;

    /* renamed from: o */
    public boolean f13905o;

    static {
        C4412a aVar = C4412a.f13885a;
    }

    public AmrExtractor() {
        this(0);
    }

    /* renamed from: b */
    public static /* synthetic */ Extractor[] m8274b() {
        return new Extractor[]{new AmrExtractor()};
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public boolean mo7235a(ExtractorInput hVar) throws IOException, InterruptedException {
        return m8270c(hVar);
    }

    /* renamed from: c */
    public final boolean m8270c(ExtractorInput hVar) throws IOException, InterruptedException {
        if (m8275a(hVar, f13888r)) {
            this.f13893c = false;
            hVar.mo8289c(f13888r.length);
            return true;
        } else if (!m8275a(hVar, f13889s)) {
            return false;
        } else {
            this.f13893c = true;
            hVar.mo8289c(f13889s.length);
            return true;
        }
    }

    /* renamed from: d */
    public final int m8268d(ExtractorInput hVar) throws IOException, InterruptedException {
        if (this.f13896f == 0) {
            try {
                this.f13895e = m8272b(hVar);
                this.f13896f = this.f13895e;
                if (this.f13899i == -1) {
                    this.f13898h = hVar.getPosition();
                    this.f13899i = this.f13895e;
                }
                if (this.f13899i == this.f13895e) {
                    this.f13900j++;
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int a = this.f13903m.mo7423a(hVar, this.f13896f, true);
        if (a == -1) {
            return -1;
        }
        this.f13896f -= a;
        if (this.f13896f > 0) {
            return 0;
        }
        this.f13903m.mo7426a(this.f13901k + this.f13894d, 1, this.f13895e, 0, null);
        this.f13894d += 20000;
        return 0;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    public void release() {
    }

    public AmrExtractor(int i) {
        this.f13892b = i;
        this.f13891a = new byte[1];
        this.f13899i = -1;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public void mo7233a(ExtractorOutput iVar) {
        this.f13902l = iVar;
        this.f13903m = iVar.mo7098a(0, 1);
        iVar.mo7100a();
    }

    /* renamed from: b */
    public final int m8272b(ExtractorInput hVar) throws IOException, InterruptedException {
        hVar.mo8290c();
        hVar.mo8295a(this.f13891a, 0, 1);
        byte b = this.f13891a[0];
        if ((b & 131) <= 0) {
            return m8279a((b >> 3) & 15);
        }
        throw new ParserException("Invalid padding bits for frame header " + ((int) b));
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public int mo7234a(ExtractorInput hVar, PositionHolder nVar) throws IOException, InterruptedException {
        if (hVar.getPosition() != 0 || m8270c(hVar)) {
            m8280a();
            int d = m8268d(hVar);
            m8276a(hVar.mo8298a(), d);
            return d;
        }
        throw new ParserException("Could not find AMR header.");
    }

    /* renamed from: b */
    public final boolean m8273b(int i) {
        return !this.f13893c && (i < 12 || i > 14);
    }

    /* renamed from: c */
    public final boolean m8271c(int i) {
        return i >= 0 && i <= 15 && (m8269d(i) || m8273b(i));
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public void mo7236a(long j, long j2) {
        this.f13894d = 0L;
        this.f13895e = 0;
        this.f13896f = 0;
        if (j != 0) {
            SeekMap oVar = this.f13904n;
            if (oVar instanceof ConstantBitrateSeekMap) {
                this.f13901k = ((ConstantBitrateSeekMap) oVar).m8306d(j);
                return;
            }
        }
        this.f13901k = 0L;
    }

    /* renamed from: d */
    public final boolean m8269d(int i) {
        return this.f13893c && (i < 10 || i > 13);
    }

    /* renamed from: a */
    public final boolean m8275a(ExtractorInput hVar, byte[] bArr) throws IOException, InterruptedException {
        hVar.mo8290c();
        byte[] bArr2 = new byte[bArr.length];
        hVar.mo8295a(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    /* renamed from: a */
    public final void m8280a() {
        if (!this.f13905o) {
            this.f13905o = true;
            this.f13903m.mo7242a(Format.m19262a((String) null, this.f13893c ? "audio/amr-wb" : "audio/3gpp", (String) null, -1, f13890t, 1, this.f13893c ? 16000 : 8000, -1, (List<byte[]>) null, (DrmInitData) null, 0, (String) null));
        }
    }

    /* renamed from: a */
    public final int m8279a(int i) throws ParserException {
        if (m8271c(i)) {
            return this.f13893c ? f13887q[i] : f13886p[i];
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Illegal AMR ");
        sb.append(this.f13893c ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw new ParserException(sb.toString());
    }

    /* renamed from: a */
    public final void m8276a(long j, int i) {
        int i2;
        if (!this.f13897g) {
            if ((this.f13892b & 1) == 0 || j == -1 || !((i2 = this.f13899i) == -1 || i2 == this.f13895e)) {
                this.f13904n = new SeekMap.C4410b(-9223372036854775807L);
                this.f13902l.mo7091a(this.f13904n);
                this.f13897g = true;
            } else if (this.f13900j >= 20 || i == -1) {
                this.f13904n = m8277a(j);
                this.f13902l.mo7091a(this.f13904n);
                this.f13897g = true;
            }
        }
    }

    /* renamed from: a */
    public final SeekMap m8277a(long j) {
        return new ConstantBitrateSeekMap(j, this.f13898h, m8278a(this.f13899i, 20000L), this.f13899i);
    }

    /* renamed from: a */
    public static int m8278a(int i, long j) {
        return (int) (((i * 8) * 1000000) / j);
    }
}
