package com.danikula.videocache;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.danikula.videocache.file.FileCache;
import java.io.File;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class HttpProxyCacheServerClients {

    /* renamed from: b */
    public final String f12575b;

    /* renamed from: d */
    public final CacheListener f12577d;

    /* renamed from: e */
    public final Config f12578e;

    /* renamed from: f */
    public volatile HttpProxyCache f12579f;

    /* renamed from: a */
    public final AtomicInteger f12574a = new AtomicInteger(0);

    /* renamed from: c */
    public final List<CacheListener> f12576c = new CopyOnWriteArrayList();

    /* loaded from: classes.dex */
    private static final class UiListenerHandler extends Handler implements CacheListener {

        /* renamed from: a */
        public final String f12580a;

        /* renamed from: b */
        public final List<CacheListener> f12581b;

        public UiListenerHandler(String str, List<CacheListener> list) {
            super(Looper.getMainLooper());
            this.f12580a = str;
            this.f12581b = list;
        }

        @Override // com.danikula.videocache.CacheListener
        /* renamed from: a */
        public void mo8428a(File file, String str, int i) {
            Message obtainMessage = obtainMessage();
            obtainMessage.arg1 = i;
            obtainMessage.obj = file;
            sendMessage(obtainMessage);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            for (CacheListener cacheListener : this.f12581b) {
                cacheListener.mo8428a((File) message.obj, this.f12580a, message.arg1);
            }
        }
    }

    public HttpProxyCacheServerClients(String str, Config config) {
        Preconditions.m31714a(str);
        this.f12575b = str;
        Preconditions.m31714a(config);
        this.f12578e = config;
        this.f12577d = new UiListenerHandler(str, this.f12576c);
    }

    /* renamed from: a */
    public void m31735a(GetRequest getRequest, Socket socket) throws ProxyCacheException, IOException {
        m31730e();
        try {
            this.f12574a.incrementAndGet();
            this.f12579f.m31780a(getRequest, socket);
        } finally {
            m31737a();
        }
    }

    /* renamed from: b */
    public void m31733b(CacheListener cacheListener) {
        this.f12576c.remove(cacheListener);
    }

    /* renamed from: c */
    public final HttpProxyCache m31732c() throws ProxyCacheException {
        String str = this.f12575b;
        Config config = this.f12578e;
        HttpProxyCache httpProxyCache = new HttpProxyCache(new HttpUrlSource(str, config.f12544d, config.f12545e, config.f12546f, config.f12547g), new FileCache(this.f12578e.m31786a(this.f12575b), this.f12578e.f12543c));
        httpProxyCache.m31782a(this.f12577d);
        return httpProxyCache;
    }

    /* renamed from: d */
    public void m31731d() {
        this.f12576c.clear();
        if (this.f12579f != null) {
            this.f12579f.m31782a((CacheListener) null);
            this.f12579f.m31697g();
            this.f12579f = null;
        }
        this.f12574a.set(0);
    }

    /* renamed from: e */
    public final synchronized void m31730e() throws ProxyCacheException {
        this.f12579f = this.f12579f == null ? m31732c() : this.f12579f;
    }

    /* renamed from: b */
    public int m31734b() {
        return this.f12574a.get();
    }

    /* renamed from: a */
    public final synchronized void m31737a() {
        if (this.f12574a.decrementAndGet() <= 0) {
            this.f12579f.m31697g();
            this.f12579f = null;
        }
    }

    /* renamed from: a */
    public void m31736a(CacheListener cacheListener) {
        this.f12576c.add(cacheListener);
    }
}
