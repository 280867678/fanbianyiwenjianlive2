package tencent.p306j3;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.io.File;
import java.net.Socket;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p337k3.FileCache;

/* renamed from: tencent.j3.h */
/* loaded from: classes.dex */
public final class HttpProxyCacheServerClients {

    /* renamed from: a */
    public final AtomicInteger f11388a = new AtomicInteger(0);

    /* renamed from: b */
    public final String f11389b;

    /* renamed from: c */
    public final List<CacheListener> f11390c;

    /* renamed from: d */
    public final CacheListener f11391d;

    /* renamed from: e */
    public final Config f11392e;

    /* renamed from: f */
    public volatile HttpProxyCache f11393f;

    /* compiled from: HttpProxyCacheServerClients.java */
    /* renamed from: tencent.j3.h$a */
    /* loaded from: classes.dex */
    public static final class HandlerC2569a extends Handler implements CacheListener {

        /* renamed from: a */
        public final String f11394a;

        /* renamed from: b */
        public final List<CacheListener> f11395b;

        public HandlerC2569a(String str, List<CacheListener> list) {
            super(Looper.getMainLooper());
            this.f11394a = str;
            this.f11395b = list;
        }

        @Override // tencent.p306j3.CacheListener
        /* renamed from: a */
        public void mo1741a(File file, String str, int i) {
            Message obtainMessage = obtainMessage();
            obtainMessage.arg1 = i;
            obtainMessage.obj = file;
            sendMessage(obtainMessage);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            for (CacheListener bVar : this.f11395b) {
                bVar.mo1741a((File) message.obj, this.f11394a, message.arg1);
            }
        }
    }

    public HttpProxyCacheServerClients(String str, Config cVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.f11390c = copyOnWriteArrayList;
        Objects.requireNonNull(str);
        this.f11389b = str;
        Objects.requireNonNull(cVar);
        this.f11392e = cVar;
        this.f11391d = new HandlerC2569a(str, copyOnWriteArrayList);
    }

    /* renamed from: a */
    public final synchronized void m7875a() {
        if (this.f11388a.decrementAndGet() <= 0) {
            this.f11393f.m7863f();
            this.f11393f = null;
        }
    }

    /* renamed from: b */
    public final HttpProxyCache m7874b() {
        String str = this.f11389b;
        Config cVar = this.f11392e;
        HttpUrlSource iVar = new HttpUrlSource(str, cVar.f11366d, cVar.f11367e, cVar.f11368f, cVar.f11369g);
        Config cVar2 = this.f11392e;
        HttpProxyCache eVar = new HttpProxyCache(iVar, new FileCache(new File(cVar2.f11363a, cVar2.f11364b.mo7507a(this.f11389b)), this.f11392e.f11365c));
        eVar.f11377k = this.f11391d;
        return eVar;
    }

    /* renamed from: c */
    public void m7873c(GetRequest dVar, Socket socket) {
        synchronized (this) {
            this.f11393f = this.f11393f == null ? m7874b() : this.f11393f;
        }
        try {
            this.f11388a.incrementAndGet();
            this.f11393f.m7886h(dVar, socket);
        } finally {
            m7875a();
        }
    }
}
