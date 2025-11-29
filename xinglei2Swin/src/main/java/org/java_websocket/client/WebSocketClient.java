package org.java_websocket.client;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.URI;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import org.java_websocket.AbstractWebSocket;
import org.java_websocket.WebSocket;
import org.java_websocket.WebSocketImpl;
import org.java_websocket.WebSocketListener;
import org.java_websocket.drafts.Draft;
import org.java_websocket.drafts.Draft_6455;
import org.java_websocket.enums.Opcode;
import org.java_websocket.enums.ReadyState;
import org.java_websocket.exceptions.InvalidHandshakeException;
import org.java_websocket.framing.Framedata;
import org.java_websocket.handshake.HandshakeImpl1Client;
import org.java_websocket.handshake.Handshakedata;
import org.java_websocket.handshake.ServerHandshake;

public abstract class WebSocketClient extends AbstractWebSocket implements Runnable, WebSocket {
    private CountDownLatch closeLatch;
    private CountDownLatch connectLatch;
    private Thread connectReadThread;
    private int connectTimeout;
    private DnsResolver dnsResolver;
    private Draft draft;
    private WebSocketImpl engine;
    private Map<String, String> headers;
    private OutputStream ostream;
    private Proxy proxy;
    private Socket socket;
    private SocketFactory socketFactory;
    protected URI uri;
    private Thread writeThread;

    private class WebsocketWriteThread implements Runnable {
        private final WebSocketClient webSocketClient;

        WebsocketWriteThread(WebSocketClient webSocketClient) {
            this.webSocketClient = webSocketClient;
        }

        public void run() {
            Thread currentThread = Thread.currentThread();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("WebSocketWriteThread-");
            stringBuilder.append(Thread.currentThread().getId());
            currentThread.setName(stringBuilder.toString());
            try {
                runWriteData();
            } catch (IOException e) {
                WebSocketClient.this.handleIOException(e);
            } catch (Throwable th) {
                closeSocket();
                WebSocketClient.this.writeThread = null;
            }
            closeSocket();
            WebSocketClient.this.writeThread = null;
        }

        private void runWriteData() throws java.io.IOException {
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
            r5 = this;
        L_0x0000:
            r0 = 0;
            r1 = java.lang.Thread.interrupted();	 Catch:{ InterruptedException -> 0x0030 }
            if (r1 != 0) goto L_0x006a;	 Catch:{ InterruptedException -> 0x0030 }
        L_0x0007:
            r1 = org.java_websocket.client.WebSocketClient.this;	 Catch:{ InterruptedException -> 0x0030 }
            r1 = r1.engine;	 Catch:{ InterruptedException -> 0x0030 }
            r1 = r1.outQueue;	 Catch:{ InterruptedException -> 0x0030 }
            r1 = r1.take();	 Catch:{ InterruptedException -> 0x0030 }
            r1 = (java.nio.ByteBuffer) r1;	 Catch:{ InterruptedException -> 0x0030 }
            r2 = org.java_websocket.client.WebSocketClient.this;	 Catch:{ InterruptedException -> 0x0030 }
            r2 = r2.ostream;	 Catch:{ InterruptedException -> 0x0030 }
            r3 = r1.array();	 Catch:{ InterruptedException -> 0x0030 }
            r1 = r1.limit();	 Catch:{ InterruptedException -> 0x0030 }
            r2.write(r3, r0, r1);	 Catch:{ InterruptedException -> 0x0030 }
            r1 = org.java_websocket.client.WebSocketClient.this;	 Catch:{ InterruptedException -> 0x0030 }
            r1 = r1.ostream;	 Catch:{ InterruptedException -> 0x0030 }
            r1.flush();	 Catch:{ InterruptedException -> 0x0030 }
            goto L_0x0000;
        L_0x0030:
            r1 = org.java_websocket.client.WebSocketClient.this;
            r1 = r1.engine;
            r1 = r1.outQueue;
            r1 = r1.iterator();
        L_0x003c:
            r2 = r1.hasNext();
            if (r2 == 0) goto L_0x0063;
        L_0x0042:
            r2 = r1.next();
            r2 = (java.nio.ByteBuffer) r2;
            r3 = org.java_websocket.client.WebSocketClient.this;
            r3 = r3.ostream;
            r4 = r2.array();
            r2 = r2.limit();
            r3.write(r4, r0, r2);
            r2 = org.java_websocket.client.WebSocketClient.this;
            r2 = r2.ostream;
            r2.flush();
            goto L_0x003c;
        L_0x0063:
            r0 = java.lang.Thread.currentThread();
            r0.interrupt();
        L_0x006a:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.java_websocket.client.WebSocketClient.WebsocketWriteThread.runWriteData():void");
        }

