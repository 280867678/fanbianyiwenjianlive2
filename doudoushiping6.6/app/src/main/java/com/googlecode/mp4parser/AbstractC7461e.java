package com.googlecode.mp4parser;

import java.io.Closeable;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* renamed from: com.googlecode.mp4parser.e */
/* loaded from: classes4.dex */
public interface AbstractC7461e extends Closeable {
    /* renamed from: a */
    int mo45078a(ByteBuffer byteBuffer) throws IOException;

    /* renamed from: a */
    long mo45082a() throws IOException;

    /* renamed from: a */
    long mo45079a(long j, long j2, WritableByteChannel writableByteChannel) throws IOException;

    /* renamed from: a */
    ByteBuffer mo45080a(long j, long j2) throws IOException;

    /* renamed from: a */
    void mo45081a(long j) throws IOException;

    /* renamed from: b */
    long mo45077b() throws IOException;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close() throws IOException;
}
