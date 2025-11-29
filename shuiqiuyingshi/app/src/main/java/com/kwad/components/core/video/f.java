package com.kwad.components.core.video;

import android.text.TextUtils;
import com.kwad.sdk.KsAdSDKImpl;
import com.kwad.sdk.core.diskcache.a.c;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.z;
import java.io.File;

/* loaded from: classes6.dex */
public final class f {
    public static boolean a(AdTemplate adTemplate) {
        File b2 = com.kwad.sdk.core.diskcache.a.a.a().b(com.kwad.sdk.core.response.a.a.b(com.kwad.sdk.core.response.a.d.i(adTemplate)));
        return b2 != null && b2.exists();
    }

    public static boolean a(AdTemplate adTemplate, int i) {
        boolean a2;
        String b2 = com.kwad.sdk.core.response.a.a.b(com.kwad.sdk.core.response.a.d.i(adTemplate));
        if (TextUtils.isEmpty(b2)) {
            return false;
        }
        c.a aVar = new c.a();
        if (i < 0) {
            if (a(adTemplate)) {
                return true;
            }
            a2 = com.kwad.sdk.core.diskcache.a.a.a().a(b2, aVar);
        } else if (i <= 0) {
            return true;
        } else {
            a2 = com.kwad.sdk.core.videocache.b.a.a(KsAdSDKImpl.get().getContext()).a(b2, i * 1024);
        }
        com.kwad.components.core.i.a a3 = com.kwad.components.core.i.a.a();
        if (a2) {
            a3.a(adTemplate, 1);
        } else {
            a3.a(adTemplate, 1, aVar.f3215a);
        }
        return a2;
    }

    public static boolean a(String str, String str2, c.a aVar) {
        String a2 = z.a(str2);
        long currentTimeMillis = System.currentTimeMillis();
        com.kwad.sdk.core.d.b.c("VideoCacheHelper", "start cache video key:" + a2 + "--url:" + str);
        boolean a3 = com.kwad.sdk.core.diskcache.a.a.a().a(str, str2, aVar);
        long currentTimeMillis2 = System.currentTimeMillis();
        com.kwad.sdk.core.d.b.c("VideoCacheHelper", "finish cache video key:" + a2 + "--cache time:" + (currentTimeMillis2 - currentTimeMillis) + "--success:" + a3);
        return a3;
    }
}
