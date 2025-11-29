package p063c.p118i.p119a.p120a.p129i2.p132g0;

import com.just.agentweb.WebIndicator;
import java.util.Collections;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p122c2.C1686k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0;
import p063c.p118i.p119a.p120a.p129i2.p132g0.AbstractC1874e;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;

/* renamed from: c.i.a.a.i2.g0.b */
/* loaded from: classes.dex */
final class C1871b extends AbstractC1874e {

    /* renamed from: b */
    private static final int[] f8083b = {5512, 11025, 22050, 44100};

    /* renamed from: c */
    private boolean f8084c;

    /* renamed from: d */
    private boolean f8085d;

    /* renamed from: e */
    private int f8086e;

    public C1871b(AbstractC1849b0 abstractC1849b0) {
        super(abstractC1849b0);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p132g0.AbstractC1874e
    /* renamed from: b */
    protected boolean mo7656b(C2419b0 c2419b0) {
        C2503v0.C2505b mo9077f0;
        if (!this.f8084c) {
            int mo8853D = c2419b0.mo8853D();
            int i = (mo8853D >> 4) & 15;
            this.f8086e = i;
            if (i == 2) {
                mo9077f0 = new C2503v0.C2505b().mo9076e0("audio/mpeg").mo9053H(1).mo9077f0(f8083b[(mo8853D >> 2) & 3]);
            } else if (i == 7 || i == 8) {
                mo9077f0 = new C2503v0.C2505b().mo9076e0(i == 7 ? "audio/g711-alaw" : "audio/g711-mlaw").mo9053H(1).mo9077f0(WebIndicator.MAX_UNIFORM_SPEED_DURATION);
            } else {
                if (i != 10) {
                    int i2 = this.f8086e;
                    StringBuilder sb = new StringBuilder(39);
                    sb.append("Audio format not supported: ");
                    sb.append(i2);
                    throw new AbstractC1874e.C1875a(sb.toString());
                }
                this.f8084c = true;
            }
            this.f8107a.mo7626e(mo9077f0.mo9050E());
            this.f8085d = true;
            this.f8084c = true;
        } else {
            c2419b0.mo8866Q(1);
        }
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p132g0.AbstractC1874e
    /* renamed from: c */
    protected boolean mo7657c(C2419b0 c2419b0, long j) {
        if (this.f8086e == 2) {
            int mo8867a = c2419b0.mo8867a();
            this.f8107a.mo7624c(c2419b0, mo8867a);
            this.f8107a.mo7625d(j, 1, mo8867a, 0, null);
            return true;
        }
        int mo8853D = c2419b0.mo8853D();
        if (mo8853D != 0 || this.f8085d) {
            if (this.f8086e == 10 && mo8853D != 1) {
                return false;
            }
            int mo8867a2 = c2419b0.mo8867a();
            this.f8107a.mo7624c(c2419b0, mo8867a2);
            this.f8107a.mo7625d(j, 1, mo8867a2, 0, null);
            return true;
        }
        int mo8867a3 = c2419b0.mo8867a();
        byte[] bArr = new byte[mo8867a3];
        c2419b0.mo8876j(bArr, 0, mo8867a3);
        C1686k.C1688b m8128g = C1686k.m8128g(bArr);
        this.f8107a.mo7626e(new C2503v0.C2505b().mo9076e0("audio/mp4a-latm").mo9054I(m8128g.f7484c).mo9053H(m8128g.f7483b).mo9077f0(m8128g.f7482a).mo9065T(Collections.singletonList(bArr)).mo9050E());
        this.f8085d = true;
        return false;
    }
}
