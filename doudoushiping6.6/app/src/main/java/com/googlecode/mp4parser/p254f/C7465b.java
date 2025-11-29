package com.googlecode.mp4parser.p254f;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;

/* renamed from: com.googlecode.mp4parser.f.b */
/* loaded from: classes4.dex */
public class C7465b implements ByteChannel {

    /* renamed from: a */
    ByteBuffer f24933a;

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public C7465b(ByteBuffer byteBuffer) {
        this.f24933a = byteBuffer;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        int remaining = byteBuffer.remaining();
        if (this.f24933a.remaining() <= 0) {
            return -1;
        }
        byteBuffer.put((ByteBuffer) this.f24933a.duplicate().limit(this.f24933a.position() + byteBuffer.remaining()));
        ByteBuffer byteBuffer2 = this.f24933a;
        byteBuffer2.position(byteBuffer2.position() + remaining);
        return remaining;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        int remaining = byteBuffer.remaining();
        this.f24933a.put(byteBuffer);
        return remaining;
    }
}
