package p063c.p120j.p121a.p122a.p156n2;

import java.nio.ByteBuffer;
import p063c.p120j.p121a.p122a.p126e2.AbstractC1793h;
import p063c.p120j.p121a.p122a.p126e2.AbstractC1795i;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.n2.d */
/* loaded from: classes.dex */
public abstract class AbstractC2341d extends AbstractC1795i<C2348j, AbstractC2349k, C2345h> implements AbstractC2344g {

    /* renamed from: n */
    private final String f9873n;

    public AbstractC2341d(String str) {
        super(new C2348j[2], new AbstractC2349k[2]);
        this.f9873n = str;
        m20820u(1024);
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2344g
    /* renamed from: a */
    public void mo19028a(long j) {
    }

    @Override // p063c.p120j.p121a.p122a.p126e2.AbstractC1795i
    /* renamed from: v */
    public final C2348j mo19130g() {
        return new C2348j();
    }

    @Override // p063c.p120j.p121a.p122a.p126e2.AbstractC1795i
    /* renamed from: w */
    public final AbstractC2349k mo19129h() {
        return new C2342e(new AbstractC1793h.AbstractC1794a() { // from class: c.j.a.a.n2.a
            {
                AbstractC2341d.this = this;
            }

            @Override // p063c.p120j.p121a.p122a.p126e2.AbstractC1793h.AbstractC1794a
            /* renamed from: a */
            public final void mo19109a(AbstractC1793h abstractC1793h) {
                AbstractC2341d.this.m20823r((AbstractC2349k) abstractC1793h);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.p126e2.AbstractC1795i
    /* renamed from: x */
    public final C2345h mo19128i(Throwable th) {
        return new C2345h("Unexpected decode error", th);
    }

    /* renamed from: y */
    protected abstract AbstractC2343f mo18802y(byte[] bArr, int i, boolean z);

    @Override // p063c.p120j.p121a.p122a.p126e2.AbstractC1795i
    /* renamed from: z */
    public final C2345h mo19127j(C2348j c2348j, AbstractC2349k abstractC2349k, boolean z) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) C2469f.m18567e(c2348j.f7757c);
            abstractC2349k.m19119o(c2348j.f7759e, mo18802y(byteBuffer.array(), byteBuffer.limit(), z), c2348j.f9876i);
            abstractC2349k.m20854g(Integer.MIN_VALUE);
            return null;
        } catch (C2345h e) {
            return e;
        }
    }
}
