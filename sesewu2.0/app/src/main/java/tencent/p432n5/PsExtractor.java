package tencent.p432n5;

import android.util.SparseArray;
import androidx.recyclerview.widget.RecyclerView;
import tencent.p120d5.Extractor;
import tencent.p120d5.ExtractorInput;
import tencent.p120d5.ExtractorOutput;
import tencent.p774y6.ParsableBitArray;
import tencent.p774y6.ParsableByteArray;
import tencent.p774y6.TimestampAdjuster;

/* renamed from: tencent.n5.b0 */
/* loaded from: classes.dex */
public final class PsExtractor implements Extractor {

    /* renamed from: e */
    public boolean f14311e;

    /* renamed from: f */
    public boolean f14312f;

    /* renamed from: g */
    public boolean f14313g;

    /* renamed from: h */
    public long f14314h;

    /* renamed from: i */
    public PsBinarySearchSeeker f14315i;

    /* renamed from: j */
    public ExtractorOutput f14316j;

    /* renamed from: k */
    public boolean f14317k;

    /* renamed from: a */
    public final TimestampAdjuster f14307a = new TimestampAdjuster(0);

    /* renamed from: c */
    public final ParsableByteArray f14309c = new ParsableByteArray((int) RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT);

    /* renamed from: b */
    public final SparseArray<C3390a> f14308b = new SparseArray<>();

    /* renamed from: d */
    public final PsDurationReader f14310d = new PsDurationReader();

    /* compiled from: PsExtractor.java */
    /* renamed from: tencent.n5.b0$a */
    /* loaded from: classes.dex */
    public static final class C3390a {

        /* renamed from: a */
        public final ElementaryStreamReader f14318a;

        /* renamed from: b */
        public final TimestampAdjuster f14319b;

        /* renamed from: c */
        public final ParsableBitArray f14320c = new ParsableBitArray(new byte[64]);

        /* renamed from: d */
        public boolean f14321d;

        /* renamed from: e */
        public boolean f14322e;

        /* renamed from: f */
        public boolean f14323f;

        /* renamed from: g */
        public int f14324g;

        /* renamed from: h */
        public long f14325h;

        public C3390a(ElementaryStreamReader oVar, TimestampAdjuster l0Var) {
            this.f14318a = oVar;
            this.f14319b = l0Var;
        }
    }

    static {
        C3392d dVar = C3392d.f14327a;
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: a */
    public void mo6425a(long j, long j2) {
        if ((this.f14307a.m655d() == -9223372036854775807L) || !(this.f14307a.m656c() == 0 || this.f14307a.m656c() == j2)) {
            this.f14307a.m654e(j2);
        }
        PsBinarySearchSeeker zVar = this.f14315i;
        if (zVar != null) {
            zVar.m9242e(j2);
        }
        for (int i = 0; i < this.f14308b.size(); i++) {
            C3390a valueAt = this.f14308b.valueAt(i);
            valueAt.f14323f = false;
            valueAt.f14318a.mo6846a();
        }
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: c */
    public void mo6424c(ExtractorOutput iVar) {
        this.f14316j = iVar;
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: e */
    public boolean mo6423e(ExtractorInput hVar) {
        byte[] bArr = new byte[14];
        hVar.mo8335r(bArr, 0, 14);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        hVar.mo8334s(bArr[13] & 7);
        hVar.mo8335r(bArr, 0, 3);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0210  */
    @Override // tencent.p120d5.Extractor
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int mo6422h(tencent.p120d5.ExtractorInput r17, tencent.p120d5.PositionHolder r18) {
        /*
            Method dump skipped, instructions count: 844
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p432n5.PsExtractor.mo6422h(tencent.d5.h, tencent.d5.q):int");
    }

    @Override // tencent.p120d5.Extractor
    public void release() {
    }
}
