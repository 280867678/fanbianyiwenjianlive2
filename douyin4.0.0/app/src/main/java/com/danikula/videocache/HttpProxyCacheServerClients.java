package com.danikula.videocache;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.danikula.videocache.p171a.FileCache;
import java.io.File;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.danikula.videocache.j */
/* loaded from: classes.dex */
public final class HttpProxyCacheServerClients {

    /* renamed from: b */
    private final String f14715b;

    /* renamed from: c */
    private volatile HttpProxyCache f14716c;

    /* renamed from: e */
    private final CacheListener f14718e;

    /* renamed from: f */
    private final Config f14719f;

    /* renamed from: a */
    private final AtomicInteger f14714a = new AtomicInteger(0);

    /* renamed from: d */
    private final List<CacheListener> f14717d = new CopyOnWriteArrayList();

    public HttpProxyCacheServerClients(String str, Config eVar) {
        this.f14715b = (String) C2380n.m26645a(str);
        this.f14719f = (Config) C2380n.m26645a(eVar);
        this.f14718e = new HandlerC2377a(str, this.f14717d);
    }

    /* renamed from: a */
    public void m26667a(GetRequest fVar, Socket socket) throws ProxyCacheException, IOException {
        m26664c();
        try {
            this.f14714a.incrementAndGet();
            this.f14716c.m26717a(fVar, socket);
        } finally {
            m26663d();
        }
    }

    /* renamed from: c */
    private synchronized void m26664c() throws ProxyCacheException {
        this.f14716c = this.f14716c == null ? m26662e() : this.f14716c;
    }

    /* renamed from: d */
    private synchronized void m26663d() {
        if (this.f14714a.decrementAndGet() <= 0) {
            this.f14716c.m26640a();
            this.f14716c = null;
        }
    }

    /* renamed from: a */
    public void m26668a(CacheListener dVar) {
        this.f14717d.add(dVar);
    }

    /* renamed from: b */
    public void m26665b(CacheListener dVar) {
        this.f14717d.remove(dVar);
    }

    /* renamed from: a */
    public void m26669a() {
        this.f14717d.clear();
        if (this.f14716c != null) {
            this.f14716c.m26719a((CacheListener) null);
            this.f14716c.m26640a();
            this.f14716c = null;
        }
        this.f14714a.set(0);
    }

    /* renamed from: b */
    public int m26666b() {
        return this.f14714a.get();
    }

    /* renamed from: e */
    private HttpProxyCache m26662e() throws ProxyCacheException {
        HttpProxyCache gVar = new HttpProxyCache(new HttpUrlSource(this.f14715b, this.f14719f.f14682d, this.f14719f.f14683e), new FileCache(this.f14719f.m26723a(this.f14715b), this.f14719f.f14681c));
        gVar.m26719a(this.f14718e);
        return gVar;
    }

    /* compiled from: HttpProxyCacheServerClients.java */
    /* renamed from: com.danikula.videocache.j$a */
    /* loaded from: classes.dex */
    private static final class HandlerC2377a extends Handler implements CacheListener {

        /* renamed from: a */
        private final String f14720a;

        /* renamed from: b */
        private final List<CacheListener> f14721b;

        public HandlerC2377a(String str, List<CacheListener> list) {
            super(Looper.getMainLooper());
            this.f14720a = str;
            this.f14721b = list;
        }

        @Override // com.danikula.videocache.CacheListener
        /* renamed from: a */
        public void mo5642a(File file, String str, int i) {
            Message obtainMessage = obtainMessage();
            obtainMessage.arg1 = i;
            obtainMessage.obj = file;
            sendMessage(obtainMessage);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            for (CacheListener dVar : this.f14721b) {
                dVar.mo5642a((File) message.obj, this.f14720a, message.arg1);
            }
        }
    }
}
