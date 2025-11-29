package p462d;

import java.io.Closeable;
import java.io.IOException;

/* renamed from: d.s */
/* loaded from: classes2.dex */
public interface Source extends Closeable {
    /* renamed from: a */
    long mo184a(Buffer cVar, long j) throws IOException;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close() throws IOException;

    Timeout timeout();
}
