package com.flurry.android;

import android.os.Handler;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.Pair;
import com.flurry.sdk.a;
import com.flurry.sdk.bw;
import com.flurry.sdk.by;
import com.flurry.sdk.bz;
import com.flurry.sdk.cg;
import com.flurry.sdk.cy;
import com.flurry.sdk.eb;
import java.util.Map;

/* loaded from: classes.dex */
public final class FlurryConfig {

    /* renamed from: a  reason: collision with root package name */
    public static FlurryConfig f1275a;

    /* renamed from: b  reason: collision with root package name */
    public bz f1276b = bz.a();

    public static synchronized FlurryConfig getInstance() {
        FlurryConfig flurryConfig;
        synchronized (FlurryConfig.class) {
            if (f1275a == null) {
                if (!a.i()) {
                    cy.b("FlurryConfig", "Flurry SDK must be initialized before starting config");
                }
                f1275a = new FlurryConfig();
            }
            flurryConfig = f1275a;
        }
        return flurryConfig;
    }

    public final boolean activateConfig() {
        if (a.i()) {
            return this.f1276b.a((cg) null);
        }
        cy.b("FlurryConfig", "Flurry SDK must be initialized before activating config");
        return false;
    }

    public final void fetchConfig() {
        if (!a.i()) {
            cy.b("FlurryConfig", "Flurry SDK must be initialized before fetching config");
        } else {
            this.f1276b.d();
        }
    }

    public final boolean getBoolean(@NonNull String str, boolean z) {
        bw c2 = this.f1276b.c();
        by a2 = c2.f1717b.a(str, cg.f1784a);
        if (a2 == null) {
            a2 = c2.f1716a.a(str);
        }
        return a2 != null ? Boolean.parseBoolean(a2.a()) : z;
    }

    public final double getDouble(@NonNull String str, double d2) {
        return this.f1276b.c().a(str, d2, cg.f1784a);
    }

    public final float getFloat(@NonNull String str, float f2) {
        return this.f1276b.c().a(str, f2, cg.f1784a);
    }

    public final int getInt(@NonNull String str, int i2) {
        return this.f1276b.c().a(str, i2, cg.f1784a);
    }

    public final long getLong(@NonNull String str, long j) {
        return this.f1276b.c().a(str, j, cg.f1784a);
    }

    public final String getString(@NonNull String str, @Nullable String str2) {
        return this.f1276b.c().a(str, str2, cg.f1784a);
    }

    public final void registerListener(@NonNull FlurryConfigListener flurryConfigListener) {
        this.f1276b.a(flurryConfigListener, cg.f1784a, null);
    }

    public final void resetState() {
        final bz bzVar = this.f1276b;
        bzVar.runAsync(new eb() { // from class: com.flurry.sdk.bz.5
            @Override // com.flurry.sdk.eb
            public final void a() throws Exception {
                cr.c(b.a());
                if (bzVar.f1741f != null) {
                    bzVar.f1741f.a();
                }
                bzVar.f1738a.c();
                bzVar.m = false;
                bzVar.o = a.None;
                bzVar.n = false;
                for (cg cgVar : cg.b()) {
                    Map map = bzVar.j;
                    Boolean bool = Boolean.FALSE;
                    map.put(cgVar, new Pair(bool, bool));
                }
            }
        });
    }

    public final String toString() {
        return this.f1276b.toString();
    }

    public final void unregisterListener(@NonNull FlurryConfigListener flurryConfigListener) {
        this.f1276b.a(flurryConfigListener);
    }

    public final void registerListener(@NonNull FlurryConfigListener flurryConfigListener, @NonNull Handler handler) {
        this.f1276b.a(flurryConfigListener, cg.f1784a, handler);
    }
}
