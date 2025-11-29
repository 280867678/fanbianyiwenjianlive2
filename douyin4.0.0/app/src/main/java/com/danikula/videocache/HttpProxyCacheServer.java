package com.danikula.videocache;

import android.content.Context;
import android.net.Uri;
import com.danikula.videocache.p171a.DiskUsage;
import com.danikula.videocache.p171a.FileNameGenerator;
import com.danikula.videocache.p171a.Md5FileNameGenerator;
import com.danikula.videocache.p171a.TotalCountLruDiskUsage;
import com.danikula.videocache.p171a.TotalSizeLruDiskUsage;
import com.danikula.videocache.p172b.EmptyHeadersInjector;
import com.danikula.videocache.p172b.HeaderInjector;
import com.danikula.videocache.p173c.SourceInfoStorage;
import com.danikula.videocache.p173c.SourceInfoStorageFactory;
import java.io.File;
import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: com.danikula.videocache.i */
/* loaded from: classes.dex */
public class HttpProxyCacheServer {

    /* renamed from: a */
    private static final String f14695a = "127.0.0.1";

    /* renamed from: b */
    private final Object f14696b;

    /* renamed from: c */
    private final ExecutorService f14697c;

    /* renamed from: d */
    private final Map<String, HttpProxyCacheServerClients> f14698d;

    /* renamed from: e */
    private final ServerSocket f14699e;

    /* renamed from: f */
    private final int f14700f;

    /* renamed from: g */
    private final Thread f14701g;

    /* renamed from: h */
    private final Config f14702h;

    /* renamed from: i */
    private final Pinger f14703i;

    public HttpProxyCacheServer(Context context) {
        this(new C2374a(context).m26670b());
    }

    private HttpProxyCacheServer(Config eVar) {
        this.f14696b = new Object();
        this.f14697c = Executors.newFixedThreadPool(8);
        this.f14698d = new ConcurrentHashMap();
        this.f14702h = (Config) C2380n.m26645a(eVar);
        try {
            this.f14699e = new ServerSocket(0, 8, InetAddress.getByName(f14695a));
            this.f14700f = this.f14699e.getLocalPort();
            IgnoreHostProxySelector.m26654a(f14695a, this.f14700f);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            this.f14701g = new Thread(new RunnableC2376c(countDownLatch));
            this.f14701g.start();
            countDownLatch.await();
            this.f14703i = new Pinger(f14695a, this.f14700f);
            HttpProxyCacheDebuger.m26710a("Proxy cache server started. Is it alive? " + m26691b());
        } catch (IOException | InterruptedException e) {
            this.f14697c.shutdown();
            throw new IllegalStateException("Error starting local proxy server", e);
        }
    }

    /* renamed from: a */
    public String m26695a(String str) {
        return m26694a(str, true);
    }

    /* renamed from: a */
    public String m26694a(String str, boolean z) {
        if (!z || !m26689b(str)) {
            return m26691b() ? m26686c(str) : str;
        }
        File d = m26683d(str);
        m26696a(d);
        return Uri.fromFile(d).toString();
    }

    /* renamed from: a */
    public void m26699a(CacheListener dVar, String str) {
        C2380n.m26641a(dVar, str);
        synchronized (this.f14696b) {
            try {
                m26680e(str).m26668a(dVar);
            } catch (ProxyCacheException e) {
                HttpProxyCacheDebuger.m26705b("Error registering cache listener", e.getMessage());
            }
        }
    }

    /* renamed from: b */
    public void m26690b(CacheListener dVar, String str) {
        C2380n.m26641a(dVar, str);
        synchronized (this.f14696b) {
            try {
                m26680e(str).m26665b(dVar);
            } catch (ProxyCacheException e) {
                HttpProxyCacheDebuger.m26705b("Error registering cache listener", e.getMessage());
            }
        }
    }

    /* renamed from: a */
    public void m26700a(CacheListener dVar) {
        C2380n.m26645a(dVar);
        synchronized (this.f14696b) {
            for (HttpProxyCacheServerClients jVar : this.f14698d.values()) {
                jVar.m26665b(dVar);
            }
        }
    }

