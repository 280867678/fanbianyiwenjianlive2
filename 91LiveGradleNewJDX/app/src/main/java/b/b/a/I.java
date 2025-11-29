package b.b.a;

import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;

/* loaded from: classes2.dex */
public class I extends o {

    /* renamed from: b  reason: collision with root package name */
    public SocketChannel f49b;

    public I(SocketChannel socketChannel) {
        super(socketChannel);
        this.f49b = socketChannel;
    }

    @Override // b.b.a.o
    public int a(ByteBuffer[] byteBufferArr) {
        return (int) this.f49b.write(byteBufferArr);
    }

    @Override // b.b.a.o
    public boolean b() {
        return this.f49b.isConnected();
    }

    @Override // b.b.a.o
    public void c() {
        try {
            this.f49b.socket().shutdownOutput();
        } catch (Exception unused) {
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        return this.f49b.read(byteBuffer);
    }

    @Override // java.nio.channels.ScatteringByteChannel
    public long read(ByteBuffer[] byteBufferArr) {
        return this.f49b.read(byteBufferArr);
    }

    @Override // java.nio.channels.ScatteringByteChannel
    public long read(ByteBuffer[] byteBufferArr, int i, int i2) {
        return this.f49b.read(byteBufferArr, i, i2);
    }
}
