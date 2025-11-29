package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* renamed from: com.google.android.material.snackbar.b */
/* loaded from: classes.dex */
class C4947b {

    /* renamed from: a */
    private static C4947b f19207a;

    /* renamed from: b */
    private final Object f19208b = new Object();

    /* renamed from: c */
    private final Handler f19209c = new Handler(Looper.getMainLooper(), new C4948a());

    /* renamed from: d */
    private C4950c f19210d;

    /* renamed from: e */
    private C4950c f19211e;

    /* renamed from: com.google.android.material.snackbar.b$a */
    /* loaded from: classes.dex */
    class C4948a implements Handler.Callback {
        C4948a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            C4947b.this.mo17938d((C4950c) message.obj);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.snackbar.b$b */
    /* loaded from: classes.dex */
    public interface AbstractC4949b {
        /* renamed from: a */
        void mo17913a(int i);

        void show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.snackbar.b$c */
    /* loaded from: classes.dex */
    public static class C4950c {

        /* renamed from: a */
        final WeakReference<AbstractC4949b> f19213a;

        /* renamed from: b */
        int f19214b;

        /* renamed from: c */
        boolean f19215c;

        C4950c(int i, AbstractC4949b abstractC4949b) {
            this.f19213a = new WeakReference<>(abstractC4949b);
            this.f19214b = i;
        }

        /* renamed from: a */
        boolean mo17946a(AbstractC4949b abstractC4949b) {
            return abstractC4949b != null && this.f19213a.get() == abstractC4949b;
        }
    }

    private C4947b() {
    }

    /* renamed from: a */
    private boolean m22115a(C4950c c4950c, int i) {
        AbstractC4949b abstractC4949b = c4950c.f19213a.get();
        if (abstractC4949b != null) {
            this.f19209c.removeCallbacksAndMessages(c4950c);
            abstractC4949b.mo17913a(i);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static C4947b m22116c() {
        if (f19207a == null) {
            f19207a = new C4947b();
        }
        return f19207a;
    }

    /* renamed from: f */
    private boolean m22117f(AbstractC4949b abstractC4949b) {
        C4950c c4950c = this.f19210d;
        return c4950c != null && c4950c.mo17946a(abstractC4949b);
    }

    /* renamed from: g */
    private boolean m22118g(AbstractC4949b abstractC4949b) {
        C4950c c4950c = this.f19211e;
        return c4950c != null && c4950c.mo17946a(abstractC4949b);
    }

    /* renamed from: l */
    private void m22119l(C4950c c4950c) {
        int i = c4950c.f19214b;
        if (i == -2) {
            return;
        }
        if (i <= 0) {
            i = i == -1 ? 1500 : 2750;
        }
        this.f19209c.removeCallbacksAndMessages(c4950c);
        Handler handler = this.f19209c;
        handler.sendMessageDelayed(Message.obtain(handler, 0, c4950c), i);
    }

    /* renamed from: n */
    private void m22120n() {
        C4950c c4950c = this.f19211e;
        if (c4950c != null) {
            this.f19210d = c4950c;
            this.f19211e = null;
            AbstractC4949b abstractC4949b = c4950c.f19213a.get();
            if (abstractC4949b != null) {
                abstractC4949b.show();
            } else {
                this.f19210d = null;
            }
        }
    }

    /* renamed from: b */
    public void mo17937b(AbstractC4949b abstractC4949b, int i) {
        C4950c c4950c;
        synchronized (this.f19208b) {
            if (m22117f(abstractC4949b)) {
                c4950c = this.f19210d;
            } else if (m22118g(abstractC4949b)) {
                c4950c = this.f19211e;
            }
            m22115a(c4950c, i);
        }
    }

    /* renamed from: d */
    void mo17938d(C4950c c4950c) {
        synchronized (this.f19208b) {
            if (this.f19210d == c4950c || this.f19211e == c4950c) {
                m22115a(c4950c, 2);
            }
        }
    }

    /* renamed from: e */
    public boolean mo17939e(AbstractC4949b abstractC4949b) {
        boolean z;
        synchronized (this.f19208b) {
            if (!m22117f(abstractC4949b) && !m22118g(abstractC4949b)) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    /* renamed from: h */
    public void mo17940h(AbstractC4949b abstractC4949b) {
        synchronized (this.f19208b) {
            if (m22117f(abstractC4949b)) {
                this.f19210d = null;
                if (this.f19211e != null) {
                    m22120n();
                }
            }
        }
    }

    /* renamed from: i */
    public void mo17941i(AbstractC4949b abstractC4949b) {
        synchronized (this.f19208b) {
            if (m22117f(abstractC4949b)) {
                m22119l(this.f19210d);
            }
        }
    }

    /* renamed from: j */
    public void mo17942j(AbstractC4949b abstractC4949b) {
        synchronized (this.f19208b) {
            if (m22117f(abstractC4949b)) {
                C4950c c4950c = this.f19210d;
                if (!c4950c.f19215c) {
                    c4950c.f19215c = true;
                    this.f19209c.removeCallbacksAndMessages(c4950c);
                }
            }
        }
    }

    /* renamed from: k */
    public void mo17943k(AbstractC4949b abstractC4949b) {
        synchronized (this.f19208b) {
            if (m22117f(abstractC4949b)) {
                C4950c c4950c = this.f19210d;
                if (c4950c.f19215c) {
                    c4950c.f19215c = false;
                    m22119l(c4950c);
                }
            }
        }
    }

    /* renamed from: m */
    public void mo17944m(int i, AbstractC4949b abstractC4949b) {
        synchronized (this.f19208b) {
            if (m22117f(abstractC4949b)) {
                C4950c c4950c = this.f19210d;
                c4950c.f19214b = i;
                this.f19209c.removeCallbacksAndMessages(c4950c);
                m22119l(this.f19210d);
                return;
            }
            if (m22118g(abstractC4949b)) {
                this.f19211e.f19214b = i;
            } else {
                this.f19211e = new C4950c(i, abstractC4949b);
            }
            C4950c c4950c2 = this.f19210d;
            if (c4950c2 != null && m22115a(c4950c2, 4)) {
                return;
            }
            this.f19210d = null;
            m22120n();
        }
    }
}
