package p067e.p170j.p171a.p172a.p179m0.p183u;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import com.tencent.smtt.sdk.TbsListener;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import p067e.p170j.p171a.p172a.p179m0.Extractor;
import p067e.p170j.p171a.p172a.p179m0.ExtractorInput;
import p067e.p170j.p171a.p172a.p179m0.ExtractorOutput;
import p067e.p170j.p171a.p172a.p179m0.GaplessInfoHolder;
import p067e.p170j.p171a.p172a.p179m0.Id3Peeker;
import p067e.p170j.p171a.p172a.p179m0.MpegAudioHeader;
import p067e.p170j.p171a.p172a.p179m0.PositionHolder;
import p067e.p170j.p171a.p172a.p179m0.SeekMap;
import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p190o0.p192g.Id3Decoder;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.u.e */
/* loaded from: classes.dex */
public final class Mp3Extractor implements Extractor {

    /* renamed from: o */
    public static final Id3Decoder.AbstractC4478a f14062o = C4422b.f14058a;

    /* renamed from: p */
    public static final int f14063p = C4643i0.m6238b("Xing");

    /* renamed from: q */
    public static final int f14064q = C4643i0.m6238b("Info");

    /* renamed from: r */
    public static final int f14065r = C4643i0.m6238b("VBRI");

    /* renamed from: a */
    public final int f14066a;

    /* renamed from: b */
    public final long f14067b;

    /* renamed from: c */
    public final ParsableByteArray f14068c;

    /* renamed from: d */
    public final MpegAudioHeader f14069d;

    /* renamed from: e */
    public final GaplessInfoHolder f14070e;

    /* renamed from: f */
    public final Id3Peeker f14071f;

    /* renamed from: g */
    public ExtractorOutput f14072g;

    /* renamed from: h */
    public TrackOutput f14073h;

    /* renamed from: i */
    public int f14074i;

    /* renamed from: j */
    public Metadata f14075j;

    /* renamed from: k */
    public AbstractC4423a f14076k;

    /* renamed from: l */
    public long f14077l;

    /* renamed from: m */
    public long f14078m;

    /* renamed from: n */
    public int f14079n;

    /* compiled from: Mp3Extractor.java */
    /* renamed from: e.j.a.a.m0.u.e$a */
    /* loaded from: classes.dex */
    public interface AbstractC4423a extends SeekMap {
        /* renamed from: a */
        long mo8177a();

        /* renamed from: a */
        long mo8175a(long j);
    }

    static {
        C4421a aVar = C4421a.f14057a;
    }

