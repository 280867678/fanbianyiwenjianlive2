package org.java_websocket;

import com.wilbur.clingdemo.p438c.C16614d;
import java.io.IOException;
import java.io.PrintStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.NotYetConnectedException;
import java.nio.channels.SelectionKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import org.java_websocket.WebSocket;
import org.java_websocket.drafts.C21152a;
import org.java_websocket.drafts.Draft;
import org.java_websocket.exceptions.IncompleteHandshakeException;
import org.java_websocket.exceptions.InvalidDataException;
import org.java_websocket.exceptions.InvalidHandshakeException;
import org.java_websocket.exceptions.WebsocketNotConnectedException;
import org.java_websocket.framing.C21167b;
import org.java_websocket.framing.C21173g;
import org.java_websocket.framing.Framedata;
import org.java_websocket.p584c.AbstractC21140a;
import org.java_websocket.p584c.AbstractC21141b;
import org.java_websocket.p584c.AbstractC21145f;
import org.java_websocket.p584c.AbstractC21147h;
import org.java_websocket.p586e.AbstractRunnableC21157d;
import org.java_websocket.p587f.C21165c;

/* renamed from: org.java_websocket.h */
/* loaded from: classes.dex */
public class C21177h implements WebSocket {

    /* renamed from: e */
    public final BlockingQueue<ByteBuffer> f65767e;

    /* renamed from: f */
    public final BlockingQueue<ByteBuffer> f65768f;

    /* renamed from: g */
    public SelectionKey f65769g;

    /* renamed from: h */
    public ByteChannel f65770h;

    /* renamed from: i */
    public volatile AbstractRunnableC21157d.C21158a f65771i;

    /* renamed from: k */
    private final AbstractC21178i f65772k;

    /* renamed from: l */
    private volatile boolean f65773l;

    /* renamed from: m */
    private WebSocket.READYSTATE f65774m;

    /* renamed from: n */
    private List<Draft> f65775n;

    /* renamed from: o */
    private Draft f65776o;

    /* renamed from: p */
    private WebSocket.Role f65777p;

    /* renamed from: q */
    private ByteBuffer f65778q;

    /* renamed from: r */
    private AbstractC21140a f65779r;

    /* renamed from: s */
    private String f65780s;

    /* renamed from: t */
    private Integer f65781t;

    /* renamed from: u */
    private Boolean f65782u;

    /* renamed from: v */
    private String f65783v;

    /* renamed from: w */
    private long f65784w;

    /* renamed from: x */
    private final Object f65785x;

    /* renamed from: y */
    private C21173g f65786y;

    /* renamed from: z */
    private Object f65787z;

    /* renamed from: j */
    static final /* synthetic */ boolean f65766j = !C21177h.class.desiredAssertionStatus();

    /* renamed from: c */
    public static int f65764c = 16384;

    /* renamed from: d */
    public static boolean f65765d = false;

    public C21177h(AbstractC21178i iVar, List<Draft> list) {
        this(iVar, (Draft) null);
        this.f65777p = WebSocket.Role.SERVER;
        if (list == null || list.isEmpty()) {
            this.f65775n = new ArrayList();
            this.f65775n.add(new C21152a());
            return;
        }
        this.f65775n = list;
    }

    public C21177h(AbstractC21178i iVar, Draft draft) {
        this.f65773l = false;
        this.f65774m = WebSocket.READYSTATE.NOT_YET_CONNECTED;
        this.f65776o = null;
        this.f65778q = ByteBuffer.allocate(0);
        this.f65779r = null;
        this.f65780s = null;
        this.f65781t = null;
        this.f65782u = null;
        this.f65783v = null;
        this.f65784w = System.currentTimeMillis();
        this.f65785x = new Object();
        if (iVar == null || (draft == null && this.f65777p == WebSocket.Role.SERVER)) {
            throw new IllegalArgumentException("parameters must not be null");
        }
        this.f65767e = new LinkedBlockingQueue();
        this.f65768f = new LinkedBlockingQueue();
        this.f65772k = iVar;
        this.f65777p = WebSocket.Role.CLIENT;
        if (draft != null) {
            this.f65776o = draft.mo2710c();
        }
    }

