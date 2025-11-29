package com.kwad.components.ad.b;

import android.text.TextUtils;
import com.kwad.components.core.video.f;
import com.kwad.sdk.KsAdSDKImpl;
import com.kwad.sdk.core.config.d;
import com.kwad.sdk.core.diskcache.a.c;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.videocache.b.a;
import com.kwad.sdk.utils.o;
import java.io.File;

/* loaded from: classes6.dex */
public final class a {
    public static boolean a(AdTemplate adTemplate) {
        if (adTemplate == null) {
            return false;
        }
        return d.J() <= 0 ? f.a(adTemplate) : com.kwad.sdk.core.videocache.b.a.a(KsAdSDKImpl.get().getContext()).b(com.kwad.sdk.core.response.a.a.b(com.kwad.sdk.core.response.a.d.i(adTemplate)));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(AdTemplate adTemplate, boolean z) {
        AdInfo i = com.kwad.sdk.core.response.a.d.i(adTemplate);
        boolean z2 = true;
        if (!z || !com.kwad.sdk.core.response.a.a.aB(i)) {
            String b2 = com.kwad.sdk.core.response.a.a.b(i);
            if (TextUtils.isEmpty(b2)) {
                return false;
            }
            int J = d.J();
            String str = "";
            long j = 0;
            if (J < 0) {
                File b3 = com.kwad.sdk.core.diskcache.a.a.a().b(b2);
                if (!o.a(b3)) {
                    c.a aVar = new c.a();
                    boolean a2 = com.kwad.sdk.core.diskcache.a.a.a().a(b2, aVar);
                    str = aVar.f3215a;
                    z2 = a2;
                }
                if (b3 != null) {
                    j = b3.length();
                }
                adTemplate.mDownloadType = 2;
            } else if (J > 0) {
                a.C0319a c0319a = new a.C0319a();
                int i2 = J * 1024;
                boolean a3 = com.kwad.sdk.core.videocache.b.a.a(KsAdSDKImpl.get().getContext()).a(b2, i2);
                str = c0319a.f3468a;
                adTemplate.mDownloadType = 3;
                adTemplate.mDownloadSize = i2;
                z2 = a3;
                if (!z2) {
                    com.kwad.components.ad.reward.monitor.a.a(z, adTemplate, str);
                }
                return z2;
            } else {
                adTemplate.mDownloadType = 1;
            }
            adTemplate.mDownloadSize = j;
            if (!z2) {
            }
            return z2;
        }
        return true;
    }
}
