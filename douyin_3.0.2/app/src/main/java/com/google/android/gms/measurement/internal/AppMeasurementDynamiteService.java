package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.p013b.ArrayMap;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.AbstractC2989d;
import com.google.android.gms.dynamic.BinderC2993f;
import com.google.android.gms.internal.measurement.AbstractBinderC3353jy;
import com.google.android.gms.internal.measurement.AbstractC3408lz;
import com.google.android.gms.internal.measurement.AbstractC3414me;
import com.google.android.gms.internal.measurement.AbstractC3415mf;
import com.google.android.gms.internal.measurement.zzv;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-sdk@@17.2.0 */
@DynamiteApi
/* loaded from: classes.dex */
public class AppMeasurementDynamiteService extends AbstractBinderC3353jy {
    @VisibleForTesting

    /* renamed from: a */
    C3622fb f20638a = null;

    /* renamed from: b */
    private Map<Integer, AbstractC3654gg> f20639b = new ArrayMap();

    /* compiled from: com.google.android.gms:play-services-measurement-sdk@@17.2.0 */
    /* renamed from: com.google.android.gms.measurement.internal.AppMeasurementDynamiteService$a */
    /* loaded from: classes.dex */
    class C3483a implements AbstractC3650gc {

        /* renamed from: a */
        private AbstractC3414me f20640a;

        C3483a(AbstractC3414me meVar) {
            this.f20640a = meVar;
        }