    @Deprecated
    public C21177h(AbstractC21178i iVar, Draft draft, Socket socket) {
        this(iVar, draft);
    }

    @Deprecated
    public C21177h(AbstractC21178i iVar, List<Draft> list, Socket socket) {
        this(iVar, list);
    }

    /* renamed from: a */
    public void m2599a(ByteBuffer byteBuffer) {
        if (f65766j || byteBuffer.hasRemaining()) {
            if (f65765d) {
                PrintStream printStream = System.out;
                StringBuilder sb = new StringBuilder();
                sb.append("process(");
                sb.append(byteBuffer.remaining());
                sb.append("): {");
                sb.append(byteBuffer.remaining() > 1000 ? "too big to display" : new String(byteBuffer.array(), byteBuffer.position(), byteBuffer.remaining()));
                sb.append('}');
                printStream.println(sb.toString());
            }
            if (getReadyState() != WebSocket.READYSTATE.NOT_YET_CONNECTED) {
                if (getReadyState() == WebSocket.READYSTATE.OPEN) {
                    m2586c(byteBuffer);
                }
            } else if (m2590b(byteBuffer) && !isClosing() && !isClosed()) {
                if (!f65766j && this.f65778q.hasRemaining() == byteBuffer.hasRemaining() && byteBuffer.hasRemaining()) {
                    throw new AssertionError();
                } else if (byteBuffer.hasRemaining()) {
                    m2586c(byteBuffer);
                } else if (this.f65778q.hasRemaining()) {
                    m2586c(this.f65778q);
                }
            }
            if (!f65766j && !isClosing() && !isFlushAndClose() && byteBuffer.hasRemaining()) {
                throw new AssertionError();
            }
            return;
        }
        throw new AssertionError();
    }

