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
import com.google.android.exoplayer2.extractor.p188ts.TsExtractor;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.AbstractC3215e;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.stats.C3296a;
import com.google.android.gms.common.util.VisibleForTesting;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
@VisibleForTesting
/* renamed from: com.google.android.gms.measurement.internal.ik */
/* loaded from: classes.dex */
public final class ServiceConnectionC4075ik implements ServiceConnection, AbstractC3215e.AbstractC3216a, AbstractC3215e.AbstractC3217b {

    /* renamed from: a */
    final /* synthetic */ C4055hr f23266a;

    /* renamed from: b */
    private volatile boolean f23267b;

    /* renamed from: c */
    private volatile C3953dx f23268c;

    /* JADX INFO: Access modifiers changed from: protected */
    public ServiceConnectionC4075ik(C4055hr hrVar) {
        this.f23266a = hrVar;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m18658a(Intent intent) {
        ServiceConnectionC4075ik ikVar;
        this.f23266a.mo18251j();
        Context G_ = this.f23266a.mo18272G_();
        C3296a a = C3296a.m21121a();
        synchronized (this) {
            if (this.f23267b) {
                this.f23266a.mo18276C_().m19016x().m19014a("Connection attempt already in progress");
                return;
            }
            this.f23266a.mo18276C_().m19016x().m19014a("Using local app measurement service");
            this.f23267b = true;
            ikVar = this.f23266a.f23183a;
            a.m21120a(G_, intent, ikVar, TsExtractor.f16804l);
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final void m18660a() {
        if (this.f23268c != null && (this.f23268c.m21556b() || this.f23268c.m21552c())) {
            this.f23268c.mo21275a();
        }
        this.f23268c = null;
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ServiceConnectionC4075ik ikVar;
        C3156aa.m21628b("MeasurementServiceConnection.onServiceConnected");
        synchronized (this) {
            if (iBinder == null) {
                this.f23267b = false;
                this.f23266a.mo18276C_().m19035I_().m19014a("Service connected with null binder");
                return;
            }
            C3946dq dqVar = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    if (iBinder != null) {
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                        if (queryLocalInterface instanceof AbstractC3944do) {
                            dqVar = (AbstractC3944do) queryLocalInterface;
                        } else {
                            dqVar = new C3946dq(iBinder);
                        }
                    }
                    this.f23266a.mo18276C_().m19016x().m19014a("Bound to IMeasurementService interface");
                } else {
                    this.f23266a.mo18276C_().m19035I_().m19013a("Got binder with a wrong descriptor", interfaceDescriptor);
                }
            } catch (RemoteException unused) {
                this.f23266a.mo18276C_().m19035I_().m19014a("Service connect failed to get IMeasurementService");
            }
            if (dqVar == null) {
                this.f23267b = false;
                try {
                    C3296a a = C3296a.m21121a();
                    Context G_ = this.f23266a.mo18272G_();
                    ikVar = this.f23266a.f23183a;
                    a.m21119a(G_, ikVar);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                this.f23266a.mo18275D_().m18946a(new RunnableC4074ij(this, dqVar));
            }
        }
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceDisconnected(ComponentName componentName) {
        C3156aa.m21628b("MeasurementServiceConnection.onServiceDisconnected");
        this.f23266a.mo18276C_().m19017w().m19014a("Service disconnected");
        this.f23266a.mo18275D_().m18946a(new RunnableC4077im(this, componentName));
    }

    @WorkerThread
    /* renamed from: b */
    public final void m18654b() {
        this.f23266a.mo18251j();
        Context G_ = this.f23266a.mo18272G_();
        synchronized (this) {
            if (this.f23267b) {
                this.f23266a.mo18276C_().m19016x().m19014a("Connection attempt already in progress");
            } else if (this.f23268c == null || (!this.f23268c.m21552c() && !this.f23268c.m21556b())) {
                this.f23268c = new C3953dx(G_, Looper.getMainLooper(), this, this);
                this.f23266a.mo18276C_().m19016x().m19014a("Connecting to remote service");
                this.f23267b = true;
                this.f23268c.mo21265r();
            } else {
                this.f23266a.mo18276C_().m19016x().m19014a("Already awaiting connection attempt");
            }
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC3215e.AbstractC3216a
    @MainThread
    /* renamed from: a */
    public final void mo18657a(@Nullable Bundle bundle) {
        C3156aa.m21628b("MeasurementServiceConnection.onConnected");
        synchronized (this) {
            try {
                this.f23266a.mo18275D_().m18946a(new RunnableC4076il(this, this.f23268c.m21531y()));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.f23268c = null;
                this.f23267b = false;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC3215e.AbstractC3216a
    @MainThread
    /* renamed from: a */
    public final void mo18659a(int i) {
        C3156aa.m21628b("MeasurementServiceConnection.onConnectionSuspended");
        this.f23266a.mo18276C_().m19017w().m19014a("Service connection suspended");
        this.f23266a.mo18275D_().m18946a(new RunnableC4079io(this));
    }

    @Override // com.google.android.gms.common.internal.AbstractC3215e.AbstractC3217b
    @MainThread
    /* renamed from: a */
    public final void mo18656a(@NonNull ConnectionResult connectionResult) {
        C3156aa.m21628b("MeasurementServiceConnection.onConnectionFailed");
        C3952dw d = this.f23266a.f23060x.m18910d();
        if (d != null) {
            d.m19021e().m19013a("Service connection failed", connectionResult);
        }
        synchronized (this) {
            this.f23267b = false;
            this.f23268c = null;
        }
        this.f23266a.mo18275D_().m18946a(new RunnableC4078in(this));
    }
}
