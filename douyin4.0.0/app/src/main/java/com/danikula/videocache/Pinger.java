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
    private static final String f14732a = "ping";

    /* renamed from: b */
    private static final String f14733b = "ping ok";

    /* renamed from: c */
    private final ExecutorService f14734c = Executors.newSingleThreadExecutor();

    /* renamed from: d */
    private final String f14735d;

    /* renamed from: e */
    private final int f14736e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Pinger(String str, int i) {
        this.f14735d = (String) C2380n.m26645a(str);
        this.f14736e = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m26652a(int i, int i2) {
        Exception e;
        C2380n.m26643a(i >= 1);
        C2380n.m26643a(i2 > 0);
        int i3 = i2;
        int i4 = 0;
        while (i4 < i) {
            try {
            } catch (InterruptedException e2) {
                e = e2;
                HttpProxyCacheDebuger.m26709a("Error pinging server due to unexpected error", e);
            } catch (ExecutionException e3) {
                e = e3;
                HttpProxyCacheDebuger.m26709a("Error pinging server due to unexpected error", e);
            } catch (TimeoutException unused) {
                HttpProxyCacheDebuger.m26706b("Error pinging server (attempt: " + i4 + ", timeout: " + i3 + "). ");
            }
            if (((Boolean) this.f14734c.submit(new CallableC2379a()).get(i3, TimeUnit.MILLISECONDS)).booleanValue()) {
                return true;
            }
            i4++;
            i3 *= 2;
        }
        String format = String.format(Locale.US, "Error pinging server (attempts: %d, max timeout: %d). If you see this message, please, report at https://github.com/danikula/AndroidVideoCache/issues/134. Default proxies are: %s", Integer.valueOf(i4), Integer.valueOf(i3 / 2), m26653a());
        HttpProxyCacheDebuger.m26709a(format, new ProxyCacheException(format));
        return false;
    }

    /* renamed from: a */
    private List<Proxy> m26653a() {
        try {
            return ProxySelector.getDefault().select(new URI(m26647c()));
        } catch (URISyntaxException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m26650a(String str) {
        return f14732a.equals(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m26649a(Socket socket) throws IOException {
        OutputStream outputStream = socket.getOutputStream();
        outputStream.write("HTTP/1.1 200 OK\n\n".getBytes());
        outputStream.write(f14733b.getBytes());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public boolean m26648b() throws ProxyCacheException {
        HttpUrlSource kVar = new HttpUrlSource(m26647c());
        try {
            byte[] bytes = f14733b.getBytes();
            kVar.mo26616a(0L);
            byte[] bArr = new byte[bytes.length];
            kVar.mo26615a(bArr);
            boolean equals = Arrays.equals(bytes, bArr);
            HttpProxyCacheDebuger.m26710a("Ping response: `" + new String(bArr) + "`, pinged? " + equals);
            return equals;
        } catch (ProxyCacheException e) {
            HttpProxyCacheDebuger.m26709a("Error reading ping response", e);
            return false;
        } finally {
            kVar.mo26614b();
        }
    }

    /* renamed from: c */
    private String m26647c() {
        return String.format(Locale.US, "http://%s:%d/%s", this.f14735d, Integer.valueOf(this.f14736e), f14732a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pinger.java */
    /* renamed from: com.danikula.videocache.m$a */
    /* loaded from: classes.dex */
    public class CallableC2379a implements Callable<Boolean> {
        private CallableC2379a() {
        }

        /* renamed from: a */
        public Boolean call() throws Exception {
            return Boolean.valueOf(Pinger.this.m26648b());
        }
    }
}
