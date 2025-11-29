package b.b.a;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.ServerSocketChannel;

/* loaded from: classes2.dex */
public class H extends o {

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ boolean f48b = !H.class.desiredAssertionStatus();
    public ServerSocketChannel c;

    public H(ServerSocketChannel serverSocketChannel) {
        super(serverSocketChannel);
        this.c = serverSocketChannel;
    }

    @Override // b.b.a.o
    public int a(ByteBuffer[] byteBufferArr) {
        if (!f48b) {
            throw new AssertionError();
        }
        throw new IOException("Can't write ServerSocketChannel");
    }

    public SelectionKey a(Selector selector) {
        return this.c.register(selector, 16);
    }

    @Override // b.b.a.o
    public boolean b() {
        if (f48b) {
            return false;
        }
        throw new AssertionError();
    }

    @Override // b.b.a.o
    public void c() {
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        if (!f48b) {
            throw new AssertionError();
        }
        throw new IOException("Can't read ServerSocketChannel");
    }

    @Override // java.nio.channels.ScatteringByteChannel
    public long read(ByteBuffer[] byteBufferArr) {
        if (!f48b) {
            throw new AssertionError();
        }
        throw new IOException("Can't read ServerSocketChannel");
    }

    @Override // java.nio.channels.ScatteringByteChannel
    public long read(ByteBuffer[] byteBufferArr, int i, int i2) {
        if (!f48b) {
            throw new AssertionError();
        }
        throw new IOException("Can't read ServerSocketChannel");
    }
}
