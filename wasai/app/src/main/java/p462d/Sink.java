package p462d;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;

/* renamed from: d.r */
/* loaded from: classes2.dex */
public interface Sink extends Closeable, Flushable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close() throws IOException;

    void flush() throws IOException;

    Timeout timeout();

    void write(Buffer cVar, long j) throws IOException;
}
