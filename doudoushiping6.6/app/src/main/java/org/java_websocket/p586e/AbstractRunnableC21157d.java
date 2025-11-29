package org.java_websocket.p586e;

import java.io.IOException;
import java.io.PrintStream;
import java.lang.Thread;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.nio.channels.CancelledKeyException;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.java_websocket.AbstractC21128a;
import org.java_websocket.AbstractC21176g;
import org.java_websocket.AbstractC21179j;
import org.java_websocket.C21177h;
import org.java_websocket.WebSocket;
import org.java_websocket.drafts.Draft;
import org.java_websocket.exceptions.InvalidDataException;
import org.java_websocket.exceptions.WebsocketNotConnectedException;
import org.java_websocket.framing.Framedata;
import org.java_websocket.p584c.AbstractC21140a;
import org.java_websocket.p584c.AbstractC21145f;
import org.java_websocket.p584c.AbstractC21148i;

/* renamed from: org.java_websocket.e.d */
/* loaded from: classes.dex */
public abstract class AbstractRunnableC21157d extends AbstractC21128a implements Runnable {

    /* renamed from: b */
    protected List<C21158a> f65675b;

    /* renamed from: d */
    private final Collection<WebSocket> f65676d;

    /* renamed from: e */
    private final InetSocketAddress f65677e;

    /* renamed from: f */
    private ServerSocketChannel f65678f;

    /* renamed from: g */
    private Selector f65679g;

    /* renamed from: h */
    private List<Draft> f65680h;

    /* renamed from: i */
    private Thread f65681i;

    /* renamed from: j */
    private final AtomicBoolean f65682j;

    /* renamed from: k */
    private List<C21177h> f65683k;

    /* renamed from: l */
    private BlockingQueue<ByteBuffer> f65684l;

    /* renamed from: m */
    private int f65685m;

    /* renamed from: n */
    private final AtomicInteger f65686n;

    /* renamed from: o */
    private AbstractC21179j f65687o;

    /* renamed from: c */
    static final /* synthetic */ boolean f65674c = !AbstractRunnableC21157d.class.desiredAssertionStatus();

    /* renamed from: a */
    public static int f65673a = Runtime.getRuntime().availableProcessors();

    /* renamed from: a */
    public void m2688a(WebSocket webSocket, int i, String str) {
    }

    /* renamed from: a */
    public void m2687a(WebSocket webSocket, int i, String str, boolean z) {
    }

    /* renamed from: a */
    public abstract void m2686a(WebSocket webSocket, Exception exc);

    /* renamed from: a */
    public abstract void m2685a(WebSocket webSocket, String str);

    /* renamed from: a */
    public void m2684a(WebSocket webSocket, ByteBuffer byteBuffer) {
    }

    /* renamed from: a */
    public abstract void m2683a(WebSocket webSocket, AbstractC21140a aVar);

    @Deprecated
    /* renamed from: a */
    public void m2682a(WebSocket webSocket, Framedata framedata) {
    }

    /* renamed from: a */
    protected boolean m2691a(SelectionKey selectionKey) {
        return true;
    }

    /* renamed from: b */
    protected void m2673b(WebSocket webSocket) throws InterruptedException {
    }

    /* renamed from: b */
    public abstract void m2672b(WebSocket webSocket, int i, String str, boolean z);

    /* renamed from: i */
    public abstract void m2661i();

    public AbstractRunnableC21157d() {
        this(new InetSocketAddress(80), f65673a, null);
    }

    public AbstractRunnableC21157d(InetSocketAddress inetSocketAddress) {
        this(inetSocketAddress, f65673a, null);
    }

    public AbstractRunnableC21157d(InetSocketAddress inetSocketAddress, int i) {
        this(inetSocketAddress, i, null);
    }

    public AbstractRunnableC21157d(InetSocketAddress inetSocketAddress, List<Draft> list) {
        this(inetSocketAddress, f65673a, list);
    }

