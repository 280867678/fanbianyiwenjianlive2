package com.danikula.videocache;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.danikula.videocache.p149b.C4402b;
import com.danikula.videocache.p149b.C4403c;
import com.danikula.videocache.p150c.C4426b;
import com.danikula.videocache.p150c.C4428d;
import com.danikula.videocache.p155g.C4454d;
import java.io.File;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import p026c.p027a.C1002b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.danikula.videocache.j */
/* loaded from: classes2.dex */
public final class C4467j {

    /* renamed from: b */
    private final String f13046b;

    /* renamed from: c */
    private volatile C4457h f13047c;

    /* renamed from: e */
    private final AbstractC4442e f13049e;

    /* renamed from: f */
    private final C4445f f13050f;

    /* renamed from: g */
    private Map<String, Object> f13051g;

    /* renamed from: h */
    private String f13052h;

    /* renamed from: a */
    private final AtomicInteger f13045a = new AtomicInteger(0);

    /* renamed from: d */
    private final List<AbstractC4442e> f13048d = new CopyOnWriteArrayList();

    public C4467j(String str, C4445f fVar) {
        this.f13046b = (String) C4475o.m55617a(str);
        this.f13050f = (C4445f) C4475o.m55617a(fVar);
        this.f13049e = new HandlerC4468a(str, this.f13048d);
    }

    public C4467j(String str, C4445f fVar, Map<String, Object> map) {
        this.f13046b = (String) C4475o.m55617a(str);
        this.f13050f = (C4445f) C4475o.m55617a(fVar);
        this.f13049e = new HandlerC4468a(str, this.f13048d);
        Log.i("test", "HttpProxyCacheServerClients url :" + str + "  hlsPlayMap:" + map);
        this.f13051g = map;
    }

    public C4467j(String str, C4445f fVar, Map<String, Object> map, String str2) {
        this.f13046b = (String) C4475o.m55617a(str);
        this.f13050f = (C4445f) C4475o.m55617a(fVar);
        this.f13049e = new HandlerC4468a(str, this.f13048d);
        this.f13051g = map;
        this.f13052h = str2;
    }

    /* renamed from: a */
    public Map<String, Object> m55643a() {
        return this.f13051g;
    }

    /* renamed from: a */
    public void m55640a(Map<String, Object> map) {
        this.f13051g = map;
    }

    /* renamed from: a */
    public void m55641a(C4448g gVar, Socket socket) throws ProxyCacheException, IOException {
        m55635e();
        try {
            try {
                this.f13045a.incrementAndGet();
                this.f13047c.m55711a(gVar, socket);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            m55634f();
        }
    }

    /* renamed from: e */
    private synchronized void m55635e() throws ProxyCacheException {
        this.f13047c = this.f13047c == null ? m55636d() : this.f13047c;
    }

    /* renamed from: f */
    private synchronized void m55634f() {
        if (this.f13045a.decrementAndGet() <= 0) {
            this.f13047c.m55607b();
            this.f13047c = null;
        }
    }

    /* renamed from: a */
    public void m55642a(AbstractC4442e eVar) {
        this.f13048d.add(eVar);
    }

    /* renamed from: b */
    public void m55638b(AbstractC4442e eVar) {
        this.f13048d.remove(eVar);
    }

    /* renamed from: b */
    public void m55639b() {
        this.f13048d.clear();
        if (this.f13047c != null) {
            this.f13047c.m55713a((AbstractC4442e) null);
            this.f13047c.m55607b();
            this.f13047c = null;
        }
        this.f13045a.set(0);
    }

    /* renamed from: c */
    public int m55637c() {
        return this.f13045a.get();
    }

    /* renamed from: d */
    public C4457h m55636d() throws ProxyCacheException {
        C4426b bVar;
        C4454d dVar = new C4454d(this.f13046b, this.f13050f.f12958d, this.f13050f.f12959e);
        if (this.f13046b.trim().toLowerCase().endsWith("ts") || this.f13046b.trim().toLowerCase().endsWith(TransferTable.f7663g)) {
            C4402b c = C4403c.m55920c(this.f13051g, C4428d.m55826b(this.f13046b));
            if (c != null) {
                bVar = new C4426b(new File(this.f13050f.f12955a, C4428d.m55827a(c.f12872c, C4428d.m55824d(this.f13046b), this.f13052h)), this.f13050f.f12957c);
            } else {
                C1002b.AbstractC1005b a = C1002b.m70391a("TTT");
                a.mo70352c("url parse error hlsPlayMap:" + this.f13051g, new Object[0]);
                throw new ProxyCacheException("url parse error for HttpProxyCache");
            }
        } else {
            String str = this.f13046b;
            bVar = new C4426b(new File(this.f13050f.f12955a, C4428d.m55828a(str, C4428d.m55824d(str))), this.f13050f.f12957c);
        }
        C1002b.AbstractC1005b a2 = C1002b.m70391a("TTT");
        a2.mo70352c("FileCache:" + bVar.m55831e().getAbsolutePath(), new Object[0]);
        C4457h hVar = new C4457h(dVar, bVar, this.f13051g, this.f13050f);
        hVar.m55713a(this.f13049e);
        return hVar;
    }

    /* renamed from: com.danikula.videocache.j$a */
    /* loaded from: classes2.dex */
    private static final class HandlerC4468a extends Handler implements AbstractC4442e {

        /* renamed from: a */
        private final String f13053a;

        /* renamed from: b */
        private final List<AbstractC4442e> f13054b;

        public HandlerC4468a(String str, List<AbstractC4442e> list) {
            super(Looper.getMainLooper());
            this.f13053a = str;
            this.f13054b = list;
        }

        @Override // com.danikula.videocache.AbstractC4442e
        /* renamed from: a */
        public void mo33121a(File file, String str, int i) {
            Message obtainMessage = obtainMessage();
            obtainMessage.arg1 = i;
            obtainMessage.obj = file;
            sendMessage(obtainMessage);
        }

        @Override // com.danikula.videocache.AbstractC4442e
        /* renamed from: a */
        public void mo33128a() {
            for (AbstractC4442e eVar : this.f13054b) {
                eVar.mo33128a();
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            for (AbstractC4442e eVar : this.f13054b) {
                eVar.mo33121a((File) message.obj, this.f13053a, message.arg1);
            }
        }
    }
}
