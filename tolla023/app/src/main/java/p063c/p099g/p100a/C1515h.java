package p063c.p099g.p100a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.io.File;
import java.net.Socket;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import p063c.p099g.p100a.p101t.C1533b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.g.a.h */
/* loaded from: classes.dex */
public final class C1515h {

    /* renamed from: a */
    private final AtomicInteger f6946a = new AtomicInteger(0);

    /* renamed from: b */
    private final String f6947b;

    /* renamed from: c */
    private volatile C1508e f6948c;

    /* renamed from: d */
    private final List<AbstractC1505b> f6949d;

    /* renamed from: e */
    private final AbstractC1505b f6950e;

    /* renamed from: f */
    private final C1506c f6951f;

    /* renamed from: c.g.a.h$a */
    /* loaded from: classes.dex */
    private static final class HandlerC1516a extends Handler implements AbstractC1505b {

        /* renamed from: a */
        private final String f6952a;

        /* renamed from: b */
        private final List<AbstractC1505b> f6953b;

        public HandlerC1516a(String str, List<AbstractC1505b> list) {
            super(Looper.getMainLooper());
            this.f6952a = str;
            this.f6953b = list;
        }

        @Override // p063c.p099g.p100a.AbstractC1505b
        /* renamed from: a */
        public void mo5136a(File file, String str, int i) {
            Message obtainMessage = obtainMessage();
            obtainMessage.arg1 = i;
            obtainMessage.obj = file;
            sendMessage(obtainMessage);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            for (AbstractC1505b abstractC1505b : this.f6953b) {
                abstractC1505b.mo5136a((File) message.obj, this.f6952a, message.arg1);
            }
        }
    }

    public C1515h(String str, C1506c c1506c) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.f6949d = copyOnWriteArrayList;
        this.f6947b = (String) C1523m.m21532d(str);
        this.f6951f = (C1506c) C1523m.m21532d(c1506c);
        this.f6950e = new HandlerC1516a(str, copyOnWriteArrayList);
    }

    /* renamed from: a */
    private synchronized void m21559a() {
        if (this.f6946a.decrementAndGet() <= 0) {
            this.f6948c.m21518m();
            this.f6948c = null;
        }
    }

    /* renamed from: c */
    private C1508e m21557c() {
        String str = this.f6947b;
        C1506c c1506c = this.f6951f;
        C1508e c1508e = new C1508e(new C1517i(str, c1506c.f6914d, c1506c.f6915e, c1506c.f6916f, c1506c.f6917g), new C1533b(this.f6951f.m21608a(this.f6947b), this.f6951f.f6913c));
        c1508e.m21600t(this.f6950e);
        return c1508e;
    }

    /* renamed from: g */
    private synchronized void m21553g() {
        this.f6948c = this.f6948c == null ? m21557c() : this.f6948c;
    }

    /* renamed from: b */
    public int m21558b() {
        return this.f6946a.get();
    }

    /* renamed from: d */
    public void m21556d(C1507d c1507d, Socket socket) {
        m21553g();
        try {
            this.f6946a.incrementAndGet();
            this.f6948c.m21601s(c1507d, socket);
        } finally {
            m21559a();
        }
    }

    /* renamed from: e */
    public void m21555e(AbstractC1505b abstractC1505b) {
        this.f6949d.add(abstractC1505b);
    }

    /* renamed from: f */
    public void m21554f() {
        this.f6949d.clear();
        if (this.f6948c != null) {
            this.f6948c.m21600t(null);
            this.f6948c.m21518m();
            this.f6948c = null;
        }
        this.f6946a.set(0);
    }

    /* renamed from: h */
    public void m21552h(AbstractC1505b abstractC1505b) {
        this.f6949d.remove(abstractC1505b);
    }
}
