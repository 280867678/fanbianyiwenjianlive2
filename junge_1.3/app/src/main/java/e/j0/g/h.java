package e.j0.g;

import d.j.a.a;
import d.j.b.d;
import d.j.b.e;
import e.v;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class h extends e implements a<List<? extends X509Certificate>> {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ i f3110b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar) {
        super(0);
        this.f3110b = iVar;
    }

    @Override // d.j.a.a
    public List<? extends X509Certificate> b() {
        v vVar = this.f3110b.f3113d;
        d.b(vVar);
        List<Certificate> c2 = vVar.c();
        ArrayList arrayList = new ArrayList(b.b.a.a.a.l(c2, 10));
        for (Certificate certificate : c2) {
            if (certificate != null) {
                arrayList.add((X509Certificate) certificate);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
            }
        }
        return arrayList;
    }
}
