package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC2581i;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.base.HandlerC3051o;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.google.android.gms.common.internal.l */
/* loaded from: classes.dex */
public final class C2873l implements Handler.Callback {

    /* renamed from: a */
    private final AbstractC2874a f19566a;

    /* renamed from: h */
    private final Handler f19573h;

    /* renamed from: b */
    private final ArrayList<AbstractC2581i.AbstractC2583b> f19567b = new ArrayList<>();
    @VisibleForTesting

    /* renamed from: c */
    private final ArrayList<AbstractC2581i.AbstractC2583b> f19568c = new ArrayList<>();

    /* renamed from: d */
    private final ArrayList<AbstractC2581i.AbstractC2584c> f19569d = new ArrayList<>();

    /* renamed from: e */
    private volatile boolean f19570e = false;

    /* renamed from: f */
    private final AtomicInteger f19571f = new AtomicInteger(0);

    /* renamed from: g */
    private boolean f19572g = false;

    /* renamed from: i */
    private final Object f19574i = new Object();

    @VisibleForTesting
    /* renamed from: com.google.android.gms.common.internal.l$a */
    /* loaded from: classes.dex */
    public interface AbstractC2874a {
        /* renamed from: b */
        boolean mo18872b();

        /* renamed from: l_ */
        Bundle mo18871l_();
    }

    public C2873l(Looper looper, AbstractC2874a aVar) {
        this.f19566a = aVar;
        this.f19573h = new HandlerC3051o(looper, this);
    }

    /* renamed from: a */
    public final void m18885a() {
        this.f19570e = false;
        this.f19571f.incrementAndGet();
    }

    /* renamed from: b */
    public final void m18879b() {
        this.f19570e = true;
    }

