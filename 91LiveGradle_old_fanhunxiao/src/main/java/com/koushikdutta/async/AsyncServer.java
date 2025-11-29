package com.koushikdutta.async;

import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.channels.CancelledKeyException;
import java.nio.channels.ClosedSelectorException;
import java.nio.channels.SelectionKey;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.nio.channels.spi.SelectorProvider;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p007b.p012b.p013a.AbstractC0704k;
import p007b.p012b.p013a.C0597G;
import p007b.p012b.p013a.C0684d;
import p007b.p012b.p013a.C0698f;
import p007b.p012b.p013a.C0703j;
import p007b.p012b.p013a.RunnableC0700g;
import p007b.p012b.p013a.RunnableC0702i;
import p007b.p012b.p013a.p014a.AbstractC0605b;
import p007b.p012b.p013a.p014a.AbstractC0608d;
import p007b.p012b.p013a.p015b.AbstractC0612a;
import p007b.p012b.p013a.p015b.C0619h;
import p007b.p012b.p013a.p015b.C0620i;
import p007b.p012b.p013a.p021e.C0697e;

public class AsyncServer {

    /* renamed from: a */
    public static AsyncServer f1550a = new AsyncServer();

    /* renamed from: b */
    public static ExecutorService f1551b = m1946a("AsyncServer-worker-");

    /* renamed from: e */
    public static final ThreadLocal<AsyncServer> f1552e = new ThreadLocal<>();

    /* renamed from: g */
    public C0597G f1553g;

    /* renamed from: h */
    public String f1554h;

    /* renamed from: i */
    public boolean f1555i;

    /* renamed from: j */
    public int f1556j;

    /* renamed from: k */
    public PriorityQueue<RunnableC2137d> f1557k;

    /* renamed from: l */
    public Thread f1558l;

