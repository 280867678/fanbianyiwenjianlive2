package p063c.p118i.p119a.p120a.p151m2.p153v0;

import com.google.android.exoplayer2.upstream.AbstractC4554o;
import com.google.android.exoplayer2.upstream.C4558r;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.m2.v0.k */
/* loaded from: classes.dex */
public abstract class AbstractC2273k extends AbstractC2264e {

    /* renamed from: j */
    private byte[] f9729j;

    /* renamed from: k */
    private volatile boolean f9730k;

    public AbstractC2273k(AbstractC4554o abstractC4554o, C4558r c4558r, int i, C2503v0 c2503v0, int i2, Object obj, byte[] bArr) {
        super(abstractC4554o, c4558r, i, c2503v0, i2, obj, -9223372036854775807L, -9223372036854775807L);
        AbstractC2273k abstractC2273k;
        byte[] bArr2;
        if (bArr == null) {
            bArr2 = C2458p0.f10471f;
            abstractC2273k = this;
        } else {
            abstractC2273k = this;
            bArr2 = bArr;
        }
        abstractC2273k.f9729j = bArr2;
    }

    /* renamed from: i */
    private void m10944i(int i) {
        byte[] bArr = this.f9729j;
        if (bArr.length < i + 16384) {
            this.f9729j = Arrays.copyOf(bArr, bArr.length + 16384);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4495e
    /* renamed from: a */
    public final void mo8367a() {
        try {
            this.f9692i.mo7588a(this.f9685b);
            int i = 0;
            int i2 = 0;
            while (i != -1 && !this.f9730k) {
                m10944i(i2);
                i = this.f9692i.read(this.f9729j, i2, 16384);
                if (i != -1) {
                    i2 += i;
                }
            }
            if (!this.f9730k) {
                mo8528g(this.f9729j, i2);
            }
        } finally {
            C2458p0.m11970m(this.f9692i);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4495e
    /* renamed from: c */
    public final void mo8369c() {
        this.f9730k = true;
    }

    /* renamed from: g */
    protected abstract void mo8528g(byte[] bArr, int i);

    /* renamed from: h */
    public byte[] mo8529h() {
        return this.f9729j;
    }
}
