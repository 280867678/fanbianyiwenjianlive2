package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.d;
import com.google.android.gms.dynamic.f;
import com.google.android.gms.internal.measurement.ec;
import com.google.android.gms.internal.measurement.fc;
import com.google.android.gms.internal.measurement.y9;
import com.google.android.gms.internal.measurement.zb;
import com.google.android.gms.internal.measurement.zzv;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-sdk@@17.2.0 */
@DynamiteApi
/* loaded from: classes.dex */
public class AppMeasurementDynamiteService extends y9 {
    @VisibleForTesting

    /* renamed from: d  reason: collision with root package name */
    b5 f6413d = null;
    private Map<Integer, g6> e = new b.b.a();

    /* compiled from: com.google.android.gms:play-services-measurement-sdk@@17.2.0 */
    /* loaded from: classes.dex */
    class a implements c6 {

        /* renamed from: a  reason: collision with root package name */
        private ec f6414a;

        a(ec ecVar) {
            this.f6414a = ecVar;
        }

        @Override // com.google.android.gms.measurement.internal.c6
        public final void a(String str, String str2, Bundle bundle, long j) {
            try {
                this.f6414a.a(str, str2, bundle, j);
            } catch (RemoteException e) {
                AppMeasurementDynamiteService.this.f6413d.b().x().a("Event interceptor threw exception", e);
            }
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-sdk@@17.2.0 */
    /* loaded from: classes.dex */
    class b implements g6 {

        /* renamed from: a  reason: collision with root package name */
        private ec f6416a;

        b(ec ecVar) {
            this.f6416a = ecVar;
        }

        @Override // com.google.android.gms.measurement.internal.g6
        public final void a(String str, String str2, Bundle bundle, long j) {
            try {
                this.f6416a.a(str, str2, bundle, j);
            } catch (RemoteException e) {
                AppMeasurementDynamiteService.this.f6413d.b().x().a("Event listener threw exception", e);
            }
        }
    }

    private final void a(zb zbVar, String str) {
        this.f6413d.v().a(zbVar, str);
    }

    private final void zza() {
        if (this.f6413d == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void beginAdUnitExposure(String str, long j) throws RemoteException {
        zza();
        this.f6413d.H().a(str, j);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException {
        zza();
        this.f6413d.u().c(str, str2, bundle);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void endAdUnitExposure(String str, long j) throws RemoteException {
        zza();
        this.f6413d.H().b(str, j);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void generateEventId(zb zbVar) throws RemoteException {
        zza();
        this.f6413d.v().a(zbVar, this.f6413d.v().u());
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void getAppInstanceId(zb zbVar) throws RemoteException {
        zza();
        this.f6413d.a().a(new g7(this, zbVar));
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void getCachedAppInstanceId(zb zbVar) throws RemoteException {
        zza();
        a(zbVar, this.f6413d.u().H());
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void getConditionalUserProperties(String str, String str2, zb zbVar) throws RemoteException {
        zza();
        this.f6413d.a().a(new h8(this, zbVar, str, str2));
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void getCurrentScreenClass(zb zbVar) throws RemoteException {
        zza();
        a(zbVar, this.f6413d.u().K());
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void getCurrentScreenName(zb zbVar) throws RemoteException {
        zza();
        a(zbVar, this.f6413d.u().J());
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void getGmpAppId(zb zbVar) throws RemoteException {
        zza();
        a(zbVar, this.f6413d.u().L());
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void getMaxUserProperties(String str, zb zbVar) throws RemoteException {
        zza();
        this.f6413d.u();
        a0.b(str);
        this.f6413d.v().a(zbVar, 25);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void getTestFlag(zb zbVar, int i) throws RemoteException {
        zza();
        if (i == 0) {
            this.f6413d.v().a(zbVar, this.f6413d.u().D());
        } else if (i == 1) {
            this.f6413d.v().a(zbVar, this.f6413d.u().E().longValue());
        } else if (i == 2) {
            s9 v = this.f6413d.v();
            double doubleValue = this.f6413d.u().G().doubleValue();
            Bundle bundle = new Bundle();
            bundle.putDouble("r", doubleValue);
            try {
                zbVar.b(bundle);
            } catch (RemoteException e) {
                v.f6673a.b().x().a("Error returning double value to wrapper", e);
            }
        } else if (i == 3) {
            this.f6413d.v().a(zbVar, this.f6413d.u().F().intValue());
        } else if (i == 4) {
            this.f6413d.v().a(zbVar, this.f6413d.u().C().booleanValue());
        }
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void getUserProperties(String str, String str2, boolean z, zb zbVar) throws RemoteException {
        zza();
        this.f6413d.a().a(new i9(this, zbVar, str, str2, z));
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void initForTests(Map map) throws RemoteException {
        zza();
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void initialize(d dVar, zzv zzvVar, long j) throws RemoteException {
        Context context = (Context) f.c(dVar);
        b5 b5Var = this.f6413d;
        if (b5Var == null) {
            this.f6413d = b5.a(context, zzvVar);
        } else {
            b5Var.b().x().a("Attempting to initialize multiple times");
        }
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void isDataCollectionEnabled(zb zbVar) throws RemoteException {
        zza();
        this.f6413d.a().a(new w9(this, zbVar));
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) throws RemoteException {
        zza();
        this.f6413d.u().a(str, str2, bundle, z, z2, j);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void logEventAndBundle(String str, String str2, Bundle bundle, zb zbVar, long j) throws RemoteException {
        zza();
        a0.b(str2);
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", "app");
        this.f6413d.a().a(new f6(this, zbVar, new zzan(str2, new zzam(bundle), "app", j), str));
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void logHealthData(int i, String str, d dVar, d dVar2, d dVar3) throws RemoteException {
        zza();
        Object obj = null;
        Object c2 = dVar == null ? null : f.c(dVar);
        Object c3 = dVar2 == null ? null : f.c(dVar2);
        if (dVar3 != null) {
            obj = f.c(dVar3);
        }
        this.f6413d.b().a(i, true, false, str, c2, c3, obj);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void onActivityCreated(d dVar, Bundle bundle, long j) throws RemoteException {
        zza();
        b7 b7Var = this.f6413d.u().f6518c;
        if (b7Var != null) {
            this.f6413d.u().B();
            b7Var.onActivityCreated((Activity) f.c(dVar), bundle);
        }
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void onActivityDestroyed(d dVar, long j) throws RemoteException {
        zza();
        b7 b7Var = this.f6413d.u().f6518c;
        if (b7Var != null) {
            this.f6413d.u().B();
            b7Var.onActivityDestroyed((Activity) f.c(dVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void onActivityPaused(d dVar, long j) throws RemoteException {
        zza();
        b7 b7Var = this.f6413d.u().f6518c;
        if (b7Var != null) {
            this.f6413d.u().B();
            b7Var.onActivityPaused((Activity) f.c(dVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void onActivityResumed(d dVar, long j) throws RemoteException {
        zza();
        b7 b7Var = this.f6413d.u().f6518c;
        if (b7Var != null) {
            this.f6413d.u().B();
            b7Var.onActivityResumed((Activity) f.c(dVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void onActivitySaveInstanceState(d dVar, zb zbVar, long j) throws RemoteException {
        zza();
        b7 b7Var = this.f6413d.u().f6518c;
        Bundle bundle = new Bundle();
        if (b7Var != null) {
            this.f6413d.u().B();
            b7Var.onActivitySaveInstanceState((Activity) f.c(dVar), bundle);
        }
        try {
            zbVar.b(bundle);
        } catch (RemoteException e) {
            this.f6413d.b().x().a("Error returning bundle value to wrapper", e);
        }
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void onActivityStarted(d dVar, long j) throws RemoteException {
        zza();
        b7 b7Var = this.f6413d.u().f6518c;
        if (b7Var != null) {
            this.f6413d.u().B();
            b7Var.onActivityStarted((Activity) f.c(dVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void onActivityStopped(d dVar, long j) throws RemoteException {
        zza();
        b7 b7Var = this.f6413d.u().f6518c;
        if (b7Var != null) {
            this.f6413d.u().B();
            b7Var.onActivityStopped((Activity) f.c(dVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void performAction(Bundle bundle, zb zbVar, long j) throws RemoteException {
        zza();
        zbVar.b(null);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void registerOnMeasurementEventListener(ec ecVar) throws RemoteException {
        zza();
        g6 g6Var = this.e.get(Integer.valueOf(ecVar.zza()));
        if (g6Var == null) {
            g6Var = new b(ecVar);
            this.e.put(Integer.valueOf(ecVar.zza()), g6Var);
        }
        this.f6413d.u().a(g6Var);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void resetAnalyticsData(long j) throws RemoteException {
        zza();
        this.f6413d.u().d(j);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void setConditionalUserProperty(Bundle bundle, long j) throws RemoteException {
        zza();
        if (bundle == null) {
            this.f6413d.b().u().a("Conditional user property must not be null");
        } else {
            this.f6413d.u().a(bundle, j);
        }
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void setCurrentScreen(d dVar, String str, String str2, long j) throws RemoteException {
        zza();
        this.f6413d.D().a((Activity) f.c(dVar), str, str2);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void setDataCollectionEnabled(boolean z) throws RemoteException {
        zza();
        this.f6413d.u().b(z);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void setEventInterceptor(ec ecVar) throws RemoteException {
        zza();
        i6 u = this.f6413d.u();
        a aVar = new a(ecVar);
        u.d();
        u.x();
        u.a().a(new q6(u, aVar));
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void setInstanceIdProvider(fc fcVar) throws RemoteException {
        zza();
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void setMeasurementEnabled(boolean z, long j) throws RemoteException {
        zza();
        this.f6413d.u().a(z);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void setMinimumSessionDuration(long j) throws RemoteException {
        zza();
        this.f6413d.u().a(j);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void setSessionTimeoutDuration(long j) throws RemoteException {
        zza();
        this.f6413d.u().b(j);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void setUserId(String str, long j) throws RemoteException {
        zza();
        this.f6413d.u().a(null, FileDownloadModel.C0, str, true, j);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void setUserProperty(String str, String str2, d dVar, boolean z, long j) throws RemoteException {
        zza();
        this.f6413d.u().a(str, str2, f.c(dVar), z, j);
    }

    @Override // com.google.android.gms.internal.measurement.za
    public void unregisterOnMeasurementEventListener(ec ecVar) throws RemoteException {
        zza();
        g6 remove = this.e.remove(Integer.valueOf(ecVar.zza()));
        if (remove == null) {
            remove = new b(ecVar);
        }
        this.f6413d.u().b(remove);
    }
}
