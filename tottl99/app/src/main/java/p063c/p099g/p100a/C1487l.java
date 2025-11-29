package p063c.p099g.p100a;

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
/* renamed from: c.g.a.l */
/* loaded from: classes.dex */
public class C1487l {

    /* renamed from: a */
    private final ExecutorService f6954a = Executors.newSingleThreadExecutor();

    /* renamed from: b */
    private final String f6955b;

    /* renamed from: c */
    private final int f6956c;

    /* renamed from: c.g.a.l$b */
    /* loaded from: classes.dex */
    private class CallableC1489b implements Callable<Boolean> {
        private CallableC1489b() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Boolean call() {
            return Boolean.valueOf(C1487l.this.m7544f());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1487l(String str, int i) {
        this.f6955b = (String) C1490m.m7552d(str);
        this.f6956c = i;
    }

    /* renamed from: b */
    private List<Proxy> m7542b() {
        try {
            return ProxySelector.getDefault().select(new URI(m7543c()));
        } catch (URISyntaxException e) {
            throw new IllegalStateException(e);
        }
    }

    /* renamed from: c */
    private String m7543c() {
        return String.format(Locale.US, "http://%s:%d/%s", this.f6955b, Integer.valueOf(this.f6956c), "ping");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public boolean m7544f() {
        C1484i c1484i = new C1484i(m7543c(), null, null);
        try {
            byte[] bytes = "ping ok".getBytes();
            c1484i.mo6831b(0L);
            byte[] bArr = new byte[bytes.length];
            c1484i.mo6830a(bArr);
            boolean equals = Arrays.equals(bytes, bArr);
            C1476f.m7487d("Ping response: `" + new String(bArr) + "`, pinged? " + equals);
            return equals;
        } catch (C1494o e) {
            C1476f.m7485b("Error reading ping response", e);
            return false;
        } finally {
            c1484i.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean mo6839d(String str) {
        return "ping".equals(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean mo6840e(int i, int i2) {
        C1490m.m7550b(i >= 1);
        C1490m.m7550b(i2 > 0);
        int i3 = 0;
        while (i3 < i) {
            try {
            } catch (InterruptedException e) {
                e = e;
                C1476f.m7485b("Error pinging server due to unexpected error", e);
            } catch (ExecutionException e2) {
                e = e2;
                C1476f.m7485b("Error pinging server due to unexpected error", e);
            } catch (TimeoutException unused) {
                C1476f.m7489f("Error pinging server (attempt: " + i3 + ", timeout: " + i2 + "). ");
            }
            if (((Boolean) this.f6954a.submit(new CallableC1489b()).get(i2, TimeUnit.MILLISECONDS)).booleanValue()) {
                return true;
            }
            i3++;
            i2 *= 2;
        }
        String format = String.format(Locale.US, "Error pinging server (attempts: %d, max timeout: %d). If you see this message, please, report at https://github.com/danikula/AndroidVideoCache/issues/134. Default proxies are: %s", Integer.valueOf(i3), Integer.valueOf(i2 / 2), m7542b());
        C1476f.m7485b(format, new C1494o(format));
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void mo6841g(Socket socket) {
        OutputStream outputStream = socket.getOutputStream();
        outputStream.write("HTTP/1.1 200 OK\n\n".getBytes());
        outputStream.write("ping ok".getBytes());
    }
}