    /* renamed from: b */
    private boolean m2590b(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2;
        AbstractC21145f d;
        if (this.f65778q.capacity() == 0) {
            byteBuffer2 = byteBuffer;
        } else {
            if (this.f65778q.remaining() < byteBuffer.remaining()) {
                ByteBuffer allocate = ByteBuffer.allocate(this.f65778q.capacity() + byteBuffer.remaining());
                this.f65778q.flip();
                allocate.put(this.f65778q);
                this.f65778q = allocate;
            }
            this.f65778q.put(byteBuffer);
            this.f65778q.flip();
            byteBuffer2 = this.f65778q;
        }
        byteBuffer2.mark();
        try {
            try {
            } catch (InvalidHandshakeException e) {
                m2593a(e);
            }
        } catch (IncompleteHandshakeException e2) {
            if (this.f65778q.capacity() == 0) {
                byteBuffer2.reset();
                int preferedSize = e2.getPreferedSize();
                if (preferedSize == 0) {
                    preferedSize = byteBuffer2.capacity() + 16;
                } else if (!f65766j && e2.getPreferedSize() < byteBuffer2.remaining()) {
                    throw new AssertionError();
                }
                this.f65778q = ByteBuffer.allocate(preferedSize);
                this.f65778q.put(byteBuffer);
            } else {
                ByteBuffer byteBuffer3 = this.f65778q;
                byteBuffer3.position(byteBuffer3.limit());
                ByteBuffer byteBuffer4 = this.f65778q;
                byteBuffer4.limit(byteBuffer4.capacity());
            }
        }
        if (this.f65777p != WebSocket.Role.SERVER) {
            if (this.f65777p == WebSocket.Role.CLIENT) {
                this.f65776o.m2735a(this.f65777p);
                AbstractC21145f d2 = this.f65776o.m2727d(byteBuffer2);
                if (!(d2 instanceof AbstractC21147h)) {
                    m2587c(1002, "wrong http function", false);
                    return false;
                }
                AbstractC21147h hVar = (AbstractC21147h) d2;
                if (this.f65776o.mo2718a(this.f65779r, hVar) == Draft.HandshakeState.MATCHED) {
                    try {
                        this.f65772k.onWebsocketHandshakeReceivedAsClient(this, this.f65779r, hVar);
                        m2594a(hVar);
                        return true;
                    } catch (RuntimeException e3) {
                        this.f65772k.onWebsocketError(this, e3);
                        m2587c(-1, e3.getMessage(), false);
                        return false;
                    } catch (InvalidDataException e4) {
                        m2587c(e4.getCloseCode(), e4.getMessage(), false);
                        return false;
                    }
                } else {
                    close(1002, "draft " + this.f65776o + " refuses handshake");
                }
            }
            return false;
        } else if (this.f65776o == null) {
            for (Draft draft : this.f65775n) {
                Draft c = draft.mo2710c();
                try {
                    c.m2735a(this.f65777p);
                    byteBuffer2.reset();
                    d = c.m2727d(byteBuffer2);
                } catch (InvalidHandshakeException unused) {
                }
                if (!(d instanceof AbstractC21140a)) {
                    m2589b(new InvalidDataException(1002, "wrong http function"));
                    return false;
                }
                AbstractC21140a aVar = (AbstractC21140a) d;
                if (c.mo2719a(aVar) == Draft.HandshakeState.MATCHED) {
                    this.f65783v = aVar.mo2768a();
                    try {
                        m2597a(c.m2733a(c.mo2717a(aVar, this.f65772k.onWebsocketHandshakeReceivedAsServer(this, c, aVar)), this.f65777p));
                        this.f65776o = c;
                        m2594a(aVar);
                        return true;
                    } catch (RuntimeException e5) {
                        this.f65772k.onWebsocketError(this, e5);
                        m2600a(e5);
                        return false;
                    } catch (InvalidDataException e6) {
                        m2589b(e6);
                        return false;
                    }
                }
            }
            if (this.f65776o == null) {
                m2589b(new InvalidDataException(1002, "no draft matches"));
            }
            return false;
        } else {
            AbstractC21145f d3 = this.f65776o.m2727d(byteBuffer2);
            if (!(d3 instanceof AbstractC21140a)) {
                m2587c(1002, "wrong http function", false);
                return false;
            }
            AbstractC21140a aVar2 = (AbstractC21140a) d3;
            if (this.f65776o.mo2719a(aVar2) == Draft.HandshakeState.MATCHED) {
                m2594a(aVar2);
                return true;
            }
            close(1002, "the handshake did finaly not match");
            return false;
        }
    }

    /* renamed from: c */
    private void m2586c(ByteBuffer byteBuffer) {
        try {
            for (Framedata framedata : this.f65776o.mo2709c(byteBuffer)) {
                if (f65765d) {
                    PrintStream printStream = System.out;
                    printStream.println("matched frame: " + framedata);
                }
                this.f65776o.mo2713a(this, framedata);
            }
        } catch (InvalidDataException e) {
            this.f65772k.onWebsocketError(this, e);
            m2593a(e);
        }
    }

    /* renamed from: b */
    private void m2589b(InvalidDataException invalidDataException) {
        m2584d(m2603a(404));
        m2587c(invalidDataException.getCloseCode(), invalidDataException.getMessage(), false);
    }

    /* renamed from: a */
    private void m2600a(RuntimeException runtimeException) {
        m2584d(m2603a(500));
        m2587c(-1, runtimeException.getMessage(), false);
    }

    /* renamed from: a */
    private ByteBuffer m2603a(int i) {
        String str = i != 404 ? C16614d.f52218h : "404 WebSocket Upgrade Failure";
        return ByteBuffer.wrap(C21165c.m2630b("HTTP/1.1 " + str + "\r\nContent-Type: text/html\nServer: TooTallNate Java-WebSocket\r\nContent-Length: " + (str.length() + 48) + "\r\n\r\n<html><head></head><body><h1>" + str + "</h1></body></html>"));
    }

