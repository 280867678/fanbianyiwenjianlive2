package p466i;

import java.io.IOException;
import java.io.InputStream;
import p426f.p440x.p442c.C7603l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: i.p */
/* loaded from: classes2.dex */
public final class C7963p implements AbstractC7936c0 {

    /* renamed from: a */
    private final InputStream f31141a;

    /* renamed from: b */
    private final C7942d0 f31142b;

    public C7963p(InputStream inputStream, C7942d0 c7942d0) {
        C7603l.m1980e(inputStream, "input");
        C7603l.m1980e(c7942d0, "timeout");
        this.f31141a = inputStream;
        this.f31142b = c7942d0;
    }

    @Override // p466i.AbstractC7936c0
    /* renamed from: c */
    public long mo352c(C7949f c7949f, long j) {
        C7603l.m1980e(c7949f, "sink");
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0) {
            return 0L;
        }
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        try {
            this.f31142b.mo618f();
            C7973x m663g0 = c7949f.m663g0(1);
            int read = this.f31141a.read(m663g0.f31157b, m663g0.f31159d, (int) Math.min(j, 8192 - m663g0.f31159d));
            if (read != -1) {
                m663g0.f31159d += read;
                long j2 = read;
                c7949f.m668c0(c7949f.m666d0() + j2);
                return j2;
            } else if (m663g0.f31158c != m663g0.f31159d) {
                return -1L;
            } else {
                c7949f.f31110a = m663g0.m538b();
                C7975y.m531b(m663g0);
                return -1L;
            }
        } catch (AssertionError e) {
            if (!C7964q.m602e(e)) {
                throw e;
            }
            throw new IOException(e);
        }
    }

    @Override // p466i.AbstractC7936c0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f31141a.close();
    }

    @Override // p466i.AbstractC7936c0
    /* renamed from: f */
    public C7942d0 mo552f() {
        return this.f31142b;
    }

    public String toString() {
        return "source(" + this.f31141a + ')';
    }
}