        private void closeSocket() {
            try {
                if (WebSocketClient.this.socket != null) {
                    WebSocketClient.this.socket.close();
                }
            } catch (Exception e) {
                WebSocketClient.this.onWebsocketError(this.webSocketClient, e);
            }
        }
    }

    public abstract void onClose(int i, String str, boolean z);

    public void onCloseInitiated(int i, String str) {
    }

    public void onClosing(int i, String str, boolean z) {
    }

    public abstract void onError(Exception exception);

    public abstract void onMessage(String str);

    public void onMessage(ByteBuffer byteBuffer) {
    }

    public abstract void onOpen(ServerHandshake serverHandshake);

    public final void onWriteDemand(WebSocket webSocket) {
    }

    public WebSocketClient(URI uri) {
        this(uri, new Draft_6455());
    }

    public WebSocketClient(URI uri, Draft draft) {
        this(uri, draft, null, 0);
    }

    public WebSocketClient(URI uri, Map<String, String> map) {
        this(uri, new Draft_6455(), map);
    }

    public WebSocketClient(URI uri, Draft draft, Map<String, String> map) {
        this(uri, draft, map, 0);
    }

    public WebSocketClient(URI uri, Draft draft, Map<String, String> map, int i) {
        this.uri = null;
        this.engine = null;
        this.socket = null;
        this.socketFactory = null;
        this.proxy = Proxy.NO_PROXY;
        this.connectLatch = new CountDownLatch(1);
        this.closeLatch = new CountDownLatch(1);
        this.connectTimeout = 0;
        this.dnsResolver = null;
        if (uri == null) {
            throw new IllegalArgumentException();
        } else if (draft != null) {
            this.uri = uri;
            this.draft = draft;
            this.dnsResolver = new DnsResolver() {
                public InetAddress resolve(URI uri) throws UnknownHostException {
                    return InetAddress.getByName(uri.getHost());
                }
            };
            if (map != null) {
                this.headers = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                this.headers.putAll(map);
            }
            this.connectTimeout = i;
            setTcpNoDelay(false);
            setReuseAddr(false);
            this.engine = new WebSocketImpl((WebSocketListener) this, draft);
        } else {
            throw new IllegalArgumentException("null as draft is permitted for `WebSocketServer` only!");
        }
    }

    public URI getURI() {
        return this.uri;
    }

    public Draft getDraft() {
        return this.draft;
    }

    public Socket getSocket() {
        return this.socket;
    }

    public void addHeader(String str, String str2) {
        if (this.headers == null) {
            this.headers = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        }
        this.headers.put(str, str2);
    }

    public String removeHeader(String str) {
        Map map = this.headers;
        if (map == null) {
            return null;
        }
        return (String) map.remove(str);
    }

    public void clearHeaders() {
        this.headers = null;
    }

    public void setDnsResolver(DnsResolver dnsResolver) {
        this.dnsResolver = dnsResolver;
    }

    public void reconnect() {
        reset();
        connect();
    }

    public boolean reconnectBlocking() throws InterruptedException {
        reset();
        return connectBlocking();
    }

