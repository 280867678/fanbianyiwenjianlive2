package org.repackage.p486a.p487a.p488a.p489a;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import org.repackage.p486a.p487a.p488a.AbstractC8195a;

/* renamed from: org.repackage.a.a.a.a.b */
/* loaded from: classes2.dex */
public class ServiceConnectionC8199b implements ServiceConnection {

    /* renamed from: a */
    public final /* synthetic */ C8200c f31727a;

    public ServiceConnectionC8199b(C8200c c8200c) {
        this.f31727a = c8200c;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f31727a.f31728a = AbstractC8195a.AbstractBinderC8196a.m105a(iBinder);
        synchronized (this.f31727a.f31731d) {
            this.f31727a.f31731d.notify();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.f31727a.f31728a = null;
    }
}
