package com.kwad.sdk.core.a;

import android.content.Context;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.ar;
import com.kwad.sdk.utils.n;
import java.util.Map;

/* loaded from: classes6.dex */
public final class a implements h {
    private static String a() {
        Context a2 = ((com.kwad.sdk.service.kwai.d) ServiceProvider.a(com.kwad.sdk.service.kwai.d.class)).a();
        if (a2 == null) {
            return "";
        }
        return a2.getPackageName() + ar.a(a2);
    }

    @Override // com.kwad.sdk.core.a.h
    public final String a(String str) {
        try {
            String a2 = n.a(0);
            return new String(c.a().a(b.a(a2.getBytes("UTF-8"), b.a(str.getBytes()))), "UTF-8");
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.a(e);
            return str;
        }
    }

    @Override // com.kwad.sdk.core.a.h
    public final void a(String str, Map<String, String> map, String str2) {
        e.a(str, map, str2);
    }

    @Override // com.kwad.sdk.core.a.h
    public final void a(Map<String, String> map) {
        map.put("Ks-PkgId", a());
        map.put("Ks-Encoding", "2");
    }

    @Override // com.kwad.sdk.core.a.h
    public final String b(String str) {
        try {
            return new String(b.b(b.a(n.a(0), c.b().a(str.getBytes()))), "UTF-8");
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.b(e);
            return str;
        }
    }
}
