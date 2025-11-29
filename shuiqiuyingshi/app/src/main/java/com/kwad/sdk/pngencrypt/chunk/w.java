package com.kwad.sdk.pngencrypt.chunk;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public final class w {

    /* renamed from: a  reason: collision with root package name */
    private final e f3678a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f3679b;

    public w(e eVar) {
        this.f3678a = eVar;
        this.f3679b = !(eVar instanceof f);
    }

    private List<? extends t> b(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f3678a.a("tEXt", str));
        arrayList.addAll(this.f3678a.a("zTXt", str));
        arrayList.addAll(this.f3678a.a("iTXt", str));
        return arrayList;
    }

    public final String a(String str) {
        List<? extends t> b2 = b(str);
        if (b2.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (t tVar : b2) {
            sb.append(tVar.b());
            sb.append("\n");
        }
        return sb.toString().trim();
    }
}