    private void reset() {
        Thread currentThread = Thread.currentThread();
        if (currentThread == this.writeThread || currentThread == this.connectReadThread) {
            throw new IllegalStateException("You cannot initialize a reconnect out of the websocket thread. Use reconnect in another thread to insure a successful cleanup.");
        }
        try {
            closeBlocking();
            if (this.writeThread != null) {
                this.writeThread.interrupt();
                this.writeThread = null;
            }
            if (this.connectReadThread != null) {
                this.connectReadThread.interrupt();
                this.connectReadThread = null;
            }
            this.draft.reset();
            if (this.socket != null) {
                this.socket.close();
                this.socket = null;
            }
            this.connectLatch = new CountDownLatch(1);
            this.closeLatch = new CountDownLatch(1);
            this.engine = new WebSocketImpl((WebSocketListener) this, this.draft);
        } catch (Exception e) {
            onError(e);
            this.engine.closeConnection(1006, e.getMessage());
        }
    }

    public void connect() {
        if (this.connectReadThread == null) {
            this.connectReadThread = new Thread(this);
            Thread thread = this.connectReadThread;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("WebSocketConnectReadThread-");
            stringBuilder.append(this.connectReadThread.getId());
            thread.setName(stringBuilder.toString());
            this.connectReadThread.start();
            return;
        }
        throw new IllegalStateException("WebSocketClient objects are not reuseable");
    }

    public boolean connectBlocking() throws InterruptedException {
        connect();
        this.connectLatch.await();
        return this.engine.isOpen();
    }

    public boolean connectBlocking(long j, TimeUnit timeUnit) throws InterruptedException {
        connect();
        return (this.connectLatch.await(j, timeUnit) == null || this.engine.isOpen() == null) ? 0 : 1;
    }

    public void close() {
        if (this.writeThread != null) {
            this.engine.close(1000);
        }
    }

    public void closeBlocking() throws InterruptedException {
        close();
        this.closeLatch.await();
    }

    public void send(String str) {
        this.engine.send(str);
    }

    public void send(byte[] bArr) {
        this.engine.send(bArr);
    }

    public <T> T getAttachment() {
        return this.engine.getAttachment();
    }

    public <T> void setAttachment(T t) {
        this.engine.setAttachment(t);
    }

    protected Collection<WebSocket> getConnections() {
        return Collections.singletonList(this.engine);
    }

    public void sendPing() {
        this.engine.sendPing();
    }

