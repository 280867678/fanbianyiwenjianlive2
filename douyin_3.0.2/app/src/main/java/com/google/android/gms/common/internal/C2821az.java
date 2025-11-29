package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import androidx.work.PeriodicWorkRequest;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.gms.common.internal.AbstractC2875m;
import com.google.android.gms.common.stats.C2933a;
import com.google.android.gms.internal.p197b.HandlerC3034e;
import java.util.HashMap;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.internal.az */
/* loaded from: classes.dex */
public final class C2821az extends AbstractC2875m implements Handler.Callback {

    /* renamed from: b */
    private final Context f19456b;

    /* renamed from: c */
    private final Handler f19457c;
    @GuardedBy("mConnectionStatus")

    /* renamed from: a */
    private final HashMap<AbstractC2875m.C2876a, ServiceConnectionC2837ba> f19455a = new HashMap<>();

    /* renamed from: d */
    private final C2933a f19458d = C2933a.m18536a();

    /* renamed from: e */
    private final long f19459e = DefaultRenderersFactory.f13167a;

    /* renamed from: f */
    private final long f19460f = PeriodicWorkRequest.f8100b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2821az(Context context) {
        this.f19456b = context.getApplicationContext();
        this.f19457c = new HandlerC3034e(context.getMainLooper(), this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.internal.AbstractC2875m
    /* renamed from: a */
    public final boolean mo18868a(AbstractC2875m.C2876a aVar, ServiceConnection serviceConnection, String str) {
        boolean a;
        C2793aa.m19049a(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f19455a) {
            ServiceConnectionC2837ba baVar = this.f19455a.get(aVar);
            if (baVar == null) {
                baVar = new ServiceConnectionC2837ba(this, aVar);
                baVar.m19019a(serviceConnection, str);
                baVar.m19018a(str);
                this.f19455a.put(aVar, baVar);
            } else {
                this.f19457c.removeMessages(0, aVar);
                if (!baVar.m19020a(serviceConnection)) {
                    baVar.m19019a(serviceConnection, str);
                    switch (baVar.m19017b()) {
                        case 1:
                            serviceConnection.onServiceConnected(baVar.m19012e(), baVar.m19013d());
                            break;
                        case 2:
                            baVar.m19018a(str);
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
            a = baVar.m19021a();
        }
        return a;
    }

    @Override // com.google.android.gms.common.internal.AbstractC2875m
    /* renamed from: b */
    protected final void mo18864b(AbstractC2875m.C2876a aVar, ServiceConnection serviceConnection, String str) {
        C2793aa.m19049a(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f19455a) {
            ServiceConnectionC2837ba baVar = this.f19455a.get(aVar);
            if (baVar == null) {
                String valueOf = String.valueOf(aVar);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 50);
                sb.append("Nonexistent connection status for service config: ");
                sb.append(valueOf);
                throw new IllegalStateException(sb.toString());
            } else if (baVar.m19020a(serviceConnection)) {
                baVar.m19016b(serviceConnection, str);
                if (baVar.m19014c()) {
                    this.f19457c.sendMessageDelayed(this.f19457c.obtainMessage(0, aVar), this.f19459e);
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
                synchronized (this.f19455a) {
                    AbstractC2875m.C2876a aVar = (AbstractC2875m.C2876a) message.obj;
                    ServiceConnectionC2837ba baVar = this.f19455a.get(aVar);
                    if (baVar != null && baVar.m19014c()) {
                        if (baVar.m19021a()) {
                            baVar.m19015b("GmsClientSupervisor");
                        }
                        this.f19455a.remove(aVar);
                    }
                }
                return true;
            case 1:
                synchronized (this.f19455a) {
                    AbstractC2875m.C2876a aVar2 = (AbstractC2875m.C2876a) message.obj;
                    ServiceConnectionC2837ba baVar2 = this.f19455a.get(aVar2);
                    if (baVar2 != null && baVar2.m19017b() == 3) {
                        String valueOf = String.valueOf(aVar2);
                        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 47);
                        sb.append("Timeout waiting for ServiceConnection callback ");
                        sb.append(valueOf);
                        Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                        ComponentName e = baVar2.m19012e();
                        if (e == null) {
                            e = aVar2.m18860b();
                        }
                        if (e == null) {
                            e = new ComponentName(aVar2.m18862a(), "unknown");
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
