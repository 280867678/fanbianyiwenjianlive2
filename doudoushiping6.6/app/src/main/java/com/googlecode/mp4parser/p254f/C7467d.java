package com.googlecode.mp4parser.p254f;

import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;

/* renamed from: com.googlecode.mp4parser.f.d */
/* loaded from: classes4.dex */
public class C7467d {

    /* renamed from: a */
    private static ByteBuffer f24934a = ByteBuffer.allocate(0).asReadOnlyBuffer();

    /* renamed from: a */
    public static void m45136a(ReadableByteChannel readableByteChannel, ByteBuffer byteBuffer) throws IOException {
        m45135a(readableByteChannel, byteBuffer, byteBuffer.remaining());
    }

    /* renamed from: a */
    public static int m45135a(ReadableByteChannel readableByteChannel, ByteBuffer byteBuffer, int i) throws IOException {
        int read;
        int i2 = 0;
        do {
            read = readableByteChannel.read(byteBuffer);
            if (-1 == read) {
                break;
            }
            i2 += read;
        } while (i2 != i);
        if (read != -1) {
            return i2;
        }
        throw new EOFException("End of file. No more boxes.");
    }
}
