package tencent.p684v9;

import android.content.Context;
import android.util.Log;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import tencent.p374l9.Logger;
import tencent.p467o9.DataCollectionArbiter;
import tencent.p467o9.SystemCurrentTimeProvider;
import tencent.p583s1.outline;
import tencent.p620t7.C5416i;
import tencent.p715w9.AbstractC6184d;
import tencent.p715w9.AppSettingsData;
import tencent.p715w9.SessionSettingsData;
import tencent.p715w9.SettingsData;
import tencent.p715w9.SettingsRequest;
import tencent.p746x9.DefaultSettingsSpiCall;

/* compiled from: SettingsController.java */
/* renamed from: tencent.v9.e */
/* loaded from: classes.dex */
public class C5853e implements SettingsDataProvider {

    /* renamed from: a */
    public final Context f22506a;

    /* renamed from: b */
    public final SettingsRequest f22507b;

    /* renamed from: c */
    public final SettingsJsonParser f22508c;

    /* renamed from: d */
    public final SystemCurrentTimeProvider f22509d;

    /* renamed from: e */
    public final CachedSettingsIo f22510e;

    /* renamed from: f */
    public final DefaultSettingsSpiCall f22511f;

    /* renamed from: g */
    public final DataCollectionArbiter f22512g;

    /* renamed from: h */
    public final AtomicReference<AbstractC6184d> f22513h;

    /* renamed from: i */
    public final AtomicReference<C5416i<AppSettingsData>> f22514i = new AtomicReference<>(new C5416i());

    public C5853e(Context context, SettingsRequest fVar, SystemCurrentTimeProvider o0Var, SettingsJsonParser gVar, CachedSettingsIo aVar, DefaultSettingsSpiCall aVar2, DataCollectionArbiter g0Var) {
        AtomicReference<AbstractC6184d> atomicReference = new AtomicReference<>();
        this.f22513h = atomicReference;
        this.f22506a = context;
        this.f22507b = fVar;
        this.f22509d = o0Var;
        this.f22508c = gVar;
        this.f22510e = aVar;
        this.f22511f = aVar2;
        this.f22512g = g0Var;
        JSONObject jSONObject = new JSONObject();
        atomicReference.set(new SettingsData(DefaultSettingsJsonTransform.m2288c(o0Var, 3600L, jSONObject), null, new SessionSettingsData(jSONObject.optInt("max_custom_exception_events", 8), 4), DefaultSettingsJsonTransform.m2289b(jSONObject), 0, 3600));
    }

    /* renamed from: a */
    public final SettingsData m2286a(SettingsCacheBehavior cVar) {
        Exception e;
        SettingsData eVar = null;
        try {
            if (!SettingsCacheBehavior.SKIP_CACHE_LOOKUP.equals(cVar)) {
                JSONObject a = this.f22510e.m2290a();
                if (a != null) {
                    SettingsData a2 = this.f22508c.m2283a(a);
                    if (a2 != null) {
                        m2284c(a, "Loaded cached settings: ");
                        Objects.requireNonNull(this.f22509d);
                        long currentTimeMillis = System.currentTimeMillis();
                        if (!SettingsCacheBehavior.IGNORE_CACHE_EXPIRATION.equals(cVar)) {
                            if (a2.f23669d < currentTimeMillis) {
                                Logger.f13258a.m7184e("Cached settings have expired.");
                            }
                        }
                        try {
                            Logger.f13258a.m7184e("Returning cached settings.");
                            eVar = a2;
                        } catch (Exception e2) {
                            e = e2;
                            eVar = a2;
                            if (Logger.f13258a.m7188a(6)) {
                                Log.e("FirebaseCrashlytics", "Failed to get cached settings", e);
                            }
                            return eVar;
                        }
                    } else if (Logger.f13258a.m7188a(6)) {
                        Log.e("FirebaseCrashlytics", "Failed to parse cached settings data.", null);
                    }
                } else {
                    Logger.f13258a.m7187b("No cached settings data found.");
                }
            }
        } catch (Exception e3) {
            e = e3;
        }
        return eVar;
    }

    /* renamed from: b */
    public AbstractC6184d m2285b() {
        return this.f22513h.get();
    }

    /* renamed from: c */
    public final void m2284c(JSONObject jSONObject, String str) {
        Logger fVar = Logger.f13258a;
        StringBuilder T = outline.m3646T(str);
        T.append(jSONObject.toString());
        fVar.m7187b(T.toString());
    }
}
