package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* compiled from: SnackbarManager.java */
/* renamed from: com.google.android.material.snackbar.b */
/* loaded from: classes.dex */
class C4334b {

    /* renamed from: a */
    static final int f24611a = 0;

    /* renamed from: b */
    private static final int f24612b = 1500;

    /* renamed from: c */
    private static final int f24613c = 2750;

    /* renamed from: d */
    private static C4334b f24614d;

    /* renamed from: e */
    private final Object f24615e = new Object();

    /* renamed from: f */
    private final Handler f24616f = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.google.android.material.snackbar.b.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            C4334b.this.m17133a((C4337b) message.obj);
            return true;
        }
    });

    /* renamed from: g */
    private C4337b f24617g;

    /* renamed from: h */
    private C4337b f24618h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SnackbarManager.java */
    /* renamed from: com.google.android.material.snackbar.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC4336a {
        /* renamed from: a */
        void mo17122a();

        /* renamed from: a */
        void mo17121a(int i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C4334b m17137a() {
        if (f24614d == null) {
            f24614d = new C4334b();
        }
        return f24614d;
    }

    private C4334b() {
    }

    /* renamed from: a */
    public void m17136a(int i, AbstractC4336a aVar) {
        synchronized (this.f24615e) {
            if (m17124g(aVar)) {
                this.f24617g.f24621b = i;
                this.f24616f.removeCallbacksAndMessages(this.f24617g);
                m17129b(this.f24617g);
                return;
            }
            if (m17123h(aVar)) {
                this.f24618h.f24621b = i;
            } else {
                this.f24618h = new C4337b(i, aVar);
            }
            if (this.f24617g == null || !m17132a(this.f24617g, 4)) {
                this.f24617g = null;
                m17131b();
            }
        }
    }

    /* renamed from: a */
    public void m17134a(AbstractC4336a aVar, int i) {
        synchronized (this.f24615e) {
            if (m17124g(aVar)) {
                m17132a(this.f24617g, i);
            } else if (m17123h(aVar)) {
                m17132a(this.f24618h, i);
            }
        }
    }

    /* renamed from: a */
    public void m17135a(AbstractC4336a aVar) {
        synchronized (this.f24615e) {
            if (m17124g(aVar)) {
                this.f24617g = null;
                if (this.f24618h != null) {
                    m17131b();
                }
            }
        }
    }

    /* renamed from: b */
    public void m17130b(AbstractC4336a aVar) {
        synchronized (this.f24615e) {
            if (m17124g(aVar)) {
                m17129b(this.f24617g);
            }
        }
    }

    /* renamed from: c */
    public void m17128c(AbstractC4336a aVar) {
        synchronized (this.f24615e) {
            if (m17124g(aVar) && !this.f24617g.f24622c) {
                this.f24617g.f24622c = true;
                this.f24616f.removeCallbacksAndMessages(this.f24617g);
            }
        }
    }

    /* renamed from: d */
    public void m17127d(AbstractC4336a aVar) {
        synchronized (this.f24615e) {
            if (m17124g(aVar) && this.f24617g.f24622c) {
                this.f24617g.f24622c = false;
                m17129b(this.f24617g);
            }
        }
    }

    /* renamed from: e */
    public boolean m17126e(AbstractC4336a aVar) {
        boolean g;
        synchronized (this.f24615e) {
            g = m17124g(aVar);
        }
        return g;
    }

    /* renamed from: f */
    public boolean m17125f(AbstractC4336a aVar) {
        boolean z;
        synchronized (this.f24615e) {
            if (!m17124g(aVar) && !m17123h(aVar)) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SnackbarManager.java */
    /* renamed from: com.google.android.material.snackbar.b$b */
    /* loaded from: classes.dex */
    public static class C4337b {

        /* renamed from: a */
        final WeakReference<AbstractC4336a> f24620a;

        /* renamed from: b */
        int f24621b;

        /* renamed from: c */
        boolean f24622c;

        C4337b(int i, AbstractC4336a aVar) {
            this.f24620a = new WeakReference<>(aVar);
            this.f24621b = i;
        }

        /* renamed from: a */
        boolean m17120a(AbstractC4336a aVar) {
            return aVar != null && this.f24620a.get() == aVar;
        }
    }

    /* renamed from: b */
    private void m17131b() {
        C4337b bVar = this.f24618h;
        if (bVar != null) {
            this.f24617g = bVar;
            this.f24618h = null;
            AbstractC4336a aVar = this.f24617g.f24620a.get();
            if (aVar != null) {
                aVar.mo17122a();
            } else {
                this.f24617g = null;
            }
        }
    }

    /* renamed from: a */
    private boolean m17132a(C4337b bVar, int i) {
        AbstractC4336a aVar = bVar.f24620a.get();
        if (aVar == null) {
            return false;
        }
        this.f24616f.removeCallbacksAndMessages(bVar);
        aVar.mo17121a(i);
        return true;
    }

    /* renamed from: g */
    private boolean m17124g(AbstractC4336a aVar) {
        C4337b bVar = this.f24617g;
        return bVar != null && bVar.m17120a(aVar);
    }

    /* renamed from: h */
    private boolean m17123h(AbstractC4336a aVar) {
        C4337b bVar = this.f24618h;
        return bVar != null && bVar.m17120a(aVar);
    }

    /* renamed from: b */
    private void m17129b(C4337b bVar) {
        if (bVar.f24621b != -2) {
            int i = f24613c;
            if (bVar.f24621b > 0) {
                i = bVar.f24621b;
            } else if (bVar.f24621b == -1) {
                i = 1500;
            }
            this.f24616f.removeCallbacksAndMessages(bVar);
            Handler handler = this.f24616f;
            handler.sendMessageDelayed(Message.obtain(handler, 0, bVar), i);
        }
    }

    /* renamed from: a */
    void m17133a(C4337b bVar) {
        synchronized (this.f24615e) {
            if (this.f24617g == bVar || this.f24618h == bVar) {
                m17132a(bVar, 2);
            }
        }
    }
}
