package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.exoplayer2.extractor.p168ts.TsExtractor;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.AbstractC2852e;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.stats.C2933a;
import com.google.android.gms.common.util.VisibleForTesting;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
@VisibleForTesting
/* renamed from: com.google.android.gms.measurement.internal.ik */
/* loaded from: classes.dex */
public final class ServiceConnectionC3712ik implements ServiceConnection, AbstractC2852e.AbstractC2853a, AbstractC2852e.AbstractC2854b {

    /* renamed from: a */
    final /* synthetic */ C3692hr f21240a;

    /* renamed from: b */
    private volatile boolean f21241b;

    /* renamed from: c */
    private volatile C3590dx f21242c;

    /* JADX INFO: Access modifiers changed from: protected */
    public ServiceConnectionC3712ik(C3692hr hrVar) {
        this.f21240a = hrVar;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m16073a(Intent intent) {
        ServiceConnectionC3712ik ikVar;
        this.f21240a.mo15665j();
        Context H_ = this.f21240a.mo15686H_();
        C2933a a = C2933a.m18536a();
        synchronized (this) {
            if (this.f21241b) {
                this.f21240a.mo15690D_().m16431x().m16429a("Connection attempt already in progress");
                return;
            }
            this.f21240a.mo15690D_().m16431x().m16429a("Using local app measurement service");
            this.f21241b = true;
            ikVar = this.f21240a.f21157a;
            a.m18535a(H_, intent, ikVar, TsExtractor.f14778l);
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final void m16075a() {
        if (this.f21242c != null && (this.f21242c.m18971b() || this.f21242c.m18967c())) {
            this.f21242c.mo18690a();
        }
        this.f21242c = null;
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ServiceConnectionC3712ik ikVar;
        C2793aa.m19043b("MeasurementServiceConnection.onServiceConnected");
        synchronized (this) {
            if (iBinder == null) {
                this.f21241b = false;
                this.f21240a.mo15690D_().m16450J_().m16429a("Service connected with null binder");
                return;
            }
            C3583dq dqVar = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    if (iBinder != null) {
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                        if (queryLocalInterface instanceof AbstractC3581do) {
                            dqVar = (AbstractC3581do) queryLocalInterface;
                        } else {
                            dqVar = new C3583dq(iBinder);
                        }
                    }
                    this.f21240a.mo15690D_().m16431x().m16429a("Bound to IMeasurementService interface");
                } else {
                    this.f21240a.mo15690D_().m16450J_().m16428a("Got binder with a wrong descriptor", interfaceDescriptor);
                }
            } catch (RemoteException unused) {
                this.f21240a.mo15690D_().m16450J_().m16429a("Service connect failed to get IMeasurementService");
            }
            if (dqVar == null) {
                this.f21241b = false;
                try {
                    C2933a a = C2933a.m18536a();
                    Context H_ = this.f21240a.mo15686H_();
                    ikVar = this.f21240a.f21157a;
                    a.m18534a(H_, ikVar);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                this.f21240a.mo15689E_().m16361a(new RunnableC3711ij(this, dqVar));
            }
        }
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceDisconnected(ComponentName componentName) {
        C2793aa.m19043b("MeasurementServiceConnection.onServiceDisconnected");
        this.f21240a.mo15690D_().m16432w().m16429a("Service disconnected");
        this.f21240a.mo15689E_().m16361a(new RunnableC3714im(this, componentName));
    }

    @WorkerThread
    /* renamed from: b */
    public final void m16069b() {
        this.f21240a.mo15665j();
        Context H_ = this.f21240a.mo15686H_();
        synchronized (this) {
            if (this.f21241b) {
                this.f21240a.mo15690D_().m16431x().m16429a("Connection attempt already in progress");
            } else if (this.f21242c == null || (!this.f21242c.m18967c() && !this.f21242c.m18971b())) {
                this.f21242c = new C3590dx(H_, Looper.getMainLooper(), this, this);
                this.f21240a.mo15690D_().m16431x().m16429a("Connecting to remote service");
                this.f21241b = true;
                this.f21242c.mo18680r();
            } else {
                this.f21240a.mo15690D_().m16431x().m16429a("Already awaiting connection attempt");
            }
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC2852e.AbstractC2853a
    @MainThread
    /* renamed from: a */
    public final void mo16072a(@Nullable Bundle bundle) {
        C2793aa.m19043b("MeasurementServiceConnection.onConnected");
        synchronized (this) {
            try {
                this.f21240a.mo15689E_().m16361a(new RunnableC3713il(this, this.f21242c.m18946y()));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.f21242c = null;
                this.f21241b = false;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC2852e.AbstractC2853a
    @MainThread
    /* renamed from: a */
    public final void mo16074a(int i) {
        C2793aa.m19043b("MeasurementServiceConnection.onConnectionSuspended");
        this.f21240a.mo15690D_().m16432w().m16429a("Service connection suspended");
        this.f21240a.mo15689E_().m16361a(new RunnableC3716io(this));
    }

    @Override // com.google.android.gms.common.internal.AbstractC2852e.AbstractC2854b
    @MainThread
    /* renamed from: a */
    public final void mo16071a(@NonNull ConnectionResult connectionResult) {
        C2793aa.m19043b("MeasurementServiceConnection.onConnectionFailed");
        C3589dw d = this.f21240a.f21034x.m16325d();
        if (d != null) {
            d.m16436e().m16428a("Service connection failed", connectionResult);
        }
        synchronized (this) {
            this.f21241b = false;
            this.f21242c = null;
        }
        this.f21240a.mo15689E_().m16361a(new RunnableC3715in(this));
    }
}
