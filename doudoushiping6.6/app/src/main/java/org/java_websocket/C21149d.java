package org.java_websocket;

import java.io.EOFException;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* renamed from: org.java_websocket.d */
/* loaded from: classes.dex */
public class C21149d implements ByteChannel, AbstractC21180k {

    /* renamed from: b */
    protected ExecutorService f65642b;

    /* renamed from: c */
    protected List<Future<?>> f65643c;

    /* renamed from: d */
    protected ByteBuffer f65644d;

    /* renamed from: e */
    protected ByteBuffer f65645e;

    /* renamed from: f */
    protected ByteBuffer f65646f;

    /* renamed from: g */
    protected SocketChannel f65647g;

    /* renamed from: h */
    protected SelectionKey f65648h;

    /* renamed from: i */
    protected SSLEngine f65649i;

    /* renamed from: j */
    protected SSLEngineResult f65650j;

    /* renamed from: k */
    protected SSLEngineResult f65651k;

    /* renamed from: l */
    protected int f65652l = 0;

    /* renamed from: m */
    static final /* synthetic */ boolean f65641m = !C21149d.class.desiredAssertionStatus();

    /* renamed from: a */
    protected static ByteBuffer f65640a = ByteBuffer.allocate(0);

    public C21149d(SocketChannel socketChannel, SSLEngine sSLEngine, ExecutorService executorService, SelectionKey selectionKey) throws IOException {
        if (socketChannel == null || sSLEngine == null || executorService == null) {
            throw new IllegalArgumentException("parameter must not be null");
        }
        this.f65647g = socketChannel;
        this.f65649i = sSLEngine;
        this.f65642b = executorService;
        SSLEngineResult sSLEngineResult = new SSLEngineResult(SSLEngineResult.Status.BUFFER_UNDERFLOW, sSLEngine.getHandshakeStatus(), 0, 0);
        this.f65651k = sSLEngineResult;
        this.f65650j = sSLEngineResult;
        this.f65643c = new ArrayList(3);
        if (selectionKey != null) {
            selectionKey.interestOps(selectionKey.interestOps() | 4);
            this.f65648h = selectionKey;
        }
        m2753a(sSLEngine.getSession());
        this.f65647g.write(m2751b(f65640a));
        m2744j();
    }

