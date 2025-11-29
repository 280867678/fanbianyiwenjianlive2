package p067e.p157g.p158a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.danikula.videocache.ProxyCacheException;
import java.io.File;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import p067e.p157g.p158a.p159r.FileCache;

/* renamed from: e.g.a.h */
/* loaded from: classes.dex */
public final class HttpProxyCacheServerClients {

    /* renamed from: b */
    public final String f13296b;

    /* renamed from: c */
    public volatile HttpProxyCache f13297c;

    /* renamed from: e */
    public final CacheListener f13299e;

    /* renamed from: f */
    public final C4335c f13300f;

    /* renamed from: a */
    public final AtomicInteger f13295a = new AtomicInteger(0);

    /* renamed from: d */
    public final List<CacheListener> f13298d = new CopyOnWriteArrayList();

    /* compiled from: HttpProxyCacheServerClients.java */
    /* renamed from: e.g.a.h$a */
    /* loaded from: classes.dex */
    public static final class HandlerC4340a extends Handler implements CacheListener {

        /* renamed from: b */
        public final String f13301b;

        /* renamed from: c */
        public final List<CacheListener> f13302c;

        public HandlerC4340a(String str, List<CacheListener> list) {
            super(Looper.getMainLooper());
            this.f13301b = str;
            this.f13302c = list;
        }

        @Override // p067e.p157g.p158a.CacheListener
        /* renamed from: a */
        public void mo4678a(File file, String str, int i) {
            Message obtainMessage = obtainMessage();
            obtainMessage.arg1 = i;
            obtainMessage.obj = file;
            sendMessage(obtainMessage);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            for (CacheListener bVar : this.f13302c) {
                bVar.mo4678a((File) message.obj, this.f13301b, message.arg1);
            }
        }
    }

    public HttpProxyCacheServerClients(String str, C4335c cVar) {
        Preconditions.m8905a(str);
        this.f13296b = str;
        Preconditions.m8905a(cVar);
        this.f13300f = cVar;
        this.f13299e = new HandlerC4340a(str, this.f13298d);
    }

    /* renamed from: a */
    public void m8926a(GetRequest dVar, Socket socket) throws ProxyCacheException, IOException {
        m8921e();
        try {
            this.f13295a.incrementAndGet();
            this.f13297c.m8966a(dVar, socket);
        } finally {
            m8928a();
        }
    }

    /* renamed from: b */
    public void m8924b(CacheListener bVar) {
        this.f13298d.remove(bVar);
    }

    /* renamed from: c */
    public final HttpProxyCache m8923c() throws ProxyCacheException {
        String str = this.f13296b;
        C4335c cVar = this.f13300f;
        HttpProxyCache eVar = new HttpProxyCache(new HttpUrlSource(str, cVar.f13267d, cVar.f13268e), new FileCache(this.f13300f.m8972a(this.f13296b), this.f13300f.f13266c));
        eVar.m8968a(this.f13299e);
        return eVar;
    }

    /* renamed from: d */
    public void m8922d() {
        this.f13298d.clear();
        if (this.f13297c != null) {
            this.f13297c.m8968a((CacheListener) null);
            this.f13297c.m8888g();
            this.f13297c = null;
        }
        this.f13295a.set(0);
    }

    /* renamed from: e */
    public final synchronized void m8921e() throws ProxyCacheException {
        this.f13297c = this.f13297c == null ? m8923c() : this.f13297c;
    }

    /* renamed from: b */
    public int m8925b() {
        return this.f13295a.get();
    }

    /* renamed from: a */
    public final synchronized void m8928a() {
        if (this.f13295a.decrementAndGet() <= 0) {
            this.f13297c.m8888g();
            this.f13297c = null;
        }
    }

    /* renamed from: a */
    public void m8927a(CacheListener bVar) {
        this.f13298d.add(bVar);
    }
}
