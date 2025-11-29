package com.google.zxing.client.result;

import com.google.zxing.C7107k;

/* renamed from: com.google.zxing.client.result.f */
/* loaded from: classes4.dex */
public final class C7036f extends AbstractC7021a {
    /* renamed from: a */
    public C7023ab mo46827b(C7107k kVar) {
        String a = kVar.m46555a();
        if (!a.startsWith("MEBKM:")) {
            return null;
        }
        String b = m46991b("TITLE:", a, true);
        String[] a2 = m46992a("URL:", a, true);
        if (a2 == null) {
            return null;
        }
        String str = a2[0];
        if (C7024ac.m46981f(str)) {
            return new C7023ab(str, b);
        }
        return null;
    }
}
