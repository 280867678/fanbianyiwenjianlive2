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
public class C1505l {

    /* renamed from: a */
    private final ExecutorService f6960a = Executors.newSingleThreadExecutor();

    /* renamed from: b */
    private final String f6961b;

    /* renamed from: c */
    private final int f6962c;

    /* renamed from: c.g.a.l$b */
    /* loaded from: classes.dex */
    private class CallableC1507b implements Callable<Boolean> {
        private CallableC1507b() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Boolean call() {
            return Boolean.valueOf(C1505l.this.m20508f());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1505l(String str, int i) {
        this.f6961b = (String) C1508m.m20502d(str);
        this.f6962c = i;
    }

    /* renamed from: b */
    private List<Proxy> m20512b() {
        try {
            return ProxySelector.getDefault().select(new URI(m20511c()));
        } catch (URISyntaxException e) {
            throw new IllegalStateException(e);
        }
    }

    /* renamed from: c */
    private String m20511c() {
        return String.format(Locale.US, "http://%s:%d/%s", this.f6961b, Integer.valueOf(this.f6962c), "ping");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public boolean m20508f() {
        C1502i c1502i = new C1502i(m20511c(), null, null);
        try {
            byte[] bytes = "ping ok".getBytes();
            c1502i.mo20477b(0L);
            byte[] bArr = new byte[bytes.length];
            c1502i.mo20478a(bArr);
            boolean equals = Arrays.equals(bytes, bArr);
            C1494f.m20564d("Ping response: `" + new String(bArr) + "`, pinged? " + equals);
            return equals;
        } catch (C1512o e) {
            C1494f.m20566b("Error reading ping response", e);
            return false;
        } finally {
            c1502i.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m20510d(String str) {
        return "ping".equals(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean m20509e(int i, int i2) {
        C1508m.m20504b(i >= 1);
        C1508m.m20504b(i2 > 0);
        int i3 = 0;
        while (i3 < i) {
            try {
            } catch (InterruptedException e) {
                e = e;
                C1494f.m20566b("Error pinging server due to unexpected error", e);
            } catch (ExecutionException e2) {
                e = e2;
                C1494f.m20566b("Error pinging server due to unexpected error", e);
            } catch (TimeoutException unused) {
                C1494f.m20562f("Error pinging server (attempt: " + i3 + ", timeout: " + i2 + "). ");
            }
            if (((Boolean) this.f6960a.submit(new CallableC1507b()).get(i2, TimeUnit.MILLISECONDS)).booleanValue()) {
                return true;
            }
            i3++;
            i2 *= 2;
        }
        String format = String.format(Locale.US, "Error pinging server (attempts: %d, max timeout: %d). If you see this message, please, report at https://github.com/danikula/AndroidVideoCache/issues/134. Default proxies are: %s", Integer.valueOf(i3), Integer.valueOf(i2 / 2), m20512b());
        C1494f.m20566b(format, new C1512o(format));
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void m20507g(Socket socket) {
        OutputStream outputStream = socket.getOutputStream();
        outputStream.write("HTTP/1.1 200 OK\n\n".getBytes());
        outputStream.write("ping ok".getBytes());
    }
}
