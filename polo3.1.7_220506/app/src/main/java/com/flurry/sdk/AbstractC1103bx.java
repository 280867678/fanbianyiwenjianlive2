package com.flurry.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import com.flurry.android.FlurryAgent;
import com.flurry.sdk.C1120cc;
import com.flurry.sdk.C1126ch;
import com.flurry.sdk.C1222ex;
import java.util.List;
import java.util.TimerTask;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.bx */
/* loaded from: classes.dex */
public abstract class AbstractC1103bx extends C1232f {

    /* renamed from: a */
    public static boolean f2490a = false;

    /* renamed from: b */
    public C1120cc f2491b;

    /* renamed from: d */
    public AbstractRunnableC1136cp f2492d;

    /* renamed from: e */
    public AbstractC1106a f2493e;

    /* renamed from: f */
    public C1118ca f2494f;

    /* renamed from: g */
    public C1131ck f2495g;

    /* renamed from: h */
    public long f2496h;

    /* renamed from: i */
    public C1126ch f2497i;

    /* renamed from: com.flurry.sdk.bx$a */
    /* loaded from: classes.dex */
    public interface AbstractC1106a {
        /* renamed from: a */
        void mo19703a(C1120cc ccVar, boolean z);
    }

    public AbstractC1103bx(AbstractRunnableC1136cp cpVar, AbstractC1106a aVar, C1118ca caVar, C1131ck ckVar) {
        super("ConfigFetcher", C1222ex.m19477a(C1222ex.EnumC1224a.CONFIG));
        this.f2492d = cpVar;
        this.f2493e = aVar;
        this.f2494f = caVar;
        this.f2495g = ckVar;
    }

    /* renamed from: c */
    public static /* synthetic */ boolean m19732c(AbstractC1103bx bxVar) {
        if (!C1138cr.m19633a(C1038b.m19815a())) {
            return true;
        }
        C1150cy.m19607a("ConfigFetcher", "Compare version: current=" + bxVar.f2494f.f2542b + ", recorded=" + bxVar.f2494f.m19701a());
        int a = bxVar.f2494f.m19701a();
        C1118ca caVar = bxVar.f2494f;
        if (a < caVar.f2542b) {
            return true;
        }
        long j = caVar.f2543c;
        long j2 = 0;
        if (j != 0) {
            SharedPreferences sharedPreferences = caVar.f2541a;
            if (sharedPreferences != null) {
                j2 = sharedPreferences.getLong("lastFetch", 0L);
            }
            if (System.currentTimeMillis() - j2 > j) {
                return true;
            }
        } else if (!f2490a) {
            return true;
        }
        C1150cy.m19607a("ConfigFetcher", "It does not meet any criterias for data fetch.");
        return false;
    }

    /* renamed from: b */
    public abstract void mo19672b();

    /* renamed from: c */
    public abstract String mo19671c();

