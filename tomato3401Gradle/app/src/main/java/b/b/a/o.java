package b.b.a;

import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.nio.channels.spi.AbstractSelectableChannel;

/* loaded from: classes2.dex */
public abstract class o implements ReadableByteChannel, ScatteringByteChannel {

    /* renamed from: a  reason: collision with root package name */
    public AbstractSelectableChannel f128a;

    public o(AbstractSelectableChannel abstractSelectableChannel) {
        abstractSelectableChannel.configureBlocking(false);
        this.f128a = abstractSelectableChannel;
    }

    public abstract int a(ByteBuffer[] byteBufferArr);

    public boolean a() {
        return false;
    }

    public abstract boolean b();

    public abstract void c();

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f128a.close();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.f128a.isOpen();
    }
}
