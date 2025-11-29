package d.b.a.q.q.y;

import a.b.a.g0;
import a.b.a.h0;
import android.text.TextUtils;
import d.b.a.q.k;
import d.b.a.q.q.g;
import d.b.a.q.q.h;
import d.b.a.q.q.m;
import d.b.a.q.q.n;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* compiled from: BaseGlideUrlLoader.java */
/* loaded from: classes.dex */
public abstract class a<Model> implements n<Model, InputStream> {

    /* renamed from: a  reason: collision with root package name */
    private final n<g, InputStream> f6914a;
    @h0

    /* renamed from: b  reason: collision with root package name */
    private final m<Model, g> f6915b;

    protected a(n<g, InputStream> nVar) {
        this(nVar, null);
    }

    @Override // d.b.a.q.q.n
    @h0
    public n.a<InputStream> a(@g0 Model model, int i2, int i3, @g0 k kVar) {
        m<Model, g> mVar = this.f6915b;
        g a2 = mVar != null ? mVar.a(model, i2, i3) : null;
        if (a2 == null) {
            String d2 = d(model, i2, i3, kVar);
            if (TextUtils.isEmpty(d2)) {
                return null;
            }
            g gVar = new g(d2, c(model, i2, i3, kVar));
            m<Model, g> mVar2 = this.f6915b;
            if (mVar2 != null) {
                mVar2.a(model, i2, i3, gVar);
            }
            a2 = gVar;
        }
        List<String> b2 = b(model, i2, i3, kVar);
        n.a<InputStream> a3 = this.f6914a.a(a2, i2, i3, kVar);
        return (a3 == null || b2.isEmpty()) ? a3 : new n.a<>(a3.f6870a, a((Collection<String>) b2), a3.f6872c);
    }

    protected List<String> b(Model model, int i2, int i3, k kVar) {
        return Collections.emptyList();
    }

    @h0
    protected h c(Model model, int i2, int i3, k kVar) {
        return h.DEFAULT;
    }

    protected abstract String d(Model model, int i2, int i3, k kVar);

    protected a(n<g, InputStream> nVar, @h0 m<Model, g> mVar) {
        this.f6914a = nVar;
        this.f6915b = mVar;
    }

    private static List<d.b.a.q.h> a(Collection<String> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (String str : collection) {
            arrayList.add(new g(str));
        }
        return arrayList;
    }
}
