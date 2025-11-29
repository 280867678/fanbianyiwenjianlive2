package d.d.a;

import i.c.c;
import i.c.d;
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

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Pinger.java */
/* loaded from: classes.dex */
public class n {

    /* renamed from: d  reason: collision with root package name */
    private static final c f7715d = d.a("Pinger");

    /* renamed from: e  reason: collision with root package name */
    private static final String f7716e = "ping";

    /* renamed from: f  reason: collision with root package name */
    private static final String f7717f = "ping ok";

    /* renamed from: a  reason: collision with root package name */
    private final ExecutorService f7718a = Executors.newSingleThreadExecutor();

    /* renamed from: b  reason: collision with root package name */
    private final String f7719b;

    /* renamed from: c  reason: collision with root package name */
    private final int f7720c;

    /* compiled from: Pinger.java */
    /* loaded from: classes.dex */
    private class b implements Callable<Boolean> {
        private b() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() throws Exception {
            return Boolean.valueOf(n.this.c());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public n(String str, int i2) {
        this.f7719b = (String) o.a(str);
        this.f7720c = i2;
    }

    private String b() {
        return String.format(Locale.US, "http://%s:%d/%s", this.f7719b, Integer.valueOf(this.f7720c), f7716e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c() throws q {
        k kVar = new k(b());
        try {
            byte[] bytes = f7717f.getBytes();
            kVar.a(0L);
            byte[] bArr = new byte[bytes.length];
            kVar.read(bArr);
            boolean equals = Arrays.equals(bytes, bArr);
            c cVar = f7715d;
            cVar.c("Ping response: `" + new String(bArr) + "`, pinged? " + equals);
            return equals;
        } catch (q e2) {
            f7715d.a("Error reading ping response", (Throwable) e2);
            return false;
        } finally {
            kVar.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(int i2, int i3) {
        Throwable e2;
        o.a(i2 >= 1);
        o.a(i3 > 0);
        int i4 = i3;
        int i5 = 0;
        while (i5 < i2) {
            try {
            } catch (InterruptedException e3) {
                e2 = e3;
                f7715d.a("Error pinging server due to unexpected error", e2);
            } catch (ExecutionException e4) {
                e2 = e4;
                f7715d.a("Error pinging server due to unexpected error", e2);
            } catch (TimeoutException unused) {
                c cVar = f7715d;
                cVar.d("Error pinging server (attempt: " + i5 + ", timeout: " + i4 + "). ");
            }
            if (((Boolean) this.f7718a.submit(new b()).get(i4, TimeUnit.MILLISECONDS)).booleanValue()) {
                return true;
            }
            i5++;
            i4 *= 2;
        }
        String format = String.format(Locale.US, "Error pinging server (attempts: %d, max timeout: %d). If you see this message, please, report at https://github.com/danikula/AndroidVideoCache/issues/134. Default proxies are: %s", Integer.valueOf(i5), Integer.valueOf(i4 / 2), a());
        f7715d.a(format, (Throwable) new q(format));
        return false;
    }

    private List<Proxy> a() {
        try {
            return ProxySelector.getDefault().select(new URI(b()));
        } catch (URISyntaxException e2) {
            throw new IllegalStateException(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(String str) {
        return f7716e.equals(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Socket socket) throws IOException {
        OutputStream outputStream = socket.getOutputStream();
        outputStream.write("HTTP/1.1 200 OK\n\n".getBytes());
        outputStream.write(f7717f.getBytes());
    }
}
