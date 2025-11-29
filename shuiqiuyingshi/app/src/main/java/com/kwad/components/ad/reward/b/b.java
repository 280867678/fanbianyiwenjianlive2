package com.kwad.components.ad.reward.b;

import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private Object f1877a;

    /* renamed from: b  reason: collision with root package name */
    private AdTemplate f1878b;

    public b(AdTemplate adTemplate, int i) {
        this.f1877a = null;
        try {
            this.f1877a = new a(adTemplate, i);
        } catch (Throwable unused) {
            this.f1878b = adTemplate;
        }
    }

    public static List<AdTemplate> a(List<b> list) {
        ArrayList arrayList = new ArrayList();
        for (b bVar : list) {
            arrayList.add(bVar.b());
        }
        return arrayList;
    }

    public final Object a() {
        return this.f1877a;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x000e  */
    /* JADX WARN: Removed duplicated region for block: B:8:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AdTemplate b() {
        AdTemplate a2;
        Object obj = this.f1877a;
        if (obj != null) {
            try {
                a2 = ((a) obj).a();
            } catch (Exception unused) {
            }
            return a2 != null ? this.f1878b : a2;
        }
        a2 = null;
        if (a2 != null) {
        }
    }
}