    public AbstractRunnableC21157d(InetSocketAddress inetSocketAddress, int i, List<Draft> list) {
        this(inetSocketAddress, i, list, new HashSet());
    }

    public AbstractRunnableC21157d(InetSocketAddress inetSocketAddress, int i, List<Draft> list, Collection<WebSocket> collection) {
        this.f65682j = new AtomicBoolean(false);
        this.f65685m = 0;
        this.f65686n = new AtomicInteger(0);
        this.f65687o = new C21156c();
        if (inetSocketAddress == null || i < 1 || collection == null) {
            throw new IllegalArgumentException("address and connectionscontainer must not be null and you need at least 1 decoder");
        }
        if (list == null) {
            this.f65680h = Collections.emptyList();
        } else {
            this.f65680h = list;
        }
        this.f65677e = inetSocketAddress;
        this.f65676d = collection;
        setTcpNoDelay(false);
        setReuseAddr(false);
        this.f65683k = new LinkedList();
        this.f65675b = new ArrayList(i);
        this.f65684l = new LinkedBlockingQueue();
        for (int i2 = 0; i2 < i; i2++) {
            C21158a aVar = new C21158a();
            this.f65675b.add(aVar);
            aVar.start();
        }
    }

    /* renamed from: a */
    public void m2697a() {
        if (this.f65681i == null) {
            new Thread(this).start();
            return;
        }
        throw new IllegalStateException(getClass().getName() + " can only be started once.");
    }

    /* renamed from: a */
    public void m2696a(int i) throws InterruptedException {
        ArrayList<WebSocket> arrayList;
        if (this.f65682j.compareAndSet(false, true)) {
            synchronized (this.f65676d) {
                arrayList = new ArrayList(this.f65676d);
            }
            for (WebSocket webSocket : arrayList) {
                webSocket.close(1001);
            }
            this.f65687o.mo2582a();
            synchronized (this) {
                if (!(this.f65681i == null || this.f65679g == null)) {
                    this.f65679g.wakeup();
                    this.f65681i.join(i);
                }
            }
        }
    }

    /* renamed from: b */
    public void m2675b() throws IOException, InterruptedException {
        m2696a(0);
    }

    @Deprecated
    /* renamed from: c */
    public Collection<WebSocket> m2670c() {
        return getConnections();
    }

    @Override // org.java_websocket.AbstractC21128a
    public Collection<WebSocket> getConnections() {
        return Collections.unmodifiableCollection(new ArrayList(this.f65676d));
    }

    /* renamed from: d */
    public InetSocketAddress m2668d() {
        return this.f65677e;
    }

    /* renamed from: e */
    public int m2666e() {
        ServerSocketChannel serverSocketChannel;
        int port = m2668d().getPort();
        return (port != 0 || (serverSocketChannel = this.f65678f) == null) ? port : serverSocketChannel.socket().getLocalPort();
    }

