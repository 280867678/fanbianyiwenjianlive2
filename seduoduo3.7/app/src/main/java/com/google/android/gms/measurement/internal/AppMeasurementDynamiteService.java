package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.measurement.zzab;
import com.google.android.gms.internal.measurement.zzac;
import com.google.android.gms.internal.measurement.zzae;
import com.google.android.gms.internal.measurement.zzmb;
import com.google.android.gms.internal.measurement.zznr;
import com.google.android.gms.internal.measurement.zzu;
import com.google.android.gms.internal.measurement.zzw;
import com.lody.virtual.client.ipc.ServiceManagerNative;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-sdk@@17.5.0 */
@DynamiteApi
/* loaded from: classes.dex */
public class AppMeasurementDynamiteService extends zzu {
    @VisibleForTesting

    /* renamed from: a */
    public zzgb f21052a = null;

    /* renamed from: b */
    public Map<Integer, zzhc> f21053b = new ArrayMap();

    /* compiled from: com.google.android.gms:play-services-measurement-sdk@@17.5.0 */
    /* loaded from: classes.dex */
    class zza implements zzhc {

        /* renamed from: a */
        public zzab f21054a;

        public zza(zzab zzabVar) {
            this.f21054a = zzabVar;
        }

        @Override // com.google.android.gms.measurement.internal.zzhc
        /* renamed from: a */
        public final void mo16645a(String str, String str2, Bundle bundle, long j) {
            try {
                this.f21054a.mo24579a(str, str2, bundle, j);
            } catch (RemoteException e) {
                AppMeasurementDynamiteService.this.f21052a.mo22086h().m22573v().m22566a("Event listener threw exception", e);
            }
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-sdk@@17.5.0 */
    /* loaded from: classes.dex */
    class zzb implements zzhd {

        /* renamed from: a */
        public zzab f21056a;

        public zzb(zzab zzabVar) {
            this.f21056a = zzabVar;
        }

        @Override // com.google.android.gms.measurement.internal.zzhd
        /* renamed from: a */
        public final void mo22326a(String str, String str2, Bundle bundle, long j) {
            try {
                this.f21056a.mo24579a(str, str2, bundle, j);
            } catch (RemoteException e) {
                AppMeasurementDynamiteService.this.f21052a.mo22086h().m22573v().m22566a("Event interceptor threw exception", e);
            }
        }
    }

    /* renamed from: a */
    public final void m22855a(zzw zzwVar, String str) {
        this.f21052a.m22373u().m22013a(zzwVar, str);
    }

    /* renamed from: b */
    public final void m22854b() {
        if (this.f21052a == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void beginAdUnitExposure(String str, long j) throws RemoteException {
        m22854b();
        this.f21052a.m22402G().m22849a(str, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException {
        m22854b();
        this.f21052a.m22374t().m22276c(str, str2, bundle);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void clearMeasurementEnabled(long j) throws RemoteException {
        m22854b();
        this.f21052a.m22374t().m22301a((Boolean) null);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void endAdUnitExposure(String str, long j) throws RemoteException {
        m22854b();
        this.f21052a.m22402G().m22845b(str, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void generateEventId(zzw zzwVar) throws RemoteException {
        m22854b();
        this.f21052a.m22373u().m22015a(zzwVar, this.f21052a.m22373u().m21962s());
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void getAppInstanceId(zzw zzwVar) throws RemoteException {
        m22854b();
        this.f21052a.mo22087g().m22446a(new zzh(this, zzwVar));
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void getCachedAppInstanceId(zzw zzwVar) throws RemoteException {
        m22854b();
        m22855a(zzwVar, this.f21052a.m22374t().m22319G());
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void getConditionalUserProperties(String str, String str2, zzw zzwVar) throws RemoteException {
        m22854b();
        this.f21052a.mo22087g().m22446a(new zzl(this, zzwVar, str, str2));
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void getCurrentScreenClass(zzw zzwVar) throws RemoteException {
        m22854b();
        m22855a(zzwVar, this.f21052a.m22374t().m22316J());
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void getCurrentScreenName(zzw zzwVar) throws RemoteException {
        m22854b();
        m22855a(zzwVar, this.f21052a.m22374t().m22317I());
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void getGmpAppId(zzw zzwVar) throws RemoteException {
        m22854b();
        m22855a(zzwVar, this.f21052a.m22374t().m22315K());
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void getMaxUserProperties(String str, zzw zzwVar) throws RemoteException {
        m22854b();
        this.f21052a.m22374t();
        Preconditions.m24851b(str);
        this.f21052a.m22373u().m22016a(zzwVar, 25);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void getTestFlag(zzw zzwVar, int i) throws RemoteException {
        m22854b();
        if (i == 0) {
            this.f21052a.m22373u().m22013a(zzwVar, this.f21052a.m22374t().m22323C());
        } else if (i == 1) {
            this.f21052a.m22373u().m22015a(zzwVar, this.f21052a.m22374t().m22322D().longValue());
        } else if (i == 2) {
            zzkx u = this.f21052a.m22373u();
            double doubleValue = this.f21052a.m22374t().m22320F().doubleValue();
            Bundle bundle = new Bundle();
            bundle.putDouble("r", doubleValue);
            try {
                zzwVar.mo22864a(bundle);
            } catch (RemoteException e) {
                u.f21601a.mo22086h().m22573v().m22566a("Error returning double value to wrapper", e);
            }
        } else if (i == 3) {
            this.f21052a.m22373u().m22016a(zzwVar, this.f21052a.m22374t().m22321E().intValue());
        } else if (i == 4) {
            this.f21052a.m22373u().m22011a(zzwVar, this.f21052a.m22374t().m22324B().booleanValue());
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void getUserProperties(String str, String str2, boolean z, zzw zzwVar) throws RemoteException {
        m22854b();
        this.f21052a.mo22087g().m22446a(new zzi(this, zzwVar, str, str2, z));
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void initForTests(Map map) throws RemoteException {
        m22854b();
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void initialize(IObjectWrapper iObjectWrapper, zzae zzaeVar, long j) throws RemoteException {
        Context context = (Context) ObjectWrapper.m24692c(iObjectWrapper);
        zzgb zzgbVar = this.f21052a;
        if (zzgbVar == null) {
            this.f21052a = zzgb.m22400a(context, zzaeVar, Long.valueOf(j));
        } else {
            zzgbVar.mo22086h().m22573v().m22567a("Attempting to initialize multiple times");
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void isDataCollectionEnabled(zzw zzwVar) throws RemoteException {
        m22854b();
        this.f21052a.mo22087g().m22446a(new zzk(this, zzwVar));
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) throws RemoteException {
        m22854b();
        this.f21052a.m22374t().m22293a(str, str2, bundle, z, z2, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void logEventAndBundle(String str, String str2, Bundle bundle, zzw zzwVar, long j) throws RemoteException {
        m22854b();
        Preconditions.m24851b(str2);
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", ServiceManagerNative.APP);
        this.f21052a.mo22087g().m22446a(new zzj(this, zzwVar, new zzar(str2, new zzam(bundle), ServiceManagerNative.APP, j), str));
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void logHealthData(int i, String str, IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, IObjectWrapper iObjectWrapper3) throws RemoteException {
        m22854b();
        Object obj = null;
        Object c = iObjectWrapper == null ? null : ObjectWrapper.m24692c(iObjectWrapper);
        Object c2 = iObjectWrapper2 == null ? null : ObjectWrapper.m24692c(iObjectWrapper2);
        if (iObjectWrapper3 != null) {
            obj = ObjectWrapper.m24692c(iObjectWrapper3);
        }
        this.f21052a.mo22086h().m22585a(i, true, false, str, c, c2, obj);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void onActivityCreated(IObjectWrapper iObjectWrapper, Bundle bundle, long j) throws RemoteException {
        m22854b();
        zzic zzicVar = this.f21052a.m22374t().f21620c;
        if (zzicVar != null) {
            this.f21052a.m22374t().m22325A();
            zzicVar.onActivityCreated((Activity) ObjectWrapper.m24692c(iObjectWrapper), bundle);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void onActivityDestroyed(IObjectWrapper iObjectWrapper, long j) throws RemoteException {
        m22854b();
        zzic zzicVar = this.f21052a.m22374t().f21620c;
        if (zzicVar != null) {
            this.f21052a.m22374t().m22325A();
            zzicVar.onActivityDestroyed((Activity) ObjectWrapper.m24692c(iObjectWrapper));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void onActivityPaused(IObjectWrapper iObjectWrapper, long j) throws RemoteException {
        m22854b();
        zzic zzicVar = this.f21052a.m22374t().f21620c;
        if (zzicVar != null) {
            this.f21052a.m22374t().m22325A();
            zzicVar.onActivityPaused((Activity) ObjectWrapper.m24692c(iObjectWrapper));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void onActivityResumed(IObjectWrapper iObjectWrapper, long j) throws RemoteException {
        m22854b();
        zzic zzicVar = this.f21052a.m22374t().f21620c;
        if (zzicVar != null) {
            this.f21052a.m22374t().m22325A();
            zzicVar.onActivityResumed((Activity) ObjectWrapper.m24692c(iObjectWrapper));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void onActivitySaveInstanceState(IObjectWrapper iObjectWrapper, zzw zzwVar, long j) throws RemoteException {
        m22854b();
        zzic zzicVar = this.f21052a.m22374t().f21620c;
        Bundle bundle = new Bundle();
        if (zzicVar != null) {
            this.f21052a.m22374t().m22325A();
            zzicVar.onActivitySaveInstanceState((Activity) ObjectWrapper.m24692c(iObjectWrapper), bundle);
        }
        try {
            zzwVar.mo22864a(bundle);
        } catch (RemoteException e) {
            this.f21052a.mo22086h().m22573v().m22566a("Error returning bundle value to wrapper", e);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void onActivityStarted(IObjectWrapper iObjectWrapper, long j) throws RemoteException {
        m22854b();
        zzic zzicVar = this.f21052a.m22374t().f21620c;
        if (zzicVar != null) {
            this.f21052a.m22374t().m22325A();
            zzicVar.onActivityStarted((Activity) ObjectWrapper.m24692c(iObjectWrapper));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void onActivityStopped(IObjectWrapper iObjectWrapper, long j) throws RemoteException {
        m22854b();
        zzic zzicVar = this.f21052a.m22374t().f21620c;
        if (zzicVar != null) {
            this.f21052a.m22374t().m22325A();
            zzicVar.onActivityStopped((Activity) ObjectWrapper.m24692c(iObjectWrapper));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void performAction(Bundle bundle, zzw zzwVar, long j) throws RemoteException {
        m22854b();
        zzwVar.mo22864a(null);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void registerOnMeasurementEventListener(zzab zzabVar) throws RemoteException {
        m22854b();
        zzhc zzhcVar = this.f21053b.get(Integer.valueOf(zzabVar.mo24578b()));
        if (zzhcVar == null) {
            zzhcVar = new zza(zzabVar);
            this.f21053b.put(Integer.valueOf(zzabVar.mo24578b()), zzhcVar);
        }
        this.f21052a.m22374t().m22307a(zzhcVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void resetAnalyticsData(long j) throws RemoteException {
        m22854b();
        zzhe t = this.f21052a.m22374t();
        t.m22299a((String) null);
        t.mo22087g().m22446a(new zzho(t, j));
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void setConditionalUserProperty(Bundle bundle, long j) throws RemoteException {
        m22854b();
        if (bundle == null) {
            this.f21052a.mo22086h().m22576s().m22567a("Conditional user property must not be null");
        } else {
            this.f21052a.m22374t().m22311a(bundle, j);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void setConsent(Bundle bundle, long j) throws RemoteException {
        m22854b();
        zzhe t = this.f21052a.m22374t();
        if (zzmb.m23010a() && t.m22337l().m21918d(null, zzat.f21153Ra)) {
            t.m22412v();
            String a = zzad.m22772a(bundle);
            if (a != null) {
                t.mo22086h().m22571x().m22566a("Ignoring invalid consent setting", a);
                t.mo22086h().m22571x().m22567a("Valid consent values are 'granted', 'denied'");
            }
            t.m22309a(zzad.m22766b(bundle), 10, j);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void setCurrentScreen(IObjectWrapper iObjectWrapper, String str, String str2, long j) throws RemoteException {
        m22854b();
        this.f21052a.m22406C().m22257a((Activity) ObjectWrapper.m24692c(iObjectWrapper), str, str2);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void setDataCollectionEnabled(boolean z) throws RemoteException {
        m22854b();
        zzhe t = this.f21052a.m22374t();
        t.m22412v();
        t.mo22087g().m22446a(new zzid(t, z));
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void setDefaultEventParameters(Bundle bundle) {
        m22854b();
        final zzhe t = this.f21052a.m22374t();
        final Bundle bundle2 = bundle == null ? null : new Bundle(bundle);
        t.mo22087g().m22446a(new Runnable(t, bundle2) { // from class: com.google.android.gms.measurement.internal.zzhh

            /* renamed from: a */
            public final zzhe f21643a;

            /* renamed from: b */
            public final Bundle f21644b;

            {
                this.f21643a = t;
                this.f21644b = bundle2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                zzhe zzheVar = this.f21643a;
                Bundle bundle3 = this.f21644b;
                if (zznr.m22941a() && zzheVar.m22337l().m21929a(zzat.f21137Ja)) {
                    if (bundle3 == null) {
                        zzheVar.m22338k().f21430D.m22468a(new Bundle());
                        return;
                    }
                    Bundle a = zzheVar.m22338k().f21430D.m22469a();
                    for (String str : bundle3.keySet()) {
                        Object obj = bundle3.get(str);
                        if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                            zzheVar.m22339j();
                            if (zzkx.m22006a(obj)) {
                                zzheVar.m22339j().m22030a(27, (String) null, (String) null, 0);
                            }
                            zzheVar.mo22086h().m22571x().m22565a("Invalid default event parameter type. Name, value", str, obj);
                        } else if (zzkx.m21971d(str)) {
                            zzheVar.mo22086h().m22571x().m22566a("Invalid default event parameter name. Name", str);
                        } else if (obj == null) {
                            a.remove(str);
                        } else if (zzheVar.m22339j().m21998a("param", str, 100, obj)) {
                            zzheVar.m22339j().m22018a(a, str, obj);
                        }
                    }
                    zzheVar.m22339j();
                    if (zzkx.m22022a(a, zzheVar.m22337l().m21909m())) {
                        zzheVar.m22339j().m22030a(26, (String) null, (String) null, 0);
                        zzheVar.mo22086h().m22571x().m22567a("Too many default event parameters set. Discarding beyond event parameter limit");
                    }
                    zzheVar.m22338k().f21430D.m22468a(a);
                    zzheVar.m22630q().m22225a(a);
                }
            }
        });
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void setEventInterceptor(zzab zzabVar) throws RemoteException {
        m22854b();
        zzhe t = this.f21052a.m22374t();
        zzb zzbVar = new zzb(zzabVar);
        t.m22412v();
        t.mo22087g().m22446a(new zzhr(t, zzbVar));
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void setInstanceIdProvider(zzac zzacVar) throws RemoteException {
        m22854b();
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void setMeasurementEnabled(boolean z, long j) throws RemoteException {
        m22854b();
        this.f21052a.m22374t().m22301a(Boolean.valueOf(z));
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void setMinimumSessionDuration(long j) throws RemoteException {
        m22854b();
        zzhe t = this.f21052a.m22374t();
        t.mo22087g().m22446a(new zzhl(t, j));
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void setSessionTimeoutDuration(long j) throws RemoteException {
        m22854b();
        zzhe t = this.f21052a.m22374t();
        t.mo22087g().m22446a(new zzhk(t, j));
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void setUserId(String str, long j) throws RemoteException {
        m22854b();
        this.f21052a.m22374t().m22290a((String) null, "_id", (Object) str, true, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void setUserProperty(String str, String str2, IObjectWrapper iObjectWrapper, boolean z, long j) throws RemoteException {
        m22854b();
        this.f21052a.m22374t().m22290a(str, str2, ObjectWrapper.m24692c(iObjectWrapper), z, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void unregisterOnMeasurementEventListener(zzab zzabVar) throws RemoteException {
        m22854b();
        zzhc remove = this.f21053b.remove(Integer.valueOf(zzabVar.mo24578b()));
        if (remove == null) {
            remove = new zza(zzabVar);
        }
        this.f21052a.m22374t().m22283b(remove);
    }
}
