package p462i;

import java.io.IOException;
import java.io.InputStream;
import p423f.p437x.p439c.C7234l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: i.o */
/* loaded from: classes2.dex */
public final class C7569o implements AbstractC7543b0 {

    /* renamed from: a */
    private final InputStream f27420a;

    /* renamed from: b */
    private final C7545c0 f27421b;

    public C7569o(InputStream inputStream, C7545c0 c7545c0) {
        C7234l.m30617e(inputStream, "input");
        C7234l.m30617e(c7545c0, "timeout");
        this.f27420a = inputStream;
        this.f27421b = c7545c0;
    }

    @Override // p462i.AbstractC7543b0
    /* renamed from: c */
    public long mo25333c(C7557f c7557f, long j) {
        C7234l.m30617e(c7557f, "sink");
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0) {
            return 0L;
        }
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        try {
            this.f27421b.mo25955f();
            C7579w mo25991a0 = c7557f.mo25991a0(1);
            int read = this.f27420a.read(mo25991a0.f27436b, mo25991a0.f27438d, (int) Math.min(j, 8192 - mo25991a0.f27438d));
            if (read != -1) {
                mo25991a0.f27438d += read;
                long j2 = read;
                c7557f.mo25986R(c7557f.mo25987X() + j2);
                return j2;
            } else if (mo25991a0.f27437c != mo25991a0.f27438d) {
                return -1L;
            } else {
                c7557f.f27399a = mo25991a0.mo26117b();
                C7581x.m32267b(mo25991a0);
                return -1L;
            }
        } catch (AssertionError e) {
            if (!C7570p.m32195e(e)) {
                throw e;
            }
            throw new IOException(e);
        }
    }

    @Override // p462i.AbstractC7543b0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f27420a.close();
    }

    @Override // p462i.AbstractC7543b0
    /* renamed from: f */
    public C7545c0 mo25334f() {
        return this.f27421b;
    }

    public String toString() {
        return "source(" + this.f27420a + ')';
    }
}
