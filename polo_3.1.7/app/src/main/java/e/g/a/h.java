package e.g.a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.danikula.videocache.ProxyCacheException;
import e.g.a.r.b;
import java.io.File;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: HttpProxyCacheServerClients.java */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: b  reason: collision with root package name */
    public final String f8815b;

    /* renamed from: c  reason: collision with root package name */
    public volatile e f8816c;

    /* renamed from: e  reason: collision with root package name */
    public final b f8818e;

    /* renamed from: f  reason: collision with root package name */
    public final c f8819f;

    /* renamed from: a  reason: collision with root package name */
    public final AtomicInteger f8814a = new AtomicInteger(0);

    /* renamed from: d  reason: collision with root package name */
    public final List<b> f8817d = new CopyOnWriteArrayList();

    /* compiled from: HttpProxyCacheServerClients.java */
    /* loaded from: classes.dex */
    public static final class a extends Handler implements b {

        /* renamed from: b  reason: collision with root package name */
        public final String f8820b;

        /* renamed from: c  reason: collision with root package name */
        public final List<b> f8821c;

        public a(String str, List<b> list) {
            super(Looper.getMainLooper());
            this.f8820b = str;
            this.f8821c = list;
        }

        @Override // e.g.a.b
        public void a(File file, String str, int i2) {
            Message obtainMessage = obtainMessage();
            obtainMessage.arg1 = i2;
            obtainMessage.obj = file;
            sendMessage(obtainMessage);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            for (b bVar : this.f8821c) {
                bVar.a((File) message.obj, this.f8820b, message.arg1);
            }
        }
    }

    public h(String str, c cVar) {
        l.a(str);
        this.f8815b = str;
        l.a(cVar);
        this.f8819f = cVar;
        this.f8818e = new a(str, this.f8817d);
    }

    public void a(d dVar, Socket socket) throws ProxyCacheException, IOException {
        e();
        try {
            this.f8814a.incrementAndGet();
            this.f8816c.a(dVar, socket);
        } finally {
            a();
        }
    }

    public void b(b bVar) {
        this.f8817d.remove(bVar);
    }

    public final e c() throws ProxyCacheException {
        String str = this.f8815b;
        c cVar = this.f8819f;
        e eVar = new e(new i(str, cVar.f8788d, cVar.f8789e), new b(this.f8819f.a(this.f8815b), this.f8819f.f8787c));
        eVar.a(this.f8818e);
        return eVar;
    }

    public void d() {
        this.f8817d.clear();
        if (this.f8816c != null) {
            this.f8816c.a((b) null);
            this.f8816c.g();
            this.f8816c = null;
        }
        this.f8814a.set(0);
    }

    public final synchronized void e() throws ProxyCacheException {
        this.f8816c = this.f8816c == null ? c() : this.f8816c;
    }

    public int b() {
        return this.f8814a.get();
    }

    public final synchronized void a() {
        if (this.f8814a.decrementAndGet() <= 0) {
            this.f8816c.g();
            this.f8816c = null;
        }
    }

    public void a(b bVar) {
        this.f8817d.add(bVar);
    }
}
