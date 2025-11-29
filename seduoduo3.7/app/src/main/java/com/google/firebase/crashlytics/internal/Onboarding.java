package com.google.firebase.crashlytics.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import com.google.firebase.crashlytics.internal.common.DataCollectionArbiter;
import com.google.firebase.crashlytics.internal.common.DeliveryMechanism;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.google.firebase.crashlytics.internal.network.HttpRequestFactory;
import com.google.firebase.crashlytics.internal.settings.SettingsCacheBehavior;
import com.google.firebase.crashlytics.internal.settings.SettingsController;
import com.google.firebase.crashlytics.internal.settings.model.AppRequestData;
import com.google.firebase.crashlytics.internal.settings.model.AppSettingsData;
import com.google.firebase.crashlytics.internal.settings.network.CreateAppSpiCall;
import com.google.firebase.crashlytics.internal.settings.network.UpdateAppSpiCall;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public class Onboarding {

    /* renamed from: a */
    public final HttpRequestFactory f26827a = new HttpRequestFactory();

    /* renamed from: b */
    public final FirebaseApp f26828b;

    /* renamed from: c */
    public final Context f26829c;

    /* renamed from: d */
    public PackageManager f26830d;

    /* renamed from: e */
    public String f26831e;

    /* renamed from: f */
    public PackageInfo f26832f;

    /* renamed from: g */
    public String f26833g;

    /* renamed from: h */
    public String f26834h;

    /* renamed from: i */
    public String f26835i;

    /* renamed from: j */
    public String f26836j;

    /* renamed from: k */
    public String f26837k;

    /* renamed from: l */
    public IdManager f26838l;

    /* renamed from: m */
    public DataCollectionArbiter f26839m;

    public Onboarding(FirebaseApp firebaseApp, Context context, IdManager idManager, DataCollectionArbiter dataCollectionArbiter) {
        this.f26828b = firebaseApp;
        this.f26829c = context;
        this.f26838l = idManager;
        this.f26839m = dataCollectionArbiter;
    }

    /* renamed from: d */
    public static String m16513d() {
        return CrashlyticsCore.m16333c();
    }

    /* renamed from: b */
    public final boolean m16515b(AppSettingsData appSettingsData, String str, boolean z) {
        return new UpdateAppSpiCall(m16514c(), appSettingsData.f27441b, this.f26827a, m16513d()).m15664a(m16518a(appSettingsData.f27445f, str), z);
    }

    /* renamed from: c */
    public String m16514c() {
        return CommonUtils.m16468b(this.f26829c, "com.crashlytics.ApiEndpoint");
    }

    /* renamed from: e */
    public boolean m16512e() {
        try {
            this.f26835i = this.f26838l.m16275c();
            this.f26830d = this.f26829c.getPackageManager();
            this.f26831e = this.f26829c.getPackageName();
            this.f26832f = this.f26830d.getPackageInfo(this.f26831e, 0);
            this.f26833g = Integer.toString(this.f26832f.versionCode);
            this.f26834h = this.f26832f.versionName == null ? "0.0" : this.f26832f.versionName;
            this.f26836j = this.f26830d.getApplicationLabel(this.f26829c.getApplicationInfo()).toString();
            this.f26837k = Integer.toString(this.f26829c.getApplicationInfo().targetSdkVersion);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            Logger.m16548a().m16543b("Failed init", e);
            return false;
        }
    }

    /* renamed from: a */
    public Context m16523a() {
        return this.f26829c;
    }

    /* renamed from: a */
    public void m16517a(final Executor executor, final SettingsController settingsController) {
        final String b = this.f26828b.m16682f().m16667b();
        this.f26839m.m16289d().mo21844a(executor, new SuccessContinuation<Void, AppSettingsData>() { // from class: com.google.firebase.crashlytics.internal.Onboarding.2
            @NonNull
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public Task<AppSettingsData> mo15680a(@Nullable Void r1) throws Exception {
                return settingsController.mo15678a();
            }
        }).mo21844a(executor, (SuccessContinuation<TContinuationResult, TContinuationResult>) new SuccessContinuation<AppSettingsData, Void>() { // from class: com.google.firebase.crashlytics.internal.Onboarding.1
            @NonNull
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public Task<Void> mo15680a(@Nullable AppSettingsData appSettingsData) throws Exception {
                try {
                    Onboarding.this.m16520a(appSettingsData, b, settingsController, executor, true);
                    return null;
                } catch (Exception e) {
                    Logger.m16548a().m16543b("Error performing auto configuration.", e);
                    throw e;
                }
            }
        });
    }

    /* renamed from: b */
    public final IdManager m16516b() {
        return this.f26838l;
    }

    /* renamed from: a */
    public SettingsController m16522a(Context context, FirebaseApp firebaseApp, Executor executor) {
        SettingsController a = SettingsController.m15696a(context, firebaseApp.m16682f().m16667b(), this.f26838l, this.f26827a, this.f26833g, this.f26834h, m16514c(), this.f26839m);
        a.m15689a(executor).mo21848a(executor, new Continuation<Void, Object>() { // from class: com.google.firebase.crashlytics.internal.Onboarding.3
            @Override // com.google.android.gms.tasks.Continuation
            /* renamed from: a */
            public Object mo16221a(@NonNull Task<Void> task) throws Exception {
                if (task.mo21837e()) {
                    return null;
                }
                Logger.m16548a().m16543b("Error fetching settings.", task.mo21853a());
                return null;
            }
        });
        return a;
    }

    /* renamed from: a */
    public final void m16520a(AppSettingsData appSettingsData, String str, SettingsController settingsController, Executor executor, boolean z) {
        if ("new".equals(appSettingsData.f27440a)) {
            if (m16519a(appSettingsData, str, z)) {
                settingsController.m15694a(SettingsCacheBehavior.SKIP_CACHE_LOOKUP, executor);
            } else {
                Logger.m16548a().m16543b("Failed to create app with Crashlytics service.", null);
            }
        } else if ("configured".equals(appSettingsData.f27440a)) {
            settingsController.m15694a(SettingsCacheBehavior.SKIP_CACHE_LOOKUP, executor);
        } else if (appSettingsData.f27446g) {
            Logger.m16548a().m16546a("Server says an update is required - forcing a full App update.");
            m16515b(appSettingsData, str, z);
        }
    }

    /* renamed from: a */
    public final boolean m16519a(AppSettingsData appSettingsData, String str, boolean z) {
        return new CreateAppSpiCall(m16514c(), appSettingsData.f27441b, this.f26827a, m16513d()).m15664a(m16518a(appSettingsData.f27445f, str), z);
    }

    /* renamed from: a */
    public final AppRequestData m16518a(String str, String str2) {
        return new AppRequestData(str, str2, m16516b().m16277b(), this.f26834h, this.f26833g, CommonUtils.m16471a(CommonUtils.m16461e(m16523a()), str2, this.f26834h, this.f26833g), this.f26836j, DeliveryMechanism.m16286a(this.f26835i).getId(), this.f26837k, "0");
    }
}
