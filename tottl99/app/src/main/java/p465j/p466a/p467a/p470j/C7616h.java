package p465j.p466a.p467a.p470j;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import p465j.p466a.p467a.AbstractC7588a;
import p465j.p466a.p467a.C7591d;
import p465j.p466a.p467a.C7594g;
import p465j.p466a.p467a.p470j.AbstractC7617i;

/* renamed from: j.a.a.j.h */
/* loaded from: classes2.dex */
public class C7616h<T> {

    /* renamed from: a */
    private final AbstractC7588a<T, ?> f27561a;

    /* renamed from: b */
    private final List<AbstractC7617i> f27562b = new ArrayList();

    /* renamed from: c */
    private final String f27563c;

    public C7616h(AbstractC7588a<T, ?> abstractC7588a, String str) {
        this.f27561a = abstractC7588a;
        this.f27563c = str;
    }

    /* renamed from: a */
    public void mo26236a(AbstractC7617i abstractC7617i, AbstractC7617i... abstractC7617iArr) {
        mo26238c(abstractC7617i);
        this.f27562b.add(abstractC7617i);
        for (AbstractC7617i abstractC7617i2 : abstractC7617iArr) {
            mo26238c(abstractC7617i2);
            this.f27562b.add(abstractC7617i2);
        }
    }

    /* renamed from: b */
    public void mo26237b(StringBuilder sb, String str, List<Object> list) {
        ListIterator<AbstractC7617i> listIterator = this.f27562b.listIterator();
        while (listIterator.hasNext()) {
            if (listIterator.hasPrevious()) {
                sb.append(" AND ");
            }
            AbstractC7617i next = listIterator.next();
            next.mo26242b(sb, str);
            next.mo26241a(list);
        }
    }

    /* renamed from: c */
    void mo26238c(AbstractC7617i abstractC7617i) {
        if (abstractC7617i instanceof AbstractC7617i.C7619b) {
            mo26239d(((AbstractC7617i.C7619b) abstractC7617i).f27567d);
        }
    }

    /* renamed from: d */
    void mo26239d(C7594g c7594g) {
        AbstractC7588a<T, ?> abstractC7588a = this.f27561a;
        if (abstractC7588a != null) {
            C7594g[] mo26142h = abstractC7588a.mo26142h();
            int length = mo26142h.length;
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                } else if (c7594g == mo26142h[i]) {
                    z = true;
                    break;
                } else {
                    i++;
                }
            }
            if (z) {
                return;
            }
            throw new C7591d("Property '" + c7594g.f27495c + "' is not part of " + this.f27561a);
        }
    }

    /* renamed from: e */
    public boolean mo26240e() {
        return this.f27562b.isEmpty();
    }
}