    @VisibleForTesting
    /* renamed from: c */
    protected final void m18876c() {
        synchronized (this.f19574i) {
            m18883a(this.f19566a.mo18871l_());
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    public final void m18883a(Bundle bundle) {
        C2793aa.m19051a(this.f19573h, "onConnectionSuccess must only be called on the Handler thread");
        synchronized (this.f19574i) {
            boolean z = true;
            C2793aa.m19046a(!this.f19572g);
            this.f19573h.removeMessages(1);
            this.f19572g = true;
            if (this.f19568c.size() != 0) {
                z = false;
            }
            C2793aa.m19046a(z);
            ArrayList arrayList = new ArrayList(this.f19567b);
            int i = this.f19571f.get();
            ArrayList arrayList2 = arrayList;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                AbstractC2581i.AbstractC2583b bVar = (AbstractC2581i.AbstractC2583b) obj;
                if (!this.f19570e || !this.f19566a.mo18872b() || this.f19571f.get() != i) {
                    break;
                } else if (!this.f19568c.contains(bVar)) {
                    bVar.mo19466a(bundle);
                }
            }
            this.f19568c.clear();
            this.f19572g = false;
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    public final void m18884a(int i) {
        C2793aa.m19051a(this.f19573h, "onUnintentionalDisconnection must only be called on the Handler thread");
        this.f19573h.removeMessages(1);
        synchronized (this.f19574i) {
            this.f19572g = true;
            ArrayList arrayList = new ArrayList(this.f19567b);
            int i2 = this.f19571f.get();
            ArrayList arrayList2 = arrayList;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                AbstractC2581i.AbstractC2583b bVar = (AbstractC2581i.AbstractC2583b) obj;
                if (!this.f19570e || this.f19571f.get() != i2) {
                    break;
                } else if (this.f19567b.contains(bVar)) {
                    bVar.mo19467a(i);
                }
            }
            this.f19568c.clear();
            this.f19572g = false;
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    public final void m18882a(ConnectionResult connectionResult) {
        C2793aa.m19051a(this.f19573h, "onConnectionFailure must only be called on the Handler thread");
        this.f19573h.removeMessages(1);
        synchronized (this.f19574i) {
            ArrayList arrayList = new ArrayList(this.f19569d);
            int i = this.f19571f.get();
            ArrayList arrayList2 = arrayList;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                AbstractC2581i.AbstractC2584c cVar = (AbstractC2581i.AbstractC2584c) obj;
                if (this.f19570e && this.f19571f.get() == i) {
                    if (this.f19569d.contains(cVar)) {
                        cVar.mo19465a(connectionResult);
                    }
                }
                return;
            }
        }
    }

    /* renamed from: a */
    public final void m18881a(AbstractC2581i.AbstractC2583b bVar) {
        C2793aa.m19050a(bVar);
        synchronized (this.f19574i) {
            if (this.f19567b.contains(bVar)) {
                String valueOf = String.valueOf(bVar);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 62);
                sb.append("registerConnectionCallbacks(): listener ");
                sb.append(valueOf);
                sb.append(" is already registered");
                Log.w("GmsClientEvents", sb.toString());
            } else {
                this.f19567b.add(bVar);
            }
        }
        if (this.f19566a.mo18872b()) {
            Handler handler = this.f19573h;
            handler.sendMessage(handler.obtainMessage(1, bVar));
        }
    }

    /* renamed from: b */
    public final boolean m18878b(AbstractC2581i.AbstractC2583b bVar) {
        boolean contains;
        C2793aa.m19050a(bVar);
        synchronized (this.f19574i) {
            contains = this.f19567b.contains(bVar);
        }
        return contains;
    }

    /* renamed from: c */
    public final void m18875c(AbstractC2581i.AbstractC2583b bVar) {
        C2793aa.m19050a(bVar);
        synchronized (this.f19574i) {
            if (!this.f19567b.remove(bVar)) {
                String valueOf = String.valueOf(bVar);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 52);
                sb.append("unregisterConnectionCallbacks(): listener ");
                sb.append(valueOf);
                sb.append(" not found");
                Log.w("GmsClientEvents", sb.toString());
            } else if (this.f19572g) {
                this.f19568c.add(bVar);
            }
        }
    }

    /* renamed from: a */
    public final void m18880a(AbstractC2581i.AbstractC2584c cVar) {
        C2793aa.m19050a(cVar);
        synchronized (this.f19574i) {
            if (this.f19569d.contains(cVar)) {
                String valueOf = String.valueOf(cVar);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 67);
                sb.append("registerConnectionFailedListener(): listener ");
                sb.append(valueOf);
                sb.append(" is already registered");
                Log.w("GmsClientEvents", sb.toString());
            } else {
                this.f19569d.add(cVar);
            }
        }
    }

    /* renamed from: b */
    public final boolean m18877b(AbstractC2581i.AbstractC2584c cVar) {
        boolean contains;
        C2793aa.m19050a(cVar);
        synchronized (this.f19574i) {
            contains = this.f19569d.contains(cVar);
        }
        return contains;
    }

    /* renamed from: c */
    public final void m18874c(AbstractC2581i.AbstractC2584c cVar) {
        C2793aa.m19050a(cVar);
        synchronized (this.f19574i) {
            if (!this.f19569d.remove(cVar)) {
                String valueOf = String.valueOf(cVar);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 57);
                sb.append("unregisterConnectionFailedListener(): listener ");
                sb.append(valueOf);
                sb.append(" not found");
                Log.w("GmsClientEvents", sb.toString());
            }
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            AbstractC2581i.AbstractC2583b bVar = (AbstractC2581i.AbstractC2583b) message.obj;
            synchronized (this.f19574i) {
                if (this.f19570e && this.f19566a.mo18872b() && this.f19567b.contains(bVar)) {
                    bVar.mo19466a(this.f19566a.mo18871l_());
                }
            }
            return true;
        }
        int i = message.what;
        StringBuilder sb = new StringBuilder(45);
        sb.append("Don't know how to handle message: ");
        sb.append(i);
        Log.wtf("GmsClientEvents", sb.toString(), new Exception());
        return false;
    }

    /* renamed from: d */
    public final boolean m18873d() {
        return this.f19570e;
    }
}
