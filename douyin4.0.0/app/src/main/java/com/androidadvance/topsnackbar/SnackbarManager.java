package com.androidadvance.topsnackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* renamed from: com.androidadvance.topsnackbar.c */
/* loaded from: classes.dex */
class SnackbarManager {

    /* renamed from: a */
    private static final int f11692a = 0;

    /* renamed from: b */
    private static final int f11693b = 1500;

    /* renamed from: c */
    private static final int f11694c = 2750;

    /* renamed from: d */
    private static SnackbarManager f11695d;

    /* renamed from: e */
    private final Object f11696e = new Object();

    /* renamed from: f */
    private final Handler f11697f = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.androidadvance.topsnackbar.c.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            SnackbarManager.this.m32319b((C1761b) message.obj);
            return true;
        }
    });

    /* renamed from: g */
    private C1761b f11698g;

    /* renamed from: h */
    private C1761b f11699h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SnackbarManager.java */
    /* renamed from: com.androidadvance.topsnackbar.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC1760a {
        /* renamed from: a */
        void mo32312a();

        /* renamed from: a */
        void mo32311a(int i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static SnackbarManager m32328a() {
        if (f11695d == null) {
            f11695d = new SnackbarManager();
        }
        return f11695d;
    }

    private SnackbarManager() {
    }

    /* renamed from: a */
    public void m32327a(int i, AbstractC1760a aVar) {
        synchronized (this.f11696e) {
            if (m32314g(aVar)) {
                this.f11698g.f11702b = i;
                this.f11697f.removeCallbacksAndMessages(this.f11698g);
                m32324a(this.f11698g);
                return;
            }
            if (m32313h(aVar)) {
                this.f11699h.f11702b = i;
            } else {
                this.f11699h = new C1761b(i, aVar);
            }
            if (this.f11698g == null || !m32323a(this.f11698g, 4)) {
                this.f11698g = null;
                m32321b();
            }
        }
    }

    /* renamed from: a */
    public void m32325a(AbstractC1760a aVar, int i) {
        synchronized (this.f11696e) {
            if (m32314g(aVar)) {
                m32323a(this.f11698g, i);
            } else if (m32313h(aVar)) {
                m32323a(this.f11699h, i);
            }
        }
    }

    /* renamed from: a */
    public void m32326a(AbstractC1760a aVar) {
        synchronized (this.f11696e) {
            if (m32314g(aVar)) {
                this.f11698g = null;
                if (this.f11699h != null) {
                    m32321b();
                }
            }
        }
    }

    /* renamed from: b */
    public void m32320b(AbstractC1760a aVar) {
        synchronized (this.f11696e) {
            if (m32314g(aVar)) {
                m32324a(this.f11698g);
            }
        }
    }

    /* renamed from: c */
    public void m32318c(AbstractC1760a aVar) {
        synchronized (this.f11696e) {
            if (m32314g(aVar)) {
                this.f11697f.removeCallbacksAndMessages(this.f11698g);
            }
        }
    }

    /* renamed from: d */
    public void m32317d(AbstractC1760a aVar) {
        synchronized (this.f11696e) {
            if (m32314g(aVar)) {
                m32324a(this.f11698g);
            }
        }
    }

    /* renamed from: e */
    public boolean m32316e(AbstractC1760a aVar) {
        boolean g;
        synchronized (this.f11696e) {
            g = m32314g(aVar);
        }
        return g;
    }

    /* renamed from: f */
    public boolean m32315f(AbstractC1760a aVar) {
        boolean z;
        synchronized (this.f11696e) {
            if (!m32314g(aVar) && !m32313h(aVar)) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SnackbarManager.java */
    /* renamed from: com.androidadvance.topsnackbar.c$b */
    /* loaded from: classes.dex */
    public static class C1761b {

        /* renamed from: a */
        private final WeakReference<AbstractC1760a> f11701a;

        /* renamed from: b */
        private int f11702b;

        C1761b(int i, AbstractC1760a aVar) {
            this.f11701a = new WeakReference<>(aVar);
            this.f11702b = i;
        }

        /* renamed from: a */
        boolean m32310a(AbstractC1760a aVar) {
            return aVar != null && this.f11701a.get() == aVar;
        }
    }

    /* renamed from: b */
    private void m32321b() {
        C1761b bVar = this.f11699h;
        if (bVar != null) {
            this.f11698g = bVar;
            this.f11699h = null;
            AbstractC1760a aVar = (AbstractC1760a) this.f11698g.f11701a.get();
            if (aVar != null) {
                aVar.mo32312a();
            } else {
                this.f11698g = null;
            }
        }
    }

    /* renamed from: a */
    private boolean m32323a(C1761b bVar, int i) {
        AbstractC1760a aVar = (AbstractC1760a) bVar.f11701a.get();
        if (aVar == null) {
            return false;
        }
        aVar.mo32311a(i);
        return true;
    }

    /* renamed from: g */
    private boolean m32314g(AbstractC1760a aVar) {
        C1761b bVar = this.f11698g;
        return bVar != null && bVar.m32310a(aVar);
    }

    /* renamed from: h */
    private boolean m32313h(AbstractC1760a aVar) {
        C1761b bVar = this.f11699h;
        return bVar != null && bVar.m32310a(aVar);
    }

    /* renamed from: a */
    private void m32324a(C1761b bVar) {
        if (bVar.f11702b != -2) {
            int i = f11694c;
            if (bVar.f11702b > 0) {
                i = bVar.f11702b;
            } else if (bVar.f11702b == -1) {
                i = 1500;
            }
            this.f11697f.removeCallbacksAndMessages(bVar);
            Handler handler = this.f11697f;
            handler.sendMessageDelayed(Message.obtain(handler, 0, bVar), i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m32319b(C1761b bVar) {
        synchronized (this.f11696e) {
            if (this.f11698g == bVar || this.f11699h == bVar) {
                m32323a(bVar, 2);
            }
        }
    }
}
