package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* renamed from: com.google.android.material.snackbar.b */
/* loaded from: classes.dex */
class C4971b {

    /* renamed from: a */
    private static C4971b f19220a;

    /* renamed from: b */
    private final Object f19221b = new Object();

    /* renamed from: c */
    private final Handler f19222c = new Handler(Looper.getMainLooper(), new C4972a());

    /* renamed from: d */
    private C4974c f19223d;

    /* renamed from: e */
    private C4974c f19224e;

    /* renamed from: com.google.android.material.snackbar.b$a */
    /* loaded from: classes.dex */
    class C4972a implements Handler.Callback {
        C4972a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            C4971b.this.m8964d((C4974c) message.obj);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.snackbar.b$b */
    /* loaded from: classes.dex */
    public interface AbstractC4973b {
        /* renamed from: a */
        void mo8953a(int i);

        void show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.snackbar.b$c */
    /* loaded from: classes.dex */
    public static class C4974c {

        /* renamed from: a */
        final WeakReference<AbstractC4973b> f19226a;

        /* renamed from: b */
        int f19227b;

        /* renamed from: c */
        boolean f19228c;

        C4974c(int i, AbstractC4973b abstractC4973b) {
            this.f19226a = new WeakReference<>(abstractC4973b);
            this.f19227b = i;
        }

        /* renamed from: a */
        boolean m8952a(AbstractC4973b abstractC4973b) {
            return abstractC4973b != null && this.f19226a.get() == abstractC4973b;
        }
    }

    private C4971b() {
    }

    /* renamed from: a */
    private boolean m8967a(C4974c c4974c, int i) {
        AbstractC4973b abstractC4973b = c4974c.f19226a.get();
        if (abstractC4973b != null) {
            this.f19222c.removeCallbacksAndMessages(c4974c);
            abstractC4973b.mo8953a(i);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static C4971b m8965c() {
        if (f19220a == null) {
            f19220a = new C4971b();
        }
        return f19220a;
    }

    /* renamed from: f */
    private boolean m8962f(AbstractC4973b abstractC4973b) {
        C4974c c4974c = this.f19223d;
        return c4974c != null && c4974c.m8952a(abstractC4973b);
    }

    /* renamed from: g */
    private boolean m8961g(AbstractC4973b abstractC4973b) {
        C4974c c4974c = this.f19224e;
        return c4974c != null && c4974c.m8952a(abstractC4973b);
    }

    /* renamed from: l */
    private void m8956l(C4974c c4974c) {
        int i = c4974c.f19227b;
        if (i == -2) {
            return;
        }
        if (i <= 0) {
            i = i == -1 ? 1500 : 2750;
        }
        this.f19222c.removeCallbacksAndMessages(c4974c);
        Handler handler = this.f19222c;
        handler.sendMessageDelayed(Message.obtain(handler, 0, c4974c), i);
    }

    /* renamed from: n */
    private void m8954n() {
        C4974c c4974c = this.f19224e;
        if (c4974c != null) {
            this.f19223d = c4974c;
            this.f19224e = null;
            AbstractC4973b abstractC4973b = c4974c.f19226a.get();
            if (abstractC4973b != null) {
                abstractC4973b.show();
            } else {
                this.f19223d = null;
            }
        }
    }

    /* renamed from: b */
    public void m8966b(AbstractC4973b abstractC4973b, int i) {
        C4974c c4974c;
        synchronized (this.f19221b) {
            if (m8962f(abstractC4973b)) {
                c4974c = this.f19223d;
            } else if (m8961g(abstractC4973b)) {
                c4974c = this.f19224e;
            }
            m8967a(c4974c, i);
        }
    }

    /* renamed from: d */
    void m8964d(C4974c c4974c) {
        synchronized (this.f19221b) {
            if (this.f19223d == c4974c || this.f19224e == c4974c) {
                m8967a(c4974c, 2);
            }
        }
    }

    /* renamed from: e */
    public boolean m8963e(AbstractC4973b abstractC4973b) {
        boolean z;
        synchronized (this.f19221b) {
            if (!m8962f(abstractC4973b) && !m8961g(abstractC4973b)) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    /* renamed from: h */
    public void m8960h(AbstractC4973b abstractC4973b) {
        synchronized (this.f19221b) {
            if (m8962f(abstractC4973b)) {
                this.f19223d = null;
                if (this.f19224e != null) {
                    m8954n();
                }
            }
        }
    }

    /* renamed from: i */
    public void m8959i(AbstractC4973b abstractC4973b) {
        synchronized (this.f19221b) {
            if (m8962f(abstractC4973b)) {
                m8956l(this.f19223d);
            }
        }
    }

    /* renamed from: j */
    public void m8958j(AbstractC4973b abstractC4973b) {
        synchronized (this.f19221b) {
            if (m8962f(abstractC4973b)) {
                C4974c c4974c = this.f19223d;
                if (!c4974c.f19228c) {
                    c4974c.f19228c = true;
                    this.f19222c.removeCallbacksAndMessages(c4974c);
                }
            }
        }
    }

    /* renamed from: k */
    public void m8957k(AbstractC4973b abstractC4973b) {
        synchronized (this.f19221b) {
            if (m8962f(abstractC4973b)) {
                C4974c c4974c = this.f19223d;
                if (c4974c.f19228c) {
                    c4974c.f19228c = false;
                    m8956l(c4974c);
                }
            }
        }
    }

    /* renamed from: m */
    public void m8955m(int i, AbstractC4973b abstractC4973b) {
        synchronized (this.f19221b) {
            if (m8962f(abstractC4973b)) {
                C4974c c4974c = this.f19223d;
                c4974c.f19227b = i;
                this.f19222c.removeCallbacksAndMessages(c4974c);
                m8956l(this.f19223d);
                return;
            }
            if (m8961g(abstractC4973b)) {
                this.f19224e.f19227b = i;
            } else {
                this.f19224e = new C4974c(i, abstractC4973b);
            }
            C4974c c4974c2 = this.f19223d;
            if (c4974c2 != null && m8967a(c4974c2, 4)) {
                return;
            }
            this.f19223d = null;
            m8954n();
        }
    }
}
