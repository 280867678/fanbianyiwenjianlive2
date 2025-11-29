package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger;
import com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbSource;
import com.google.firebase.crashlytics.internal.network.HttpRequestFactory;
import com.google.firebase.crashlytics.internal.persistence.FileStoreImpl;
import com.google.firebase.crashlytics.internal.settings.SettingsDataProvider;
import com.google.firebase.crashlytics.internal.settings.model.Settings;
import com.google.firebase.crashlytics.internal.unity.ResourceUnityVersionProvider;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes2.dex */
public class CrashlyticsCore {

    /* renamed from: a */
    public final Context f26976a;

    /* renamed from: b */
    public final FirebaseApp f26977b;

    /* renamed from: c */
    public final DataCollectionArbiter f26978c;

    /* renamed from: d */
    public final long f26979d = System.currentTimeMillis();

    /* renamed from: e */
    public CrashlyticsFileMarker f26980e;

    /* renamed from: f */
    public CrashlyticsFileMarker f26981f;

    /* renamed from: g */
    public boolean f26982g;

    /* renamed from: h */
    public CrashlyticsController f26983h;

    /* renamed from: i */
    public final IdManager f26984i;

    /* renamed from: j */
    public final BreadcrumbSource f26985j;

    /* renamed from: k */
    public final AnalyticsEventLogger f26986k;

    /* renamed from: l */
    public ExecutorService f26987l;

    /* renamed from: m */
    public CrashlyticsBackgroundWorker f26988m;

    /* renamed from: n */
    public CrashlyticsNativeComponent f26989n;

    public CrashlyticsCore(FirebaseApp firebaseApp, IdManager idManager, CrashlyticsNativeComponent crashlyticsNativeComponent, DataCollectionArbiter dataCollectionArbiter, BreadcrumbSource breadcrumbSource, AnalyticsEventLogger analyticsEventLogger, ExecutorService executorService) {
        this.f26977b = firebaseApp;
        this.f26978c = dataCollectionArbiter;
        this.f26976a = firebaseApp.m16685c();
        this.f26984i = idManager;
        this.f26989n = crashlyticsNativeComponent;
        this.f26985j = breadcrumbSource;
        this.f26986k = analyticsEventLogger;
        this.f26987l = executorService;
        this.f26988m = new CrashlyticsBackgroundWorker(executorService);
    }

    /* renamed from: c */
    public static String m16333c() {
        return "17.2.1";
    }

    /* renamed from: c */
    public final void m16332c(final SettingsDataProvider settingsDataProvider) {
        Future<?> submit = this.f26987l.submit(new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsCore.2
            @Override // java.lang.Runnable
            public void run() {
                CrashlyticsCore.this.m16339a(settingsDataProvider);
            }
        });
        Logger.m16548a().m16546a("Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.");
        try {
            submit.get(4L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Logger.m16548a().m16543b("Crashlytics was interrupted during initialization.", e);
        } catch (ExecutionException e2) {
            Logger.m16548a().m16543b("Problem encountered during Crashlytics initialization.", e2);
        } catch (TimeoutException e3) {
            Logger.m16548a().m16543b("Crashlytics timed out during initialization.", e3);
        }
    }

    /* renamed from: d */
    public boolean m16330d(SettingsDataProvider settingsDataProvider) {
        String e = CommonUtils.m16461e(this.f26976a);
        Logger a = Logger.m16548a();
        a.m16546a("Mapping file ID is: " + e);
        if (m16337a(e, CommonUtils.m16484a(this.f26976a, "com.crashlytics.RequireBuildId", true))) {
            String b = this.f26977b.m16682f().m16667b();
            try {
                Logger a2 = Logger.m16548a();
                a2.m16542c("Initializing Crashlytics " + m16333c());
                FileStoreImpl fileStoreImpl = new FileStoreImpl(this.f26976a);
                this.f26981f = new CrashlyticsFileMarker("crash_marker", fileStoreImpl);
                this.f26980e = new CrashlyticsFileMarker("initialization_marker", fileStoreImpl);
                HttpRequestFactory httpRequestFactory = new HttpRequestFactory();
                AppData a3 = AppData.m16502a(this.f26976a, this.f26984i, b, e);
                ResourceUnityVersionProvider resourceUnityVersionProvider = new ResourceUnityVersionProvider(this.f26976a);
                Logger a4 = Logger.m16548a();
                a4.m16546a("Installer package name is: " + a3.f26859c);
                this.f26983h = new CrashlyticsController(this.f26976a, this.f26988m, httpRequestFactory, this.f26984i, this.f26978c, fileStoreImpl, this.f26981f, a3, null, null, this.f26989n, resourceUnityVersionProvider, this.f26986k, settingsDataProvider);
                boolean b2 = m16336b();
                m16342a();
                this.f26983h.m16408a(Thread.getDefaultUncaughtExceptionHandler(), settingsDataProvider);
                if (!b2 || !CommonUtils.m16469b(this.f26976a)) {
                    Logger.m16548a().m16546a("Exception handling initialization successful");
                    return true;
                }
                Logger.m16548a().m16546a("Crashlytics did not finish previous background initialization. Initializing synchronously.");
                m16332c(settingsDataProvider);
                return false;
            } catch (Exception e2) {
                Logger.m16548a().m16543b("Crashlytics was not started due to an exception during initialization", e2);
                this.f26983h = null;
                return false;
            }
        } else {
            throw new IllegalStateException("The Crashlytics build ID is missing. This occurs when Crashlytics tooling is absent from your app's build configuration. Please review Crashlytics onboarding instructions and ensure you have a valid Crashlytics account.");
        }
    }