    /* renamed from: a */
    public synchronized void m2602a(int i, String str, boolean z) {
        if (getReadyState() != WebSocket.READYSTATE.CLOSING && this.f65774m != WebSocket.READYSTATE.CLOSED) {
            if (getReadyState() == WebSocket.READYSTATE.OPEN) {
                if (i == 1006) {
                    if (!f65766j && z) {
                        throw new AssertionError();
                    }
                    m2596a(WebSocket.READYSTATE.CLOSING);
                    m2587c(i, str, false);
                    return;
                }
                if (this.f65776o.mo2712b() != Draft.CloseHandshakeType.NONE) {
                    if (!z) {
                        try {
                            try {
                                this.f65772k.onWebsocketCloseInitiated(this, i, str);
                            } catch (RuntimeException e) {
                                this.f65772k.onWebsocketError(this, e);
                            }
                        } catch (InvalidDataException e2) {
                            this.f65772k.onWebsocketError(this, e2);
                            m2587c(1006, "generated frame is invalid", false);
                        }
                    }
                    if (isOpen()) {
                        C21167b bVar = new C21167b();
                        bVar.m2625a(str);
                        bVar.m2626a(i);
                        bVar.mo2607c();
                        sendFrame(bVar);
                    }
                }
                m2587c(i, str, z);
            } else if (i == -3) {
                if (!f65766j && !z) {
                    throw new AssertionError();
                }
                m2587c(-3, str, true);
            } else if (i == 1002) {
                m2587c(i, str, z);
            } else {
                m2587c(-1, str, false);
            }
            m2596a(WebSocket.READYSTATE.CLOSING);
            this.f65778q = null;
        }
    }

    @Override // org.java_websocket.WebSocket
    public void close(int i, String str) {
        m2602a(i, str, false);
    }

    /* renamed from: b */
    public synchronized void m2591b(int i, String str, boolean z) {
        if (getReadyState() != WebSocket.READYSTATE.CLOSED) {
            if (getReadyState() == WebSocket.READYSTATE.OPEN && i == 1006) {
                m2596a(WebSocket.READYSTATE.CLOSING);
            }
            if (this.f65769g != null) {
                this.f65769g.cancel();
            }
            if (this.f65770h != null) {
                try {
                    this.f65770h.close();
                } catch (IOException e) {
                    if (!e.getMessage().equals("Broken pipe")) {
                        this.f65772k.onWebsocketError(this, e);
                    } else if (f65765d) {
                        System.out.println("Caught IOException: Broken pipe during closeConnection()");
                    }
                }
            }
            try {
                this.f65772k.onWebsocketClose(this, i, str, z);
            } catch (RuntimeException e2) {
                this.f65772k.onWebsocketError(this, e2);
            }
            if (this.f65776o != null) {
                this.f65776o.mo2726a();
            }
            this.f65779r = null;
            m2596a(WebSocket.READYSTATE.CLOSED);
        }
    }

    /* renamed from: a */
    protected void m2601a(int i, boolean z) {
        m2591b(i, "", z);
    }

    /* renamed from: a */
    public void m2604a() {
        if (this.f65782u != null) {
            m2591b(this.f65781t.intValue(), this.f65780s, this.f65782u.booleanValue());
            return;
        }
        throw new IllegalStateException("this method must be used in conjuction with flushAndClose");
    }

    @Override // org.java_websocket.WebSocket
    public void closeConnection(int i, String str) {
        m2591b(i, str, false);
    }

    /* renamed from: c */
    public synchronized void m2587c(int i, String str, boolean z) {
        if (!this.f65773l) {
            this.f65781t = Integer.valueOf(i);
            this.f65780s = str;
            this.f65782u = Boolean.valueOf(z);
            this.f65773l = true;
            this.f65772k.onWriteDemand(this);
            try {
                this.f65772k.onWebsocketClosing(this, i, str, z);
            } catch (RuntimeException e) {
                this.f65772k.onWebsocketError(this, e);
            }
            if (this.f65776o != null) {
                this.f65776o.mo2726a();
            }
            this.f65779r = null;
        }
    }

