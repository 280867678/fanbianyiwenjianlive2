package p460i;

import java.io.OutputStream;
import p421f.p435x.p437c.C7261l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: i.t */
/* loaded from: classes2.dex */
public final class C7602t implements AbstractC7610z {

    /* renamed from: a */
    private final OutputStream f30275a;

    /* renamed from: b */
    private final C7572c0 f30276b;

    public C7602t(OutputStream outputStream, C7572c0 c7572c0) {
        C7261l.m1863e(outputStream, "out");
        C7261l.m1863e(c7572c0, "timeout");
        this.f30275a = outputStream;
        this.f30276b = c7572c0;
    }

    @Override // p460i.AbstractC7610z, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f30275a.close();
    }

    @Override // p460i.AbstractC7610z
    /* renamed from: f */
    public C7572c0 mo485f() {
        return this.f30276b;
    }

    @Override // p460i.AbstractC7610z, java.io.Flushable
    public void flush() {
        this.f30275a.flush();
    }

    @Override // p460i.AbstractC7610z
    /* renamed from: o */
    public void mo484o(C7584f c7584f, long j) {
        C7261l.m1863e(c7584f, "source");
        C7571c.m684b(c7584f.m626X(), 0L, j);
        while (j > 0) {
            this.f30276b.mo582f();
            C7606w c7606w = c7584f.f30248a;
            C7261l.m1865c(c7606w);
            int min = (int) Math.min(j, c7606w.f30287d - c7606w.f30286c);
            this.f30275a.write(c7606w.f30285b, c7606w.f30286c, min);
            c7606w.f30286c += min;
            long j2 = min;
            j -= j2;
            c7584f.m627R(c7584f.m626X() - j2);
            if (c7606w.f30286c == c7606w.f30287d) {
                c7584f.f30248a = c7606w.m507b();
                C7608x.m501b(c7606w);
            }
        }
    }

    public String toString() {
        return "sink(" + this.f30275a + ')';
    }
}
