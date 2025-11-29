package com.mixpanel.android.java_websocket;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.SocketChannel;
import javax.net.ssl.SSLException;

/* renamed from: com.mixpanel.android.java_websocket.a */
/* loaded from: classes4.dex */
public class C8285a implements AbstractC8316g {

    /* renamed from: a */
    private final ByteChannel f26569a;

    public C8285a(ByteChannel byteChannel) {
        this.f26569a = byteChannel;
    }

    public C8285a(AbstractC8316g gVar) {
        this.f26569a = gVar;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        return this.f26569a.read(byteBuffer);
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.f26569a.isOpen();
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f26569a.close();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        return this.f26569a.write(byteBuffer);
    }

    @Override // com.mixpanel.android.java_websocket.AbstractC8316g
    /* renamed from: a */
    public boolean mo43082a() {
        ByteChannel byteChannel = this.f26569a;
        if (byteChannel instanceof AbstractC8316g) {
            return ((AbstractC8316g) byteChannel).mo43082a();
        }
        return false;
    }

    @Override // com.mixpanel.android.java_websocket.AbstractC8316g
    /* renamed from: b */
    public void mo43080b() throws IOException {
        ByteChannel byteChannel = this.f26569a;
        if (byteChannel instanceof AbstractC8316g) {
            ((AbstractC8316g) byteChannel).mo43080b();
        }
    }

    @Override // com.mixpanel.android.java_websocket.AbstractC8316g
    /* renamed from: c */
    public boolean mo43079c() {
        ByteChannel byteChannel = this.f26569a;
        if (byteChannel instanceof AbstractC8316g) {
            return ((AbstractC8316g) byteChannel).mo43079c();
        }
        return false;
    }

    @Override // com.mixpanel.android.java_websocket.AbstractC8316g
    /* renamed from: a */
    public int mo43081a(ByteBuffer byteBuffer) throws SSLException {
        ByteChannel byteChannel = this.f26569a;
        if (byteChannel instanceof AbstractC8316g) {
            return ((AbstractC8316g) byteChannel).mo43081a(byteBuffer);
        }
        return 0;
    }

    @Override // com.mixpanel.android.java_websocket.AbstractC8316g
    /* renamed from: d */
    public boolean mo43078d() {
        ByteChannel byteChannel = this.f26569a;
        if (byteChannel instanceof SocketChannel) {
            return ((SocketChannel) byteChannel).isBlocking();
        }
        if (byteChannel instanceof AbstractC8316g) {
            return ((AbstractC8316g) byteChannel).mo43078d();
        }
        return false;
    }
}
