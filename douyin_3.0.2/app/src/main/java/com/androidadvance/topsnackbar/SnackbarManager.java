package com.androidadvance.topsnackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* renamed from: com.androidadvance.topsnackbar.c */
/* loaded from: classes.dex */
class SnackbarManager {

    /* renamed from: a */
    private static final int f10162a = 0;

    /* renamed from: b */
    private static final int f10163b = 1500;

    /* renamed from: c */
    private static final int f10164c = 2750;

    /* renamed from: d */
    private static SnackbarManager f10165d;

    /* renamed from: e */
    private final Object f10166e = new Object();

    /* renamed from: f */
    private final Handler f10167f = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.androidadvance.topsnackbar.c.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            SnackbarManager.this.m28475b((C1549b) message.obj);
            return true;
        }
    });

    /* renamed from: g */
    private C1549b f10168g;

    /* renamed from: h */
    private C1549b f10169h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SnackbarManager.java */
    /* renamed from: com.androidadvance.topsnackbar.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC1548a {
        /* renamed from: a */
        void mo28468a();

        /* renamed from: a */
        void mo28467a(int i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static SnackbarManager m28484a() {
        if (f10165d == null) {
            f10165d = new SnackbarManager();
        }
        return f10165d;
    }

    private SnackbarManager() {
    }

    /* renamed from: a */
    public void m28483a(int i, AbstractC1548a aVar) {
        synchronized (this.f10166e) {
            if (m28470g(aVar)) {
                this.f10168g.f10172b = i;
                this.f10167f.removeCallbacksAndMessages(this.f10168g);
                m28480a(this.f10168g);
                return;
            }
            if (m28469h(aVar)) {
                this.f10169h.f10172b = i;
            } else {
                this.f10169h = new C1549b(i, aVar);
            }
            if (this.f10168g == null || !m28479a(this.f10168g, 4)) {
                this.f10168g = null;
                m28477b();
            }
        }
    }

    /* renamed from: a */
    public void m28481a(AbstractC1548a aVar, int i) {
        synchronized (this.f10166e) {
            if (m28470g(aVar)) {
                m28479a(this.f10168g, i);
            } else if (m28469h(aVar)) {
                m28479a(this.f10169h, i);
            }
        }
    }

    /* renamed from: a */
    public void m28482a(AbstractC1548a aVar) {
        synchronized (this.f10166e) {
            if (m28470g(aVar)) {
                this.f10168g = null;
                if (this.f10169h != null) {
                    m28477b();
                }
            }
        }
    }

    /* renamed from: b */
    public void m28476b(AbstractC1548a aVar) {
        synchronized (this.f10166e) {
            if (m28470g(aVar)) {
                m28480a(this.f10168g);
            }
        }
    }

    /* renamed from: c */
    public void m28474c(AbstractC1548a aVar) {
        synchronized (this.f10166e) {
            if (m28470g(aVar)) {
                this.f10167f.removeCallbacksAndMessages(this.f10168g);
            }
        }
    }

    /* renamed from: d */
    public void m28473d(AbstractC1548a aVar) {
        synchronized (this.f10166e) {
            if (m28470g(aVar)) {
                m28480a(this.f10168g);
            }
        }
    }

    /* renamed from: e */
    public boolean m28472e(AbstractC1548a aVar) {
        boolean g;
        synchronized (this.f10166e) {
            g = m28470g(aVar);
        }
        return g;
    }

    /* renamed from: f */
    public boolean m28471f(AbstractC1548a aVar) {
        boolean z;
        synchronized (this.f10166e) {
            if (!m28470g(aVar) && !m28469h(aVar)) {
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
    public static class C1549b {

        /* renamed from: a */
        private final WeakReference<AbstractC1548a> f10171a;

        /* renamed from: b */
        private int f10172b;

        C1549b(int i, AbstractC1548a aVar) {
            this.f10171a = new WeakReference<>(aVar);
            this.f10172b = i;
        }

        /* renamed from: a */
        boolean m28466a(AbstractC1548a aVar) {
            return aVar != null && this.f10171a.get() == aVar;
        }
    }

    /* renamed from: b */
    private void m28477b() {
        C1549b bVar = this.f10169h;
        if (bVar != null) {
            this.f10168g = bVar;
            this.f10169h = null;
            AbstractC1548a aVar = (AbstractC1548a) this.f10168g.f10171a.get();
            if (aVar != null) {
                aVar.mo28468a();
            } else {
                this.f10168g = null;
            }
        }
    }

    /* renamed from: a */
    private boolean m28479a(C1549b bVar, int i) {
        AbstractC1548a aVar = (AbstractC1548a) bVar.f10171a.get();
        if (aVar == null) {
            return false;
        }
        aVar.mo28467a(i);
        return true;
    }

    /* renamed from: g */
    private boolean m28470g(AbstractC1548a aVar) {
        C1549b bVar = this.f10168g;
        return bVar != null && bVar.m28466a(aVar);
    }

    /* renamed from: h */
    private boolean m28469h(AbstractC1548a aVar) {
        C1549b bVar = this.f10169h;
        return bVar != null && bVar.m28466a(aVar);
    }

    /* renamed from: a */
    private void m28480a(C1549b bVar) {
        if (bVar.f10172b != -2) {
            int i = f10164c;
            if (bVar.f10172b > 0) {
                i = bVar.f10172b;
            } else if (bVar.f10172b == -1) {
                i = 1500;
            }
            this.f10167f.removeCallbacksAndMessages(bVar);
            Handler handler = this.f10167f;
            handler.sendMessageDelayed(Message.obtain(handler, 0, bVar), i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m28475b(C1549b bVar) {
        synchronized (this.f10166e) {
            if (this.f10168g == bVar || this.f10169h == bVar) {
                m28479a(bVar, 2);
            }
        }
    }
}
