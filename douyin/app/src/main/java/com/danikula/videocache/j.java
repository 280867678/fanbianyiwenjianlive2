package com.danikula.videocache;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.danikula.videocache.t.b;
import java.io.File;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: HttpProxyCacheServerClients.java */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: b  reason: collision with root package name */
    private final String f4349b;

    /* renamed from: c  reason: collision with root package name */
    private volatile g f4350c;
    private final d e;
    private final e f;

    /* renamed from: a  reason: collision with root package name */
    private final AtomicInteger f4348a = new AtomicInteger(0);

    /* renamed from: d  reason: collision with root package name */
    private final List<d> f4351d = new CopyOnWriteArrayList();

    /* compiled from: HttpProxyCacheServerClients.java */
    /* loaded from: classes.dex */
    private static final class a extends Handler implements d {
        private final String o0;
        private final List<d> p0;

        public a(String str, List<d> list) {
            super(Looper.getMainLooper());
            this.o0 = str;
            this.p0 = list;
        }

        @Override // com.danikula.videocache.d
        public void a(File file, String str, int i) {
            Message obtainMessage = obtainMessage();
            obtainMessage.arg1 = i;
            obtainMessage.obj = file;
            sendMessage(obtainMessage);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            for (d dVar : this.p0) {
                dVar.a((File) message.obj, this.o0, message.arg1);
            }
        }
    }

    public j(String str, e eVar) {
        this.f4349b = (String) n.a(str);
        this.f = (e) n.a(eVar);
        this.e = new a(str, this.f4351d);
    }

    private synchronized void c() {
        if (this.f4348a.decrementAndGet() <= 0) {
            this.f4350c.a();
            this.f4350c = null;
        }
    }

    private g d() throws ProxyCacheException {
        String str = this.f4349b;
        e eVar = this.f;
        g gVar = new g(new k(str, eVar.f4333d, eVar.e), new b(this.f.a(this.f4349b), this.f.f4332c));
        gVar.a(this.e);
        return gVar;
    }

    private synchronized void e() throws ProxyCacheException {
        this.f4350c = this.f4350c == null ? d() : this.f4350c;
    }

    public void a(f fVar, Socket socket) throws ProxyCacheException, IOException {
        e();
        try {
            this.f4348a.incrementAndGet();
            this.f4350c.a(fVar, socket);
        } finally {
            c();
        }
    }

    public void b(d dVar) {
        this.f4351d.remove(dVar);
    }

    public void b() {
        this.f4351d.clear();
        if (this.f4350c != null) {
            this.f4350c.a((d) null);
            this.f4350c.a();
            this.f4350c = null;
        }
        this.f4348a.set(0);
    }

    public void a(d dVar) {
        this.f4351d.add(dVar);
    }

    public int a() {
        return this.f4348a.get();
    }
}
