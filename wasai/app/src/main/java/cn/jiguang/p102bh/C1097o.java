package cn.jiguang.p102bh;

import com.tencent.imsdk.TIMImageElem;
import java.io.EOFException;
import java.net.SocketAddress;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* renamed from: cn.jiguang.bh.o */
/* loaded from: classes.dex */
public final class C1097o {

    /* renamed from: a */
    protected long f5803a;

    /* renamed from: b */
    protected SelectionKey f5804b;

    public C1097o(long j) {
        Throwable th;
        Selector selector;
        SocketChannel open = SocketChannel.open();
        this.f5803a = j;
        try {
            selector = Selector.open();
            try {
                open.configureBlocking(false);
                this.f5804b = open.register(selector, 1);
            } catch (Throwable th2) {
                th = th2;
                if (selector != null) {
                    selector.close();
                }
                open.close();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            selector = null;
        }
    }

    /* renamed from: a */
    protected static void m20000a(SelectionKey selectionKey, long j) {
        long currentTimeMillis = j - System.currentTimeMillis();
        int i = (currentTimeMillis > 0L ? 1 : (currentTimeMillis == 0L ? 0 : -1));
        if ((i > 0 ? selectionKey.selector().select(currentTimeMillis) : i == 0 ? selectionKey.selector().selectNow() : 0) == 0) {
            throw new SocketTimeoutException();
        }
    }

    /* renamed from: a */
    private byte[] m20003a(int i) {
        SocketChannel socketChannel = (SocketChannel) this.f5804b.channel();
        byte[] bArr = new byte[i];
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        this.f5804b.interestOps(1);
        int i2 = 0;
        while (i2 < i) {
            try {
                if (this.f5804b.isReadable()) {
                    long read = socketChannel.read(wrap);
                    if (read >= 0) {
                        i2 += (int) read;
                        if (i2 < i && System.currentTimeMillis() > this.f5803a) {
                            throw new SocketTimeoutException();
                        }
                    } else {
                        throw new EOFException();
                    }
                } else {
                    m20000a(this.f5804b, this.f5803a);
                }
            } finally {
                if (this.f5804b.isValid()) {
                    this.f5804b.interestOps(0);
                }
            }
        }
        return bArr;
    }

    /* renamed from: a */
    public static byte[] m20001a(SocketAddress socketAddress, SocketAddress socketAddress2, byte[] bArr, long j) {
        C1097o oVar = new C1097o(j);
        if (socketAddress != null) {
            try {
                oVar.m20002a(socketAddress);
            } finally {
                oVar.m19998b();
            }
        }
        oVar.m19997b(socketAddress2);
        oVar.m19999a(bArr);
        return oVar.m20004a();
    }

    /* renamed from: a */
    void m20002a(SocketAddress socketAddress) {
        ((SocketChannel) this.f5804b.channel()).socket().bind(socketAddress);
    }

    /* renamed from: a */
    void m19999a(byte[] bArr) {
        SocketChannel socketChannel = (SocketChannel) this.f5804b.channel();
        ByteBuffer[] byteBufferArr = {ByteBuffer.wrap(new byte[]{(byte) (bArr.length >>> 8), (byte) (bArr.length & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN)}), ByteBuffer.wrap(bArr)};
        this.f5804b.interestOps(4);
        int i = 0;
        while (i < bArr.length + 2) {
            try {
                if (this.f5804b.isWritable()) {
                    long write = socketChannel.write(byteBufferArr);
                    if (write >= 0) {
                        i += (int) write;
                        if (i < bArr.length + 2 && System.currentTimeMillis() > this.f5803a) {
                            throw new SocketTimeoutException();
                        }
                    } else {
                        throw new EOFException();
                    }
                } else {
                    m20000a(this.f5804b, this.f5803a);
                }
            } finally {
                if (this.f5804b.isValid()) {
                    this.f5804b.interestOps(0);
                }
            }
        }
    }

    /* renamed from: a */
    byte[] m20004a() {
        byte[] a = m20003a(2);
        byte[] a2 = m20003a(((a[0] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 8) + (a[1] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD));
        SocketChannel socketChannel = (SocketChannel) this.f5804b.channel();
        return a2;
    }

    /* renamed from: b */
    void m19998b() {
        this.f5804b.selector().close();
        this.f5804b.channel().close();
    }

    /* renamed from: b */
    void m19997b(SocketAddress socketAddress) {
        SocketChannel socketChannel = (SocketChannel) this.f5804b.channel();
        if (!socketChannel.connect(socketAddress)) {
            this.f5804b.interestOps(8);
            while (true) {
                try {
                    if (socketChannel.finishConnect()) {
                        break;
                    } else if (!this.f5804b.isConnectable()) {
                        m20000a(this.f5804b, this.f5803a);
                    }
                } finally {
                    if (this.f5804b.isValid()) {
                        this.f5804b.interestOps(0);
                    }
                }
            }
        }
    }
}
