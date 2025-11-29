package p067e.p157g.p158a;

import com.danikula.videocache.ProxyCacheException;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.Socket;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: e.g.a.k */
/* loaded from: classes.dex */
public class Pinger {

    /* renamed from: a */
    public final ExecutorService f13312a = Executors.newSingleThreadExecutor();

    /* renamed from: b */
    public final String f13313b;

    /* renamed from: c */
    public final int f13314c;

    /* compiled from: Pinger.java */
    /* renamed from: e.g.a.k$b */
    /* loaded from: classes.dex */
    public class CallableC4342b implements Callable<Boolean> {
        public CallableC4342b() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() throws Exception {
            return Boolean.valueOf(Pinger.this.m8906c());
        }
    }

    public Pinger(String str, int i) {
        Preconditions.m8905a(str);
        this.f13313b = str;
        this.f13314c = i;
    }

    /* renamed from: b */
    public final String m8907b() {
        return String.format(Locale.US, "http://%s:%d/%s", this.f13313b, Integer.valueOf(this.f13314c), "ping");
    }

    /* renamed from: c */
    public final boolean m8906c() throws ProxyCacheException {
        HttpUrlSource iVar = new HttpUrlSource(m8907b());
        try {
            byte[] bytes = "ping ok".getBytes();
            iVar.mo8878a(0L);
            byte[] bArr = new byte[bytes.length];
            iVar.read(bArr);
            boolean equals = Arrays.equals(bytes, bArr);
            HttpProxyCacheDebuger.m8958b("Ping response: `" + new String(bArr) + "`, pinged? " + equals);
            return equals;
        } catch (ProxyCacheException e) {
            HttpProxyCacheDebuger.m8960a("Error reading ping response", e);
            return false;
        } finally {
            iVar.close();
        }
    }

    /* renamed from: a */
    public boolean m8911a(int i, int i2) {
        Exception e;
        Preconditions.m8903a(i >= 1);
        Preconditions.m8903a(i2 > 0);
        int i3 = i2;
        int i4 = 0;
        while (i4 < i) {
            try {
            } catch (InterruptedException e2) {
                e = e2;
                HttpProxyCacheDebuger.m8960a("Error pinging server due to unexpected error", e);
            } catch (ExecutionException e3) {
                e = e3;
                HttpProxyCacheDebuger.m8960a("Error pinging server due to unexpected error", e);
            } catch (TimeoutException unused) {
                HttpProxyCacheDebuger.m8956c("Error pinging server (attempt: " + i4 + ", timeout: " + i3 + "). ");
            }
            if (((Boolean) this.f13312a.submit(new CallableC4342b()).get(i3, TimeUnit.MILLISECONDS)).booleanValue()) {
                return true;
            }
            i4++;
            i3 *= 2;
        }
        String format = String.format(Locale.US, "Error pinging server (attempts: %d, max timeout: %d). If you see this message, please, report at https://github.com/danikula/AndroidVideoCache/issues/134. Default proxies are: %s", Integer.valueOf(i4), Integer.valueOf(i3 / 2), m8912a());
        HttpProxyCacheDebuger.m8960a(format, new ProxyCacheException(format));
        return false;
    }

    /* renamed from: a */
    public final List<Proxy> m8912a() {
        try {
            return ProxySelector.getDefault().select(new URI(m8907b()));
        } catch (URISyntaxException e) {
            throw new IllegalStateException(e);
        }
    }

    /* renamed from: a */
    public boolean m8909a(String str) {
        return "ping".equals(str);
    }

    /* renamed from: a */
    public void m8908a(Socket socket) throws IOException {
        OutputStream outputStream = socket.getOutputStream();
        outputStream.write("HTTP/1.1 200 OK\n\n".getBytes());
        outputStream.write("ping ok".getBytes());
    }
}
