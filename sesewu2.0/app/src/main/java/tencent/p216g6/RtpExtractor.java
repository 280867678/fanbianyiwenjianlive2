package tencent.p216g6;

import java.util.Objects;
import tencent.p120d5.Extractor;
import tencent.p120d5.ExtractorInput;
import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.SeekMap;
import tencent.p247h6.RtpAacReader;
import tencent.p247h6.RtpAc3Reader;
import tencent.p247h6.RtpH264Reader;
import tencent.p247h6.RtpPayloadReader;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.g6.l */
/* loaded from: classes.dex */
public final class RtpExtractor implements Extractor {

    /* renamed from: a */
    public final RtpPayloadReader f9728a;

    /* renamed from: b */
    public final ParsableByteArray f9729b;

    /* renamed from: c */
    public final ParsableByteArray f9730c;

    /* renamed from: d */
    public final int f9731d;

    /* renamed from: e */
    public final Object f9732e;

    /* renamed from: f */
    public final RtpPacketReorderingQueue f9733f;

    /* renamed from: g */
    public ExtractorOutput f9734g;

    /* renamed from: h */
    public boolean f9735h;

    /* renamed from: i */
    public volatile long f9736i;

    /* renamed from: j */
    public volatile int f9737j;

    /* renamed from: k */
    public boolean f9738k;

    /* renamed from: l */
    public long f9739l;

    /* renamed from: m */
    public long f9740m;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public RtpExtractor(RtpPayloadFormat oVar, int i) {
        char c;
        RtpPayloadReader dVar;
        RtpPayloadReader dVar2;
        this.f9731d = i;
        String str = oVar.f9765c.f22205l;
        Objects.requireNonNull(str);
        switch (str.hashCode()) {
            case -53558318:
                if (str.equals("audio/mp4a-latm")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 187078296:
                if (str.equals("audio/ac3")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1331836730:
                if (str.equals("video/avc")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                dVar2 = new RtpAacReader(oVar);
                dVar = dVar2;
                break;
            case 1:
                dVar2 = new RtpAc3Reader(oVar);
                dVar = dVar2;
                break;
            case 2:
                dVar2 = new RtpH264Reader(oVar);
                dVar = dVar2;
                break;
            default:
                dVar = null;
                break;
        }
        Objects.requireNonNull(dVar);
        this.f9728a = dVar;
        this.f9729b = new ParsableByteArray(65507);
        this.f9730c = new ParsableByteArray();
        this.f9732e = new Object();
        this.f9733f = new RtpPacketReorderingQueue();
        this.f9736i = -9223372036854775807L;
        this.f9737j = -1;
        this.f9739l = -9223372036854775807L;
        this.f9740m = -9223372036854775807L;
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: a */
    public void mo6425a(long j, long j2) {
        synchronized (this.f9732e) {
            this.f9739l = j;
            this.f9740m = j2;
        }
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: c */
    public void mo6424c(ExtractorOutput iVar) {
        this.f9728a.mo8325d(iVar, this.f9731d);
        iVar.mo332g();
        iVar.mo333a(new SeekMap.C1491b(-9223372036854775807L, 0L));
        this.f9734g = iVar;
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: e */
    public boolean mo6423e(ExtractorInput hVar) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00c8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ca  */
    @Override // tencent.p120d5.Extractor
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int mo6422h(tencent.p120d5.ExtractorInput r17, tencent.p120d5.PositionHolder r18) {
        /*
            Method dump skipped, instructions count: 444
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p216g6.RtpExtractor.mo6422h(tencent.d5.h, tencent.d5.q):int");
    }

    @Override // tencent.p120d5.Extractor
    public void release() {
    }
}
