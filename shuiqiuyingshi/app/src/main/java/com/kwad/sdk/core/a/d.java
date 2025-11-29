package com.kwad.sdk.core.a;

import com.kwad.sdk.components.DevelopMangerComponents;
import java.util.Map;

/* loaded from: classes6.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private static h f3163a;

    private static h a() {
        h fVar;
        h hVar = f3163a;
        if (hVar != null) {
            return hVar;
        }
        com.kwad.sdk.components.c.a(DevelopMangerComponents.class);
        com.kwad.sdk.components.f fVar2 = (com.kwad.sdk.components.f) com.kwad.sdk.components.c.a(com.kwad.sdk.components.f.class);
        if (fVar2 != null) {
            fVar2.b();
            fVar = fVar2.b();
        } else {
            fVar = new f();
        }
        f3163a = fVar;
        return f3163a;
    }

    public static String a(String str) {
        return a().a(str);
    }

    public static void a(String str, Map<String, String> map, String str2) {
        a().a(str, map, str2);
    }

    public static void a(Map<String, String> map) {
        a().a(map);
    }

    public static String b(String str) {
        com.kwad.sdk.components.c.a(DevelopMangerComponents.class);
        return a().b(str);
    }
}