    /* renamed from: e */
    public void m16329e() {
        this.f26988m.m16452a();
        this.f26980e.m16326a();
        Logger.m16548a().m16546a("Initialization marker file created.");
    }

    /* renamed from: b */
    public Task<Void> m16334b(final SettingsDataProvider settingsDataProvider) {
        return Utils.m16223a(this.f26987l, new Callable<Task<Void>>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsCore.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Task<Void> call() throws Exception {
                return CrashlyticsCore.this.m16339a(settingsDataProvider);
            }
        });
    }

    /* renamed from: a */
    public final Task<Void> m16339a(SettingsDataProvider settingsDataProvider) {
        m16329e();
        this.f26983h.m16402b();
        try {
            this.f26985j.mo16507a(CrashlyticsCore$$Lambda$1.m16328a(this));
            Settings settings = settingsDataProvider.getSettings();
            if (!settings.mo15670a().f27449a) {
                Logger.m16548a().m16546a("Collection of crash reports disabled in Crashlytics settings.");
                return Tasks.m21880a((Exception) new RuntimeException("Collection of crash reports disabled in Crashlytics settings."));
            }
            if (!this.f26983h.m16401b(settings.mo15668b().f27450a)) {
                Logger.m16548a().m16546a("Could not finalize previous sessions.");
            }
            return this.f26983h.m16442a(1.0f, settingsDataProvider.mo15678a());
        } catch (Exception e) {
            Logger.m16548a().m16543b("Crashlytics encountered a problem during asynchronous initialization.", e);
            return Tasks.m21880a(e);
        } finally {
            m16331d();
        }
    }

    /* renamed from: b */
    public boolean m16336b() {
        return this.f26980e.m16324c();
    }

    /* renamed from: a */
    public void m16338a(String str) {
        this.f26983h.m16438a(System.currentTimeMillis() - this.f26979d, str);
    }

    /* renamed from: a */
    public final void m16342a() {
        try {
            this.f26982g = Boolean.TRUE.equals((Boolean) Utils.m16231a(this.f26988m.m16446b(new Callable<Boolean>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsCore.4
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public Boolean call() throws Exception {
                    return Boolean.valueOf(CrashlyticsCore.this.f26983h.m16387d());
                }
            })));
        } catch (Exception unused) {
            this.f26982g = false;
        }
    }

    /* renamed from: a */
    public static boolean m16337a(String str, boolean z) {
        if (!z) {
            Logger.m16548a().m16546a("Configured not to require a build ID.");
            return true;
        } else if (!CommonUtils.m16466b(str)) {
            return true;
        } else {
            Log.e("FirebaseCrashlytics", ".");
            Log.e("FirebaseCrashlytics", ".     |  | ");
            Log.e("FirebaseCrashlytics", ".     |  |");
            Log.e("FirebaseCrashlytics", ".     |  |");
            Log.e("FirebaseCrashlytics", ".   \\ |  | /");
            Log.e("FirebaseCrashlytics", ".    \\    /");
            Log.e("FirebaseCrashlytics", ".     \\  /");
            Log.e("FirebaseCrashlytics", ".      \\/");
            Log.e("FirebaseCrashlytics", ".");
            Log.e("FirebaseCrashlytics", "The Crashlytics build ID is missing. This occurs when Crashlytics tooling is absent from your app's build configuration. Please review Crashlytics onboarding instructions and ensure you have a valid Crashlytics account.");
            Log.e("FirebaseCrashlytics", ".");
            Log.e("FirebaseCrashlytics", ".      /\\");
            Log.e("FirebaseCrashlytics", ".     /  \\");
            Log.e("FirebaseCrashlytics", ".    /    \\");
            Log.e("FirebaseCrashlytics", ".   / |  | \\");
            Log.e("FirebaseCrashlytics", ".     |  |");
            Log.e("FirebaseCrashlytics", ".     |  |");
            Log.e("FirebaseCrashlytics", ".     |  |");
            Log.e("FirebaseCrashlytics", ".");
            return false;
        }
    }

    /* renamed from: d */
    public void m16331d() {
        this.f26988m.m16446b(new Callable<Boolean>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsCore.3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Boolean call() throws Exception {
                try {
                    boolean d = CrashlyticsCore.this.f26980e.m16323d();
                    Logger a = Logger.m16548a();
                    a.m16546a("Initialization marker file removed: " + d);
                    return Boolean.valueOf(d);
                } catch (Exception e) {
                    Logger.m16548a().m16543b("Problem encountered deleting Crashlytics initialization marker.", e);
                    return false;
                }
            }
        });
    }
}