    /* renamed from: e */
    private void m19729e() {
        C1150cy.m19607a("ConfigFetcher", "Retry fetching Config data.");
        C1126ch chVar = this.f2497i;
        if (chVar == null) {
            this.f2497i = new C1126ch(C1126ch.EnumC1127a.values()[0]);
        } else {
            this.f2497i = new C1126ch(chVar.f2568a.m19674a());
        }
        if (this.f2497i.f2568a == C1126ch.EnumC1127a.ABANDON) {
            this.f2493e.mo19703a(this.f2491b, false);
            return;
        }
        this.f2493e.mo19703a(this.f2491b, true);
        this.f2494f.m19699a(new TimerTask() { // from class: com.flurry.sdk.bx.2
            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                AbstractC1103bx.this.m19731d();
            }
        }, this.f2497i.m19676a() * 1000);
    }

    /* renamed from: d */
    public final synchronized void m19731d() {
        String str;
        JSONObject jSONObject;
        String d;
        String c;
        String optString;
        String optString2;
        JSONObject a;
        C1150cy.m19607a("ConfigFetcher", "Fetching Config data.");
        this.f2492d.run();
        this.f2491b = this.f2492d.m19636h();
        if (this.f2491b == C1120cc.f2546a) {
            C1150cy.m19607a("ConfigFetcher", "Processing Config fetched data.");
            try {
                str = this.f2492d.f2599h;
                C1150cy.m19607a("ConfigFetcher", "JSON body: ".concat(String.valueOf(str)));
                jSONObject = new JSONObject(str);
                d = this.f2492d.m19640d();
                c = mo19671c();
                optString = jSONObject.optString("requestGuid");
                optString2 = jSONObject.optString("apiKey");
            } catch (JSONException e) {
                C1150cy.m19606a("ConfigFetcher", "Json parse error", e);
                this.f2491b = new C1120cc(C1120cc.EnumC1121a.NOT_VALID_JSON, e.toString());
            } catch (Exception e2) {
                C1150cy.m19606a("ConfigFetcher", "Fetch result error", e2);
                this.f2491b = new C1120cc(C1120cc.EnumC1121a.OTHER, e2.toString());
            }
            if (d.equals(optString) && c.equals(optString2)) {
                List<C1130cj> a2 = C1119cb.m19689a(jSONObject);
                long optLong = jSONObject.optLong("refreshInSeconds");
                this.f2495g.f2586d = optLong;
                if (!C1138cr.m19631a(this.f2494f.m19696d()) || !this.f2492d.mo19641c() || this.f2495g.m19655b(a2)) {
                    this.f2495g.m19661a(a2, this.f2492d.mo19641c());
                    this.f2491b = C1120cc.f2546a;
                    C1131ck ckVar = this.f2495g;
                    Context a3 = C1038b.m19815a();
                    if (!this.f2492d.mo19641c()) {
                        str = null;
                    }
                    if (str == null && (a = ckVar.m19658a(ckVar.f2583a, ckVar.f2585c, false)) != null) {
                        str = a.toString();
                    }
                    if (str != null) {
                        C1138cr.m19632a(a3, str);
                    }
                    C1118ca caVar = this.f2494f;
                    String g = this.f2492d.m19637g();
                    if (caVar.f2541a != null) {
                        caVar.f2541a.edit().putString("lastETag", g).apply();
                    }
                    C1118ca caVar2 = this.f2494f;
                    String e3 = this.f2492d.m19639e();
                    if (caVar2.f2541a != null) {
                        caVar2.f2541a.edit().putString("lastKeyId", e3).apply();
                    }
                    C1118ca caVar3 = this.f2494f;
                    String f = this.f2492d.m19638f();
                    if (caVar3.f2541a != null) {
                        caVar3.f2541a.edit().putString("lastRSA", f).apply();
                    }
                } else {
                    this.f2491b = C1120cc.f2547b;
                }
                f2490a = true;
                C1297gi.m19368a(this.f2495g.m19656b());
                C1118ca caVar4 = this.f2494f;
                String c2 = this.f2495g.m19653c();
                if (caVar4.f2541a != null) {
                    C1150cy.m19607a("ConfigMeta", "Save serialized variant IDs: ".concat(String.valueOf(c2)));
                    caVar4.f2541a.edit().putString("com.flurry.sdk.variant_ids", c2).apply();
                }
                C1118ca caVar5 = this.f2494f;
                if (caVar5.f2541a != null) {
                    caVar5.f2541a.edit().putInt("appVersion", caVar5.f2542b).apply();
                }
                this.f2494f.m19700a(System.currentTimeMillis());
                C1118ca caVar6 = this.f2494f;
                long j = optLong * 1000;
                if (j == 0) {
                    caVar6.f2543c = 0L;
                } else if (j > 604800000) {
                    caVar6.f2543c = 604800000L;
                } else if (j < 60000) {
                    caVar6.f2543c = 60000L;
                } else {
                    caVar6.f2543c = j;
                }
                if (caVar6.f2541a != null) {
                    caVar6.f2541a.edit().putLong("refreshFetch", caVar6.f2543c).apply();
                }
                if (C1109bz.m19716b() != null) {
                    C1109bz.m19716b();
                    C1132cl.m19647a(this.f2495g);
                }
                this.f2494f.m19698b();
                if (C1109bz.m19716b() != null) {
                    C1109bz.m19716b();
                    C1132cl.m19648a(this.f2491b.f2549d.f2558h, System.currentTimeMillis() - this.f2496h, this.f2491b.toString());
                }
                this.f2493e.mo19703a(this.f2491b, false);
                return;
            }
            C1120cc.EnumC1121a aVar = C1120cc.EnumC1121a.AUTHENTICATE;
            this.f2491b = new C1120cc(aVar, "Guid: " + d + ", payload: " + optString + " APIKey: " + c + ", payload: " + optString2);
            StringBuilder sb = new StringBuilder("Authentication error: ");
            sb.append(this.f2491b);
            C1150cy.m19601b("ConfigFetcher", sb.toString());
            m19729e();
        } else if (this.f2491b == C1120cc.f2547b) {
            this.f2494f.m19700a(System.currentTimeMillis());
            this.f2494f.m19698b();
            this.f2493e.mo19703a(this.f2491b, false);
        } else {
            C1150cy.m19609a(5, "ConfigFetcher", "fetch error:" + this.f2491b.toString());
            if (this.f2497i == null && this.f2491b.f2549d == C1120cc.EnumC1121a.UNKNOWN_CERTIFICATE) {
                FlurryAgent.onError("FlurryUnknownCertificate", this.f2491b.f2548c, "ConfigFetcher");
            }
            if (C1109bz.m19716b() != null) {
                C1109bz.m19716b();
                C1132cl.m19648a(this.f2491b.f2549d.f2558h, System.currentTimeMillis() - this.f2496h, this.f2491b.toString());
            }
            m19729e();
        }
    }

    /* renamed from: a */
    public final synchronized void m19737a() {
        C1150cy.m19607a("ConfigFetcher", "Starting Config fetch.");
        runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.bx.1
            @Override // com.flurry.sdk.AbstractRunnableC1204eb
            /* renamed from: a */
            public final void mo19295a() throws Exception {
                AbstractC1103bx.this.f2491b = C1120cc.f2547b;
                AbstractC1103bx.this.f2496h = System.currentTimeMillis();
                AbstractC1103bx.this.f2497i = null;
                AbstractC1103bx.this.f2494f.m19698b();
                if (!AbstractC1103bx.m19732c(AbstractC1103bx.this)) {
                    AbstractC1103bx.this.f2493e.mo19703a(AbstractC1103bx.this.f2491b, false);
                } else {
                    AbstractC1103bx.this.mo19672b();
                }
            }
        });
    }
}
