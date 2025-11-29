package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.p013b.ArrayMap;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.AbstractC3352d;
import com.google.android.gms.dynamic.BinderC3356f;
import com.google.android.gms.internal.measurement.AbstractBinderC3716jy;
import com.google.android.gms.internal.measurement.AbstractC3771lz;
import com.google.android.gms.internal.measurement.AbstractC3777me;
import com.google.android.gms.internal.measurement.AbstractC3778mf;
import com.google.android.gms.internal.measurement.zzv;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-sdk@@17.2.0 */
@DynamiteApi
/* loaded from: classes.dex */
public class AppMeasurementDynamiteService extends AbstractBinderC3716jy {
    @VisibleForTesting

    /* renamed from: a */
    C3985fb f22664a = null;

    /* renamed from: b */
    private Map<Integer, AbstractC4017gg> f22665b = new ArrayMap();

    /* compiled from: com.google.android.gms:play-services-measurement-sdk@@17.2.0 */
    /* renamed from: com.google.android.gms.measurement.internal.AppMeasurementDynamiteService$a */
    /* loaded from: classes.dex */
    class C3846a implements AbstractC4013gc {

        /* renamed from: a */
        private AbstractC3777me f22666a;

        C3846a(AbstractC3777me meVar) {
            this.f22666a = meVar;
        }

