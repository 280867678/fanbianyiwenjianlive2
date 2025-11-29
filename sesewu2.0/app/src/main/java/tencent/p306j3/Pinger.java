package tencent.p306j3;

import java.io.OutputStream;
import java.net.Socket;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import tencent.p368l3.EmptyHeadersInjector;
import tencent.p399m3.NoSourceInfoStorage;

/* renamed from: tencent.j3.l */
/* loaded from: classes.dex */
public class Pinger {

    /* renamed from: a */
    public final ExecutorService f11407a = Executors.newSingleThreadExecutor();

    /* renamed from: b */
    public final String f11408b;

    /* renamed from: c */
    public final int f11409c;

    /* compiled from: Pinger.java */
    /* renamed from: tencent.j3.l$b */
    /* loaded from: classes.dex */
    public class CallableC2571b implements Callable<Boolean> {
        public CallableC2571b(C2570a aVar) {
        }

        /* JADX WARN: Finally extract failed */
        @Override // java.util.concurrent.Callable
        public Boolean call() {
            boolean z;
            HttpUrlSource iVar = new HttpUrlSource(Pinger.this.m7870a(), new NoSourceInfoStorage(), new EmptyHeadersInjector(), null, null);
            try {
                try {
                    byte[] bytes = "ping ok".getBytes();
                    iVar.mo7859b(0L);
                    byte[] bArr = new byte[bytes.length];
                    iVar.mo7860a(bArr);
                    z = Arrays.equals(bytes, bArr);
                    HttpProxyCacheDebuger.m7884b("Ping response: `" + new String(bArr) + "`, pinged? " + z);
                } catch (ProxyCacheException e) {
                    HttpProxyCacheDebuger.m7885a("Error reading ping response", e);
                    z = false;
                }
                iVar.close();
                return Boolean.valueOf(z);
            } catch (Throwable th) {
                iVar.close();
                throw th;
            }
        }
    }

    public Pinger(String str, int i) {
        this.f11408b = str;
        this.f11409c = i;
    }

    /* renamed from: a */
    public final String m7870a() {
        return String.format(Locale.US, "http://%s:%d/%s", this.f11408b, Integer.valueOf(this.f11409c), "ping");
    }

    /* renamed from: b */
    public void m7869b(Socket socket) {
        OutputStream outputStream = socket.getOutputStream();
        outputStream.write("HTTP/1.1 200 OK\n\n".getBytes());
        outputStream.write("ping ok".getBytes());
    }
}
