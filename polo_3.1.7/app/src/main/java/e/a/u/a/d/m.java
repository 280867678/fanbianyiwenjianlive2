package e.a.u.a.d;

import e.a.c;
import e.a.m.f;
import e.a.v.a;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;

/* compiled from: ResponseHeaderHandlerChain.java */
/* loaded from: classes.dex */
public class m<T> extends z<T> {

    /* renamed from: e  reason: collision with root package name */
    public final List<e<T>> f7791e;

    public m(a<T, InputStream> aVar, e<T>... eVarArr) {
        super(aVar);
        this.f7791e = Arrays.asList(eVarArr);
    }

    @Override // e.a.u.a.d.z, e.a.m.g
    public c<T> a(f fVar) throws Exception {
        c<T> a2 = super.a(fVar);
        T b2 = a2.b();
        if (b2 != null) {
            for (e<T> eVar : this.f7791e) {
                eVar.a(b2, fVar);
            }
        }
        return a2;
    }
}
