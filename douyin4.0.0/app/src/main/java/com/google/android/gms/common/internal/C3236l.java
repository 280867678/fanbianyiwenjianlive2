package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC2944i;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.base.HandlerC3414o;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.google.android.gms.common.internal.l */
/* loaded from: classes.dex */
public final class C3236l implements Handler.Callback {

    /* renamed from: a */
    private final AbstractC3237a f21592a;

    /* renamed from: h */
    private final Handler f21599h;

    /* renamed from: b */
    private final ArrayList<AbstractC2944i.AbstractC2946b> f21593b = new ArrayList<>();
    @VisibleForTesting

    /* renamed from: c */
    private final ArrayList<AbstractC2944i.AbstractC2946b> f21594c = new ArrayList<>();

    /* renamed from: d */
    private final ArrayList<AbstractC2944i.AbstractC2947c> f21595d = new ArrayList<>();

    /* renamed from: e */
    private volatile boolean f21596e = false;

    /* renamed from: f */
    private final AtomicInteger f21597f = new AtomicInteger(0);

    /* renamed from: g */
    private boolean f21598g = false;

    /* renamed from: i */
    private final Object f21600i = new Object();

    @VisibleForTesting
    /* renamed from: com.google.android.gms.common.internal.l$a */
    /* loaded from: classes.dex */
    public interface AbstractC3237a {
        /* renamed from: b */
        boolean mo21457b();

        /* renamed from: k_ */
        Bundle mo21456k_();
    }

    public C3236l(Looper looper, AbstractC3237a aVar) {
        this.f21592a = aVar;
        this.f21599h = new HandlerC3414o(looper, this);
    }

    /* renamed from: a */
    public final void m21470a() {
        this.f21596e = false;
        this.f21597f.incrementAndGet();
    }

    /* renamed from: b */
    public final void m21464b() {
        this.f21596e = true;
    }

    @VisibleForTesting
    /* renamed from: c */
    protected final void m21461c() {
        synchronized (this.f21600i) {
            m21468a(this.f21592a.mo21456k_());
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    public final void m21468a(Bundle bundle) {
        C3156aa.m21636a(this.f21599h, "onConnectionSuccess must only be called on the Handler thread");
        synchronized (this.f21600i) {
            boolean z = true;
            C3156aa.m21631a(!this.f21598g);
            this.f21599h.removeMessages(1);
            this.f21598g = true;
            if (this.f21594c.size() != 0) {
                z = false;
            }
            C3156aa.m21631a(z);
            ArrayList arrayList = new ArrayList(this.f21593b);
            int i = this.f21597f.get();
            ArrayList arrayList2 = arrayList;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                AbstractC2944i.AbstractC2946b bVar = (AbstractC2944i.AbstractC2946b) obj;
                if (!this.f21596e || !this.f21592a.mo21457b() || this.f21597f.get() != i) {
                    break;
                } else if (!this.f21594c.contains(bVar)) {
                    bVar.mo22051a(bundle);
                }
            }
            this.f21594c.clear();
            this.f21598g = false;
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    public final void m21469a(int i) {
        C3156aa.m21636a(this.f21599h, "onUnintentionalDisconnection must only be called on the Handler thread");
        this.f21599h.removeMessages(1);
        synchronized (this.f21600i) {
            this.f21598g = true;
            ArrayList arrayList = new ArrayList(this.f21593b);
            int i2 = this.f21597f.get();
            ArrayList arrayList2 = arrayList;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                AbstractC2944i.AbstractC2946b bVar = (AbstractC2944i.AbstractC2946b) obj;
                if (!this.f21596e || this.f21597f.get() != i2) {
                    break;
                } else if (this.f21593b.contains(bVar)) {
                    bVar.mo22052a(i);
                }
            }
            this.f21594c.clear();
            this.f21598g = false;
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    public final void m21467a(ConnectionResult connectionResult) {
        C3156aa.m21636a(this.f21599h, "onConnectionFailure must only be called on the Handler thread");
        this.f21599h.removeMessages(1);
        synchronized (this.f21600i) {
            ArrayList arrayList = new ArrayList(this.f21595d);
            int i = this.f21597f.get();
            ArrayList arrayList2 = arrayList;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                AbstractC2944i.AbstractC2947c cVar = (AbstractC2944i.AbstractC2947c) obj;
                if (this.f21596e && this.f21597f.get() == i) {
                    if (this.f21595d.contains(cVar)) {
                        cVar.mo22050a(connectionResult);
                    }
                }
                return;
            }
        }
    }

    /* renamed from: a */
    public final void m21466a(AbstractC2944i.AbstractC2946b bVar) {
        C3156aa.m21635a(bVar);
        synchronized (this.f21600i) {
            if (this.f21593b.contains(bVar)) {
                String valueOf = String.valueOf(bVar);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 62);
                sb.append("registerConnectionCallbacks(): listener ");
                sb.append(valueOf);
                sb.append(" is already registered");
                Log.w("GmsClientEvents", sb.toString());
            } else {
                this.f21593b.add(bVar);
            }
        }
        if (this.f21592a.mo21457b()) {
            Handler handler = this.f21599h;
            handler.sendMessage(handler.obtainMessage(1, bVar));
        }
    }

    /* renamed from: b */
    public final boolean m21463b(AbstractC2944i.AbstractC2946b bVar) {
        boolean contains;
        C3156aa.m21635a(bVar);
        synchronized (this.f21600i) {
            contains = this.f21593b.contains(bVar);
        }
        return contains;
    }

    /* renamed from: c */
    public final void m21460c(AbstractC2944i.AbstractC2946b bVar) {
        C3156aa.m21635a(bVar);
        synchronized (this.f21600i) {
            if (!this.f21593b.remove(bVar)) {
                String valueOf = String.valueOf(bVar);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 52);
                sb.append("unregisterConnectionCallbacks(): listener ");
                sb.append(valueOf);
                sb.append(" not found");
                Log.w("GmsClientEvents", sb.toString());
            } else if (this.f21598g) {
                this.f21594c.add(bVar);
            }
        }
    }

    /* renamed from: a */
    public final void m21465a(AbstractC2944i.AbstractC2947c cVar) {
        C3156aa.m21635a(cVar);
        synchronized (this.f21600i) {
            if (this.f21595d.contains(cVar)) {
                String valueOf = String.valueOf(cVar);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 67);
                sb.append("registerConnectionFailedListener(): listener ");
                sb.append(valueOf);
                sb.append(" is already registered");
                Log.w("GmsClientEvents", sb.toString());
            } else {
                this.f21595d.add(cVar);
            }
        }
    }

    /* renamed from: b */
    public final boolean m21462b(AbstractC2944i.AbstractC2947c cVar) {
        boolean contains;
        C3156aa.m21635a(cVar);
        synchronized (this.f21600i) {
            contains = this.f21595d.contains(cVar);
        }
        return contains;
    }

    /* renamed from: c */
    public final void m21459c(AbstractC2944i.AbstractC2947c cVar) {
        C3156aa.m21635a(cVar);
        synchronized (this.f21600i) {
            if (!this.f21595d.remove(cVar)) {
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
            AbstractC2944i.AbstractC2946b bVar = (AbstractC2944i.AbstractC2946b) message.obj;
            synchronized (this.f21600i) {
                if (this.f21596e && this.f21592a.mo21457b() && this.f21593b.contains(bVar)) {
                    bVar.mo22051a(this.f21592a.mo21456k_());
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
    public final boolean m21458d() {
        return this.f21596e;
    }
}
