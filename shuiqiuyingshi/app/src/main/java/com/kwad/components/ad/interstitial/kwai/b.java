package com.kwad.components.ad.interstitial.kwai;

import com.kwad.sdk.core.response.model.AdInfo;

/* loaded from: classes6.dex */
public final class b {
    public static int a(AdInfo adInfo) {
        int intValue = a.e.b().intValue();
        if (com.kwad.sdk.core.response.a.a.W(adInfo)) {
            return Math.min(intValue, com.kwad.sdk.core.response.a.a.c(adInfo));
        }
        if (intValue <= 60) {
            return intValue;
        }
        return 60;
    }

    public static boolean a() {
        return a.g.b().booleanValue();
    }

    public static boolean b() {
        return a.f1781a.b().intValue() == 1;
    }

    public static boolean b(AdInfo adInfo) {
        return com.kwad.sdk.core.response.a.a.ba(adInfo) && a.h.b().intValue() == 1;
    }

    public static int c() {
        return a.f1782b.b().intValue();
    }

    public static boolean d() {
        return a.c.b().intValue() == 1;
    }

    public static boolean e() {
        return a.d.b().intValue() == 1;
    }

    public static int f() {
        return a.i.b().intValue();
    }

    public static boolean g() {
        return a.f.b().intValue() == 1;
    }
}
