package p007b.p012b.p013a;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.ServerSocketChannel;

/* renamed from: b.b.a.H */
public class C0598H extends AbstractC0709o {

    /* renamed from: b */
    public static final /* synthetic */ boolean f164b = (!C0598H.class.desiredAssertionStatus());

    /* renamed from: c */
    public ServerSocketChannel f165c;

    public C0598H(ServerSocketChannel serverSocketChannel) {
        super(serverSocketChannel);
        this.f165c = serverSocketChannel;
    }

    @Override // p007b.p012b.p013a.AbstractC0709o
    /* renamed from: a */
    public int mo11260a(ByteBuffer[] byteBufferArr) {
        if (!f164b) {
            throw new AssertionError();
        }
        throw new IOException("Can't write ServerSocketChannel");
    }

    /* renamed from: a */
    public SelectionKey mo11261a(Selector selector) {
        return this.f165c.register(selector, 16);
    }

    @Override // p007b.p012b.p013a.AbstractC0709o
    /* renamed from: b */
    public boolean mo11262b() {
        if (f164b) {
            return false;
        }
        throw new AssertionError();
    }

    @Override // p007b.p012b.p013a.AbstractC0709o
    /* renamed from: c */
    public void mo11263c() {
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        if (!f164b) {
            throw new AssertionError();
        }
        throw new IOException("Can't read ServerSocketChannel");
    }

    @Override // java.nio.channels.ScatteringByteChannel
    public long read(ByteBuffer[] byteBufferArr) {
        if (!f164b) {
            throw new AssertionError();
        }
        throw new IOException("Can't read ServerSocketChannel");
    }

    @Override // java.nio.channels.ScatteringByteChannel
    public long read(ByteBuffer[] byteBufferArr, int i, int i2) {
        if (!f164b) {
            throw new AssertionError();
        }
        throw new IOException("Can't read ServerSocketChannel");
    }
}