        @Override // com.google.android.gms.measurement.internal.AbstractC4013gc
        /* renamed from: a */
        public final void mo18790a(String str, String str2, Bundle bundle, long j) {
            try {
                this.f22666a.mo19832a(str, str2, bundle, j);
            } catch (RemoteException e) {
                AppMeasurementDynamiteService.this.f22664a.mo18276C_().m19021e().m19013a("Event interceptor threw exception", e);
            }
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-sdk@@17.2.0 */
    /* renamed from: com.google.android.gms.measurement.internal.AppMeasurementDynamiteService$b */
    /* loaded from: classes.dex */
    class C3847b implements AbstractC4017gg {

        /* renamed from: a */
        private AbstractC3777me f22668a;

        C3847b(AbstractC3777me meVar) {
            this.f22668a = meVar;
        }

        @Override // com.google.android.gms.measurement.internal.AbstractC4017gg
        /* renamed from: a */
        public final void mo16818a(String str, String str2, Bundle bundle, long j) {
            try {
                this.f22668a.mo19832a(str, str2, bundle, j);
            } catch (RemoteException e) {
                AppMeasurementDynamiteService.this.f22664a.mo18276C_().m19021e().m19013a("Event listener threw exception", e);
            }
        }
    }

    /* renamed from: a */
    private final void m19136a() {
        if (this.f22664a == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void initialize(AbstractC3352d dVar, zzv zzvVar, long j) throws RemoteException {
        Context context = (Context) BinderC3356f.m20923a(dVar);
        C3985fb fbVar = this.f22664a;
        if (fbVar == null) {
            this.f22664a = C3985fb.m18923a(context, zzvVar);
        } else {
            fbVar.mo18276C_().m19021e().m19014a("Attempting to initialize multiple times");
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) throws RemoteException {
        m19136a();
        this.f22664a.m18906h().m18761a(str, str2, bundle, z, z2, j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void setUserProperty(String str, String str2, AbstractC3352d dVar, boolean z, long j) throws RemoteException {
        m19136a();
        this.f22664a.m18906h().m18758a(str, str2, BinderC3356f.m20923a(dVar), z, j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void setUserId(String str, long j) throws RemoteException {
        m19136a();
        this.f22664a.m18906h().m18758a(null, FileDownloadModel.f27541c, str, true, j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void setCurrentScreen(AbstractC3352d dVar, String str, String str2, long j) throws RemoteException {
        m19136a();
        this.f22664a.m18897v().m18711a((Activity) BinderC3356f.m20923a(dVar), str, str2);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void setMeasurementEnabled(boolean z, long j) throws RemoteException {
        m19136a();
        this.f22664a.m18906h().m18753a(z);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void resetAnalyticsData(long j) throws RemoteException {
        m19136a();
        this.f22664a.m18906h().m18737d(j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void setMinimumSessionDuration(long j) throws RemoteException {
        m19136a();
        this.f22664a.m18906h().m18776a(j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void setSessionTimeoutDuration(long j) throws RemoteException {
        m19136a();
        this.f22664a.m18906h().m18752b(j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void getMaxUserProperties(String str, AbstractC3771lz lzVar) throws RemoteException {
        m19136a();
        this.f22664a.m18906h();
        C3156aa.m21633a(str);
        this.f22664a.m18905i().m18494a(lzVar, 25);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void getCurrentScreenName(AbstractC3771lz lzVar) throws RemoteException {
        m19136a();
        m19135a(lzVar, this.f22664a.m18906h().m18780J());
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void getCurrentScreenClass(AbstractC3771lz lzVar) throws RemoteException {
        m19136a();
        m19135a(lzVar, this.f22664a.m18906h().m18779K());
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void getCachedAppInstanceId(AbstractC3771lz lzVar) throws RemoteException {
        m19136a();
        m19135a(lzVar, this.f22664a.m18906h().m18782H());
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void getAppInstanceId(AbstractC3771lz lzVar) throws RemoteException {
        m19136a();
        this.f22664a.mo18275D_().m18946a(new RunnableC4044hg(this, lzVar));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void getGmpAppId(AbstractC3771lz lzVar) throws RemoteException {
        m19136a();
        m19135a(lzVar, this.f22664a.m18906h().m18778L());
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void generateEventId(AbstractC3771lz lzVar) throws RemoteException {
        m19136a();
        this.f22664a.m18905i().m18493a(lzVar, this.f22664a.m18905i().m18463c());
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void beginAdUnitExposure(String str, long j) throws RemoteException {
        m19136a();
        this.f22664a.m18893z().m18266a(str, j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void endAdUnitExposure(String str, long j) throws RemoteException {
        m19136a();
        this.f22664a.m18893z().m18261b(str, j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void initForTests(Map map) throws RemoteException {
        m19136a();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void logEventAndBundle(String str, String str2, Bundle bundle, AbstractC3771lz lzVar, long j) throws RemoteException {
        m19136a();
        C3156aa.m21633a(str2);
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", "app");
        this.f22664a.mo18275D_().m18946a(new RunnableC4016gf(this, lzVar, new zzan(str2, new zzam(bundle), "app", j), str));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void onActivityStarted(AbstractC3352d dVar, long j) throws RemoteException {
        m19136a();
        C4039hb hbVar = this.f22664a.m18906h().f23084a;
        if (hbVar != null) {
            this.f22664a.m18906h().m18788B();
            hbVar.onActivityStarted((Activity) BinderC3356f.m20923a(dVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void onActivityStopped(AbstractC3352d dVar, long j) throws RemoteException {
        m19136a();
        C4039hb hbVar = this.f22664a.m18906h().f23084a;
        if (hbVar != null) {
            this.f22664a.m18906h().m18788B();
            hbVar.onActivityStopped((Activity) BinderC3356f.m20923a(dVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void onActivityCreated(AbstractC3352d dVar, Bundle bundle, long j) throws RemoteException {
        m19136a();
        C4039hb hbVar = this.f22664a.m18906h().f23084a;
        if (hbVar != null) {
            this.f22664a.m18906h().m18788B();
            hbVar.onActivityCreated((Activity) BinderC3356f.m20923a(dVar), bundle);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void onActivityDestroyed(AbstractC3352d dVar, long j) throws RemoteException {
        m19136a();
        C4039hb hbVar = this.f22664a.m18906h().f23084a;
        if (hbVar != null) {
            this.f22664a.m18906h().m18788B();
            hbVar.onActivityDestroyed((Activity) BinderC3356f.m20923a(dVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void onActivityPaused(AbstractC3352d dVar, long j) throws RemoteException {
        m19136a();
        C4039hb hbVar = this.f22664a.m18906h().f23084a;
        if (hbVar != null) {
            this.f22664a.m18906h().m18788B();
            hbVar.onActivityPaused((Activity) BinderC3356f.m20923a(dVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void onActivityResumed(AbstractC3352d dVar, long j) throws RemoteException {
        m19136a();
        C4039hb hbVar = this.f22664a.m18906h().f23084a;
        if (hbVar != null) {
            this.f22664a.m18906h().m18788B();
            hbVar.onActivityResumed((Activity) BinderC3356f.m20923a(dVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void onActivitySaveInstanceState(AbstractC3352d dVar, AbstractC3771lz lzVar, long j) throws RemoteException {
        m19136a();
        C4039hb hbVar = this.f22664a.m18906h().f23084a;
        Bundle bundle = new Bundle();
        if (hbVar != null) {
            this.f22664a.m18906h().m18788B();
            hbVar.onActivitySaveInstanceState((Activity) BinderC3356f.m20923a(dVar), bundle);
        }
        try {
            lzVar.mo19894a(bundle);
        } catch (RemoteException e) {
            this.f22664a.mo18276C_().m19021e().m19013a("Error returning bundle value to wrapper", e);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void performAction(Bundle bundle, AbstractC3771lz lzVar, long j) throws RemoteException {
        m19136a();
        lzVar.mo19894a(null);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void getUserProperties(String str, String str2, boolean z, AbstractC3771lz lzVar) throws RemoteException {
        m19136a();
        this.f22664a.mo18275D_().m18946a(new RunnableC4100ji(this, lzVar, str, str2, z));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void logHealthData(int i, String str, AbstractC3352d dVar, AbstractC3352d dVar2, AbstractC3352d dVar3) throws RemoteException {
        m19136a();
        Object obj = null;
        Object a = dVar == null ? null : BinderC3356f.m20923a(dVar);
        Object a2 = dVar2 == null ? null : BinderC3356f.m20923a(dVar2);
        if (dVar3 != null) {
            obj = BinderC3356f.m20923a(dVar3);
        }
        this.f22664a.mo18276C_().m19032a(i, true, false, str, a, a2, obj);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void setEventInterceptor(AbstractC3777me meVar) throws RemoteException {
        m19136a();
        C4019gi h = this.f22664a.m18906h();
        C3846a aVar = new C3846a(meVar);
        h.mo18253h();
        h.m19071w();
        h.mo18275D_().m18946a(new RunnableC4027gq(h, aVar));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void registerOnMeasurementEventListener(AbstractC3777me meVar) throws RemoteException {
        m19136a();
        AbstractC4017gg ggVar = this.f22665b.get(Integer.valueOf(meVar.mo19831o_()));
        if (ggVar == null) {
            ggVar = new C3847b(meVar);
            this.f22665b.put(Integer.valueOf(meVar.mo19831o_()), ggVar);
        }
        this.f22664a.m18906h().m18772a(ggVar);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void unregisterOnMeasurementEventListener(AbstractC3777me meVar) throws RemoteException {
        m19136a();
        AbstractC4017gg remove = this.f22665b.remove(Integer.valueOf(meVar.mo19831o_()));
        if (remove == null) {
            remove = new C3847b(meVar);
        }
        this.f22664a.m18906h().m18749b(remove);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void setInstanceIdProvider(AbstractC3778mf mfVar) throws RemoteException {
        m19136a();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void setConditionalUserProperty(Bundle bundle, long j) throws RemoteException {
        m19136a();
        if (bundle == null) {
            this.f22664a.mo18276C_().m19035I_().m19014a("Conditional user property must not be null");
        } else {
            this.f22664a.m18906h().m18774a(bundle, j);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException {
        m19136a();
        this.f22664a.m18906h().m18739c(str, str2, bundle);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void getConditionalUserProperties(String str, String str2, AbstractC3771lz lzVar) throws RemoteException {
        m19136a();
        this.f22664a.mo18275D_().m18946a(new RunnableC4072ih(this, lzVar, str, str2));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void getTestFlag(AbstractC3771lz lzVar, int i) throws RemoteException {
        m19136a();
        switch (i) {
            case 0:
                this.f22664a.m18905i().m18491a(lzVar, this.f22664a.m18906h().m18786D());
                return;
            case 1:
                this.f22664a.m18905i().m18493a(lzVar, this.f22664a.m18906h().m18785E().longValue());
                return;
            case 2:
                C4111js i2 = this.f22664a.m18905i();
                double doubleValue = this.f22664a.m18906h().m18783G().doubleValue();
                Bundle bundle = new Bundle();
                bundle.putDouble("r", doubleValue);
                try {
                    lzVar.mo19894a(bundle);
                    return;
                } catch (RemoteException e) {
                    i2.f23060x.mo18276C_().m19021e().m19013a("Error returning double value to wrapper", e);
                    return;
                }
            case 3:
                this.f22664a.m18905i().m18494a(lzVar, this.f22664a.m18906h().m18784F().intValue());
                return;
            case 4:
                this.f22664a.m18905i().m18489a(lzVar, this.f22664a.m18906h().m18787C().booleanValue());
                return;
            default:
                return;
        }
    }

    /* renamed from: a */
    private final void m19135a(AbstractC3771lz lzVar, String str) {
        this.f22664a.m18905i().m18491a(lzVar, str);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void setDataCollectionEnabled(boolean z) throws RemoteException {
        m19136a();
        this.f22664a.m18906h().m18742b(z);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3744kz
    public void isDataCollectionEnabled(AbstractC3771lz lzVar) throws RemoteException {
        m19136a();
        this.f22664a.mo18275D_().m18946a(new RunnableC4115jw(this, lzVar));
    }
}
