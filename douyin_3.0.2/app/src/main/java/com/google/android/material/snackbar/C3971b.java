package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* compiled from: SnackbarManager.java */
/* renamed from: com.google.android.material.snackbar.b */
/* loaded from: classes.dex */
class C3971b {

    /* renamed from: a */
    static final int f22585a = 0;

    /* renamed from: b */
    private static final int f22586b = 1500;

    /* renamed from: c */
    private static final int f22587c = 2750;

    /* renamed from: d */
    private static C3971b f22588d;

    /* renamed from: e */
    private final Object f22589e = new Object();

    /* renamed from: f */
    private final Handler f22590f = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.google.android.material.snackbar.b.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            C3971b.this.m14548a((C3974b) message.obj);
            return true;
        }
    });

    /* renamed from: g */
    private C3974b f22591g;

    /* renamed from: h */
    private C3974b f22592h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SnackbarManager.java */
    /* renamed from: com.google.android.material.snackbar.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC3973a {
        /* renamed from: a */
        void mo14537a();

        /* renamed from: a */
        void mo14536a(int i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C3971b m14552a() {
        if (f22588d == null) {
            f22588d = new C3971b();
        }
        return f22588d;
    }

    private C3971b() {
    }

    /* renamed from: a */
    public void m14551a(int i, AbstractC3973a aVar) {
        synchronized (this.f22589e) {
            if (m14539g(aVar)) {
                this.f22591g.f22595b = i;
                this.f22590f.removeCallbacksAndMessages(this.f22591g);
                m14544b(this.f22591g);
                return;
            }
            if (m14538h(aVar)) {
                this.f22592h.f22595b = i;
            } else {
                this.f22592h = new C3974b(i, aVar);
            }
            if (this.f22591g == null || !m14547a(this.f22591g, 4)) {
                this.f22591g = null;
                m14546b();
            }
        }
    }

    /* renamed from: a */
    public void m14549a(AbstractC3973a aVar, int i) {
        synchronized (this.f22589e) {
            if (m14539g(aVar)) {
                m14547a(this.f22591g, i);
            } else if (m14538h(aVar)) {
                m14547a(this.f22592h, i);
            }
        }
    }

    /* renamed from: a */
    public void m14550a(AbstractC3973a aVar) {
        synchronized (this.f22589e) {
            if (m14539g(aVar)) {
                this.f22591g = null;
                if (this.f22592h != null) {
                    m14546b();
                }
            }
        }
    }

    /* renamed from: b */
    public void m14545b(AbstractC3973a aVar) {
        synchronized (this.f22589e) {
            if (m14539g(aVar)) {
                m14544b(this.f22591g);
            }
        }
    }

    /* renamed from: c */
    public void m14543c(AbstractC3973a aVar) {
        synchronized (this.f22589e) {
            if (m14539g(aVar) && !this.f22591g.f22596c) {
                this.f22591g.f22596c = true;
                this.f22590f.removeCallbacksAndMessages(this.f22591g);
            }
        }
    }

    /* renamed from: d */
    public void m14542d(AbstractC3973a aVar) {
        synchronized (this.f22589e) {
            if (m14539g(aVar) && this.f22591g.f22596c) {
                this.f22591g.f22596c = false;
                m14544b(this.f22591g);
            }
        }
    }

    /* renamed from: e */
    public boolean m14541e(AbstractC3973a aVar) {
        boolean g;
        synchronized (this.f22589e) {
            g = m14539g(aVar);
        }
        return g;
    }

    /* renamed from: f */
    public boolean m14540f(AbstractC3973a aVar) {
        boolean z;
        synchronized (this.f22589e) {
            if (!m14539g(aVar) && !m14538h(aVar)) {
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
    public static class C3974b {

        /* renamed from: a */
        final WeakReference<AbstractC3973a> f22594a;

        /* renamed from: b */
        int f22595b;

        /* renamed from: c */
        boolean f22596c;

        C3974b(int i, AbstractC3973a aVar) {
            this.f22594a = new WeakReference<>(aVar);
            this.f22595b = i;
        }

        /* renamed from: a */
        boolean m14535a(AbstractC3973a aVar) {
            return aVar != null && this.f22594a.get() == aVar;
        }
    }

    /* renamed from: b */
    private void m14546b() {
        C3974b bVar = this.f22592h;
        if (bVar != null) {
            this.f22591g = bVar;
            this.f22592h = null;
            AbstractC3973a aVar = this.f22591g.f22594a.get();
            if (aVar != null) {
                aVar.mo14537a();
            } else {
                this.f22591g = null;
            }
        }
    }

    /* renamed from: a */
    private boolean m14547a(C3974b bVar, int i) {
        AbstractC3973a aVar = bVar.f22594a.get();
        if (aVar == null) {
            return false;
        }
        this.f22590f.removeCallbacksAndMessages(bVar);
        aVar.mo14536a(i);
        return true;
    }

    /* renamed from: g */
    private boolean m14539g(AbstractC3973a aVar) {
        C3974b bVar = this.f22591g;
        return bVar != null && bVar.m14535a(aVar);
    }

    /* renamed from: h */
    private boolean m14538h(AbstractC3973a aVar) {
        C3974b bVar = this.f22592h;
        return bVar != null && bVar.m14535a(aVar);
    }

    /* renamed from: b */
    private void m14544b(C3974b bVar) {
        if (bVar.f22595b != -2) {
            int i = f22587c;
            if (bVar.f22595b > 0) {
                i = bVar.f22595b;
            } else if (bVar.f22595b == -1) {
                i = 1500;
            }
            this.f22590f.removeCallbacksAndMessages(bVar);
            Handler handler = this.f22590f;
            handler.sendMessageDelayed(Message.obtain(handler, 0, bVar), i);
        }
    }

    /* renamed from: a */
    void m14548a(C3974b bVar) {
        synchronized (this.f22589e) {
            if (this.f22591g == bVar || this.f22592h == bVar) {
                m14547a(bVar, 2);
            }
        }
    }
}
