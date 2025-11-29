package com.kwad.components.ad.reward.kwai;

import com.kwad.sdk.core.config.d;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.SdkConfigData;
import com.kwad.sdk.core.response.model.TemplateConfig;

/* loaded from: classes6.dex */
public final class b {
    public static TemplateConfig a() {
        SdkConfigData G = d.G();
        if (G == null) {
            return null;
        }
        return G.templateConfigMap.rewardReflowConfig;
    }

    public static boolean a(AdInfo adInfo) {
        return com.kwad.sdk.core.response.a.a.aT(adInfo) && g() != 0;
    }

    public static int b() {
        return a.f2029a.b().intValue();
    }

    public static boolean b(AdInfo adInfo) {
        return !c(adInfo) && com.kwad.sdk.core.response.a.a.ba(adInfo) && p();
    }

    public static String c() {
        return a.e.b();
    }

    public static boolean c(AdInfo adInfo) {
        return com.kwad.sdk.core.response.a.a.ba(adInfo) && a.i.b().intValue() == 1;
    }

    public static int d() {
        return a.f2030b.b().intValue();
    }

    public static boolean d(AdInfo adInfo) {
        return a(adInfo) || b(adInfo);
    }

    public static boolean e() {
        return a.d.b().booleanValue();
    }

    public static int f() {
        return a.c.b().intValue();
    }

    public static int g() {
        int intValue = a.h.b().intValue();
        if (intValue != 1) {
            return intValue != 2 ? 0 : 2;
        }
        return 1;
    }

    public static float h() {
        return a.l.b().floatValue();
    }

    public static boolean i() {
        return a.l.b().floatValue() > 0.0f && a.l.b().floatValue() < 1.0f;
    }

    public static boolean j() {
        return a.m.b().booleanValue();
    }

    public static long k() {
        return a.j.b().intValue();
    }

    public static int l() {
        return a.k.b().intValue();
    }

    public static int m() {
        return a.n.b().intValue();
    }

    public static boolean n() {
        return a.p.b().booleanValue();
    }

    public static boolean o() {
        return a.o.b().booleanValue();
    }

    private static boolean p() {
        return a.g.b().intValue() == 1;
    }
}
