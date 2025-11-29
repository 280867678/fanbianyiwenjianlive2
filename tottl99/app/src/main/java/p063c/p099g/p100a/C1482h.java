package p063c.p099g.p100a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.io.File;
import java.net.Socket;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import p063c.p099g.p100a.p101t.C1500b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.g.a.h */
/* loaded from: classes.dex */
public final class C1482h {

    /* renamed from: a */
    private final AtomicInteger f6935a = new AtomicInteger(0);

    /* renamed from: b */
    private final String f6936b;

    /* renamed from: c */
    private volatile C1475e f6937c;

    /* renamed from: d */
    private final List<AbstractC1472b> f6938d;

    /* renamed from: e */
    private final AbstractC1472b f6939e;

    /* renamed from: f */
    private final C1473c f6940f;

    /* renamed from: c.g.a.h$a */
    /* loaded from: classes.dex */
    private static final class HandlerC1483a extends Handler implements AbstractC1472b {

        /* renamed from: a */
        private final String f6941a;

        /* renamed from: b */
        private final List<AbstractC1472b> f6942b;

        public HandlerC1483a(String str, List<AbstractC1472b> list) {
            super(Looper.getMainLooper());
            this.f6941a = str;
            this.f6942b = list;
        }

        @Override // p063c.p099g.p100a.AbstractC1472b
        /* renamed from: a */
        public void mo6802a(File file, String str, int i) {
            Message obtainMessage = obtainMessage();
            obtainMessage.arg1 = i;
            obtainMessage.obj = file;
            sendMessage(obtainMessage);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            for (AbstractC1472b abstractC1472b : this.f6942b) {
                abstractC1472b.mo6802a((File) message.obj, this.f6941a, message.arg1);
            }
        }
    }

    public C1482h(String str, C1473c c1473c) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.f6938d = copyOnWriteArrayList;
        this.f6936b = (String) C1490m.m7552d(str);
        this.f6940f = (C1473c) C1490m.m7552d(c1473c);
        this.f6939e = new HandlerC1483a(str, copyOnWriteArrayList);
    }

    /* renamed from: a */
    private synchronized void m7522a() {
        if (this.f6935a.decrementAndGet() <= 0) {
            this.f6937c.mo6847m();
            this.f6937c = null;
        }
    }

    /* renamed from: c */
    private C1475e m7523c() {
        String str = this.f6936b;
        C1473c c1473c = this.f6940f;
        C1475e c1475e = new C1475e(new C1484i(str, c1473c.f6903d, c1473c.f6904e, c1473c.f6905f, c1473c.f6906g), new C1500b(this.f6940f.mo6803a(this.f6936b), this.f6940f.f6902c));
        c1475e.mo6807t(this.f6939e);
        return c1475e;
    }

    /* renamed from: g */
    private synchronized void m7524g() {
        this.f6937c = this.f6937c == null ? m7523c() : this.f6937c;
    }

    /* renamed from: b */
    public int mo6824b() {
        return this.f6935a.get();
    }

    /* renamed from: d */
    public void mo6825d(C1474d c1474d, Socket socket) {
        m7524g();
        try {
            this.f6935a.incrementAndGet();
            this.f6937c.mo6806s(c1474d, socket);
        } finally {
            m7522a();
        }
    }

    /* renamed from: e */
    public void mo6826e(AbstractC1472b abstractC1472b) {
        this.f6938d.add(abstractC1472b);
    }

    /* renamed from: f */
    public void mo6827f() {
        this.f6938d.clear();
        if (this.f6937c != null) {
            this.f6937c.mo6807t(null);
            this.f6937c.mo6847m();
            this.f6937c = null;
        }
        this.f6935a.set(0);
    }

    /* renamed from: h */
    public void mo6828h(AbstractC1472b abstractC1472b) {
        this.f6938d.remove(abstractC1472b);
    }
}
