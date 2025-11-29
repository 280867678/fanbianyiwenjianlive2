package com.eclipsesource.p057v8;

import java.io.Closeable;

/* renamed from: com.eclipsesource.v8.Releasable */
public interface Releasable extends Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void release();
}