    public void run() {
        try {
            Object obj;
            SSLContext instance;
            SSLSocket sSLSocket;
            SSLParameters sSLParameters;
            InputStream inputStream;
            byte[] bArr;
            int read;
            if (this.socketFactory != null) {
                this.socket = this.socketFactory.createSocket();
            } else if (this.socket == null) {
                this.socket = new Socket(this.proxy);
                obj = 1;
                this.socket.setTcpNoDelay(isTcpNoDelay());
                this.socket.setReuseAddress(isReuseAddr());
                if (!this.socket.isConnected()) {
                    this.socket.connect(new InetSocketAddress(this.dnsResolver.resolve(this.uri), getPort()), this.connectTimeout);
                }
                if (obj != null && "wss".equals(this.uri.getScheme())) {
                    instance = SSLContext.getInstance("TLSv1.2");
                    instance.init(null, null, null);
                    this.socket = instance.getSocketFactory().createSocket(this.socket, this.uri.getHost(), getPort(), true);
                }
                if (this.socket instanceof SSLSocket) {
                    sSLSocket = (SSLSocket) this.socket;
                    sSLParameters = sSLSocket.getSSLParameters();
                    onSetSSLParameters(sSLParameters);
                    sSLSocket.setSSLParameters(sSLParameters);
                }
                inputStream = this.socket.getInputStream();
                this.ostream = this.socket.getOutputStream();
                sendHandshake();
                this.writeThread = new Thread(new WebsocketWriteThread(this));
                this.writeThread.start();
                bArr = new byte[16384];
                while (!isClosing() && !isClosed()) {
                    try {
                        read = inputStream.read(bArr);
                        if (read != -1) {
                            break;
                        }
                        this.engine.decode(ByteBuffer.wrap(bArr, 0, read));
                    } catch (IOException e) {
                        handleIOException(e);
                    } catch (Exception e2) {
                        onError(e2);
                        this.engine.closeConnection(1006, e2.getMessage());
                    }
                }
                this.engine.eot();
                this.connectReadThread = null;
            } else if (this.socket.isClosed()) {
                throw new IOException();
            }
            obj = null;
            this.socket.setTcpNoDelay(isTcpNoDelay());
            this.socket.setReuseAddress(isReuseAddr());
            if (this.socket.isConnected()) {
                this.socket.connect(new InetSocketAddress(this.dnsResolver.resolve(this.uri), getPort()), this.connectTimeout);
            }
            instance = SSLContext.getInstance("TLSv1.2");
            instance.init(null, null, null);
            this.socket = instance.getSocketFactory().createSocket(this.socket, this.uri.getHost(), getPort(), true);
            if (this.socket instanceof SSLSocket) {
                sSLSocket = (SSLSocket) this.socket;
                sSLParameters = sSLSocket.getSSLParameters();
                onSetSSLParameters(sSLParameters);
                sSLSocket.setSSLParameters(sSLParameters);
            }
            inputStream = this.socket.getInputStream();
            this.ostream = this.socket.getOutputStream();
            sendHandshake();
            this.writeThread = new Thread(new WebsocketWriteThread(this));
            this.writeThread.start();
            bArr = new byte[16384];
            while (!isClosing()) {
                read = inputStream.read(bArr);
                if (read != -1) {
                    break;
                }
                this.engine.decode(ByteBuffer.wrap(bArr, 0, read));
            }
            this.engine.eot();
            this.connectReadThread = null;
        } catch (Exception e3) {
            onWebsocketError(this.engine, e3);
            this.engine.closeConnection(-1, e3.getMessage());
        } catch (InternalError e4) {
            if ((e4.getCause() instanceof InvocationTargetException) && (e4.getCause().getCause() instanceof IOException)) {
                IOException iOException = (IOException) e4.getCause().getCause();
                onWebsocketError(this.engine, iOException);
                this.engine.closeConnection(-1, iOException.getMessage());
                return;
            }
            throw e4;
        }
    }

    protected void onSetSSLParameters(SSLParameters sSLParameters) {
        sSLParameters.setEndpointIdentificationAlgorithm("HTTPS");
    }

