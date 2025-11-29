package com.flurry.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes.dex */
public final class ca {

    /* renamed from: a  reason: collision with root package name */
    public SharedPreferences f1762a;

    /* renamed from: b  reason: collision with root package name */
    public int f1763b;

    /* renamed from: c  reason: collision with root package name */
    public long f1764c;

    /* renamed from: d  reason: collision with root package name */
    public Timer f1765d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f1766e = new Object();

    public ca() {
        this.f1763b = 0;
        long j = 604800000;
        this.f1764c = 604800000L;
        Context a2 = b.a();
        if (a2 != null) {
            this.f1762a = a2.getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0);
            bl.a();
            this.f1763b = bl.b(a2);
            SharedPreferences sharedPreferences = this.f1762a;
            this.f1764c = sharedPreferences != null ? sharedPreferences.getLong("refreshFetch", 604800000L) : j;
        }
    }

    private void e() {
        SharedPreferences sharedPreferences = this.f1762a;
        if (sharedPreferences != null) {
            sharedPreferences.edit().remove("appVersion").apply();
        }
    }

    private void f() {
        SharedPreferences sharedPreferences = this.f1762a;
        if (sharedPreferences != null) {
            sharedPreferences.edit().remove("lastFetch").apply();
        }
    }

    private void g() {
        SharedPreferences sharedPreferences = this.f1762a;
        if (sharedPreferences != null) {
            sharedPreferences.edit().remove("lastETag").apply();
        }
    }

    private void h() {
        SharedPreferences sharedPreferences = this.f1762a;
        if (sharedPreferences != null) {
            sharedPreferences.edit().remove("lastKeyId").apply();
        }
    }

    private void i() {
        SharedPreferences sharedPreferences = this.f1762a;
        if (sharedPreferences != null) {
            sharedPreferences.edit().remove("lastRSA").apply();
        }
    }

    private void j() {
        SharedPreferences sharedPreferences = this.f1762a;
        if (sharedPreferences != null) {
            sharedPreferences.edit().remove("com.flurry.sdk.variant_ids").apply();
        }
    }

    public final int a() {
        SharedPreferences sharedPreferences = this.f1762a;
        if (sharedPreferences != null) {
            return sharedPreferences.getInt("appVersion", 0);
        }
        return 0;
    }

    public final void b() {
        synchronized (this.f1766e) {
            if (this.f1765d != null) {
                cy.a(3, "ConfigMeta", "Clear retry.");
                this.f1765d.cancel();
                this.f1765d.purge();
                this.f1765d = null;
            }
        }
    }

    public final void c() {
        cy.a("ConfigMeta", "Clear all ConfigMeta data.");
        b();
        e();
        f();
        g();
        h();
        i();
        j();
    }

    public final String d() {
        SharedPreferences sharedPreferences = this.f1762a;
        if (sharedPreferences != null) {
            return sharedPreferences.getString("lastKeyId", null);
        }
        return null;
    }

    public final synchronized void a(TimerTask timerTask, long j) {
        synchronized (this.f1766e) {
            cy.a("ConfigMeta", "Record retry after " + j + " msecs.");
            this.f1765d = new Timer("retry-scheduler");
            this.f1765d.schedule(timerTask, j);
        }
    }

    public final void a(long j) {
        SharedPreferences sharedPreferences = this.f1762a;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putLong("lastFetch", j).apply();
        }
    }
}