    /* access modifiers changed from: private */
    public static class AsyncSelectorException extends IOException {
        public AsyncSelectorException(Exception exc) {
            super(exc);
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: com.koushikdutta.async.AsyncServer$a */
    public class C2134a extends C0620i<C0684d> {

        /* renamed from: k */
        public SocketChannel f1559k;

        /* renamed from: l */
        public AbstractC0605b f1560l;

        @Override // p007b.p012b.p013a.p015b.C0619h
        /* renamed from: a */
        public void mo11283a() {
            super.mo11283a();
            try {
                if (this.f1559k != null) {
                    this.f1559k.close();
                }
            } catch (IOException unused) {
            }
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: com.koushikdutta.async.AsyncServer$b */
    public static class ThreadFactoryC2135b implements ThreadFactory {

        /* renamed from: a */
        public final ThreadGroup f1561a;

        /* renamed from: b */
        public final AtomicInteger f1562b = new AtomicInteger(1);

        /* renamed from: c */
        public final String f1563c;

        public ThreadFactoryC2135b(String str) {
            SecurityManager securityManager = System.getSecurityManager();
            this.f1561a = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
            this.f1563c = str;
        }

        public Thread newThread(Runnable runnable) {
            ThreadGroup threadGroup = this.f1561a;
            Thread thread = new Thread(threadGroup, runnable, this.f1563c + this.f1562b.getAndIncrement(), 0);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 5) {
                thread.setPriority(5);
            }
            return thread;
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: com.koushikdutta.async.AsyncServer$c */
    public static class C2136c<T> {

        /* renamed from: a */
        public T f1564a;

        public C2136c() {
        }

        public /* synthetic */ C2136c(RunnableC0700g gVar) {
            this();
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: com.koushikdutta.async.AsyncServer$d */
    public static class RunnableC2137d implements AbstractC0612a, Runnable {

        /* renamed from: a */
        public AsyncServer f1565a;

        /* renamed from: b */
        public Runnable f1566b;

        /* renamed from: c */
        public long f1567c;

        /* renamed from: d */
        public boolean f1568d;

        public RunnableC2137d(AsyncServer asyncServer, Runnable runnable, long j) {
            this.f1565a = asyncServer;
            this.f1566b = runnable;
            this.f1567c = j;
        }

        @Override // p007b.p012b.p013a.p015b.AbstractC0612a
        public boolean cancel() {
            boolean remove;
            synchronized (this.f1565a) {
                remove = this.f1565a.f1557k.remove(this);
                this.f1568d = remove;
            }
            return remove;
        }

        @Override // p007b.p012b.p013a.p015b.AbstractC0612a
        public boolean isCancelled() {
            return this.f1568d;
        }

        public void run() {
            this.f1566b.run();
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: com.koushikdutta.async.AsyncServer$e */
    public static class C2138e implements Comparator<RunnableC2137d> {

        /* renamed from: a */
        public static C2138e f1569a = new C2138e();

        /* renamed from: a */
        public int compare(RunnableC2137d dVar, RunnableC2137d dVar2) {
            int i = (dVar.f1567c > dVar2.f1567c ? 1 : (dVar.f1567c == dVar2.f1567c ? 0 : -1));
            if (i == 0) {
                return 0;
            }
            return i > 0 ? 1 : -1;
        }
    }

    static {
        AsyncServer.class.desiredAssertionStatus();
        try {
            if (Build.VERSION.SDK_INT <= 8) {
                System.setProperty("java.net.preferIPv4Stack", "true");
                System.setProperty("java.net.preferIPv6Addresses", "false");
            }
        } catch (Throwable unused) {
        }
        new C0703j();
        m1946a("AsyncServer-resolver-");
    }

    public AsyncServer() {
        this(null);
    }

    public AsyncServer(String str) {
        this.f1556j = 0;
        this.f1557k = new PriorityQueue<>(1, C2138e.f1569a);
        this.f1554h = str == null ? "AsyncServer" : str;
    }

    /* renamed from: a */
    public static long m1943a(AsyncServer asyncServer, PriorityQueue<RunnableC2137d> priorityQueue) {
        long j = Long.MAX_VALUE;
        while (true) {
            RunnableC2137d dVar = null;
            synchronized (asyncServer) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (priorityQueue.size() > 0) {
                    RunnableC2137d remove = priorityQueue.remove();
                    if (remove.f1567c <= elapsedRealtime) {
                        dVar = remove;
                    } else {
                        j = remove.f1567c - elapsedRealtime;
                        priorityQueue.add(remove);
                    }
                }
            }
            if (dVar == null) {
                asyncServer.f1556j = 0;
                return j;
            }
            dVar.run();
        }
    }

    /* renamed from: a */
    public static ExecutorService m1946a(String str) {
        return new ThreadPoolExecutor(1, 4, 10, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC2135b(str));
    }

    /* renamed from: a */
    public static void m1947a(C0597G g) {
        m1950b(g);
        C0697e.m330a(g);
    }

    /* renamed from: a */
    public static /* synthetic */ void m1949a(Runnable runnable, Semaphore semaphore) {
        runnable.run();
        semaphore.release();
    }

    /* renamed from: b */
    public static void m1950b(C0597G g) {
        try {
            for (SelectionKey selectionKey : g.mo11254b()) {
                C0697e.m330a(selectionKey.channel());
                try {
                    selectionKey.cancel();
                } catch (Exception unused) {
                }
            }
        } catch (Exception unused2) {
        }
    }

    /* renamed from: b */
    public static void m1951b(AsyncServer asyncServer, C0597G g, PriorityQueue<RunnableC2137d> priorityQueue) {
        while (true) {
            try {
                m1954c(asyncServer, g, priorityQueue);
            } catch (AsyncSelectorException e) {
                if (!(e.getCause() instanceof ClosedSelectorException)) {
                    Log.i("NIO", "Selector exception, shutting down", e);
                }
                C0697e.m330a(g);
            }
            synchronized (asyncServer) {
                if (!g.isOpen() || (g.mo11254b().size() <= 0 && priorityQueue.size() <= 0)) {
                    m1947a(g);
                }
            }
        }
        m1947a(g);
        if (asyncServer.f1553g == g) {
            asyncServer.f1557k = new PriorityQueue<>(1, C2138e.f1569a);
            asyncServer.f1553g = null;
            asyncServer.f1558l = null;
        }
    }

    /* renamed from: c */
    public static AsyncServer m1952c() {
        return f1550a;
    }

    /* renamed from: c */
    public static void m1953c(C0597G g) {
        f1551b.execute(new RunnableC0700g(g));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0026, code lost:
        if (r11 == false) goto L_0x0031;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x002a, code lost:
        if (r0 != Long.MAX_VALUE) goto L_0x002e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x002c, code lost:
        r0 = 200;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x002e, code lost:
        r10.mo11253a(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0031, code lost:
        r11 = r10.mo11257d();
        r0 = r11.iterator();
     */
    /* renamed from: c */
    public static void m1954c(AsyncServer asyncServer, C0597G g, PriorityQueue<RunnableC2137d> priorityQueue) {
        boolean z;
        Set<SelectionKey> d;
        SocketChannel socketChannel;
        long a = m1943a(asyncServer, priorityQueue);
        try {
            synchronized (asyncServer) {
                if (g.mo11255c() != 0) {
                    z = false;
                } else if (g.mo11254b().size() != 0 || a != Long.MAX_VALUE) {
                    z = true;
                } else {
                    return;
                }
            }
            for (SelectionKey selectionKey : d) {
                try {
                    SelectionKey selectionKey2 = null;
                    if (selectionKey.isAcceptable()) {
                        try {
                            socketChannel = ((ServerSocketChannel) selectionKey.channel()).accept();
                            if (socketChannel != null) {
                                try {
                                    socketChannel.configureBlocking(false);
                                    selectionKey2 = socketChannel.register(g.mo11252a(), 1);
                                    C0684d dVar = new C0684d();
                                    dVar.mo11411a(socketChannel, (InetSocketAddress) socketChannel.socket().getRemoteSocketAddress());
                                    dVar.mo11409a(asyncServer, selectionKey2);
                                    selectionKey2.attach(dVar);
                                    ((AbstractC0608d) selectionKey.attachment()).mo11274a(dVar);
                                } catch (IOException unused) {
                                }
                            }
                        } catch (IOException unused2) {
                            socketChannel = null;
                            C0697e.m330a(socketChannel);
                            if (selectionKey2 != null) {
                                selectionKey2.cancel();
                            }
                        }
                    } else if (selectionKey.isReadable()) {
                        asyncServer.mo34556a(((C0684d) selectionKey.attachment()).mo11419j());
                    } else if (selectionKey.isWritable()) {
                        ((C0684d) selectionKey.attachment()).mo11418i();
                    } else if (selectionKey.isConnectable()) {
                        C2134a aVar = (C2134a) selectionKey.attachment();
                        SocketChannel socketChannel2 = (SocketChannel) selectionKey.channel();
                        selectionKey.interestOps(1);
                        try {
                            socketChannel2.finishConnect();
                            C0684d dVar2 = new C0684d();
                            dVar2.mo11409a(asyncServer, selectionKey);
                            dVar2.mo11411a(socketChannel2, (InetSocketAddress) socketChannel2.socket().getRemoteSocketAddress());
                            selectionKey.attach(dVar2);
                            if (aVar.mo11294a(dVar2)) {
                                aVar.f1560l.mo11272a(null, dVar2);
                            }
                        } catch (IOException e) {
                            selectionKey.cancel();
                            C0697e.m330a(socketChannel2);
                            if (aVar.mo11292a((Exception) e)) {
                                aVar.f1560l.mo11272a(e, null);
                            }
                        }
                    } else {
                        Log.i("NIO", "wtf");
                        throw new RuntimeException("Unknown key state.");
                    }
                } catch (CancelledKeyException unused3) {
                }
            }
            d.clear();
        } catch (Exception e2) {
            throw new AsyncSelectorException(e2);
        }
    }

    /* renamed from: a */
    public AbstractC0612a mo34553a(Runnable runnable) {
        return mo34554a(runnable, 0);
    }

    /* renamed from: a */
    public AbstractC0612a mo34554a(Runnable runnable, long j) {
        synchronized (this) {
            if (this.f1555i) {
                return C0619h.f175b;
            }
            long j2 = 0;
            int i = (j > 0 ? 1 : (j == 0 ? 0 : -1));
            if (i > 0) {
                j2 = SystemClock.elapsedRealtime() + j;
            } else if (i == 0) {
                int i2 = this.f1556j;
                this.f1556j = i2 + 1;
                j2 = (long) i2;
            } else if (this.f1557k.size() > 0) {
                j2 = Math.min(0L, this.f1557k.peek().f1567c - 1);
            }
            PriorityQueue<RunnableC2137d> priorityQueue = this.f1557k;
            RunnableC2137d dVar = new RunnableC2137d(this, runnable, j2);
            priorityQueue.add(dVar);
            if (this.f1553g == null) {
                mo34561e();
            }
            if (!mo34560d()) {
                m1953c(this.f1553g);
            }
            return dVar;
        }
    }

    /* renamed from: a */
    public AbstractC0704k mo34555a(InetAddress inetAddress, int i, AbstractC0608d dVar) {
        C2136c cVar = new C2136c(null);
        mo34559b(new RunnableC0702i(this, inetAddress, i, dVar, cVar));
        return cVar.f1564a;
    }

    /* renamed from: a */
    public void mo34556a(int i) {
    }

    /* renamed from: b */
    public Thread mo34557b() {
        return this.f1558l;
    }

    /* renamed from: b */
    public void mo34558b(int i) {
    }

    /* renamed from: b */
    public void mo34559b(Runnable runnable) {
        if (Thread.currentThread() == this.f1558l) {
            mo34553a(runnable);
            m1943a(this, this.f1557k);
            return;
        }
        synchronized (this) {
            if (!this.f1555i) {
                Semaphore semaphore = new Semaphore(0);
                mo34553a(new Runnable(runnable, semaphore) {
                    /* class com.koushikdutta.async.$$Lambda$pd74tzmZxCXQ930PK3du0OTS5M */
                    private final /* synthetic */ Runnable f$0;
                    private final /* synthetic */ Semaphore f$1;

                    {
                        this.f$0 = r1;
                        this.f$1 = r2;
                    }

                    public final void run() {
                        AsyncServer.m1949a(this.f$0, this.f$1);
                    }
                });
                try {
                    semaphore.acquire();
                } catch (InterruptedException e) {
                    Log.e("NIO", "run", e);
                }
            }
        }
    }

    /* renamed from: d */
    public boolean mo34560d() {
        return this.f1558l == Thread.currentThread();
    }

    /* renamed from: e */
    public final void mo34561e() {
        synchronized (this) {
            if (this.f1553g == null) {
                try {
                    C0597G g = new C0597G(SelectorProvider.provider().openSelector());
                    this.f1553g = g;
                    this.f1558l = new C0698f(this, this.f1554h, g, this.f1557k);
                    this.f1558l.start();
                } catch (IOException e) {
                    throw new RuntimeException("unable to create selector?", e);
                }
            } else {
                C0597G g2 = this.f1553g;
                PriorityQueue<RunnableC2137d> priorityQueue = this.f1557k;
                try {
                    m1954c(this, g2, priorityQueue);
                } catch (AsyncSelectorException e2) {
                    Log.i("NIO", "Selector closed", e2);
                    try {
                        g2.mo11252a().close();
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }
}
