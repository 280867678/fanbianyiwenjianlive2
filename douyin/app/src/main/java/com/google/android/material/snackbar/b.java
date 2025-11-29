package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* compiled from: SnackbarManager.java */
/* loaded from: classes.dex */
class b {
    static final int e = 0;
    private static final int f = 1500;
    private static final int g = 2750;
    private static b h;

    /* renamed from: a  reason: collision with root package name */
    private final Object f6949a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final Handler f6950b = new Handler(Looper.getMainLooper(), new a());

    /* renamed from: c  reason: collision with root package name */
    private c f6951c;

    /* renamed from: d  reason: collision with root package name */
    private c f6952d;

    /* compiled from: SnackbarManager.java */
    /* loaded from: classes.dex */
    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            b.this.a((c) message.obj);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SnackbarManager.java */
    /* renamed from: com.google.android.material.snackbar.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0240b {
        void a(int i);

        void b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SnackbarManager.java */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        final WeakReference<AbstractC0240b> f6953a;

        /* renamed from: b  reason: collision with root package name */
        int f6954b;

        /* renamed from: c  reason: collision with root package name */
        boolean f6955c;

        c(int i, AbstractC0240b bVar) {
            this.f6953a = new WeakReference<>(bVar);
            this.f6954b = i;
        }

        boolean a(AbstractC0240b bVar) {
            return bVar != null && this.f6953a.get() == bVar;
        }
    }

    private b() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static b a() {
        if (h == null) {
            h = new b();
        }
        return h;
    }

    private boolean g(AbstractC0240b bVar) {
        c cVar = this.f6951c;
        return cVar != null && cVar.a(bVar);
    }

    private boolean h(AbstractC0240b bVar) {
        c cVar = this.f6952d;
        return cVar != null && cVar.a(bVar);
    }

    public boolean b(AbstractC0240b bVar) {
        boolean z;
        synchronized (this.f6949a) {
            if (!g(bVar) && !h(bVar)) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    public void c(AbstractC0240b bVar) {
        synchronized (this.f6949a) {
            if (g(bVar)) {
                this.f6951c = null;
                if (this.f6952d != null) {
                    b();
                }
            }
        }
    }

    public void d(AbstractC0240b bVar) {
        synchronized (this.f6949a) {
            if (g(bVar)) {
                b(this.f6951c);
            }
        }
    }

    public void e(AbstractC0240b bVar) {
        synchronized (this.f6949a) {
            if (g(bVar) && !this.f6951c.f6955c) {
                this.f6951c.f6955c = true;
                this.f6950b.removeCallbacksAndMessages(this.f6951c);
            }
        }
    }

    public void f(AbstractC0240b bVar) {
        synchronized (this.f6949a) {
            if (g(bVar) && this.f6951c.f6955c) {
                this.f6951c.f6955c = false;
                b(this.f6951c);
            }
        }
    }

    private void b() {
        c cVar = this.f6952d;
        if (cVar != null) {
            this.f6951c = cVar;
            this.f6952d = null;
            AbstractC0240b bVar = this.f6951c.f6953a.get();
            if (bVar != null) {
                bVar.b();
            } else {
                this.f6951c = null;
            }
        }
    }

    public void a(int i, AbstractC0240b bVar) {
        synchronized (this.f6949a) {
            if (g(bVar)) {
                this.f6951c.f6954b = i;
                this.f6950b.removeCallbacksAndMessages(this.f6951c);
                b(this.f6951c);
                return;
            }
            if (h(bVar)) {
                this.f6952d.f6954b = i;
            } else {
                this.f6952d = new c(i, bVar);
            }
            if (this.f6951c == null || !a(this.f6951c, 4)) {
                this.f6951c = null;
                b();
            }
        }
    }

    private void b(c cVar) {
        int i = cVar.f6954b;
        if (i != -2) {
            if (i <= 0) {
                i = i == -1 ? 1500 : g;
            }
            this.f6950b.removeCallbacksAndMessages(cVar);
            Handler handler = this.f6950b;
            handler.sendMessageDelayed(Message.obtain(handler, 0, cVar), i);
        }
    }

    public void a(AbstractC0240b bVar, int i) {
        synchronized (this.f6949a) {
            if (g(bVar)) {
                a(this.f6951c, i);
            } else if (h(bVar)) {
                a(this.f6952d, i);
            }
        }
    }

    public boolean a(AbstractC0240b bVar) {
        boolean g2;
        synchronized (this.f6949a) {
            g2 = g(bVar);
        }
        return g2;
    }

    private boolean a(c cVar, int i) {
        AbstractC0240b bVar = cVar.f6953a.get();
        if (bVar == null) {
            return false;
        }
        this.f6950b.removeCallbacksAndMessages(cVar);
        bVar.a(i);
        return true;
    }

    void a(c cVar) {
        synchronized (this.f6949a) {
            if (this.f6951c == cVar || this.f6952d == cVar) {
                a(cVar, 2);
            }
        }
    }
}
