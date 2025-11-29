package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import androidx.work.PeriodicWorkRequest;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.gms.common.internal.AbstractC3238m;
import com.google.android.gms.common.stats.C3296a;
import com.google.android.gms.internal.p217b.HandlerC3397e;
import java.util.HashMap;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.internal.az */
/* loaded from: classes.dex */
public final class C3184az extends AbstractC3238m implements Handler.Callback {

    /* renamed from: b */
    private final Context f21482b;

    /* renamed from: c */
    private final Handler f21483c;
    @GuardedBy("mConnectionStatus")

    /* renamed from: a */
    private final HashMap<AbstractC3238m.C3239a, ServiceConnectionC3200ba> f21481a = new HashMap<>();

    /* renamed from: d */
    private final C3296a f21484d = C3296a.m21121a();

    /* renamed from: e */
    private final long f21485e = DefaultRenderersFactory.f15193a;

    /* renamed from: f */
    private final long f21486f = PeriodicWorkRequest.f10055b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3184az(Context context) {
        this.f21482b = context.getApplicationContext();
        this.f21483c = new HandlerC3397e(context.getMainLooper(), this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.internal.AbstractC3238m
    /* renamed from: a */
    public final boolean mo21453a(AbstractC3238m.C3239a aVar, ServiceConnection serviceConnection, String str) {
        boolean a;
        C3156aa.m21634a(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f21481a) {
            ServiceConnectionC3200ba baVar = this.f21481a.get(aVar);
            if (baVar == null) {
                baVar = new ServiceConnectionC3200ba(this, aVar);
                baVar.m21604a(serviceConnection, str);
                baVar.m21603a(str);
                this.f21481a.put(aVar, baVar);
            } else {
                this.f21483c.removeMessages(0, aVar);
                if (!baVar.m21605a(serviceConnection)) {
                    baVar.m21604a(serviceConnection, str);
                    switch (baVar.m21602b()) {
                        case 1:
                            serviceConnection.onServiceConnected(baVar.m21597e(), baVar.m21598d());
                            break;
                        case 2:
                            baVar.m21603a(str);
                            break;
                    }
                } else {
                    String valueOf = String.valueOf(aVar);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(valueOf);
                    throw new IllegalStateException(sb.toString());
                }
            }
            a = baVar.m21606a();
        }
        return a;
    }

    @Override // com.google.android.gms.common.internal.AbstractC3238m
    /* renamed from: b */
    protected final void mo21449b(AbstractC3238m.C3239a aVar, ServiceConnection serviceConnection, String str) {
        C3156aa.m21634a(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f21481a) {
            ServiceConnectionC3200ba baVar = this.f21481a.get(aVar);
            if (baVar == null) {
                String valueOf = String.valueOf(aVar);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 50);
                sb.append("Nonexistent connection status for service config: ");
                sb.append(valueOf);
                throw new IllegalStateException(sb.toString());
            } else if (baVar.m21605a(serviceConnection)) {
                baVar.m21601b(serviceConnection, str);
                if (baVar.m21599c()) {
                    this.f21483c.sendMessageDelayed(this.f21483c.obtainMessage(0, aVar), this.f21485e);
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
        switch (message.what) {
            case 0:
                synchronized (this.f21481a) {
                    AbstractC3238m.C3239a aVar = (AbstractC3238m.C3239a) message.obj;
                    ServiceConnectionC3200ba baVar = this.f21481a.get(aVar);
                    if (baVar != null && baVar.m21599c()) {
                        if (baVar.m21606a()) {
                            baVar.m21600b("GmsClientSupervisor");
                        }
                        this.f21481a.remove(aVar);
                    }
                }
                return true;
            case 1:
                synchronized (this.f21481a) {
                    AbstractC3238m.C3239a aVar2 = (AbstractC3238m.C3239a) message.obj;
                    ServiceConnectionC3200ba baVar2 = this.f21481a.get(aVar2);
                    if (baVar2 != null && baVar2.m21602b() == 3) {
                        String valueOf = String.valueOf(aVar2);
                        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 47);
                        sb.append("Timeout waiting for ServiceConnection callback ");
                        sb.append(valueOf);
                        Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                        ComponentName e = baVar2.m21597e();
                        if (e == null) {
                            e = aVar2.m21445b();
                        }
                        if (e == null) {
                            e = new ComponentName(aVar2.m21447a(), "unknown");
                        }
                        baVar2.onServiceDisconnected(e);
                    }
                }
                return true;
            default:
                return false;
        }
    }
}
