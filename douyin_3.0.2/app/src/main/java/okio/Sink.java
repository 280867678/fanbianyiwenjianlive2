package okio;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;

/* renamed from: okio.w */
/* loaded from: classes2.dex */
public interface Sink extends Closeable, Flushable {
    /* renamed from: a */
    C6540y mo616a();

    /* renamed from: a_ */
    void mo615a_(C6525c cVar, long j) throws IOException;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close() throws IOException;

    void flush() throws IOException;
}