    private int getPort() {
        int port = this.uri.getPort();
        if (port != -1) {
            return port;
        }
        String scheme = this.uri.getScheme();
        if ("wss".equals(scheme)) {
            return WebSocketImpl.DEFAULT_WSS_PORT;
        }
        if ("ws".equals(scheme)) {
            return 80;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("unknown scheme: ");
        stringBuilder.append(scheme);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    private void sendHandshake() throws InvalidHandshakeException {
        StringBuilder stringBuilder;
        String rawPath = this.uri.getRawPath();
        String rawQuery = this.uri.getRawQuery();
        if (rawPath == null || rawPath.length() == 0) {
            rawPath = "/";
        }
        if (rawQuery != null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(rawPath);
            stringBuilder.append('?');
            stringBuilder.append(rawQuery);
            rawPath = stringBuilder.toString();
        }
        int port = getPort();
        stringBuilder = new StringBuilder();
        stringBuilder.append(this.uri.getHost());
        if (port == 80 || port == WebSocketImpl.DEFAULT_WSS_PORT) {
            rawQuery = "";
        } else {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(":");
            stringBuilder2.append(port);
            rawQuery = stringBuilder2.toString();
        }
        stringBuilder.append(rawQuery);
        rawQuery = stringBuilder.toString();
        Object handshakeImpl1Client = new HandshakeImpl1Client();
        handshakeImpl1Client.setResourceDescriptor(rawPath);
        handshakeImpl1Client.put("Host", rawQuery);
        Map map = this.headers;
        if (map != null) {
            for (Entry entry : map.entrySet()) {
                handshakeImpl1Client.put((String) entry.getKey(), (String) entry.getValue());
            }
        }
        this.engine.startHandshake(handshakeImpl1Client);
    }

    public ReadyState getReadyState() {
        return this.engine.getReadyState();
    }

    public final void onWebsocketMessage(WebSocket webSocket, String str) {
        onMessage(str);
    }

    public final void onWebsocketMessage(WebSocket webSocket, ByteBuffer byteBuffer) {
        onMessage(byteBuffer);
    }

    public final void onWebsocketOpen(WebSocket webSocket, Handshakedata handshakedata) {
        startConnectionLostTimer();
        onOpen((ServerHandshake) handshakedata);
        this.connectLatch.countDown();
    }

    public final void onWebsocketClose(WebSocket webSocket, int i, String str, boolean z) {
        stopConnectionLostTimer();
        webSocket = this.writeThread;
        if (webSocket != null) {
            webSocket.interrupt();
        }
        onClose(i, str, z);
        this.connectLatch.countDown();
        this.closeLatch.countDown();
    }

    public final void onWebsocketError(WebSocket webSocket, Exception exception) {
        onError(exception);
    }

    public void onWebsocketCloseInitiated(WebSocket webSocket, int i, String str) {
        onCloseInitiated(i, str);
    }

    public void onWebsocketClosing(WebSocket webSocket, int i, String str, boolean z) {
        onClosing(i, str, z);
    }

    public WebSocket getConnection() {
        return this.engine;
    }

    public InetSocketAddress getLocalSocketAddress(WebSocket webSocket) {
        webSocket = this.socket;
        return webSocket != null ? (InetSocketAddress) webSocket.getLocalSocketAddress() : null;
    }

    public InetSocketAddress getRemoteSocketAddress(WebSocket webSocket) {
        webSocket = this.socket;
        return webSocket != null ? (InetSocketAddress) webSocket.getRemoteSocketAddress() : null;
    }

    public void setProxy(Proxy proxy) {
        if (proxy != null) {
            this.proxy = proxy;
            return;
        }
        throw new IllegalArgumentException();
    }

    @Deprecated
    public void setSocket(Socket socket) {
        if (this.socket == null) {
            this.socket = socket;
            return;
        }
        throw new IllegalStateException("socket has already been set");
    }

    public void setSocketFactory(SocketFactory socketFactory) {
        this.socketFactory = socketFactory;
    }

    public void sendFragmentedFrame(Opcode opcode, ByteBuffer byteBuffer, boolean z) {
        this.engine.sendFragmentedFrame(opcode, byteBuffer, z);
    }

    public boolean isOpen() {
        return this.engine.isOpen();
    }

    public boolean isFlushAndClose() {
        return this.engine.isFlushAndClose();
    }

    public boolean isClosed() {
        return this.engine.isClosed();
    }

    public boolean isClosing() {
        return this.engine.isClosing();
    }

    public boolean hasBufferedData() {
        return this.engine.hasBufferedData();
    }

    public void close(int i) {
        this.engine.close(i);
    }

    public void close(int i, String str) {
        this.engine.close(i, str);
    }

    public void closeConnection(int i, String str) {
        this.engine.closeConnection(i, str);
    }

    public void send(ByteBuffer byteBuffer) {
        this.engine.send(byteBuffer);
    }

    public void sendFrame(Framedata framedata) {
        this.engine.sendFrame(framedata);
    }

    public void sendFrame(Collection<Framedata> collection) {
        this.engine.sendFrame((Collection) collection);
    }

    public InetSocketAddress getLocalSocketAddress() {
        return this.engine.getLocalSocketAddress();
    }

    public InetSocketAddress getRemoteSocketAddress() {
        return this.engine.getRemoteSocketAddress();
    }

    public String getResourceDescriptor() {
        return this.uri.getPath();
    }

    public boolean hasSSLSupport() {
        return this.engine.hasSSLSupport();
    }

    public SSLSession getSSLSession() {
        return this.engine.getSSLSession();
    }

    private void handleIOException(IOException iOException) {
        if (iOException instanceof SSLException) {
            onError(iOException);
        }
        this.engine.eot();
    }
}
