package tencent.p306j3;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.InetAddress;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLEncoder;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import tencent.p306j3.Pinger;
import tencent.p337k3.LruDiskUsage;

/* renamed from: tencent.j3.g */
/* loaded from: classes.dex */
public class HttpProxyCacheServer {

    /* renamed from: a */
    public final Object f11378a = new Object();

    /* renamed from: b */
    public final ExecutorService f11379b = Executors.newFixedThreadPool(8);

    /* renamed from: c */
    public final Map<String, HttpProxyCacheServerClients> f11380c = new ConcurrentHashMap();

    /* renamed from: d */
    public final ServerSocket f11381d;

    /* renamed from: e */
    public final int f11382e;

    /* renamed from: f */
    public final Thread f11383f;

    /* renamed from: g */
    public final Config f11384g;

    /* renamed from: h */
    public final Pinger f11385h;

    /* compiled from: HttpProxyCacheServer.java */
    /* renamed from: tencent.j3.g$b */
    /* loaded from: classes.dex */
    public final class RunnableC2567b implements Runnable {

        /* renamed from: a */
        public final Socket f11386a;

        public RunnableC2567b(Socket socket) {
            this.f11386a = socket;
        }

        @Override // java.lang.Runnable
        public void run() {
            StringBuilder sb;
            Throwable e;
            HttpProxyCacheServer gVar = HttpProxyCacheServer.this;
            Socket socket = this.f11386a;
            Objects.requireNonNull(gVar);
            try {
                try {
                    GetRequest a = GetRequest.m7888a(socket.getInputStream());
                    String b = ProxyCacheUtils.m7861b(a.f11372a);
                    Objects.requireNonNull(gVar.f11385h);
                    if ("ping".equals(b)) {
                        gVar.f11385h.m7869b(socket);
                    } else {
                        gVar.m7882a(b).m7873c(a, socket);
                    }
                    gVar.m7877f(socket);
                    sb = new StringBuilder();
                } catch (Throwable th) {
                    gVar.m7877f(socket);
                    HttpProxyCacheDebuger.m7884b("Opened connections: " + gVar.m7881b());
                    throw th;
                }
            } catch (SocketException unused) {
                gVar.m7877f(socket);
                sb = new StringBuilder();
            } catch (IOException e2) {
                e = e2;
                gVar.m7878e(new ProxyCacheException("Error processing request", e));
                gVar.m7877f(socket);
                sb = new StringBuilder();
            } catch (ProxyCacheException e3) {
                e = e3;
                gVar.m7878e(new ProxyCacheException("Error processing request", e));
                gVar.m7877f(socket);
                sb = new StringBuilder();
            }
            sb.append("Opened connections: ");
            sb.append(gVar.m7881b());
            HttpProxyCacheDebuger.m7884b(sb.toString());
        }
    }

    /* compiled from: HttpProxyCacheServer.java */
    /* renamed from: tencent.j3.g$c */
    /* loaded from: classes.dex */
    public final class RunnableC2568c implements Runnable {

        /* renamed from: a */
        public final CountDownLatch f11387a;

        public RunnableC2568c(CountDownLatch countDownLatch) {
            this.f11387a = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f11387a.countDown();
            HttpProxyCacheServer gVar = HttpProxyCacheServer.this;
            Objects.requireNonNull(gVar);
            while (!Thread.currentThread().isInterrupted()) {
                try {
                    gVar.f11379b.submit(new RunnableC2567b(gVar.f11381d.accept()));
                } catch (IOException e) {
                    gVar.m7878e(new ProxyCacheException("Error during waiting connection", e));
                    return;
                }
            }
        }
    }

    public HttpProxyCacheServer(Config cVar, C2566a aVar) {
        this.f11384g = cVar;
        try {
            ServerSocket serverSocket = new ServerSocket(0, 8, InetAddress.getByName("127.0.0.1"));
            this.f11381d = serverSocket;
            int localPort = serverSocket.getLocalPort();
            this.f11382e = localPort;
            List<Proxy> list = IgnoreHostProxySelector.f11403d;
            ProxySelector.setDefault(new IgnoreHostProxySelector(ProxySelector.getDefault(), "127.0.0.1", localPort));
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Thread thread = new Thread(new RunnableC2568c(countDownLatch));
            this.f11383f = thread;
            thread.start();
            countDownLatch.await();
            this.f11385h = new Pinger("127.0.0.1", localPort);
            HttpProxyCacheDebuger.m7884b("Proxy cache server started. Is it alive? " + m7879d());
        } catch (IOException | InterruptedException e) {
            this.f11379b.shutdown();
            throw new IllegalStateException("Error starting local proxy server", e);
        }
    }

