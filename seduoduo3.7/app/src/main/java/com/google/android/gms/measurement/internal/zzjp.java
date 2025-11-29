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
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.VisibleForTesting;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
@VisibleForTesting
/* loaded from: classes.dex */
public final class zzjp implements ServiceConnection, BaseGmsClient.BaseConnectionCallbacks, BaseGmsClient.BaseOnConnectionFailedListener {

    /* renamed from: a */
    public volatile boolean f21851a;

    /* renamed from: b */
    public volatile zzeu f21852b;

    /* renamed from: c */
    public final /* synthetic */ zziv f21853c;

    public zzjp(zziv zzivVar) {
        this.f21853c = zzivVar;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22198a(Intent intent) {
        zzjp zzjpVar;
        this.f21853c.mo22342c();
        Context f = this.f21853c.mo22088f();
        ConnectionTracker a = ConnectionTracker.m24775a();
        synchronized (this) {
            if (this.f21851a) {
                this.f21853c.mo22086h().m22590A().m22567a("Connection attempt already in progress");
                return;
            }
            this.f21853c.mo22086h().m22590A().m22567a("Using local app measurement service");
            this.f21851a = true;
            zzjpVar = this.f21853c.f21770c;
            a.m24774a(f, intent, zzjpVar, 129);
        }
    }

    @WorkerThread
    /* renamed from: b */
    public final void m22194b() {
        this.f21853c.mo22342c();
        Context f = this.f21853c.mo22088f();
        synchronized (this) {
            if (this.f21851a) {
                this.f21853c.mo22086h().m22590A().m22567a("Connection attempt already in progress");
            } else if (this.f21852b == null || (!this.f21852b.m24892r() && !this.f21852b.m24893q())) {
                this.f21852b = new zzeu(f, Looper.getMainLooper(), this, this);
                this.f21853c.mo22086h().m22590A().m22567a("Connecting to remote service");
                this.f21851a = true;
                this.f21852b.m24933a();
            } else {
                this.f21853c.mo22086h().m22590A().m22567a("Already awaiting connection attempt");
            }
        }
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        zzjp zzjpVar;
        zzep zzepVar;
        Preconditions.m24856a("MeasurementServiceConnection.onServiceConnected");
        synchronized (this) {
            if (iBinder == null) {
                this.f21851a = false;
                this.f21853c.mo22086h().m22576s().m22567a("Service connected with null binder");
                return;
            }
            zzep zzepVar2 = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    if (iBinder != null) {
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                        if (queryLocalInterface instanceof zzep) {
                            zzepVar = (zzep) queryLocalInterface;
                        } else {
                            zzepVar = new zzer(iBinder);
                        }
                        zzepVar2 = zzepVar;
                    }
                    this.f21853c.mo22086h().m22590A().m22567a("Bound to IMeasurementService interface");
                } else {
                    this.f21853c.mo22086h().m22576s().m22566a("Got binder with a wrong descriptor", interfaceDescriptor);
                }
            } catch (RemoteException unused) {
                this.f21853c.mo22086h().m22576s().m22567a("Service connect failed to get IMeasurementService");
            }
            if (zzepVar2 == null) {
                this.f21851a = false;
                try {
                    ConnectionTracker a = ConnectionTracker.m24775a();
                    Context f = this.f21853c.mo22088f();
                    zzjpVar = this.f21853c.f21770c;
                    a.m24773a(f, zzjpVar);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                this.f21853c.mo22087g().m22446a(new zzjo(this, zzepVar2));
            }
        }
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceDisconnected(ComponentName componentName) {
        Preconditions.m24856a("MeasurementServiceConnection.onServiceDisconnected");
        this.f21853c.mo22086h().m22569z().m22567a("Service disconnected");
        this.f21853c.mo22087g().m22446a(new zzjr(this, componentName));
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22200a() {
        if (this.f21852b != null && (this.f21852b.m24893q() || this.f21852b.m24892r())) {
            this.f21852b.m24910c();
        }
        this.f21852b = null;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    @MainThread
    /* renamed from: a */
    public final void mo22197a(@Nullable Bundle bundle) {
        Preconditions.m24856a("MeasurementServiceConnection.onConnected");
        synchronized (this) {
            try {
                this.f21853c.mo22087g().m22446a(new zzjq(this, this.f21852b.m24895m()));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.f21852b = null;
                this.f21851a = false;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    @MainThread
    /* renamed from: a */
    public final void mo22199a(int i) {
        Preconditions.m24856a("MeasurementServiceConnection.onConnectionSuspended");
        this.f21853c.mo22086h().m22569z().m22567a("Service connection suspended");
        this.f21853c.mo22087g().m22446a(new zzjt(this));
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    @MainThread
    /* renamed from: a */
    public final void mo22196a(@NonNull ConnectionResult connectionResult) {
        Preconditions.m24856a("MeasurementServiceConnection.onConnectionFailed");
        zzex p = this.f21853c.f21601a.m22378p();
        if (p != null) {
            p.m22573v().m22566a("Service connection failed", connectionResult);
        }
        synchronized (this) {
            this.f21851a = false;
            this.f21852b = null;
        }
        this.f21853c.mo22087g().m22446a(new zzjs(this));
    }
}
