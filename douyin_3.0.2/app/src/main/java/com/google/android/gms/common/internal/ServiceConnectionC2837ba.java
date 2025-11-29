package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import com.google.android.gms.common.internal.AbstractC2875m;
import com.google.android.gms.common.stats.C2933a;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.internal.ba */
/* loaded from: classes.dex */
public final class ServiceConnectionC2837ba implements ServiceConnection {

    /* renamed from: a */
    private final Set<ServiceConnection> f19468a = new HashSet();

    /* renamed from: b */
    private int f19469b = 2;

    /* renamed from: c */
    private boolean f19470c;

    /* renamed from: d */
    private IBinder f19471d;

    /* renamed from: e */
    private final AbstractC2875m.C2876a f19472e;

    /* renamed from: f */
    private ComponentName f19473f;

    /* renamed from: g */
    private final /* synthetic */ C2821az f19474g;

    public ServiceConnectionC2837ba(C2821az azVar, AbstractC2875m.C2876a aVar) {
        this.f19474g = azVar;
        this.f19472e = aVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        HashMap hashMap;
        Handler handler;
        hashMap = this.f19474g.f19455a;
        synchronized (hashMap) {
            handler = this.f19474g.f19457c;
            handler.removeMessages(1, this.f19472e);
            this.f19471d = iBinder;
            this.f19473f = componentName;
            for (ServiceConnection serviceConnection : this.f19468a) {
                serviceConnection.onServiceConnected(componentName, iBinder);
            }
            this.f19469b = 1;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        HashMap hashMap;
        Handler handler;
        hashMap = this.f19474g.f19455a;
        synchronized (hashMap) {
            handler = this.f19474g.f19457c;
            handler.removeMessages(1, this.f19472e);
            this.f19471d = null;
            this.f19473f = componentName;
            for (ServiceConnection serviceConnection : this.f19468a) {
                serviceConnection.onServiceDisconnected(componentName);
            }
            this.f19469b = 2;
        }
    }

    /* renamed from: a */
    public final void m19018a(String str) {
        C2933a aVar;
        Context context;
        Context context2;
        C2933a aVar2;
        Context context3;
        Handler handler;
        Handler handler2;
        long j;
        this.f19469b = 3;
        aVar = this.f19474g.f19458d;
        context = this.f19474g.f19456b;
        AbstractC2875m.C2876a aVar3 = this.f19472e;
        context2 = this.f19474g.f19456b;
        this.f19470c = aVar.m18533a(context, str, aVar3.m18861a(context2), this, this.f19472e.m18859c());
        if (this.f19470c) {
            handler = this.f19474g.f19457c;
            Message obtainMessage = handler.obtainMessage(1, this.f19472e);
            handler2 = this.f19474g.f19457c;
            j = this.f19474g.f19460f;
            handler2.sendMessageDelayed(obtainMessage, j);
            return;
        }
        this.f19469b = 2;
        try {
            aVar2 = this.f19474g.f19458d;
            context3 = this.f19474g.f19456b;
            aVar2.m18534a(context3, this);
        } catch (IllegalArgumentException unused) {
        }
    }

    /* renamed from: b */
    public final void m19015b(String str) {
        Handler handler;
        C2933a aVar;
        Context context;
        handler = this.f19474g.f19457c;
        handler.removeMessages(1, this.f19472e);
        aVar = this.f19474g.f19458d;
        context = this.f19474g.f19456b;
        aVar.m18534a(context, this);
        this.f19470c = false;
        this.f19469b = 2;
    }

    /* renamed from: a */
    public final void m19019a(ServiceConnection serviceConnection, String str) {
        Context context;
        C2933a unused;
        Context unused2;
        unused = this.f19474g.f19458d;
        unused2 = this.f19474g.f19456b;
        AbstractC2875m.C2876a aVar = this.f19472e;
        context = this.f19474g.f19456b;
        aVar.m18861a(context);
        this.f19468a.add(serviceConnection);
    }

    /* renamed from: b */
    public final void m19016b(ServiceConnection serviceConnection, String str) {
        C2933a unused;
        Context unused2;
        unused = this.f19474g.f19458d;
        unused2 = this.f19474g.f19456b;
        this.f19468a.remove(serviceConnection);
    }

    /* renamed from: a */
    public final boolean m19021a() {
        return this.f19470c;
    }

    /* renamed from: b */
    public final int m19017b() {
        return this.f19469b;
    }

    /* renamed from: a */
    public final boolean m19020a(ServiceConnection serviceConnection) {
        return this.f19468a.contains(serviceConnection);
    }

    /* renamed from: c */
    public final boolean m19014c() {
        return this.f19468a.isEmpty();
    }

    /* renamed from: d */
    public final IBinder m19013d() {
        return this.f19471d;
    }

    /* renamed from: e */
    public final ComponentName m19012e() {
        return this.f19473f;
    }
}