    /* renamed from: b */
    public boolean m26689b(String str) {
        C2380n.m26644a(str, "Url can't be null!");
        return m26683d(str).exists();
    }

    /* renamed from: a */
    public void m26701a() {
        HttpProxyCacheDebuger.m26710a("Shutdown proxy server");
        m26687c();
        this.f14702h.f14682d.mo26728a();
        this.f14701g.interrupt();
        try {
            if (!this.f14699e.isClosed()) {
                this.f14699e.close();
            }
        } catch (IOException e) {
            m26693a(new ProxyCacheException("Error shutting down proxy server", e));
        }
    }

    /* renamed from: b */
    private boolean m26691b() {
        return this.f14703i.m26652a(3, 70);
    }

    /* renamed from: c */
    private String m26686c(String str) {
        return String.format(Locale.US, "http://%s:%d/%s", f14695a, Integer.valueOf(this.f14700f), ProxyCacheUtils.m26620b(str));
    }

    /* renamed from: d */
    private File m26683d(String str) {
        return new File(this.f14702h.f14679a, this.f14702h.f14680b.mo26740a(str));
    }

    /* renamed from: a */
    private void m26696a(File file) {
        try {
            this.f14702h.f14681c.mo26737a(file);
        } catch (IOException e) {
            HttpProxyCacheDebuger.m26709a("Error touching file " + file, e);
        }
    }

