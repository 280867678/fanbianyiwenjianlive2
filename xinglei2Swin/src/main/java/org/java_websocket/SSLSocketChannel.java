package org.java_websocket;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;
import java.util.concurrent.ExecutorService;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult;
import javax.net.ssl.SSLEngineResult.HandshakeStatus;
import javax.net.ssl.SSLEngineResult.Status;
import javax.net.ssl.SSLException;
import org.java_websocket.interfaces.ISSLChannel;
import org.java_websocket.util.ByteBufferUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SSLSocketChannel implements WrappedByteChannel, ByteChannel, ISSLChannel {
    private final SSLEngine engine;
    private ExecutorService executor;
    private final Logger log = LoggerFactory.getLogger(SSLSocketChannel.class);
    private ByteBuffer myAppData;
    private ByteBuffer myNetData;
    private ByteBuffer peerAppData;
    private ByteBuffer peerNetData;
    private final SocketChannel socketChannel;

    /* renamed from: org.java_websocket.SSLSocketChannel$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus = new int[HandshakeStatus.values().length];
        static final /* synthetic */ int[] $SwitchMap$javax$net$ssl$SSLEngineResult$Status = new int[Status.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r0 = javax.net.ssl.SSLEngineResult.HandshakeStatus.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus = r0;
            r0 = 1;
            r1 = $SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = javax.net.ssl.SSLEngineResult.HandshakeStatus.FINISHED;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = r2.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1[r2] = r0;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r1 = 2;
            r2 = $SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus;	 Catch:{ NoSuchFieldError -> 0x001f }
            r3 = javax.net.ssl.SSLEngineResult.HandshakeStatus.NEED_UNWRAP;	 Catch:{ NoSuchFieldError -> 0x001f }
            r3 = r3.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2[r3] = r1;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r2 = 3;
            r3 = $SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus;	 Catch:{ NoSuchFieldError -> 0x002a }
            r4 = javax.net.ssl.SSLEngineResult.HandshakeStatus.NEED_WRAP;	 Catch:{ NoSuchFieldError -> 0x002a }
            r4 = r4.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r3[r4] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r3 = 4;
            r4 = $SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r5 = javax.net.ssl.SSLEngineResult.HandshakeStatus.NEED_TASK;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r5 = r5.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r4[r5] = r3;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            r4 = $SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r5 = javax.net.ssl.SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r5 = r5.ordinal();	 Catch:{ NoSuchFieldError -> 0x0040 }
            r6 = 5;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r4[r5] = r6;	 Catch:{ NoSuchFieldError -> 0x0040 }
        L_0x0040:
            r4 = javax.net.ssl.SSLEngineResult.Status.values();
            r4 = r4.length;
            r4 = new int[r4];
            $SwitchMap$javax$net$ssl$SSLEngineResult$Status = r4;
            r4 = $SwitchMap$javax$net$ssl$SSLEngineResult$Status;	 Catch:{ NoSuchFieldError -> 0x0053 }
            r5 = javax.net.ssl.SSLEngineResult.Status.OK;	 Catch:{ NoSuchFieldError -> 0x0053 }
            r5 = r5.ordinal();	 Catch:{ NoSuchFieldError -> 0x0053 }
            r4[r5] = r0;	 Catch:{ NoSuchFieldError -> 0x0053 }
        L_0x0053:
            r0 = $SwitchMap$javax$net$ssl$SSLEngineResult$Status;	 Catch:{ NoSuchFieldError -> 0x005d }
            r4 = javax.net.ssl.SSLEngineResult.Status.BUFFER_UNDERFLOW;	 Catch:{ NoSuchFieldError -> 0x005d }
            r4 = r4.ordinal();	 Catch:{ NoSuchFieldError -> 0x005d }
            r0[r4] = r1;	 Catch:{ NoSuchFieldError -> 0x005d }
        L_0x005d:
            r0 = $SwitchMap$javax$net$ssl$SSLEngineResult$Status;	 Catch:{ NoSuchFieldError -> 0x0067 }
            r1 = javax.net.ssl.SSLEngineResult.Status.BUFFER_OVERFLOW;	 Catch:{ NoSuchFieldError -> 0x0067 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0067 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0067 }
        L_0x0067:
            r0 = $SwitchMap$javax$net$ssl$SSLEngineResult$Status;	 Catch:{ NoSuchFieldError -> 0x0071 }
            r1 = javax.net.ssl.SSLEngineResult.Status.CLOSED;	 Catch:{ NoSuchFieldError -> 0x0071 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0071 }
            r0[r1] = r3;	 Catch:{ NoSuchFieldError -> 0x0071 }
        L_0x0071:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.java_websocket.SSLSocketChannel.1.<clinit>():void");
        }
    }

    public boolean isNeedWrite() {
        return false;
    }

    public void writeMore() throws IOException {
    }

    public SSLSocketChannel(SocketChannel socketChannel, SSLEngine sSLEngine, ExecutorService executorService, SelectionKey selectionKey) throws IOException {
        if (socketChannel == null || sSLEngine == null || this.executor == executorService) {
            throw new IllegalArgumentException("parameter must not be null");
        }
        this.socketChannel = socketChannel;
        this.engine = sSLEngine;
        this.executor = executorService;
        this.myNetData = ByteBuffer.allocate(this.engine.getSession().getPacketBufferSize());
        this.peerNetData = ByteBuffer.allocate(this.engine.getSession().getPacketBufferSize());
        this.engine.beginHandshake();
        if (doHandshake() == null) {
            try {
                this.socketChannel.close();
            } catch (SocketChannel socketChannel2) {
                this.log.error("Exception during the closing of the channel", socketChannel2);
            }
        } else if (selectionKey != null) {
            selectionKey.interestOps(selectionKey.interestOps() | 4);
        }
    }

    public synchronized int read(ByteBuffer byteBuffer) throws IOException {
        if (!byteBuffer.hasRemaining()) {
            return null;
        }
        if (this.peerAppData.hasRemaining()) {
            this.peerAppData.flip();
            return ByteBufferUtils.transferByteBuffer(this.peerAppData, byteBuffer);
        }
        this.peerNetData.compact();
        int read = this.socketChannel.read(this.peerNetData);
        if (read <= 0) {
            if (!this.peerNetData.hasRemaining()) {
                if (read < 0) {
                    handleEndOfStream();
                }
                ByteBufferUtils.transferByteBuffer(this.peerAppData, byteBuffer);
                return read;
            }
        }
        this.peerNetData.flip();
        if (this.peerNetData.hasRemaining()) {
            this.peerAppData.compact();
            try {
                SSLEngineResult unwrap = this.engine.unwrap(this.peerNetData, this.peerAppData);
                int i = AnonymousClass1.$SwitchMap$javax$net$ssl$SSLEngineResult$Status[unwrap.getStatus().ordinal()];
                if (i == 1) {
                    this.peerAppData.flip();
                    return ByteBufferUtils.transferByteBuffer(this.peerAppData, byteBuffer);
                } else if (i == 2) {
                    this.peerAppData.flip();
                    return ByteBufferUtils.transferByteBuffer(this.peerAppData, byteBuffer);
                } else if (i == 3) {
                    this.peerAppData = enlargeApplicationBuffer(this.peerAppData);
                    return read(byteBuffer);
                } else if (i == 4) {
                    closeConnection();
                    byteBuffer.clear();
                    return -1;
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Invalid SSL status: ");
                    stringBuilder.append(unwrap.getStatus());
                    throw new IllegalStateException(stringBuilder.toString());
                }
            } catch (ByteBuffer byteBuffer2) {
                this.log.error("SSLExcpetion during unwrap", byteBuffer2);
                throw byteBuffer2;
            }
        }
        ByteBufferUtils.transferByteBuffer(this.peerAppData, byteBuffer2);
        return read;
    }

    public synchronized int write(ByteBuffer byteBuffer) throws IOException {
        int i = 0;
        while (byteBuffer.hasRemaining()) {
            this.myNetData.clear();
            SSLEngineResult wrap = this.engine.wrap(byteBuffer, this.myNetData);
            int i2 = AnonymousClass1.$SwitchMap$javax$net$ssl$SSLEngineResult$Status[wrap.getStatus().ordinal()];
            if (i2 == 1) {
                this.myNetData.flip();
                while (this.myNetData.hasRemaining()) {
                    i += this.socketChannel.write(this.myNetData);
                }
            } else if (i2 == 2) {
                throw new SSLException("Buffer underflow occured after a wrap. I don't think we should ever get here.");
            } else if (i2 == 3) {
                this.myNetData = enlargePacketBuffer(this.myNetData);
            } else if (i2 == 4) {
                closeConnection();
                return 0;
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Invalid SSL status: ");
                stringBuilder.append(wrap.getStatus());
                throw new IllegalStateException(stringBuilder.toString());
            }
        }
        return i;
    }

    private boolean doHandshake() throws java.io.IOException {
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
        r11 = this;
        r0 = r11.engine;
        r0 = r0.getSession();
        r0 = r0.getApplicationBufferSize();
        r1 = java.nio.ByteBuffer.allocate(r0);
        r11.myAppData = r1;
        r0 = java.nio.ByteBuffer.allocate(r0);
        r11.peerAppData = r0;
        r0 = r11.myNetData;
        r0.clear();
        r0 = r11.peerNetData;
        r0.clear();
        r0 = r11.engine;
        r0 = r0.getHandshakeStatus();
        r1 = 0;
        r2 = r0;
        r0 = 0;
    L_0x0029:
        r3 = 1;
        if (r0 != 0) goto L_0x01c4;
    L_0x002c:
        r4 = org.java_websocket.SSLSocketChannel.AnonymousClass1.$SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus;
        r5 = r2.ordinal();
        r4 = r4[r5];
        if (r4 == r3) goto L_0x01b1;
    L_0x0036:
        r5 = "Invalid SSL status: ";
        r6 = 4;
        r7 = 3;
        r8 = 2;
        if (r4 == r8) goto L_0x0108;
    L_0x003d:
        if (r4 == r7) goto L_0x006f;
    L_0x003f:
        if (r4 == r6) goto L_0x005a;
    L_0x0041:
        r3 = 5;
        if (r4 != r3) goto L_0x0045;
    L_0x0044:
        goto L_0x0029;
    L_0x0045:
        r0 = new java.lang.IllegalStateException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r1.append(r5);
        r1.append(r2);
        r1 = r1.toString();
        r0.<init>(r1);
        throw r0;
    L_0x005a:
        r2 = r11.engine;
        r2 = r2.getDelegatedTask();
        if (r2 == 0) goto L_0x0068;
    L_0x0062:
        r3 = r11.executor;
        r3.execute(r2);
        goto L_0x005a;
    L_0x0068:
        r2 = r11.engine;
        r2 = r2.getHandshakeStatus();
        goto L_0x0029;
    L_0x006f:
        r2 = r11.myNetData;
        r2.clear();
        r2 = r11.engine;	 Catch:{ SSLException -> 0x00fb }
        r4 = r11.myAppData;	 Catch:{ SSLException -> 0x00fb }
        r9 = r11.myNetData;	 Catch:{ SSLException -> 0x00fb }
        r2 = r2.wrap(r4, r9);	 Catch:{ SSLException -> 0x00fb }
        r4 = r2.getHandshakeStatus();	 Catch:{ SSLException -> 0x00fb }
        r9 = org.java_websocket.SSLSocketChannel.AnonymousClass1.$SwitchMap$javax$net$ssl$SSLEngineResult$Status;
        r10 = r2.getStatus();
        r10 = r10.ordinal();
        r9 = r9[r10];
        if (r9 == r3) goto L_0x00e3;
    L_0x0090:
        if (r9 == r8) goto L_0x00db;
    L_0x0092:
        if (r9 == r7) goto L_0x00d2;
    L_0x0094:
        if (r9 != r6) goto L_0x00b9;
    L_0x0096:
        r2 = r11.myNetData;	 Catch:{ Exception -> 0x00b1 }
        r2.flip();	 Catch:{ Exception -> 0x00b1 }
    L_0x009b:
        r2 = r11.myNetData;	 Catch:{ Exception -> 0x00b1 }
        r2 = r2.hasRemaining();	 Catch:{ Exception -> 0x00b1 }
        if (r2 == 0) goto L_0x00ab;	 Catch:{ Exception -> 0x00b1 }
    L_0x00a3:
        r2 = r11.socketChannel;	 Catch:{ Exception -> 0x00b1 }
        r3 = r11.myNetData;	 Catch:{ Exception -> 0x00b1 }
        r2.write(r3);	 Catch:{ Exception -> 0x00b1 }
        goto L_0x009b;	 Catch:{ Exception -> 0x00b1 }
    L_0x00ab:
        r2 = r11.peerNetData;	 Catch:{ Exception -> 0x00b1 }
        r2.clear();	 Catch:{ Exception -> 0x00b1 }
        goto L_0x00f8;
    L_0x00b1:
        r2 = r11.engine;
        r2 = r2.getHandshakeStatus();
        goto L_0x0029;
    L_0x00b9:
        r0 = new java.lang.IllegalStateException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r1.append(r5);
        r2 = r2.getStatus();
        r1.append(r2);
        r1 = r1.toString();
        r0.<init>(r1);
        throw r0;
    L_0x00d2:
        r2 = r11.myNetData;
        r2 = r11.enlargePacketBuffer(r2);
        r11.myNetData = r2;
        goto L_0x00f8;
    L_0x00db:
        r0 = new javax.net.ssl.SSLException;
        r1 = "Buffer underflow occured after a wrap. I don't think we should ever get here.";
        r0.<init>(r1);
        throw r0;
    L_0x00e3:
        r2 = r11.myNetData;
        r2.flip();
    L_0x00e8:
        r2 = r11.myNetData;
        r2 = r2.hasRemaining();
        if (r2 == 0) goto L_0x00f8;
    L_0x00f0:
        r2 = r11.socketChannel;
        r3 = r11.myNetData;
        r2.write(r3);
        goto L_0x00e8;
    L_0x00f8:
        r2 = r4;
        goto L_0x0029;
    L_0x00fb:
        r2 = r11.engine;
        r2.closeOutbound();
        r2 = r11.engine;
        r2 = r2.getHandshakeStatus();
        goto L_0x0029;
    L_0x0108:
        r2 = r11.socketChannel;
        r4 = r11.peerNetData;
        r2 = r2.read(r4);
        if (r2 >= 0) goto L_0x0135;
    L_0x0112:
        r2 = r11.engine;
        r2 = r2.isInboundDone();
        if (r2 == 0) goto L_0x0123;
    L_0x011a:
        r2 = r11.engine;
        r2 = r2.isOutboundDone();
        if (r2 == 0) goto L_0x0123;
    L_0x0122:
        return r1;
    L_0x0123:
        r2 = r11.engine;	 Catch:{ SSLException -> 0x0128 }
        r2.closeInbound();	 Catch:{ SSLException -> 0x0128 }
    L_0x0128:
        r2 = r11.engine;
        r2.closeOutbound();
        r2 = r11.engine;
        r2 = r2.getHandshakeStatus();
        goto L_0x0029;
    L_0x0135:
        r2 = r11.peerNetData;
        r2.flip();
        r2 = r11.engine;	 Catch:{ SSLException -> 0x01a4 }
        r4 = r11.peerNetData;	 Catch:{ SSLException -> 0x01a4 }
        r9 = r11.peerAppData;	 Catch:{ SSLException -> 0x01a4 }
        r2 = r2.unwrap(r4, r9);	 Catch:{ SSLException -> 0x01a4 }
        r4 = r11.peerNetData;	 Catch:{ SSLException -> 0x01a4 }
        r4.compact();	 Catch:{ SSLException -> 0x01a4 }
        r4 = r2.getHandshakeStatus();	 Catch:{ SSLException -> 0x01a4 }
        r9 = org.java_websocket.SSLSocketChannel.AnonymousClass1.$SwitchMap$javax$net$ssl$SSLEngineResult$Status;
        r10 = r2.getStatus();
        r10 = r10.ordinal();
        r9 = r9[r10];
        if (r9 == r3) goto L_0x00f8;
    L_0x015b:
        if (r9 == r8) goto L_0x019a;
    L_0x015d:
        if (r9 == r7) goto L_0x0190;
    L_0x015f:
        if (r9 != r6) goto L_0x0177;
    L_0x0161:
        r2 = r11.engine;
        r2 = r2.isOutboundDone();
        if (r2 == 0) goto L_0x016a;
    L_0x0169:
        return r1;
    L_0x016a:
        r2 = r11.engine;
        r2.closeOutbound();
        r2 = r11.engine;
        r2 = r2.getHandshakeStatus();
        goto L_0x0029;
    L_0x0177:
        r0 = new java.lang.IllegalStateException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r1.append(r5);
        r2 = r2.getStatus();
        r1.append(r2);
        r1 = r1.toString();
        r0.<init>(r1);
        throw r0;
    L_0x0190:
        r2 = r11.peerAppData;
        r2 = r11.enlargeApplicationBuffer(r2);
        r11.peerAppData = r2;
        goto L_0x00f8;
    L_0x019a:
        r2 = r11.peerNetData;
        r2 = r11.handleBufferUnderflow(r2);
        r11.peerNetData = r2;
        goto L_0x00f8;
    L_0x01a4:
        r2 = r11.engine;
        r2.closeOutbound();
        r2 = r11.engine;
        r2 = r2.getHandshakeStatus();
        goto L_0x0029;
    L_0x01b1:
        r0 = r11.peerNetData;
        r0 = r0.hasRemaining();
        r0 = r0 ^ r3;
        if (r0 == 0) goto L_0x01bb;
    L_0x01ba:
        return r3;
    L_0x01bb:
        r3 = r11.socketChannel;
        r4 = r11.peerNetData;
        r3.write(r4);
        goto L_0x0029;
    L_0x01c4:
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.java_websocket.SSLSocketChannel.doHandshake():boolean");
    }

    private ByteBuffer enlargePacketBuffer(ByteBuffer byteBuffer) {
        return enlargeBuffer(byteBuffer, this.engine.getSession().getPacketBufferSize());
    }

    private ByteBuffer enlargeApplicationBuffer(ByteBuffer byteBuffer) {
        return enlargeBuffer(byteBuffer, this.engine.getSession().getApplicationBufferSize());
    }

    private ByteBuffer enlargeBuffer(ByteBuffer byteBuffer, int i) {
        if (i > byteBuffer.capacity()) {
            return ByteBuffer.allocate(i);
        }
        return ByteBuffer.allocate(byteBuffer.capacity() * 2);
    }

    private ByteBuffer handleBufferUnderflow(ByteBuffer byteBuffer) {
        if (this.engine.getSession().getPacketBufferSize() < byteBuffer.limit()) {
            return byteBuffer;
        }
        ByteBuffer enlargePacketBuffer = enlargePacketBuffer(byteBuffer);
        byteBuffer.flip();
        enlargePacketBuffer.put(byteBuffer);
        return enlargePacketBuffer;
    }

    private void closeConnection() throws java.io.IOException {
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
        r0 = r1.engine;
        r0.closeOutbound();
        r1.doHandshake();	 Catch:{ IOException -> 0x0008 }
    L_0x0008:
        r0 = r1.socketChannel;
        r0.close();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.java_websocket.SSLSocketChannel.closeConnection():void");
    }

    private void handleEndOfStream() throws java.io.IOException {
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
        r2 = this;
        r0 = r2.engine;	 Catch:{ Exception -> 0x0006 }
        r0.closeInbound();	 Catch:{ Exception -> 0x0006 }
        goto L_0x000d;
    L_0x0006:
        r0 = r2.log;
        r1 = "This engine was forced to close inbound, without having received the proper SSL/TLS close notification message from the peer, due to end of stream.";
        r0.error(r1);
    L_0x000d:
        r2.closeConnection();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.java_websocket.SSLSocketChannel.handleEndOfStream():void");
    }

    public boolean isNeedRead() {
        if (!this.peerNetData.hasRemaining()) {
            if (!this.peerAppData.hasRemaining()) {
                return false;
            }
        }
        return true;
    }

    public int readMore(ByteBuffer byteBuffer) throws IOException {
        return read(byteBuffer);
    }

    public boolean isBlocking() {
        return this.socketChannel.isBlocking();
    }

    public boolean isOpen() {
        return this.socketChannel.isOpen();
    }

    public void close() throws IOException {
        closeConnection();
    }

    public SSLEngine getSSLEngine() {
        return this.engine;
    }
}
