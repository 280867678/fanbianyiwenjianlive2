package com.kwad.components.ad.splashscreen.a;

import com.kwad.sdk.core.config.d;
import com.kwad.sdk.core.response.model.SdkConfigData;
import com.kwad.sdk.core.response.model.TemplateConfig;

/* loaded from: classes6.dex */
public final class b {
    public static TemplateConfig a() {
        SdkConfigData G = d.G();
        if (G == null) {
            return null;
        }
        return G.splashConfig;
    }

    public static int b() {
        int intValue = a.f2330a.b().intValue();
        if (intValue > 0) {
            return intValue;
        }
        return 5000;
    }

    public static String c() {
        return a.e.b();
    }

    public static int d() {
        return a.f.b().intValue();
    }

    public static int e() {
        return a.g.b().intValue();
    }

    public static int f() {
        return a.h.b().intValue();
    }

    public static int g() {
        return a.f2331b.b().intValue();
    }

    public static String h() {
        return a.c.b();
    }

    public static String i() {
        return a.d.b();
    }

    public static boolean j() {
        return a.i.b().booleanValue();
    }
}
