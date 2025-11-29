package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import c.c.a.a.d.b.e;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.gms.common.internal.m;
import com.google.android.gms.common.stats.a;
import java.util.HashMap;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class b1 extends m implements Handler.Callback {
    private final Context r0;
    private final Handler s0;
    @GuardedBy("mConnectionStatus")
    private final HashMap<m.a, c1> q0 = new HashMap<>();
    private final a t0 = a.a();
    private final long u0 = DefaultRenderersFactory.e;
    private final long v0 = androidx.work.m.h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b1(Context context) {
        this.r0 = context.getApplicationContext();
        this.s0 = new e(context.getMainLooper(), this);
    }

    @Override // com.google.android.gms.common.internal.m
    protected final boolean a(m.a aVar, ServiceConnection serviceConnection, String str) {
        boolean d2;
        a0.a(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.q0) {
            c1 c1Var = this.q0.get(aVar);
            if (c1Var == null) {
                c1Var = new c1(this, aVar);
                c1Var.a(serviceConnection, str);
                c1Var.a(str);
                this.q0.put(aVar, c1Var);
            } else {
                this.s0.removeMessages(0, aVar);
                if (!c1Var.a(serviceConnection)) {
                    c1Var.a(serviceConnection, str);
                    int c2 = c1Var.c();
                    if (c2 == 1) {
                        serviceConnection.onServiceConnected(c1Var.b(), c1Var.a());
                    } else if (c2 == 2) {
                        c1Var.a(str);
                    }
                } else {
                    String valueOf = String.valueOf(aVar);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(valueOf);
                    throw new IllegalStateException(sb.toString());
                }
            }
            d2 = c1Var.d();
        }
        return d2;
    }

    @Override // com.google.android.gms.common.internal.m
    protected final void b(m.a aVar, ServiceConnection serviceConnection, String str) {
        a0.a(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.q0) {
            c1 c1Var = this.q0.get(aVar);
            if (c1Var == null) {
                String valueOf = String.valueOf(aVar);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 50);
                sb.append("Nonexistent connection status for service config: ");
                sb.append(valueOf);
                throw new IllegalStateException(sb.toString());
            } else if (c1Var.a(serviceConnection)) {
                c1Var.b(serviceConnection, str);
                if (c1Var.e()) {
                    this.s0.sendMessageDelayed(this.s0.obtainMessage(0, aVar), this.u0);
                }
            } else {
                String valueOf2 = String.valueOf(aVar);
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 76);
                sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                sb2.append(valueOf2);
                throw new IllegalStateException(sb2.toString());
            }
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            synchronized (this.q0) {
                m.a aVar = (m.a) message.obj;
                c1 c1Var = this.q0.get(aVar);
                if (c1Var != null && c1Var.e()) {
                    if (c1Var.d()) {
                        c1Var.b("GmsClientSupervisor");
                    }
                    this.q0.remove(aVar);
                }
            }
            return true;
        } else if (i != 1) {
            return false;
        } else {
            synchronized (this.q0) {
                m.a aVar2 = (m.a) message.obj;
                c1 c1Var2 = this.q0.get(aVar2);
                if (c1Var2 != null && c1Var2.c() == 3) {
                    String valueOf = String.valueOf(aVar2);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 47);
                    sb.append("Timeout waiting for ServiceConnection callback ");
                    sb.append(valueOf);
                    Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                    ComponentName b2 = c1Var2.b();
                    if (b2 == null) {
                        b2 = aVar2.a();
                    }
                    if (b2 == null) {
                        b2 = new ComponentName(aVar2.b(), "unknown");
                    }
                    c1Var2.onServiceDisconnected(b2);
                }
            }
            return true;
        }
    }
}
