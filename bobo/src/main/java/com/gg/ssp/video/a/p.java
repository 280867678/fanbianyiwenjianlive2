package com.gg.ssp.video.a;

import android.util.Log;
import java.io.OutputStream;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.Socket;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* access modifiers changed from: package-private */
/* compiled from: Pinger */
public class p {
    public static final String a = "p";
    private final ExecutorService b = Executors.newSingleThreadExecutor();
    private final String c;
    private final int d;

    p(String str, int i) {
        this.c = (String) s.a(str);
        this.d = i;
    }

    /* access modifiers changed from: package-private */
    public boolean a(int i, int i2) {
        s.a(i >= 1);
        s.a(i2 > 0);
        int i3 = i2;
        int i4 = 0;
        while (i4 < i) {
            try {
                if (((Boolean) this.b.submit(new r(this)).get((long) i3, TimeUnit.MILLISECONDS)).booleanValue()) {
                    return true;
                }
                i4++;
                i3 *= 2;
            } catch (TimeoutException unused) {
                String str = a;
                Log.w(str, "Error pinging server (attempt: " + i4 + ", timeout: " + i3 + "). ");
            } catch (InterruptedException | ExecutionException e) {
                Log.e(a, "Error pinging server due to unexpected error", e);
            }
        }
        String format = String.format(Locale.US, "Error pinging server (attempts: %d, max timeout: %d). If you see this message, please, report at https://github.com/danikula/AndroidVideoCache/issues/134. Default proxies are: %s", Integer.valueOf(i4), Integer.valueOf(i3 / 2), a());
        Log.e(a, format, new w(format));
        return false;
    }

    private List<Proxy> a() {
        try {
            return ProxySelector.getDefault().select(new URI(c()));
        } catch (URISyntaxException e) {
            throw new IllegalStateException(e);
        }
    }

    /* access modifiers changed from: package-private */
    public boolean a(String str) {
        return "ping".equals(str);
    }

    /* access modifiers changed from: package-private */
    public void a(Socket socket) {
        OutputStream outputStream = socket.getOutputStream();
        outputStream.write("HTTP/1.1 200 OK\n\n".getBytes());
        outputStream.write("ping ok".getBytes());
    }

    /* access modifiers changed from: private */
    public boolean b() {
        m mVar = new m(c());
        try {
            byte[] bytes = "ping ok".getBytes();
            mVar.a(0);
            byte[] bArr = new byte[bytes.length];
            mVar.a(bArr);
            boolean equals = Arrays.equals(bytes, bArr);
            String str = a;
            Log.i(str, "Ping response: `" + new String(bArr) + "`, pinged? " + equals);
            return equals;
        } catch (w e) {
            Log.e(a, "Error reading ping response", e);
            return false;
        } finally {
            mVar.b();
        }
    }

    private String c() {
        return String.format(Locale.US, "http://%s:%d/%s", this.c, Integer.valueOf(this.d), "ping");
    }
}
