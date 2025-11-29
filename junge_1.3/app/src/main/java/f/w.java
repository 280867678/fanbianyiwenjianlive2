package f;

import java.io.Closeable;
import java.io.Flushable;

/* loaded from: classes.dex */
public interface w extends Closeable, Flushable {
    z b();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void d(e eVar, long j);

    void flush();
}
