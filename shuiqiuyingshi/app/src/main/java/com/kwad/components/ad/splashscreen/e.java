package com.kwad.components.ad.splashscreen;

import android.text.TextUtils;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public static int f2430a;

    /* renamed from: b  reason: collision with root package name */
    private String f2431b;
    private String c;
    private int d = 2;

    public static e a(AdTemplate adTemplate, AdInfo adInfo, com.kwad.components.core.c.a.b bVar, int i) {
        String str;
        e eVar = new e();
        f2430a = i;
        if (adInfo != null && bVar != null) {
            if (i == 1) {
                eVar.b(com.kwad.sdk.core.response.a.b.c(adInfo));
            } else if (i != 4) {
                if (com.kwad.sdk.core.response.a.a.I(adInfo)) {
                    int a2 = bVar.a();
                    str = "或点击" + a(adTemplate, adInfo, a2);
                } else {
                    String i2 = com.kwad.components.ad.splashscreen.a.b.i();
                    if (TextUtils.isEmpty(i2)) {
                        i2 = "点击跳转详情页或第三方应用";
                    }
                    str = "或" + i2;
                }
                eVar.a(str);
            }
            str = a(adInfo, bVar);
            eVar.a(str);
        }
        eVar.a(com.kwad.sdk.core.response.a.b.h(adInfo));
        return eVar;
    }

    public static String a(AdInfo adInfo, int i) {
        AdMatrixInfo.DownloadTexts c = c(adInfo, f2430a);
        return i != 8 ? i != 12 ? c.adActionDescription : c.openAppLabel : c.installAppLabel;
    }

    private static String a(AdInfo adInfo, com.kwad.components.core.c.a.b bVar) {
        if (!com.kwad.sdk.core.response.a.a.I(adInfo)) {
            String d = d(adInfo, f2430a);
            return TextUtils.isEmpty(d) ? "点击跳转详情页或第三方应用" : d;
        }
        int a2 = bVar.a();
        AdMatrixInfo.DownloadTexts c = c(adInfo, f2430a);
        return a2 != 8 ? a2 != 12 ? c.adActionDescription : c.openAppLabel : c.installAppLabel;
    }

    public static String a(AdTemplate adTemplate, AdInfo adInfo, int i) {
        return i != 8 ? i != 12 ? com.kwad.sdk.core.response.a.a.H(adInfo) : com.kwad.sdk.core.response.a.a.n(adInfo) : com.kwad.sdk.core.response.a.a.a(adTemplate);
    }

    private void a(int i) {
        this.d = i;
    }

    private void a(String str) {
        this.c = str;
    }

    public static String b(AdInfo adInfo, int i) {
        AdMatrixInfo.DownloadTexts b2 = com.kwad.sdk.core.response.a.b.b(adInfo) != null ? com.kwad.sdk.core.response.a.b.b(adInfo) : new AdMatrixInfo.DownloadTexts();
        return i != 8 ? i != 12 ? b2.adActionDescription : b2.openAppLabel : b2.installAppLabel;
    }

    private void b(String str) {
        this.f2431b = str;
    }

    private static AdMatrixInfo.DownloadTexts c(AdInfo adInfo, int i) {
        if (i == 1) {
            return com.kwad.sdk.core.response.a.b.a(adInfo) != null ? com.kwad.sdk.core.response.a.b.a(adInfo) : new AdMatrixInfo.DownloadTexts();
        }
        if (i == 4 && com.kwad.sdk.core.response.a.b.e(adInfo) != null) {
            return com.kwad.sdk.core.response.a.b.e(adInfo);
        }
        return new AdMatrixInfo.DownloadTexts();
    }

    private static String d(AdInfo adInfo, int i) {
        return i == 1 ? com.kwad.sdk.core.response.a.b.d(adInfo) != null ? com.kwad.sdk.core.response.a.b.d(adInfo) : "" : (i != 4 || com.kwad.sdk.core.response.a.b.f(adInfo) == null) ? "" : com.kwad.sdk.core.response.a.b.f(adInfo);
    }

    public final String a() {
        return this.c;
    }

    public final String b() {
        return this.f2431b;
    }

    public final int c() {
        return this.d;
    }
}
