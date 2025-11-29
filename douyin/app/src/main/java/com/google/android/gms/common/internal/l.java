package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.base.o;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class l implements Handler.Callback {
    private final a o0;
    private final Handler v0;
    private final ArrayList<i.b> p0 = new ArrayList<>();
    @VisibleForTesting
    private final ArrayList<i.b> q0 = new ArrayList<>();
    private final ArrayList<i.c> r0 = new ArrayList<>();
    private volatile boolean s0 = false;
    private final AtomicInteger t0 = new AtomicInteger(0);
    private boolean u0 = false;
    private final Object w0 = new Object();

    @VisibleForTesting
    /* loaded from: classes.dex */
    public interface a {
        boolean isConnected();

        Bundle m();
    }

    public l(Looper looper, a aVar) {
        this.o0 = aVar;
        this.v0 = new o(looper, this);
    }

    @VisibleForTesting
    public final void a(Bundle bundle) {
        a0.a(this.v0, "onConnectionSuccess must only be called on the Handler thread");
        synchronized (this.w0) {
            boolean z = true;
            a0.b(!this.u0);
            this.v0.removeMessages(1);
            this.u0 = true;
            if (this.q0.size() != 0) {
                z = false;
            }
            a0.b(z);
            ArrayList arrayList = new ArrayList(this.p0);
            int i = this.t0.get();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                i.b bVar = (i.b) obj;
                if (!this.s0 || !this.o0.isConnected() || this.t0.get() != i) {
                    break;
                } else if (!this.q0.contains(bVar)) {
                    bVar.a(bundle);
                }
            }
            this.q0.clear();
            this.u0 = false;
        }
    }

    public final void b() {
        this.s0 = false;
        this.t0.incrementAndGet();
    }

    public final void c() {
        this.s0 = true;
    }

    @VisibleForTesting
    protected final void d() {
        synchronized (this.w0) {
            a(this.o0.m());
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            i.b bVar = (i.b) message.obj;
            synchronized (this.w0) {
                if (this.s0 && this.o0.isConnected() && this.p0.contains(bVar)) {
                    bVar.a(this.o0.m());
                }
            }
            return true;
        }
        StringBuilder sb = new StringBuilder(45);
        sb.append("Don't know how to handle message: ");
        sb.append(i);
        Log.wtf("GmsClientEvents", sb.toString(), new Exception());
        return false;
    }

    public final void c(i.b bVar) {
        a0.a(bVar);
        synchronized (this.w0) {
            if (!this.p0.remove(bVar)) {
                String valueOf = String.valueOf(bVar);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 52);
                sb.append("unregisterConnectionCallbacks(): listener ");
                sb.append(valueOf);
                sb.append(" not found");
                Log.w("GmsClientEvents", sb.toString());
            } else if (this.u0) {
                this.q0.add(bVar);
            }
        }
    }

    public final void b(i.b bVar) {
        a0.a(bVar);
        synchronized (this.w0) {
            if (this.p0.contains(bVar)) {
                String valueOf = String.valueOf(bVar);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 62);
                sb.append("registerConnectionCallbacks(): listener ");
                sb.append(valueOf);
                sb.append(" is already registered");
                Log.w("GmsClientEvents", sb.toString());
            } else {
                this.p0.add(bVar);
            }
        }
        if (this.o0.isConnected()) {
            Handler handler = this.v0;
            handler.sendMessage(handler.obtainMessage(1, bVar));
        }
    }

    public final void c(i.c cVar) {
        a0.a(cVar);
        synchronized (this.w0) {
            if (!this.r0.remove(cVar)) {
                String valueOf = String.valueOf(cVar);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 57);
                sb.append("unregisterConnectionFailedListener(): listener ");
                sb.append(valueOf);
                sb.append(" not found");
                Log.w("GmsClientEvents", sb.toString());
            }
        }
    }

    public final void b(i.c cVar) {
        a0.a(cVar);
        synchronized (this.w0) {
            if (this.r0.contains(cVar)) {
                String valueOf = String.valueOf(cVar);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 67);
                sb.append("registerConnectionFailedListener(): listener ");
                sb.append(valueOf);
                sb.append(" is already registered");
                Log.w("GmsClientEvents", sb.toString());
            } else {
                this.r0.add(cVar);
            }
        }
    }

    @VisibleForTesting
    public final void a(int i) {
        a0.a(this.v0, "onUnintentionalDisconnection must only be called on the Handler thread");
        this.v0.removeMessages(1);
        synchronized (this.w0) {
            this.u0 = true;
            ArrayList arrayList = new ArrayList(this.p0);
            int i2 = this.t0.get();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                i.b bVar = (i.b) obj;
                if (!this.s0 || this.t0.get() != i2) {
                    break;
                } else if (this.p0.contains(bVar)) {
                    bVar.g(i);
                }
            }
            this.q0.clear();
            this.u0 = false;
        }
    }

    @VisibleForTesting
    public final void a(ConnectionResult connectionResult) {
        a0.a(this.v0, "onConnectionFailure must only be called on the Handler thread");
        this.v0.removeMessages(1);
        synchronized (this.w0) {
            ArrayList arrayList = new ArrayList(this.r0);
            int i = this.t0.get();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                i.c cVar = (i.c) obj;
                if (this.s0 && this.t0.get() == i) {
                    if (this.r0.contains(cVar)) {
                        cVar.a(connectionResult);
                    }
                }
                return;
            }
        }
    }

    public final boolean a(i.b bVar) {
        boolean contains;
        a0.a(bVar);
        synchronized (this.w0) {
            contains = this.p0.contains(bVar);
        }
        return contains;
    }

    public final boolean a(i.c cVar) {
        boolean contains;
        a0.a(cVar);
        synchronized (this.w0) {
            contains = this.r0.contains(cVar);
        }
        return contains;
    }

    public final boolean a() {
        return this.s0;
    }
}
