package g.a.a.k;

import g.a.a.a;
import g.a.a.j.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class f<T> {

    /* renamed from: a  reason: collision with root package name */
    public final g<T> f3541a;

    /* renamed from: b  reason: collision with root package name */
    public final List<Object> f3542b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public final List<d<T, ?>> f3543c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public final a<T, ?> f3544d;

    public f(a<T, ?> aVar) {
        this.f3544d = aVar;
        this.f3541a = new g<>(aVar, "T");
    }

    public List<T> a() {
        StringBuilder sb = new StringBuilder(d.c(this.f3544d.getTablename(), "T", this.f3544d.getAllColumns(), false));
        this.f3542b.clear();
        Iterator<d<T, ?>> it = this.f3543c.iterator();
        if (!it.hasNext()) {
            if (!this.f3541a.f3545a.isEmpty()) {
                sb.append(" WHERE ");
                this.f3541a.a(sb, "T", this.f3542b);
            }
            Iterator<d<T, ?>> it2 = this.f3543c.iterator();
            if (!it2.hasNext()) {
                return e.a(this.f3544d, sb.toString(), this.f3542b.toArray(), -1, -1).b();
            }
            it2.next().getClass();
            throw null;
        }
        sb.append(" JOIN ");
        sb.append('\"');
        it.next().getClass();
        throw null;
    }
}
