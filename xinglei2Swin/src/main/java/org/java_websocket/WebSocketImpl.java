package org.java_websocket;

import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.SelectionKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import javax.net.ssl.SSLSession;
import org.java_websocket.drafts.Draft;
import org.java_websocket.drafts.Draft_6455;
import org.java_websocket.enums.CloseHandshakeType;
import org.java_websocket.enums.Opcode;
import org.java_websocket.enums.ReadyState;
import org.java_websocket.enums.Role;
import org.java_websocket.exceptions.InvalidDataException;
import org.java_websocket.exceptions.WebsocketNotConnectedException;
import org.java_websocket.framing.Framedata;
import org.java_websocket.handshake.ClientHandshake;
import org.java_websocket.handshake.Handshakedata;
import org.java_websocket.interfaces.ISSLChannel;
import org.java_websocket.server.WebSocketServer.WebSocketWorker;
import org.java_websocket.util.Charsetfunctions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class WebSocketImpl implements WebSocket {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int DEFAULT_PORT = 80;
    public static final int DEFAULT_WSS_PORT = 443;
    public static final int RCVBUF = 16384;
    private Object attachment;
    private ByteChannel channel;
    private Integer closecode;
    private Boolean closedremotely;
    private String closemessage;
    private Draft draft;
    private boolean flushandclosestate;
    private ClientHandshake handshakerequest;
    public final BlockingQueue<ByteBuffer> inQueue;
    private SelectionKey key;
    private List<Draft> knownDrafts;
    private long lastPong;
    private final Logger log;
    public final BlockingQueue<ByteBuffer> outQueue;
    private volatile ReadyState readyState;
    private String resourceDescriptor;
    private Role role;
    private final Object synchronizeWriteObject;
    private ByteBuffer tmpHandshakeBytes;
    private WebSocketWorker workerThread;
    private final WebSocketListener wsl;

    public WebSocketImpl(WebSocketListener webSocketListener, List<Draft> list) {
        this(webSocketListener, null);
        this.role = Role.SERVER;
        if (list != null) {
            if (list.isEmpty() == null) {
                this.knownDrafts = list;
                return;
            }
        }
        this.knownDrafts = new ArrayList();
        this.knownDrafts.add(new Draft_6455());
    }

    public WebSocketImpl(WebSocketListener webSocketListener, Draft draft) {
        this.log = LoggerFactory.getLogger(WebSocketImpl.class);
        this.flushandclosestate = false;
        this.readyState = ReadyState.NOT_YET_CONNECTED;
        this.draft = null;
        this.tmpHandshakeBytes = ByteBuffer.allocate(0);
        this.handshakerequest = null;
        this.closemessage = null;
        this.closecode = null;
        this.closedremotely = null;
        this.resourceDescriptor = null;
        this.lastPong = System.nanoTime();
        this.synchronizeWriteObject = new Object();
        if (webSocketListener == null || (draft == null && this.role == Role.SERVER)) {
            throw new IllegalArgumentException("parameters must not be null");
        }
        this.outQueue = new LinkedBlockingQueue();
        this.inQueue = new LinkedBlockingQueue();
        this.wsl = webSocketListener;
        this.role = Role.CLIENT;
        if (draft != null) {
            this.draft = draft.copyInstance();
        }
    }

    public void decode(ByteBuffer byteBuffer) {
        this.log.trace("process({}): ({})", Integer.valueOf(byteBuffer.remaining()), byteBuffer.remaining() > 1000 ? "too big to display" : new String(byteBuffer.array(), byteBuffer.position(), byteBuffer.remaining()));
        if (this.readyState != ReadyState.NOT_YET_CONNECTED) {
            if (this.readyState == ReadyState.OPEN) {
                decodeFrames(byteBuffer);
            }
        } else if (decodeHandshake(byteBuffer) && !isClosing() && !isClosed()) {
            if (byteBuffer.hasRemaining()) {
                decodeFrames(byteBuffer);
            } else if (this.tmpHandshakeBytes.hasRemaining() != null) {
                decodeFrames(this.tmpHandshakeBytes);
            }
        }
    }

    private boolean decodeHandshake(java.nio.ByteBuffer r11) {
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
        r10 = this;
        r0 = r10.tmpHandshakeBytes;
        r0 = r0.capacity();
        if (r0 != 0) goto L_0x000a;
    L_0x0008:
        r0 = r11;
        goto L_0x003d;
    L_0x000a:
        r0 = r10.tmpHandshakeBytes;
        r0 = r0.remaining();
        r1 = r11.remaining();
        if (r0 >= r1) goto L_0x0031;
    L_0x0016:
        r0 = r10.tmpHandshakeBytes;
        r0 = r0.capacity();
        r1 = r11.remaining();
        r0 = r0 + r1;
        r0 = java.nio.ByteBuffer.allocate(r0);
        r1 = r10.tmpHandshakeBytes;
        r1.flip();
        r1 = r10.tmpHandshakeBytes;
        r0.put(r1);
        r10.tmpHandshakeBytes = r0;
    L_0x0031:
        r0 = r10.tmpHandshakeBytes;
        r0.put(r11);
        r0 = r10.tmpHandshakeBytes;
        r0.flip();
        r0 = r10.tmpHandshakeBytes;
    L_0x003d:
        r0.mark();
        r1 = 0;
        r2 = r10.role;	 Catch:{ InvalidHandshakeException -> 0x019c }
        r3 = org.java_websocket.enums.Role.SERVER;	 Catch:{ InvalidHandshakeException -> 0x019c }
        r4 = "Closing due to protocol error: wrong http function";
        r5 = 1;
        r6 = "wrong http function";
        r7 = 1002; // 0x3ea float:1.404E-42 double:4.95E-321;
        if (r2 != r3) goto L_0x0112;
    L_0x004e:
        r2 = r10.draft;	 Catch:{ InvalidHandshakeException -> 0x019c }
        if (r2 != 0) goto L_0x00e2;	 Catch:{ InvalidHandshakeException -> 0x019c }
    L_0x0052:
        r2 = r10.knownDrafts;	 Catch:{ InvalidHandshakeException -> 0x019c }
        r2 = r2.iterator();	 Catch:{ InvalidHandshakeException -> 0x019c }
    L_0x0058:
        r3 = r2.hasNext();	 Catch:{ InvalidHandshakeException -> 0x019c }
        if (r3 == 0) goto L_0x00cc;	 Catch:{ InvalidHandshakeException -> 0x019c }
    L_0x005e:
        r3 = r2.next();	 Catch:{ InvalidHandshakeException -> 0x019c }
        r3 = (org.java_websocket.drafts.Draft) r3;	 Catch:{ InvalidHandshakeException -> 0x019c }
        r3 = r3.copyInstance();	 Catch:{ InvalidHandshakeException -> 0x019c }
        r4 = r10.role;	 Catch:{ InvalidHandshakeException -> 0x0058 }
        r3.setParseMode(r4);	 Catch:{ InvalidHandshakeException -> 0x0058 }
        r0.reset();	 Catch:{ InvalidHandshakeException -> 0x0058 }
        r4 = r3.translateHandshake(r0);	 Catch:{ InvalidHandshakeException -> 0x0058 }
        r8 = r4 instanceof org.java_websocket.handshake.ClientHandshake;	 Catch:{ InvalidHandshakeException -> 0x0058 }
        if (r8 != 0) goto L_0x0088;	 Catch:{ InvalidHandshakeException -> 0x0058 }
    L_0x0078:
        r3 = r10.log;	 Catch:{ InvalidHandshakeException -> 0x0058 }
        r4 = "Closing due to wrong handshake";	 Catch:{ InvalidHandshakeException -> 0x0058 }
        r3.trace(r4);	 Catch:{ InvalidHandshakeException -> 0x0058 }
        r3 = new org.java_websocket.exceptions.InvalidDataException;	 Catch:{ InvalidHandshakeException -> 0x0058 }
        r3.<init>(r7, r6);	 Catch:{ InvalidHandshakeException -> 0x0058 }
        r10.closeConnectionDueToWrongHandshake(r3);	 Catch:{ InvalidHandshakeException -> 0x0058 }
        return r1;	 Catch:{ InvalidHandshakeException -> 0x0058 }
    L_0x0088:
        r4 = (org.java_websocket.handshake.ClientHandshake) r4;	 Catch:{ InvalidHandshakeException -> 0x0058 }
        r8 = r3.acceptHandshakeAsServer(r4);	 Catch:{ InvalidHandshakeException -> 0x0058 }
        r9 = org.java_websocket.enums.HandshakeState.MATCHED;	 Catch:{ InvalidHandshakeException -> 0x0058 }
        if (r8 != r9) goto L_0x0058;	 Catch:{ InvalidHandshakeException -> 0x0058 }
    L_0x0092:
        r8 = r4.getResourceDescriptor();	 Catch:{ InvalidHandshakeException -> 0x0058 }
        r10.resourceDescriptor = r8;	 Catch:{ InvalidHandshakeException -> 0x0058 }
        r8 = r10.wsl;	 Catch:{ InvalidDataException -> 0x00c0, RuntimeException -> 0x00af }
        r8 = r8.onWebsocketHandshakeReceivedAsServer(r10, r3, r4);	 Catch:{ InvalidDataException -> 0x00c0, RuntimeException -> 0x00af }
        r8 = r3.postProcessHandshakeResponseAsServer(r4, r8);	 Catch:{ InvalidHandshakeException -> 0x0058 }
        r8 = r3.createHandshake(r8);	 Catch:{ InvalidHandshakeException -> 0x0058 }
        r10.write(r8);	 Catch:{ InvalidHandshakeException -> 0x0058 }
        r10.draft = r3;	 Catch:{ InvalidHandshakeException -> 0x0058 }
        r10.open(r4);	 Catch:{ InvalidHandshakeException -> 0x0058 }
        return r5;	 Catch:{ InvalidHandshakeException -> 0x0058 }
    L_0x00af:
        r3 = move-exception;	 Catch:{ InvalidHandshakeException -> 0x0058 }
        r4 = r10.log;	 Catch:{ InvalidHandshakeException -> 0x0058 }
        r8 = "Closing due to internal server error";	 Catch:{ InvalidHandshakeException -> 0x0058 }
        r4.error(r8, r3);	 Catch:{ InvalidHandshakeException -> 0x0058 }
        r4 = r10.wsl;	 Catch:{ InvalidHandshakeException -> 0x0058 }
        r4.onWebsocketError(r10, r3);	 Catch:{ InvalidHandshakeException -> 0x0058 }
        r10.closeConnectionDueToInternalServerError(r3);	 Catch:{ InvalidHandshakeException -> 0x0058 }
        return r1;	 Catch:{ InvalidHandshakeException -> 0x0058 }
    L_0x00c0:
        r3 = move-exception;	 Catch:{ InvalidHandshakeException -> 0x0058 }
        r4 = r10.log;	 Catch:{ InvalidHandshakeException -> 0x0058 }
        r8 = "Closing due to wrong handshake. Possible handshake rejection";	 Catch:{ InvalidHandshakeException -> 0x0058 }
        r4.trace(r8, r3);	 Catch:{ InvalidHandshakeException -> 0x0058 }
        r10.closeConnectionDueToWrongHandshake(r3);	 Catch:{ InvalidHandshakeException -> 0x0058 }
        return r1;
    L_0x00cc:
        r2 = r10.draft;	 Catch:{ InvalidHandshakeException -> 0x019c }
        if (r2 != 0) goto L_0x00e1;	 Catch:{ InvalidHandshakeException -> 0x019c }
    L_0x00d0:
        r2 = r10.log;	 Catch:{ InvalidHandshakeException -> 0x019c }
        r3 = "Closing due to protocol error: no draft matches";	 Catch:{ InvalidHandshakeException -> 0x019c }
        r2.trace(r3);	 Catch:{ InvalidHandshakeException -> 0x019c }
        r2 = new org.java_websocket.exceptions.InvalidDataException;	 Catch:{ InvalidHandshakeException -> 0x019c }
        r3 = "no draft matches";	 Catch:{ InvalidHandshakeException -> 0x019c }
        r2.<init>(r7, r3);	 Catch:{ InvalidHandshakeException -> 0x019c }
        r10.closeConnectionDueToWrongHandshake(r2);	 Catch:{ InvalidHandshakeException -> 0x019c }
    L_0x00e1:
        return r1;	 Catch:{ InvalidHandshakeException -> 0x019c }
    L_0x00e2:
        r2 = r10.draft;	 Catch:{ InvalidHandshakeException -> 0x019c }
        r2 = r2.translateHandshake(r0);	 Catch:{ InvalidHandshakeException -> 0x019c }
        r3 = r2 instanceof org.java_websocket.handshake.ClientHandshake;	 Catch:{ InvalidHandshakeException -> 0x019c }
        if (r3 != 0) goto L_0x00f5;	 Catch:{ InvalidHandshakeException -> 0x019c }
    L_0x00ec:
        r2 = r10.log;	 Catch:{ InvalidHandshakeException -> 0x019c }
        r2.trace(r4);	 Catch:{ InvalidHandshakeException -> 0x019c }
        r10.flushAndClose(r7, r6, r1);	 Catch:{ InvalidHandshakeException -> 0x019c }
        return r1;	 Catch:{ InvalidHandshakeException -> 0x019c }
    L_0x00f5:
        r2 = (org.java_websocket.handshake.ClientHandshake) r2;	 Catch:{ InvalidHandshakeException -> 0x019c }
        r3 = r10.draft;	 Catch:{ InvalidHandshakeException -> 0x019c }
        r3 = r3.acceptHandshakeAsServer(r2);	 Catch:{ InvalidHandshakeException -> 0x019c }
        r4 = org.java_websocket.enums.HandshakeState.MATCHED;	 Catch:{ InvalidHandshakeException -> 0x019c }
        if (r3 != r4) goto L_0x0105;	 Catch:{ InvalidHandshakeException -> 0x019c }
    L_0x0101:
        r10.open(r2);	 Catch:{ InvalidHandshakeException -> 0x019c }
        return r5;	 Catch:{ InvalidHandshakeException -> 0x019c }
    L_0x0105:
        r2 = r10.log;	 Catch:{ InvalidHandshakeException -> 0x019c }
        r3 = "Closing due to protocol error: the handshake did finally not match";	 Catch:{ InvalidHandshakeException -> 0x019c }
        r2.trace(r3);	 Catch:{ InvalidHandshakeException -> 0x019c }
        r2 = "the handshake did finally not match";	 Catch:{ InvalidHandshakeException -> 0x019c }
        r10.close(r7, r2);	 Catch:{ InvalidHandshakeException -> 0x019c }
        return r1;	 Catch:{ InvalidHandshakeException -> 0x019c }
    L_0x0112:
        r2 = r10.role;	 Catch:{ InvalidHandshakeException -> 0x019c }
        r3 = org.java_websocket.enums.Role.CLIENT;	 Catch:{ InvalidHandshakeException -> 0x019c }
        if (r2 != r3) goto L_0x01dd;	 Catch:{ InvalidHandshakeException -> 0x019c }
    L_0x0118:
        r2 = r10.draft;	 Catch:{ InvalidHandshakeException -> 0x019c }
        r3 = r10.role;	 Catch:{ InvalidHandshakeException -> 0x019c }
        r2.setParseMode(r3);	 Catch:{ InvalidHandshakeException -> 0x019c }
        r2 = r10.draft;	 Catch:{ InvalidHandshakeException -> 0x019c }
        r2 = r2.translateHandshake(r0);	 Catch:{ InvalidHandshakeException -> 0x019c }
        r3 = r2 instanceof org.java_websocket.handshake.ServerHandshake;	 Catch:{ InvalidHandshakeException -> 0x019c }
        if (r3 != 0) goto L_0x0132;	 Catch:{ InvalidHandshakeException -> 0x019c }
    L_0x0129:
        r2 = r10.log;	 Catch:{ InvalidHandshakeException -> 0x019c }
        r2.trace(r4);	 Catch:{ InvalidHandshakeException -> 0x019c }
        r10.flushAndClose(r7, r6, r1);	 Catch:{ InvalidHandshakeException -> 0x019c }
        return r1;	 Catch:{ InvalidHandshakeException -> 0x019c }
    L_0x0132:
        r2 = (org.java_websocket.handshake.ServerHandshake) r2;	 Catch:{ InvalidHandshakeException -> 0x019c }
        r3 = r10.draft;	 Catch:{ InvalidHandshakeException -> 0x019c }
        r4 = r10.handshakerequest;	 Catch:{ InvalidHandshakeException -> 0x019c }
        r3 = r3.acceptHandshakeAsClient(r4, r2);	 Catch:{ InvalidHandshakeException -> 0x019c }
        r4 = org.java_websocket.enums.HandshakeState.MATCHED;	 Catch:{ InvalidHandshakeException -> 0x019c }
        if (r3 != r4) goto L_0x0175;
    L_0x0140:
        r3 = r10.wsl;	 Catch:{ InvalidDataException -> 0x0161, RuntimeException -> 0x014b }
        r4 = r10.handshakerequest;	 Catch:{ InvalidDataException -> 0x0161, RuntimeException -> 0x014b }
        r3.onWebsocketHandshakeReceivedAsClient(r10, r4, r2);	 Catch:{ InvalidDataException -> 0x0161, RuntimeException -> 0x014b }
        r10.open(r2);	 Catch:{ InvalidHandshakeException -> 0x019c }
        return r5;	 Catch:{ InvalidHandshakeException -> 0x019c }
    L_0x014b:
        r2 = move-exception;	 Catch:{ InvalidHandshakeException -> 0x019c }
        r3 = r10.log;	 Catch:{ InvalidHandshakeException -> 0x019c }
        r4 = "Closing since client was never connected";	 Catch:{ InvalidHandshakeException -> 0x019c }
        r3.error(r4, r2);	 Catch:{ InvalidHandshakeException -> 0x019c }
        r3 = r10.wsl;	 Catch:{ InvalidHandshakeException -> 0x019c }
        r3.onWebsocketError(r10, r2);	 Catch:{ InvalidHandshakeException -> 0x019c }
        r3 = -1;	 Catch:{ InvalidHandshakeException -> 0x019c }
        r2 = r2.getMessage();	 Catch:{ InvalidHandshakeException -> 0x019c }
        r10.flushAndClose(r3, r2, r1);	 Catch:{ InvalidHandshakeException -> 0x019c }
        return r1;	 Catch:{ InvalidHandshakeException -> 0x019c }
    L_0x0161:
        r2 = move-exception;	 Catch:{ InvalidHandshakeException -> 0x019c }
        r3 = r10.log;	 Catch:{ InvalidHandshakeException -> 0x019c }
        r4 = "Closing due to invalid data exception. Possible handshake rejection";	 Catch:{ InvalidHandshakeException -> 0x019c }
        r3.trace(r4, r2);	 Catch:{ InvalidHandshakeException -> 0x019c }
        r3 = r2.getCloseCode();	 Catch:{ InvalidHandshakeException -> 0x019c }
        r2 = r2.getMessage();	 Catch:{ InvalidHandshakeException -> 0x019c }
        r10.flushAndClose(r3, r2, r1);	 Catch:{ InvalidHandshakeException -> 0x019c }
        return r1;	 Catch:{ InvalidHandshakeException -> 0x019c }
    L_0x0175:
        r2 = r10.log;	 Catch:{ InvalidHandshakeException -> 0x019c }
        r3 = "Closing due to protocol error: draft {} refuses handshake";	 Catch:{ InvalidHandshakeException -> 0x019c }
        r4 = r10.draft;	 Catch:{ InvalidHandshakeException -> 0x019c }
        r2.trace(r3, r4);	 Catch:{ InvalidHandshakeException -> 0x019c }
        r2 = new java.lang.StringBuilder;	 Catch:{ InvalidHandshakeException -> 0x019c }
        r2.<init>();	 Catch:{ InvalidHandshakeException -> 0x019c }
        r3 = "draft ";	 Catch:{ InvalidHandshakeException -> 0x019c }
        r2.append(r3);	 Catch:{ InvalidHandshakeException -> 0x019c }
        r3 = r10.draft;	 Catch:{ InvalidHandshakeException -> 0x019c }
        r2.append(r3);	 Catch:{ InvalidHandshakeException -> 0x019c }
        r3 = " refuses handshake";	 Catch:{ InvalidHandshakeException -> 0x019c }
        r2.append(r3);	 Catch:{ InvalidHandshakeException -> 0x019c }
        r2 = r2.toString();	 Catch:{ InvalidHandshakeException -> 0x019c }
        r10.close(r7, r2);	 Catch:{ InvalidHandshakeException -> 0x019c }
        goto L_0x01dd;
    L_0x019a:
        r2 = move-exception;
        goto L_0x01a8;
    L_0x019c:
        r2 = move-exception;
        r3 = r10.log;	 Catch:{ IncompleteHandshakeException -> 0x019a }
        r4 = "Closing due to invalid handshake";	 Catch:{ IncompleteHandshakeException -> 0x019a }
        r3.trace(r4, r2);	 Catch:{ IncompleteHandshakeException -> 0x019a }
        r10.close(r2);	 Catch:{ IncompleteHandshakeException -> 0x019a }
        goto L_0x01dd;
    L_0x01a8:
        r3 = r10.tmpHandshakeBytes;
        r3 = r3.capacity();
        if (r3 != 0) goto L_0x01cb;
    L_0x01b0:
        r0.reset();
        r2 = r2.getPreferredSize();
        if (r2 != 0) goto L_0x01bf;
    L_0x01b9:
        r0 = r0.capacity();
        r2 = r0 + 16;
    L_0x01bf:
        r0 = java.nio.ByteBuffer.allocate(r2);
        r10.tmpHandshakeBytes = r0;
        r0 = r10.tmpHandshakeBytes;
        r0.put(r11);
        goto L_0x01dd;
    L_0x01cb:
        r11 = r10.tmpHandshakeBytes;
        r0 = r11.limit();
        r11.position(r0);
        r11 = r10.tmpHandshakeBytes;
        r0 = r11.capacity();
        r11.limit(r0);
    L_0x01dd:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.java_websocket.WebSocketImpl.decodeHandshake(java.nio.ByteBuffer):boolean");
    }

    private void decodeFrames(ByteBuffer byteBuffer) {
        try {
            for (Framedata framedata : this.draft.translateFrame(byteBuffer)) {
                this.log.trace("matched frame: {}", framedata);
                this.draft.processFrame(this, framedata);
            }
        } catch (InvalidDataException e) {
            if (e.getLimit() == Integer.MAX_VALUE) {
                this.log.error("Closing due to invalid size of frame", e);
                this.wsl.onWebsocketError(this, e);
            }
            close(e);
        } catch (InvalidDataException e2) {
            this.log.error("Closing due to invalid data in frame", e2);
            this.wsl.onWebsocketError(this, e2);
            close(e2);
        }
    }

    private void closeConnectionDueToWrongHandshake(InvalidDataException invalidDataException) {
        write(generateHttpResponseDueToError(404));
        flushAndClose(invalidDataException.getCloseCode(), invalidDataException.getMessage(), false);
    }

    private void closeConnectionDueToInternalServerError(RuntimeException runtimeException) {
        write(generateHttpResponseDueToError(500));
        flushAndClose(-1, runtimeException.getMessage(), false);
    }

    private ByteBuffer generateHttpResponseDueToError(int i) {
        i = i != 404 ? "500 Internal Server Error" : "404 WebSocket Upgrade Failure";
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HTTP/1.1 ");
        stringBuilder.append(i);
        stringBuilder.append("\r\nContent-Type: text/html\nServer: TooTallNate Java-WebSocket\r\nContent-Length: ");
        stringBuilder.append(i.length() + 48);
        stringBuilder.append("\r\n\r\n<html><head></head><body><h1>");
        stringBuilder.append(i);
        stringBuilder.append("</h1></body></html>");
        return ByteBuffer.wrap(Charsetfunctions.asciiBytes(stringBuilder.toString()));
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void close(int r6, java.lang.String r7, boolean r8) {
        /*
        r5 = this;
        monitor-enter(r5);
        r0 = r5.readyState;	 Catch:{ all -> 0x0086 }
        r1 = org.java_websocket.enums.ReadyState.CLOSING;	 Catch:{ all -> 0x0086 }
        if (r0 == r1) goto L_0x0084;
    L_0x0007:
        r0 = r5.readyState;	 Catch:{ all -> 0x0086 }
        r1 = org.java_websocket.enums.ReadyState.CLOSED;	 Catch:{ all -> 0x0086 }
        if (r0 == r1) goto L_0x0084;
    L_0x000d:
        r0 = r5.readyState;	 Catch:{ all -> 0x0086 }
        r1 = org.java_websocket.enums.ReadyState.OPEN;	 Catch:{ all -> 0x0086 }
        r2 = 0;
        if (r0 != r1) goto L_0x0067;
    L_0x0014:
        r0 = 1006; // 0x3ee float:1.41E-42 double:4.97E-321;
        if (r6 != r0) goto L_0x0021;
    L_0x0018:
        r8 = org.java_websocket.enums.ReadyState.CLOSING;	 Catch:{ all -> 0x0086 }
        r5.readyState = r8;	 Catch:{ all -> 0x0086 }
        r5.flushAndClose(r6, r7, r2);	 Catch:{ all -> 0x0086 }
        monitor-exit(r5);
        return;
    L_0x0021:
        r1 = r5.draft;	 Catch:{ all -> 0x0086 }
        r1 = r1.getCloseHandshakeType();	 Catch:{ all -> 0x0086 }
        r3 = org.java_websocket.enums.CloseHandshakeType.NONE;	 Catch:{ all -> 0x0086 }
        if (r1 == r3) goto L_0x0063;
    L_0x002b:
        if (r8 != 0) goto L_0x0039;
    L_0x002d:
        r1 = r5.wsl;	 Catch:{ RuntimeException -> 0x0033 }
        r1.onWebsocketCloseInitiated(r5, r6, r7);	 Catch:{ RuntimeException -> 0x0033 }
        goto L_0x0039;
    L_0x0033:
        r1 = move-exception;
        r3 = r5.wsl;	 Catch:{ InvalidDataException -> 0x0051 }
        r3.onWebsocketError(r5, r1);	 Catch:{ InvalidDataException -> 0x0051 }
    L_0x0039:
        r1 = r5.isOpen();	 Catch:{ InvalidDataException -> 0x0051 }
        if (r1 == 0) goto L_0x0063;
    L_0x003f:
        r1 = new org.java_websocket.framing.CloseFrame;	 Catch:{ InvalidDataException -> 0x0051 }
        r1.<init>();	 Catch:{ InvalidDataException -> 0x0051 }
        r1.setReason(r7);	 Catch:{ InvalidDataException -> 0x0051 }
        r1.setCode(r6);	 Catch:{ InvalidDataException -> 0x0051 }
        r1.isValid();	 Catch:{ InvalidDataException -> 0x0051 }
        r5.sendFrame(r1);	 Catch:{ InvalidDataException -> 0x0051 }
        goto L_0x0063;
    L_0x0051:
        r1 = move-exception;
        r3 = r5.log;	 Catch:{ all -> 0x0086 }
        r4 = "generated frame is invalid";
        r3.error(r4, r1);	 Catch:{ all -> 0x0086 }
        r3 = r5.wsl;	 Catch:{ all -> 0x0086 }
        r3.onWebsocketError(r5, r1);	 Catch:{ all -> 0x0086 }
        r1 = "generated frame is invalid";
        r5.flushAndClose(r0, r1, r2);	 Catch:{ all -> 0x0086 }
    L_0x0063:
        r5.flushAndClose(r6, r7, r8);	 Catch:{ all -> 0x0086 }
        goto L_0x007b;
    L_0x0067:
        r0 = -3;
        if (r6 != r0) goto L_0x006f;
    L_0x006a:
        r6 = 1;
        r5.flushAndClose(r0, r7, r6);	 Catch:{ all -> 0x0086 }
        goto L_0x007b;
    L_0x006f:
        r0 = 1002; // 0x3ea float:1.404E-42 double:4.95E-321;
        if (r6 != r0) goto L_0x0077;
    L_0x0073:
        r5.flushAndClose(r6, r7, r8);	 Catch:{ all -> 0x0086 }
        goto L_0x007b;
    L_0x0077:
        r6 = -1;
        r5.flushAndClose(r6, r7, r2);	 Catch:{ all -> 0x0086 }
    L_0x007b:
        r6 = org.java_websocket.enums.ReadyState.CLOSING;	 Catch:{ all -> 0x0086 }
        r5.readyState = r6;	 Catch:{ all -> 0x0086 }
        r6 = 0;
        r5.tmpHandshakeBytes = r6;	 Catch:{ all -> 0x0086 }
        monitor-exit(r5);
        return;
    L_0x0084:
        monitor-exit(r5);
        return;
    L_0x0086:
        r6 = move-exception;
        monitor-exit(r5);
        throw r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.java_websocket.WebSocketImpl.close(int, java.lang.String, boolean):void");
    }

    public void close(int i, String str) {
        close(i, str, false);
    }

    public synchronized void closeConnection(int i, String str, boolean z) {
        if (this.readyState != ReadyState.CLOSED) {
            if (this.readyState == ReadyState.OPEN && i == 1006) {
                this.readyState = ReadyState.CLOSING;
            }
            if (this.key != null) {
                this.key.cancel();
            }
            if (this.channel != null) {
                try {
                    this.channel.close();
                } catch (Throwable e) {
                    if (e.getMessage() == null || !e.getMessage().equals("Broken pipe")) {
                        this.log.error("Exception during channel.close()", e);
                        this.wsl.onWebsocketError(this, e);
                    } else {
                        this.log.trace("Caught IOException: Broken pipe during closeConnection()", e);
                    }
                }
            }
            try {
                this.wsl.onWebsocketClose(this, i, str, z);
            } catch (int i2) {
                this.wsl.onWebsocketError(this, i2);
            }
            if (this.draft != 0) {
                this.draft.reset();
            }
            this.handshakerequest = 0;
            this.readyState = ReadyState.CLOSED;
        }
    }

    protected void closeConnection(int i, boolean z) {
        closeConnection(i, "", z);
    }

    public void closeConnection() {
        if (this.closedremotely != null) {
            closeConnection(this.closecode.intValue(), this.closemessage, this.closedremotely.booleanValue());
            return;
        }
        throw new IllegalStateException("this method must be used in conjunction with flushAndClose");
    }

    public void closeConnection(int i, String str) {
        closeConnection(i, str, false);
    }

    public synchronized void flushAndClose(int i, String str, boolean z) {
        if (!this.flushandclosestate) {
            this.closecode = Integer.valueOf(i);
            this.closemessage = str;
            this.closedremotely = Boolean.valueOf(z);
            this.flushandclosestate = true;
            this.wsl.onWriteDemand(this);
            try {
                this.wsl.onWebsocketClosing(this, i, str, z);
            } catch (int i2) {
                this.log.error("Exception in onWebsocketClosing", i2);
                this.wsl.onWebsocketError(this, i2);
            }
            if (this.draft != 0) {
                this.draft.reset();
            }
            this.handshakerequest = 0;
        }
    }

    public void eot() {
        if (this.readyState == ReadyState.NOT_YET_CONNECTED) {
            closeConnection(-1, true);
        } else if (this.flushandclosestate) {
            closeConnection(this.closecode.intValue(), this.closemessage, this.closedremotely.booleanValue());
        } else if (this.draft.getCloseHandshakeType() == CloseHandshakeType.NONE) {
            closeConnection(1000, true);
        } else if (this.draft.getCloseHandshakeType() != CloseHandshakeType.ONEWAY) {
            closeConnection(1006, true);
        } else if (this.role == Role.SERVER) {
            closeConnection(1006, true);
        } else {
            closeConnection(1000, true);
        }
    }

    public void close(int i) {
        close(i, "", false);
    }

    public void close(InvalidDataException invalidDataException) {
        close(invalidDataException.getCloseCode(), invalidDataException.getMessage(), false);
    }

    public void send(String str) {
        if (str != null) {
            send(this.draft.createFrames(str, this.role == Role.CLIENT));
            return;
        }
        throw new IllegalArgumentException("Cannot send 'null' data to a WebSocketImpl.");
    }

    public void send(ByteBuffer byteBuffer) {
        if (byteBuffer != null) {
            send(this.draft.createFrames(byteBuffer, this.role == Role.CLIENT));
            return;
        }
        throw new IllegalArgumentException("Cannot send 'null' data to a WebSocketImpl.");
    }

    public void send(byte[] bArr) {
        send(ByteBuffer.wrap(bArr));
    }

    private void send(Collection<Framedata> collection) {
        if (!isOpen()) {
            throw new WebsocketNotConnectedException();
        } else if (collection != null) {
            List arrayList = new ArrayList();
            for (Framedata framedata : collection) {
                this.log.trace("send frame: {}", framedata);
                arrayList.add(this.draft.createBinaryFrame(framedata));
            }
            write(arrayList);
        } else {
            throw new IllegalArgumentException();
        }
    }

    public void sendFragmentedFrame(Opcode opcode, ByteBuffer byteBuffer, boolean z) {
        send(this.draft.continuousFrame(opcode, byteBuffer, z));
    }

    public void sendFrame(Collection<Framedata> collection) {
        send((Collection) collection);
    }

    public void sendFrame(Framedata framedata) {
        send(Collections.singletonList(framedata));
    }

    public void sendPing() throws NullPointerException {
        Framedata onPreparePing = this.wsl.onPreparePing(this);
        if (onPreparePing != null) {
            sendFrame(onPreparePing);
            return;
        }
        throw new NullPointerException("onPreparePing(WebSocket) returned null. PingFrame to sent can't be null.");
    }

    public boolean hasBufferedData() {
        return this.outQueue.isEmpty() ^ 1;
    }

    public void startHandshake(org.java_websocket.handshake.ClientHandshakeBuilder r4) throws org.java_websocket.exceptions.InvalidHandshakeException {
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
        r3 = this;
        r0 = r3.draft;
        r0 = r0.postProcessHandshakeRequestAsClient(r4);
        r3.handshakerequest = r0;
        r4 = r4.getResourceDescriptor();
        r3.resourceDescriptor = r4;
        r4 = r3.wsl;	 Catch:{ InvalidDataException -> 0x0045, RuntimeException -> 0x0021 }
        r0 = r3.handshakerequest;	 Catch:{ InvalidDataException -> 0x0045, RuntimeException -> 0x0021 }
        r4.onWebsocketHandshakeSentAsClient(r3, r0);	 Catch:{ InvalidDataException -> 0x0045, RuntimeException -> 0x0021 }
        r4 = r3.draft;
        r0 = r3.handshakerequest;
        r4 = r4.createHandshake(r0);
        r3.write(r4);
        return;
    L_0x0021:
        r4 = move-exception;
        r0 = r3.log;
        r1 = "Exception in startHandshake";
        r0.error(r1, r4);
        r0 = r3.wsl;
        r0.onWebsocketError(r3, r4);
        r0 = new org.java_websocket.exceptions.InvalidHandshakeException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "rejected because of ";
        r1.append(r2);
        r1.append(r4);
        r4 = r1.toString();
        r0.<init>(r4);
        throw r0;
    L_0x0045:
        r4 = new org.java_websocket.exceptions.InvalidHandshakeException;
        r0 = "Handshake data rejected by client.";
        r4.<init>(r0);
        throw r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.java_websocket.WebSocketImpl.startHandshake(org.java_websocket.handshake.ClientHandshakeBuilder):void");
    }

    private void write(ByteBuffer byteBuffer) {
        this.log.trace("write({}): {}", Integer.valueOf(byteBuffer.remaining()), byteBuffer.remaining() > 1000 ? "too big to display" : new String(byteBuffer.array()));
        this.outQueue.add(byteBuffer);
        this.wsl.onWriteDemand(this);
    }

    private void write(List<ByteBuffer> list) {
        synchronized (this.synchronizeWriteObject) {
            for (ByteBuffer write : list) {
                write(write);
            }
        }
    }

    private void open(Handshakedata handshakedata) {
        this.log.trace("open using draft: {}", this.draft);
        this.readyState = ReadyState.OPEN;
        try {
            this.wsl.onWebsocketOpen(this, handshakedata);
        } catch (Handshakedata handshakedata2) {
            this.wsl.onWebsocketError(this, handshakedata2);
        }
    }

    public boolean isOpen() {
        return this.readyState == ReadyState.OPEN;
    }

    public boolean isClosing() {
        return this.readyState == ReadyState.CLOSING;
    }

    public boolean isFlushAndClose() {
        return this.flushandclosestate;
    }

    public boolean isClosed() {
        return this.readyState == ReadyState.CLOSED;
    }

    public ReadyState getReadyState() {
        return this.readyState;
    }

    public void setSelectionKey(SelectionKey selectionKey) {
        this.key = selectionKey;
    }

    public SelectionKey getSelectionKey() {
        return this.key;
    }

    public String toString() {
        return super.toString();
    }

    public InetSocketAddress getRemoteSocketAddress() {
        return this.wsl.getRemoteSocketAddress(this);
    }

    public InetSocketAddress getLocalSocketAddress() {
        return this.wsl.getLocalSocketAddress(this);
    }

    public Draft getDraft() {
        return this.draft;
    }

    public void close() {
        close(1000);
    }

    public String getResourceDescriptor() {
        return this.resourceDescriptor;
    }

    long getLastPong() {
        return this.lastPong;
    }

    public void updateLastPong() {
        this.lastPong = System.nanoTime();
    }

    public WebSocketListener getWebSocketListener() {
        return this.wsl;
    }

    public <T> T getAttachment() {
        return this.attachment;
    }

    public boolean hasSSLSupport() {
        return this.channel instanceof ISSLChannel;
    }

    public SSLSession getSSLSession() {
        if (hasSSLSupport()) {
            return ((ISSLChannel) this.channel).getSSLEngine().getSession();
        }
        throw new IllegalArgumentException("This websocket uses ws instead of wss. No SSLSession available.");
    }

    public <T> void setAttachment(T t) {
        this.attachment = t;
    }

    public ByteChannel getChannel() {
        return this.channel;
    }

    public void setChannel(ByteChannel byteChannel) {
        this.channel = byteChannel;
    }

    public WebSocketWorker getWorkerThread() {
        return this.workerThread;
    }

    public void setWorkerThread(WebSocketWorker webSocketWorker) {
        this.workerThread = webSocketWorker;
    }
}
