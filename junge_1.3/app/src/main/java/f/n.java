package f;

import b.b.a.a.a;
import d.j.b.d;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class n implements y {

    /* renamed from: b  reason: collision with root package name */
    public final InputStream f3454b;

    /* renamed from: c  reason: collision with root package name */
    public final z f3455c;

    public n(InputStream inputStream, z zVar) {
        d.d(inputStream, "input");
        d.d(zVar, "timeout");
        this.f3454b = inputStream;
        this.f3455c = zVar;
    }

    @Override // f.y
    public z b() {
        return this.f3455c;
    }

    @Override // f.y, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f3454b.close();
    }

    @Override // f.y
    public long g(e eVar, long j) {
        d.d(eVar, "sink");
        if (j == 0) {
            return 0L;
        }
        if (j >= 0) {
            try {
                this.f3455c.f();
                t I = eVar.I(1);
                int read = this.f3454b.read(I.f3468a, I.f3470c, (int) Math.min(j, 8192 - I.f3470c));
                if (read != -1) {
                    I.f3470c += read;
                    long j2 = read;
                    eVar.f3436c += j2;
                    return j2;
                } else if (I.f3469b != I.f3470c) {
                    return -1L;
                } else {
                    eVar.f3435b = I.a();
                    u.a(I);
                    return -1L;
                }
            } catch (AssertionError e2) {
                if (a.B(e2)) {
                    throw new IOException(e2);
                }
                throw e2;
            }
        } else {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
    }

    public String toString() {
        StringBuilder i = b.a.a.a.a.i("source(");
        i.append(this.f3454b);
        i.append(')');
        return i.toString();
    }
}
