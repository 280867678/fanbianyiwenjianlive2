package p460i;

import java.io.IOException;
import java.io.InputStream;
import p421f.p435x.p437c.C7261l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: i.o */
/* loaded from: classes2.dex */
public final class C7596o implements AbstractC7570b0 {

    /* renamed from: a */
    private final InputStream f30269a;

    /* renamed from: b */
    private final C7572c0 f30270b;

    public C7596o(InputStream inputStream, C7572c0 c7572c0) {
        C7261l.m1863e(inputStream, "input");
        C7261l.m1863e(c7572c0, "timeout");
        this.f30269a = inputStream;
        this.f30270b = c7572c0;
    }

    @Override // p460i.AbstractC7570b0
    /* renamed from: c */
    public long mo320c(C7584f c7584f, long j) {
        C7261l.m1863e(c7584f, "sink");
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0) {
            return 0L;
        }
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        try {
            this.f30270b.mo582f();
            C7606w m623a0 = c7584f.m623a0(1);
            int read = this.f30269a.read(m623a0.f30285b, m623a0.f30287d, (int) Math.min(j, 8192 - m623a0.f30287d));
            if (read != -1) {
                m623a0.f30287d += read;
                long j2 = read;
                c7584f.m627R(c7584f.m626X() + j2);
                return j2;
            } else if (m623a0.f30286c != m623a0.f30287d) {
                return -1L;
            } else {
                c7584f.f30248a = m623a0.m507b();
                C7608x.m501b(m623a0);
                return -1L;
            }
        } catch (AssertionError e) {
            if (!C7597p.m567e(e)) {
                throw e;
            }
            throw new IOException(e);
        }
    }

    @Override // p460i.AbstractC7570b0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f30269a.close();
    }

    @Override // p460i.AbstractC7570b0
    /* renamed from: f */
    public C7572c0 mo522f() {
        return this.f30270b;
    }

    public String toString() {
        return "source(" + this.f30269a + ')';
    }
}
