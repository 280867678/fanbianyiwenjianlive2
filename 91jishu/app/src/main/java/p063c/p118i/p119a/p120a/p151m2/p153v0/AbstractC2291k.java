package p063c.p118i.p119a.p120a.p151m2.p153v0;

import com.google.android.exoplayer2.upstream.AbstractC4576o;
import com.google.android.exoplayer2.upstream.C4580r;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.m2.v0.k */
/* loaded from: classes.dex */
public abstract class AbstractC2291k extends AbstractC2282e {

    /* renamed from: j */
    private byte[] f9735j;

    /* renamed from: k */
    private volatile boolean f9736k;

    public AbstractC2291k(AbstractC4576o abstractC4576o, C4580r c4580r, int i, C2521v0 c2521v0, int i2, Object obj, byte[] bArr) {
        super(abstractC4576o, c4580r, i, c2521v0, i2, obj, -9223372036854775807L, -9223372036854775807L);
        AbstractC2291k abstractC2291k;
        byte[] bArr2;
        if (bArr == null) {
            bArr2 = C2476p0.f10477f;
            abstractC2291k = this;
        } else {
            abstractC2291k = this;
            bArr2 = bArr;
        }
        abstractC2291k.f9735j = bArr2;
    }

    /* renamed from: i */
    private void m18198i(int i) {
        byte[] bArr = this.f9735j;
        if (bArr.length < i + 16384) {
            this.f9735j = Arrays.copyOf(bArr, bArr.length + 16384);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4517e
    /* renamed from: a */
    public final void mo11199a() {
        try {
            this.f9698i.mo7225a(this.f9691b);
            int i = 0;
            int i2 = 0;
            while (i != -1 && !this.f9736k) {
                m18198i(i2);
                i = this.f9698i.read(this.f9735j, i2, 16384);
                if (i != -1) {
                    i2 += i;
                }
            }
            if (!this.f9736k) {
                mo11983g(this.f9735j, i2);
            }
        } finally {
            C2476p0.m17379m(this.f9698i);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4517e
    /* renamed from: c */
    public final void mo11197c() {
        this.f9736k = true;
    }

    /* renamed from: g */
    protected abstract void mo11983g(byte[] bArr, int i);

    /* renamed from: h */
    public byte[] m18199h() {
        return this.f9735j;
    }
}
