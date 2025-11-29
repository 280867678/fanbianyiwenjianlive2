package p466i;

import java.io.OutputStream;
import p426f.p440x.p442c.C7603l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: i.u */
/* loaded from: classes2.dex */
public final class C7969u implements AbstractC7932a0 {

    /* renamed from: a */
    private final OutputStream f31147a;

    /* renamed from: b */
    private final C7942d0 f31148b;

    public C7969u(OutputStream outputStream, C7942d0 c7942d0) {
        C7603l.m1980e(outputStream, "out");
        C7603l.m1980e(c7942d0, "timeout");
        this.f31147a = outputStream;
        this.f31148b = c7942d0;
    }

    @Override // p466i.AbstractC7932a0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f31147a.close();
    }

    @Override // p466i.AbstractC7932a0
    /* renamed from: f */
    public C7942d0 mo570f() {
        return this.f31148b;
    }

    @Override // p466i.AbstractC7932a0, java.io.Flushable
    public void flush() {
        this.f31147a.flush();
    }

    @Override // p466i.AbstractC7932a0
    /* renamed from: q */
    public void mo566q(C7949f c7949f, long j) {
        C7603l.m1980e(c7949f, "source");
        C7935c.m729b(c7949f.m666d0(), 0L, j);
        while (j > 0) {
            this.f31148b.mo618f();
            C7973x c7973x = c7949f.f31110a;
            C7603l.m1982c(c7973x);
            int min = (int) Math.min(j, c7973x.f31159d - c7973x.f31158c);
            this.f31147a.write(c7973x.f31157b, c7973x.f31158c, min);
            c7973x.f31158c += min;
            long j2 = min;
            j -= j2;
            c7949f.m668c0(c7949f.m666d0() - j2);
            if (c7973x.f31158c == c7973x.f31159d) {
                c7949f.f31110a = c7973x.m538b();
                C7975y.m531b(c7973x);
            }
        }
    }

    public String toString() {
        return "sink(" + this.f31147a + ')';
    }
}
