package android.support.design.widget;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* renamed from: android.support.design.widget.j */
/* loaded from: classes3.dex */
class C0444j {

    /* renamed from: a */
    static final int f1604a = 0;

    /* renamed from: b */
    private static final int f1605b = 1500;

    /* renamed from: c */
    private static final int f1606c = 2750;

    /* renamed from: d */
    private static C0444j f1607d;

    /* renamed from: e */
    private final Object f1608e = new Object();

    /* renamed from: f */
    private final Handler f1609f = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: android.support.design.widget.j.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            C0444j.this.m71161a((C0447b) message.obj);
            return true;
        }
    });

    /* renamed from: g */
    private C0447b f1610g;

    /* renamed from: h */
    private C0447b f1611h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.support.design.widget.j$a */
    /* loaded from: classes3.dex */
    public interface AbstractC0446a {
        /* renamed from: a */
        void mo71150a();

        /* renamed from: a */
        void mo71149a(int i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C0444j m71165a() {
        if (f1607d == null) {
            f1607d = new C0444j();
        }
        return f1607d;
    }

    private C0444j() {
    }

    /* renamed from: a */
    public void m71164a(int i, AbstractC0446a aVar) {
        synchronized (this.f1608e) {
            if (m71152g(aVar)) {
                this.f1610g.f1614b = i;
                this.f1609f.removeCallbacksAndMessages(this.f1610g);
                m71157b(this.f1610g);
                return;
            }
            if (m71151h(aVar)) {
                this.f1611h.f1614b = i;
            } else {
                this.f1611h = new C0447b(i, aVar);
            }
            if (this.f1610g == null || !m71160a(this.f1610g, 4)) {
                this.f1610g = null;
                m71159b();
            }
        }
    }

    /* renamed from: a */
    public void m71162a(AbstractC0446a aVar, int i) {
        synchronized (this.f1608e) {
            if (m71152g(aVar)) {
                m71160a(this.f1610g, i);
            } else if (m71151h(aVar)) {
                m71160a(this.f1611h, i);
            }
        }
    }

    /* renamed from: a */
    public void m71163a(AbstractC0446a aVar) {
        synchronized (this.f1608e) {
            if (m71152g(aVar)) {
                this.f1610g = null;
                if (this.f1611h != null) {
                    m71159b();
                }
            }
        }
    }

    /* renamed from: b */
    public void m71158b(AbstractC0446a aVar) {
        synchronized (this.f1608e) {
            if (m71152g(aVar)) {
                m71157b(this.f1610g);
            }
        }
    }

    /* renamed from: c */
    public void m71156c(AbstractC0446a aVar) {
        synchronized (this.f1608e) {
            if (m71152g(aVar) && !this.f1610g.f1615c) {
                this.f1610g.f1615c = true;
                this.f1609f.removeCallbacksAndMessages(this.f1610g);
            }
        }
    }

    /* renamed from: d */
    public void m71155d(AbstractC0446a aVar) {
        synchronized (this.f1608e) {
            if (m71152g(aVar) && this.f1610g.f1615c) {
                this.f1610g.f1615c = false;
                m71157b(this.f1610g);
            }
        }
    }

    /* renamed from: e */
    public boolean m71154e(AbstractC0446a aVar) {
        boolean g;
        synchronized (this.f1608e) {
            g = m71152g(aVar);
        }
        return g;
    }

    /* renamed from: f */
    public boolean m71153f(AbstractC0446a aVar) {
        boolean z;
        synchronized (this.f1608e) {
            if (!m71152g(aVar) && !m71151h(aVar)) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.design.widget.j$b */
    /* loaded from: classes3.dex */
    public static class C0447b {

        /* renamed from: a */
        final WeakReference<AbstractC0446a> f1613a;

        /* renamed from: b */
        int f1614b;

        /* renamed from: c */
        boolean f1615c;

        C0447b(int i, AbstractC0446a aVar) {
            this.f1613a = new WeakReference<>(aVar);
            this.f1614b = i;
        }

        /* renamed from: a */
        boolean m71148a(AbstractC0446a aVar) {
            return aVar != null && this.f1613a.get() == aVar;
        }
    }

    /* renamed from: b */
    private void m71159b() {
        C0447b bVar = this.f1611h;
        if (bVar != null) {
            this.f1610g = bVar;
            this.f1611h = null;
            AbstractC0446a aVar = this.f1610g.f1613a.get();
            if (aVar != null) {
                aVar.mo71150a();
            } else {
                this.f1610g = null;
            }
        }
    }

    /* renamed from: a */
    private boolean m71160a(C0447b bVar, int i) {
        AbstractC0446a aVar = bVar.f1613a.get();
        if (aVar == null) {
            return false;
        }
        this.f1609f.removeCallbacksAndMessages(bVar);
        aVar.mo71149a(i);
        return true;
    }

    /* renamed from: g */
    private boolean m71152g(AbstractC0446a aVar) {
        C0447b bVar = this.f1610g;
        return bVar != null && bVar.m71148a(aVar);
    }

    /* renamed from: h */
    private boolean m71151h(AbstractC0446a aVar) {
        C0447b bVar = this.f1611h;
        return bVar != null && bVar.m71148a(aVar);
    }

    /* renamed from: b */
    private void m71157b(C0447b bVar) {
        if (bVar.f1614b != -2) {
            int i = f1606c;
            if (bVar.f1614b > 0) {
                i = bVar.f1614b;
            } else if (bVar.f1614b == -1) {
                i = f1605b;
            }
            this.f1609f.removeCallbacksAndMessages(bVar);
            Handler handler = this.f1609f;
            handler.sendMessageDelayed(Message.obtain(handler, 0, bVar), i);
        }
    }

    /* renamed from: a */
    void m71161a(C0447b bVar) {
        synchronized (this.f1608e) {
            if (this.f1610g == bVar || this.f1611h == bVar) {
                m71160a(bVar, 2);
            }
        }
    }
}
