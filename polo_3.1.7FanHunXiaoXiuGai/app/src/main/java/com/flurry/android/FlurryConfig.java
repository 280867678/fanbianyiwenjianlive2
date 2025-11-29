package com.flurry.android;

import android.os.Handler;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.Pair;
import com.flurry.sdk.AbstractRunnableC1204eb;
import com.flurry.sdk.C0941a;
import com.flurry.sdk.C1102bw;
import com.flurry.sdk.C1107by;
import com.flurry.sdk.C1109bz;
import com.flurry.sdk.C1125cg;
import com.flurry.sdk.C1150cy;
import java.util.Map;

/* loaded from: classes.dex */
public final class FlurryConfig {

    /* renamed from: a */
    public static FlurryConfig f2031a;

    /* renamed from: b */
    public C1109bz f2032b = C1109bz.m19724a();

    public static synchronized FlurryConfig getInstance() {
        FlurryConfig flurryConfig;
        synchronized (FlurryConfig.class) {
            if (f2031a == null) {
                if (!C0941a.m19897i()) {
                    C1150cy.m19601b("FlurryConfig", "Flurry SDK must be initialized before starting config");
                }
                f2031a = new FlurryConfig();
            }
            flurryConfig = f2031a;
        }
        return flurryConfig;
    }

    public final boolean activateConfig() {
        if (C0941a.m19897i()) {
            return this.f2032b.m19718a((C1125cg) null);
        }
        C1150cy.m19601b("FlurryConfig", "Flurry SDK must be initialized before activating config");
        return false;
    }

    public final void fetchConfig() {
        if (!C0941a.m19897i()) {
            C1150cy.m19601b("FlurryConfig", "Flurry SDK must be initialized before fetching config");
        } else {
            this.f2032b.m19711d();
        }
    }

    public final boolean getBoolean(@NonNull String str, boolean z) {
        C1102bw c = this.f2032b.m19713c();
        C1107by a = c.f2489b.m19665a(str, C1125cg.f2563a);
        if (a == null) {
            a = c.f2488a.m19685a(str);
        }
        return a != null ? Boolean.parseBoolean(a.m19727a()) : z;
    }

    public final double getDouble(@NonNull String str, double d) {
        return this.f2032b.m19713c().m19742a(str, d, C1125cg.f2563a);
    }

    public final float getFloat(@NonNull String str, float f) {
        return this.f2032b.m19713c().m19741a(str, f, C1125cg.f2563a);
    }

    public final int getInt(@NonNull String str, int i) {
        return this.f2032b.m19713c().m19740a(str, i, C1125cg.f2563a);
    }

    public final long getLong(@NonNull String str, long j) {
        return this.f2032b.m19713c().m19739a(str, j, C1125cg.f2563a);
    }

    public final String getString(@NonNull String str, @Nullable String str2) {
        return this.f2032b.m19713c().m19738a(str, str2, C1125cg.f2563a);
    }

    public final void registerListener(@NonNull FlurryConfigListener flurryConfigListener) {
        this.f2032b.m19722a(flurryConfigListener, C1125cg.f2563a, null);
    }

    public final void resetState() {
        final C1109bz bzVar = this.f2032b;
        bzVar.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.bz.5
            @Override // com.flurry.sdk.AbstractRunnableC1204eb
            /* renamed from: a */
            public final void mo19295a() throws Exception {
                C1138cr.m19625c(C1038b.m19815a());
                if (bzVar.f2515f != null) {
                    bzVar.f2515f.m19667a();
                }
                bzVar.f2512a.m19697c();
                bzVar.f2521m = false;
                bzVar.f2523o = EnumC1116a.None;
                bzVar.f2522n = false;
                for (C1125cg cgVar : C1125cg.m19677b()) {
                    Map map = bzVar.f2519j;
                    Boolean bool = Boolean.FALSE;
                    map.put(cgVar, new Pair(bool, bool));
                }
            }
        });
    }

    public final String toString() {
        return this.f2032b.toString();
    }

    public final void unregisterListener(@NonNull FlurryConfigListener flurryConfigListener) {
        this.f2032b.m19723a(flurryConfigListener);
    }

    public final void registerListener(@NonNull FlurryConfigListener flurryConfigListener, @NonNull Handler handler) {
        this.f2032b.m19722a(flurryConfigListener, C1125cg.f2563a, handler);
    }
}