    public Mp3Extractor() {
        this(0);
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m8187a(int i, int i2, int i3, int i4, int i5) {
        return (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) || (i2 == 77 && i3 == 76 && i4 == 76 && (i5 == 84 || i == 2));
    }

    /* renamed from: a */
    public static boolean m8186a(int i, long j) {
        return ((long) (i & (-128000))) == (j & (-128000));
    }

    /* renamed from: a */
    public static /* synthetic */ Extractor[] m8188a() {
        return new Extractor[]{new Mp3Extractor()};
    }

    /* renamed from: b */
    public final AbstractC4423a m8182b(ExtractorInput hVar) throws IOException, InterruptedException {
        hVar.mo8295a(this.f14068c.f16474a, 0, 4);
        this.f14068c.m6115e(0);
        MpegAudioHeader.m8282a(this.f14068c.m6110i(), this.f14069d);
        return new ConstantBitrateSeeker(hVar.mo8298a(), hVar.getPosition(), this.f14069d);
    }

    /* renamed from: c */
    public final AbstractC4423a m8181c(ExtractorInput hVar) throws IOException, InterruptedException {
        int i;
        ParsableByteArray vVar = new ParsableByteArray(this.f14069d.f13868c);
        hVar.mo8295a(vVar.f16474a, 0, this.f14069d.f13868c);
        MpegAudioHeader mVar = this.f14069d;
        int i2 = mVar.f13866a & 1;
        int i3 = mVar.f13870e;
        if (i2 != 0) {
            if (i3 != 1) {
                i = 36;
            }
            i = 21;
        } else {
            if (i3 == 1) {
                i = 13;
            }
            i = 21;
        }
        int a = m8183a(vVar, i);
        if (a == f14063p || a == f14064q) {
            XingSeeker a2 = XingSeeker.m8174a(hVar.mo8298a(), hVar.getPosition(), this.f14069d, vVar);
            if (a2 != null && !this.f14070e.m8288a()) {
                hVar.mo8290c();
                hVar.mo8297a(i + TbsListener.ErrorCode.NEEDDOWNLOAD_2);
                hVar.mo8295a(this.f14068c.f16474a, 0, 3);
                this.f14068c.m6115e(0);
                this.f14070e.m8287a(this.f14068c.m6095x());
            }
            hVar.mo8289c(this.f14069d.f13868c);
            return (a2 == null || a2.mo7802b() || a != f14064q) ? a2 : m8182b(hVar);
        } else if (a == f14065r) {
            VbriSeeker a3 = VbriSeeker.m8178a(hVar.mo8298a(), hVar.getPosition(), this.f14069d, vVar);
            hVar.mo8289c(this.f14069d.f13868c);
            return a3;
        } else {
            hVar.mo8290c();
            return null;
        }
    }

    /* renamed from: d */
    public final boolean m8180d(ExtractorInput hVar) throws IOException, InterruptedException {
        return (this.f14076k != null && hVar.mo8293b() == this.f14076k.mo8177a()) || !hVar.mo8291b(this.f14068c.f16474a, 0, 4, true);
    }

    /* renamed from: e */
    public final int m8179e(ExtractorInput hVar) throws IOException, InterruptedException {
        MpegAudioHeader mVar;
        if (this.f14079n == 0) {
            hVar.mo8290c();
            if (m8180d(hVar)) {
                return -1;
            }
            this.f14068c.m6115e(0);
            int i = this.f14068c.m6110i();
            if (!m8186a(i, this.f14074i) || MpegAudioHeader.m8283a(i) == -1) {
                hVar.mo8289c(1);
                this.f14074i = 0;
                return 0;
            }
            MpegAudioHeader.m8282a(i, this.f14069d);
            if (this.f14077l == -9223372036854775807L) {
                this.f14077l = this.f14076k.mo8175a(hVar.getPosition());
                if (this.f14067b != -9223372036854775807L) {
                    this.f14077l += this.f14067b - this.f14076k.mo8175a(0L);
                }
            }
            this.f14079n = this.f14069d.f13868c;
        }
        int a = this.f14073h.mo7423a(hVar, this.f14079n, true);
        if (a == -1) {
            return -1;
        }
        this.f14079n -= a;
        if (this.f14079n > 0) {
            return 0;
        }
        this.f14073h.mo7426a(this.f14077l + ((this.f14078m * 1000000) / mVar.f13869d), 1, this.f14069d.f13868c, 0, null);
        this.f14078m += this.f14069d.f13872g;
        this.f14079n = 0;
        return 0;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    public void release() {
    }

    public Mp3Extractor(int i) {
        this(i, -9223372036854775807L);
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public boolean mo7235a(ExtractorInput hVar) throws IOException, InterruptedException {
        return m8184a(hVar, true);
    }

    public Mp3Extractor(int i, long j) {
        this.f14066a = i;
        this.f14067b = j;
        this.f14068c = new ParsableByteArray(10);
        this.f14069d = new MpegAudioHeader();
        this.f14070e = new GaplessInfoHolder();
        this.f14077l = -9223372036854775807L;
        this.f14071f = new Id3Peeker();
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public void mo7233a(ExtractorOutput iVar) {
        this.f14072g = iVar;
        this.f14073h = this.f14072g.mo7098a(0, 1);
        this.f14072g.mo7100a();
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public void mo7236a(long j, long j2) {
        this.f14074i = 0;
        this.f14077l = -9223372036854775807L;
        this.f14078m = 0L;
        this.f14079n = 0;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public int mo7234a(ExtractorInput hVar, PositionHolder nVar) throws IOException, InterruptedException {
        if (this.f14074i == 0) {
            try {
                m8184a(hVar, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.f14076k == null) {
            AbstractC4423a c = m8181c(hVar);
            MlltSeeker a = m8185a(this.f14075j, hVar.getPosition());
            if (a != null) {
                this.f14076k = a;
            } else if (c != null) {
                this.f14076k = c;
            }
            AbstractC4423a aVar = this.f14076k;
            if (aVar == null || (!aVar.mo7802b() && (this.f14066a & 1) != 0)) {
                this.f14076k = m8182b(hVar);
            }
            this.f14072g.mo7091a(this.f14076k);
            TrackOutput qVar = this.f14073h;
            MpegAudioHeader mVar = this.f14069d;
            String str = mVar.f13867b;
            int i = mVar.f13870e;
            int i2 = mVar.f13869d;
            GaplessInfoHolder kVar = this.f14070e;
            qVar.mo7242a(Format.m19263a((String) null, str, (String) null, -1, 4096, i, i2, -1, kVar.f13856a, kVar.f13857b, (List<byte[]>) null, (DrmInitData) null, 0, (String) null, (this.f14066a & 2) != 0 ? null : this.f14075j));
        }
        return m8179e(hVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a2, code lost:
        if (r12 == false) goto L_0x00a9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a4, code lost:
        r11.mo8289c(r4 + r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a9, code lost:
        r11.mo8290c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ac, code lost:
        r10.f14074i = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ae, code lost:
        return true;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m8184a(ExtractorInput hVar, boolean z) throws IOException, InterruptedException {
        int i;
        int i2;
        int i3;
        int i4;
        int a;
        int i5 = z ? 16384 : 131072;
        hVar.mo8290c();
        if (hVar.getPosition() == 0) {
            this.f14075j = this.f14071f.m8284a(hVar, (this.f14066a & 2) == 0 ? null : f14062o);
            Metadata metadata = this.f14075j;
            if (metadata != null) {
                this.f14070e.m8286a(metadata);
            }
            int b = (int) hVar.mo8293b();
            if (!z) {
                hVar.mo8289c(b);
            }
            i = b;
            i4 = 0;
            i3 = 0;
            i2 = 0;
        } else {
            i4 = 0;
            i3 = 0;
            i2 = 0;
            i = 0;
        }
        while (true) {
            if (!m8180d(hVar)) {
                this.f14068c.m6115e(0);
                int i6 = this.f14068c.m6110i();
                if ((i4 == 0 || m8186a(i6, i4)) && (a = MpegAudioHeader.m8283a(i6)) != -1) {
                    i3++;
                    if (i3 != 1) {
                        if (i3 == 4) {
                            break;
                        }
                    } else {
                        MpegAudioHeader.m8282a(i6, this.f14069d);
                        i4 = i6;
                    }
                    hVar.mo8297a(a - 4);
                } else {
                    int i7 = i2 + 1;
                    if (i2 != i5) {
                        if (z) {
                            hVar.mo8290c();
                            hVar.mo8297a(i + i7);
                        } else {
                            hVar.mo8289c(1);
                        }
                        i2 = i7;
                        i4 = 0;
                        i3 = 0;
                    } else if (z) {
                        return false;
                    } else {
                        throw new ParserException("Searched too many bytes.");
                    }
                }
            } else if (i3 <= 0) {
                throw new EOFException();
            }
        }
    }

    /* renamed from: a */
    public static int m8183a(ParsableByteArray vVar, int i) {
        if (vVar.m6118d() >= i + 4) {
            vVar.m6115e(i);
            int i2 = vVar.m6110i();
            if (i2 == f14063p || i2 == f14064q) {
                return i2;
            }
        }
        if (vVar.m6118d() < 40) {
            return 0;
        }
        vVar.m6115e(36);
        int i3 = vVar.m6110i();
        int i4 = f14065r;
        if (i3 == i4) {
            return i4;
        }
        return 0;
    }

    @Nullable
    /* renamed from: a */
    public static MlltSeeker m8185a(Metadata metadata, long j) {
        if (metadata == null) {
            return null;
        }
        int n = metadata.m19121n();
        for (int i = 0; i < n; i++) {
            Metadata.Entry a = metadata.m19122a(i);
            if (a instanceof MlltFrame) {
                return MlltSeeker.m8190a(j, (MlltFrame) a);
            }
        }
        return null;
    }
}
