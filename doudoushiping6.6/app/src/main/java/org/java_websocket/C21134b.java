package org.java_websocket;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.SocketChannel;

/* renamed from: org.java_websocket.b */
/* loaded from: classes.dex */
public class C21134b implements AbstractC21180k {

    /* renamed from: a */
    private final ByteChannel f65625a;

    public C21134b(ByteChannel byteChannel) {
        this.f65625a = byteChannel;
    }

    public C21134b(AbstractC21180k kVar) {
        this.f65625a = kVar;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        return this.f65625a.read(byteBuffer);
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.f65625a.isOpen();
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f65625a.close();
    }

    public int write(ByteBuffer byteBuffer) throws IOException {
        return this.f65625a.write(byteBuffer);
    }

    @Override // org.java_websocket.AbstractC21180k
    /* renamed from: a */
    public boolean mo2578a() {
        ByteChannel byteChannel = this.f65625a;
        return (byteChannel instanceof AbstractC21180k) && ((AbstractC21180k) byteChannel).mo2578a();
    }

    @Override // org.java_websocket.AbstractC21180k
    /* renamed from: b */
    public void mo2576b() throws IOException {
        ByteChannel byteChannel = this.f65625a;
        if (byteChannel instanceof AbstractC21180k) {
            ((AbstractC21180k) byteChannel).mo2576b();
        }
    }

    @Override // org.java_websocket.AbstractC21180k
    /* renamed from: c */
    public boolean mo2575c() {
        ByteChannel byteChannel = this.f65625a;
        return (byteChannel instanceof AbstractC21180k) && ((AbstractC21180k) byteChannel).mo2575c();
    }

    @Override // org.java_websocket.AbstractC21180k
    /* renamed from: a */
    public int mo2577a(ByteBuffer byteBuffer) throws IOException {
        ByteChannel byteChannel = this.f65625a;
        if (byteChannel instanceof AbstractC21180k) {
            return ((AbstractC21180k) byteChannel).mo2577a(byteBuffer);
        }
        return 0;
    }

    @Override // org.java_websocket.AbstractC21180k
    /* renamed from: d */
    public boolean mo2574d() {
        ByteChannel byteChannel = this.f65625a;
        if (byteChannel instanceof SocketChannel) {
            return ((SocketChannel) byteChannel).isBlocking();
        }
        if (byteChannel instanceof AbstractC21180k) {
            return ((AbstractC21180k) byteChannel).mo2574d();
        }
        return false;
    }
}
