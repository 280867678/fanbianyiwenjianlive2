package org.java_websocket;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;
import java.util.concurrent.ExecutorService;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult;
import javax.net.ssl.SSLException;
import org.java_websocket.p587f.C21164b;

/* renamed from: org.java_websocket.c */
/* loaded from: classes.dex */
public class C21138c implements ByteChannel, AbstractC21180k {

    /* renamed from: a */
    private final SocketChannel f65626a;

    /* renamed from: b */
    private final SSLEngine f65627b;

    /* renamed from: c */
    private ByteBuffer f65628c;

    /* renamed from: d */
    private ByteBuffer f65629d;

    /* renamed from: e */
    private ByteBuffer f65630e;

    /* renamed from: f */
    private ByteBuffer f65631f;

    /* renamed from: g */
    private ExecutorService f65632g;

    @Override // org.java_websocket.AbstractC21180k
    /* renamed from: a */
    public boolean mo2578a() {
        return false;
    }

    @Override // org.java_websocket.AbstractC21180k
    /* renamed from: b */
    public void mo2576b() throws IOException {
    }

    public C21138c(SocketChannel socketChannel, SSLEngine sSLEngine, ExecutorService executorService, SelectionKey selectionKey) throws IOException {
        if (socketChannel == null || sSLEngine == null || this.f65632g == executorService) {
            throw new IllegalArgumentException("parameter must not be null");
        }
        this.f65626a = socketChannel;
        this.f65627b = sSLEngine;
        this.f65632g = executorService;
        this.f65629d = ByteBuffer.allocate(this.f65627b.getSession().getPacketBufferSize());
        this.f65631f = ByteBuffer.allocate(this.f65627b.getSession().getPacketBufferSize());
        this.f65627b.beginHandshake();
        if (!m2771e()) {
            try {
                this.f65626a.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else if (selectionKey != null) {
            selectionKey.interestOps(selectionKey.interestOps() | 4);
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public synchronized int read(ByteBuffer byteBuffer) throws IOException {
        if (!byteBuffer.hasRemaining()) {
            return 0;
        }
        if (this.f65630e.hasRemaining()) {
            this.f65630e.flip();
            return C21164b.m2636a(this.f65630e, byteBuffer);
        }
        this.f65631f.compact();
        int read = this.f65626a.read(this.f65631f);
        if (read <= 0 && !this.f65631f.hasRemaining()) {
            if (read < 0) {
                m2769g();
            }
            C21164b.m2636a(this.f65630e, byteBuffer);
            return read;
        }
        this.f65631f.flip();
        while (this.f65631f.hasRemaining()) {
            this.f65630e.compact();
            try {
                SSLEngineResult unwrap = this.f65627b.unwrap(this.f65631f, this.f65630e);
                int i = C211391.f65633a[unwrap.getStatus().ordinal()];
                if (i == 1) {
                    this.f65630e.flip();
                    return C21164b.m2636a(this.f65630e, byteBuffer);
                } else if (i == 2) {
                    this.f65630e.flip();
                    return C21164b.m2636a(this.f65630e, byteBuffer);
                } else if (i == 3) {
                    this.f65630e = m2773c(this.f65630e);
                } else if (i == 4) {
                    m2770f();
                    byteBuffer.clear();
                    return -1;
                } else {
                    throw new IllegalStateException("Invalid SSL status: " + unwrap.getStatus());
                }
            } catch (SSLException e) {
                e.printStackTrace();
                throw e;
            }
        }
        C21164b.m2636a(this.f65630e, byteBuffer);
        return read;
    }

    @Override // java.nio.channels.WritableByteChannel
    public synchronized int write(ByteBuffer byteBuffer) throws IOException {
        int i = 0;
        while (byteBuffer.hasRemaining()) {
            this.f65629d.clear();
            SSLEngineResult wrap = this.f65627b.wrap(byteBuffer, this.f65629d);
            int i2 = C211391.f65633a[wrap.getStatus().ordinal()];
            if (i2 == 1) {
                this.f65629d.flip();
                while (this.f65629d.hasRemaining()) {
                    i += this.f65626a.write(this.f65629d);
                }
            } else if (i2 == 2) {
                throw new SSLException("Buffer underflow occured after a wrap. I don't think we should ever get here.");
            } else if (i2 == 3) {
                this.f65629d = m2774b(this.f65629d);
            } else if (i2 == 4) {
                m2770f();
                return 0;
            } else {
                throw new IllegalStateException("Invalid SSL status: " + wrap.getStatus());
            }
        }
        return i;
    }

    /* renamed from: e */
    private boolean m2771e() throws IOException {
        int applicationBufferSize = this.f65627b.getSession().getApplicationBufferSize();
        this.f65628c = ByteBuffer.allocate(applicationBufferSize);
        this.f65630e = ByteBuffer.allocate(applicationBufferSize);
        this.f65629d.clear();
        this.f65631f.clear();
        SSLEngineResult.HandshakeStatus handshakeStatus = this.f65627b.getHandshakeStatus();
        while (handshakeStatus != SSLEngineResult.HandshakeStatus.FINISHED && handshakeStatus != SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING) {
            int i = C211391.f65634b[handshakeStatus.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    this.f65629d.clear();
                    try {
                        SSLEngineResult wrap = this.f65627b.wrap(this.f65628c, this.f65629d);
                        SSLEngineResult.HandshakeStatus handshakeStatus2 = wrap.getHandshakeStatus();
                        int i2 = C211391.f65633a[wrap.getStatus().ordinal()];
                        if (i2 == 1) {
                            this.f65629d.flip();
                            while (this.f65629d.hasRemaining()) {
                                this.f65626a.write(this.f65629d);
                            }
                        } else if (i2 == 2) {
                            throw new SSLException("Buffer underflow occured after a wrap. I don't think we should ever get here.");
                        } else if (i2 == 3) {
                            this.f65629d = m2774b(this.f65629d);
                        } else if (i2 == 4) {
                            try {
                                this.f65629d.flip();
                                while (this.f65629d.hasRemaining()) {
                                    this.f65626a.write(this.f65629d);
                                }
                                this.f65631f.clear();
                            } catch (Exception unused) {
                                handshakeStatus = this.f65627b.getHandshakeStatus();
                            }
                        } else {
                            throw new IllegalStateException("Invalid SSL status: " + wrap.getStatus());
                        }
                        handshakeStatus = handshakeStatus2;
                    } catch (SSLException unused2) {
                        this.f65627b.closeOutbound();
                        handshakeStatus = this.f65627b.getHandshakeStatus();
                    }
                } else if (i == 3) {
                    while (true) {
                        Runnable delegatedTask = this.f65627b.getDelegatedTask();
                        if (delegatedTask == null) {
                            break;
                        }
                        this.f65632g.execute(delegatedTask);
                    }
                    handshakeStatus = this.f65627b.getHandshakeStatus();
                } else if (!(i == 4 || i == 5)) {
                    throw new IllegalStateException("Invalid SSL status: " + handshakeStatus);
                }
            } else if (this.f65626a.read(this.f65631f) >= 0) {
                this.f65631f.flip();
                try {
                    SSLEngineResult unwrap = this.f65627b.unwrap(this.f65631f, this.f65630e);
                    this.f65631f.compact();
                    SSLEngineResult.HandshakeStatus handshakeStatus3 = unwrap.getHandshakeStatus();
                    int i3 = C211391.f65633a[unwrap.getStatus().ordinal()];
                    if (i3 != 1) {
                        if (i3 == 2) {
                            this.f65631f = m2772d(this.f65631f);
                        } else if (i3 == 3) {
                            this.f65630e = m2773c(this.f65630e);
                        } else if (i3 != 4) {
                            throw new IllegalStateException("Invalid SSL status: " + unwrap.getStatus());
                        } else if (this.f65627b.isOutboundDone()) {
                            return false;
                        } else {
                            this.f65627b.closeOutbound();
                            handshakeStatus = this.f65627b.getHandshakeStatus();
                        }
                    }
                    handshakeStatus = handshakeStatus3;
                } catch (SSLException unused3) {
                    this.f65627b.closeOutbound();
                    handshakeStatus = this.f65627b.getHandshakeStatus();
                }
            } else if (this.f65627b.isInboundDone() && this.f65627b.isOutboundDone()) {
                return false;
            } else {
                try {
                    this.f65627b.closeInbound();
                } catch (SSLException unused4) {
                }
                this.f65627b.closeOutbound();
                handshakeStatus = this.f65627b.getHandshakeStatus();
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.java_websocket.c$1 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C211391 {

        /* renamed from: a */
        static final /* synthetic */ int[] f65633a;

        /* renamed from: b */
        static final /* synthetic */ int[] f65634b = new int[SSLEngineResult.HandshakeStatus.values().length];

        static {
            try {
                f65634b[SSLEngineResult.HandshakeStatus.NEED_UNWRAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f65634b[SSLEngineResult.HandshakeStatus.NEED_WRAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f65634b[SSLEngineResult.HandshakeStatus.NEED_TASK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f65634b[SSLEngineResult.HandshakeStatus.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f65634b[SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f65633a = new int[SSLEngineResult.Status.values().length];
            try {
                f65633a[SSLEngineResult.Status.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f65633a[SSLEngineResult.Status.BUFFER_UNDERFLOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f65633a[SSLEngineResult.Status.BUFFER_OVERFLOW.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f65633a[SSLEngineResult.Status.CLOSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* renamed from: b */
    private ByteBuffer m2774b(ByteBuffer byteBuffer) {
        return m2775a(byteBuffer, this.f65627b.getSession().getPacketBufferSize());
    }

    /* renamed from: c */
    private ByteBuffer m2773c(ByteBuffer byteBuffer) {
        return m2775a(byteBuffer, this.f65627b.getSession().getApplicationBufferSize());
    }

    /* renamed from: a */
    private ByteBuffer m2775a(ByteBuffer byteBuffer, int i) {
        if (i > byteBuffer.capacity()) {
            return ByteBuffer.allocate(i);
        }
        return ByteBuffer.allocate(byteBuffer.capacity() * 2);
    }

    /* renamed from: d */
    private ByteBuffer m2772d(ByteBuffer byteBuffer) {
        if (this.f65627b.getSession().getPacketBufferSize() < byteBuffer.limit()) {
            return byteBuffer;
        }
        ByteBuffer b = m2774b(byteBuffer);
        byteBuffer.flip();
        b.put(byteBuffer);
        return b;
    }

    /* renamed from: f */
    private void m2770f() throws IOException {
        this.f65627b.closeOutbound();
        try {
            m2771e();
        } catch (IOException unused) {
        }
        this.f65626a.close();
    }

    /* renamed from: g */
    private void m2769g() throws IOException {
        try {
            this.f65627b.closeInbound();
        } catch (Exception unused) {
            System.err.println("This engine was forced to close inbound, without having received the proper SSL/TLS close notification message from the peer, due to end of stream.");
        }
        m2770f();
    }

    @Override // org.java_websocket.AbstractC21180k
    /* renamed from: c */
    public boolean mo2575c() {
        return this.f65631f.hasRemaining() || this.f65630e.hasRemaining();
    }

    @Override // org.java_websocket.AbstractC21180k
    /* renamed from: a */
    public int mo2577a(ByteBuffer byteBuffer) throws IOException {
        return read(byteBuffer);
    }

    @Override // org.java_websocket.AbstractC21180k
    /* renamed from: d */
    public boolean mo2574d() {
        return this.f65626a.isBlocking();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.f65626a.isOpen();
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        m2770f();
    }
}
