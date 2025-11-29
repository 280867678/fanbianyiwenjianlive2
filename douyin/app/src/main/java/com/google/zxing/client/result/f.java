package com.google.zxing.client.result;

import com.google.zxing.k;

/* compiled from: BookmarkDoCoMoResultParser.java */
/* loaded from: classes.dex */
public final class f extends a {
    @Override // com.google.zxing.client.result.t
    public b0 a(k kVar) {
        String f = kVar.f();
        if (!f.startsWith("MEBKM:")) {
            return null;
        }
        String b2 = a.b("TITLE:", f, true);
        String[] a2 = a.a("URL:", f, true);
        if (a2 == null) {
            return null;
        }
        String str = a2[0];
        if (c0.e(str)) {
            return new b0(str, b2);
        }
        return null;
    }
}
