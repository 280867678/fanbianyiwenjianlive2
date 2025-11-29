package p468j.p469a.p470a.p473j;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import p468j.p469a.p470a.AbstractC7981a;
import p468j.p469a.p470a.C7984d;
import p468j.p469a.p470a.C7987g;
import p468j.p469a.p470a.p473j.AbstractC8010i;

/* renamed from: j.a.a.j.h */
/* loaded from: classes2.dex */
public class C8009h<T> {

    /* renamed from: a */
    private final AbstractC7981a<T, ?> f31282a;

    /* renamed from: b */
    private final List<AbstractC8010i> f31283b = new ArrayList();

    /* renamed from: c */
    private final String f31284c;

    public C8009h(AbstractC7981a<T, ?> abstractC7981a, String str) {
        this.f31282a = abstractC7981a;
        this.f31284c = str;
    }

    /* renamed from: a */
    public void m416a(AbstractC8010i abstractC8010i, AbstractC8010i... abstractC8010iArr) {
        m414c(abstractC8010i);
        this.f31283b.add(abstractC8010i);
        for (AbstractC8010i abstractC8010i2 : abstractC8010iArr) {
            m414c(abstractC8010i2);
            this.f31283b.add(abstractC8010i2);
        }
    }

    /* renamed from: b */
    public void m415b(StringBuilder sb, String str, List<Object> list) {
        ListIterator<AbstractC8010i> listIterator = this.f31283b.listIterator();
        while (listIterator.hasNext()) {
            if (listIterator.hasPrevious()) {
                sb.append(" AND ");
            }
            AbstractC8010i next = listIterator.next();
            next.mo410b(sb, str);
            next.mo411a(list);
        }
    }

    /* renamed from: c */
    void m414c(AbstractC8010i abstractC8010i) {
        if (abstractC8010i instanceof AbstractC8010i.C8012b) {
            m413d(((AbstractC8010i.C8012b) abstractC8010i).f31288d);
        }
    }

    /* renamed from: d */
    void m413d(C7987g c7987g) {
        AbstractC7981a<T, ?> abstractC7981a = this.f31282a;
        if (abstractC7981a != null) {
            C7987g[] m493h = abstractC7981a.m493h();
            int length = m493h.length;
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                } else if (c7987g == m493h[i]) {
                    z = true;
                    break;
                } else {
                    i++;
                }
            }
            if (z) {
                return;
            }
            throw new C7984d("Property '" + c7987g.f31216c + "' is not part of " + this.f31282a);
        }
    }

    /* renamed from: e */
    public boolean m412e() {
        return this.f31283b.isEmpty();
    }
}
