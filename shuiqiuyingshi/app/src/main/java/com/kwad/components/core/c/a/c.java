package com.kwad.components.core.c.a;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.kwad.components.core.c.a.a;
import com.kwad.sdk.KsAdSDKImpl;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.utils.af;
import com.kwad.sdk.utils.az;

/* loaded from: classes6.dex */
public final class c extends com.kwad.sdk.core.download.kwai.b {

    /* renamed from: a */
    private static boolean f2534a;

    public static int a(a.C0278a c0278a, int i) {
        Context a2 = c0278a.a();
        AdTemplate b2 = c0278a.b();
        if (b2 == null || a2 == null) {
            return 0;
        }
        int a3 = a(a2, com.kwad.sdk.core.response.a.a.bc(com.kwad.sdk.core.response.a.d.i(b2)));
        if (a3 == 1) {
            com.kwad.sdk.core.report.a.a(b2, 1, c0278a.j());
            a(b2, 1);
        } else if (a3 == -1) {
            com.kwad.sdk.core.report.a.d(b2, 1);
        }
        return a3;
    }

    public static String a(Context context, AdInfo adInfo, SceneImpl sceneImpl) {
        String str = "";
        if (sceneImpl != null) {
            int i = 0;
            if (!af.a(context, "com.smile.gifmaker") && af.a(context, "com.kuaishou.nebula")) {
                i = 3;
            }
            String backUrl = sceneImpl.getBackUrl();
            String bc = com.kwad.sdk.core.response.a.a.bc(adInfo);
            if (!TextUtils.isEmpty(backUrl)) {
                str = backUrl;
            }
            return a(bc, i, str);
        }
        return str;
    }

    private static String a(String str, int i, String str2) {
        return TextUtils.isEmpty(str2) ? str : (i == 0 || i == 3) ? a(str, str2) : str;
    }

    private static String a(String str, String str2) {
        Uri.Builder buildUpon = Uri.parse(str).buildUpon();
        Uri.Builder appendQueryParameter = buildUpon.appendQueryParameter("returnBack", "liveunion_" + KsAdSDKImpl.get().getAppId());
        if (TextUtils.isEmpty(str2)) {
            str2 = "0";
        }
        return appendQueryParameter.appendQueryParameter("back_url", str2).toString();
    }

    private static void a(final AdTemplate adTemplate, final int i) {
        if (a()) {
            return;
        }
        b(true);
        int A = com.kwad.sdk.core.config.d.A();
        com.kwad.sdk.core.config.d.B();
        int abs = Math.abs(A);
        if (abs > 0) {
            az.a(new Runnable() { // from class: com.kwad.components.core.c.a.c.1
                @Override // java.lang.Runnable
                public final void run() {
                    c.b(false);
                    com.kwad.sdk.core.lifecycle.a.c();
                    if (!com.kwad.sdk.core.lifecycle.a.d()) {
                        com.kwad.sdk.core.report.a.e(adTemplate, i);
                    }
                }
            }, null, abs * 1000);
        } else {
            b(false);
        }
    }

    private static boolean a() {
        return f2534a;
    }

    public static void b(boolean z) {
        f2534a = z;
    }
}
