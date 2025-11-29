package com.google.firebase.crashlytics.internal.settings;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.common.CurrentTimeProvider;
import com.google.firebase.crashlytics.internal.common.DataCollectionArbiter;
import com.google.firebase.crashlytics.internal.common.DeliveryMechanism;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.google.firebase.crashlytics.internal.common.SystemCurrentTimeProvider;
import com.google.firebase.crashlytics.internal.network.HttpRequestFactory;
import com.google.firebase.crashlytics.internal.settings.model.AppSettingsData;
import com.google.firebase.crashlytics.internal.settings.model.Settings;
import com.google.firebase.crashlytics.internal.settings.model.SettingsData;
import com.google.firebase.crashlytics.internal.settings.model.SettingsRequest;
import com.google.firebase.crashlytics.internal.settings.network.DefaultSettingsSpiCall;
import com.google.firebase.crashlytics.internal.settings.network.SettingsSpiCall;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class SettingsController implements SettingsDataProvider {

    /* renamed from: a */
    public final Context f27420a;

    /* renamed from: b */
    public final SettingsRequest f27421b;

    /* renamed from: c */
    public final SettingsJsonParser f27422c;

    /* renamed from: d */
    public final CurrentTimeProvider f27423d;

    /* renamed from: e */
    public final CachedSettingsIo f27424e;

    /* renamed from: f */
    public final SettingsSpiCall f27425f;

    /* renamed from: g */
    public final DataCollectionArbiter f27426g;

    /* renamed from: h */
    public final AtomicReference<Settings> f27427h = new AtomicReference<>();

    /* renamed from: i */
    public final AtomicReference<TaskCompletionSource<AppSettingsData>> f27428i = new AtomicReference<>(new TaskCompletionSource());

    public SettingsController(Context context, SettingsRequest settingsRequest, CurrentTimeProvider currentTimeProvider, SettingsJsonParser settingsJsonParser, CachedSettingsIo cachedSettingsIo, SettingsSpiCall settingsSpiCall, DataCollectionArbiter dataCollectionArbiter) {
        this.f27420a = context;
        this.f27421b = settingsRequest;
        this.f27423d = currentTimeProvider;
        this.f27422c = settingsJsonParser;
        this.f27424e = cachedSettingsIo;
        this.f27425f = settingsSpiCall;
        this.f27426g = dataCollectionArbiter;
        this.f27427h.set(DefaultSettingsJsonTransform.m15701a(currentTimeProvider));
    }

    @Override // com.google.firebase.crashlytics.internal.settings.SettingsDataProvider
    public Settings getSettings() {
        return this.f27427h.get();
    }

    /* renamed from: b */
    public boolean m15687b() {
        return !m15685c().equals(this.f27421b.f27463f);
    }

    /* renamed from: c */
    public final String m15685c() {
        return CommonUtils.m16458h(this.f27420a).getString("existing_instance_identifier", "");
    }

    /* renamed from: a */
    public static SettingsController m15696a(Context context, String str, IdManager idManager, HttpRequestFactory httpRequestFactory, String str2, String str3, String str4, DataCollectionArbiter dataCollectionArbiter) {
        String c = idManager.m16275c();
        SystemCurrentTimeProvider systemCurrentTimeProvider = new SystemCurrentTimeProvider();
        return new SettingsController(context, new SettingsRequest(str, idManager.m16274d(), idManager.m16273e(), idManager.m16272f(), idManager, CommonUtils.m16471a(CommonUtils.m16461e(context), str, str3, str2), str3, str2, DeliveryMechanism.m16286a(c).getId()), systemCurrentTimeProvider, new SettingsJsonParser(systemCurrentTimeProvider), new CachedSettingsIo(context), new DefaultSettingsSpiCall(str4, String.format(Locale.US, "https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/%s/settings", str), httpRequestFactory), dataCollectionArbiter);
    }

    @Override // com.google.firebase.crashlytics.internal.settings.SettingsDataProvider
    /* renamed from: a */
    public Task<AppSettingsData> mo15678a() {
        return this.f27428i.get().m21889a();
    }

    /* renamed from: a */
    public Task<Void> m15689a(Executor executor) {
        return m15694a(SettingsCacheBehavior.USE_CACHE, executor);
    }

    /* renamed from: a */
    public Task<Void> m15694a(SettingsCacheBehavior settingsCacheBehavior, Executor executor) {
        SettingsData a;
        if (m15687b() || (a = m15695a(settingsCacheBehavior)) == null) {
            SettingsData a2 = m15695a(SettingsCacheBehavior.IGNORE_CACHE_EXPIRATION);
            if (a2 != null) {
                this.f27427h.set(a2);
                this.f27428i.get().m21884b((TaskCompletionSource<AppSettingsData>) a2.m15667c());
            }
            return this.f27426g.m16289d().mo21844a(executor, new SuccessContinuation<Void, Void>() { // from class: com.google.firebase.crashlytics.internal.settings.SettingsController.1
                @NonNull
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public Task<Void> mo15680a(@Nullable Void r5) throws Exception {
                    JSONObject a3 = SettingsController.this.f27425f.mo15656a(SettingsController.this.f27421b, true);
                    if (a3 != null) {
                        SettingsData a4 = SettingsController.this.f27422c.m15676a(a3);
                        SettingsController.this.f27424e.m15703a(a4.m15666d(), a3);
                        SettingsController.this.m15688a(a3, "Loaded settings: ");
                        SettingsController settingsController = SettingsController.this;
                        settingsController.m15690a(settingsController.f27421b.f27463f);
                        SettingsController.this.f27427h.set(a4);
                        ((TaskCompletionSource) SettingsController.this.f27428i.get()).m21884b((TaskCompletionSource) a4.m15667c());
                        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                        taskCompletionSource.m21884b((TaskCompletionSource) a4.m15667c());
                        SettingsController.this.f27428i.set(taskCompletionSource);
                    }
                    return Tasks.m21879a((Object) null);
                }
            });
        }
        this.f27427h.set(a);
        this.f27428i.get().m21884b((TaskCompletionSource<AppSettingsData>) a.m15667c());
        return Tasks.m21879a((Object) null);
    }

    /* renamed from: a */
    public final SettingsData m15695a(SettingsCacheBehavior settingsCacheBehavior) {
        Exception e;
        SettingsData settingsData = null;
        try {
            if (!SettingsCacheBehavior.SKIP_CACHE_LOOKUP.equals(settingsCacheBehavior)) {
                JSONObject b = this.f27424e.m15702b();
                if (b != null) {
                    SettingsData a = this.f27422c.m15676a(b);
                    if (a != null) {
                        m15688a(b, "Loaded cached settings: ");
                        long a2 = this.f27423d.mo16236a();
                        if (!SettingsCacheBehavior.IGNORE_CACHE_EXPIRATION.equals(settingsCacheBehavior) && a.m15669a(a2)) {
                            Logger.m16548a().m16546a("Cached settings have expired.");
                        }
                        try {
                            Logger.m16548a().m16546a("Returning cached settings.");
                            settingsData = a;
                        } catch (Exception e2) {
                            e = e2;
                            settingsData = a;
                            Logger.m16548a().m16543b("Failed to get cached settings", e);
                            return settingsData;
                        }
                    } else {
                        Logger.m16548a().m16543b("Failed to parse cached settings data.", null);
                    }
                } else {
                    Logger.m16548a().m16546a("No cached settings data found.");
                }
            }
        } catch (Exception e3) {
            e = e3;
        }
        return settingsData;
    }

    /* renamed from: a */
    public final void m15688a(JSONObject jSONObject, String str) throws JSONException {
        Logger a = Logger.m16548a();
        a.m16546a(str + jSONObject.toString());
    }

    @SuppressLint({"CommitPrefEdits"})
    /* renamed from: a */
    public final boolean m15690a(String str) {
        SharedPreferences.Editor edit = CommonUtils.m16458h(this.f27420a).edit();
        edit.putString("existing_instance_identifier", str);
        edit.apply();
        return true;
    }
}
