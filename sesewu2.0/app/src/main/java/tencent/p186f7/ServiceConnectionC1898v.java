package tencent.p186f7;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.f7.v */
/* loaded from: classes.dex */
public final class ServiceConnectionC1898v implements ServiceConnection {

    /* renamed from: a */
    public final int f9030a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC1864b f9031b;

    public ServiceConnectionC1898v(AbstractC1864b bVar, int i) {
        this.f9031b = bVar;
        this.f9030a = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        AbstractC1881h hVar;
        AbstractC1864b bVar = this.f9031b;
        if (iBinder == null) {
            AbstractC1864b.m8678f(bVar, 16);
            return;
        }
        synchronized (bVar.f8951g) {
            AbstractC1864b bVar2 = this.f9031b;
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            if (queryLocalInterface == null || !(queryLocalInterface instanceof AbstractC1881h)) {
                hVar = new C1889m(iBinder);
            } else {
                hVar = (AbstractC1881h) queryLocalInterface;
            }
            bVar2.f8952h = hVar;
        }
        AbstractC1864b bVar3 = this.f9031b;
        int i = this.f9030a;
        Handler handler = bVar3.f8949e;
        handler.sendMessage(handler.obtainMessage(7, i, -1, new C1900x(bVar3, 0)));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        AbstractC1864b bVar;
        synchronized (this.f9031b.f8951g) {
            bVar = this.f9031b;
            bVar.f8952h = null;
        }
        Handler handler = bVar.f8949e;
        handler.sendMessage(handler.obtainMessage(6, this.f9030a, 1));
    }
}
