package tencent.p306j3;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
import java.io.BufferedOutputStream;
import java.lang.Thread;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import tencent.p306j3.ProxyCache;
import tencent.p337k3.FileCache;
import tencent.p583s1.outline;

/* renamed from: tencent.j3.e */
/* loaded from: classes.dex */
public class HttpProxyCache extends ProxyCache {

    /* renamed from: i */
    public final HttpUrlSource f11375i;

    /* renamed from: j */
    public final FileCache f11376j;

    /* renamed from: k */
    public CacheListener f11377k;

    public HttpProxyCache(HttpUrlSource iVar, FileCache bVar) {
        super(iVar, bVar);
        this.f11376j = bVar;
        this.f11375i = iVar;
    }

    @Override // tencent.p306j3.ProxyCache
    /* renamed from: d */
    public void mo7865d(int i) {
        CacheListener bVar = this.f11377k;
        if (bVar != null) {
            bVar.mo1741a(this.f11376j.f12377b, this.f11375i.f11400e.f11418a, i);
        }
    }

    /* renamed from: g */
    public final String m7887g(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    /* renamed from: h */
    public void m7886h(GetRequest dVar, Socket socket) {
        String str;
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(socket.getOutputStream());
        HttpUrlSource iVar = this.f11375i;
        synchronized (iVar) {
            if (TextUtils.isEmpty(iVar.f11400e.f11420c)) {
                iVar.m7872c();
            }
            str = iVar.f11400e.f11420c;
        }
        boolean z = !TextUtils.isEmpty(str);
        long b = this.f11376j.mo7510d() ? this.f11376j.mo7512b() : this.f11375i.length();
        boolean z2 = b >= 0;
        boolean z3 = dVar.f11374c;
        long j = z3 ? b - dVar.f11373b : b;
        boolean z4 = z2 && z3;
        StringBuilder sb = new StringBuilder();
        sb.append(dVar.f11374c ? "HTTP/1.1 206 PARTIAL CONTENT\n" : "HTTP/1.1 200 OK\n");
        sb.append("Accept-Ranges: bytes\n");
        sb.append(z2 ? m7887g("Content-Length: %d\n", Long.valueOf(j)) : "");
        sb.append(z4 ? m7887g("Content-Range: bytes %d-%d/%d\n", Long.valueOf(dVar.f11373b), Long.valueOf(b - 1), Long.valueOf(b)) : "");
        bufferedOutputStream.write(outline.m3653M(sb, z ? m7887g("Content-Type: %s\n", str) : "", "\n").getBytes(StandardCharsets.UTF_8));
        long j2 = dVar.f11373b;
        long length = this.f11375i.length();
        if (!((length > 0L ? 1 : (length == 0L ? 0 : -1)) > 0) || !dVar.f11374c || ((float) dVar.f11373b) <= (((float) length) * 0.2f) + ((float) this.f11376j.mo7512b())) {
            byte[] bArr = new byte[RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST];
            while (true) {
                if (j2 >= 0) {
                    while (!this.f11411b.mo7510d() && this.f11411b.mo7512b() < ((long) RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST) + j2 && !this.f11416g) {
                        synchronized (this) {
                            boolean z5 = (this.f11415f == null || this.f11415f.getState() == Thread.State.TERMINATED) ? false : true;
                            if (!this.f11416g && !this.f11411b.mo7510d() && !z5) {
                                this.f11415f = new Thread(new ProxyCache.RunnableC2573b(null), "Source reader for " + this.f11410a);
                                this.f11415f.start();
                            }
                        }
                        synchronized (this.f11412c) {
                            try {
                                this.f11412c.wait(1000L);
                            } catch (InterruptedException e) {
                                throw new ProxyCacheException("Waiting source data is interrupted!", e);
                            }
                        }
                        int i = this.f11414e.get();
                        if (i >= 1) {
                            this.f11414e.set(0);
                            throw new ProxyCacheException(outline.m3591y("Error reading source ", i, " times"));
                        }
                    }
                    int e2 = this.f11411b.mo7509e(bArr, j2, RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
                    if (this.f11411b.mo7510d() && this.f11417h != 100) {
                        this.f11417h = 100;
                        mo7865d(100);
                    }
                    if (e2 != -1) {
                        bufferedOutputStream.write(bArr, 0, e2);
                        j2 += e2;
                    } else {
                        bufferedOutputStream.flush();
                        return;
                    }
                } else {
                    throw new IllegalArgumentException("Data offset must be positive!");
                }
            }
        } else {
            HttpUrlSource iVar2 = new HttpUrlSource(this.f11375i);
            try {
                iVar2.mo7859b((int) j2);
                byte[] bArr2 = new byte[RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST];
                while (true) {
                    int a = iVar2.mo7860a(bArr2);
                    if (a != -1) {
                        bufferedOutputStream.write(bArr2, 0, a);
                    } else {
                        bufferedOutputStream.flush();
                        return;
                    }
                }
            } finally {
                iVar2.close();
            }
        }
    }
}
