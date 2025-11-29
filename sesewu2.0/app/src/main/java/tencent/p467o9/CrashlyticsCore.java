package tencent.p467o9;

import android.content.Context;
import android.util.Log;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import tencent.p188f9.FirebaseApp;
import tencent.p374l9.CrashlyticsNativeComponent;
import tencent.p374l9.Logger;
import tencent.p405m9.AnalyticsEventLogger;
import tencent.p436n9.BreadcrumbHandler;
import tencent.p436n9.BreadcrumbSource;
import tencent.p620t7.AbstractC5415h;
import tencent.p620t7.C5410d0;
import tencent.p622t9.FileStore;
import tencent.p684v9.C5853e;
import tencent.p684v9.SettingsDataProvider;

/* renamed from: tencent.o9.a0 */
/* loaded from: classes.dex */
public class CrashlyticsCore {

    /* renamed from: a */
    public final Context f16207a;

    /* renamed from: b */
    public final DataCollectionArbiter f16208b;

    /* renamed from: c */
    public final long f16209c = System.currentTimeMillis();

    /* renamed from: d */
    public CrashlyticsFileMarker f16210d;

    /* renamed from: e */
    public CrashlyticsFileMarker f16211e;

    /* renamed from: f */
    public C4082v f16212f;

    /* renamed from: g */
    public final IdManager f16213g;

    /* renamed from: h */
    public final FileStore f16214h;

    /* renamed from: i */
    public final BreadcrumbSource f16215i;

    /* renamed from: j */
    public final AnalyticsEventLogger f16216j;

    /* renamed from: k */
    public final ExecutorService f16217k;

    /* renamed from: l */
    public final CrashlyticsBackgroundWorker f16218l;

    /* renamed from: m */
    public final CrashlyticsNativeComponent f16219m;

    /* compiled from: CrashlyticsCore.java */
    /* renamed from: tencent.o9.a0$a */
    /* loaded from: classes.dex */
    public class RunnableC4057a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ SettingsDataProvider f16220a;

        public RunnableC4057a(SettingsDataProvider fVar) {
            this.f16220a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            CrashlyticsCore.m5432a(CrashlyticsCore.this, this.f16220a);
        }
    }

    /* compiled from: CrashlyticsCore.java */
    /* renamed from: tencent.o9.a0$b */
    /* loaded from: classes.dex */
    public class CallableC4058b implements Callable<Boolean> {
        public CallableC4058b() {
        }

        @Override // java.util.concurrent.Callable
        public Boolean call() {
            try {
                boolean delete = CrashlyticsCore.this.f16210d.m5427b().delete();
                if (!delete) {
                    Logger.f13258a.m7183f("Initialization marker file was not properly removed.");
                }
                return Boolean.valueOf(delete);
            } catch (Exception e) {
                if (Logger.f13258a.m7188a(6)) {
                    Log.e("FirebaseCrashlytics", "Problem encountered deleting Crashlytics initialization marker.", e);
                }
                return Boolean.FALSE;
            }
        }
    }

    public CrashlyticsCore(FirebaseApp hVar, IdManager k0Var, CrashlyticsNativeComponent cVar, DataCollectionArbiter g0Var, BreadcrumbSource bVar, AnalyticsEventLogger aVar, FileStore fVar, ExecutorService executorService) {
        this.f16208b = g0Var;
        hVar.m8608a();
        this.f16207a = hVar.f9151a;
        this.f16213g = k0Var;
        this.f16219m = cVar;
        this.f16215i = bVar;
        this.f16216j = aVar;
        this.f16217k = executorService;
        this.f16214h = fVar;
        this.f16218l = new CrashlyticsBackgroundWorker(executorService);
    }

    /* renamed from: a */
    public static AbstractC5415h m5432a(final CrashlyticsCore a0Var, SettingsDataProvider fVar) {
        C5410d0 d0Var;
        a0Var.f16218l.m5394a();
        a0Var.f16210d.m5428a();
        Logger fVar2 = Logger.f13258a;
        fVar2.m7184e("Initialization marker file was created.");
        try {
            try {
                a0Var.f16215i.mo6792a(new BreadcrumbHandler() { // from class: tencent.o9.b
                    @Override // tencent.p436n9.BreadcrumbHandler
                    /* renamed from: a */
                    public final void mo5429a(String str) {
                        CrashlyticsCore a0Var2 = CrashlyticsCore.this;
                        Objects.requireNonNull(a0Var2);
                        long currentTimeMillis = System.currentTimeMillis() - a0Var2.f16209c;
                        C4082v vVar = a0Var2.f16212f;
                        vVar.f16319d.m5393b(new CallableC4084w(vVar, currentTimeMillis, str));
                    }
                });
                C5853e eVar = (C5853e) fVar;
                if (!eVar.m2285b().mo1799b().f23663a) {
                    fVar2.m7187b("Collection of crash reports disabled in Crashlytics settings.");
                    RuntimeException runtimeException = new RuntimeException("Collection of crash reports disabled in Crashlytics settings.");
                    C5410d0 d0Var2 = new C5410d0();
                    d0Var2.m3385m(runtimeException);
                    d0Var = d0Var2;
                } else {
                    if (!a0Var.f16212f.m5379e(eVar)) {
                        fVar2.m7183f("Previous sessions could not be finalized.");
                    }
                    d0Var = a0Var.f16212f.m5377g(eVar.f22514i.get().f20533a);
                }
            } catch (Exception e) {
                if (Logger.f13258a.m7188a(6)) {
                    Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during asynchronous initialization.", e);
                }
                C5410d0 d0Var3 = new C5410d0();
                d0Var3.m3385m(e);
                d0Var = d0Var3;
            }
            return d0Var;
        } finally {
            a0Var.m5430c();
        }
    }

    /* renamed from: b */
    public final void m5431b(SettingsDataProvider fVar) {
        Future<?> submit = this.f16217k.submit(new RunnableC4057a(fVar));
        Logger.f13258a.m7187b("Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.");
        try {
            submit.get(4L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            if (Logger.f13258a.m7188a(6)) {
                Log.e("FirebaseCrashlytics", "Crashlytics was interrupted during initialization.", e);
            }
        } catch (ExecutionException e2) {
            if (Logger.f13258a.m7188a(6)) {
                Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during initialization.", e2);
            }
        } catch (TimeoutException e3) {
            if (Logger.f13258a.m7188a(6)) {
                Log.e("FirebaseCrashlytics", "Crashlytics timed out during initialization.", e3);
            }
        }
    }

    /* renamed from: c */
    public void m5430c() {
        this.f16218l.m5393b(new CallableC4058b());
    }
}
