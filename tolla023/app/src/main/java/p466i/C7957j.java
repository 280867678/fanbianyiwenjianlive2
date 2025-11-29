package p466i;

import java.util.zip.Deflater;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import p426f.p440x.p442c.C7603l;

/* renamed from: i.j */
/* loaded from: classes2.dex */
public final class C7957j implements AbstractC7932a0 {

    /* renamed from: a */
    private boolean f31126a;

    /* renamed from: b */
    private final AbstractC7953g f31127b;

    /* renamed from: c */
    private final Deflater f31128c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C7957j(AbstractC7932a0 abstractC7932a0, Deflater deflater) {
        this(C7964q.m604c(abstractC7932a0), deflater);
        C7603l.m1980e(abstractC7932a0, "sink");
        C7603l.m1980e(deflater, "deflater");
    }

    public C7957j(AbstractC7953g abstractC7953g, Deflater deflater) {
        C7603l.m1980e(abstractC7953g, "sink");
        C7603l.m1980e(deflater, "deflater");
        this.f31127b = abstractC7953g;
        this.f31128c = deflater;
    }

    @IgnoreJRERequirement
    /* renamed from: b */
    private final void m626b(boolean z) {
        C7973x m663g0;
        C7949f mo553e = this.f31127b.mo553e();
        while (true) {
            m663g0 = mo553e.m663g0(1);
            Deflater deflater = this.f31128c;
            byte[] bArr = m663g0.f31157b;
            int i = m663g0.f31159d;
            int i2 = 8192 - i;
            int deflate = z ? deflater.deflate(bArr, i, i2, 2) : deflater.deflate(bArr, i, i2);
            if (deflate > 0) {
                m663g0.f31159d += deflate;
                mo553e.m668c0(mo553e.m666d0() + deflate);
                this.f31127b.mo568k();
            } else if (this.f31128c.needsInput()) {
                break;
            }
        }
        if (m663g0.f31158c == m663g0.f31159d) {
            mo553e.f31110a = m663g0.m538b();
            C7975y.m531b(m663g0);
        }
    }

    @Override // p466i.AbstractC7932a0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f31126a) {
            return;
        }
        Throwable th = null;
        try {
            m625d();
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            this.f31128c.end();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        try {
            this.f31127b.close();
        } catch (Throwable th4) {
            if (th == null) {
                th = th4;
            }
        }
        this.f31126a = true;
        if (th != null) {
            throw th;
        }
    }

    /* renamed from: d */
    public final void m625d() {
        this.f31128c.finish();
        m626b(false);
    }

    @Override // p466i.AbstractC7932a0
    /* renamed from: f */
    public C7942d0 mo570f() {
        return this.f31127b.mo570f();
    }

    @Override // p466i.AbstractC7932a0, java.io.Flushable
    public void flush() {
        m626b(true);
        this.f31127b.flush();
    }

    @Override // p466i.AbstractC7932a0
    /* renamed from: q */
    public void mo566q(C7949f c7949f, long j) {
        C7603l.m1980e(c7949f, "source");
        C7935c.m729b(c7949f.m666d0(), 0L, j);
        while (j > 0) {
            C7973x c7973x = c7949f.f31110a;
            C7603l.m1982c(c7973x);
            int min = (int) Math.min(j, c7973x.f31159d - c7973x.f31158c);
            this.f31128c.setInput(c7973x.f31157b, c7973x.f31158c, min);
            m626b(false);
            long j2 = min;
            c7949f.m668c0(c7949f.m666d0() - j2);
            int i = c7973x.f31158c + min;
            c7973x.f31158c = i;
            if (i == c7973x.f31159d) {
                c7949f.f31110a = c7973x.m538b();
                C7975y.m531b(c7973x);
            }
            j -= j2;
        }
    }

    public String toString() {
        return "DeflaterSink(" + this.f31127b + ')';
    }
}
