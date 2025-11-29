package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import com.google.android.gms.common.internal.GmsClientSupervisor;
import com.google.android.gms.common.stats.ConnectionTracker;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class zzf implements ServiceConnection {

    /* renamed from: a */
    public final Set<ServiceConnection> f20021a = new HashSet();

    /* renamed from: b */
    public int f20022b = 2;

    /* renamed from: c */
    public boolean f20023c;

    /* renamed from: d */
    public IBinder f20024d;

    /* renamed from: e */
    public final GmsClientSupervisor.zza f20025e;

    /* renamed from: f */
    public ComponentName f20026f;

    /* renamed from: g */
    public final /* synthetic */ zze f20027g;

    public zzf(zze zzeVar, GmsClientSupervisor.zza zzaVar) {
        this.f20027g = zzeVar;
        this.f20025e = zzaVar;
    }

    /* renamed from: a */
    public final void m24794a(String str) {
        ConnectionTracker connectionTracker;
        Context context;
        Context context2;
        ConnectionTracker connectionTracker2;
        Context context3;
        Handler handler;
        Handler handler2;
        long j;
        this.f20022b = 3;
        connectionTracker = this.f20027g.f20018f;
        context = this.f20027g.f20016d;
        GmsClientSupervisor.zza zzaVar = this.f20025e;
        context2 = this.f20027g.f20016d;
        this.f20023c = connectionTracker.m24772a(context, str, zzaVar.m24873a(context2), this, this.f20025e.m24871c());
        if (this.f20023c) {
            handler = this.f20027g.f20017e;
            Message obtainMessage = handler.obtainMessage(1, this.f20025e);
            handler2 = this.f20027g.f20017e;
            j = this.f20027g.f20020h;
            handler2.sendMessageDelayed(obtainMessage, j);
            return;
        }
        this.f20022b = 2;
        try {
            connectionTracker2 = this.f20027g.f20018f;
            context3 = this.f20027g.f20016d;
            connectionTracker2.m24773a(context3, this);
        } catch (IllegalArgumentException unused) {
        }
    }

    /* renamed from: b */
    public final void m24791b(String str) {
        Handler handler;
        ConnectionTracker connectionTracker;
        Context context;
        handler = this.f20027g.f20017e;
        handler.removeMessages(1, this.f20025e);
        connectionTracker = this.f20027g.f20018f;
        context = this.f20027g.f20016d;
        connectionTracker.m24773a(context, this);
        this.f20023c = false;
        this.f20022b = 2;
    }

    /* renamed from: c */
    public final int m24790c() {
        return this.f20022b;
    }

    /* renamed from: d */
    public final boolean m24789d() {
        return this.f20023c;
    }

    /* renamed from: e */
    public final boolean m24788e() {
        return this.f20021a.isEmpty();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        HashMap hashMap;
        Handler handler;
        hashMap = this.f20027g.f20015c;
        synchronized (hashMap) {
            handler = this.f20027g.f20017e;
            handler.removeMessages(1, this.f20025e);
            this.f20024d = iBinder;
            this.f20026f = componentName;
            for (ServiceConnection serviceConnection : this.f20021a) {
                serviceConnection.onServiceConnected(componentName, iBinder);
            }
            this.f20022b = 1;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        HashMap hashMap;
        Handler handler;
        hashMap = this.f20027g.f20015c;
        synchronized (hashMap) {
            handler = this.f20027g.f20017e;
            handler.removeMessages(1, this.f20025e);
            this.f20024d = null;
            this.f20026f = componentName;
            for (ServiceConnection serviceConnection : this.f20021a) {
                serviceConnection.onServiceDisconnected(componentName);
            }
            this.f20022b = 2;
        }
    }

    /* renamed from: b */
    public final void m24792b(ServiceConnection serviceConnection, String str) {
        ConnectionTracker unused;
        Context unused2;
        unused = this.f20027g.f20018f;
        unused2 = this.f20027g.f20016d;
        this.f20021a.remove(serviceConnection);
    }

    /* renamed from: b */
    public final ComponentName m24793b() {
        return this.f20026f;
    }

    /* renamed from: a */
    public final void m24795a(ServiceConnection serviceConnection, String str) {
        Context context;
        ConnectionTracker unused;
        Context unused2;
        unused = this.f20027g.f20018f;
        unused2 = this.f20027g.f20016d;
        GmsClientSupervisor.zza zzaVar = this.f20025e;
        context = this.f20027g.f20016d;
        zzaVar.m24873a(context);
        this.f20021a.add(serviceConnection);
    }

    /* renamed from: a */
    public final boolean m24796a(ServiceConnection serviceConnection) {
        return this.f20021a.contains(serviceConnection);
    }

    /* renamed from: a */
    public final IBinder m24797a() {
        return this.f20024d;
    }
}
