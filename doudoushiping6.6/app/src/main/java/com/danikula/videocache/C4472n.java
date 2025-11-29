package com.danikula.videocache;

import com.danikula.videocache.p155g.C4454d;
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
import org.slf4j.AbstractC21529c;
import org.slf4j.C21530d;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.danikula.videocache.n */
/* loaded from: classes2.dex */
public class C4472n {

    /* renamed from: a */
    private static final AbstractC21529c f13066a = C21530d.m1120a("Pinger");

    /* renamed from: b */
    private static final String f13067b = "ping";

    /* renamed from: c */
    private static final String f13068c = "ping ok";

    /* renamed from: d */
    private final ExecutorService f13069d = Executors.newSingleThreadExecutor();

    /* renamed from: e */
    private final String f13070e;

    /* renamed from: f */
    private final int f13071f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4472n(String str, int i) {
        this.f13070e = (String) C4475o.m55617a(str);
        this.f13071f = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m55624a(int i, int i2) {
        Throwable e;
        C4475o.m55615a(i >= 1);
        C4475o.m55615a(i2 > 0);
        int i3 = i2;
        int i4 = 0;
        while (i4 < i) {
            try {
            } catch (InterruptedException e2) {
                e = e2;
                f13066a.error("Error pinging server due to unexpected error", e);
            } catch (ExecutionException e3) {
                e = e3;
                f13066a.error("Error pinging server due to unexpected error", e);
            } catch (TimeoutException unused) {
                AbstractC21529c cVar = f13066a;
                cVar.warn("Error pinging server (attempt: " + i4 + ", timeout: " + i3 + "). ");
            }
            if (((Boolean) this.f13069d.submit(new CallableC4474a()).get(i3, TimeUnit.MILLISECONDS)).booleanValue()) {
                return true;
            }
            i4++;
            i3 *= 2;
        }
        String format = String.format(Locale.US, "Error pinging server (attempts: %d, max timeout: %d). If you see this message, please, report at https://github.com/danikula/AndroidVideoCache/issues/134. Default proxies are: %s", Integer.valueOf(i4), Integer.valueOf(i3 / 2), m55625a());
        f13066a.error(format, (Throwable) new ProxyCacheException(format));
        return false;
    }

    /* renamed from: a */
    private List<Proxy> m55625a() {
        try {
            return ProxySelector.getDefault().select(new URI(m55619c()));
        } catch (URISyntaxException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m55622a(String str) {
        return f13067b.equals(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m55621a(Socket socket) throws IOException {
        OutputStream outputStream = socket.getOutputStream();
        outputStream.write("HTTP/1.1 200 OK\n\n".getBytes());
        outputStream.write(f13068c.getBytes());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public boolean m55620b() throws ProxyCacheException {
        C4454d dVar = new C4454d(m55619c());
        try {
            byte[] bytes = f13068c.getBytes();
            dVar.mo55587a(0L);
            byte[] bArr = new byte[bytes.length];
            dVar.mo55586a(bArr);
            boolean equals = Arrays.equals(bytes, bArr);
            AbstractC21529c cVar = f13066a;
            cVar.info("Ping response: `" + new String(bArr) + "`, pinged? " + equals);
            return equals;
        } catch (ProxyCacheException e) {
            f13066a.error("Error reading ping response", (Throwable) e);
            return false;
        } finally {
            dVar.mo55585b();
        }
    }

    /* renamed from: c */
    private String m55619c() {
        return String.format(Locale.US, "http://%s:%d/%s", this.f13070e, Integer.valueOf(this.f13071f), f13067b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.danikula.videocache.n$a */
    /* loaded from: classes2.dex */
    public class CallableC4474a implements Callable<Boolean> {
        private CallableC4474a() {
        }

        /* renamed from: a */
        public Boolean call() throws Exception {
            return Boolean.valueOf(C4472n.this.m55620b());
        }
    }
}
