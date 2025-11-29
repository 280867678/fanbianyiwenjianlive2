package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* renamed from: com.google.android.material.snackbar.b */
/* loaded from: classes.dex */
class C5044b {

    /* renamed from: a */
    private static C5044b f19393a;

    /* renamed from: b */
    private final Object f19394b = new Object();

    /* renamed from: c */
    private final Handler f19395c = new Handler(Looper.getMainLooper(), new C5045a());

    /* renamed from: d */
    private C5047c f19396d;

    /* renamed from: e */
    private C5047c f19397e;

    /* renamed from: com.google.android.material.snackbar.b$a */
    /* loaded from: classes.dex */
    class C5045a implements Handler.Callback {
        C5045a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            C5044b.this.m9874d((C5047c) message.obj);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.snackbar.b$b */
    /* loaded from: classes.dex */
    public interface AbstractC5046b {
        /* renamed from: a */
        void mo9863a(int i);

        void show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.snackbar.b$c */
    /* loaded from: classes.dex */
    public static class C5047c {

        /* renamed from: a */
        final WeakReference<AbstractC5046b> f19399a;

        /* renamed from: b */
        int f19400b;

        /* renamed from: c */
        boolean f19401c;

        C5047c(int i, AbstractC5046b abstractC5046b) {
            this.f19399a = new WeakReference<>(abstractC5046b);
            this.f19400b = i;
        }

        /* renamed from: a */
        boolean m9862a(AbstractC5046b abstractC5046b) {
            return abstractC5046b != null && this.f19399a.get() == abstractC5046b;
        }
    }

    private C5044b() {
    }

    /* renamed from: a */
    private boolean m9877a(C5047c c5047c, int i) {
        AbstractC5046b abstractC5046b = c5047c.f19399a.get();
        if (abstractC5046b != null) {
            this.f19395c.removeCallbacksAndMessages(c5047c);
            abstractC5046b.mo9863a(i);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static C5044b m9875c() {
        if (f19393a == null) {
            f19393a = new C5044b();
        }
        return f19393a;
    }

    /* renamed from: f */
    private boolean m9872f(AbstractC5046b abstractC5046b) {
        C5047c c5047c = this.f19396d;
        return c5047c != null && c5047c.m9862a(abstractC5046b);
    }

    /* renamed from: g */
    private boolean m9871g(AbstractC5046b abstractC5046b) {
        C5047c c5047c = this.f19397e;
        return c5047c != null && c5047c.m9862a(abstractC5046b);
    }

    /* renamed from: l */
    private void m9866l(C5047c c5047c) {
        int i = c5047c.f19400b;
        if (i == -2) {
            return;
        }
        if (i <= 0) {
            i = i == -1 ? 1500 : 2750;
        }
        this.f19395c.removeCallbacksAndMessages(c5047c);
        Handler handler = this.f19395c;
        handler.sendMessageDelayed(Message.obtain(handler, 0, c5047c), i);
    }

    /* renamed from: n */
    private void m9864n() {
        C5047c c5047c = this.f19397e;
        if (c5047c != null) {
            this.f19396d = c5047c;
            this.f19397e = null;
            AbstractC5046b abstractC5046b = c5047c.f19399a.get();
            if (abstractC5046b != null) {
                abstractC5046b.show();
            } else {
                this.f19396d = null;
            }
        }
    }

    /* renamed from: b */
    public void m9876b(AbstractC5046b abstractC5046b, int i) {
        C5047c c5047c;
        synchronized (this.f19394b) {
            if (m9872f(abstractC5046b)) {
                c5047c = this.f19396d;
            } else if (m9871g(abstractC5046b)) {
                c5047c = this.f19397e;
            }
            m9877a(c5047c, i);
        }
    }

    /* renamed from: d */
    void m9874d(C5047c c5047c) {
        synchronized (this.f19394b) {
            if (this.f19396d == c5047c || this.f19397e == c5047c) {
                m9877a(c5047c, 2);
            }
        }
    }

    /* renamed from: e */
    public boolean m9873e(AbstractC5046b abstractC5046b) {
        boolean z;
        synchronized (this.f19394b) {
            if (!m9872f(abstractC5046b) && !m9871g(abstractC5046b)) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    /* renamed from: h */
    public void m9870h(AbstractC5046b abstractC5046b) {
        synchronized (this.f19394b) {
            if (m9872f(abstractC5046b)) {
                this.f19396d = null;
                if (this.f19397e != null) {
                    m9864n();
                }
            }
        }
    }

    /* renamed from: i */
    public void m9869i(AbstractC5046b abstractC5046b) {
        synchronized (this.f19394b) {
            if (m9872f(abstractC5046b)) {
                m9866l(this.f19396d);
            }
        }
    }

    /* renamed from: j */
    public void m9868j(AbstractC5046b abstractC5046b) {
        synchronized (this.f19394b) {
            if (m9872f(abstractC5046b)) {
                C5047c c5047c = this.f19396d;
                if (!c5047c.f19401c) {
                    c5047c.f19401c = true;
                    this.f19395c.removeCallbacksAndMessages(c5047c);
                }
            }
        }
    }

    /* renamed from: k */
    public void m9867k(AbstractC5046b abstractC5046b) {
        synchronized (this.f19394b) {
            if (m9872f(abstractC5046b)) {
                C5047c c5047c = this.f19396d;
                if (c5047c.f19401c) {
                    c5047c.f19401c = false;
                    m9866l(c5047c);
                }
            }
        }
    }

    /* renamed from: m */
    public void m9865m(int i, AbstractC5046b abstractC5046b) {
        synchronized (this.f19394b) {
            if (m9872f(abstractC5046b)) {
                C5047c c5047c = this.f19396d;
                c5047c.f19400b = i;
                this.f19395c.removeCallbacksAndMessages(c5047c);
                m9866l(this.f19396d);
                return;
            }
            if (m9871g(abstractC5046b)) {
                this.f19397e.f19400b = i;
            } else {
                this.f19397e = new C5047c(i, abstractC5046b);
            }
            C5047c c5047c2 = this.f19396d;
            if (c5047c2 != null && m9877a(c5047c2, 4)) {
                return;
            }
            this.f19396d = null;
            m9864n();
        }
    }
}
