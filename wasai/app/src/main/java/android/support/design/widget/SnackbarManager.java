package android.support.design.widget;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* renamed from: android.support.design.widget.l */
/* loaded from: classes.dex */
class SnackbarManager {

    /* renamed from: a */
    private static SnackbarManager f1489a;

    /* renamed from: b */
    private final Object f1490b = new Object();

    /* renamed from: c */
    private final Handler f1491c = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: android.support.design.widget.l.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            SnackbarManager.this.m24962a((C0219b) message.obj);
            return true;
        }
    });

    /* renamed from: d */
    private C0219b f1492d;

    /* renamed from: e */
    private C0219b f1493e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SnackbarManager.java */
    /* renamed from: android.support.design.widget.l$a */
    /* loaded from: classes.dex */
    public interface AbstractC0218a {
        /* renamed from: a */
        void m24952a();

        /* renamed from: a */
        void m24951a(int i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static SnackbarManager m24965a() {
        if (f1489a == null) {
            f1489a = new SnackbarManager();
        }
        return f1489a;
    }

    private SnackbarManager() {
    }

    /* renamed from: a */
    public void m24963a(AbstractC0218a aVar, int i) {
        synchronized (this.f1490b) {
            if (m24954f(aVar)) {
                m24961a(this.f1492d, i);
            } else if (m24953g(aVar)) {
                m24961a(this.f1493e, i);
            }
        }
    }

    /* renamed from: a */
    public void m24964a(AbstractC0218a aVar) {
        synchronized (this.f1490b) {
            if (m24954f(aVar)) {
                this.f1492d = null;
                if (this.f1493e != null) {
                    m24960b();
                }
            }
        }
    }

    /* renamed from: b */
    public void m24959b(AbstractC0218a aVar) {
        synchronized (this.f1490b) {
            if (m24954f(aVar)) {
                m24958b(this.f1492d);
            }
        }
    }

    /* renamed from: c */
    public void m24957c(AbstractC0218a aVar) {
        synchronized (this.f1490b) {
            if (m24954f(aVar) && !this.f1492d.f1497c) {
                this.f1492d.f1497c = true;
                this.f1491c.removeCallbacksAndMessages(this.f1492d);
            }
        }
    }

    /* renamed from: d */
    public void m24956d(AbstractC0218a aVar) {
        synchronized (this.f1490b) {
            if (m24954f(aVar) && this.f1492d.f1497c) {
                this.f1492d.f1497c = false;
                m24958b(this.f1492d);
            }
        }
    }

    /* renamed from: e */
    public boolean m24955e(AbstractC0218a aVar) {
        boolean z;
        synchronized (this.f1490b) {
            if (!m24954f(aVar) && !m24953g(aVar)) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SnackbarManager.java */
    /* renamed from: android.support.design.widget.l$b */
    /* loaded from: classes.dex */
    public static class C0219b {

        /* renamed from: a */
        final WeakReference<AbstractC0218a> f1495a;

        /* renamed from: b */
        int f1496b;

        /* renamed from: c */
        boolean f1497c;

        /* renamed from: a */
        boolean m24950a(AbstractC0218a aVar) {
            return aVar != null && this.f1495a.get() == aVar;
        }
    }

    /* renamed from: b */
    private void m24960b() {
        C0219b bVar = this.f1493e;
        if (bVar != null) {
            this.f1492d = bVar;
            this.f1493e = null;
            AbstractC0218a aVar = this.f1492d.f1495a.get();
            if (aVar != null) {
                aVar.m24952a();
            } else {
                this.f1492d = null;
            }
        }
    }

    /* renamed from: a */
    private boolean m24961a(C0219b bVar, int i) {
        AbstractC0218a aVar = bVar.f1495a.get();
        if (aVar == null) {
            return false;
        }
        this.f1491c.removeCallbacksAndMessages(bVar);
        aVar.m24951a(i);
        return true;
    }

    /* renamed from: f */
    private boolean m24954f(AbstractC0218a aVar) {
        C0219b bVar = this.f1492d;
        return bVar != null && bVar.m24950a(aVar);
    }

    /* renamed from: g */
    private boolean m24953g(AbstractC0218a aVar) {
        C0219b bVar = this.f1493e;
        return bVar != null && bVar.m24950a(aVar);
    }

    /* renamed from: b */
    private void m24958b(C0219b bVar) {
        if (bVar.f1496b != -2) {
            int i = 2750;
            if (bVar.f1496b > 0) {
                i = bVar.f1496b;
            } else if (bVar.f1496b == -1) {
                i = 1500;
            }
            this.f1491c.removeCallbacksAndMessages(bVar);
            Handler handler = this.f1491c;
            handler.sendMessageDelayed(Message.obtain(handler, 0, bVar), i);
        }
    }

    /* renamed from: a */
    void m24962a(C0219b bVar) {
        synchronized (this.f1490b) {
            if (this.f1492d == bVar || this.f1493e == bVar) {
                m24961a(bVar, 2);
            }
        }
    }
}
