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
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult;
import javax.net.ssl.SSLEngineResult.HandshakeStatus;
import javax.net.ssl.SSLEngineResult.Status;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import org.java_websocket.interfaces.ISSLChannel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SSLSocketChannel2 implements ByteChannel, WrappedByteChannel, ISSLChannel {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    protected static ByteBuffer emptybuffer = ByteBuffer.allocate(0);
    protected int bufferallocations = 0;
    protected ExecutorService exec;
    protected ByteBuffer inCrypt;
    protected ByteBuffer inData;
    private final Logger log = LoggerFactory.getLogger(SSLSocketChannel2.class);
    protected ByteBuffer outCrypt;
    protected SSLEngineResult readEngineResult;
    private byte[] saveCryptData = null;
    protected SelectionKey selectionKey;
    protected SocketChannel socketChannel;
    protected SSLEngine sslEngine;
    protected List<Future<?>> tasks;
    protected SSLEngineResult writeEngineResult;

    static {
        Class cls = SSLSocketChannel2.class;
    }

    public SSLSocketChannel2(SocketChannel socketChannel, SSLEngine sSLEngine, ExecutorService executorService, SelectionKey selectionKey) throws IOException {
        if (socketChannel == null || sSLEngine == null || executorService == null) {
            throw new IllegalArgumentException("parameter must not be null");
        }
        this.socketChannel = socketChannel;
        this.sslEngine = sSLEngine;
        this.exec = executorService;
        socketChannel = new SSLEngineResult(Status.BUFFER_UNDERFLOW, sSLEngine.getHandshakeStatus(), 0, 0);
        this.writeEngineResult = socketChannel;
        this.readEngineResult = socketChannel;
        this.tasks = new ArrayList(3);
        if (selectionKey != null) {
            selectionKey.interestOps(selectionKey.interestOps() | 4);
            this.selectionKey = selectionKey;
        }
        createBuffers(sSLEngine.getSession());
        this.socketChannel.write(wrap(emptybuffer));
        processHandshake();
    }

    private void consumeFutureUninterruptible(java.util.concurrent.Future<?> r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r1 = this;
    L_0x0000:
        r2.get();	 Catch:{ InterruptedException -> 0x0006 }
        return;
    L_0x0004:
        r2 = move-exception;
        goto L_0x000e;
    L_0x0006:
        r0 = java.lang.Thread.currentThread();	 Catch:{ ExecutionException -> 0x0004 }
        r0.interrupt();	 Catch:{ ExecutionException -> 0x0004 }
        goto L_0x0000;
    L_0x000e:
        r0 = new java.lang.RuntimeException;
        r0.<init>(r2);
        goto L_0x0015;
    L_0x0014:
        throw r0;
    L_0x0015:
        goto L_0x0014;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.java_websocket.SSLSocketChannel2.consumeFutureUninterruptible(java.util.concurrent.Future):void");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private synchronized void processHandshake() throws java.io.IOException {
        /*
        r3 = this;
        monitor-enter(r3);
        r0 = r3.sslEngine;	 Catch:{ all -> 0x00ca }
        r0 = r0.getHandshakeStatus();	 Catch:{ all -> 0x00ca }
        r1 = javax.net.ssl.SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING;	 Catch:{ all -> 0x00ca }
        if (r0 != r1) goto L_0x000d;
    L_0x000b:
        monitor-exit(r3);
        return;
    L_0x000d:
        r0 = r3.tasks;	 Catch:{ all -> 0x00ca }
        r0 = r0.isEmpty();	 Catch:{ all -> 0x00ca }
        if (r0 != 0) goto L_0x003c;
    L_0x0015:
        r0 = r3.tasks;	 Catch:{ all -> 0x00ca }
        r0 = r0.iterator();	 Catch:{ all -> 0x00ca }
    L_0x001b:
        r1 = r0.hasNext();	 Catch:{ all -> 0x00ca }
        if (r1 == 0) goto L_0x003c;
    L_0x0021:
        r1 = r0.next();	 Catch:{ all -> 0x00ca }
        r1 = (java.util.concurrent.Future) r1;	 Catch:{ all -> 0x00ca }
        r2 = r1.isDone();	 Catch:{ all -> 0x00ca }
        if (r2 == 0) goto L_0x0031;
    L_0x002d:
        r0.remove();	 Catch:{ all -> 0x00ca }
        goto L_0x001b;
    L_0x0031:
        r0 = r3.isBlocking();	 Catch:{ all -> 0x00ca }
        if (r0 == 0) goto L_0x003a;
    L_0x0037:
        r3.consumeFutureUninterruptible(r1);	 Catch:{ all -> 0x00ca }
    L_0x003a:
        monitor-exit(r3);
        return;
    L_0x003c:
        r0 = r3.sslEngine;	 Catch:{ all -> 0x00ca }
        r0 = r0.getHandshakeStatus();	 Catch:{ all -> 0x00ca }
        r1 = javax.net.ssl.SSLEngineResult.HandshakeStatus.NEED_UNWRAP;	 Catch:{ all -> 0x00ca }
        if (r0 != r1) goto L_0x0090;
    L_0x0046:
        r0 = r3.isBlocking();	 Catch:{ all -> 0x00ca }
        if (r0 == 0) goto L_0x0056;
    L_0x004c:
        r0 = r3.readEngineResult;	 Catch:{ all -> 0x00ca }
        r0 = r0.getStatus();	 Catch:{ all -> 0x00ca }
        r1 = javax.net.ssl.SSLEngineResult.Status.BUFFER_UNDERFLOW;	 Catch:{ all -> 0x00ca }
        if (r0 != r1) goto L_0x006b;
    L_0x0056:
        r0 = r3.inCrypt;	 Catch:{ all -> 0x00ca }
        r0.compact();	 Catch:{ all -> 0x00ca }
        r0 = r3.socketChannel;	 Catch:{ all -> 0x00ca }
        r1 = r3.inCrypt;	 Catch:{ all -> 0x00ca }
        r0 = r0.read(r1);	 Catch:{ all -> 0x00ca }
        r1 = -1;
        if (r0 == r1) goto L_0x0088;
    L_0x0066:
        r0 = r3.inCrypt;	 Catch:{ all -> 0x00ca }
        r0.flip();	 Catch:{ all -> 0x00ca }
    L_0x006b:
        r0 = r3.inData;	 Catch:{ all -> 0x00ca }
        r0.compact();	 Catch:{ all -> 0x00ca }
        r3.unwrap();	 Catch:{ all -> 0x00ca }
        r0 = r3.readEngineResult;	 Catch:{ all -> 0x00ca }
        r0 = r0.getHandshakeStatus();	 Catch:{ all -> 0x00ca }
        r1 = javax.net.ssl.SSLEngineResult.HandshakeStatus.FINISHED;	 Catch:{ all -> 0x00ca }
        if (r0 != r1) goto L_0x0090;
    L_0x007d:
        r0 = r3.sslEngine;	 Catch:{ all -> 0x00ca }
        r0 = r0.getSession();	 Catch:{ all -> 0x00ca }
        r3.createBuffers(r0);	 Catch:{ all -> 0x00ca }
        monitor-exit(r3);
        return;
    L_0x0088:
        r0 = new java.io.IOException;	 Catch:{ all -> 0x00ca }
        r1 = "connection closed unexpectedly by peer";
        r0.<init>(r1);	 Catch:{ all -> 0x00ca }
        throw r0;	 Catch:{ all -> 0x00ca }
    L_0x0090:
        r3.consumeDelegatedTasks();	 Catch:{ all -> 0x00ca }
        r0 = r3.tasks;	 Catch:{ all -> 0x00ca }
        r0 = r0.isEmpty();	 Catch:{ all -> 0x00ca }
        if (r0 != 0) goto L_0x00a5;
    L_0x009b:
        r0 = r3.sslEngine;	 Catch:{ all -> 0x00ca }
        r0 = r0.getHandshakeStatus();	 Catch:{ all -> 0x00ca }
        r1 = javax.net.ssl.SSLEngineResult.HandshakeStatus.NEED_WRAP;	 Catch:{ all -> 0x00ca }
        if (r0 != r1) goto L_0x00c5;
    L_0x00a5:
        r0 = r3.socketChannel;	 Catch:{ all -> 0x00ca }
        r1 = emptybuffer;	 Catch:{ all -> 0x00ca }
        r1 = r3.wrap(r1);	 Catch:{ all -> 0x00ca }
        r0.write(r1);	 Catch:{ all -> 0x00ca }
        r0 = r3.writeEngineResult;	 Catch:{ all -> 0x00ca }
        r0 = r0.getHandshakeStatus();	 Catch:{ all -> 0x00ca }
        r1 = javax.net.ssl.SSLEngineResult.HandshakeStatus.FINISHED;	 Catch:{ all -> 0x00ca }
        if (r0 != r1) goto L_0x00c5;
    L_0x00ba:
        r0 = r3.sslEngine;	 Catch:{ all -> 0x00ca }
        r0 = r0.getSession();	 Catch:{ all -> 0x00ca }
        r3.createBuffers(r0);	 Catch:{ all -> 0x00ca }
        monitor-exit(r3);
        return;
    L_0x00c5:
        r0 = 1;
        r3.bufferallocations = r0;	 Catch:{ all -> 0x00ca }
        monitor-exit(r3);
        return;
    L_0x00ca:
        r0 = move-exception;
        monitor-exit(r3);
        goto L_0x00ce;
    L_0x00cd:
        throw r0;
    L_0x00ce:
        goto L_0x00cd;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.java_websocket.SSLSocketChannel2.processHandshake():void");
    }

    private synchronized ByteBuffer wrap(ByteBuffer byteBuffer) throws SSLException {
        this.outCrypt.compact();
        this.writeEngineResult = this.sslEngine.wrap(byteBuffer, this.outCrypt);
        this.outCrypt.flip();
        return this.outCrypt;
    }

    private synchronized java.nio.ByteBuffer unwrap() throws javax.net.ssl.SSLException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r4 = this;
        monitor-enter(r4);
        r0 = r4.readEngineResult;	 Catch:{ all -> 0x004f }
        r0 = r0.getStatus();	 Catch:{ all -> 0x004f }
        r1 = javax.net.ssl.SSLEngineResult.Status.CLOSED;	 Catch:{ all -> 0x004f }
        if (r0 != r1) goto L_0x0018;	 Catch:{ all -> 0x004f }
    L_0x000b:
        r0 = r4.sslEngine;	 Catch:{ all -> 0x004f }
        r0 = r0.getHandshakeStatus();	 Catch:{ all -> 0x004f }
        r1 = javax.net.ssl.SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING;	 Catch:{ all -> 0x004f }
        if (r0 != r1) goto L_0x0018;
    L_0x0015:
        r4.close();	 Catch:{ IOException -> 0x0018 }
    L_0x0018:
        r0 = r4.inData;	 Catch:{ all -> 0x004f }
        r0 = r0.remaining();	 Catch:{ all -> 0x004f }
        r1 = r4.sslEngine;	 Catch:{ all -> 0x004f }
        r2 = r4.inCrypt;	 Catch:{ all -> 0x004f }
        r3 = r4.inData;	 Catch:{ all -> 0x004f }
        r1 = r1.unwrap(r2, r3);	 Catch:{ all -> 0x004f }
        r4.readEngineResult = r1;	 Catch:{ all -> 0x004f }
        r1 = r4.readEngineResult;	 Catch:{ all -> 0x004f }
        r1 = r1.getStatus();	 Catch:{ all -> 0x004f }
        r2 = javax.net.ssl.SSLEngineResult.Status.OK;	 Catch:{ all -> 0x004f }
        if (r1 != r2) goto L_0x0046;	 Catch:{ all -> 0x004f }
    L_0x0034:
        r1 = r4.inData;	 Catch:{ all -> 0x004f }
        r1 = r1.remaining();	 Catch:{ all -> 0x004f }
        if (r0 != r1) goto L_0x0018;	 Catch:{ all -> 0x004f }
    L_0x003c:
        r0 = r4.sslEngine;	 Catch:{ all -> 0x004f }
        r0 = r0.getHandshakeStatus();	 Catch:{ all -> 0x004f }
        r1 = javax.net.ssl.SSLEngineResult.HandshakeStatus.NEED_UNWRAP;	 Catch:{ all -> 0x004f }
        if (r0 == r1) goto L_0x0018;	 Catch:{ all -> 0x004f }
    L_0x0046:
        r0 = r4.inData;	 Catch:{ all -> 0x004f }
        r0.flip();	 Catch:{ all -> 0x004f }
        r0 = r4.inData;	 Catch:{ all -> 0x004f }
        monitor-exit(r4);
        return r0;
    L_0x004f:
        r0 = move-exception;
        monitor-exit(r4);
        goto L_0x0053;
    L_0x0052:
        throw r0;
    L_0x0053:
        goto L_0x0052;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.java_websocket.SSLSocketChannel2.unwrap():java.nio.ByteBuffer");
    }

    protected void consumeDelegatedTasks() {
        while (true) {
            Runnable delegatedTask = this.sslEngine.getDelegatedTask();
            if (delegatedTask != null) {
                this.tasks.add(this.exec.submit(delegatedTask));
            } else {
                return;
            }
        }
    }

    protected void createBuffers(SSLSession sSLSession) {
        saveCryptedData();
        int packetBufferSize = sSLSession.getPacketBufferSize();
        sSLSession = Math.max(sSLSession.getApplicationBufferSize(), packetBufferSize);
        ByteBuffer byteBuffer = this.inData;
        if (byteBuffer == null) {
            this.inData = ByteBuffer.allocate(sSLSession);
            this.outCrypt = ByteBuffer.allocate(packetBufferSize);
            this.inCrypt = ByteBuffer.allocate(packetBufferSize);
        } else {
            if (byteBuffer.capacity() != sSLSession) {
                this.inData = ByteBuffer.allocate(sSLSession);
            }
            if (this.outCrypt.capacity() != packetBufferSize) {
                this.outCrypt = ByteBuffer.allocate(packetBufferSize);
            }
            if (this.inCrypt.capacity() != packetBufferSize) {
                this.inCrypt = ByteBuffer.allocate(packetBufferSize);
            }
        }
        if (!(this.inData.remaining() == null || this.log.isTraceEnabled() == null)) {
            this.log.trace(new String(this.inData.array(), this.inData.position(), this.inData.remaining()));
        }
        this.inData.rewind();
        this.inData.flip();
        if (!(this.inCrypt.remaining() == null || this.log.isTraceEnabled() == null)) {
            this.log.trace(new String(this.inCrypt.array(), this.inCrypt.position(), this.inCrypt.remaining()));
        }
        this.inCrypt.rewind();
        this.inCrypt.flip();
        this.outCrypt.rewind();
        this.outCrypt.flip();
        this.bufferallocations++;
    }

    public int write(ByteBuffer byteBuffer) throws IOException {
        if (isHandShakeComplete()) {
            byteBuffer = this.socketChannel.write(wrap(byteBuffer));
            if (this.writeEngineResult.getStatus() != Status.CLOSED) {
                return byteBuffer;
            }
            throw new EOFException("Connection is closed");
        }
        processHandshake();
        return null;
    }

    public int read(ByteBuffer byteBuffer) throws IOException {
        tryRestoreCryptedData();
        while (byteBuffer.hasRemaining()) {
            if (!isHandShakeComplete()) {
                if (isBlocking()) {
                    while (!isHandShakeComplete()) {
                        processHandshake();
                    }
                } else {
                    processHandshake();
                    if (!isHandShakeComplete()) {
                        return 0;
                    }
                }
            }
            int readRemaining = readRemaining(byteBuffer);
            if (readRemaining != 0) {
                return readRemaining;
            }
            this.inData.clear();
            if (this.inCrypt.hasRemaining()) {
                this.inCrypt.compact();
            } else {
                this.inCrypt.clear();
            }
            if ((isBlocking() || this.readEngineResult.getStatus() == Status.BUFFER_UNDERFLOW) && this.socketChannel.read(this.inCrypt) == -1) {
                return -1;
            }
            this.inCrypt.flip();
            unwrap();
            readRemaining = transfereTo(this.inData, byteBuffer);
            if (readRemaining != 0 || !isBlocking()) {
                return readRemaining;
            }
        }
        return 0;
    }

    private int readRemaining(ByteBuffer byteBuffer) throws SSLException {
        if (this.inData.hasRemaining()) {
            return transfereTo(this.inData, byteBuffer);
        }
        if (!this.inData.hasRemaining()) {
            this.inData.clear();
        }
        tryRestoreCryptedData();
        if (this.inCrypt.hasRemaining()) {
            unwrap();
            byteBuffer = transfereTo(this.inData, byteBuffer);
            if (this.readEngineResult.getStatus() == Status.CLOSED) {
                return -1;
            }
            if (byteBuffer > null) {
                return byteBuffer;
            }
        }
        return null;
    }

    public boolean isConnected() {
        return this.socketChannel.isConnected();
    }

    public void close() throws IOException {
        this.sslEngine.closeOutbound();
        this.sslEngine.getSession().invalidate();
        if (this.socketChannel.isOpen()) {
            this.socketChannel.write(wrap(emptybuffer));
        }
        this.socketChannel.close();
    }

    private boolean isHandShakeComplete() {
        HandshakeStatus handshakeStatus = this.sslEngine.getHandshakeStatus();
        if (handshakeStatus != HandshakeStatus.FINISHED) {
            if (handshakeStatus != HandshakeStatus.NOT_HANDSHAKING) {
                return false;
            }
        }
        return true;
    }

    public SelectableChannel configureBlocking(boolean z) throws IOException {
        return this.socketChannel.configureBlocking(z);
    }

    public boolean connect(SocketAddress socketAddress) throws IOException {
        return this.socketChannel.connect(socketAddress);
    }

    public boolean finishConnect() throws IOException {
        return this.socketChannel.finishConnect();
    }

    public Socket socket() {
        return this.socketChannel.socket();
    }

    public boolean isInboundDone() {
        return this.sslEngine.isInboundDone();
    }

    public boolean isOpen() {
        return this.socketChannel.isOpen();
    }

    public boolean isNeedWrite() {
        if (!this.outCrypt.hasRemaining()) {
            if (isHandShakeComplete()) {
                return false;
            }
        }
        return true;
    }

    public void writeMore() throws IOException {
        write(this.outCrypt);
    }

    public boolean isNeedRead() {
        if (this.saveCryptData == null && !this.inData.hasRemaining()) {
            if (!this.inCrypt.hasRemaining() || this.readEngineResult.getStatus() == Status.BUFFER_UNDERFLOW || this.readEngineResult.getStatus() == Status.CLOSED) {
                return false;
            }
        }
        return true;
    }

    public int readMore(ByteBuffer byteBuffer) throws SSLException {
        return readRemaining(byteBuffer);
    }

    private int transfereTo(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        int remaining = byteBuffer.remaining();
        int remaining2 = byteBuffer2.remaining();
        if (remaining > remaining2) {
            remaining = Math.min(remaining, remaining2);
            for (remaining2 = 0; remaining2 < remaining; remaining2++) {
                byteBuffer2.put(byteBuffer.get());
            }
            return remaining;
        }
        byteBuffer2.put(byteBuffer);
        return remaining;
    }

    public boolean isBlocking() {
        return this.socketChannel.isBlocking();
    }

    public SSLEngine getSSLEngine() {
        return this.sslEngine;
    }

    private void saveCryptedData() {
        ByteBuffer byteBuffer = this.inCrypt;
        if (byteBuffer != null && byteBuffer.remaining() > 0) {
            this.saveCryptData = new byte[this.inCrypt.remaining()];
            this.inCrypt.get(this.saveCryptData);
        }
    }

    private void tryRestoreCryptedData() {
        if (this.saveCryptData != null) {
            this.inCrypt.clear();
            this.inCrypt.put(this.saveCryptData);
            this.inCrypt.flip();
            this.saveCryptData = null;
        }
    }
}
