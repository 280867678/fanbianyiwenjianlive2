package com.squareup.okhttp.internal.p331a;

import com.android.volley.toolbox.C3132g;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: com.squareup.okhttp.internal.a.g */
/* loaded from: classes5.dex */
public final class C11851g {

    /* renamed from: a */
    public static final Set<String> f40255a = new LinkedHashSet(Arrays.asList("OPTIONS", "GET", "HEAD", "POST", "PUT", "DELETE", "TRACE", C3132g.C3133a.f9394a));

    /* renamed from: a */
    public static boolean m32557a(String str) {
        return str.equals("POST") || str.equals(C3132g.C3133a.f9394a) || str.equals("PUT") || str.equals("DELETE");
    }

    /* renamed from: b */
    public static boolean m32556b(String str) {
        return str.equals("POST") || str.equals("PUT") || str.equals(C3132g.C3133a.f9394a) || str.equals("DELETE");
    }

    private C11851g() {
    }
}
