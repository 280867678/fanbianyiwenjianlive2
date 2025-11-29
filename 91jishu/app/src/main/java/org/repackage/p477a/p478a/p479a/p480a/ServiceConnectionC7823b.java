package org.repackage.p477a.p478a.p479a.p480a;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import org.repackage.p477a.p478a.p479a.AbstractC7819a;

/* renamed from: org.repackage.a.a.a.a.b */
/* loaded from: classes2.dex */
public class ServiceConnectionC7823b implements ServiceConnection {

    /* renamed from: a */
    public final /* synthetic */ C7824c f30829a;

    public ServiceConnectionC7823b(C7824c c7824c) {
        this.f30829a = c7824c;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f30829a.f30830a = AbstractC7819a.AbstractBinderC7820a.m105a(iBinder);
        synchronized (this.f30829a.f30833d) {
            this.f30829a.f30833d.notify();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.f30829a.f30830a = null;
    }
}
