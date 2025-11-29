package com.squareup.okhttp.internal.spdy;

import com.squareup.okhttp.Protocol;
import com.squareup.okhttp.internal.NamedRunnable;
import com.squareup.okhttp.internal.Util;
import com.squareup.okhttp.internal.spdy.FrameReader.Handler;
import java.io.Closeable;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;

public final class SpdyConnection implements Closeable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int OKHTTP_CLIENT_WINDOW_SIZE = 16777216;
    private static final ExecutorService executor = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), Util.threadFactory("OkHttp SpdyConnection", true));
    long bytesLeftInWriteWindow;
    final boolean client;
    private final Set<Integer> currentPushRequests;
    final FrameWriter frameWriter;
    private final IncomingStreamHandler handler;
    private final String hostName;
    private long idleStartTimeNs;
    private int lastGoodStreamId;
    final long maxFrameSize;
    private int nextPingId;
    private int nextStreamId;
    final Settings okHttpSettings;
    final Settings peerSettings;
    private Map<Integer, Ping> pings;
    final Protocol protocol;
    private final ExecutorService pushExecutor;
    private final PushObserver pushObserver;
    final Reader readerRunnable;
    private boolean receivedInitialPeerSettings;
    private boolean shutdown;
    final Socket socket;
    private final Map<Integer, SpdyStream> streams;
    long unacknowledgedBytesRead;
    final Variant variant;

    public static class Builder {
        private boolean client;
        private IncomingStreamHandler handler;
        private String hostName;
        private Protocol protocol;
        private PushObserver pushObserver;
        private Socket socket;

        public Builder(boolean z, Socket socket) throws IOException {
            this(((InetSocketAddress) socket.getRemoteSocketAddress()).getHostName(), z, socket);
        }

        public Builder(String str, boolean z, Socket socket) throws IOException {
            this.handler = IncomingStreamHandler.REFUSE_INCOMING_STREAMS;
            this.protocol = Protocol.SPDY_3;
            this.pushObserver = PushObserver.CANCEL;
            this.hostName = str;
            this.client = z;
            this.socket = socket;
        }

        public Builder handler(IncomingStreamHandler incomingStreamHandler) {
            this.handler = incomingStreamHandler;
            return this;
        }

        public Builder protocol(Protocol protocol) {
            this.protocol = protocol;
            return this;
        }

        public Builder pushObserver(PushObserver pushObserver) {
            this.pushObserver = pushObserver;
            return this;
        }

        public SpdyConnection build() throws IOException {
            return new SpdyConnection();
        }
    }

    class Reader extends NamedRunnable implements Handler {
        FrameReader frameReader;

        public void ackSettings() {
        }

        public void alternateService(int i, String str, ByteString byteString, String str2, int i2, long j) {
        }

        public void priority(int i, int i2, int i3, boolean z) {
        }

        private Reader() {
            super("OkHttp %s", r3.hostName);
        }

        protected void execute() {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r5 = this;
            r0 = com.squareup.okhttp.internal.spdy.ErrorCode.INTERNAL_ERROR;
            r1 = com.squareup.okhttp.internal.spdy.SpdyConnection.this;	 Catch:{ IOException -> 0x003a, all -> 0x0037 }
            r1 = r1.variant;	 Catch:{ IOException -> 0x003a, all -> 0x0037 }
            r2 = com.squareup.okhttp.internal.spdy.SpdyConnection.this;	 Catch:{ IOException -> 0x003a, all -> 0x0037 }
            r2 = r2.socket;	 Catch:{ IOException -> 0x003a, all -> 0x0037 }
            r2 = okio.Okio.source(r2);	 Catch:{ IOException -> 0x003a, all -> 0x0037 }
            r2 = okio.Okio.buffer(r2);	 Catch:{ IOException -> 0x003a, all -> 0x0037 }
            r3 = com.squareup.okhttp.internal.spdy.SpdyConnection.this;	 Catch:{ IOException -> 0x003a, all -> 0x0037 }
            r3 = r3.client;	 Catch:{ IOException -> 0x003a, all -> 0x0037 }
            r1 = r1.newReader(r2, r3);	 Catch:{ IOException -> 0x003a, all -> 0x0037 }
            r5.frameReader = r1;	 Catch:{ IOException -> 0x003a, all -> 0x0037 }
            r1 = com.squareup.okhttp.internal.spdy.SpdyConnection.this;	 Catch:{ IOException -> 0x003a, all -> 0x0037 }
            r1 = r1.client;	 Catch:{ IOException -> 0x003a, all -> 0x0037 }
            if (r1 != 0) goto L_0x0027;	 Catch:{ IOException -> 0x003a, all -> 0x0037 }
        L_0x0022:
            r1 = r5.frameReader;	 Catch:{ IOException -> 0x003a, all -> 0x0037 }
            r1.readConnectionPreface();	 Catch:{ IOException -> 0x003a, all -> 0x0037 }
        L_0x0027:
            r1 = r5.frameReader;	 Catch:{ IOException -> 0x003a, all -> 0x0037 }
            r1 = r1.nextFrame(r5);	 Catch:{ IOException -> 0x003a, all -> 0x0037 }
            if (r1 == 0) goto L_0x0030;	 Catch:{ IOException -> 0x003a, all -> 0x0037 }
        L_0x002f:
            goto L_0x0027;	 Catch:{ IOException -> 0x003a, all -> 0x0037 }
        L_0x0030:
            r1 = com.squareup.okhttp.internal.spdy.ErrorCode.NO_ERROR;	 Catch:{ IOException -> 0x003a, all -> 0x0037 }
            r0 = com.squareup.okhttp.internal.spdy.ErrorCode.CANCEL;	 Catch:{ IOException -> 0x003b }
            r2 = com.squareup.okhttp.internal.spdy.SpdyConnection.this;	 Catch:{ IOException -> 0x0044 }
            goto L_0x0041;
        L_0x0037:
            r1 = move-exception;
            r2 = r0;
            goto L_0x004e;
        L_0x003a:
            r1 = r0;
        L_0x003b:
            r1 = com.squareup.okhttp.internal.spdy.ErrorCode.PROTOCOL_ERROR;	 Catch:{ all -> 0x004a }
            r0 = com.squareup.okhttp.internal.spdy.ErrorCode.PROTOCOL_ERROR;	 Catch:{ all -> 0x004a }
            r2 = com.squareup.okhttp.internal.spdy.SpdyConnection.this;	 Catch:{ IOException -> 0x0044 }
        L_0x0041:
            r2.close(r1, r0);	 Catch:{ IOException -> 0x0044 }
        L_0x0044:
            r0 = r5.frameReader;
            com.squareup.okhttp.internal.Util.closeQuietly(r0);
            return;
        L_0x004a:
            r2 = move-exception;
            r4 = r2;
            r2 = r1;
            r1 = r4;
        L_0x004e:
            r3 = com.squareup.okhttp.internal.spdy.SpdyConnection.this;	 Catch:{ IOException -> 0x0053 }
            r3.close(r2, r0);	 Catch:{ IOException -> 0x0053 }
        L_0x0053:
            r0 = r5.frameReader;
            com.squareup.okhttp.internal.Util.closeQuietly(r0);
            goto L_0x005a;
        L_0x0059:
            throw r1;
        L_0x005a:
            goto L_0x0059;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.spdy.SpdyConnection.Reader.execute():void");
        }

        public void data(boolean z, int i, BufferedSource bufferedSource, int i2) throws IOException {
            if (SpdyConnection.this.pushedStream(i)) {
                SpdyConnection.this.pushDataLater(i, bufferedSource, i2, z);
                return;
            }
            SpdyStream stream = SpdyConnection.this.getStream(i);
            if (stream == null) {
                SpdyConnection.this.writeSynResetLater(i, ErrorCode.INVALID_STREAM);
                bufferedSource.skip((long) i2);
                return;
            }
            stream.receiveData(bufferedSource, i2);
            if (z) {
                stream.receiveFin();
            }
        }

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void headers(boolean r9, boolean r10, int r11, int r12, java.util.List<com.squareup.okhttp.internal.spdy.Header> r13, com.squareup.okhttp.internal.spdy.HeadersMode r14) {
            /*
            r8 = this;
            r12 = com.squareup.okhttp.internal.spdy.SpdyConnection.this;
            r12 = r12.pushedStream(r11);
            if (r12 == 0) goto L_0x000e;
        L_0x0008:
            r9 = com.squareup.okhttp.internal.spdy.SpdyConnection.this;
            r9.pushHeadersLater(r11, r13, r10);
            return;
        L_0x000e:
            r12 = com.squareup.okhttp.internal.spdy.SpdyConnection.this;
            monitor-enter(r12);
            r0 = com.squareup.okhttp.internal.spdy.SpdyConnection.this;	 Catch:{ all -> 0x00a5 }
            r0 = r0.shutdown;	 Catch:{ all -> 0x00a5 }
            if (r0 == 0) goto L_0x001b;
        L_0x0019:
            monitor-exit(r12);	 Catch:{ all -> 0x00a5 }
            return;
        L_0x001b:
            r0 = com.squareup.okhttp.internal.spdy.SpdyConnection.this;	 Catch:{ all -> 0x00a5 }
            r0 = r0.getStream(r11);	 Catch:{ all -> 0x00a5 }
            if (r0 != 0) goto L_0x008a;
        L_0x0023:
            r14 = r14.failIfStreamAbsent();	 Catch:{ all -> 0x00a5 }
            if (r14 == 0) goto L_0x0032;
        L_0x0029:
            r9 = com.squareup.okhttp.internal.spdy.SpdyConnection.this;	 Catch:{ all -> 0x00a5 }
            r10 = com.squareup.okhttp.internal.spdy.ErrorCode.INVALID_STREAM;	 Catch:{ all -> 0x00a5 }
            r9.writeSynResetLater(r11, r10);	 Catch:{ all -> 0x00a5 }
            monitor-exit(r12);	 Catch:{ all -> 0x00a5 }
            return;
        L_0x0032:
            r14 = com.squareup.okhttp.internal.spdy.SpdyConnection.this;	 Catch:{ all -> 0x00a5 }
            r14 = r14.lastGoodStreamId;	 Catch:{ all -> 0x00a5 }
            if (r11 > r14) goto L_0x003c;
        L_0x003a:
            monitor-exit(r12);	 Catch:{ all -> 0x00a5 }
            return;
        L_0x003c:
            r14 = r11 % 2;
            r0 = com.squareup.okhttp.internal.spdy.SpdyConnection.this;	 Catch:{ all -> 0x00a5 }
            r0 = r0.nextStreamId;	 Catch:{ all -> 0x00a5 }
            r1 = 2;
            r0 = r0 % r1;
            if (r14 != r0) goto L_0x004a;
        L_0x0048:
            monitor-exit(r12);	 Catch:{ all -> 0x00a5 }
            return;
        L_0x004a:
            r14 = new com.squareup.okhttp.internal.spdy.SpdyStream;	 Catch:{ all -> 0x00a5 }
            r4 = com.squareup.okhttp.internal.spdy.SpdyConnection.this;	 Catch:{ all -> 0x00a5 }
            r2 = r14;
            r3 = r11;
            r5 = r9;
            r6 = r10;
            r7 = r13;
            r2.<init>(r3, r4, r5, r6, r7);	 Catch:{ all -> 0x00a5 }
            r9 = com.squareup.okhttp.internal.spdy.SpdyConnection.this;	 Catch:{ all -> 0x00a5 }
            r9.lastGoodStreamId = r11;	 Catch:{ all -> 0x00a5 }
            r9 = com.squareup.okhttp.internal.spdy.SpdyConnection.this;	 Catch:{ all -> 0x00a5 }
            r9 = r9.streams;	 Catch:{ all -> 0x00a5 }
            r10 = java.lang.Integer.valueOf(r11);	 Catch:{ all -> 0x00a5 }
            r9.put(r10, r14);	 Catch:{ all -> 0x00a5 }
            r9 = com.squareup.okhttp.internal.spdy.SpdyConnection.executor;	 Catch:{ all -> 0x00a5 }
            r10 = new com.squareup.okhttp.internal.spdy.SpdyConnection$Reader$1;	 Catch:{ all -> 0x00a5 }
            r13 = "OkHttp %s stream %d";
            r0 = new java.lang.Object[r1];	 Catch:{ all -> 0x00a5 }
            r1 = 0;
            r2 = com.squareup.okhttp.internal.spdy.SpdyConnection.this;	 Catch:{ all -> 0x00a5 }
            r2 = r2.hostName;	 Catch:{ all -> 0x00a5 }
            r0[r1] = r2;	 Catch:{ all -> 0x00a5 }
            r1 = 1;
            r11 = java.lang.Integer.valueOf(r11);	 Catch:{ all -> 0x00a5 }
            r0[r1] = r11;	 Catch:{ all -> 0x00a5 }
            r10.<init>(r13, r0, r14);	 Catch:{ all -> 0x00a5 }
            r9.submit(r10);	 Catch:{ all -> 0x00a5 }
            monitor-exit(r12);	 Catch:{ all -> 0x00a5 }
            return;
        L_0x008a:
            monitor-exit(r12);	 Catch:{ all -> 0x00a5 }
            r9 = r14.failIfStreamPresent();
            if (r9 == 0) goto L_0x009c;
        L_0x0091:
            r9 = com.squareup.okhttp.internal.spdy.ErrorCode.PROTOCOL_ERROR;
            r0.closeLater(r9);
            r9 = com.squareup.okhttp.internal.spdy.SpdyConnection.this;
            r9.removeStream(r11);
            return;
        L_0x009c:
            r0.receiveHeaders(r13, r14);
            if (r10 == 0) goto L_0x00a4;
        L_0x00a1:
            r0.receiveFin();
        L_0x00a4:
            return;
        L_0x00a5:
            r9 = move-exception;
            monitor-exit(r12);	 Catch:{ all -> 0x00a5 }
            throw r9;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.spdy.SpdyConnection.Reader.headers(boolean, boolean, int, int, java.util.List, com.squareup.okhttp.internal.spdy.HeadersMode):void");
        }

        public void rstStream(int i, ErrorCode errorCode) {
            if (SpdyConnection.this.pushedStream(i)) {
                SpdyConnection.this.pushResetLater(i, errorCode);
                return;
            }
            i = SpdyConnection.this.removeStream(i);
            if (i != 0) {
                i.receiveRstStream(errorCode);
            }
        }

        public void settings(boolean z, Settings settings) {
            synchronized (SpdyConnection.this) {
                boolean initialWindowSize = SpdyConnection.this.peerSettings.getInitialWindowSize(65536);
                if (z) {
                    SpdyConnection.this.peerSettings.clear();
                }
                SpdyConnection.this.peerSettings.merge(settings);
                if (SpdyConnection.this.getProtocol() == Protocol.HTTP_2) {
                    ackSettingsLater();
                }
                z = SpdyConnection.this.peerSettings.getInitialWindowSize(65536);
                SpdyStream[] spdyStreamArr = null;
                if (z || z == initialWindowSize) {
                    z = false;
                } else {
                    z = (long) (z - initialWindowSize);
                    if (!SpdyConnection.this.receivedInitialPeerSettings) {
                        SpdyConnection.this.addBytesToWriteWindow(z);
                        SpdyConnection.this.receivedInitialPeerSettings = true;
                    }
                    if (!SpdyConnection.this.streams.isEmpty()) {
                        spdyStreamArr = (SpdyStream[]) SpdyConnection.this.streams.values().toArray(new SpdyStream[SpdyConnection.this.streams.size()]);
                    }
                }
            }
            if (spdyStreamArr != null && z) {
                for (SpdyStream spdyStream : SpdyConnection.this.streams.values()) {
                    synchronized (spdyStream) {
                        spdyStream.addBytesToWriteWindow(z);
                    }
                }
            }
        }

        private void ackSettingsLater() {
            SpdyConnection.executor.submit(new NamedRunnable("OkHttp %s ACK Settings", SpdyConnection.this.hostName) {
                public void execute() {
                    /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                    /*
                    r1 = this;
                    r0 = com.squareup.okhttp.internal.spdy.SpdyConnection.Reader.this;	 Catch:{ IOException -> 0x0009 }
                    r0 = com.squareup.okhttp.internal.spdy.SpdyConnection.this;	 Catch:{ IOException -> 0x0009 }
                    r0 = r0.frameWriter;	 Catch:{ IOException -> 0x0009 }
                    r0.ackSettings();	 Catch:{ IOException -> 0x0009 }
                L_0x0009:
                    return;
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.spdy.SpdyConnection.Reader.2.execute():void");
                }
            });
        }

        public void ping(boolean z, int i, int i2) {
            if (z) {
                z = SpdyConnection.this.removePing(i);
                if (z) {
                    z.receive();
                    return;
                }
                return;
            }
            SpdyConnection.this.writePingLater(true, i, i2, null);
        }

        public void goAway(int i, ErrorCode errorCode, ByteString byteString) {
            byteString.size();
            synchronized (SpdyConnection.this) {
                SpdyConnection.this.shutdown = true;
                byteString = SpdyConnection.this.streams.entrySet().iterator();
                while (byteString.hasNext()) {
                    Entry entry = (Entry) byteString.next();
                    if (((Integer) entry.getKey()).intValue() > i && ((SpdyStream) entry.getValue()).isLocallyInitiated()) {
                        ((SpdyStream) entry.getValue()).receiveRstStream(ErrorCode.REFUSED_STREAM);
                        byteString.remove();
                    }
                }
            }
        }

        public void windowUpdate(int i, long j) {
            if (i == 0) {
                synchronized (SpdyConnection.this) {
                    i = SpdyConnection.this;
                    i.bytesLeftInWriteWindow += j;
                    SpdyConnection.this.notifyAll();
                }
                return;
            }
            i = SpdyConnection.this.getStream(i);
            if (i != 0) {
                synchronized (i) {
                    i.addBytesToWriteWindow(j);
                }
            }
        }

        public void pushPromise(int i, int i2, List<Header> list) {
            SpdyConnection.this.pushRequestLater(i2, list);
        }
    }

    static {
        Class cls = SpdyConnection.class;
    }

    private SpdyConnection(Builder builder) throws IOException {
        this.streams = new HashMap();
        this.idleStartTimeNs = System.nanoTime();
        this.unacknowledgedBytesRead = 0;
        this.okHttpSettings = new Settings();
        this.peerSettings = new Settings();
        this.receivedInitialPeerSettings = false;
        this.currentPushRequests = new LinkedHashSet();
        this.protocol = builder.protocol;
        this.pushObserver = builder.pushObserver;
        this.client = builder.client;
        this.handler = builder.handler;
        int i = 2;
        this.nextStreamId = builder.client ? 1 : 2;
        if (builder.client && this.protocol == Protocol.HTTP_2) {
            this.nextStreamId += 2;
        }
        if (builder.client) {
            i = 1;
        }
        this.nextPingId = i;
        if (builder.client) {
            this.okHttpSettings.set(7, 0, 16777216);
        }
        this.hostName = builder.hostName;
        Protocol protocol = this.protocol;
        if (protocol == Protocol.HTTP_2) {
            this.variant = new Http20Draft12();
            this.pushExecutor = new ThreadPoolExecutor(0, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), Util.threadFactory(String.format("OkHttp %s Push Observer", new Object[]{this.hostName}), true));
        } else if (protocol == Protocol.SPDY_3) {
            this.variant = new Spdy3();
            this.pushExecutor = null;
        } else {
            throw new AssertionError(protocol);
        }
        this.bytesLeftInWriteWindow = (long) this.peerSettings.getInitialWindowSize(65536);
        this.socket = builder.socket;
        this.frameWriter = this.variant.newWriter(Okio.buffer(Okio.sink(builder.socket)), this.client);
        this.maxFrameSize = (long) this.variant.maxFrameSize();
        this.readerRunnable = new Reader();
        new Thread(this.readerRunnable).start();
    }

    public Protocol getProtocol() {
        return this.protocol;
    }

    public synchronized int openStreamCount() {
        return this.streams.size();
    }

    synchronized SpdyStream getStream(int i) {
        return (SpdyStream) this.streams.get(Integer.valueOf(i));
    }

    synchronized SpdyStream removeStream(int i) {
        SpdyStream spdyStream;
        spdyStream = (SpdyStream) this.streams.remove(Integer.valueOf(i));
        if (spdyStream != null && this.streams.isEmpty()) {
            setIdle(true);
        }
        return spdyStream;
    }

    private synchronized void setIdle(boolean z) {
        this.idleStartTimeNs = z ? System.nanoTime() : Long.MAX_VALUE;
    }

    public synchronized boolean isIdle() {
        return this.idleStartTimeNs != Long.MAX_VALUE;
    }

    public synchronized long getIdleStartTimeNs() {
        return this.idleStartTimeNs;
    }

    public SpdyStream pushStream(int i, List<Header> list, boolean z) throws IOException {
        if (this.client) {
            throw new IllegalStateException("Client cannot push requests.");
        } else if (this.protocol == Protocol.HTTP_2) {
            return newStream(i, list, z, false);
        } else {
            throw new IllegalStateException("protocol != HTTP_2");
        }
    }

    public SpdyStream newStream(List<Header> list, boolean z, boolean z2) throws IOException {
        return newStream(0, list, z, z2);
    }

    private SpdyStream newStream(int i, List<Header> list, boolean z, boolean z2) throws IOException {
        SpdyStream spdyStream;
        boolean z3 = z ^ 1;
        z2 ^= 1;
        synchronized (this.frameWriter) {
            synchronized (this) {
                if (this.shutdown) {
                    throw new IOException("shutdown");
                }
                int i2 = this.nextStreamId;
                this.nextStreamId += 2;
                spdyStream = new SpdyStream(i2, this, z3, z2, list);
                if (spdyStream.isOpen()) {
                    this.streams.put(Integer.valueOf(i2), spdyStream);
                    setIdle(false);
                }
            }
            if (i == 0) {
                this.frameWriter.synStream(z3, z2, i2, i, list);
            } else if (this.client) {
                throw new IllegalArgumentException("client streams shouldn't have associated stream IDs");
            } else {
                this.frameWriter.pushPromise(i, i2, list);
            }
        }
        if (!z) {
            this.frameWriter.flush();
        }
        return spdyStream;
    }

    void writeSynReply(int i, boolean z, List<Header> list) throws IOException {
        this.frameWriter.synReply(z, i, list);
    }

    public void writeData(int r10, boolean r11, okio.Buffer r12, long r13) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r9 = this;
        r0 = 0;
        r1 = 0;
        r3 = (r13 > r1 ? 1 : (r13 == r1 ? 0 : -1));
        if (r3 != 0) goto L_0x000d;
    L_0x0007:
        r13 = r9.frameWriter;
        r13.data(r11, r10, r12, r0);
        return;
    L_0x000d:
        r3 = (r13 > r1 ? 1 : (r13 == r1 ? 0 : -1));
        if (r3 <= 0) goto L_0x004a;
    L_0x0011:
        monitor-enter(r9);
    L_0x0012:
        r3 = r9.bytesLeftInWriteWindow;	 Catch:{ InterruptedException -> 0x0042 }
        r5 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1));	 Catch:{ InterruptedException -> 0x0042 }
        if (r5 > 0) goto L_0x001c;	 Catch:{ InterruptedException -> 0x0042 }
    L_0x0018:
        r9.wait();	 Catch:{ InterruptedException -> 0x0042 }
        goto L_0x0012;
    L_0x001c:
        r3 = r9.bytesLeftInWriteWindow;	 Catch:{ all -> 0x0040 }
        r3 = java.lang.Math.min(r13, r3);	 Catch:{ all -> 0x0040 }
        r5 = r9.maxFrameSize;	 Catch:{ all -> 0x0040 }
        r3 = java.lang.Math.min(r3, r5);	 Catch:{ all -> 0x0040 }
        r4 = (int) r3;	 Catch:{ all -> 0x0040 }
        r5 = r9.bytesLeftInWriteWindow;	 Catch:{ all -> 0x0040 }
        r7 = (long) r4;	 Catch:{ all -> 0x0040 }
        r5 = r5 - r7;	 Catch:{ all -> 0x0040 }
        r9.bytesLeftInWriteWindow = r5;	 Catch:{ all -> 0x0040 }
        monitor-exit(r9);	 Catch:{ all -> 0x0040 }
        r13 = r13 - r7;
        r3 = r9.frameWriter;
        if (r11 == 0) goto L_0x003b;
    L_0x0035:
        r5 = (r13 > r1 ? 1 : (r13 == r1 ? 0 : -1));
        if (r5 != 0) goto L_0x003b;
    L_0x0039:
        r5 = 1;
        goto L_0x003c;
    L_0x003b:
        r5 = 0;
    L_0x003c:
        r3.data(r5, r10, r12, r4);
        goto L_0x000d;
    L_0x0040:
        r10 = move-exception;
        goto L_0x0048;
    L_0x0042:
        r10 = new java.io.InterruptedIOException;	 Catch:{ all -> 0x0040 }
        r10.<init>();	 Catch:{ all -> 0x0040 }
        throw r10;	 Catch:{ all -> 0x0040 }
    L_0x0048:
        monitor-exit(r9);	 Catch:{ all -> 0x0040 }
        throw r10;
    L_0x004a:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.spdy.SpdyConnection.writeData(int, boolean, okio.Buffer, long):void");
    }

    void addBytesToWriteWindow(long j) {
        this.bytesLeftInWriteWindow += j;
        if (j > 0) {
            notifyAll();
        }
    }

    void writeSynResetLater(int i, ErrorCode errorCode) {
        final int i2 = i;
        final ErrorCode errorCode2 = errorCode;
        executor.submit(new NamedRunnable("OkHttp %s stream %d", new Object[]{this.hostName, Integer.valueOf(i)}) {
            public void execute() {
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
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
                /*
                r3 = this;
                r0 = com.squareup.okhttp.internal.spdy.SpdyConnection.this;	 Catch:{ IOException -> 0x0009 }
                r1 = r5;	 Catch:{ IOException -> 0x0009 }
                r2 = r6;	 Catch:{ IOException -> 0x0009 }
                r0.writeSynReset(r1, r2);	 Catch:{ IOException -> 0x0009 }
            L_0x0009:
                return;
                */
                throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.spdy.SpdyConnection.1.execute():void");
            }
        });
    }

    void writeSynReset(int i, ErrorCode errorCode) throws IOException {
        this.frameWriter.rstStream(i, errorCode);
    }

    void writeWindowUpdateLater(int i, long j) {
        final int i2 = i;
        final long j2 = j;
        executor.submit(new NamedRunnable("OkHttp Window Update %s stream %d", new Object[]{this.hostName, Integer.valueOf(i)}) {
            public void execute() {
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
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
                /*
                r4 = this;
                r0 = com.squareup.okhttp.internal.spdy.SpdyConnection.this;	 Catch:{ IOException -> 0x000b }
                r0 = r0.frameWriter;	 Catch:{ IOException -> 0x000b }
                r1 = r5;	 Catch:{ IOException -> 0x000b }
                r2 = r6;	 Catch:{ IOException -> 0x000b }
                r0.windowUpdate(r1, r2);	 Catch:{ IOException -> 0x000b }
            L_0x000b:
                return;
                */
                throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.spdy.SpdyConnection.2.execute():void");
            }
        });
    }

    public Ping ping() throws IOException {
        int i;
        Ping ping = new Ping();
        synchronized (this) {
            if (this.shutdown) {
                throw new IOException("shutdown");
            }
            i = this.nextPingId;
            this.nextPingId += 2;
            if (this.pings == null) {
                this.pings = new HashMap();
            }
            this.pings.put(Integer.valueOf(i), ping);
        }
        writePing(false, i, 1330343787, ping);
        return ping;
    }

    private void writePingLater(boolean z, int i, int i2, Ping ping) {
        final boolean z2 = z;
        final int i3 = i;
        final int i4 = i2;
        final Ping ping2 = ping;
        executor.submit(new NamedRunnable("OkHttp %s ping %08x%08x", new Object[]{this.hostName, Integer.valueOf(i), Integer.valueOf(i2)}) {
            public void execute() {
                /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                /*
                r5 = this;
                r0 = com.squareup.okhttp.internal.spdy.SpdyConnection.this;	 Catch:{ IOException -> 0x000d }
                r1 = r5;	 Catch:{ IOException -> 0x000d }
                r2 = r6;	 Catch:{ IOException -> 0x000d }
                r3 = r7;	 Catch:{ IOException -> 0x000d }
                r4 = r8;	 Catch:{ IOException -> 0x000d }
                r0.writePing(r1, r2, r3, r4);	 Catch:{ IOException -> 0x000d }
            L_0x000d:
                return;
                */
                throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.spdy.SpdyConnection.3.execute():void");
            }
        });
    }

    private void writePing(boolean z, int i, int i2, Ping ping) throws IOException {
        synchronized (this.frameWriter) {
            if (ping != null) {
                ping.send();
            }
            this.frameWriter.ping(z, i, i2);
        }
    }

    private synchronized Ping removePing(int i) {
        return this.pings != null ? (Ping) this.pings.remove(Integer.valueOf(i)) : 0;
    }

    public void flush() throws IOException {
        this.frameWriter.flush();
    }

    public void shutdown(ErrorCode errorCode) throws IOException {
        synchronized (this.frameWriter) {
            synchronized (this) {
                if (this.shutdown) {
                    return;
                }
                this.shutdown = true;
                int i = this.lastGoodStreamId;
                this.frameWriter.goAway(i, errorCode, Util.EMPTY_BYTE_ARRAY);
            }
        }
    }

    public void close() throws IOException {
        close(ErrorCode.NO_ERROR, ErrorCode.CANCEL);
    }

    private void close(ErrorCode errorCode, ErrorCode errorCode2) throws IOException {
        SpdyStream[] spdyStreamArr;
        Map map = null;
        try {
            shutdown(errorCode);
            errorCode = null;
        } catch (IOException e) {
            errorCode = e;
        }
        synchronized (this) {
            int i = 0;
            if (this.streams.isEmpty()) {
                spdyStreamArr = null;
            } else {
                spdyStreamArr = (SpdyStream[]) this.streams.values().toArray(new SpdyStream[this.streams.size()]);
                this.streams.clear();
                setIdle(false);
            }
            if (this.pings != null) {
                Ping[] pingArr = (Ping[]) this.pings.values().toArray(new Ping[this.pings.size()]);
                this.pings = null;
                map = pingArr;
            }
        }
        if (spdyStreamArr != null) {
            ErrorCode errorCode3 = errorCode;
            for (SpdyStream close : spdyStreamArr) {
                try {
                    close.close(errorCode2);
                } catch (IOException e2) {
                    if (errorCode3 != null) {
                        errorCode3 = e2;
                    }
                }
            }
            errorCode = errorCode3;
        }
        if (map != null) {
            errorCode2 = map.length;
            while (i < errorCode2) {
                map[i].cancel();
                i++;
            }
        }
        try {
            this.frameWriter.close();
        } catch (ErrorCode errorCode22) {
            if (errorCode == null) {
                errorCode = errorCode22;
            }
        }
        try {
            this.socket.close();
        } catch (IOException e3) {
            errorCode = e3;
        }
        if (errorCode != null) {
            throw errorCode;
        }
    }

    public void sendConnectionPreface() throws IOException {
        this.frameWriter.connectionPreface();
        this.frameWriter.settings(this.okHttpSettings);
        int initialWindowSize = this.okHttpSettings.getInitialWindowSize(65536);
        if (initialWindowSize != 65536) {
            this.frameWriter.windowUpdate(0, (long) (initialWindowSize - 65536));
        }
    }

    private boolean pushedStream(int i) {
        return this.protocol == Protocol.HTTP_2 && i != 0 && (i & 1) == 0;
    }

    private void pushRequestLater(int i, List<Header> list) {
        synchronized (this) {
            if (this.currentPushRequests.contains(Integer.valueOf(i))) {
                writeSynResetLater(i, ErrorCode.PROTOCOL_ERROR);
                return;
            }
            this.currentPushRequests.add(Integer.valueOf(i));
            final int i2 = i;
            final List<Header> list2 = list;
            this.pushExecutor.submit(new NamedRunnable("OkHttp %s Push Request[%s]", new Object[]{this.hostName, Integer.valueOf(i)}) {
                public void execute() {
                    /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                    /*
                    r3 = this;
                    r0 = com.squareup.okhttp.internal.spdy.SpdyConnection.this;
                    r0 = r0.pushObserver;
                    r1 = r5;
                    r2 = r6;
                    r0 = r0.onRequest(r1, r2);
                    if (r0 == 0) goto L_0x0032;
                L_0x0010:
                    r0 = com.squareup.okhttp.internal.spdy.SpdyConnection.this;	 Catch:{ IOException -> 0x0032 }
                    r0 = r0.frameWriter;	 Catch:{ IOException -> 0x0032 }
                    r1 = r5;	 Catch:{ IOException -> 0x0032 }
                    r2 = com.squareup.okhttp.internal.spdy.ErrorCode.CANCEL;	 Catch:{ IOException -> 0x0032 }
                    r0.rstStream(r1, r2);	 Catch:{ IOException -> 0x0032 }
                    r0 = com.squareup.okhttp.internal.spdy.SpdyConnection.this;	 Catch:{ IOException -> 0x0032 }
                    monitor-enter(r0);	 Catch:{ IOException -> 0x0032 }
                    r1 = com.squareup.okhttp.internal.spdy.SpdyConnection.this;	 Catch:{ all -> 0x002f }
                    r1 = r1.currentPushRequests;	 Catch:{ all -> 0x002f }
                    r2 = r5;	 Catch:{ all -> 0x002f }
                    r2 = java.lang.Integer.valueOf(r2);	 Catch:{ all -> 0x002f }
                    r1.remove(r2);	 Catch:{ all -> 0x002f }
                    monitor-exit(r0);	 Catch:{ all -> 0x002f }
                    goto L_0x0032;	 Catch:{ all -> 0x002f }
                L_0x002f:
                    r1 = move-exception;	 Catch:{ all -> 0x002f }
                    monitor-exit(r0);	 Catch:{ all -> 0x002f }
                    throw r1;	 Catch:{ IOException -> 0x0032 }
                L_0x0032:
                    return;
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.spdy.SpdyConnection.4.execute():void");
                }
            });
        }
    }

    private void pushHeadersLater(int i, List<Header> list, boolean z) {
        final int i2 = i;
        final List<Header> list2 = list;
        final boolean z2 = z;
        this.pushExecutor.submit(new NamedRunnable("OkHttp %s Push Headers[%s]", new Object[]{this.hostName, Integer.valueOf(i)}) {
            public void execute() {
                /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                /*
                r4 = this;
                r0 = com.squareup.okhttp.internal.spdy.SpdyConnection.this;
                r0 = r0.pushObserver;
                r1 = r5;
                r2 = r6;
                r3 = r7;
                r0 = r0.onHeaders(r1, r2, r3);
                if (r0 == 0) goto L_0x001d;
            L_0x0012:
                r1 = com.squareup.okhttp.internal.spdy.SpdyConnection.this;	 Catch:{ IOException -> 0x003a }
                r1 = r1.frameWriter;	 Catch:{ IOException -> 0x003a }
                r2 = r5;	 Catch:{ IOException -> 0x003a }
                r3 = com.squareup.okhttp.internal.spdy.ErrorCode.CANCEL;	 Catch:{ IOException -> 0x003a }
                r1.rstStream(r2, r3);	 Catch:{ IOException -> 0x003a }
            L_0x001d:
                if (r0 != 0) goto L_0x0023;	 Catch:{ IOException -> 0x003a }
            L_0x001f:
                r0 = r7;	 Catch:{ IOException -> 0x003a }
                if (r0 == 0) goto L_0x003a;	 Catch:{ IOException -> 0x003a }
            L_0x0023:
                r0 = com.squareup.okhttp.internal.spdy.SpdyConnection.this;	 Catch:{ IOException -> 0x003a }
                monitor-enter(r0);	 Catch:{ IOException -> 0x003a }
                r1 = com.squareup.okhttp.internal.spdy.SpdyConnection.this;	 Catch:{ all -> 0x0037 }
                r1 = r1.currentPushRequests;	 Catch:{ all -> 0x0037 }
                r2 = r5;	 Catch:{ all -> 0x0037 }
                r2 = java.lang.Integer.valueOf(r2);	 Catch:{ all -> 0x0037 }
                r1.remove(r2);	 Catch:{ all -> 0x0037 }
                monitor-exit(r0);	 Catch:{ all -> 0x0037 }
                goto L_0x003a;	 Catch:{ all -> 0x0037 }
            L_0x0037:
                r1 = move-exception;	 Catch:{ all -> 0x0037 }
                monitor-exit(r0);	 Catch:{ all -> 0x0037 }
                throw r1;	 Catch:{ IOException -> 0x003a }
            L_0x003a:
                return;
                */
                throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.spdy.SpdyConnection.5.execute():void");
            }
        });
    }

    private void pushDataLater(int i, BufferedSource bufferedSource, int i2, boolean z) throws IOException {
        final Buffer buffer = new Buffer();
        long j = (long) i2;
        bufferedSource.require(j);
        bufferedSource.read(buffer, j);
        if (buffer.size() == j) {
            final int i3 = i;
            final int i4 = i2;
            final boolean z2 = z;
            this.pushExecutor.submit(new NamedRunnable("OkHttp %s Push Data[%s]", new Object[]{this.hostName, Integer.valueOf(i)}) {
                public void execute() {
                    /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                    /*
                    r5 = this;
                    r0 = com.squareup.okhttp.internal.spdy.SpdyConnection.this;	 Catch:{ IOException -> 0x003c }
                    r0 = r0.pushObserver;	 Catch:{ IOException -> 0x003c }
                    r1 = r4;	 Catch:{ IOException -> 0x003c }
                    r2 = r5;	 Catch:{ IOException -> 0x003c }
                    r3 = r6;	 Catch:{ IOException -> 0x003c }
                    r4 = r7;	 Catch:{ IOException -> 0x003c }
                    r0 = r0.onData(r1, r2, r3, r4);	 Catch:{ IOException -> 0x003c }
                    if (r0 == 0) goto L_0x001f;	 Catch:{ IOException -> 0x003c }
                L_0x0014:
                    r1 = com.squareup.okhttp.internal.spdy.SpdyConnection.this;	 Catch:{ IOException -> 0x003c }
                    r1 = r1.frameWriter;	 Catch:{ IOException -> 0x003c }
                    r2 = r4;	 Catch:{ IOException -> 0x003c }
                    r3 = com.squareup.okhttp.internal.spdy.ErrorCode.CANCEL;	 Catch:{ IOException -> 0x003c }
                    r1.rstStream(r2, r3);	 Catch:{ IOException -> 0x003c }
                L_0x001f:
                    if (r0 != 0) goto L_0x0025;	 Catch:{ IOException -> 0x003c }
                L_0x0021:
                    r0 = r7;	 Catch:{ IOException -> 0x003c }
                    if (r0 == 0) goto L_0x003c;	 Catch:{ IOException -> 0x003c }
                L_0x0025:
                    r0 = com.squareup.okhttp.internal.spdy.SpdyConnection.this;	 Catch:{ IOException -> 0x003c }
                    monitor-enter(r0);	 Catch:{ IOException -> 0x003c }
                    r1 = com.squareup.okhttp.internal.spdy.SpdyConnection.this;	 Catch:{ all -> 0x0039 }
                    r1 = r1.currentPushRequests;	 Catch:{ all -> 0x0039 }
                    r2 = r4;	 Catch:{ all -> 0x0039 }
                    r2 = java.lang.Integer.valueOf(r2);	 Catch:{ all -> 0x0039 }
                    r1.remove(r2);	 Catch:{ all -> 0x0039 }
                    monitor-exit(r0);	 Catch:{ all -> 0x0039 }
                    goto L_0x003c;	 Catch:{ all -> 0x0039 }
                L_0x0039:
                    r1 = move-exception;	 Catch:{ all -> 0x0039 }
                    monitor-exit(r0);	 Catch:{ all -> 0x0039 }
                    throw r1;	 Catch:{ IOException -> 0x003c }
                L_0x003c:
                    return;
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.spdy.SpdyConnection.6.execute():void");
                }
            });
            return;
        }
        bufferedSource = new StringBuilder();
        bufferedSource.append(buffer.size());
        bufferedSource.append(" != ");
        bufferedSource.append(i2);
        throw new IOException(bufferedSource.toString());
    }

    private void pushResetLater(int i, ErrorCode errorCode) {
        final int i2 = i;
        final ErrorCode errorCode2 = errorCode;
        this.pushExecutor.submit(new NamedRunnable("OkHttp %s Push Reset[%s]", new Object[]{this.hostName, Integer.valueOf(i)}) {
            public void execute() {
                SpdyConnection.this.pushObserver.onReset(i2, errorCode2);
                synchronized (SpdyConnection.this) {
                    SpdyConnection.this.currentPushRequests.remove(Integer.valueOf(i2));
                }
            }
        });
    }
}
