package p063c.p120j.p121a.p122a.p153m2.p155v0;

import com.google.android.exoplayer2.upstream.AbstractC4649o;
import com.google.android.exoplayer2.upstream.C4653r;
import java.util.Arrays;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.m2.v0.k */
/* loaded from: classes.dex */
public abstract class AbstractC2315k extends AbstractC2306e {

    /* renamed from: j */
    private byte[] f9763j;

    /* renamed from: k */
    private volatile boolean f9764k;

    public AbstractC2315k(AbstractC4649o abstractC4649o, C4653r c4653r, int i, C2545v0 c2545v0, int i2, Object obj, byte[] bArr) {
        super(abstractC4649o, c4653r, i, c2545v0, i2, obj, -9223372036854775807L, -9223372036854775807L);
        AbstractC2315k abstractC2315k;
        byte[] bArr2;
        if (bArr == null) {
            bArr2 = C2500p0.f10505f;
            abstractC2315k = this;
        } else {
            abstractC2315k = this;
            bArr2 = bArr;
        }
        abstractC2315k.f9763j = bArr2;
    }

    /* renamed from: i */
    private void m19205i(int i) {
        byte[] bArr = this.f9763j;
        if (bArr.length < i + 16384) {
            this.f9763j = Arrays.copyOf(bArr, bArr.length + 16384);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4590e
    /* renamed from: a */
    public final void mo12109a() {
        try {
            this.f9726i.mo7986a(this.f9719b);
            int i = 0;
            int i2 = 0;
            while (i != -1 && !this.f9764k) {
                m19205i(i2);
                i = this.f9726i.read(this.f9763j, i2, 16384);
                if (i != -1) {
                    i2 += i;
                }
            }
            if (!this.f9764k) {
                mo12893g(this.f9763j, i2);
            }
        } finally {
            C2500p0.m18386m(this.f9726i);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4590e
    /* renamed from: c */
    public final void mo12107c() {
        this.f9764k = true;
    }

    /* renamed from: g */
    protected abstract void mo12893g(byte[] bArr, int i);

    /* renamed from: h */
    public byte[] m19206h() {
        return this.f9763j;
    }
}
