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
public class C1520l {

    /* renamed from: a */
    private final ExecutorService f6965a = Executors.newSingleThreadExecutor();

    /* renamed from: b */
    private final String f6966b;

    /* renamed from: c */
    private final int f6967c;

    /* renamed from: c.g.a.l$b */
    /* loaded from: classes.dex */
    private class CallableC1522b implements Callable<Boolean> {
        private CallableC1522b() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Boolean call() {
            return Boolean.valueOf(C1520l.this.m21538f());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1520l(String str, int i) {
        this.f6966b = (String) C1523m.m21532d(str);
        this.f6967c = i;
    }

    /* renamed from: b */
    private List<Proxy> m21542b() {
        try {
            return ProxySelector.getDefault().select(new URI(m21541c()));
        } catch (URISyntaxException e) {
            throw new IllegalStateException(e);
        }
    }

    /* renamed from: c */
    private String m21541c() {
        return String.format(Locale.US, "http://%s:%d/%s", this.f6966b, Integer.valueOf(this.f6967c), "ping");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public boolean m21538f() {
        C1517i c1517i = new C1517i(m21541c(), null, null);
        try {
            byte[] bytes = "ping ok".getBytes();
            c1517i.mo21507b(0L);
            byte[] bArr = new byte[bytes.length];
            c1517i.mo21508a(bArr);
            boolean equals = Arrays.equals(bytes, bArr);
            C1509f.m21594d("Ping response: `" + new String(bArr) + "`, pinged? " + equals);
            return equals;
        } catch (C1527o e) {
            C1509f.m21596b("Error reading ping response", e);
            return false;
        } finally {
            c1517i.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m21540d(String str) {
        return "ping".equals(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean m21539e(int i, int i2) {
        C1523m.m21534b(i >= 1);
        C1523m.m21534b(i2 > 0);
        int i3 = 0;
        while (i3 < i) {
            try {
            } catch (InterruptedException e) {
                e = e;
                C1509f.m21596b("Error pinging server due to unexpected error", e);
            } catch (ExecutionException e2) {
                e = e2;
                C1509f.m21596b("Error pinging server due to unexpected error", e);
            } catch (TimeoutException unused) {
                C1509f.m21592f("Error pinging server (attempt: " + i3 + ", timeout: " + i2 + "). ");
            }
            if (((Boolean) this.f6965a.submit(new CallableC1522b()).get(i2, TimeUnit.MILLISECONDS)).booleanValue()) {
                return true;
            }
            i3++;
            i2 *= 2;
        }
        String format = String.format(Locale.US, "Error pinging server (attempts: %d, max timeout: %d). If you see this message, please, report at https://github.com/danikula/AndroidVideoCache/issues/134. Default proxies are: %s", Integer.valueOf(i3), Integer.valueOf(i2 / 2), m21542b());
        C1509f.m21596b(format, new C1527o(format));
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void m21537g(Socket socket) {
        OutputStream outputStream = socket.getOutputStream();
        outputStream.write("HTTP/1.1 200 OK\n\n".getBytes());
        outputStream.write("ping ok".getBytes());
    }
}
