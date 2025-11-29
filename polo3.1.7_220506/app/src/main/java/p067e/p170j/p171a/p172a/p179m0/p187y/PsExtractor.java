package p067e.p170j.p171a.p172a.p179m0.p187y;

import android.support.p001v4.media.session.PlaybackStateCompat;
import android.util.SparseArray;
import com.flurry.android.Constants;
import com.google.android.exoplayer2.ParserException;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import p067e.p170j.p171a.p172a.p179m0.BinarySearchSeeker;
import p067e.p170j.p171a.p172a.p179m0.Extractor;
import p067e.p170j.p171a.p172a.p179m0.ExtractorInput;
import p067e.p170j.p171a.p172a.p179m0.ExtractorOutput;
import p067e.p170j.p171a.p172a.p179m0.PositionHolder;
import p067e.p170j.p171a.p172a.p179m0.SeekMap;
import p067e.p170j.p171a.p172a.p179m0.p187y.TsPayloadReader;
import p067e.p170j.p171a.p172a.p219w0.ParsableBitArray;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;
import p067e.p170j.p171a.p172a.p219w0.TimestampAdjuster;

/* renamed from: e.j.a.a.m0.y.w */
/* loaded from: classes.dex */
public final class PsExtractor implements Extractor {

    /* renamed from: a */
    public final TimestampAdjuster f14763a;

    /* renamed from: b */
    public final SparseArray<C4471a> f14764b;

    /* renamed from: c */
    public final ParsableByteArray f14765c;

    /* renamed from: d */
    public final PsDurationReader f14766d;

    /* renamed from: e */
    public boolean f14767e;

    /* renamed from: f */
    public boolean f14768f;

    /* renamed from: g */
    public boolean f14769g;

    /* renamed from: h */
    public long f14770h;

    /* renamed from: i */
    public PsBinarySearchSeeker f14771i;

    /* renamed from: j */
    public ExtractorOutput f14772j;

    /* renamed from: k */
    public boolean f14773k;

    static {
        C4456c cVar = C4456c.f14477a;
    }

    public PsExtractor() {
        this(new TimestampAdjuster(0L));
    }

