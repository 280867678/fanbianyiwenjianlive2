package com.koushikdutta.async;

import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import b.b.a.AbstractC0128k;
import b.b.a.C0121d;
import b.b.a.C0123f;
import b.b.a.C0127j;
import b.b.a.G;
import b.b.a.RunnableC0124g;
import b.b.a.RunnableC0126i;
import b.b.a.b.h;
import b.b.a.b.i;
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

/* loaded from: classes3.dex */
public class AsyncServer {

    /* renamed from: a  reason: collision with root package name */
    public static AsyncServer f569a;

    /* renamed from: b  reason: collision with root package name */
    public static ExecutorService f570b;
    public static final ThreadLocal<AsyncServer> e;
    public G g;
    public String h;
    public boolean i;
    public int j;
    public PriorityQueue<d> k;
    public Thread l;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static class AsyncSelectorException extends IOException {
        public AsyncSelectorException(Exception exc) {
            super(exc);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public class a extends i<C0121d> {
        public SocketChannel k;
        public b.b.a.a.b l;

        @Override // b.b.a.b.h
        public void a() {
            super.a();
            try {
                if (this.k != null) {
                    this.k.close();
                }
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static class b implements ThreadFactory {

        /* renamed from: a  reason: collision with root package name */
        public final ThreadGroup f571a;

        /* renamed from: b  reason: collision with root package name */
        public final AtomicInteger f572b = new AtomicInteger(1);
        public final String c;

        public b(String str) {
            SecurityManager securityManager = System.getSecurityManager();
            this.f571a = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
            this.c = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            ThreadGroup threadGroup = this.f571a;
            Thread thread = new Thread(threadGroup, runnable, this.c + this.f572b.getAndIncrement(), 0L);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 5) {
                thread.setPriority(5);
            }
            return thread;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static class c<T> {

        /* renamed from: a  reason: collision with root package name */
        public T f573a;

        public c() {
        }

        public /* synthetic */ c(RunnableC0124g gVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static class d implements b.b.a.b.a, Runnable {

        /* renamed from: a  reason: collision with root package name */
        public AsyncServer f574a;

        /* renamed from: b  reason: collision with root package name */
        public Runnable f575b;
        public long c;
        public boolean d;

        public d(AsyncServer asyncServer, Runnable runnable, long j) {
            this.f574a = asyncServer;
            this.f575b = runnable;
            this.c = j;
        }

        @Override // b.b.a.b.a
        public boolean cancel() {
            boolean remove;
            synchronized (this.f574a) {
                remove = this.f574a.k.remove(this);
                this.d = remove;
            }
            return remove;
        }

        @Override // b.b.a.b.a
        public boolean isCancelled() {
            return this.d;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f575b.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static class e implements Comparator<d> {

        /* renamed from: a  reason: collision with root package name */
        public static e f576a = new e();

        /* renamed from: a */
        public int compare(d dVar, d dVar2) {
            int i = (dVar.c > dVar2.c ? 1 : (dVar.c == dVar2.c ? 0 : -1));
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
        f569a = new AsyncServer();
        f570b = a("AsyncServer-worker-");
        new C0127j();
        a("AsyncServer-resolver-");
        e = new ThreadLocal<>();
    }

    public AsyncServer() {
        this(null);
    }

    public AsyncServer(String str) {
        this.j = 0;
        this.k = new PriorityQueue<>(1, e.f576a);
        this.h = str == null ? "AsyncServer" : str;
    }

    public static long a(AsyncServer asyncServer, PriorityQueue<d> priorityQueue) {
        long j = Long.MAX_VALUE;
        while (true) {
            d dVar = null;
            synchronized (asyncServer) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (priorityQueue.size() > 0) {
                    d remove = priorityQueue.remove();
                    if (remove.c <= elapsedRealtime) {
                        dVar = remove;
                    } else {
                        j = remove.c - elapsedRealtime;
                        priorityQueue.add(remove);
                    }
                }
            }
            if (dVar == null) {
                asyncServer.j = 0;
                return j;
            }
            dVar.run();
        }
    }

    public static ExecutorService a(String str) {
        return new ThreadPoolExecutor(1, 4, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b(str));
    }

    public static void a(G g) {
        b(g);
        b.b.a.e.e.a(g);
    }

    public static /* synthetic */ void a(Runnable runnable, Semaphore semaphore) {
        runnable.run();
        semaphore.release();
    }

    public static void b(G g) {
        try {
            for (SelectionKey selectionKey : g.b()) {
                b.b.a.e.e.a(selectionKey.channel());
                try {
                    selectionKey.cancel();
                } catch (Exception unused) {
                }
            }
        } catch (Exception unused2) {
        }
    }

    public static void b(AsyncServer asyncServer, G g, PriorityQueue<d> priorityQueue) {
        while (true) {
            try {
                c(asyncServer, g, priorityQueue);
            } catch (AsyncSelectorException e2) {
                if (!(e2.getCause() instanceof ClosedSelectorException)) {
                    Log.i("NIO", "Selector exception, shutting down", e2);
                }
                b.b.a.e.e.a(g);
            }
            synchronized (asyncServer) {
                if (!g.isOpen() || (g.b().size() <= 0 && priorityQueue.size() <= 0)) {
                    break;
                }
            }
        }
        a(g);
        if (asyncServer.g == g) {
            asyncServer.k = new PriorityQueue<>(1, e.f576a);
            asyncServer.g = null;
            asyncServer.l = null;
        }
    }

    public static AsyncServer c() {
        return f569a;
    }

    public static void c(G g) {
        f570b.execute(new RunnableC0124g(g));
    }

    public static void c(AsyncServer asyncServer, G g, PriorityQueue<d> priorityQueue) {
        boolean z;
        SelectionKey selectionKey;
        SocketChannel socketChannel;
        long a2 = a(asyncServer, priorityQueue);
        try {
            synchronized (asyncServer) {
                if (g.c() != 0) {
                    z = false;
                } else if (g.b().size() != 0 || a2 != Long.MAX_VALUE) {
                    z = true;
                } else {
                    return;
                }
                if (z) {
                    if (a2 == Long.MAX_VALUE) {
                        a2 = 200;
                    }
                    g.a(a2);
                }
                Set<SelectionKey> d2 = g.d();
                for (SelectionKey selectionKey2 : d2) {
                    try {
                        selectionKey = null;
                    } catch (CancelledKeyException unused) {
                    }
                    if (selectionKey2.isAcceptable()) {
                        try {
                            socketChannel = ((ServerSocketChannel) selectionKey2.channel()).accept();
                            if (socketChannel != null) {
                                try {
                                    socketChannel.configureBlocking(false);
                                    selectionKey = socketChannel.register(g.a(), 1);
                                    C0121d dVar = new C0121d();
                                    dVar.a(socketChannel, (InetSocketAddress) socketChannel.socket().getRemoteSocketAddress());
                                    dVar.a(asyncServer, selectionKey);
                                    selectionKey.attach(dVar);
                                    ((b.b.a.a.d) selectionKey2.attachment()).a(dVar);
                                } catch (IOException unused2) {
                                    b.b.a.e.e.a(socketChannel);
                                    if (selectionKey != null) {
                                        selectionKey.cancel();
                                    }
                                }
                            }
                        } catch (IOException unused3) {
                            socketChannel = null;
                        }
                    } else if (selectionKey2.isReadable()) {
                        asyncServer.a(((C0121d) selectionKey2.attachment()).j());
                    } else if (!selectionKey2.isWritable()) {
                        if (!selectionKey2.isConnectable()) {
                            Log.i("NIO", "wtf");
                            throw new RuntimeException("Unknown key state.");
                            break;
                        }
                        a aVar = (a) selectionKey2.attachment();
                        SocketChannel socketChannel2 = (SocketChannel) selectionKey2.channel();
                        selectionKey2.interestOps(1);
                        try {
                            socketChannel2.finishConnect();
                            C0121d dVar2 = new C0121d();
                            dVar2.a(asyncServer, selectionKey2);
                            dVar2.a(socketChannel2, (InetSocketAddress) socketChannel2.socket().getRemoteSocketAddress());
                            selectionKey2.attach(dVar2);
                            if (aVar.a((a) dVar2)) {
                                aVar.l.a(null, dVar2);
                            }
                        } catch (IOException e2) {
                            selectionKey2.cancel();
                            b.b.a.e.e.a(socketChannel2);
                            if (aVar.a((Exception) e2)) {
                                aVar.l.a(e2, null);
                            }
                        }
                    } else {
                        ((C0121d) selectionKey2.attachment()).i();
                    }
                }
                d2.clear();
            }
        } catch (Exception e3) {
            throw new AsyncSelectorException(e3);
        }
    }

    public b.b.a.b.a a(Runnable runnable) {
        return a(runnable, 0L);
    }

    public b.b.a.b.a a(Runnable runnable, long j) {
        synchronized (this) {
            if (this.i) {
                return h.f69b;
            }
            long j2 = 0;
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i > 0) {
                j2 = SystemClock.elapsedRealtime() + j;
            } else if (i == 0) {
                int i2 = this.j;
                this.j = i2 + 1;
                j2 = i2;
            } else if (this.k.size() > 0) {
                j2 = Math.min(0L, this.k.peek().c - 1);
            }
            PriorityQueue<d> priorityQueue = this.k;
            d dVar = new d(this, runnable, j2);
            priorityQueue.add(dVar);
            if (this.g == null) {
                e();
            }
            if (!d()) {
                c(this.g);
            }
            return dVar;
        }
    }

    public AbstractC0128k a(InetAddress inetAddress, int i, b.b.a.a.d dVar) {
        c cVar = new c(null);
        b(new RunnableC0126i(this, inetAddress, i, dVar, cVar));
        return (AbstractC0128k) cVar.f573a;
    }

    public void a(int i) {
    }

    public Thread b() {
        return this.l;
    }

    public void b(int i) {
    }

    public void b(final Runnable runnable) {
        if (Thread.currentThread() == this.l) {
            a(runnable);
            a(this, this.k);
            return;
        }
        synchronized (this) {
            if (!this.i) {
                final Semaphore semaphore = new Semaphore(0);
                a(new Runnable() { // from class: com.koushikdutta.async.-$$Lambda$pd74tzmZxCXQ930PK3du0-OTS5M
                    @Override // java.lang.Runnable
                    public final void run() {
                        AsyncServer.a(runnable, semaphore);
                    }
                });
                try {
                    semaphore.acquire();
                } catch (InterruptedException e2) {
                    Log.e("NIO", "run", e2);
                }
            }
        }
    }

    public boolean d() {
        return this.l == Thread.currentThread();
    }

    public final void e() {
        synchronized (this) {
            if (this.g == null) {
                try {
                    G g = new G(SelectorProvider.provider().openSelector());
                    this.g = g;
                    this.l = new C0123f(this, this.h, g, this.k);
                    this.l.start();
                } catch (IOException e2) {
                    throw new RuntimeException("unable to create selector?", e2);
                }
            } else {
                G g2 = this.g;
                PriorityQueue<d> priorityQueue = this.k;
                try {
                    c(this, g2, priorityQueue);
                } catch (AsyncSelectorException e3) {
                    Log.i("NIO", "Selector closed", e3);
                    try {
                        g2.a().close();
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }
}
