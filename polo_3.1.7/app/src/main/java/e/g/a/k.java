package e.g.a;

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

/* compiled from: Pinger.java */
/* loaded from: classes.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    public final ExecutorService f8831a = Executors.newSingleThreadExecutor();

    /* renamed from: b  reason: collision with root package name */
    public final String f8832b;

    /* renamed from: c  reason: collision with root package name */
    public final int f8833c;

    /* compiled from: Pinger.java */
    /* loaded from: classes.dex */
    public class b implements Callable<Boolean> {
        public b() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() throws Exception {
            return Boolean.valueOf(k.this.c());
        }
    }

    public k(String str, int i2) {
        l.a(str);
        this.f8832b = str;
        this.f8833c = i2;
    }

    public final String b() {
        return String.format(Locale.US, "http://%s:%d/%s", this.f8832b, Integer.valueOf(this.f8833c), "ping");
    }

    public final boolean c() throws ProxyCacheException {
        i iVar = new i(b());
        try {
            byte[] bytes = "ping ok".getBytes();
            iVar.a(0L);
            byte[] bArr = new byte[bytes.length];
            iVar.read(bArr);
            boolean equals = Arrays.equals(bytes, bArr);
            f.b("Ping response: `" + new String(bArr) + "`, pinged? " + equals);
            return equals;
        } catch (ProxyCacheException e2) {
            f.a("Error reading ping response", e2);
            return false;
        } finally {
            iVar.close();
        }
    }

    public boolean a(int i2, int i3) {
        Exception e2;
        l.a(i2 >= 1);
        l.a(i3 > 0);
        int i4 = i3;
        int i5 = 0;
        while (i5 < i2) {
            try {
            } catch (InterruptedException e3) {
                e2 = e3;
                f.a("Error pinging server due to unexpected error", e2);
            } catch (ExecutionException e4) {
                e2 = e4;
                f.a("Error pinging server due to unexpected error", e2);
            } catch (TimeoutException unused) {
                f.c("Error pinging server (attempt: " + i5 + ", timeout: " + i4 + "). ");
            }
            if (((Boolean) this.f8831a.submit(new b()).get(i4, TimeUnit.MILLISECONDS)).booleanValue()) {
                return true;
            }
            i5++;
            i4 *= 2;
        }
        String format = String.format(Locale.US, "Error pinging server (attempts: %d, max timeout: %d). If you see this message, please, report at https://github.com/danikula/AndroidVideoCache/issues/134. Default proxies are: %s", Integer.valueOf(i5), Integer.valueOf(i4 / 2), a());
        f.a(format, new ProxyCacheException(format));
        return false;
    }

    public final List<Proxy> a() {
        try {
            return ProxySelector.getDefault().select(new URI(b()));
        } catch (URISyntaxException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public boolean a(String str) {
        return "ping".equals(str);
    }

    public void a(Socket socket) throws IOException {
        OutputStream outputStream = socket.getOutputStream();
        outputStream.write("HTTP/1.1 200 OK\n\n".getBytes());
        outputStream.write("ping ok".getBytes());
    }
}
