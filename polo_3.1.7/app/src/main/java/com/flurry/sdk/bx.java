package com.flurry.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import com.flurry.android.FlurryAgent;
import com.flurry.sdk.cc;
import com.flurry.sdk.ch;
import com.flurry.sdk.ex;
import java.util.List;
import java.util.TimerTask;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class bx extends f {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f1718a = false;

    /* renamed from: b  reason: collision with root package name */
    public cc f1719b;

    /* renamed from: d  reason: collision with root package name */
    public cp f1720d;

    /* renamed from: e  reason: collision with root package name */
    public a f1721e;

    /* renamed from: f  reason: collision with root package name */
    public ca f1722f;

    /* renamed from: g  reason: collision with root package name */
    public ck f1723g;

    /* renamed from: h  reason: collision with root package name */
    public long f1724h;

    /* renamed from: i  reason: collision with root package name */
    public ch f1725i;

    /* loaded from: classes.dex */
    public interface a {
        void a(cc ccVar, boolean z);
    }

    public bx(cp cpVar, a aVar, ca caVar, ck ckVar) {
        super("ConfigFetcher", ex.a(ex.a.CONFIG));
        this.f1720d = cpVar;
        this.f1721e = aVar;
        this.f1722f = caVar;
        this.f1723g = ckVar;
    }

    public static /* synthetic */ boolean c(bx bxVar) {
        if (!cr.a(b.a())) {
            return true;
        }
        cy.a("ConfigFetcher", "Compare version: current=" + bxVar.f1722f.f1763b + ", recorded=" + bxVar.f1722f.a());
        int a2 = bxVar.f1722f.a();
        ca caVar = bxVar.f1722f;
        if (a2 < caVar.f1763b) {
            return true;
        }
        long j = caVar.f1764c;
        long j2 = 0;
        if (j != 0) {
            SharedPreferences sharedPreferences = caVar.f1762a;
            if (sharedPreferences != null) {
                j2 = sharedPreferences.getLong("lastFetch", 0L);
            }
            if (System.currentTimeMillis() - j2 > j) {
                return true;
            }
        } else if (!f1718a) {
            return true;
        }
        cy.a("ConfigFetcher", "It does not meet any criterias for data fetch.");
        return false;
    }

    public abstract void b();

    public abstract String c();

    private void e() {
        cy.a("ConfigFetcher", "Retry fetching Config data.");
        ch chVar = this.f1725i;
        if (chVar == null) {
            this.f1725i = new ch(ch.a.values()[0]);
        } else {
            this.f1725i = new ch(chVar.f1789a.a());
        }
        if (this.f1725i.f1789a == ch.a.ABANDON) {
            this.f1721e.a(this.f1719b, false);
            return;
        }
        this.f1721e.a(this.f1719b, true);
        this.f1722f.a(new TimerTask() { // from class: com.flurry.sdk.bx.2
            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                bx.this.d();
            }
        }, this.f1725i.a() * 1000);
    }

    public final synchronized void d() {
        String str;
        JSONObject jSONObject;
        String d2;
        String c2;
        String optString;
        String optString2;
        JSONObject a2;
        cy.a("ConfigFetcher", "Fetching Config data.");
        this.f1720d.run();
        this.f1719b = this.f1720d.h();
        if (this.f1719b == cc.f1767a) {
            cy.a("ConfigFetcher", "Processing Config fetched data.");
            try {
                str = this.f1720d.f1817h;
                cy.a("ConfigFetcher", "JSON body: ".concat(String.valueOf(str)));
                jSONObject = new JSONObject(str);
                d2 = this.f1720d.d();
                c2 = c();
                optString = jSONObject.optString("requestGuid");
                optString2 = jSONObject.optString("apiKey");
            } catch (JSONException e2) {
                cy.a("ConfigFetcher", "Json parse error", e2);
                this.f1719b = new cc(cc.a.NOT_VALID_JSON, e2.toString());
            } catch (Exception e3) {
                cy.a("ConfigFetcher", "Fetch result error", e3);
                this.f1719b = new cc(cc.a.OTHER, e3.toString());
            }
            if (d2.equals(optString) && c2.equals(optString2)) {
                List<cj> a3 = cb.a(jSONObject);
                long optLong = jSONObject.optLong("refreshInSeconds");
                this.f1723g.f1807d = optLong;
                if (!cr.a(this.f1722f.d()) || !this.f1720d.c() || this.f1723g.b(a3)) {
                    this.f1723g.a(a3, this.f1720d.c());
                    this.f1719b = cc.f1767a;
                    ck ckVar = this.f1723g;
                    Context a4 = b.a();
                    if (!this.f1720d.c()) {
                        str = null;
                    }
                    if (str == null && (a2 = ckVar.a(ckVar.f1804a, ckVar.f1806c, false)) != null) {
                        str = a2.toString();
                    }
                    if (str != null) {
                        cr.a(a4, str);
                    }
                    ca caVar = this.f1722f;
                    String g2 = this.f1720d.g();
                    if (caVar.f1762a != null) {
                        caVar.f1762a.edit().putString("lastETag", g2).apply();
                    }
                    ca caVar2 = this.f1722f;
                    String e4 = this.f1720d.e();
                    if (caVar2.f1762a != null) {
                        caVar2.f1762a.edit().putString("lastKeyId", e4).apply();
                    }
                    ca caVar3 = this.f1722f;
                    String f2 = this.f1720d.f();
                    if (caVar3.f1762a != null) {
                        caVar3.f1762a.edit().putString("lastRSA", f2).apply();
                    }
                } else {
                    this.f1719b = cc.f1768b;
                }
                f1718a = true;
                gi.a(this.f1723g.b());
                ca caVar4 = this.f1722f;
                String c3 = this.f1723g.c();
                if (caVar4.f1762a != null) {
                    cy.a("ConfigMeta", "Save serialized variant IDs: ".concat(String.valueOf(c3)));
                    caVar4.f1762a.edit().putString("com.flurry.sdk.variant_ids", c3).apply();
                }
                ca caVar5 = this.f1722f;
                if (caVar5.f1762a != null) {
                    caVar5.f1762a.edit().putInt("appVersion", caVar5.f1763b).apply();
                }
                this.f1722f.a(System.currentTimeMillis());
                ca caVar6 = this.f1722f;
                long j = optLong * 1000;
                if (j == 0) {
                    caVar6.f1764c = 0L;
                } else if (j > 604800000) {
                    caVar6.f1764c = 604800000L;
                } else if (j < 60000) {
                    caVar6.f1764c = 60000L;
                } else {
                    caVar6.f1764c = j;
                }
                if (caVar6.f1762a != null) {
                    caVar6.f1762a.edit().putLong("refreshFetch", caVar6.f1764c).apply();
                }
                if (bz.b() != null) {
                    bz.b();
                    cl.a(this.f1723g);
                }
                this.f1722f.b();
                if (bz.b() != null) {
                    bz.b();
                    cl.a(this.f1719b.f1770d.f1779h, System.currentTimeMillis() - this.f1724h, this.f1719b.toString());
                }
                this.f1721e.a(this.f1719b, false);
                return;
            }
            cc.a aVar = cc.a.AUTHENTICATE;
            this.f1719b = new cc(aVar, "Guid: " + d2 + ", payload: " + optString + " APIKey: " + c2 + ", payload: " + optString2);
            StringBuilder sb = new StringBuilder("Authentication error: ");
            sb.append(this.f1719b);
            cy.b("ConfigFetcher", sb.toString());
            e();
        } else if (this.f1719b == cc.f1768b) {
            this.f1722f.a(System.currentTimeMillis());
            this.f1722f.b();
            this.f1721e.a(this.f1719b, false);
        } else {
            cy.a(5, "ConfigFetcher", "fetch error:" + this.f1719b.toString());
            if (this.f1725i == null && this.f1719b.f1770d == cc.a.UNKNOWN_CERTIFICATE) {
                FlurryAgent.onError("FlurryUnknownCertificate", this.f1719b.f1769c, "ConfigFetcher");
            }
            if (bz.b() != null) {
                bz.b();
                cl.a(this.f1719b.f1770d.f1779h, System.currentTimeMillis() - this.f1724h, this.f1719b.toString());
            }
            e();
        }
    }

    public final synchronized void a() {
        cy.a("ConfigFetcher", "Starting Config fetch.");
        runAsync(new eb() { // from class: com.flurry.sdk.bx.1
            @Override // com.flurry.sdk.eb
            public final void a() throws Exception {
                bx.this.f1719b = cc.f1768b;
                bx.this.f1724h = System.currentTimeMillis();
                bx.this.f1725i = null;
                bx.this.f1722f.b();
                if (!bx.c(bx.this)) {
                    bx.this.f1721e.a(bx.this.f1719b, false);
                } else {
                    bx.this.b();
                }
            }
        });
    }
}