    /* renamed from: a */
    private void m2754a(Future<?> future) {
        boolean z = false;
        while (true) {
            try {
                try {
                    future.get();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                }
            } catch (ExecutionException e) {
                throw new RuntimeException(e);
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    /* renamed from: j */
    private synchronized void m2744j() throws IOException {
        if (this.f65649i.getHandshakeStatus() != SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING) {
            if (!this.f65643c.isEmpty()) {
                Iterator<Future<?>> it2 = this.f65643c.iterator();
                while (it2.hasNext()) {
                    Future<?> next = it2.next();
                    if (next.isDone()) {
                        it2.remove();
                    } else {
                        if (mo2574d()) {
                            m2754a(next);
                        }
                        return;
                    }
                }
            }
            if (this.f65649i.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.NEED_UNWRAP) {
                if (!mo2574d() || this.f65650j.getStatus() == SSLEngineResult.Status.BUFFER_UNDERFLOW) {
                    this.f65646f.compact();
                    if (this.f65647g.read(this.f65646f) != -1) {
                        this.f65646f.flip();
                    } else {
                        throw new IOException("connection closed unexpectedly by peer");
                    }
                }
                this.f65644d.compact();
                m2743k();
                if (this.f65650j.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.FINISHED) {
                    m2753a(this.f65649i.getSession());
                    return;
                }
            }
            m2749e();
            if (this.f65643c.isEmpty() || this.f65649i.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.NEED_WRAP) {
                this.f65647g.write(m2751b(f65640a));
                if (this.f65651k.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.FINISHED) {
                    m2753a(this.f65649i.getSession());
                    return;
                }
            }
            if (!f65641m && this.f65649i.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING) {
                throw new AssertionError();
            }
            this.f65652l = 1;
        }
    }

    /* renamed from: b */
    private synchronized ByteBuffer m2751b(ByteBuffer byteBuffer) throws SSLException {
        this.f65645e.compact();
        this.f65651k = this.f65649i.wrap(byteBuffer, this.f65645e);
        this.f65645e.flip();
        return this.f65645e;
    }

    /* renamed from: k */
    private synchronized ByteBuffer m2743k() throws SSLException {
        if (this.f65650j.getStatus() == SSLEngineResult.Status.CLOSED && this.f65649i.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING) {
            try {
                close();
            } catch (IOException unused) {
            }
        }
        while (true) {
            int remaining = this.f65644d.remaining();
            this.f65650j = this.f65649i.unwrap(this.f65646f, this.f65644d);
            if (this.f65650j.getStatus() != SSLEngineResult.Status.OK || (remaining == this.f65644d.remaining() && this.f65649i.getHandshakeStatus() != SSLEngineResult.HandshakeStatus.NEED_UNWRAP)) {
                break;
            }
        }
        this.f65644d.flip();
        return this.f65644d;
    }

    /* renamed from: e */
    protected void m2749e() {
        while (true) {
            Runnable delegatedTask = this.f65649i.getDelegatedTask();
            if (delegatedTask != null) {
                this.f65643c.add(this.f65642b.submit(delegatedTask));
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    protected void m2753a(SSLSession sSLSession) {
        int packetBufferSize = sSLSession.getPacketBufferSize();
        int max = Math.max(sSLSession.getApplicationBufferSize(), packetBufferSize);
        ByteBuffer byteBuffer = this.f65644d;
        if (byteBuffer == null) {
            this.f65644d = ByteBuffer.allocate(max);
            this.f65645e = ByteBuffer.allocate(packetBufferSize);
            this.f65646f = ByteBuffer.allocate(packetBufferSize);
        } else {
            if (byteBuffer.capacity() != max) {
                this.f65644d = ByteBuffer.allocate(max);
            }
            if (this.f65645e.capacity() != packetBufferSize) {
                this.f65645e = ByteBuffer.allocate(packetBufferSize);
            }
            if (this.f65646f.capacity() != packetBufferSize) {
                this.f65646f = ByteBuffer.allocate(packetBufferSize);
            }
        }
        this.f65644d.rewind();
        this.f65644d.flip();
        this.f65646f.rewind();
        this.f65646f.flip();
        this.f65645e.rewind();
        this.f65645e.flip();
        this.f65652l++;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (!m2742l()) {
            m2744j();
            return 0;
        }
        int write = this.f65647g.write(m2751b(byteBuffer));
        if (this.f65651k.getStatus() != SSLEngineResult.Status.CLOSED) {
            return write;
        }
        throw new EOFException("Connection is closed");
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0008  */
    @Override // java.nio.channels.ReadableByteChannel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int read(java.nio.ByteBuffer r3) throws java.io.IOException {
        /*
            r2 = this;
        L0:
            boolean r0 = r3.hasRemaining()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r0 = r2.m2742l()
            if (r0 != 0) goto L28
            boolean r0 = r2.mo2574d()
            if (r0 == 0) goto L1e
        L14:
            boolean r0 = r2.m2742l()
            if (r0 != 0) goto L28
            r2.m2744j()
            goto L14
        L1e:
            r2.m2744j()
            boolean r0 = r2.m2742l()
            if (r0 != 0) goto L28
            return r1
        L28:
            int r0 = r2.m2750c(r3)
            if (r0 == 0) goto L2f
            return r0
        L2f:
            boolean r0 = org.java_websocket.C21149d.f65641m
            if (r0 != 0) goto L42
            java.nio.ByteBuffer r0 = r2.f65644d
            int r0 = r0.position()
            if (r0 != 0) goto L3c
            goto L42
        L3c:
            java.lang.AssertionError r3 = new java.lang.AssertionError
            r3.<init>()
            throw r3
        L42:
            java.nio.ByteBuffer r0 = r2.f65644d
            r0.clear()
            java.nio.ByteBuffer r0 = r2.f65646f
            boolean r0 = r0.hasRemaining()
            if (r0 != 0) goto L55
            java.nio.ByteBuffer r0 = r2.f65646f
            r0.clear()
            goto L5a
        L55:
            java.nio.ByteBuffer r0 = r2.f65646f
            r0.compact()
        L5a:
            boolean r0 = r2.mo2574d()
            if (r0 != 0) goto L6a
            javax.net.ssl.SSLEngineResult r0 = r2.f65650j
            javax.net.ssl.SSLEngineResult$Status r0 = r0.getStatus()
            javax.net.ssl.SSLEngineResult$Status r1 = javax.net.ssl.SSLEngineResult.Status.BUFFER_UNDERFLOW
            if (r0 != r1) goto L76
        L6a:
            java.nio.channels.SocketChannel r0 = r2.f65647g
            java.nio.ByteBuffer r1 = r2.f65646f
            int r0 = r0.read(r1)
            r1 = -1
            if (r0 != r1) goto L76
            return r1
        L76:
            java.nio.ByteBuffer r0 = r2.f65646f
            r0.flip()
            r2.m2743k()
            java.nio.ByteBuffer r0 = r2.f65644d
            int r0 = r2.m2755a(r0, r3)
            if (r0 != 0) goto L8e
            boolean r1 = r2.mo2574d()
            if (r1 == 0) goto L8e
            goto L0
        L8e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.java_websocket.C21149d.read(java.nio.ByteBuffer):int");
    }

    /* renamed from: c */
    private int m2750c(ByteBuffer byteBuffer) throws SSLException {
        if (this.f65644d.hasRemaining()) {
            return m2755a(this.f65644d, byteBuffer);
        }
        if (!this.f65644d.hasRemaining()) {
            this.f65644d.clear();
        }
        if (!this.f65646f.hasRemaining()) {
            return 0;
        }
        m2743k();
        int a = m2755a(this.f65644d, byteBuffer);
        if (this.f65650j.getStatus() == SSLEngineResult.Status.CLOSED) {
            return -1;
        }
        if (a > 0) {
            return a;
        }
        return 0;
    }

    /* renamed from: f */
    public boolean m2748f() {
        return this.f65647g.isConnected();
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f65649i.closeOutbound();
        this.f65649i.getSession().invalidate();
        if (this.f65647g.isOpen()) {
            this.f65647g.write(m2751b(f65640a));
        }
        this.f65647g.close();
    }

    /* renamed from: l */
    private boolean m2742l() {
        SSLEngineResult.HandshakeStatus handshakeStatus = this.f65649i.getHandshakeStatus();
        return handshakeStatus == SSLEngineResult.HandshakeStatus.FINISHED || handshakeStatus == SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING;
    }

    /* renamed from: a */
    public SelectableChannel m2752a(boolean z) throws IOException {
        return this.f65647g.configureBlocking(z);
    }

    /* renamed from: a */
    public boolean m2756a(SocketAddress socketAddress) throws IOException {
        return this.f65647g.connect(socketAddress);
    }

    /* renamed from: g */
    public boolean m2747g() throws IOException {
        return this.f65647g.finishConnect();
    }

    /* renamed from: h */
    public Socket m2746h() {
        return this.f65647g.socket();
    }

    /* renamed from: i */
    public boolean m2745i() {
        return this.f65649i.isInboundDone();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.f65647g.isOpen();
    }

    @Override // org.java_websocket.AbstractC21180k
    /* renamed from: a */
    public boolean mo2578a() {
        return this.f65645e.hasRemaining() || !m2742l();
    }

    @Override // org.java_websocket.AbstractC21180k
    /* renamed from: b */
    public void mo2576b() throws IOException {
        write(this.f65645e);
    }

    @Override // org.java_websocket.AbstractC21180k
    /* renamed from: c */
    public boolean mo2575c() {
        return this.f65644d.hasRemaining() || !(!this.f65646f.hasRemaining() || this.f65650j.getStatus() == SSLEngineResult.Status.BUFFER_UNDERFLOW || this.f65650j.getStatus() == SSLEngineResult.Status.CLOSED);
    }

    @Override // org.java_websocket.AbstractC21180k
    /* renamed from: a */
    public int mo2577a(ByteBuffer byteBuffer) throws SSLException {
        return m2750c(byteBuffer);
    }

    /* renamed from: a */
    private int m2755a(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        int remaining = byteBuffer.remaining();
        int remaining2 = byteBuffer2.remaining();
        if (remaining > remaining2) {
            int min = Math.min(remaining, remaining2);
            for (int i = 0; i < min; i++) {
                byteBuffer2.put(byteBuffer.get());
            }
            return min;
        }
        byteBuffer2.put(byteBuffer);
        return remaining;
    }

    @Override // org.java_websocket.AbstractC21180k
    /* renamed from: d */
    public boolean mo2574d() {
        return this.f65647g.isBlocking();
    }
}
