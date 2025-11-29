package com.flurry.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Timer;
import java.util.TimerTask;

/* renamed from: com.flurry.sdk.ca */
/* loaded from: classes.dex */
public final class C1118ca {

    /* renamed from: a */
    public SharedPreferences f2541a;

    /* renamed from: b */
    public int f2542b;

    /* renamed from: c */
    public long f2543c;

    /* renamed from: d */
    public Timer f2544d;

    /* renamed from: e */
    public final Object f2545e = new Object();

    public C1118ca() {
        this.f2542b = 0;
        long j = 604800000;
        this.f2543c = 604800000L;
        Context a = C1038b.m19815a();
        if (a != null) {
            this.f2541a = a.getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0);
            C1066bl.m19789a();
            this.f2542b = C1066bl.m19786b(a);
            SharedPreferences sharedPreferences = this.f2541a;
            this.f2543c = sharedPreferences != null ? sharedPreferences.getLong("refreshFetch", 604800000L) : j;
        }
    }

    /* renamed from: e */
    private void m19695e() {
        SharedPreferences sharedPreferences = this.f2541a;
        if (sharedPreferences != null) {
            sharedPreferences.edit().remove("appVersion").apply();
        }
    }

    /* renamed from: f */
    private void m19694f() {
        SharedPreferences sharedPreferences = this.f2541a;
        if (sharedPreferences != null) {
            sharedPreferences.edit().remove("lastFetch").apply();
        }
    }

    /* renamed from: g */
    private void m19693g() {
        SharedPreferences sharedPreferences = this.f2541a;
        if (sharedPreferences != null) {
            sharedPreferences.edit().remove("lastETag").apply();
        }
    }

    /* renamed from: h */
    private void m19692h() {
        SharedPreferences sharedPreferences = this.f2541a;
        if (sharedPreferences != null) {
            sharedPreferences.edit().remove("lastKeyId").apply();
        }
    }

    /* renamed from: i */
    private void m19691i() {
        SharedPreferences sharedPreferences = this.f2541a;
        if (sharedPreferences != null) {
            sharedPreferences.edit().remove("lastRSA").apply();
        }
    }

    /* renamed from: j */
    private void m19690j() {
        SharedPreferences sharedPreferences = this.f2541a;
        if (sharedPreferences != null) {
            sharedPreferences.edit().remove("com.flurry.sdk.variant_ids").apply();
        }
    }

    /* renamed from: a */
    public final int m19701a() {
        SharedPreferences sharedPreferences = this.f2541a;
        if (sharedPreferences != null) {
            return sharedPreferences.getInt("appVersion", 0);
        }
        return 0;
    }

    /* renamed from: b */
    public final void m19698b() {
        synchronized (this.f2545e) {
            if (this.f2544d != null) {
                C1150cy.m19609a(3, "ConfigMeta", "Clear retry.");
                this.f2544d.cancel();
                this.f2544d.purge();
                this.f2544d = null;
            }
        }
    }

    /* renamed from: c */
    public final void m19697c() {
        C1150cy.m19607a("ConfigMeta", "Clear all ConfigMeta data.");
        m19698b();
        m19695e();
        m19694f();
        m19693g();
        m19692h();
        m19691i();
        m19690j();
    }

    /* renamed from: d */
    public final String m19696d() {
        SharedPreferences sharedPreferences = this.f2541a;
        if (sharedPreferences != null) {
            return sharedPreferences.getString("lastKeyId", null);
        }
        return null;
    }

    /* renamed from: a */
    public final synchronized void m19699a(TimerTask timerTask, long j) {
        synchronized (this.f2545e) {
            C1150cy.m19607a("ConfigMeta", "Record retry after " + j + " msecs.");
            this.f2544d = new Timer("retry-scheduler");
            this.f2544d.schedule(timerTask, j);
        }
    }

    /* renamed from: a */
    public final void m19700a(long j) {
        SharedPreferences sharedPreferences = this.f2541a;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putLong("lastFetch", j).apply();
        }
    }
}
