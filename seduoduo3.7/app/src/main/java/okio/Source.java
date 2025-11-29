package okio;

import java.io.Closeable;
import java.io.IOException;

/* loaded from: classes3.dex */
public interface Source extends Closeable {
    /* renamed from: c */
    long mo225c(Buffer buffer, long j) throws IOException;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close() throws IOException;

    /* renamed from: l */
    Timeout mo2428l();
}
