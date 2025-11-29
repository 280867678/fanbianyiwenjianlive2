package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import com.google.android.gms.common.internal.AbstractC3238m;
import com.google.android.gms.common.stats.C3296a;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.internal.ba */
/* loaded from: classes.dex */
public final class ServiceConnectionC3200ba implements ServiceConnection {

    /* renamed from: a */
    private final Set<ServiceConnection> f21494a = new HashSet();

    /* renamed from: b */
    private int f21495b = 2;

    /* renamed from: c */
    private boolean f21496c;

    /* renamed from: d */
    private IBinder f21497d;

    /* renamed from: e */
    private final AbstractC3238m.C3239a f21498e;

    /* renamed from: f */
    private ComponentName f21499f;

    /* renamed from: g */
    private final /* synthetic */ C3184az f21500g;

    public ServiceConnectionC3200ba(C3184az azVar, AbstractC3238m.C3239a aVar) {
        this.f21500g = azVar;
        this.f21498e = aVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        HashMap hashMap;
        Handler handler;
        hashMap = this.f21500g.f21481a;
        synchronized (hashMap) {
            handler = this.f21500g.f21483c;
            handler.removeMessages(1, this.f21498e);
            this.f21497d = iBinder;
            this.f21499f = componentName;
            for (ServiceConnection serviceConnection : this.f21494a) {
                serviceConnection.onServiceConnected(componentName, iBinder);
            }
            this.f21495b = 1;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        HashMap hashMap;
        Handler handler;
        hashMap = this.f21500g.f21481a;
        synchronized (hashMap) {
            handler = this.f21500g.f21483c;
            handler.removeMessages(1, this.f21498e);
            this.f21497d = null;
            this.f21499f = componentName;
            for (ServiceConnection serviceConnection : this.f21494a) {
                serviceConnection.onServiceDisconnected(componentName);
            }
            this.f21495b = 2;
        }
    }

    /* renamed from: a */
    public final void m21603a(String str) {
        C3296a aVar;
        Context context;
        Context context2;
        C3296a aVar2;
        Context context3;
        Handler handler;
        Handler handler2;
        long j;
        this.f21495b = 3;
        aVar = this.f21500g.f21484d;
        context = this.f21500g.f21482b;
        AbstractC3238m.C3239a aVar3 = this.f21498e;
        context2 = this.f21500g.f21482b;
        this.f21496c = aVar.m21118a(context, str, aVar3.m21446a(context2), this, this.f21498e.m21444c());
        if (this.f21496c) {
            handler = this.f21500g.f21483c;
            Message obtainMessage = handler.obtainMessage(1, this.f21498e);
            handler2 = this.f21500g.f21483c;
            j = this.f21500g.f21486f;
            handler2.sendMessageDelayed(obtainMessage, j);
            return;
        }
        this.f21495b = 2;
        try {
            aVar2 = this.f21500g.f21484d;
            context3 = this.f21500g.f21482b;
            aVar2.m21119a(context3, this);
        } catch (IllegalArgumentException unused) {
        }
    }

    /* renamed from: b */
    public final void m21600b(String str) {
        Handler handler;
        C3296a aVar;
        Context context;
        handler = this.f21500g.f21483c;
        handler.removeMessages(1, this.f21498e);
        aVar = this.f21500g.f21484d;
        context = this.f21500g.f21482b;
        aVar.m21119a(context, this);
        this.f21496c = false;
        this.f21495b = 2;
    }

    /* renamed from: a */
    public final void m21604a(ServiceConnection serviceConnection, String str) {
        Context context;
        C3296a unused;
        Context unused2;
        unused = this.f21500g.f21484d;
        unused2 = this.f21500g.f21482b;
        AbstractC3238m.C3239a aVar = this.f21498e;
        context = this.f21500g.f21482b;
        aVar.m21446a(context);
        this.f21494a.add(serviceConnection);
    }

    /* renamed from: b */
    public final void m21601b(ServiceConnection serviceConnection, String str) {
        C3296a unused;
        Context unused2;
        unused = this.f21500g.f21484d;
        unused2 = this.f21500g.f21482b;
        this.f21494a.remove(serviceConnection);
    }

    /* renamed from: a */
    public final boolean m21606a() {
        return this.f21496c;
    }

    /* renamed from: b */
    public final int m21602b() {
        return this.f21495b;
    }

    /* renamed from: a */
    public final boolean m21605a(ServiceConnection serviceConnection) {
        return this.f21494a.contains(serviceConnection);
    }

    /* renamed from: c */
    public final boolean m21599c() {
        return this.f21494a.isEmpty();
    }

    /* renamed from: d */
    public final IBinder m21598d() {
        return this.f21497d;
    }

    /* renamed from: e */
    public final ComponentName m21597e() {
        return this.f21499f;
    }
}
