package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import com.google.android.gms.common.internal.m;
import com.google.android.gms.common.stats.a;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class c1 implements ServiceConnection {
    private final Set<ServiceConnection> o0 = new HashSet();
    private int p0 = 2;
    private boolean q0;
    private IBinder r0;
    private final m.a s0;
    private ComponentName t0;
    private final /* synthetic */ b1 u0;

    public c1(b1 b1Var, m.a aVar) {
        this.u0 = b1Var;
        this.s0 = aVar;
    }

    public final void a(String str) {
        a aVar;
        Context context;
        Context context2;
        a aVar2;
        Context context3;
        Handler handler;
        Handler handler2;
        long j;
        this.p0 = 3;
        aVar = this.u0.t0;
        context = this.u0.r0;
        m.a aVar3 = this.s0;
        context2 = this.u0.r0;
        this.q0 = aVar.a(context, str, aVar3.a(context2), this, this.s0.c());
        if (this.q0) {
            handler = this.u0.s0;
            Message obtainMessage = handler.obtainMessage(1, this.s0);
            handler2 = this.u0.s0;
            j = this.u0.v0;
            handler2.sendMessageDelayed(obtainMessage, j);
            return;
        }
        this.p0 = 2;
        try {
            aVar2 = this.u0.t0;
            context3 = this.u0.r0;
            aVar2.a(context3, this);
        } catch (IllegalArgumentException unused) {
        }
    }

    public final void b(String str) {
        Handler handler;
        a aVar;
        Context context;
        handler = this.u0.s0;
        handler.removeMessages(1, this.s0);
        aVar = this.u0.t0;
        context = this.u0.r0;
        aVar.a(context, this);
        this.q0 = false;
        this.p0 = 2;
    }

    public final int c() {
        return this.p0;
    }

    public final boolean d() {
        return this.q0;
    }

    public final boolean e() {
        return this.o0.isEmpty();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        HashMap hashMap;
        Handler handler;
        hashMap = this.u0.q0;
        synchronized (hashMap) {
            handler = this.u0.s0;
            handler.removeMessages(1, this.s0);
            this.r0 = iBinder;
            this.t0 = componentName;
            for (ServiceConnection serviceConnection : this.o0) {
                serviceConnection.onServiceConnected(componentName, iBinder);
            }
            this.p0 = 1;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        HashMap hashMap;
        Handler handler;
        hashMap = this.u0.q0;
        synchronized (hashMap) {
            handler = this.u0.s0;
            handler.removeMessages(1, this.s0);
            this.r0 = null;
            this.t0 = componentName;
            for (ServiceConnection serviceConnection : this.o0) {
                serviceConnection.onServiceDisconnected(componentName);
            }
            this.p0 = 2;
        }
    }

    public final void b(ServiceConnection serviceConnection, String str) {
        a unused;
        Context unused2;
        unused = this.u0.t0;
        unused2 = this.u0.r0;
        this.o0.remove(serviceConnection);
    }

    public final ComponentName b() {
        return this.t0;
    }

    public final void a(ServiceConnection serviceConnection, String str) {
        Context context;
        a unused;
        Context unused2;
        unused = this.u0.t0;
        unused2 = this.u0.r0;
        m.a aVar = this.s0;
        context = this.u0.r0;
        aVar.a(context);
        this.o0.add(serviceConnection);
    }

    public final boolean a(ServiceConnection serviceConnection) {
        return this.o0.contains(serviceConnection);
    }

    public final IBinder a() {
        return this.r0;
    }
}
