package org.repackage.p481a.p482a.p483a.p484a;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import org.repackage.p481a.p482a.p483a.AbstractC7791a;

/* renamed from: org.repackage.a.a.a.a.b */
/* loaded from: classes2.dex */
public class ServiceConnectionC7795b implements ServiceConnection {

    /* renamed from: a */
    public final /* synthetic */ C7796c f27980a;

    public ServiceConnectionC7795b(C7796c c7796c) {
        this.f27980a = c7796c;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f27980a.f27981a = AbstractC7791a.AbstractBinderC7792a.m32790a(iBinder);
        synchronized (this.f27980a.f27984d) {
            this.f27980a.f27984d.notify();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.f27980a.f27981a = null;
    }
}