        @Override // com.google.android.gms.measurement.internal.AbstractC3650gc
        /* renamed from: a */
        public final void mo16205a(String str, String str2, Bundle bundle, long j) {
            try {
                this.f20640a.mo17247a(str, str2, bundle, j);
            } catch (RemoteException e) {
                AppMeasurementDynamiteService.this.f20638a.mo15690D_().m16436e().m16428a("Event interceptor threw exception", e);
            }
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-sdk@@17.2.0 */
    /* renamed from: com.google.android.gms.measurement.internal.AppMeasurementDynamiteService$b */
    /* loaded from: classes.dex */
    class C3484b implements AbstractC3654gg {

        /* renamed from: a */
        private AbstractC3414me f20642a;

        C3484b(AbstractC3414me meVar) {
            this.f20642a = meVar;
        }

        @Override // com.google.android.gms.measurement.internal.AbstractC3654gg
        /* renamed from: a */
        public final void mo14233a(String str, String str2, Bundle bundle, long j) {
            try {
                this.f20642a.mo17247a(str, str2, bundle, j);
            } catch (RemoteException e) {
                AppMeasurementDynamiteService.this.f20638a.mo15690D_().m16436e().m16428a("Event listener threw exception", e);
            }
        }
    }

    /* renamed from: a */
    private final void m16551a() {
        if (this.f20638a == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void initialize(AbstractC2989d dVar, zzv zzvVar, long j) throws RemoteException {
        Context context = (Context) BinderC2993f.m18338a(dVar);
        C3622fb fbVar = this.f20638a;
        if (fbVar == null) {
            this.f20638a = C3622fb.m16338a(context, zzvVar);
        } else {
            fbVar.mo15690D_().m16436e().m16429a("Attempting to initialize multiple times");
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) throws RemoteException {
        m16551a();
        this.f20638a.m16321h().m16176a(str, str2, bundle, z, z2, j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void setUserProperty(String str, String str2, AbstractC2989d dVar, boolean z, long j) throws RemoteException {
        m16551a();
        this.f20638a.m16321h().m16173a(str, str2, BinderC2993f.m18338a(dVar), z, j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void setUserId(String str, long j) throws RemoteException {
        m16551a();
        this.f20638a.m16321h().m16173a(null, FileDownloadModel.f25357c, str, true, j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void setCurrentScreen(AbstractC2989d dVar, String str, String str2, long j) throws RemoteException {
        m16551a();
        this.f20638a.m16312v().m16126a((Activity) BinderC2993f.m18338a(dVar), str, str2);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void setMeasurementEnabled(boolean z, long j) throws RemoteException {
        m16551a();
        this.f20638a.m16321h().m16168a(z);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void resetAnalyticsData(long j) throws RemoteException {
        m16551a();
        this.f20638a.m16321h().m16152d(j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void setMinimumSessionDuration(long j) throws RemoteException {
        m16551a();
        this.f20638a.m16321h().m16191a(j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void setSessionTimeoutDuration(long j) throws RemoteException {
        m16551a();
        this.f20638a.m16321h().m16167b(j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void getMaxUserProperties(String str, AbstractC3408lz lzVar) throws RemoteException {
        m16551a();
        this.f20638a.m16321h();
        C2793aa.m19048a(str);
        this.f20638a.m16320i().m15909a(lzVar, 25);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void getCurrentScreenName(AbstractC3408lz lzVar) throws RemoteException {
        m16551a();
        m16550a(lzVar, this.f20638a.m16321h().m16195J());
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void getCurrentScreenClass(AbstractC3408lz lzVar) throws RemoteException {
        m16551a();
        m16550a(lzVar, this.f20638a.m16321h().m16194K());
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void getCachedAppInstanceId(AbstractC3408lz lzVar) throws RemoteException {
        m16551a();
        m16550a(lzVar, this.f20638a.m16321h().m16197H());
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void getAppInstanceId(AbstractC3408lz lzVar) throws RemoteException {
        m16551a();
        this.f20638a.mo15689E_().m16361a(new RunnableC3681hg(this, lzVar));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void getGmpAppId(AbstractC3408lz lzVar) throws RemoteException {
        m16551a();
        m16550a(lzVar, this.f20638a.m16321h().m16193L());
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void generateEventId(AbstractC3408lz lzVar) throws RemoteException {
        m16551a();
        this.f20638a.m16320i().m15908a(lzVar, this.f20638a.m16320i().m15878c());
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void beginAdUnitExposure(String str, long j) throws RemoteException {
        m16551a();
        this.f20638a.m16308z().m15680a(str, j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void endAdUnitExposure(String str, long j) throws RemoteException {
        m16551a();
        this.f20638a.m16308z().m15675b(str, j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void initForTests(Map map) throws RemoteException {
        m16551a();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void logEventAndBundle(String str, String str2, Bundle bundle, AbstractC3408lz lzVar, long j) throws RemoteException {
        m16551a();
        C2793aa.m19048a(str2);
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", "app");
        this.f20638a.mo15689E_().m16361a(new RunnableC3653gf(this, lzVar, new zzan(str2, new zzam(bundle), "app", j), str));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void onActivityStarted(AbstractC2989d dVar, long j) throws RemoteException {
        m16551a();
        C3676hb hbVar = this.f20638a.m16321h().f21058a;
        if (hbVar != null) {
            this.f20638a.m16321h().m16203B();
            hbVar.onActivityStarted((Activity) BinderC2993f.m18338a(dVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void onActivityStopped(AbstractC2989d dVar, long j) throws RemoteException {
        m16551a();
        C3676hb hbVar = this.f20638a.m16321h().f21058a;
        if (hbVar != null) {
            this.f20638a.m16321h().m16203B();
            hbVar.onActivityStopped((Activity) BinderC2993f.m18338a(dVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void onActivityCreated(AbstractC2989d dVar, Bundle bundle, long j) throws RemoteException {
        m16551a();
        C3676hb hbVar = this.f20638a.m16321h().f21058a;
        if (hbVar != null) {
            this.f20638a.m16321h().m16203B();
            hbVar.onActivityCreated((Activity) BinderC2993f.m18338a(dVar), bundle);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void onActivityDestroyed(AbstractC2989d dVar, long j) throws RemoteException {
        m16551a();
        C3676hb hbVar = this.f20638a.m16321h().f21058a;
        if (hbVar != null) {
            this.f20638a.m16321h().m16203B();
            hbVar.onActivityDestroyed((Activity) BinderC2993f.m18338a(dVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void onActivityPaused(AbstractC2989d dVar, long j) throws RemoteException {
        m16551a();
        C3676hb hbVar = this.f20638a.m16321h().f21058a;
        if (hbVar != null) {
            this.f20638a.m16321h().m16203B();
            hbVar.onActivityPaused((Activity) BinderC2993f.m18338a(dVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void onActivityResumed(AbstractC2989d dVar, long j) throws RemoteException {
        m16551a();
        C3676hb hbVar = this.f20638a.m16321h().f21058a;
        if (hbVar != null) {
            this.f20638a.m16321h().m16203B();
            hbVar.onActivityResumed((Activity) BinderC2993f.m18338a(dVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void onActivitySaveInstanceState(AbstractC2989d dVar, AbstractC3408lz lzVar, long j) throws RemoteException {
        m16551a();
        C3676hb hbVar = this.f20638a.m16321h().f21058a;
        Bundle bundle = new Bundle();
        if (hbVar != null) {
            this.f20638a.m16321h().m16203B();
            hbVar.onActivitySaveInstanceState((Activity) BinderC2993f.m18338a(dVar), bundle);
        }
        try {
            lzVar.mo17309a(bundle);
        } catch (RemoteException e) {
            this.f20638a.mo15690D_().m16436e().m16428a("Error returning bundle value to wrapper", e);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void performAction(Bundle bundle, AbstractC3408lz lzVar, long j) throws RemoteException {
        m16551a();
        lzVar.mo17309a(null);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void getUserProperties(String str, String str2, boolean z, AbstractC3408lz lzVar) throws RemoteException {
        m16551a();
        this.f20638a.mo15689E_().m16361a(new RunnableC3737ji(this, lzVar, str, str2, z));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void logHealthData(int i, String str, AbstractC2989d dVar, AbstractC2989d dVar2, AbstractC2989d dVar3) throws RemoteException {
        m16551a();
        Object obj = null;
        Object a = dVar == null ? null : BinderC2993f.m18338a(dVar);
        Object a2 = dVar2 == null ? null : BinderC2993f.m18338a(dVar2);
        if (dVar3 != null) {
            obj = BinderC2993f.m18338a(dVar3);
        }
        this.f20638a.mo15690D_().m16447a(i, true, false, str, a, a2, obj);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void setEventInterceptor(AbstractC3414me meVar) throws RemoteException {
        m16551a();
        C3656gi h = this.f20638a.m16321h();
        C3483a aVar = new C3483a(meVar);
        h.mo15667h();
        h.m16486w();
        h.mo15689E_().m16361a(new RunnableC3664gq(h, aVar));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void registerOnMeasurementEventListener(AbstractC3414me meVar) throws RemoteException {
        m16551a();
        AbstractC3654gg ggVar = this.f20639b.get(Integer.valueOf(meVar.mo17246p_()));
        if (ggVar == null) {
            ggVar = new C3484b(meVar);
            this.f20639b.put(Integer.valueOf(meVar.mo17246p_()), ggVar);
        }
        this.f20638a.m16321h().m16187a(ggVar);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void unregisterOnMeasurementEventListener(AbstractC3414me meVar) throws RemoteException {
        m16551a();
        AbstractC3654gg remove = this.f20639b.remove(Integer.valueOf(meVar.mo17246p_()));
        if (remove == null) {
            remove = new C3484b(meVar);
        }
        this.f20638a.m16321h().m16164b(remove);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void setInstanceIdProvider(AbstractC3415mf mfVar) throws RemoteException {
        m16551a();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void setConditionalUserProperty(Bundle bundle, long j) throws RemoteException {
        m16551a();
        if (bundle == null) {
            this.f20638a.mo15690D_().m16450J_().m16429a("Conditional user property must not be null");
        } else {
            this.f20638a.m16321h().m16189a(bundle, j);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException {
        m16551a();
        this.f20638a.m16321h().m16154c(str, str2, bundle);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void getConditionalUserProperties(String str, String str2, AbstractC3408lz lzVar) throws RemoteException {
        m16551a();
        this.f20638a.mo15689E_().m16361a(new RunnableC3709ih(this, lzVar, str, str2));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void getTestFlag(AbstractC3408lz lzVar, int i) throws RemoteException {
        m16551a();
        switch (i) {
            case 0:
                this.f20638a.m16320i().m15906a(lzVar, this.f20638a.m16321h().m16201D());
                return;
            case 1:
                this.f20638a.m16320i().m15908a(lzVar, this.f20638a.m16321h().m16200E().longValue());
                return;
            case 2:
                C3748js i2 = this.f20638a.m16320i();
                double doubleValue = this.f20638a.m16321h().m16198G().doubleValue();
                Bundle bundle = new Bundle();
                bundle.putDouble("r", doubleValue);
                try {
                    lzVar.mo17309a(bundle);
                    return;
                } catch (RemoteException e) {
                    i2.f21034x.mo15690D_().m16436e().m16428a("Error returning double value to wrapper", e);
                    return;
                }
            case 3:
                this.f20638a.m16320i().m15909a(lzVar, this.f20638a.m16321h().m16199F().intValue());
                return;
            case 4:
                this.f20638a.m16320i().m15904a(lzVar, this.f20638a.m16321h().m16202C().booleanValue());
                return;
            default:
                return;
        }
    }

    /* renamed from: a */
    private final void m16550a(AbstractC3408lz lzVar, String str) {
        this.f20638a.m16320i().m15906a(lzVar, str);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void setDataCollectionEnabled(boolean z) throws RemoteException {
        m16551a();
        this.f20638a.m16321h().m16157b(z);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3381kz
    public void isDataCollectionEnabled(AbstractC3408lz lzVar) throws RemoteException {
        m16551a();
        this.f20638a.mo15689E_().m16361a(new RunnableC3752jw(this, lzVar));
    }
}