    /* renamed from: f */
    public List<Draft> m2664f() {
        return Collections.unmodifiableList(this.f65680h);
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x0222 A[Catch: all -> 0x028e, RuntimeException -> 0x0290, TRY_ENTER, TryCatch #4 {RuntimeException -> 0x0290, blocks: (B:13:0x0072, B:16:0x007c, B:19:0x0085, B:21:0x008e, B:23:0x0096, B:24:0x0098, B:26:0x00a4, B:28:0x00aa, B:29:0x00b0, B:32:0x00b7, B:34:0x00be, B:36:0x00c4, B:37:0x00c8, B:40:0x00d1, B:41:0x00f2, B:43:0x0104, B:45:0x0108, B:46:0x010d, B:49:0x0115, B:51:0x011b, B:52:0x0121, B:55:0x012b, B:56:0x012e, B:57:0x0137, B:59:0x013f, B:61:0x0145, B:63:0x0156, B:65:0x0160, B:66:0x0166, B:67:0x016a, B:69:0x016f, B:70:0x0172, B:72:0x0174, B:74:0x017a, B:75:0x0180, B:77:0x0188, B:79:0x018e, B:87:0x01a3, B:89:0x01ab, B:90:0x01b3, B:91:0x01bb, B:93:0x01c1, B:94:0x01c6, B:96:0x01cc, B:97:0x01d5, B:100:0x01db, B:101:0x01de, B:126:0x0222, B:127:0x0225), top: B:211:0x0072, outer: #7 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 805
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.java_websocket.p586e.AbstractRunnableC21157d.run():void");
    }

    /* renamed from: a */
    protected void m2689a(WebSocket webSocket) throws InterruptedException {
        if (this.f65686n.get() < (this.f65675b.size() * 2) + 1) {
            this.f65686n.incrementAndGet();
            this.f65684l.put(m2663g());
        }
    }

    /* renamed from: g */
    public ByteBuffer m2663g() {
        return ByteBuffer.allocate(C21177h.f65764c);
    }

    /* renamed from: a */
    protected void m2679a(C21177h hVar) throws InterruptedException {
        if (hVar.f65771i == null) {
            List<C21158a> list = this.f65675b;
            hVar.f65771i = list.get(this.f65685m % list.size());
            this.f65685m++;
        }
        hVar.f65771i.m2659a(hVar);
    }

    /* renamed from: j */
    private ByteBuffer m2660j() throws InterruptedException {
        return this.f65684l.take();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m2674b(ByteBuffer byteBuffer) throws InterruptedException {
        if (this.f65684l.size() <= this.f65686n.intValue()) {
            this.f65684l.put(byteBuffer);
        }
    }

    /* renamed from: a */
    private void m2690a(SelectionKey selectionKey, WebSocket webSocket, IOException iOException) {
        SelectableChannel channel;
        if (webSocket != null) {
            webSocket.closeConnection(1006, iOException.getMessage());
        } else if (selectionKey != null && (channel = selectionKey.channel()) != null && channel.isOpen()) {
            try {
                channel.close();
            } catch (IOException unused) {
            }
            if (C21177h.f65765d) {
                PrintStream printStream = System.out;
                printStream.println("Connection closed because of " + iOException);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m2671b(WebSocket webSocket, Exception exc) {
        m2686a(webSocket, exc);
        List<C21158a> list = this.f65675b;
        if (list != null) {
            for (C21158a aVar : list) {
                aVar.interrupt();
            }
        }
        Thread thread = this.f65681i;
        if (thread != null) {
            thread.interrupt();
        }
        try {
            m2675b();
        } catch (IOException e) {
            m2686a((WebSocket) null, e);
        } catch (InterruptedException e2) {
            Thread.currentThread().interrupt();
            m2686a((WebSocket) null, e2);
        }
    }

    @Override // org.java_websocket.AbstractC21178i
    public final void onWebsocketMessage(WebSocket webSocket, String str) {
        m2685a(webSocket, str);
    }

    @Override // org.java_websocket.AbstractC21160f, org.java_websocket.AbstractC21178i
    @Deprecated
    public void onWebsocketMessageFragment(WebSocket webSocket, Framedata framedata) {
        m2682a(webSocket, framedata);
    }

    @Override // org.java_websocket.AbstractC21178i
    public final void onWebsocketMessage(WebSocket webSocket, ByteBuffer byteBuffer) {
        m2684a(webSocket, byteBuffer);
    }

    @Override // org.java_websocket.AbstractC21178i
    public final void onWebsocketOpen(WebSocket webSocket, AbstractC21145f fVar) {
        if (m2667d(webSocket)) {
            m2683a(webSocket, (AbstractC21140a) fVar);
        }
    }

    @Override // org.java_websocket.AbstractC21178i
    public final void onWebsocketClose(WebSocket webSocket, int i, String str, boolean z) {
        this.f65679g.wakeup();
        try {
            if (m2669c(webSocket)) {
                m2672b(webSocket, i, str, z);
            }
            try {
                m2673b(webSocket);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } catch (Throwable th) {
            try {
                m2673b(webSocket);
            } catch (InterruptedException unused2) {
                Thread.currentThread().interrupt();
            }
            throw th;
        }
    }

    /* renamed from: c */
    protected boolean m2669c(WebSocket webSocket) {
        boolean z;
        synchronized (this.f65676d) {
            if (this.f65676d.contains(webSocket)) {
                z = this.f65676d.remove(webSocket);
            } else {
                if (C21177h.f65765d) {
                    PrintStream printStream = System.out;
                    printStream.println("Removing connection which is not in the connections collection! Possible no handshake recieved! " + webSocket);
                }
                z = false;
            }
        }
        if (this.f65682j.get() && this.f65676d.size() == 0) {
            this.f65681i.interrupt();
        }
        return z;
    }

    @Override // org.java_websocket.AbstractC21160f, org.java_websocket.AbstractC21178i
    public AbstractC21148i onWebsocketHandshakeReceivedAsServer(WebSocket webSocket, Draft draft, AbstractC21140a aVar) throws InvalidDataException {
        return super.onWebsocketHandshakeReceivedAsServer(webSocket, draft, aVar);
    }

    /* renamed from: d */
    protected boolean m2667d(WebSocket webSocket) {
        boolean add;
        if (!this.f65682j.get()) {
            synchronized (this.f65676d) {
                add = this.f65676d.add(webSocket);
                if (!f65674c && !add) {
                    throw new AssertionError();
                }
            }
            return add;
        }
        webSocket.close(1001);
        return true;
    }

    @Override // org.java_websocket.AbstractC21178i
    public final void onWebsocketError(WebSocket webSocket, Exception exc) {
        m2686a(webSocket, exc);
    }

    @Override // org.java_websocket.AbstractC21178i
    public final void onWriteDemand(WebSocket webSocket) {
        C21177h hVar = (C21177h) webSocket;
        try {
            hVar.f65769g.interestOps(5);
        } catch (CancelledKeyException unused) {
            hVar.f65767e.clear();
        }
        this.f65679g.wakeup();
    }

    @Override // org.java_websocket.AbstractC21178i
    public void onWebsocketCloseInitiated(WebSocket webSocket, int i, String str) {
        m2688a(webSocket, i, str);
    }

    @Override // org.java_websocket.AbstractC21178i
    public void onWebsocketClosing(WebSocket webSocket, int i, String str, boolean z) {
        m2687a(webSocket, i, str, z);
    }

    /* renamed from: a */
    public final void m2678a(AbstractC21179j jVar) {
        this.f65687o = jVar;
    }

    /* renamed from: h */
    public final AbstractC21176g m2662h() {
        return this.f65687o;
    }

    /* renamed from: e */
    private Socket m2665e(WebSocket webSocket) {
        return ((SocketChannel) ((C21177h) webSocket).f65769g.channel()).socket();
    }

    @Override // org.java_websocket.AbstractC21178i
    public InetSocketAddress getLocalSocketAddress(WebSocket webSocket) {
        return (InetSocketAddress) m2665e(webSocket).getLocalSocketAddress();
    }

    @Override // org.java_websocket.AbstractC21178i
    public InetSocketAddress getRemoteSocketAddress(WebSocket webSocket) {
        return (InetSocketAddress) m2665e(webSocket).getRemoteSocketAddress();
    }

    /* renamed from: a */
    public void m2695a(String str) {
        m2694a(str, this.f65676d);
    }

    /* renamed from: a */
    public void m2677a(byte[] bArr) {
        m2676a(bArr, this.f65676d);
    }

    /* renamed from: a */
    public void m2693a(ByteBuffer byteBuffer) {
        m2692a(byteBuffer, this.f65676d);
    }

    /* renamed from: a */
    public void m2676a(byte[] bArr, Collection<WebSocket> collection) {
        if (bArr == null || collection == null) {
            throw new IllegalArgumentException();
        }
        m2692a(ByteBuffer.wrap(bArr), collection);
    }

    /* renamed from: a */
    public void m2692a(ByteBuffer byteBuffer, Collection<WebSocket> collection) {
        if (byteBuffer == null || collection == null) {
            throw new IllegalArgumentException();
        }
        HashMap hashMap = new HashMap();
        synchronized (collection) {
            for (WebSocket webSocket : collection) {
                if (webSocket != null) {
                    Draft draft = webSocket.getDraft();
                    if (!hashMap.containsKey(draft)) {
                        hashMap.put(draft, draft.mo2720a(byteBuffer, false));
                    }
                    try {
                        webSocket.sendFrame((Collection) hashMap.get(draft));
                    } catch (WebsocketNotConnectedException unused) {
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m2694a(String str, Collection<WebSocket> collection) {
        if (str == null || collection == null) {
            throw new IllegalArgumentException();
        }
        HashMap hashMap = new HashMap();
        synchronized (collection) {
            for (WebSocket webSocket : collection) {
                if (webSocket != null) {
                    Draft draft = webSocket.getDraft();
                    if (!hashMap.containsKey(draft)) {
                        hashMap.put(draft, draft.mo2721a(str, false));
                    }
                    try {
                        webSocket.sendFrame((Collection) hashMap.get(draft));
                    } catch (WebsocketNotConnectedException unused) {
                    }
                }
            }
        }
    }

    /* renamed from: org.java_websocket.e.d$a */
    /* loaded from: classes.dex */
    public class C21158a extends Thread {

        /* renamed from: a */
        static final /* synthetic */ boolean f65688a = !AbstractRunnableC21157d.class.desiredAssertionStatus();

        /* renamed from: c */
        private BlockingQueue<C21177h> f65690c = new LinkedBlockingQueue();

        public C21158a() {
            setName("WebSocketWorker-" + getId());
            setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: org.java_websocket.e.d.a.1
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public void uncaughtException(Thread thread, Throwable th) {
                    PrintStream printStream = System.err;
                    printStream.print("Uncaught exception in thread \"" + thread.getName() + "\":");
                    th.printStackTrace(System.err);
                }
            });
        }

        /* renamed from: a */
        public void m2659a(C21177h hVar) throws InterruptedException {
            this.f65690c.put(hVar);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            C21177h hVar;
            RuntimeException e;
            AbstractRunnableC21157d dVar;
            C21177h hVar2 = null;
            while (true) {
                try {
                    try {
                        hVar = this.f65690c.take();
                        try {
                            ByteBuffer poll = hVar.f65768f.poll();
                            if (!f65688a && poll == null) {
                                break;
                            }
                            try {
                                try {
                                    hVar.m2599a(poll);
                                    dVar = AbstractRunnableC21157d.this;
                                } catch (Exception e2) {
                                    PrintStream printStream = System.err;
                                    printStream.println("Error while reading from remote connection: " + e2);
                                    e2.printStackTrace();
                                    dVar = AbstractRunnableC21157d.this;
                                }
                                dVar.m2674b(poll);
                                hVar2 = hVar;
                            } catch (Throwable th) {
                                AbstractRunnableC21157d.this.m2674b(poll);
                                throw th;
                            }
                        } catch (RuntimeException e3) {
                            e = e3;
                            AbstractRunnableC21157d.this.m2671b(hVar, e);
                            return;
                        }
                    } catch (RuntimeException e4) {
                        e = e4;
                        hVar = hVar2;
                    }
                } catch (InterruptedException unused) {
                    return;
                }
            }
            throw new AssertionError();
        }
    }
}
