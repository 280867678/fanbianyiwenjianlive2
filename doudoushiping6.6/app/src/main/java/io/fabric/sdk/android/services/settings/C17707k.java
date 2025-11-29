package io.fabric.sdk.android.services.settings;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import io.fabric.sdk.android.AbstractC17568i;
import io.fabric.sdk.android.AbstractC17571l;
import io.fabric.sdk.android.C17558d;
import io.fabric.sdk.android.services.common.AbstractC17622j;
import io.fabric.sdk.android.services.common.C17630o;
import io.fabric.sdk.android.services.common.CommonUtils;
import io.fabric.sdk.android.services.p463c.AbstractC17602d;
import io.fabric.sdk.android.services.p463c.C17603e;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: io.fabric.sdk.android.services.settings.k */
/* loaded from: classes.dex */
public class C17707k implements AbstractC17718s {

    /* renamed from: a */
    private static final String f56210a = "Unknown error while loading Crashlytics settings. Crashes will be cached until settings can be retrieved.";

    /* renamed from: b */
    private static final String f56211b = "existing_instance_identifier";

    /* renamed from: c */
    private final C17722w f56212c;

    /* renamed from: d */
    private final AbstractC17721v f56213d;

    /* renamed from: e */
    private final AbstractC17622j f56214e;

    /* renamed from: f */
    private final AbstractC17704h f56215f;

    /* renamed from: g */
    private final AbstractC17723x f56216g;

    /* renamed from: h */
    private final AbstractC17568i f56217h;

    /* renamed from: i */
    private final AbstractC17602d f56218i;

    public C17707k(AbstractC17568i iVar, C17722w wVar, AbstractC17622j jVar, AbstractC17721v vVar, AbstractC17704h hVar, AbstractC17723x xVar) {
        this.f56217h = iVar;
        this.f56212c = wVar;
        this.f56214e = jVar;
        this.f56213d = vVar;
        this.f56215f = hVar;
        this.f56216g = xVar;
        this.f56218i = new C17603e(this.f56217h);
    }

    @Override // io.fabric.sdk.android.services.settings.AbstractC17718s
    /* renamed from: a */
    public C17719t mo17430a() {
        return mo17429a(SettingsCacheBehavior.USE_CACHE);
    }

    @Override // io.fabric.sdk.android.services.settings.AbstractC17718s
    /* renamed from: a */
    public C17719t mo17429a(SettingsCacheBehavior settingsCacheBehavior) {
        JSONObject a;
        C17719t tVar = null;
        if (!new C17630o().m17795c(this.f56217h.m18028u())) {
            C17558d.m18063i().mo18001a(C17558d.f55732a, "Not fetching settings, because data collection is disabled by Firebase.");
            return null;
        }
        try {
            if (!C17558d.m18062j() && !m17464d()) {
                tVar = m17466b(settingsCacheBehavior);
            }
            if (tVar == null && (a = this.f56216g.mo17425a(this.f56212c)) != null) {
                tVar = this.f56213d.mo17427a(this.f56214e, a);
                this.f56215f.mo17470a(tVar.f56264g, a);
                m17468a(a, "Loaded settings: ");
                m17469a(m17467b());
            }
            return tVar == null ? m17466b(SettingsCacheBehavior.IGNORE_CACHE_EXPIRATION) : tVar;
        } catch (Exception e) {
            C17558d.m18063i().mo17992e(C17558d.f55732a, f56210a, e);
            return null;
        }
    }

    /* renamed from: b */
    private C17719t m17466b(SettingsCacheBehavior settingsCacheBehavior) {
        Exception e;
        C17719t tVar = null;
        try {
            if (!SettingsCacheBehavior.SKIP_CACHE_LOOKUP.equals(settingsCacheBehavior)) {
                JSONObject a = this.f56215f.mo17471a();
                if (a != null) {
                    C17719t a2 = this.f56213d.mo17427a(this.f56214e, a);
                    if (a2 != null) {
                        m17468a(a, "Loaded cached settings: ");
                        long a3 = this.f56214e.mo17756a();
                        if (!SettingsCacheBehavior.IGNORE_CACHE_EXPIRATION.equals(settingsCacheBehavior) && a2.m17428a(a3)) {
                            C17558d.m18063i().mo18001a(C17558d.f55732a, "Cached settings have expired.");
                        }
                        try {
                            C17558d.m18063i().mo18001a(C17558d.f55732a, "Returning cached settings.");
                            tVar = a2;
                        } catch (Exception e2) {
                            e = e2;
                            tVar = a2;
                            C17558d.m18063i().mo17992e(C17558d.f55732a, "Failed to get cached settings", e);
                            return tVar;
                        }
                    } else {
                        C17558d.m18063i().mo17992e(C17558d.f55732a, "Failed to transform cached settings data.", null);
                    }
                } else {
                    C17558d.m18063i().mo18001a(C17558d.f55732a, "No cached settings data found.");
                }
            }
        } catch (Exception e3) {
            e = e3;
        }
        return tVar;
    }

    /* renamed from: a */
    private void m17468a(JSONObject jSONObject, String str) throws JSONException {
        AbstractC17571l i = C17558d.m18063i();
        i.mo18001a(C17558d.f55732a, str + jSONObject.toString());
    }

    /* renamed from: b */
    String m17467b() {
        return CommonUtils.m17896a(CommonUtils.m17869n(this.f56217h.m18028u()));
    }

    /* renamed from: c */
    String m17465c() {
        return this.f56218i.mo17930a().getString(f56211b, "");
    }

    @SuppressLint({"CommitPrefEdits"})
    /* renamed from: a */
    boolean m17469a(String str) {
        SharedPreferences.Editor b = this.f56218i.mo17928b();
        b.putString(f56211b, str);
        return this.f56218i.mo17929a(b);
    }

    /* renamed from: d */
    boolean m17464d() {
        return !m17465c().equals(m17467b());
    }
}
