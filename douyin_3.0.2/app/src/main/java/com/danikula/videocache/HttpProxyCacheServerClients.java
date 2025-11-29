package com.danikula.videocache;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.danikula.videocache.p152a.FileCache;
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
    private final String f12777b;

    /* renamed from: c */
    private volatile HttpProxyCache f12778c;

    /* renamed from: e */
    private final CacheListener f12780e;

    /* renamed from: f */
    private final Config f12781f;

    /* renamed from: a */
    private final AtomicInteger f12776a = new AtomicInteger(0);

    /* renamed from: d */
    private final List<CacheListener> f12779d = new CopyOnWriteArrayList();

    public HttpProxyCacheServerClients(String str, Config eVar) {
        this.f12777b = (String) C2032n.m23962a(str);
        this.f12781f = (Config) C2032n.m23962a(eVar);
        this.f12780e = new HandlerC2029a(str, this.f12779d);
    }

    /* renamed from: a */
    public void m23984a(GetRequest fVar, Socket socket) throws ProxyCacheException, IOException {
        m23981c();
        try {
            this.f12776a.incrementAndGet();
            this.f12778c.m24034a(fVar, socket);
        } finally {
            m23980d();
        }
    }

    /* renamed from: c */
    private synchronized void m23981c() throws ProxyCacheException {
        this.f12778c = this.f12778c == null ? m23979e() : this.f12778c;
    }

    /* renamed from: d */
    private synchronized void m23980d() {
        if (this.f12776a.decrementAndGet() <= 0) {
            this.f12778c.m23957a();
            this.f12778c = null;
        }
    }

    /* renamed from: a */
    public void m23985a(CacheListener dVar) {
        this.f12779d.add(dVar);
    }

    /* renamed from: b */
    public void m23982b(CacheListener dVar) {
        this.f12779d.remove(dVar);
    }

    /* renamed from: a */
    public void m23986a() {
        this.f12779d.clear();
        if (this.f12778c != null) {
            this.f12778c.m24036a((CacheListener) null);
            this.f12778c.m23957a();
            this.f12778c = null;
        }
        this.f12776a.set(0);
    }

    /* renamed from: b */
    public int m23983b() {
        return this.f12776a.get();
    }

    /* renamed from: e */
    private HttpProxyCache m23979e() throws ProxyCacheException {
        HttpProxyCache gVar = new HttpProxyCache(new HttpUrlSource(this.f12777b, this.f12781f.f12744d, this.f12781f.f12745e), new FileCache(this.f12781f.m24040a(this.f12777b), this.f12781f.f12743c));
        gVar.m24036a(this.f12780e);
        return gVar;
    }

    /* compiled from: HttpProxyCacheServerClients.java */
    /* renamed from: com.danikula.videocache.j$a */
    /* loaded from: classes.dex */
    private static final class HandlerC2029a extends Handler implements CacheListener {

        /* renamed from: a */
        private final String f12782a;

        /* renamed from: b */
        private final List<CacheListener> f12783b;

        public HandlerC2029a(String str, List<CacheListener> list) {
            super(Looper.getMainLooper());
            this.f12782a = str;
            this.f12783b = list;
        }

        @Override // com.danikula.videocache.CacheListener
        /* renamed from: a */
        public void mo5721a(File file, String str, int i) {
            Message obtainMessage = obtainMessage();
            obtainMessage.arg1 = i;
            obtainMessage.obj = file;
            sendMessage(obtainMessage);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            for (CacheListener dVar : this.f12783b) {
                dVar.mo5721a((File) message.obj, this.f12782a, message.arg1);
            }
        }
    }
}
