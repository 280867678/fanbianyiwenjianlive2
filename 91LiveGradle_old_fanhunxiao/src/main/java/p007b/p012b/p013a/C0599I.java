package p007b.p012b.p013a;

import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;

/* renamed from: b.b.a.I */
public class C0599I extends AbstractC0709o {

    /* renamed from: b */
    public SocketChannel f166b;

    public C0599I(SocketChannel socketChannel) {
        super(socketChannel);
        this.f166b = socketChannel;
    }

    @Override // p007b.p012b.p013a.AbstractC0709o
    /* renamed from: a */
    public int mo11260a(ByteBuffer[] byteBufferArr) {
        return (int) this.f166b.write(byteBufferArr);
    }

    @Override // p007b.p012b.p013a.AbstractC0709o
    /* renamed from: b */
    public boolean mo11262b() {
        return this.f166b.isConnected();
    }

    @Override // p007b.p012b.p013a.AbstractC0709o
    /* renamed from: c */
    public void mo11263c() {
        try {
            this.f166b.socket().shutdownOutput();
        } catch (Exception unused) {
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        return this.f166b.read(byteBuffer);
    }

    @Override // java.nio.channels.ScatteringByteChannel
    public long read(ByteBuffer[] byteBufferArr) {
        return this.f166b.read(byteBufferArr);
    }

    @Override // java.nio.channels.ScatteringByteChannel
    public long read(ByteBuffer[] byteBufferArr, int i, int i2) {
        return this.f166b.read(byteBufferArr, i, i2);
    }
}
