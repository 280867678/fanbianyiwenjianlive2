package cn.jiguang.p106bl;

import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p103bi.C1103f;
import cn.jiguang.p116f.C1191i;
import com.tencent.imsdk.BaseConstants;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;
import java.util.Iterator;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* renamed from: cn.jiguang.bl.b */
/* loaded from: classes.dex */
public class C1125b extends AbstractC1124a {

    /* renamed from: g */
    private final int f5922g;

    /* renamed from: h */
    private ByteBuffer f5923h = ByteBuffer.allocate(8192);

    public C1125b(int i, int i2) {
        this.f5922g = i;
        this.f5921f = i2;
    }

    /* renamed from: b */
    private boolean m19835b(byte[] bArr) {
        try {
            if (!m19841b()) {
                C1037c.m20344c("NioSocketClient", "send error - connect was invalid");
                return false;
            }
            if (bArr != null && bArr.length > 0) {
                int write = this.f5917b.write(ByteBuffer.wrap(bArr));
                if (write > 0) {
                    C1037c.m20348a("NioSocketClient", "isWritable has send len:" + write);
                    return true;
                } else if (write >= 0) {
                    return true;
                } else {
                    C1037c.m20348a("NioSocketClient", "isWritable error:" + write);
                    return false;
                }
            }
            C1037c.m20344c("NioSocketClient", "send error - invalide buffer");
            return false;
        } catch (Exception e) {
            C1037c.m20336h("NioSocketClient", "send data error:" + e);
            close();
            return false;
        }
    }

    @Override // cn.jiguang.p106bl.AbstractC1124a
    /* renamed from: a */
    public synchronized int mo19837a(String str, int i) {
        super.mo19837a(str, i);
        this.f5917b = SocketChannel.open();
        this.f5919d = Selector.open();
        this.f5917b.configureBlocking(false);
        this.f5917b.connect(new InetSocketAddress(str, i));
        C1037c.m20344c("NioSocketClient", "tcp connecting...");
        long currentTimeMillis = System.currentTimeMillis();
        while (!this.f5917b.finishConnect()) {
            if (!this.f5920e) {
                C1037c.m20344c("NioSocketClient", "has close channel when connect...");
                return -991;
            }
            Thread.sleep(10L);
            if (System.currentTimeMillis() - currentTimeMillis > 3000) {
                close();
                return -994;
            }
        }
        if (!this.f5920e) {
            C1037c.m20344c("NioSocketClient", "has close channel when connected...");
            return -991;
        }
        C1037c.m20344c("NioSocketClient", "tcp connected");
        this.f5917b.register(this.f5919d, 1);
        return 0;
    }

    @Override // cn.jiguang.p106bl.AbstractC1124a
    /* renamed from: a */
    public int mo19836a(byte[] bArr) {
        if (bArr == null) {
            C1037c.m20344c("NioSocketClient", "sendData failed, send data was null");
            return 103;
        }
        C1037c.m20344c("NioSocketClient", "send data length:" + bArr.length);
        if (bArr.length < this.f5922g) {
            return m19835b(bArr) ? 0 : 103;
        }
        C1037c.m20344c("NioSocketClient", "sendData failed, data length must less than " + this.f5922g);
        return BaseConstants.ERR_NO_PREVIOUS_LOGIN;
    }

    @Override // cn.jiguang.p106bl.AbstractC1124a
    /* renamed from: a */
    public ByteBuffer mo19838a(int i) {
        ByteBuffer b;
        try {
            if (m19841b()) {
                int c = m19839c();
                if (c > 0 && (b = m19840b(c)) != null) {
                    return b;
                }
                int i2 = NTLMConstants.FLAG_UNIDENTIFIED_4;
                int i3 = 0;
                while (m19841b() && this.f5918c < i2) {
                    int select = i > 0 ? this.f5919d.select(i) : this.f5919d.select();
                    if (select == 0) {
                        C1037c.m20344c("NioSocketClient", "readSelect:" + select + ",time out:" + i);
                        if (i > 0) {
                            throw new C1103f(-994, "recv time out");
                        }
                    } else {
                        Iterator<SelectionKey> it2 = this.f5919d.selectedKeys().iterator();
                        while (it2.hasNext()) {
                            SelectionKey next = it2.next();
                            SocketChannel socketChannel = (SocketChannel) next.channel();
                            if (next.isReadable()) {
                                int read = socketChannel.read(this.f5923h);
                                if (read >= 0) {
                                    this.f5923h.flip();
                                    int limit = this.f5923h.limit();
                                    if (this.f5916a.remaining() >= limit) {
                                        this.f5916a.put(this.f5923h);
                                        this.f5918c += limit;
                                        this.f5923h.compact();
                                        if (this.f5918c < this.f5921f) {
                                            C1037c.m20344c("NioSocketClient", "totalbuf can not parse head:" + this.f5918c + ",peerNetData len:" + limit + ",read:" + read);
                                        } else {
                                            i2 = m19839c();
                                        }
                                        i3 = limit;
                                    } else {
                                        throw new C1103f(-996, "the total buf remaining less than readLen,remaining:" + this.f5916a.remaining() + ",readLen:" + limit);
                                    }
                                } else {
                                    throw new C1103f(-996, "read len < 0:" + read);
                                }
                            } else {
                                next.isWritable();
                            }
                            it2.remove();
                        }
                        continue;
                    }
                }
                if (i2 != 1048576) {
                    C1037c.m20344c("NioSocketClient", "read len:" + i3 + ",recvTotalLen:" + this.f5918c + ",shouldLen:" + i2);
                    ByteBuffer b2 = m19840b(i2);
                    if (b2 != null) {
                        return b2;
                    }
                    throw new C1103f(-1001, "parse error");
                }
                throw new C1103f(-997, "recv empty data or tcp has close");
            }
            throw new C1103f(-991, "recv error,the connect is invalid");
        } catch (Throwable th) {
            if (th instanceof SocketTimeoutException) {
                throw new C1103f(-994, th.getMessage());
            } else if (th instanceof C1103f) {
                throw ((C1103f) th);
            } else {
                throw new C1103f(-997, th.getMessage());
            }
        }
    }

    @Override // cn.jiguang.p106bl.AbstractC1124a, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C1037c.m20344c("NioSocketClient", "close this connect");
        super.close();
        if (this.f5919d != null) {
            try {
                this.f5919d.close();
            } catch (IOException unused) {
            }
        }
        C1191i.m19397a(this.f5917b);
        this.f5917b = null;
    }
}
