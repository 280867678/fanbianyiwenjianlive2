package org.java_websocket.server;

import java.io.IOException;
import java.lang.Thread.UncaughtExceptionHandler;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.java_websocket.AbstractWebSocket;
import org.java_websocket.SocketChannelIOHelper;
import org.java_websocket.WebSocket;
import org.java_websocket.WebSocketAdapter;
import org.java_websocket.WebSocketFactory;
import org.java_websocket.WebSocketImpl;
import org.java_websocket.WebSocketServerFactory;
import org.java_websocket.WrappedByteChannel;
import org.java_websocket.drafts.Draft;
import org.java_websocket.exceptions.WrappedIOException;
import org.java_websocket.framing.Framedata;
import org.java_websocket.handshake.ClientHandshake;
import org.java_websocket.handshake.Handshakedata;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class WebSocketServer extends AbstractWebSocket implements Runnable {
    private static final int AVAILABLE_PROCESSORS = Runtime.getRuntime().availableProcessors();
    private final InetSocketAddress address;
    private BlockingQueue<ByteBuffer> buffers;
    private final Collection<WebSocket> connections;
    protected List<WebSocketWorker> decoders;
    private List<Draft> drafts;
    private List<WebSocketImpl> iqueue;
    private final AtomicBoolean isclosed;
    private final Logger log;
    private int maxPendingConnections;
    private int queueinvokes;
    private final AtomicInteger queuesize;
    private Selector selector;
    private Thread selectorthread;
    private ServerSocketChannel server;
    private WebSocketServerFactory wsf;

    public class WebSocketWorker extends Thread {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private BlockingQueue<WebSocketImpl> iqueue = new LinkedBlockingQueue();

        static {
            Class cls = WebSocketServer.class;
        }

        public WebSocketWorker() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("WebSocketWorker-");
            stringBuilder.append(getId());
            setName(stringBuilder.toString());
            setUncaughtExceptionHandler(new UncaughtExceptionHandler(WebSocketServer.this) {
                public void uncaughtException(Thread thread, Throwable th) {
                    WebSocketServer.this.log.error("Uncaught exception in thread {}: {}", thread.getName(), th);
                }
            });
        }

        public void put(WebSocketImpl webSocketImpl) throws InterruptedException {
            this.iqueue.put(webSocketImpl);
        }

        public void run() {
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
        L_0x0000:
            r0 = 0;
            r1 = r4.iqueue;	 Catch:{ InterruptedException -> 0x0021, RuntimeException -> 0x0017 }
            r1 = r1.take();	 Catch:{ InterruptedException -> 0x0021, RuntimeException -> 0x0017 }
            r1 = (org.java_websocket.WebSocketImpl) r1;	 Catch:{ InterruptedException -> 0x0021, RuntimeException -> 0x0017 }
            r0 = r1.inQueue;	 Catch:{ InterruptedException -> 0x0021, RuntimeException -> 0x0015 }
            r0 = r0.poll();	 Catch:{ InterruptedException -> 0x0021, RuntimeException -> 0x0015 }
            r0 = (java.nio.ByteBuffer) r0;	 Catch:{ InterruptedException -> 0x0021, RuntimeException -> 0x0015 }
            r4.doDecode(r1, r0);	 Catch:{ InterruptedException -> 0x0021, RuntimeException -> 0x0015 }
            goto L_0x0000;
        L_0x0015:
            r0 = move-exception;
            goto L_0x001b;
        L_0x0017:
            r1 = move-exception;
            r3 = r1;
            r1 = r0;
            r0 = r3;
        L_0x001b:
            r2 = org.java_websocket.server.WebSocketServer.this;
            r2.handleFatal(r1, r0);
            goto L_0x0028;
        L_0x0021:
            r0 = java.lang.Thread.currentThread();
            r0.interrupt();
        L_0x0028:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.java_websocket.server.WebSocketServer.WebSocketWorker.run():void");
        }

        private void doDecode(WebSocketImpl webSocketImpl, ByteBuffer byteBuffer) throws InterruptedException {
            try {
                webSocketImpl.decode(byteBuffer);
            } catch (WebSocketImpl webSocketImpl2) {
                WebSocketServer.this.log.error("Error while reading from remote connection", webSocketImpl2);
            } catch (Throwable th) {
                WebSocketServer.this.pushBuffer(byteBuffer);
            }
            WebSocketServer.this.pushBuffer(byteBuffer);
        }
    }

    private void doBroadcast(java.lang.Object r1, java.util.Collection<org.java_websocket.WebSocket> r2) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: org.java_websocket.server.WebSocketServer.doBroadcast(java.lang.Object, java.util.Collection):void
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = r5 instanceof java.lang.String;
        r1 = 0;
        if (r0 == 0) goto L_0x0009;
        r0 = r5;
        r0 = (java.lang.String) r0;
        goto L_0x000a;
        r0 = r1;
        r2 = r5 instanceof java.nio.ByteBuffer;
        if (r2 == 0) goto L_0x0011;
        r1 = r5;
        r1 = (java.nio.ByteBuffer) r1;
        if (r0 != 0) goto L_0x0016;
        if (r1 != 0) goto L_0x0016;
        return;
        r5 = new java.util.HashMap;
        r5.<init>();
        monitor-enter(r6);
        r2 = new java.util.ArrayList;
        r2.<init>(r6);
        monitor-exit(r6);
        r6 = r2.iterator();
        r2 = r6.hasNext();
        if (r2 == 0) goto L_0x0047;
        r2 = r6.next();
        r2 = (org.java_websocket.WebSocket) r2;
        if (r2 == 0) goto L_0x0026;
        r3 = r2.getDraft();
        r4.fillFrames(r3, r5, r0, r1);
        r3 = r5.get(r3);
        r3 = (java.util.Collection) r3;
        r2.sendFrame(r3);
        goto L_0x0026;
        goto L_0x0026;
        return;
    L_0x0048:
        r5 = move-exception;
        monitor-exit(r6);
        goto L_0x004c;
        throw r5;
        goto L_0x004b;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.java_websocket.server.WebSocketServer.doBroadcast(java.lang.Object, java.util.Collection):void");
    }

    public abstract void onClose(WebSocket webSocket, int i, String str, boolean z);

    public void onCloseInitiated(WebSocket webSocket, int i, String str) {
    }

    public void onClosing(WebSocket webSocket, int i, String str, boolean z) {
    }

    protected boolean onConnect(SelectionKey selectionKey) {
        return true;
    }

    public abstract void onError(WebSocket webSocket, Exception exception);

    public abstract void onMessage(WebSocket webSocket, String str);

    public void onMessage(WebSocket webSocket, ByteBuffer byteBuffer) {
    }

    public abstract void onOpen(WebSocket webSocket, ClientHandshake clientHandshake);

    public abstract void onStart();

    protected void releaseBuffers(WebSocket webSocket) throws InterruptedException {
    }

    public WebSocketServer() {
        this(new InetSocketAddress(80), AVAILABLE_PROCESSORS, null);
    }

    public WebSocketServer(InetSocketAddress inetSocketAddress) {
        this(inetSocketAddress, AVAILABLE_PROCESSORS, null);
    }

    public WebSocketServer(InetSocketAddress inetSocketAddress, int i) {
        this(inetSocketAddress, i, null);
    }

    public WebSocketServer(InetSocketAddress inetSocketAddress, List<Draft> list) {
        this(inetSocketAddress, AVAILABLE_PROCESSORS, list);
    }

    public WebSocketServer(InetSocketAddress inetSocketAddress, int i, List<Draft> list) {
        this(inetSocketAddress, i, list, new HashSet());
    }

    public WebSocketServer(InetSocketAddress inetSocketAddress, int i, List<Draft> list, Collection<WebSocket> collection) {
        this.log = LoggerFactory.getLogger(WebSocketServer.class);
        int i2 = 0;
        this.isclosed = new AtomicBoolean(false);
        this.queueinvokes = 0;
        this.queuesize = new AtomicInteger(0);
        this.wsf = new DefaultWebSocketServerFactory();
        this.maxPendingConnections = -1;
        if (inetSocketAddress == null || i < 1 || collection == null) {
            throw new IllegalArgumentException("address and connectionscontainer must not be null and you need at least 1 decoder");
        }
        if (list == null) {
            this.drafts = Collections.emptyList();
        } else {
            this.drafts = list;
        }
        this.address = inetSocketAddress;
        this.connections = collection;
        setTcpNoDelay(false);
        setReuseAddr(false);
        this.iqueue = new LinkedList();
        this.decoders = new ArrayList(i);
        this.buffers = new LinkedBlockingQueue();
        while (i2 < i) {
            this.decoders.add(new WebSocketWorker());
            i2++;
        }
    }

    public void start() {
        if (this.selectorthread == null) {
            new Thread(this).start();
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(WebSocketServer.class.getName());
        stringBuilder.append(" can only be started once.");
        throw new IllegalStateException(stringBuilder.toString());
    }

    public void stop(int i) throws InterruptedException {
        if (this.isclosed.compareAndSet(false, true)) {
            synchronized (this.connections) {
                List<WebSocket> arrayList = new ArrayList(this.connections);
            }
            for (WebSocket close : arrayList) {
                close.close(1001);
            }
            this.wsf.close();
            synchronized (this) {
                if (!(this.selectorthread == null || this.selector == null)) {
                    this.selector.wakeup();
                    this.selectorthread.join((long) i);
                }
            }
        }
    }

    public void stop() throws IOException, InterruptedException {
        stop(0);
    }

    public Collection<WebSocket> getConnections() {
        Collection<WebSocket> unmodifiableCollection;
        synchronized (this.connections) {
            unmodifiableCollection = Collections.unmodifiableCollection(new ArrayList(this.connections));
        }
        return unmodifiableCollection;
    }

    public InetSocketAddress getAddress() {
        return this.address;
    }

    public int getPort() {
        int port = getAddress().getPort();
        if (port != 0) {
            return port;
        }
        ServerSocketChannel serverSocketChannel = this.server;
        return serverSocketChannel != null ? serverSocketChannel.socket().getLocalPort() : port;
    }

    public List<Draft> getDraft() {
        return Collections.unmodifiableList(this.drafts);
    }

    public void setMaxPendingConnections(int i) {
        this.maxPendingConnections = i;
    }

    public int getMaxPendingConnections() {
        return this.maxPendingConnections;
    }

    public void run() {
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
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r7 = this;
        r0 = r7.doEnsureSingleThread();
        if (r0 != 0) goto L_0x0007;
    L_0x0006:
        return;
    L_0x0007:
        r0 = r7.doSetupSelectorAndServerThread();
        if (r0 != 0) goto L_0x000e;
    L_0x000d:
        return;
    L_0x000e:
        r0 = 0;
        r1 = 5;
        r0 = 5;
        r2 = 0;
    L_0x0012:
        r3 = 0;
        r4 = r7.selectorthread;	 Catch:{ RuntimeException -> 0x00ab }
        r4 = r4.isInterrupted();	 Catch:{ RuntimeException -> 0x00ab }
        if (r4 != 0) goto L_0x00af;
    L_0x001b:
        if (r0 == 0) goto L_0x00af;
    L_0x001d:
        r4 = r7.isclosed;	 Catch:{ CancelledKeyException -> 0x0012, ClosedByInterruptException -> 0x00a5, WrappedIOException -> 0x0096, IOException -> 0x008f, InterruptedException -> 0x0087 }
        r4 = r4.get();	 Catch:{ CancelledKeyException -> 0x0012, ClosedByInterruptException -> 0x00a5, WrappedIOException -> 0x0096, IOException -> 0x008f, InterruptedException -> 0x0087 }
        if (r4 == 0) goto L_0x0026;	 Catch:{ CancelledKeyException -> 0x0012, ClosedByInterruptException -> 0x00a5, WrappedIOException -> 0x0096, IOException -> 0x008f, InterruptedException -> 0x0087 }
    L_0x0025:
        r2 = 5;	 Catch:{ CancelledKeyException -> 0x0012, ClosedByInterruptException -> 0x00a5, WrappedIOException -> 0x0096, IOException -> 0x008f, InterruptedException -> 0x0087 }
    L_0x0026:
        r4 = r7.selector;	 Catch:{ CancelledKeyException -> 0x0012, ClosedByInterruptException -> 0x00a5, WrappedIOException -> 0x0096, IOException -> 0x008f, InterruptedException -> 0x0087 }
        r5 = (long) r2;	 Catch:{ CancelledKeyException -> 0x0012, ClosedByInterruptException -> 0x00a5, WrappedIOException -> 0x0096, IOException -> 0x008f, InterruptedException -> 0x0087 }
        r4 = r4.select(r5);	 Catch:{ CancelledKeyException -> 0x0012, ClosedByInterruptException -> 0x00a5, WrappedIOException -> 0x0096, IOException -> 0x008f, InterruptedException -> 0x0087 }
        if (r4 != 0) goto L_0x0039;	 Catch:{ CancelledKeyException -> 0x0012, ClosedByInterruptException -> 0x00a5, WrappedIOException -> 0x0096, IOException -> 0x008f, InterruptedException -> 0x0087 }
    L_0x002f:
        r4 = r7.isclosed;	 Catch:{ CancelledKeyException -> 0x0012, ClosedByInterruptException -> 0x00a5, WrappedIOException -> 0x0096, IOException -> 0x008f, InterruptedException -> 0x0087 }
        r4 = r4.get();	 Catch:{ CancelledKeyException -> 0x0012, ClosedByInterruptException -> 0x00a5, WrappedIOException -> 0x0096, IOException -> 0x008f, InterruptedException -> 0x0087 }
        if (r4 == 0) goto L_0x0039;	 Catch:{ CancelledKeyException -> 0x0012, ClosedByInterruptException -> 0x00a5, WrappedIOException -> 0x0096, IOException -> 0x008f, InterruptedException -> 0x0087 }
    L_0x0037:
        r0 = r0 + -1;	 Catch:{ CancelledKeyException -> 0x0012, ClosedByInterruptException -> 0x00a5, WrappedIOException -> 0x0096, IOException -> 0x008f, InterruptedException -> 0x0087 }
    L_0x0039:
        r4 = r7.selector;	 Catch:{ CancelledKeyException -> 0x0012, ClosedByInterruptException -> 0x00a5, WrappedIOException -> 0x0096, IOException -> 0x008f, InterruptedException -> 0x0087 }
        r4 = r4.selectedKeys();	 Catch:{ CancelledKeyException -> 0x0012, ClosedByInterruptException -> 0x00a5, WrappedIOException -> 0x0096, IOException -> 0x008f, InterruptedException -> 0x0087 }
        r4 = r4.iterator();	 Catch:{ CancelledKeyException -> 0x0012, ClosedByInterruptException -> 0x00a5, WrappedIOException -> 0x0096, IOException -> 0x008f, InterruptedException -> 0x0087 }
        r5 = r3;
    L_0x0044:
        r6 = r4.hasNext();	 Catch:{ CancelledKeyException -> 0x0012, ClosedByInterruptException -> 0x00a5, WrappedIOException -> 0x0084, IOException -> 0x0081, InterruptedException -> 0x0087 }
        if (r6 == 0) goto L_0x007d;	 Catch:{ CancelledKeyException -> 0x0012, ClosedByInterruptException -> 0x00a5, WrappedIOException -> 0x0084, IOException -> 0x0081, InterruptedException -> 0x0087 }
    L_0x004a:
        r6 = r4.next();	 Catch:{ CancelledKeyException -> 0x0012, ClosedByInterruptException -> 0x00a5, WrappedIOException -> 0x0084, IOException -> 0x0081, InterruptedException -> 0x0087 }
        r6 = (java.nio.channels.SelectionKey) r6;	 Catch:{ CancelledKeyException -> 0x0012, ClosedByInterruptException -> 0x00a5, WrappedIOException -> 0x0084, IOException -> 0x0081, InterruptedException -> 0x0087 }
        r5 = r6.isValid();	 Catch:{ CancelledKeyException -> 0x0012, ClosedByInterruptException -> 0x00a5, WrappedIOException -> 0x007b, IOException -> 0x0079, InterruptedException -> 0x0087 }
        if (r5 != 0) goto L_0x0057;	 Catch:{ CancelledKeyException -> 0x0012, ClosedByInterruptException -> 0x00a5, WrappedIOException -> 0x007b, IOException -> 0x0079, InterruptedException -> 0x0087 }
    L_0x0056:
        goto L_0x0077;	 Catch:{ CancelledKeyException -> 0x0012, ClosedByInterruptException -> 0x00a5, WrappedIOException -> 0x007b, IOException -> 0x0079, InterruptedException -> 0x0087 }
    L_0x0057:
        r5 = r6.isAcceptable();	 Catch:{ CancelledKeyException -> 0x0012, ClosedByInterruptException -> 0x00a5, WrappedIOException -> 0x007b, IOException -> 0x0079, InterruptedException -> 0x0087 }
        if (r5 == 0) goto L_0x0061;	 Catch:{ CancelledKeyException -> 0x0012, ClosedByInterruptException -> 0x00a5, WrappedIOException -> 0x007b, IOException -> 0x0079, InterruptedException -> 0x0087 }
    L_0x005d:
        r7.doAccept(r6, r4);	 Catch:{ CancelledKeyException -> 0x0012, ClosedByInterruptException -> 0x00a5, WrappedIOException -> 0x007b, IOException -> 0x0079, InterruptedException -> 0x0087 }
        goto L_0x0077;	 Catch:{ CancelledKeyException -> 0x0012, ClosedByInterruptException -> 0x00a5, WrappedIOException -> 0x007b, IOException -> 0x0079, InterruptedException -> 0x0087 }
    L_0x0061:
        r5 = r6.isReadable();	 Catch:{ CancelledKeyException -> 0x0012, ClosedByInterruptException -> 0x00a5, WrappedIOException -> 0x007b, IOException -> 0x0079, InterruptedException -> 0x0087 }
        if (r5 == 0) goto L_0x006e;	 Catch:{ CancelledKeyException -> 0x0012, ClosedByInterruptException -> 0x00a5, WrappedIOException -> 0x007b, IOException -> 0x0079, InterruptedException -> 0x0087 }
    L_0x0067:
        r5 = r7.doRead(r6, r4);	 Catch:{ CancelledKeyException -> 0x0012, ClosedByInterruptException -> 0x00a5, WrappedIOException -> 0x007b, IOException -> 0x0079, InterruptedException -> 0x0087 }
        if (r5 != 0) goto L_0x006e;	 Catch:{ CancelledKeyException -> 0x0012, ClosedByInterruptException -> 0x00a5, WrappedIOException -> 0x007b, IOException -> 0x0079, InterruptedException -> 0x0087 }
    L_0x006d:
        goto L_0x0077;	 Catch:{ CancelledKeyException -> 0x0012, ClosedByInterruptException -> 0x00a5, WrappedIOException -> 0x007b, IOException -> 0x0079, InterruptedException -> 0x0087 }
    L_0x006e:
        r5 = r6.isWritable();	 Catch:{ CancelledKeyException -> 0x0012, ClosedByInterruptException -> 0x00a5, WrappedIOException -> 0x007b, IOException -> 0x0079, InterruptedException -> 0x0087 }
        if (r5 == 0) goto L_0x0077;	 Catch:{ CancelledKeyException -> 0x0012, ClosedByInterruptException -> 0x00a5, WrappedIOException -> 0x007b, IOException -> 0x0079, InterruptedException -> 0x0087 }
    L_0x0074:
        r7.doWrite(r6);	 Catch:{ CancelledKeyException -> 0x0012, ClosedByInterruptException -> 0x00a5, WrappedIOException -> 0x007b, IOException -> 0x0079, InterruptedException -> 0x0087 }
    L_0x0077:
        r5 = r6;
        goto L_0x0044;
    L_0x0079:
        r4 = move-exception;
        goto L_0x0091;
    L_0x007b:
        r4 = move-exception;
        goto L_0x0098;
    L_0x007d:
        r7.doAdditionalRead();	 Catch:{ CancelledKeyException -> 0x0012, ClosedByInterruptException -> 0x00a5, WrappedIOException -> 0x0084, IOException -> 0x0081, InterruptedException -> 0x0087 }
        goto L_0x0012;
    L_0x0081:
        r4 = move-exception;
        r6 = r5;
        goto L_0x0091;
    L_0x0084:
        r4 = move-exception;
        r6 = r5;
        goto L_0x0098;
    L_0x0087:
        r4 = java.lang.Thread.currentThread();	 Catch:{ RuntimeException -> 0x00ab }
        r4.interrupt();	 Catch:{ RuntimeException -> 0x00ab }
        goto L_0x0012;	 Catch:{ RuntimeException -> 0x00ab }
    L_0x008f:
        r4 = move-exception;	 Catch:{ RuntimeException -> 0x00ab }
        r6 = r3;	 Catch:{ RuntimeException -> 0x00ab }
    L_0x0091:
        r7.handleIOException(r6, r3, r4);	 Catch:{ RuntimeException -> 0x00ab }
        goto L_0x0012;	 Catch:{ RuntimeException -> 0x00ab }
    L_0x0096:
        r4 = move-exception;	 Catch:{ RuntimeException -> 0x00ab }
        r6 = r3;	 Catch:{ RuntimeException -> 0x00ab }
    L_0x0098:
        r5 = r4.getConnection();	 Catch:{ RuntimeException -> 0x00ab }
        r4 = r4.getIOException();	 Catch:{ RuntimeException -> 0x00ab }
        r7.handleIOException(r6, r5, r4);	 Catch:{ RuntimeException -> 0x00ab }
        goto L_0x0012;
    L_0x00a5:
        r7.doServerShutdown();
        return;
    L_0x00a9:
        r0 = move-exception;
        goto L_0x00b3;
    L_0x00ab:
        r0 = move-exception;
        r7.handleFatal(r3, r0);	 Catch:{ all -> 0x00a9 }
    L_0x00af:
        r7.doServerShutdown();
        return;
    L_0x00b3:
        r7.doServerShutdown();
        goto L_0x00b8;
    L_0x00b7:
        throw r0;
    L_0x00b8:
        goto L_0x00b7;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.java_websocket.server.WebSocketServer.run():void");
    }

    private void doAdditionalRead() throws InterruptedException, IOException {
        while (!this.iqueue.isEmpty()) {
            WebSocketImpl webSocketImpl = (WebSocketImpl) this.iqueue.remove(0);
            WrappedByteChannel wrappedByteChannel = (WrappedByteChannel) webSocketImpl.getChannel();
            ByteBuffer takeBuffer = takeBuffer();
            try {
                if (SocketChannelIOHelper.readMore(takeBuffer, webSocketImpl, wrappedByteChannel)) {
                    this.iqueue.add(webSocketImpl);
                }
                if (takeBuffer.hasRemaining()) {
                    webSocketImpl.inQueue.put(takeBuffer);
                    queue(webSocketImpl);
                } else {
                    pushBuffer(takeBuffer);
                }
            } catch (IOException e) {
                pushBuffer(takeBuffer);
                throw e;
            }
        }
    }

    private void doAccept(SelectionKey selectionKey, Iterator<SelectionKey> it) throws IOException, InterruptedException {
        if (onConnect(selectionKey)) {
            selectionKey = this.server.accept();
            if (selectionKey != null) {
                selectionKey.configureBlocking(false);
                Socket socket = selectionKey.socket();
                socket.setTcpNoDelay(isTcpNoDelay());
                socket.setKeepAlive(true);
                WebSocketImpl createWebSocket = this.wsf.createWebSocket((WebSocketAdapter) this, this.drafts);
                createWebSocket.setSelectionKey(selectionKey.register(this.selector, 1, createWebSocket));
                try {
                    createWebSocket.setChannel(this.wsf.wrapChannel(selectionKey, createWebSocket.getSelectionKey()));
                    it.remove();
                    allocateBuffers(createWebSocket);
                } catch (SelectionKey selectionKey2) {
                    if (createWebSocket.getSelectionKey() != null) {
                        createWebSocket.getSelectionKey().cancel();
                    }
                    handleIOException(createWebSocket.getSelectionKey(), null, selectionKey2);
                }
                return;
            }
            return;
        }
        selectionKey2.cancel();
    }

    private boolean doRead(SelectionKey selectionKey, Iterator<SelectionKey> it) throws InterruptedException, WrappedIOException {
        WebSocketImpl webSocketImpl = (WebSocketImpl) selectionKey.attachment();
        ByteBuffer takeBuffer = takeBuffer();
        if (webSocketImpl.getChannel() == null) {
            selectionKey.cancel();
            handleIOException(selectionKey, webSocketImpl, new IOException());
            return null;
        }
        try {
            if (SocketChannelIOHelper.read(takeBuffer, webSocketImpl, webSocketImpl.getChannel()) == null) {
                pushBuffer(takeBuffer);
            } else if (takeBuffer.hasRemaining() != null) {
                webSocketImpl.inQueue.put(takeBuffer);
                queue(webSocketImpl);
                it.remove();
                if (!((webSocketImpl.getChannel() instanceof WrappedByteChannel) == null || ((WrappedByteChannel) webSocketImpl.getChannel()).isNeedRead() == null)) {
                    this.iqueue.add(webSocketImpl);
                }
            } else {
                pushBuffer(takeBuffer);
            }
            return true;
        } catch (SelectionKey selectionKey2) {
            pushBuffer(takeBuffer);
            throw new WrappedIOException(webSocketImpl, selectionKey2);
        }
    }

    private void doWrite(SelectionKey selectionKey) throws WrappedIOException {
        WebSocketImpl webSocketImpl = (WebSocketImpl) selectionKey.attachment();
        try {
            if (SocketChannelIOHelper.batch(webSocketImpl, webSocketImpl.getChannel()) && selectionKey.isValid()) {
                selectionKey.interestOps(1);
            }
        } catch (SelectionKey selectionKey2) {
            throw new WrappedIOException(webSocketImpl, selectionKey2);
        }
    }

    private boolean doSetupSelectorAndServerThread() {
        Thread thread = this.selectorthread;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("WebSocketSelector-");
        stringBuilder.append(this.selectorthread.getId());
        thread.setName(stringBuilder.toString());
        try {
            this.server = ServerSocketChannel.open();
            this.server.configureBlocking(false);
            ServerSocket socket = this.server.socket();
            socket.setReceiveBufferSize(16384);
            socket.setReuseAddress(isReuseAddr());
            socket.bind(this.address, getMaxPendingConnections());
            this.selector = Selector.open();
            this.server.register(this.selector, this.server.validOps());
            startConnectionLostTimer();
            for (WebSocketWorker start : this.decoders) {
                start.start();
            }
            onStart();
            return true;
        } catch (Exception e) {
            handleFatal(null, e);
            return false;
        }
    }

    private boolean doEnsureSingleThread() {
        synchronized (this) {
            if (this.selectorthread == null) {
                this.selectorthread = Thread.currentThread();
                if (this.isclosed.get()) {
                    return false;
                }
                return true;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(getClass().getName());
            stringBuilder.append(" can only be started once.");
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    private void doServerShutdown() {
        stopConnectionLostTimer();
        List<WebSocketWorker> list = this.decoders;
        if (list != null) {
            for (WebSocketWorker interrupt : list) {
                interrupt.interrupt();
            }
        }
        Selector selector = this.selector;
        if (selector != null) {
            try {
                selector.close();
            } catch (Throwable e) {
                this.log.error("IOException during selector.close", e);
                onError(null, e);
            }
        }
        ServerSocketChannel serverSocketChannel = this.server;
        if (serverSocketChannel != null) {
            try {
                serverSocketChannel.close();
            } catch (Throwable e2) {
                this.log.error("IOException during server.close", e2);
                onError(null, e2);
            }
        }
    }

    protected void allocateBuffers(WebSocket webSocket) throws InterruptedException {
        if (this.queuesize.get() < (this.decoders.size() * 2) + 1) {
            this.queuesize.incrementAndGet();
            this.buffers.put(createBuffer());
        }
    }

    public ByteBuffer createBuffer() {
        return ByteBuffer.allocate(16384);
    }

    protected void queue(WebSocketImpl webSocketImpl) throws InterruptedException {
        if (webSocketImpl.getWorkerThread() == null) {
            List list = this.decoders;
            webSocketImpl.setWorkerThread((WebSocketWorker) list.get(this.queueinvokes % list.size()));
            this.queueinvokes++;
        }
        webSocketImpl.getWorkerThread().put(webSocketImpl);
    }

    private ByteBuffer takeBuffer() throws InterruptedException {
        return (ByteBuffer) this.buffers.take();
    }

    private void pushBuffer(ByteBuffer byteBuffer) throws InterruptedException {
        if (this.buffers.size() <= this.queuesize.intValue()) {
            this.buffers.put(byteBuffer);
        }
    }

    private void handleIOException(java.nio.channels.SelectionKey r1, org.java_websocket.WebSocket r2, java.io.IOException r3) {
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
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = this;
        if (r1 == 0) goto L_0x0005;
    L_0x0002:
        r1.cancel();
    L_0x0005:
        if (r2 == 0) goto L_0x0011;
    L_0x0007:
        r1 = 1006; // 0x3ee float:1.41E-42 double:4.97E-321;
        r3 = r3.getMessage();
        r2.closeConnection(r1, r3);
        goto L_0x0029;
    L_0x0011:
        if (r1 == 0) goto L_0x0029;
    L_0x0013:
        r1 = r1.channel();
        if (r1 == 0) goto L_0x0029;
    L_0x0019:
        r2 = r1.isOpen();
        if (r2 == 0) goto L_0x0029;
    L_0x001f:
        r1.close();	 Catch:{ IOException -> 0x0022 }
    L_0x0022:
        r1 = r0.log;
        r2 = "Connection closed because of exception";
        r1.trace(r2, r3);
    L_0x0029:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.java_websocket.server.WebSocketServer.handleIOException(java.nio.channels.SelectionKey, org.java_websocket.WebSocket, java.io.IOException):void");
    }

    private void handleFatal(WebSocket webSocket, Exception exception) {
        this.log.error("Shutdown due to fatal error", exception);
        onError(webSocket, exception);
        WebSocket<WebSocketWorker> webSocket2 = this.decoders;
        if (webSocket2 != null) {
            for (WebSocketWorker interrupt : webSocket2) {
                interrupt.interrupt();
            }
        }
        webSocket = this.selectorthread;
        if (webSocket != null) {
            webSocket.interrupt();
        }
        try {
            stop();
        } catch (Exception exception2) {
            this.log.error("Error during shutdown", exception2);
            onError(null, exception2);
        } catch (Exception e) {
            Thread.currentThread().interrupt();
            this.log.error("Interrupt during stop", exception2);
            onError(null, e);
        }
    }

    public final void onWebsocketMessage(WebSocket webSocket, String str) {
        onMessage(webSocket, str);
    }

    public final void onWebsocketMessage(WebSocket webSocket, ByteBuffer byteBuffer) {
        onMessage(webSocket, byteBuffer);
    }

    public final void onWebsocketOpen(WebSocket webSocket, Handshakedata handshakedata) {
        if (addConnection(webSocket)) {
            onOpen(webSocket, (ClientHandshake) handshakedata);
        }
    }

    public final void onWebsocketClose(org.java_websocket.WebSocket r2, int r3, java.lang.String r4, boolean r5) {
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
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r1 = this;
        r0 = r1.selector;
        r0.wakeup();
        r0 = r1.removeConnection(r2);	 Catch:{ all -> 0x001a }
        if (r0 == 0) goto L_0x000e;	 Catch:{ all -> 0x001a }
    L_0x000b:
        r1.onClose(r2, r3, r4, r5);	 Catch:{ all -> 0x001a }
    L_0x000e:
        r1.releaseBuffers(r2);	 Catch:{ InterruptedException -> 0x0012 }
        goto L_0x0019;
    L_0x0012:
        r2 = java.lang.Thread.currentThread();
        r2.interrupt();
    L_0x0019:
        return;
    L_0x001a:
        r3 = move-exception;
        r1.releaseBuffers(r2);	 Catch:{ InterruptedException -> 0x001f }
        goto L_0x0026;
    L_0x001f:
        r2 = java.lang.Thread.currentThread();
        r2.interrupt();
    L_0x0026:
        throw r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.java_websocket.server.WebSocketServer.onWebsocketClose(org.java_websocket.WebSocket, int, java.lang.String, boolean):void");
    }

    protected boolean removeConnection(WebSocket webSocket) {
        synchronized (this.connections) {
            if (this.connections.contains(webSocket)) {
                webSocket = this.connections.remove(webSocket);
            } else {
                this.log.trace("Removing connection which is not in the connections collection! Possible no handshake recieved! {}", webSocket);
                webSocket = null;
            }
        }
        if (this.isclosed.get() && this.connections.isEmpty()) {
            this.selectorthread.interrupt();
        }
        return webSocket;
    }

    protected boolean addConnection(WebSocket webSocket) {
        if (this.isclosed.get()) {
            webSocket.close(1001);
            return true;
        }
        synchronized (this.connections) {
            webSocket = this.connections.add(webSocket);
        }
        return webSocket;
    }

    public final void onWebsocketError(WebSocket webSocket, Exception exception) {
        onError(webSocket, exception);
    }

    public final void onWriteDemand(org.java_websocket.WebSocket r3) {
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
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r2 = this;
        r3 = (org.java_websocket.WebSocketImpl) r3;
        r0 = r3.getSelectionKey();	 Catch:{ CancelledKeyException -> 0x000b }
        r1 = 5;	 Catch:{ CancelledKeyException -> 0x000b }
        r0.interestOps(r1);	 Catch:{ CancelledKeyException -> 0x000b }
        goto L_0x0010;
    L_0x000b:
        r3 = r3.outQueue;
        r3.clear();
    L_0x0010:
        r3 = r2.selector;
        r3.wakeup();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.java_websocket.server.WebSocketServer.onWriteDemand(org.java_websocket.WebSocket):void");
    }

    public void onWebsocketCloseInitiated(WebSocket webSocket, int i, String str) {
        onCloseInitiated(webSocket, i, str);
    }

    public void onWebsocketClosing(WebSocket webSocket, int i, String str, boolean z) {
        onClosing(webSocket, i, str, z);
    }

    public final void setWebSocketFactory(WebSocketServerFactory webSocketServerFactory) {
        WebSocketServerFactory webSocketServerFactory2 = this.wsf;
        if (webSocketServerFactory2 != null) {
            webSocketServerFactory2.close();
        }
        this.wsf = webSocketServerFactory;
    }

    public final WebSocketFactory getWebSocketFactory() {
        return this.wsf;
    }

    private Socket getSocket(WebSocket webSocket) {
        return ((SocketChannel) ((WebSocketImpl) webSocket).getSelectionKey().channel()).socket();
    }

    public InetSocketAddress getLocalSocketAddress(WebSocket webSocket) {
        return (InetSocketAddress) getSocket(webSocket).getLocalSocketAddress();
    }

    public InetSocketAddress getRemoteSocketAddress(WebSocket webSocket) {
        return (InetSocketAddress) getSocket(webSocket).getRemoteSocketAddress();
    }

    public void broadcast(String str) {
        broadcast(str, this.connections);
    }

    public void broadcast(byte[] bArr) {
        broadcast(bArr, this.connections);
    }

    public void broadcast(ByteBuffer byteBuffer) {
        broadcast(byteBuffer, this.connections);
    }

    public void broadcast(byte[] bArr, Collection<WebSocket> collection) {
        if (bArr == null || collection == null) {
            throw new IllegalArgumentException();
        }
        broadcast(ByteBuffer.wrap(bArr), (Collection) collection);
    }

    public void broadcast(ByteBuffer byteBuffer, Collection<WebSocket> collection) {
        if (byteBuffer == null || collection == null) {
            throw new IllegalArgumentException();
        }
        doBroadcast(byteBuffer, collection);
    }

    public void broadcast(String str, Collection<WebSocket> collection) {
        if (str == null || collection == null) {
            throw new IllegalArgumentException();
        }
        doBroadcast(str, collection);
    }

    private void fillFrames(Draft draft, Map<Draft, List<Framedata>> map, String str, ByteBuffer byteBuffer) {
        if (!map.containsKey(draft)) {
            Object obj = null;
            if (str != null) {
                obj = draft.createFrames(str, false);
            }
            if (byteBuffer != null) {
                obj = draft.createFrames(byteBuffer, false);
            }
            if (obj != null) {
                map.put(draft, obj);
            }
        }
    }
}
