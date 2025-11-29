package com.danikula.videocache;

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

/* loaded from: classes.dex */
public class Pinger {

    /* renamed from: a */
    public final ExecutorService f12593a = Executors.newSingleThreadExecutor();

    /* renamed from: b */
    public final String f12594b;

    /* renamed from: c */
    public final int f12595c;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class PingCallable implements Callable<Boolean> {
        public PingCallable() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() throws Exception {
            return Boolean.valueOf(Pinger.this.m31715c());
        }
    }

    public Pinger(String str, int i) {
        Preconditions.m31714a(str);
        this.f12594b = str;
        this.f12595c = i;
    }

    /* renamed from: b */
    public final String m31716b() {
        return String.format(Locale.US, "http://%s:%d/%s", this.f12594b, Integer.valueOf(this.f12595c), "ping");
    }

    /* renamed from: c */
    public final boolean m31715c() throws ProxyCacheException {
        HttpUrlSource httpUrlSource = new HttpUrlSource(m31716b(), null, null);
        try {
            byte[] bytes = "ping ok".getBytes();
            httpUrlSource.mo31687a(0L);
            byte[] bArr = new byte[bytes.length];
            httpUrlSource.read(bArr);
            boolean equals = Arrays.equals(bytes, bArr);
            HttpProxyCacheDebuger.m31772b("Ping response: `" + new String(bArr) + "`, pinged? " + equals);
            return equals;
        } catch (ProxyCacheException e) {
            HttpProxyCacheDebuger.m31774a("Error reading ping response", e);
            return false;
        } finally {
            httpUrlSource.close();
        }
    }

    /* renamed from: a */
    public boolean m31720a(int i, int i2) {
        Exception e;
        Preconditions.m31712a(i >= 1);
        Preconditions.m31712a(i2 > 0);
        int i3 = i2;
        int i4 = 0;
        while (i4 < i) {
            try {
            } catch (InterruptedException e2) {
                e = e2;
                HttpProxyCacheDebuger.m31774a("Error pinging server due to unexpected error", e);
            } catch (ExecutionException e3) {
                e = e3;
                HttpProxyCacheDebuger.m31774a("Error pinging server due to unexpected error", e);
            } catch (TimeoutException unused) {
                HttpProxyCacheDebuger.m31770c("Error pinging server (attempt: " + i4 + ", timeout: " + i3 + "). ");
            }
            if (((Boolean) this.f12593a.submit(new PingCallable()).get(i3, TimeUnit.MILLISECONDS)).booleanValue()) {
                return true;
            }
            i4++;
            i3 *= 2;
        }
        String format = String.format(Locale.US, "Error pinging server (attempts: %d, max timeout: %d). If you see this message, please, report at https://github.com/danikula/AndroidVideoCache/issues/134. Default proxies are: %s", Integer.valueOf(i4), Integer.valueOf(i3 / 2), m31721a());
        HttpProxyCacheDebuger.m31774a(format, new ProxyCacheException(format));
        return false;
    }

    /* renamed from: a */
    public final List<Proxy> m31721a() {
        try {
            return ProxySelector.getDefault().select(new URI(m31716b()));
        } catch (URISyntaxException e) {
            throw new IllegalStateException(e);
        }
    }

    /* renamed from: a */
    public boolean m31718a(String str) {
        return "ping".equals(str);
    }

    /* renamed from: a */
    public void m31717a(Socket socket) throws IOException {
        OutputStream outputStream = socket.getOutputStream();
        outputStream.write("HTTP/1.1 200 OK\n\n".getBytes());
        outputStream.write("ping ok".getBytes());
    }
}
