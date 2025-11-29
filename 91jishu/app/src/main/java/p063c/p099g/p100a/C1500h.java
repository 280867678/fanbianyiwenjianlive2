package p063c.p099g.p100a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.io.File;
import java.net.Socket;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import p063c.p099g.p100a.p101t.C1518b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.g.a.h */
/* loaded from: classes.dex */
public final class C1500h {

    /* renamed from: a */
    private final AtomicInteger f6941a = new AtomicInteger(0);

    /* renamed from: b */
    private final String f6942b;

    /* renamed from: c */
    private volatile C1493e f6943c;

    /* renamed from: d */
    private final List<AbstractC1490b> f6944d;

    /* renamed from: e */
    private final AbstractC1490b f6945e;

    /* renamed from: f */
    private final C1491c f6946f;

    /* renamed from: c.g.a.h$a */
    /* loaded from: classes.dex */
    private static final class HandlerC1501a extends Handler implements AbstractC1490b {

        /* renamed from: a */
        private final String f6947a;

        /* renamed from: b */
        private final List<AbstractC1490b> f6948b;

        public HandlerC1501a(String str, List<AbstractC1490b> list) {
            super(Looper.getMainLooper());
            this.f6947a = str;
            this.f6948b = list;
        }

        @Override // p063c.p099g.p100a.AbstractC1490b
        /* renamed from: a */
        public void mo5009a(File file, String str, int i) {
            Message obtainMessage = obtainMessage();
            obtainMessage.arg1 = i;
            obtainMessage.obj = file;
            sendMessage(obtainMessage);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            for (AbstractC1490b abstractC1490b : this.f6948b) {
                abstractC1490b.mo5009a((File) message.obj, this.f6947a, message.arg1);
            }
        }
    }

    public C1500h(String str, C1491c c1491c) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.f6944d = copyOnWriteArrayList;
        this.f6942b = (String) C1508m.m20502d(str);
        this.f6946f = (C1491c) C1508m.m20502d(c1491c);
        this.f6945e = new HandlerC1501a(str, copyOnWriteArrayList);
    }

    /* renamed from: a */
    private synchronized void m20529a() {
        if (this.f6941a.decrementAndGet() <= 0) {
            this.f6943c.m20488m();
            this.f6943c = null;
        }
    }

    /* renamed from: c */
    private C1493e m20527c() {
        String str = this.f6942b;
        C1491c c1491c = this.f6946f;
        C1493e c1493e = new C1493e(new C1502i(str, c1491c.f6909d, c1491c.f6910e, c1491c.f6911f, c1491c.f6912g), new C1518b(this.f6946f.m20578a(this.f6942b), this.f6946f.f6908c));
        c1493e.m20570t(this.f6945e);
        return c1493e;
    }

    /* renamed from: g */
    private synchronized void m20523g() {
        this.f6943c = this.f6943c == null ? m20527c() : this.f6943c;
    }

    /* renamed from: b */
    public int m20528b() {
        return this.f6941a.get();
    }

    /* renamed from: d */
    public void m20526d(C1492d c1492d, Socket socket) {
        m20523g();
        try {
            this.f6941a.incrementAndGet();
            this.f6943c.m20571s(c1492d, socket);
        } finally {
            m20529a();
        }
    }

    /* renamed from: e */
    public void m20525e(AbstractC1490b abstractC1490b) {
        this.f6944d.add(abstractC1490b);
    }

    /* renamed from: f */
    public void m20524f() {
        this.f6944d.clear();
        if (this.f6943c != null) {
            this.f6943c.m20570t(null);
            this.f6943c.m20488m();
            this.f6943c = null;
        }
        this.f6941a.set(0);
    }

    /* renamed from: h */
    public void m20522h(AbstractC1490b abstractC1490b) {
        this.f6944d.remove(abstractC1490b);
    }
}
