package p451h.p452k0.p465n;

import java.io.Closeable;
import java.util.zip.Inflater;
import p426f.p440x.p442c.C7603l;
import p466i.AbstractC7936c0;
import p466i.C7949f;
import p466i.C7962o;

/* renamed from: h.k0.n.c */
/* loaded from: classes2.dex */
public final class C7872c implements Closeable {

    /* renamed from: a */
    private final C7949f f30885a;

    /* renamed from: b */
    private final Inflater f30886b;

    /* renamed from: c */
    private final C7962o f30887c;

    /* renamed from: d */
    private final boolean f30888d;

    public C7872c(boolean z) {
        this.f30888d = z;
        C7949f c7949f = new C7949f();
        this.f30885a = c7949f;
        Inflater inflater = new Inflater(true);
        this.f30886b = inflater;
        this.f30887c = new C7962o((AbstractC7936c0) c7949f, inflater);
    }

    /* renamed from: b */
    public final void m960b(C7949f c7949f) {
        C7603l.m1980e(c7949f, "buffer");
        if (this.f30885a.m666d0() == 0) {
            if (this.f30888d) {
                this.f30886b.reset();
            }
            this.f30885a.mo565r(c7949f);
            this.f30885a.writeInt(65535);
            long bytesRead = this.f30886b.getBytesRead() + this.f30885a.m666d0();
            do {
                this.f30887c.m609b(c7949f, Long.MAX_VALUE);
            } while (this.f30886b.getBytesRead() < bytesRead);
            return;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f30887c.close();
    }
}
