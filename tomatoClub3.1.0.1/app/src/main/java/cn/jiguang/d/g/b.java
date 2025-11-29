package cn.jiguang.d.g;

import cn.jiguang.e.c;
import com.tencent.ugc.TXVideoEditConstants;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class b extends a {
    private ByteBuffer f = ByteBuffer.allocate(8192);

    private boolean b(byte[] bArr) {
        try {
            if (b() && bArr != null && bArr.length > 0) {
                int write = this.b.write(ByteBuffer.wrap(bArr));
                return write > 0 || write >= 0;
            }
            return false;
        } catch (Exception e) {
            c.c("NioSocketClient", "send data error:" + e.getMessage());
            a();
            return false;
        }
    }

    @Override // cn.jiguang.d.g.a
    public final synchronized int a(String str, int i) {
        super.a(str, i);
        this.b = SocketChannel.open();
        this.d = Selector.open();
        this.b.configureBlocking(false);
        this.b.connect(new InetSocketAddress(str, i));
        long currentTimeMillis = System.currentTimeMillis();
        while (!this.b.finishConnect()) {
            if (!this.e) {
                return -991;
            }
            if (System.currentTimeMillis() - currentTimeMillis > 3000) {
                a();
                return -994;
            }
        }
        if (!this.e) {
            return -991;
        }
        this.b.register(this.d, 1);
        return 0;
    }

    @Override // cn.jiguang.d.g.a
    public final int a(byte[] bArr) {
        if (bArr == null) {
            return 103;
        }
        if (bArr.length >= 8128) {
            return 6026;
        }
        return b(bArr) ? 0 : 103;
    }

    @Override // cn.jiguang.d.g.a
    public final d a(int i) {
        ByteBuffer b;
        try {
            if (!b()) {
                return new d(-991, "recv error,the connect is invalid");
            }
            int c = c();
            if (c > 0 && (b = b(c)) != null) {
                return new d(0, b);
            }
            int i2 = 1048576;
            while (b() && this.c < i2) {
                if ((i > 0 ? this.d.select(i) : this.d.select()) != 0) {
                    Iterator<SelectionKey> it2 = this.d.selectedKeys().iterator();
                    while (it2.hasNext()) {
                        SelectionKey next = it2.next();
                        SocketChannel socketChannel = (SocketChannel) next.channel();
                        if (next.isReadable()) {
                            int read = socketChannel.read(this.f);
                            if (read < 0) {
                                return new d(-996, "read len < 0:" + read);
                            }
                            this.f.flip();
                            int limit = this.f.limit();
                            if (this.a.remaining() < limit) {
                                return new d(-996, "the total buf remaining less than readLen,remaining:" + this.a.remaining() + ",readLen:" + limit);
                            }
                            this.a.put(this.f);
                            this.c += limit;
                            this.f.compact();
                            if (this.c >= 20) {
                                i2 = c();
                            }
                        } else {
                            next.isWritable();
                        }
                        it2.remove();
                    }
                    continue;
                } else if (i > 0) {
                    return new d(-994, "recv time out");
                }
            }
            if (i2 == 1048576) {
                return new d(-997, "recv empty data or tcp has close");
            }
            ByteBuffer b2 = b(i2);
            return b2 != null ? new d(0, b2) : new d((int) TXVideoEditConstants.ERR_UNSUPPORT_VIDEO_FORMAT, "parse error");
        } catch (Throwable th) {
            d dVar = new d(-997, th.getMessage());
            if (th instanceof SocketTimeoutException) {
                dVar.a(-994);
            }
            return dVar;
        }
    }

    @Override // cn.jiguang.d.g.a
    public final void a() {
        super.a();
        Selector selector = this.d;
        if (selector != null) {
            try {
                selector.close();
            } catch (IOException unused) {
            }
        }
        SocketChannel socketChannel = this.b;
        if (socketChannel != null) {
            try {
                socketChannel.close();
            } catch (Exception unused2) {
            }
        }
        this.b = null;
    }
}
