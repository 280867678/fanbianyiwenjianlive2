package p063c.p118i.p119a.p120a.p154n2;

import java.nio.ByteBuffer;
import p063c.p118i.p119a.p120a.p124e2.AbstractC1751h;
import p063c.p118i.p119a.p120a.p124e2.AbstractC1753i;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.n2.d */
/* loaded from: classes.dex */
public abstract class AbstractC2299d extends AbstractC1753i<C2306j, AbstractC2307k, C2303h> implements AbstractC2302g {

    /* renamed from: n */
    private final String f9839n;

    public AbstractC2299d(String str) {
        super(new C2306j[2], new AbstractC2307k[2]);
        this.f9839n = str;
        mo7412u(1024);
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2302g
    /* renamed from: a */
    public void mo8587a(long j) {
    }

    @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1753i
    /* renamed from: v */
    public final C2306j mo7404g() {
        return new C2306j();
    }

    @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1753i
    /* renamed from: w */
    public final AbstractC2307k mo7405h() {
        return new C2300e(new AbstractC1751h.AbstractC1752a() { // from class: c.i.a.a.n2.a
            {
                AbstractC2299d.this = this;
            }

            @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1751h.AbstractC1752a
            /* renamed from: a */
            public final void mo7403a(AbstractC1751h abstractC1751h) {
                AbstractC2299d.this.mo7411r((AbstractC2307k) abstractC1751h);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1753i
    /* renamed from: x */
    public final C2303h mo7406i(Throwable th) {
        return new C2303h("Unexpected decode error", th);
    }

    /* renamed from: y */
    protected abstract AbstractC2301f mo8591y(byte[] bArr, int i, boolean z);

    @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1753i
    /* renamed from: z */
    public final C2303h mo7407j(C2306j c2306j, AbstractC2307k abstractC2307k, boolean z) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) C2427f.m11766e(c2306j.f7723c);
            abstractC2307k.mo8599o(c2306j.f7725e, mo8591y(byteBuffer.array(), byteBuffer.limit(), z), c2306j.f9842i);
            abstractC2307k.mo7378g(Integer.MIN_VALUE);
            return null;
        } catch (C2303h e) {
            return e;
        }
    }
}
