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

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.danikula.videocache.m */
/* loaded from: classes.dex */
public class Pinger {

    /* renamed from: a */
    private static final String f12794a = "ping";

    /* renamed from: b */
    private static final String f12795b = "ping ok";

    /* renamed from: c */
    private final ExecutorService f12796c = Executors.newSingleThreadExecutor();

    /* renamed from: d */
    private final String f12797d;

    /* renamed from: e */
    private final int f12798e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Pinger(String str, int i) {
        this.f12797d = (String) C2032n.m23962a(str);
        this.f12798e = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m23969a(int i, int i2) {
        Exception e;
        C2032n.m23960a(i >= 1);
        C2032n.m23960a(i2 > 0);
        int i3 = i2;
        int i4 = 0;
        while (i4 < i) {
            try {
            } catch (InterruptedException e2) {
                e = e2;
                HttpProxyCacheDebuger.m24026a("Error pinging server due to unexpected error", e);
            } catch (ExecutionException e3) {
                e = e3;
                HttpProxyCacheDebuger.m24026a("Error pinging server due to unexpected error", e);
            } catch (TimeoutException unused) {
                HttpProxyCacheDebuger.m24023b("Error pinging server (attempt: " + i4 + ", timeout: " + i3 + "). ");
            }
            if (((Boolean) this.f12796c.submit(new CallableC2031a()).get(i3, TimeUnit.MILLISECONDS)).booleanValue()) {
                return true;
            }
            i4++;
            i3 *= 2;
        }
        String format = String.format(Locale.US, "Error pinging server (attempts: %d, max timeout: %d). If you see this message, please, report at https://github.com/danikula/AndroidVideoCache/issues/134. Default proxies are: %s", Integer.valueOf(i4), Integer.valueOf(i3 / 2), m23970a());
        HttpProxyCacheDebuger.m24026a(format, new ProxyCacheException(format));
        return false;
    }

    /* renamed from: a */
    private List<Proxy> m23970a() {
        try {
            return ProxySelector.getDefault().select(new URI(m23964c()));
        } catch (URISyntaxException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m23967a(String str) {
        return f12794a.equals(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m23966a(Socket socket) throws IOException {
        OutputStream outputStream = socket.getOutputStream();
        outputStream.write("HTTP/1.1 200 OK\n\n".getBytes());
        outputStream.write(f12795b.getBytes());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public boolean m23965b() throws ProxyCacheException {
        HttpUrlSource kVar = new HttpUrlSource(m23964c());
        try {
            byte[] bytes = f12795b.getBytes();
            kVar.mo23933a(0L);
            byte[] bArr = new byte[bytes.length];
            kVar.mo23932a(bArr);
            boolean equals = Arrays.equals(bytes, bArr);
            HttpProxyCacheDebuger.m24027a("Ping response: `" + new String(bArr) + "`, pinged? " + equals);
            return equals;
        } catch (ProxyCacheException e) {
            HttpProxyCacheDebuger.m24026a("Error reading ping response", e);
            return false;
        } finally {
            kVar.mo23931b();
        }
    }

    /* renamed from: c */
    private String m23964c() {
        return String.format(Locale.US, "http://%s:%d/%s", this.f12797d, Integer.valueOf(this.f12798e), f12794a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pinger.java */
    /* renamed from: com.danikula.videocache.m$a */
    /* loaded from: classes.dex */
    public class CallableC2031a implements Callable<Boolean> {
        private CallableC2031a() {
        }

        /* renamed from: a */
        public Boolean call() throws Exception {
            return Boolean.valueOf(Pinger.this.m23965b());
        }
    }
}
