package e;

import d.j.a.a;
import d.j.b.e;
import e.j0.m.c;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class h extends e implements a<List<? extends X509Certificate>> {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ g f3014b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ List f3015c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f3016d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(g gVar, List list, String str) {
        super(0);
        this.f3014b = gVar;
        this.f3015c = list;
        this.f3016d = str;
    }

    @Override // d.j.a.a
    public List<? extends X509Certificate> b() {
        List<Certificate> list;
        c cVar = this.f3014b.f3012b;
        if (cVar == null || (list = cVar.a(this.f3015c, this.f3016d)) == null) {
            list = this.f3015c;
        }
        ArrayList arrayList = new ArrayList(b.b.a.a.a.l(list, 10));
        for (Certificate certificate : list) {
            if (certificate != null) {
                arrayList.add((X509Certificate) certificate);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
            }
        }
        return arrayList;
    }
}
