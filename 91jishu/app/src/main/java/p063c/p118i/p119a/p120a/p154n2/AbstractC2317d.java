package p063c.p118i.p119a.p120a.p154n2;

import java.nio.ByteBuffer;
import p063c.p118i.p119a.p120a.p124e2.AbstractC1769h;
import p063c.p118i.p119a.p120a.p124e2.AbstractC1771i;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.n2.d */
/* loaded from: classes.dex */
public abstract class AbstractC2317d extends AbstractC1771i<C2324j, AbstractC2325k, C2321h> implements AbstractC2320g {

    /* renamed from: n */
    private final String f9845n;

    public AbstractC2317d(String str) {
        super(new C2324j[2], new AbstractC2325k[2]);
        this.f9845n = str;
        m19813u(1024);
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2320g
    /* renamed from: a */
    public void mo18021a(long j) {
    }

    @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1771i
    /* renamed from: v */
    public final C2324j mo18123g() {
        return new C2324j();
    }

    @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1771i
    /* renamed from: w */
    public final AbstractC2325k mo18122h() {
        return new C2318e(new AbstractC1769h.AbstractC1770a() { // from class: c.i.a.a.n2.a
            {
                AbstractC2317d.this = this;
            }

            @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1769h.AbstractC1770a
            /* renamed from: a */
            public final void mo18102a(AbstractC1769h abstractC1769h) {
                AbstractC2317d.this.m19816r((AbstractC2325k) abstractC1769h);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1771i
    /* renamed from: x */
    public final C2321h mo18121i(Throwable th) {
        return new C2321h("Unexpected decode error", th);
    }

    /* renamed from: y */
    protected abstract AbstractC2319f mo17795y(byte[] bArr, int i, boolean z);

    @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1771i
    /* renamed from: z */
    public final C2321h mo18120j(C2324j c2324j, AbstractC2325k abstractC2325k, boolean z) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) C2445f.m17560e(c2324j.f7729c);
            abstractC2325k.m18112o(c2324j.f7731e, mo17795y(byteBuffer.array(), byteBuffer.limit(), z), c2324j.f9848i);
            abstractC2325k.m19847g(Integer.MIN_VALUE);
            return null;
        } catch (C2321h e) {
            return e;
        }
    }
}