    /* renamed from: c */
    private void m26687c() {
        synchronized (this.f14696b) {
            for (HttpProxyCacheServerClients jVar : this.f14698d.values()) {
                jVar.m26669a();
            }
            this.f14698d.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m26684d() {
        while (!Thread.currentThread().isInterrupted()) {
            try {
                this.f14697c.submit(new RunnableC2375b(this.f14699e.accept()));
            } catch (IOException e) {
                m26693a(new ProxyCacheException("Error during waiting connection", e));
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m26692a(Socket socket) {
        StringBuilder sb;
        Throwable e;
        try {
            try {
                GetRequest a = GetRequest.m26722a(socket.getInputStream());
                String c = ProxyCacheUtils.m26619c(a.f14686a);
                if (this.f14703i.m26650a(c)) {
                    this.f14703i.m26649a(socket);
                } else {
                    m26680e(c).m26667a(a, socket);
                }
                m26688b(socket);
                sb = new StringBuilder();
            } catch (Throwable th) {
                m26688b(socket);
                HttpProxyCacheDebuger.m26710a("Opened connections: " + m26681e());
                throw th;
            }
        } catch (ProxyCacheException e2) {
            e = e2;
            m26693a(new ProxyCacheException("Error processing request", e));
            m26688b(socket);
            sb = new StringBuilder();
        } catch (SocketException unused) {
            m26688b(socket);
            sb = new StringBuilder();
        } catch (IOException e3) {
            e = e3;
            m26693a(new ProxyCacheException("Error processing request", e));
            m26688b(socket);
            sb = new StringBuilder();
        }
        sb.append("Opened connections: ");
        sb.append(m26681e());
        HttpProxyCacheDebuger.m26710a(sb.toString());
    }

    /* renamed from: e */
    private HttpProxyCacheServerClients m26680e(String str) throws ProxyCacheException {
        HttpProxyCacheServerClients jVar;
        synchronized (this.f14696b) {
            jVar = this.f14698d.get(str);
            if (jVar == null) {
                jVar = new HttpProxyCacheServerClients(str, this.f14702h);
                this.f14698d.put(str, jVar);
            }
        }
        return jVar;
    }

    /* renamed from: e */
    private int m26681e() {
        int i;
        synchronized (this.f14696b) {
            i = 0;
            for (HttpProxyCacheServerClients jVar : this.f14698d.values()) {
                i += jVar.m26666b();
            }
        }
        return i;
    }

    /* renamed from: b */
    private void m26688b(Socket socket) {
        m26685c(socket);
        m26682d(socket);
        m26679e(socket);
    }

    /* renamed from: c */
    private void m26685c(Socket socket) {
        try {
            if (!socket.isInputShutdown()) {
                socket.shutdownInput();
            }
        } catch (SocketException | IOException unused) {
        }
    }

    /* renamed from: d */
    private void m26682d(Socket socket) {
        try {
            if (!socket.isOutputShutdown()) {
                socket.shutdownOutput();
            }
        } catch (IOException e) {
            HttpProxyCacheDebuger.m26705b("Failed to close socket on proxy side: {}. It seems client have already closed connection.", e.getMessage());
        }
    }

    /* renamed from: e */
    private void m26679e(Socket socket) {
        try {
            if (!socket.isClosed()) {
                socket.close();
            }
        } catch (IOException unused) {
        }
    }

    /* renamed from: a */
    private void m26693a(Throwable th) {
        HttpProxyCacheDebuger.m26702c("HttpProxyCacheServer error", th.getMessage());
    }

    /* compiled from: HttpProxyCacheServer.java */
    /* renamed from: com.danikula.videocache.i$c */
    /* loaded from: classes.dex */
    private final class RunnableC2376c implements Runnable {

        /* renamed from: b */
        private final CountDownLatch f14713b;

        public RunnableC2376c(CountDownLatch countDownLatch) {
            this.f14713b = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f14713b.countDown();
            HttpProxyCacheServer.this.m26684d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HttpProxyCacheServer.java */
    /* renamed from: com.danikula.videocache.i$b */
    /* loaded from: classes.dex */
    public final class RunnableC2375b implements Runnable {

        /* renamed from: b */
        private final Socket f14711b;

        public RunnableC2375b(Socket socket) {
            this.f14711b = socket;
        }

        @Override // java.lang.Runnable
        public void run() {
            HttpProxyCacheServer.this.m26692a(this.f14711b);
        }
    }

    /* compiled from: HttpProxyCacheServer.java */
    /* renamed from: com.danikula.videocache.i$a */
    /* loaded from: classes.dex */
    public static final class C2374a {

        /* renamed from: a */
        private static final long f14704a = 536870912;

        /* renamed from: b */
        private File f14705b;

        /* renamed from: e */
        private SourceInfoStorage f14708e;

        /* renamed from: d */
        private DiskUsage f14707d = new TotalSizeLruDiskUsage(536870912);

        /* renamed from: c */
        private FileNameGenerator f14706c = new Md5FileNameGenerator();

        /* renamed from: f */
        private HeaderInjector f14709f = new EmptyHeadersInjector();

        public C2374a(Context context) {
            this.f14708e = SourceInfoStorageFactory.m26724a(context);
            this.f14705b = StorageUtils.m26613a(context);
        }

        /* renamed from: a */
        public C2374a m26671a(File file) {
            this.f14705b = (File) C2380n.m26645a(file);
            return this;
        }

        /* renamed from: a */
        public C2374a m26674a(FileNameGenerator cVar) {
            this.f14706c = (FileNameGenerator) C2380n.m26645a(cVar);
            return this;
        }

        /* renamed from: a */
        public C2374a m26676a(long j) {
            this.f14707d = new TotalSizeLruDiskUsage(j);
            return this;
        }

        /* renamed from: a */
        public C2374a m26677a(int i) {
            this.f14707d = new TotalCountLruDiskUsage(i);
            return this;
        }

        /* renamed from: a */
        public C2374a m26675a(DiskUsage aVar) {
            this.f14707d = (DiskUsage) C2380n.m26645a(aVar);
            return this;
        }

        /* renamed from: a */
        public C2374a m26673a(HeaderInjector bVar) {
            this.f14709f = (HeaderInjector) C2380n.m26645a(bVar);
            return this;
        }

        /* renamed from: a */
        public HttpProxyCacheServer m26678a() {
            return new HttpProxyCacheServer(m26670b());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public Config m26670b() {
            return new Config(this.f14705b, this.f14706c, this.f14707d, this.f14708e, this.f14709f);
        }
    }
}
