package okio;

import java.io.Closeable;
import java.io.IOException;

/* renamed from: okio.w */
/* loaded from: classes3.dex */
public interface AbstractC20204w extends Closeable {
    /* renamed from: b */
    long mo345b(C20173c cVar, long j) throws IOException;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close() throws IOException;

    C20205x timeout();
}