    /* renamed from: a */
    public final HttpProxyCacheServerClients m7882a(String str) {
        HttpProxyCacheServerClients hVar;
        synchronized (this.f11378a) {
            hVar = this.f11380c.get(str);
            if (hVar == null) {
                hVar = new HttpProxyCacheServerClients(str, this.f11384g);
                this.f11380c.put(str, hVar);
            }
        }
        return hVar;
    }

    /* renamed from: b */
    public final int m7881b() {
        int i;
        synchronized (this.f11378a) {
            i = 0;
            for (HttpProxyCacheServerClients hVar : this.f11380c.values()) {
                i += hVar.f11388a.get();
            }
        }
        return i;
    }

    /* renamed from: c */
    public String m7880c(String str) {
        Objects.requireNonNull(str, "Url can't be null!");
        Config cVar = this.f11384g;
        if (new File(cVar.f11363a, cVar.f11364b.mo7507a(str)).exists()) {
            Config cVar2 = this.f11384g;
            File file = new File(cVar2.f11363a, cVar2.f11364b.mo7507a(str));
            try {
                LruDiskUsage fVar = (LruDiskUsage) this.f11384g.f11365c;
                fVar.f12379a.submit(new LruDiskUsage.CallableC2825a(file));
            } catch (IOException e) {
                HttpProxyCacheDebuger.m7885a("Error touching file " + file, e);
            }
            return Uri.fromFile(file).toString();
        } else if (!m7879d()) {
            return str;
        } else {
            Locale locale = Locale.US;
            Object[] objArr = new Object[3];
            objArr[0] = "127.0.0.1";
            objArr[1] = Integer.valueOf(this.f11382e);
            try {
                objArr[2] = URLEncoder.encode(str, "utf-8");
                return String.format(locale, "http://%s:%d/%s", objArr);
            } catch (UnsupportedEncodingException e2) {
                throw new RuntimeException("Error encoding url", e2);
            }
        }
    }

    /* renamed from: d */
    public final boolean m7879d() {
        Exception e;
        Pinger lVar = this.f11385h;
        Objects.requireNonNull(lVar);
        int i = 70;
        int i2 = 0;
        while (i2 < 3) {
            try {
            } catch (InterruptedException e2) {
                e = e2;
                HttpProxyCacheDebuger.m7885a("Error pinging server due to unexpected error", e);
            } catch (ExecutionException e3) {
                e = e3;
                HttpProxyCacheDebuger.m7885a("Error pinging server due to unexpected error", e);
            } catch (TimeoutException unused) {
                HttpProxyCacheDebuger.m7883c("HttpProxyCacheDebuger", "Error pinging server (attempt: " + i2 + ", timeout: " + i + "). ");
            }
            if (((Boolean) lVar.f11407a.submit(new Pinger.CallableC2571b(null)).get(i, TimeUnit.MILLISECONDS)).booleanValue()) {
                return true;
            }
            i2++;
            i *= 2;
        }
        Locale locale = Locale.US;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(i2);
        objArr[1] = Integer.valueOf(i / 2);
        try {
            objArr[2] = ProxySelector.getDefault().select(new URI(lVar.m7870a()));
            String format = String.format(locale, "Error pinging server (attempts: %d, max timeout: %d). If you see this message, please, report at https://github.com/danikula/AndroidVideoCache/issues/134. Default proxies are: %s", objArr);
            HttpProxyCacheDebuger.m7885a(format, new ProxyCacheException(format));
            return false;
        } catch (URISyntaxException e4) {
            throw new IllegalStateException(e4);
        }
    }

    /* renamed from: e */
    public final void m7878e(Throwable th) {
        String message = th.getMessage();
        if (!TextUtils.isEmpty(message)) {
            Log.e("HttpProxyCacheServer error", message);
        }
    }

    /* renamed from: f */
    public final void m7877f(Socket socket) {
        try {
            if (!socket.isInputShutdown()) {
                socket.shutdownInput();
            }
        } catch (SocketException | IOException unused) {
        }
        try {
            if (!socket.isOutputShutdown()) {
                socket.shutdownOutput();
            }
        } catch (IOException e) {
            HttpProxyCacheDebuger.m7883c("Failed to close socket on proxy side: {}. It seems client have already closed connection.", e.getMessage());
        }
        try {
            if (!socket.isClosed()) {
                socket.close();
            }
        } catch (IOException unused2) {
        }
    }

    /* renamed from: g */
    public void m7876g(CacheListener bVar) {
        synchronized (this.f11378a) {
            for (HttpProxyCacheServerClients hVar : this.f11380c.values()) {
                hVar.f11390c.remove(bVar);
            }
        }
    }
}
