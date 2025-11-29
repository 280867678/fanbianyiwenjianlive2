package tencent.p370l5;

import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import tencent.p120d5.Extractor;
import tencent.p120d5.ExtractorInput;
import tencent.p120d5.ExtractorOutput;
import tencent.p676v1.C5708a;
import tencent.p679v4.ParserException;
import tencent.p774y6.C6958m0;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.l5.d */
/* loaded from: classes.dex */
public class OggExtractor implements Extractor {

    /* renamed from: a */
    public ExtractorOutput f13095a;

    /* renamed from: b */
    public StreamReader f13096b;

    /* renamed from: c */
    public boolean f13097c;

    static {
        C3033a aVar = C3033a.f13076a;
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: a */
    public void mo6425a(long j, long j2) {
        StreamReader iVar = this.f13096b;
        if (iVar != null) {
            OggPacket eVar = iVar.f13113a;
            eVar.f13098a.m7243b();
            eVar.f13099b.m736A(0);
            eVar.f13100c = -1;
            eVar.f13102e = false;
            if (j == 0) {
                iVar.mo7234e(!iVar.f13124l);
            } else if (iVar.f13120h != 0) {
                long j3 = (iVar.f13121i * j2) / 1000000;
                iVar.f13117e = j3;
                OggSeeker gVar = iVar.f13116d;
                int i = C6958m0.f26345a;
                gVar.mo7238c(j3);
                iVar.f13120h = 2;
            }
        }
    }

    @EnsuresNonNullIf(expression = {"streamReader"}, result = true)
    /* renamed from: b */
    public final boolean m7247b(ExtractorInput hVar) {
        boolean z;
        boolean z2;
        OggPageHeader fVar = new OggPageHeader();
        if (fVar.m7244a(hVar, true) && (fVar.f13104b & 2) == 2) {
            int min = Math.min(fVar.f13108f, 8);
            ParsableByteArray b0Var = new ParsableByteArray(min);
            hVar.mo8335r(b0Var.f26283a, 0, min);
            b0Var.m732E(0);
            if (b0Var.m730a() >= 5 && b0Var.m711t() == 127 && b0Var.m710u() == 1179402563) {
                this.f13096b = new FlacReader();
            } else {
                b0Var.m732E(0);
                try {
                    z = C5708a.m2929E0(1, b0Var, true);
                } catch (ParserException unused) {
                    z = false;
                }
                if (z) {
                    this.f13096b = new VorbisReader();
                } else {
                    b0Var.m732E(0);
                    int a = b0Var.m730a();
                    byte[] bArr = OpusReader.f13111o;
                    if (a < bArr.length) {
                        z2 = false;
                    } else {
                        byte[] bArr2 = new byte[bArr.length];
                        int length = bArr.length;
                        System.arraycopy(b0Var.f26283a, b0Var.f26284b, bArr2, 0, length);
                        b0Var.f26284b += length;
                        z2 = Arrays.equals(bArr2, bArr);
                    }
                    if (z2) {
                        this.f13096b = new OpusReader();
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: c */
    public void mo6424c(ExtractorOutput iVar) {
        this.f13095a = iVar;
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: e */
    public boolean mo6423e(ExtractorInput hVar) {
        try {
            return m7247b(hVar);
        } catch (ParserException unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    @Override // tencent.p120d5.Extractor
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int mo6422h(tencent.p120d5.ExtractorInput r20, tencent.p120d5.PositionHolder r21) {
        /*
            Method dump skipped, instructions count: 399
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p370l5.OggExtractor.mo6422h(tencent.d5.h, tencent.d5.q):int");
    }

    @Override // tencent.p120d5.Extractor
    public void release() {
    }
}
