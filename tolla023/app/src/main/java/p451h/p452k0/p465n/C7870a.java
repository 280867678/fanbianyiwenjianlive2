package p451h.p452k0.p465n;

import java.io.Closeable;
import java.util.zip.Deflater;
import p426f.p440x.p442c.C7603l;
import p466i.AbstractC7932a0;
import p466i.C7949f;
import p466i.C7955i;
import p466i.C7957j;

/* renamed from: h.k0.n.a */
/* loaded from: classes2.dex */
public final class C7870a implements Closeable {

    /* renamed from: a */
    private final C7949f f30880a;

    /* renamed from: b */
    private final Deflater f30881b;

    /* renamed from: c */
    private final C7957j f30882c;

    /* renamed from: d */
    private final boolean f30883d;

    public C7870a(boolean z) {
        this.f30883d = z;
        C7949f c7949f = new C7949f();
        this.f30880a = c7949f;
        Deflater deflater = new Deflater(-1, true);
        this.f30881b = deflater;
        this.f30882c = new C7957j((AbstractC7932a0) c7949f, deflater);
    }

    /* renamed from: d */
    private final boolean m962d(C7949f c7949f, C7955i c7955i) {
        return c7949f.m679N(c7949f.m666d0() - c7955i.m635s(), c7955i);
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [i.f$a, java.lang.Throwable, java.lang.Object] */
    /* renamed from: b */
    public final void m963b(C7949f c7949f) {
        C7955i c7955i;
        C7603l.m1980e(c7949f, "buffer");
        if (this.f30880a.m666d0() == 0) {
            if (this.f30883d) {
                this.f30881b.reset();
            }
            this.f30882c.mo566q(c7949f, c7949f.m666d0());
            this.f30882c.flush();
            C7949f c7949f2 = this.f30880a;
            c7955i = C7871b.f30884a;
            if (m962d(c7949f2, c7955i)) {
                th = 0;
                try {
                    C7949f.m675R(this.f30880a, th, 1, th).m647d(this.f30880a.m666d0() - 4);
                } finally {
                }
            } else {
                this.f30880a.writeByte(0);
            }
            C7949f c7949f3 = this.f30880a;
            c7949f.mo566q(c7949f3, c7949f3.m666d0());
            return;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f30882c.close();
    }
}
