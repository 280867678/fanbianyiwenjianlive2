package com.google.firebase.crashlytics;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.MissingNativeComponent;
import com.google.firebase.crashlytics.internal.Onboarding;
import com.google.firebase.crashlytics.internal.analytics.BlockingAnalyticsEventLogger;
import com.google.firebase.crashlytics.internal.analytics.BreadcrumbAnalyticsEventReceiver;
import com.google.firebase.crashlytics.internal.analytics.CrashlyticsOriginAnalyticsEventLogger;
import com.google.firebase.crashlytics.internal.analytics.UnavailableAnalyticsEventLogger;
import com.google.firebase.crashlytics.internal.breadcrumbs.DisabledBreadcrumbSource;
import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import com.google.firebase.crashlytics.internal.common.DataCollectionArbiter;
import com.google.firebase.crashlytics.internal.common.ExecutorUtils;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.google.firebase.crashlytics.internal.settings.SettingsController;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.tencent.smtt.sdk.TbsListener;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class FirebaseCrashlytics {

    /* renamed from: a */
    public final CrashlyticsCore f26817a;

    public FirebaseCrashlytics(@NonNull CrashlyticsCore crashlyticsCore) {
        this.f26817a = crashlyticsCore;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.google.firebase.crashlytics.internal.analytics.CrashlyticsOriginAnalyticsEventLogger] */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.google.firebase.crashlytics.CrashlyticsAnalyticsListener] */
    /* JADX WARN: Type inference failed for: r6v2, types: [com.google.firebase.crashlytics.internal.analytics.AnalyticsEventReceiver, com.google.firebase.crashlytics.internal.analytics.BlockingAnalyticsEventLogger] */
    @Nullable
    /* renamed from: a */
    public static FirebaseCrashlytics m16551a(@NonNull FirebaseApp firebaseApp, @NonNull FirebaseInstallationsApi firebaseInstallationsApi, @Nullable CrashlyticsNativeComponent crashlyticsNativeComponent, @Nullable AnalyticsConnector analyticsConnector) {
        UnavailableAnalyticsEventLogger unavailableAnalyticsEventLogger;
        BreadcrumbAnalyticsEventReceiver breadcrumbAnalyticsEventReceiver;
        Context c = firebaseApp.m16685c();
        IdManager idManager = new IdManager(c, c.getPackageName(), firebaseInstallationsApi);
        DataCollectionArbiter dataCollectionArbiter = new DataCollectionArbiter(firebaseApp);
        MissingNativeComponent missingNativeComponent = crashlyticsNativeComponent == null ? new MissingNativeComponent() : crashlyticsNativeComponent;
        final Onboarding onboarding = new Onboarding(firebaseApp, c, idManager, dataCollectionArbiter);
        if (analyticsConnector != null) {
            Logger.m16548a().m16546a("Firebase Analytics is available.");
            ?? crashlyticsOriginAnalyticsEventLogger = new CrashlyticsOriginAnalyticsEventLogger(analyticsConnector);
            ?? crashlyticsAnalyticsListener = new CrashlyticsAnalyticsListener();
            if (m16550a(analyticsConnector, crashlyticsAnalyticsListener) != null) {
                Logger.m16548a().m16546a("Firebase Analytics listener registered successfully.");
                BreadcrumbAnalyticsEventReceiver breadcrumbAnalyticsEventReceiver2 = new BreadcrumbAnalyticsEventReceiver();
                ?? blockingAnalyticsEventLogger = new BlockingAnalyticsEventLogger(crashlyticsOriginAnalyticsEventLogger, TbsListener.ErrorCode.INFO_CODE_MINIQB, TimeUnit.MILLISECONDS);
                crashlyticsAnalyticsListener.m16559a(breadcrumbAnalyticsEventReceiver2);
                crashlyticsAnalyticsListener.m16556b(blockingAnalyticsEventLogger);
                unavailableAnalyticsEventLogger = blockingAnalyticsEventLogger;
                breadcrumbAnalyticsEventReceiver = breadcrumbAnalyticsEventReceiver2;
            } else {
                Logger.m16548a().m16546a("Firebase Analytics listener registration failed.");
                breadcrumbAnalyticsEventReceiver = new DisabledBreadcrumbSource();
                unavailableAnalyticsEventLogger = crashlyticsOriginAnalyticsEventLogger;
            }
        } else {
            Logger.m16548a().m16546a("Firebase Analytics is unavailable.");
            breadcrumbAnalyticsEventReceiver = new DisabledBreadcrumbSource();
            unavailableAnalyticsEventLogger = new UnavailableAnalyticsEventLogger();
        }
        final CrashlyticsCore crashlyticsCore = new CrashlyticsCore(firebaseApp, idManager, missingNativeComponent, dataCollectionArbiter, breadcrumbAnalyticsEventReceiver, unavailableAnalyticsEventLogger, ExecutorUtils.m16285a("Crashlytics Exception Handler"));
        if (!onboarding.m16512e()) {
            Logger.m16548a().m16544b("Unable to start Crashlytics.");
            return null;
        }
        final ExecutorService a = ExecutorUtils.m16285a("com.google.firebase.crashlytics.startup");
        final SettingsController a2 = onboarding.m16522a(c, firebaseApp, a);
        final boolean d = crashlyticsCore.m16330d(a2);
        Tasks.m21877a(a, new Callable<Void>() { // from class: com.google.firebase.crashlytics.FirebaseCrashlytics.1
            @Override // java.util.concurrent.Callable
            public Void call() throws Exception {
                Onboarding.this.m16517a(a, a2);
                if (!d) {
                    return null;
                }
                crashlyticsCore.m16334b(a2);
                return null;
            }
        });
        return new FirebaseCrashlytics(crashlyticsCore);
    }

    /* renamed from: a */
    public static AnalyticsConnector.AnalyticsConnectorHandle m16550a(@NonNull AnalyticsConnector analyticsConnector, @NonNull CrashlyticsAnalyticsListener crashlyticsAnalyticsListener) {
        AnalyticsConnector.AnalyticsConnectorHandle a = analyticsConnector.mo16655a("clx", crashlyticsAnalyticsListener);
        if (a == null) {
            Logger.m16548a().m16546a("Could not register AnalyticsConnectorListener with Crashlytics origin.");
            a = analyticsConnector.mo16655a("crash", crashlyticsAnalyticsListener);
            if (a != null) {
                Logger.m16548a().m16540d("A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.");
            }
        }
        return a;
    }

    @NonNull
    /* renamed from: a */
    public static FirebaseCrashlytics m16552a() {
        FirebaseCrashlytics firebaseCrashlytics = (FirebaseCrashlytics) FirebaseApp.m16684d().m16690a(FirebaseCrashlytics.class);
        if (firebaseCrashlytics != null) {
            return firebaseCrashlytics;
        }
        throw new NullPointerException("FirebaseCrashlytics component is not present.");
    }

    /* renamed from: a */
    public void m16549a(@NonNull String str) {
        this.f26817a.m16338a(str);
    }
}
