package com.kwad.components.ad.splashscreen.local;

import android.content.Context;
import com.kwad.sdk.components.DevelopMangerComponents;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.internal.api.SceneImpl;

/* loaded from: classes6.dex */
public final class d {
    public static int a(Context context, AdInfo adInfo, SceneImpl sceneImpl) {
        if (a(adInfo, sceneImpl)) {
            return 1;
        }
        return a(context, adInfo) ? 2 : 0;
    }

    private static boolean a() {
        com.kwad.sdk.components.c.a(DevelopMangerComponents.class);
        return false;
    }

    private static boolean a(Context context) {
        a b2 = b.b(context);
        return !(b2 == null || !b2.a(com.kwad.components.ad.splashscreen.a.b.d()));
    }

    private static boolean a(Context context, AdInfo adInfo) {
        if (!com.kwad.sdk.core.response.a.b.i(adInfo) || !a(context)) {
            if (com.kwad.sdk.core.response.a.b.j(adInfo) && b(context)) {
                return true;
            }
            return com.kwad.sdk.core.response.a.b.k(adInfo) && c(context);
        }
        return true;
    }

    public static boolean a(AdInfo adInfo) {
        return com.kwad.sdk.core.response.a.b.l(adInfo);
    }

    private static boolean a(AdInfo adInfo, SceneImpl sceneImpl) {
        if (!com.kwad.sdk.core.response.a.b.i(adInfo) || !a(sceneImpl)) {
            if (com.kwad.sdk.core.response.a.b.j(adInfo) && b(sceneImpl)) {
                return true;
            }
            return com.kwad.sdk.core.response.a.b.k(adInfo) && c(sceneImpl);
        }
        return true;
    }

    private static boolean a(SceneImpl sceneImpl) {
        if (a()) {
            return true;
        }
        if (sceneImpl != null && sceneImpl.splashExtraData != null) {
            return sceneImpl.splashExtraData.f3637a;
        }
        return false;
    }

    private static boolean b() {
        com.kwad.sdk.components.c.a(DevelopMangerComponents.class);
        return false;
    }

    private static boolean b(Context context) {
        a d = b.d(context);
        return !(d == null || !d.a(com.kwad.components.ad.splashscreen.a.b.e()));
    }

    public static boolean b(Context context, AdInfo adInfo, SceneImpl sceneImpl) {
        return (a(context) ^ true) && com.kwad.sdk.core.response.a.b.i(adInfo) && !a(sceneImpl);
    }

    private static boolean b(SceneImpl sceneImpl) {
        if (b()) {
            return true;
        }
        if (sceneImpl != null && sceneImpl.splashExtraData != null) {
            return sceneImpl.splashExtraData.f3638b;
        }
        return false;
    }

    private static boolean c() {
        com.kwad.sdk.components.c.a(DevelopMangerComponents.class);
        return false;
    }

    private static boolean c(Context context) {
        a e = b.e(context);
        return !(e == null || !e.a(com.kwad.components.ad.splashscreen.a.b.f()));
    }

    public static boolean c(Context context, AdInfo adInfo, SceneImpl sceneImpl) {
        return (b(context) ^ true) && com.kwad.sdk.core.response.a.b.j(adInfo) && !b(sceneImpl);
    }

    private static boolean c(SceneImpl sceneImpl) {
        if (c()) {
            return true;
        }
        if (sceneImpl != null && sceneImpl.splashExtraData != null) {
            return sceneImpl.splashExtraData.c;
        }
        return false;
    }

    public static boolean d(Context context, AdInfo adInfo, SceneImpl sceneImpl) {
        return (c(context) ^ true) && com.kwad.sdk.core.response.a.b.k(adInfo) && !c(sceneImpl);
    }
}
