package d.d.a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import d.d.a.w.b;
import java.io.File;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: HttpProxyCacheServerClients.java */
/* loaded from: classes.dex */
final class j {

    /* renamed from: b  reason: collision with root package name */
    private final String f7697b;

    /* renamed from: c  reason: collision with root package name */
    private volatile h f7698c;

    /* renamed from: e  reason: collision with root package name */
    private final e f7700e;

    /* renamed from: f  reason: collision with root package name */
    private final f f7701f;

    /* renamed from: a  reason: collision with root package name */
    private final AtomicInteger f7696a = new AtomicInteger(0);

    /* renamed from: d  reason: collision with root package name */
    private final List<e> f7699d = new CopyOnWriteArrayList();

    /* compiled from: HttpProxyCacheServerClients.java */
    /* loaded from: classes.dex */
    private static final class a extends Handler implements e {

        /* renamed from: a  reason: collision with root package name */
        private final String f7702a;

        /* renamed from: b  reason: collision with root package name */
        private final List<e> f7703b;

        public a(String str, List<e> list) {
            super(Looper.getMainLooper());
            this.f7702a = str;
            this.f7703b = list;
        }

        @Override // d.d.a.e
        public void a(File file, String str, int i2) {
            Message obtainMessage = obtainMessage();
            obtainMessage.arg1 = i2;
            obtainMessage.obj = file;
            sendMessage(obtainMessage);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            for (e eVar : this.f7703b) {
                eVar.a((File) message.obj, this.f7702a, message.arg1);
            }
        }
    }

    public j(String str, f fVar) {
        this.f7697b = (String) o.a(str);
        this.f7701f = (f) o.a(fVar);
        this.f7700e = new a(str, this.f7699d);
    }

    private synchronized void c() {
        if (this.f7696a.decrementAndGet() <= 0) {
            this.f7698c.a();
            this.f7698c = null;
        }
    }

    private h d() throws q {
        String str = this.f7697b;
        f fVar = this.f7701f;
        h hVar = new h(new k(str, fVar.f7668d, fVar.f7669e), new b(this.f7701f.a(this.f7697b), this.f7701f.f7667c));
        hVar.a(this.f7700e);
        return hVar;
    }

    private synchronized void e() throws q {
        this.f7698c = this.f7698c == null ? d() : this.f7698c;
    }

    public void a(g gVar, Socket socket) throws q, IOException {
        e();
        try {
            this.f7696a.incrementAndGet();
            this.f7698c.a(gVar, socket);
        } finally {
            c();
        }
    }

    public void b(e eVar) {
        this.f7699d.remove(eVar);
    }

    public void b() {
        this.f7699d.clear();
        if (this.f7698c != null) {
            this.f7698c.a((e) null);
            this.f7698c.a();
            this.f7698c = null;
        }
        this.f7696a.set(0);
    }

    public void a(e eVar) {
        this.f7699d.add(eVar);
    }

    public int a() {
        return this.f7696a.get();
    }
}
