package p007b.p012b.p013a;

import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.nio.channels.spi.AbstractSelectableChannel;

/* renamed from: b.b.a.o */
public abstract class AbstractC0709o implements ReadableByteChannel, ScatteringByteChannel {

    /* renamed from: a */
    public AbstractSelectableChannel f340a;

    public AbstractC0709o(AbstractSelectableChannel abstractSelectableChannel) {
        abstractSelectableChannel.configureBlocking(false);
        this.f340a = abstractSelectableChannel;
    }

    /* renamed from: a */
    public abstract int mo11260a(ByteBuffer[] byteBufferArr);

    /* renamed from: a */
    public boolean mo11469a() {
        return false;
    }

    /* renamed from: b */
    public abstract boolean mo11262b();

    /* renamed from: c */
    public abstract void mo11263c();

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() {
        this.f340a.close();
    }

    public boolean isOpen() {
        return this.f340a.isOpen();
    }
}