    /* renamed from: b */
    public void m2592b() {
        if (getReadyState() == WebSocket.READYSTATE.NOT_YET_CONNECTED) {
            m2601a(-1, true);
        } else if (this.f65773l) {
            m2591b(this.f65781t.intValue(), this.f65780s, this.f65782u.booleanValue());
        } else if (this.f65776o.mo2712b() == Draft.CloseHandshakeType.NONE) {
            m2601a(1000, true);
        } else if (this.f65776o.mo2712b() != Draft.CloseHandshakeType.ONEWAY) {
            m2601a(1006, true);
        } else if (this.f65777p == WebSocket.Role.SERVER) {
            m2601a(1006, true);
        } else {
            m2601a(1000, true);
        }
    }

    @Override // org.java_websocket.WebSocket
    public void close(int i) {
        m2602a(i, "", false);
    }

    /* renamed from: a */
    public void m2593a(InvalidDataException invalidDataException) {
        m2602a(invalidDataException.getCloseCode(), invalidDataException.getMessage(), false);
    }

    @Override // org.java_websocket.WebSocket
    public void send(String str) throws WebsocketNotConnectedException {
        if (str != null) {
            m2598a(this.f65776o.mo2721a(str, this.f65777p == WebSocket.Role.CLIENT));
            return;
        }
        throw new IllegalArgumentException("Cannot send 'null' data to a WebSocketImpl.");
    }

    @Override // org.java_websocket.WebSocket
    public void send(ByteBuffer byteBuffer) throws IllegalArgumentException, WebsocketNotConnectedException {
        if (byteBuffer != null) {
            m2598a(this.f65776o.mo2720a(byteBuffer, this.f65777p == WebSocket.Role.CLIENT));
            return;
        }
        throw new IllegalArgumentException("Cannot send 'null' data to a WebSocketImpl.");
    }

    @Override // org.java_websocket.WebSocket
    public void send(byte[] bArr) throws IllegalArgumentException, WebsocketNotConnectedException {
        send(ByteBuffer.wrap(bArr));
    }

    /* renamed from: a */
    private void m2598a(Collection<Framedata> collection) {
        if (!isOpen()) {
            throw new WebsocketNotConnectedException();
        } else if (collection != null) {
            ArrayList arrayList = new ArrayList();
            for (Framedata framedata : collection) {
                if (f65765d) {
                    PrintStream printStream = System.out;
                    printStream.println("send frame: " + framedata);
                }
                arrayList.add(this.f65776o.mo2714a(framedata));
            }
            m2597a((List<ByteBuffer>) arrayList);
        } else {
            throw new IllegalArgumentException();
        }
    }

    @Override // org.java_websocket.WebSocket
    public void sendFragmentedFrame(Framedata.Opcode opcode, ByteBuffer byteBuffer, boolean z) {
        m2598a(this.f65776o.m2731a(opcode, byteBuffer, z));
    }

    @Override // org.java_websocket.WebSocket
    public void sendFrame(Collection<Framedata> collection) {
        m2598a(collection);
    }

    @Override // org.java_websocket.WebSocket
    public void sendFrame(Framedata framedata) {
        m2598a((Collection<Framedata>) Collections.singletonList(framedata));
    }

    @Override // org.java_websocket.WebSocket
    public void sendPing() throws NotYetConnectedException {
        if (this.f65786y == null) {
            this.f65786y = new C21173g();
        }
        sendFrame(this.f65786y);
    }

    @Override // org.java_websocket.WebSocket
    public boolean hasBufferedData() {
        return !this.f65767e.isEmpty();
    }

    /* renamed from: a */
    public void m2595a(AbstractC21141b bVar) throws InvalidHandshakeException {
        this.f65779r = this.f65776o.mo2716a(bVar);
        this.f65783v = bVar.mo2768a();
        if (f65766j || this.f65783v != null) {
            try {
                this.f65772k.onWebsocketHandshakeSentAsClient(this, this.f65779r);
                m2597a(this.f65776o.m2733a(this.f65779r, this.f65777p));
            } catch (RuntimeException e) {
                this.f65772k.onWebsocketError(this, e);
                throw new InvalidHandshakeException("rejected because of" + e);
            } catch (InvalidDataException unused) {
                throw new InvalidHandshakeException("Handshake data rejected by client.");
            }
        } else {
            throw new AssertionError();
        }
    }

