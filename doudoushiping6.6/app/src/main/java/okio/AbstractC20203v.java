package okio;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;

/* renamed from: okio.v */
/* loaded from: classes3.dex */
public interface AbstractC20203v extends Closeable, Flushable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close() throws IOException;

    void flush() throws IOException;

    C20205x timeout();

    void write(C20173c cVar, long j) throws IOException;
}
