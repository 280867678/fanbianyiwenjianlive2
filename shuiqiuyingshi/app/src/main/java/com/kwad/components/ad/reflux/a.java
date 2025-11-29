package com.kwad.components.ad.reflux;

import com.kwad.components.ad.reward.b.b;
import com.kwad.sdk.core.response.a.d;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public final class a extends com.kwad.sdk.core.download.kwai.a {

    /* renamed from: a */
    private int f1832a;

    /* renamed from: b */
    private b f1833b;
    private int c;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private String j;
    private boolean k = false;
    private int l = -1;
    private com.kwad.components.core.c.a.b m;
    private int n;
    private int o;
    private AbstractC0245a p;

    /* renamed from: com.kwad.components.ad.reflux.a$a */
    /* loaded from: classes6.dex */
    public interface AbstractC0245a {
        void a();
    }

    public a(b bVar) {
        this.f1833b = bVar;
    }

    private static a a(b bVar) {
        String k;
        AdTemplate b2 = bVar.b();
        AdInfo i = d.i(b2);
        a aVar = new a(bVar);
        aVar.b(0);
        aVar.k = com.kwad.sdk.core.response.a.a.I(i);
        aVar.c = b2.type;
        aVar.e = com.kwad.sdk.core.response.a.a.z(i);
        List<String> V = com.kwad.sdk.core.response.a.a.V(i);
        if (V.size() <= 0) {
            if (com.kwad.sdk.core.response.a.a.W(i)) {
                k = com.kwad.sdk.core.response.a.a.k(i);
            }
            aVar.j = com.kwad.sdk.core.response.a.a.H(i);
            aVar.i = com.kwad.sdk.core.response.a.a.z(i);
            aVar.h = com.kwad.sdk.core.response.a.a.aC(i);
            aVar.f = com.kwad.sdk.core.response.a.a.aE(i);
            return aVar;
        }
        k = V.get(0);
        aVar.g = k;
        aVar.j = com.kwad.sdk.core.response.a.a.H(i);
        aVar.i = com.kwad.sdk.core.response.a.a.z(i);
        aVar.h = com.kwad.sdk.core.response.a.a.aC(i);
        aVar.f = com.kwad.sdk.core.response.a.a.aE(i);
        return aVar;
    }

    public static List<a> a(List<b> list, List<com.kwad.components.core.c.a.b> list2) {
        ArrayList arrayList = null;
        if (list != null && list.size() != 0 && list2.size() != 0) {
            if (list.size() != list2.size()) {
                return null;
            }
            arrayList = new ArrayList();
            int i = 0;
            for (b bVar : list) {
                a a2 = a(bVar);
                a2.a(list2.get(i));
                a2.l = i;
                arrayList.add(a2);
                i++;
            }
        }
        return arrayList;
    }

    private void a(com.kwad.components.core.c.a.b bVar) {
        this.m = bVar;
    }

    private void p() {
        AbstractC0245a abstractC0245a = this.p;
        if (abstractC0245a != null) {
            abstractC0245a.a();
        }
    }

    public final b a() {
        return this.f1833b;
    }

    public final void a(AbstractC0245a abstractC0245a) {
        this.p = abstractC0245a;
    }

    public final void b() {
        com.kwad.components.core.c.a.b bVar;
        if (!i() || (bVar = this.m) == null) {
            return;
        }
        bVar.a(this);
    }

    public final void b(int i) {
        this.f1832a = i;
    }

    public final AdTemplate c() {
        b bVar = this.f1833b;
        if (bVar != null) {
            return bVar.b();
        }
        return null;
    }

    public final String d() {
        return this.e;
    }

    public final String e() {
        return this.f;
    }

    public final String f() {
        return this.h;
    }

    public final String g() {
        return this.i;
    }

    public final String h() {
        return this.g;
    }

    public final boolean i() {
        return this.k;
    }

    public final int j() {
        return this.l;
    }

    public final int k() {
        int i = this.f1832a;
        return i == 0 ? this.c : i;
    }

    public final int l() {
        return this.n;
    }

    public final int m() {
        return this.o;
    }

    public final com.kwad.components.core.c.a.b n() {
        return this.m;
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public final void onDownloadFailed() {
        this.n = 11;
        p();
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public final void onDownloadFinished() {
        this.n = 8;
        p();
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public final void onIdle() {
        this.n = 0;
        this.o = 0;
        p();
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public final void onInstalled() {
        this.n = 12;
        p();
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public final void onProgressUpdate(int i) {
        this.n = 2;
        this.o = i;
        p();
    }
}