    /* renamed from: a */
    public static /* synthetic */ Extractor[] m7819a() {
        return new Extractor[]{new PsExtractor()};
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    public void release() {
    }

    public PsExtractor(TimestampAdjuster f0Var) {
        this.f14763a = f0Var;
        this.f14765c = new ParsableByteArray(4096);
        this.f14764b = new SparseArray<>();
        this.f14766d = new PsDurationReader();
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public boolean mo7235a(ExtractorInput hVar) throws IOException, InterruptedException {
        byte[] bArr = new byte[14];
        hVar.mo8295a(bArr, 0, 14);
        if (442 != (((bArr[0] & Constants.UNKNOWN) << 24) | ((bArr[1] & Constants.UNKNOWN) << 16) | ((bArr[2] & Constants.UNKNOWN) << 8) | (bArr[3] & Constants.UNKNOWN)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        hVar.mo8297a(bArr[13] & 7);
        hVar.mo8295a(bArr, 0, 3);
        return 1 == ((((bArr[0] & Constants.UNKNOWN) << 16) | ((bArr[1] & Constants.UNKNOWN) << 8)) | (bArr[2] & Constants.UNKNOWN));
    }

    /* compiled from: PsExtractor.java */
    /* renamed from: e.j.a.a.m0.y.w$a */
    /* loaded from: classes.dex */
    public static final class C4471a {

        /* renamed from: a */
        public final ElementaryStreamReader f14774a;

        /* renamed from: b */
        public final TimestampAdjuster f14775b;

        /* renamed from: c */
        public final ParsableBitArray f14776c = new ParsableBitArray(new byte[64]);

        /* renamed from: d */
        public boolean f14777d;

        /* renamed from: e */
        public boolean f14778e;

        /* renamed from: f */
        public boolean f14779f;

        /* renamed from: g */
        public int f14780g;

        /* renamed from: h */
        public long f14781h;

        public C4471a(ElementaryStreamReader lVar, TimestampAdjuster f0Var) {
            this.f14774a = lVar;
            this.f14775b = f0Var;
        }

        /* renamed from: a */
        public void m7816a(ParsableByteArray vVar) throws ParserException {
            vVar.m6123a(this.f14776c.f16470a, 0, 3);
            this.f14776c.m6141b(0);
            m7817a();
            vVar.m6123a(this.f14776c.f16470a, 0, this.f14780g);
            this.f14776c.m6141b(0);
            m7815b();
            this.f14774a.mo7854a(this.f14781h, 4);
            this.f14774a.mo7852a(vVar);
            this.f14774a.mo7851b();
        }

        /* renamed from: b */
        public final void m7815b() {
            this.f14781h = 0L;
            if (this.f14777d) {
                this.f14776c.m6138c(4);
                this.f14776c.m6138c(1);
                this.f14776c.m6138c(1);
                long a = (this.f14776c.m6148a(3) << 30) | (this.f14776c.m6148a(15) << 15) | this.f14776c.m6148a(15);
                this.f14776c.m6138c(1);
                if (!this.f14779f && this.f14778e) {
                    this.f14776c.m6138c(4);
                    this.f14776c.m6138c(1);
                    this.f14776c.m6138c(1);
                    this.f14776c.m6138c(1);
                    this.f14775b.m6322b((this.f14776c.m6148a(3) << 30) | (this.f14776c.m6148a(15) << 15) | this.f14776c.m6148a(15));
                    this.f14779f = true;
                }
                this.f14781h = this.f14775b.m6322b(a);
            }
        }

        /* renamed from: c */
        public void m7814c() {
            this.f14779f = false;
            this.f14774a.mo7855a();
        }

        /* renamed from: a */
        public final void m7817a() {
            this.f14776c.m6138c(8);
            this.f14777d = this.f14776c.m6134f();
            this.f14778e = this.f14776c.m6134f();
            this.f14776c.m6138c(6);
            this.f14780g = this.f14776c.m6148a(8);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public void mo7233a(ExtractorOutput iVar) {
        this.f14772j = iVar;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public void mo7236a(long j, long j2) {
        if ((this.f14763a.m6321c() == -9223372036854775807L) || !(this.f14763a.m6325a() == 0 || this.f14763a.m6325a() == j2)) {
            this.f14763a.m6319d();
            this.f14763a.m6320c(j2);
        }
        PsBinarySearchSeeker uVar = this.f14771i;
        if (uVar != null) {
            uVar.m8340b(j2);
        }
        for (int i = 0; i < this.f14764b.size(); i++) {
            this.f14764b.valueAt(i).m7814c();
        }
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public int mo7234a(ExtractorInput hVar, PositionHolder nVar) throws IOException, InterruptedException {
        long a = hVar.mo8298a();
        if ((a != -1) && !this.f14766d.m7822c()) {
            return this.f14766d.m7830a(hVar, nVar);
        }
        m7818a(a);
        PsBinarySearchSeeker uVar = this.f14771i;
        ElementaryStreamReader lVar = null;
        if (uVar != null && uVar.m8341b()) {
            return this.f14771i.m8343a(hVar, nVar, (BinarySearchSeeker.C4404c) null);
        }
        hVar.mo8290c();
        long b = a != -1 ? a - hVar.mo8293b() : -1L;
        if ((b != -1 && b < 4) || !hVar.mo8291b(this.f14765c.f16474a, 0, 4, true)) {
            return -1;
        }
        this.f14765c.m6115e(0);
        int i = this.f14765c.m6110i();
        if (i == 441) {
            return -1;
        }
        if (i == 442) {
            hVar.mo8295a(this.f14765c.f16474a, 0, 10);
            this.f14765c.m6115e(9);
            hVar.mo8289c((this.f14765c.m6098u() & 7) + 14);
            return 0;
        } else if (i == 443) {
            hVar.mo8295a(this.f14765c.f16474a, 0, 2);
            this.f14765c.m6115e(0);
            hVar.mo8289c(this.f14765c.m6132A() + 6);
            return 0;
        } else if (((i & (-256)) >> 8) != 1) {
            hVar.mo8289c(1);
            return 0;
        } else {
            int i2 = i & 255;
            C4471a aVar = this.f14764b.get(i2);
            if (!this.f14767e) {
                if (aVar == null) {
                    if (i2 == 189) {
                        lVar = new Ac3Reader();
                        this.f14768f = true;
                        this.f14770h = hVar.getPosition();
                    } else if ((i2 & TbsListener.ErrorCode.EXCEED_INCR_UPDATE) == 192) {
                        lVar = new MpegAudioReader();
                        this.f14768f = true;
                        this.f14770h = hVar.getPosition();
                    } else if ((i2 & 240) == 224) {
                        lVar = new H262Reader();
                        this.f14769g = true;
                        this.f14770h = hVar.getPosition();
                    }
                    if (lVar != null) {
                        lVar.mo7853a(this.f14772j, new TsPayloadReader.C4463d(i2, 256));
                        aVar = new C4471a(lVar, this.f14763a);
                        this.f14764b.put(i2, aVar);
                    }
                }
                if (hVar.getPosition() > ((!this.f14768f || !this.f14769g) ? PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED : this.f14770h + 8192)) {
                    this.f14767e = true;
                    this.f14772j.mo7100a();
                }
            }
            hVar.mo8295a(this.f14765c.f16474a, 0, 2);
            this.f14765c.m6115e(0);
            int A = this.f14765c.m6132A() + 6;
            if (aVar == null) {
                hVar.mo8289c(A);
            } else {
                this.f14765c.m6119c(A);
                hVar.readFully(this.f14765c.f16474a, 0, A);
                this.f14765c.m6115e(6);
                aVar.m7816a(this.f14765c);
                ParsableByteArray vVar = this.f14765c;
                vVar.m6117d(vVar.m6122b());
            }
            return 0;
        }
    }

    /* renamed from: a */
    public final void m7818a(long j) {
        if (!this.f14773k) {
            this.f14773k = true;
            if (this.f14766d.m7832a() != -9223372036854775807L) {
                this.f14771i = new PsBinarySearchSeeker(this.f14766d.m7826b(), this.f14766d.m7832a(), j);
                this.f14772j.mo7091a(this.f14771i.m8347a());
                return;
            }
            this.f14772j.mo7091a(new SeekMap.C4410b(this.f14766d.m7832a()));
        }
    }
}