    /* renamed from: d */
    private void m2584d(ByteBuffer byteBuffer) {
        if (f65765d) {
            PrintStream printStream = System.out;
            StringBuilder sb = new StringBuilder();
            sb.append("write(");
            sb.append(byteBuffer.remaining());
            sb.append("): {");
            sb.append(byteBuffer.remaining() > 1000 ? "too big to display" : new String(byteBuffer.array()));
            sb.append('}');
            printStream.println(sb.toString());
        }
        this.f65767e.add(byteBuffer);
        this.f65772k.onWriteDemand(this);
    }

    /* renamed from: a */
    private void m2597a(List<ByteBuffer> list) {
        synchronized (this.f65785x) {
            for (ByteBuffer byteBuffer : list) {
                m2584d(byteBuffer);
            }
        }
    }

    /* renamed from: a */
    private void m2594a(AbstractC21145f fVar) {
        if (f65765d) {
            PrintStream printStream = System.out;
            printStream.println("open using draft: " + this.f65776o);
        }
        m2596a(WebSocket.READYSTATE.OPEN);
        try {
            this.f65772k.onWebsocketOpen(this, fVar);
        } catch (RuntimeException e) {
            this.f65772k.onWebsocketError(this, e);
        }
    }

    @Override // org.java_websocket.WebSocket
    @Deprecated
    public boolean isConnecting() {
        if (f65766j || !this.f65773l || getReadyState() == WebSocket.READYSTATE.CONNECTING) {
            return getReadyState() == WebSocket.READYSTATE.CONNECTING;
        }
        throw new AssertionError();
    }

    @Override // org.java_websocket.WebSocket
    public boolean isOpen() {
        return getReadyState() == WebSocket.READYSTATE.OPEN;
    }

    @Override // org.java_websocket.WebSocket
    public boolean isClosing() {
        return getReadyState() == WebSocket.READYSTATE.CLOSING;
    }

    @Override // org.java_websocket.WebSocket
    public boolean isFlushAndClose() {
        return this.f65773l;
    }

    @Override // org.java_websocket.WebSocket
    public boolean isClosed() {
        return getReadyState() == WebSocket.READYSTATE.CLOSED;
    }

    @Override // org.java_websocket.WebSocket
    public WebSocket.READYSTATE getReadyState() {
        return this.f65774m;
    }

    /* renamed from: a */
    private void m2596a(WebSocket.READYSTATE readystate) {
        this.f65774m = readystate;
    }

    public int hashCode() {
        return super.hashCode();
    }

    public String toString() {
        return super.toString();
    }

    @Override // org.java_websocket.WebSocket
    public InetSocketAddress getRemoteSocketAddress() {
        return this.f65772k.getRemoteSocketAddress(this);
    }

    @Override // org.java_websocket.WebSocket
    public InetSocketAddress getLocalSocketAddress() {
        return this.f65772k.getLocalSocketAddress(this);
    }

    @Override // org.java_websocket.WebSocket
    public Draft getDraft() {
        return this.f65776o;
    }

    @Override // org.java_websocket.WebSocket
    public void close() {
        close(1000);
    }

    @Override // org.java_websocket.WebSocket
    public String getResourceDescriptor() {
        return this.f65783v;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public long m2588c() {
        return this.f65784w;
    }

    /* renamed from: d */
    public void m2585d() {
        this.f65784w = System.currentTimeMillis();
    }

    /* renamed from: e */
    public AbstractC21178i m2583e() {
        return this.f65772k;
    }

    @Override // org.java_websocket.WebSocket
    public <T> T getAttachment() {
        return (T) this.f65787z;
    }

    @Override // org.java_websocket.WebSocket
    public <T> void setAttachment(T t) {
        this.f65787z = t;
    }
}
