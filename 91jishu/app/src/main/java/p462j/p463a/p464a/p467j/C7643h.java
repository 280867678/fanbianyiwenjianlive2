package p462j.p463a.p464a.p467j;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import p462j.p463a.p464a.AbstractC7615a;
import p462j.p463a.p464a.C7618d;
import p462j.p463a.p464a.C7621g;
import p462j.p463a.p464a.p467j.AbstractC7644i;

/* renamed from: j.a.a.j.h */
/* loaded from: classes2.dex */
public class C7643h<T> {

    /* renamed from: a */
    private final AbstractC7615a<T, ?> f30410a;

    /* renamed from: b */
    private final List<AbstractC7644i> f30411b = new ArrayList();

    /* renamed from: c */
    private final String f30412c;

    public C7643h(AbstractC7615a<T, ?> abstractC7615a, String str) {
        this.f30410a = abstractC7615a;
        this.f30412c = str;
    }

    /* renamed from: a */
    public void m384a(AbstractC7644i abstractC7644i, AbstractC7644i... abstractC7644iArr) {
        m382c(abstractC7644i);
        this.f30411b.add(abstractC7644i);
        for (AbstractC7644i abstractC7644i2 : abstractC7644iArr) {
            m382c(abstractC7644i2);
            this.f30411b.add(abstractC7644i2);
        }
    }

    /* renamed from: b */
    public void m383b(StringBuilder sb, String str, List<Object> list) {
        ListIterator<AbstractC7644i> listIterator = this.f30411b.listIterator();
        while (listIterator.hasNext()) {
            if (listIterator.hasPrevious()) {
                sb.append(" AND ");
            }
            AbstractC7644i next = listIterator.next();
            next.mo378b(sb, str);
            next.mo379a(list);
        }
    }

    /* renamed from: c */
    void m382c(AbstractC7644i abstractC7644i) {
        if (abstractC7644i instanceof AbstractC7644i.C7646b) {
            m381d(((AbstractC7644i.C7646b) abstractC7644i).f30416d);
        }
    }

    /* renamed from: d */
    void m381d(C7621g c7621g) {
        AbstractC7615a<T, ?> abstractC7615a = this.f30410a;
        if (abstractC7615a != null) {
            C7621g[] m461h = abstractC7615a.m461h();
            int length = m461h.length;
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                } else if (c7621g == m461h[i]) {
                    z = true;
                    break;
                } else {
                    i++;
                }
            }
            if (z) {
                return;
            }
            throw new C7618d("Property '" + c7621g.f30344c + "' is not part of " + this.f30410a);
        }
    }

    /* renamed from: e */
    public boolean m380e() {
        return this.f30411b.isEmpty();
    }
}
