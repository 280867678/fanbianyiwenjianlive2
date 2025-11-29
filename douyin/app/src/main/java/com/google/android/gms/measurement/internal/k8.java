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
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.internal.e;
import com.google.android.gms.common.stats.a;
import com.google.android.gms.common.util.VisibleForTesting;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
@VisibleForTesting
/* loaded from: classes.dex */
public final class k8 implements ServiceConnection, e.a, e.b {
    private volatile boolean o0;
    private volatile x3 p0;
    final /* synthetic */ r7 q0;

    /* JADX INFO: Access modifiers changed from: protected */
    public k8(r7 r7Var) {
        this.q0 = r7Var;
    }

    @WorkerThread
    public final void a(Intent intent) {
        k8 k8Var;
        this.q0.g();
        Context f = this.q0.f();
        a a2 = a.a();
        synchronized (this) {
            if (this.o0) {
                this.q0.b().C().a("Connection attempt already in progress");
                return;
            }
            this.q0.b().C().a("Using local app measurement service");
            this.o0 = true;
            k8Var = this.q0.f6625c;
            a2.a(f, intent, k8Var, TsExtractor.x);
        }
    }

    @WorkerThread
    public final void b() {
        this.q0.g();
        Context f = this.q0.f();
        synchronized (this) {
            if (this.o0) {
                this.q0.b().C().a("Connection attempt already in progress");
            } else if (this.p0 == null || (!this.p0.a() && !this.p0.isConnected())) {
                this.p0 = new x3(f, Looper.getMainLooper(), this, this);
                this.q0.b().C().a("Connecting to remote service");
                this.o0 = true;
                this.p0.n();
            } else {
                this.q0.b().C().a("Already awaiting connection attempt");
            }
        }
    }

    @Override // com.google.android.gms.common.internal.e.a
    @MainThread
    public final void g(int i) {
        a0.a("MeasurementServiceConnection.onConnectionSuspended");
        this.q0.b().B().a("Service connection suspended");
        this.q0.a().a(new o8(this));
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        k8 k8Var;
        a0.a("MeasurementServiceConnection.onServiceConnected");
        synchronized (this) {
            if (iBinder == null) {
                this.o0 = false;
                this.q0.b().u().a("Service connected with null binder");
                return;
            }
            o3 o3Var = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    if (iBinder != null) {
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                        if (queryLocalInterface instanceof o3) {
                            o3Var = (o3) queryLocalInterface;
                        } else {
                            o3Var = new q3(iBinder);
                        }
                    }
                    this.q0.b().C().a("Bound to IMeasurementService interface");
                } else {
                    this.q0.b().u().a("Got binder with a wrong descriptor", interfaceDescriptor);
                }
            } catch (RemoteException unused) {
                this.q0.b().u().a("Service connect failed to get IMeasurementService");
            }
            if (o3Var == null) {
                this.o0 = false;
                try {
                    a a2 = a.a();
                    Context f = this.q0.f();
                    k8Var = this.q0.f6625c;
                    a2.a(f, k8Var);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                this.q0.a().a(new j8(this, o3Var));
            }
        }
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceDisconnected(ComponentName componentName) {
        a0.a("MeasurementServiceConnection.onServiceDisconnected");
        this.q0.b().B().a("Service disconnected");
        this.q0.a().a(new m8(this, componentName));
    }

    @WorkerThread
    public final void a() {
        if (this.p0 != null && (this.p0.isConnected() || this.p0.a())) {
            this.p0.disconnect();
        }
        this.p0 = null;
    }

    @Override // com.google.android.gms.common.internal.e.a
    @MainThread
    public final void a(@Nullable Bundle bundle) {
        a0.a("MeasurementServiceConnection.onConnected");
        synchronized (this) {
            try {
                this.q0.a().a(new l8(this, this.p0.x()));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.p0 = null;
                this.o0 = false;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.e.b
    @MainThread
    public final void a(@NonNull ConnectionResult connectionResult) {
        a0.a("MeasurementServiceConnection.onConnectionFailed");
        w3 p = this.q0.f6673a.p();
        if (p != null) {
            p.x().a("Service connection failed", connectionResult);
        }
        synchronized (this) {
            this.o0 = false;
            this.p0 = null;
        }
        this.q0.a().a(new n8(this));
    }
}
