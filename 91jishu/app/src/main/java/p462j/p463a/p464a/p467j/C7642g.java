package p462j.p463a.p464a.p467j;

import java.util.ArrayList;
import java.util.List;
import p462j.p463a.p464a.AbstractC7615a;
import p462j.p463a.p464a.C7618d;
import p462j.p463a.p464a.C7619e;
import p462j.p463a.p464a.p466i.C7630d;

/* renamed from: j.a.a.j.g */
/* loaded from: classes2.dex */
public class C7642g<T> {

    /* renamed from: a */
    public static boolean f30398a;

    /* renamed from: b */
    public static boolean f30399b;

    /* renamed from: c */
    private final C7643h<T> f30400c;

    /* renamed from: d */
    private StringBuilder f30401d;

    /* renamed from: e */
    private final List<Object> f30402e;

    /* renamed from: f */
    private final List<C7638e<T, ?>> f30403f;

    /* renamed from: g */
    private final AbstractC7615a<T, ?> f30404g;

    /* renamed from: h */
    private final String f30405h;

    /* renamed from: i */
    private Integer f30406i;

    /* renamed from: j */
    private Integer f30407j;

    /* renamed from: k */
    private boolean f30408k;

    /* renamed from: l */
    private String f30409l;

    protected C7642g(AbstractC7615a<T, ?> abstractC7615a) {
        this(abstractC7615a, "T");
    }

    protected C7642g(AbstractC7615a<T, ?> abstractC7615a, String str) {
        this.f30404g = abstractC7615a;
        this.f30405h = str;
        this.f30402e = new ArrayList();
        this.f30403f = new ArrayList();
        this.f30400c = new C7643h<>(abstractC7615a, str);
        this.f30409l = " COLLATE NOCASE";
    }

    /* renamed from: a */
    private void m395a(StringBuilder sb, String str) {
        this.f30402e.clear();
        for (C7638e<T, ?> c7638e : this.f30403f) {
            sb.append(" JOIN ");
            sb.append('\"');
            sb.append(c7638e.f30390b.m460i());
            sb.append('\"');
            sb.append(' ');
            sb.append(c7638e.f30393e);
            sb.append(" ON ");
            C7630d.m412f(sb, c7638e.f30389a, c7638e.f30391c).append('=');
            C7630d.m412f(sb, c7638e.f30393e, c7638e.f30392d);
        }
        boolean z = !this.f30400c.m380e();
        if (z) {
            sb.append(" WHERE ");
            this.f30400c.m383b(sb, str, this.f30402e);
        }
        for (C7638e<T, ?> c7638e2 : this.f30403f) {
            if (!c7638e2.f30394f.m380e()) {
                if (!z) {
                    sb.append(" WHERE ");
                    z = true;
                } else {
                    sb.append(" AND ");
                }
                c7638e2.f30394f.m383b(sb, c7638e2.f30393e, this.f30402e);
            }
        }
    }

    /* renamed from: d */
    private int m392d(StringBuilder sb) {
        if (this.f30406i != null) {
            sb.append(" LIMIT ?");
            this.f30402e.add(this.f30406i);
            return this.f30402e.size() - 1;
        }
        return -1;
    }

    /* renamed from: e */
    private int m391e(StringBuilder sb) {
        if (this.f30407j != null) {
            if (this.f30406i == null) {
                throw new IllegalStateException("Offset cannot be set without limit");
            }
            sb.append(" OFFSET ?");
            this.f30402e.add(this.f30407j);
            return this.f30402e.size() - 1;
        }
        return -1;
    }

    /* renamed from: f */
    private void m390f(String str) {
        if (f30398a) {
            C7619e.m442a("Built SQL for query: " + str);
        }
        if (f30399b) {
            C7619e.m442a("Values for query: " + this.f30402e);
        }
    }

    /* renamed from: g */
    private StringBuilder m389g() {
        StringBuilder sb = new StringBuilder(C7630d.m409i(this.f30404g.m460i(), this.f30405h, this.f30404g.m463f(), this.f30408k));
        m395a(sb, this.f30405h);
        StringBuilder sb2 = this.f30401d;
        if (sb2 != null && sb2.length() > 0) {
            sb.append(" ORDER BY ");
            sb.append((CharSequence) this.f30401d);
        }
        return sb;
    }

    /* renamed from: h */
    public static <T2> C7642g<T2> m388h(AbstractC7615a<T2, ?> abstractC7615a) {
        return new C7642g<>(abstractC7615a);
    }

    /* renamed from: b */
    public C7639f<T> m394b() {
        StringBuilder m389g = m389g();
        int m392d = m392d(m389g);
        int m391e = m391e(m389g);
        String sb = m389g.toString();
        m390f(sb);
        return C7639f.m400c(this.f30404g, sb, this.f30402e.toArray(), m392d, m391e);
    }

    /* renamed from: c */
    public C7635d<T> m393c() {
        if (this.f30403f.isEmpty()) {
            String m460i = this.f30404g.m460i();
            StringBuilder sb = new StringBuilder(C7630d.m411g(m460i, null));
            m395a(sb, this.f30405h);
            String replace = sb.toString().replace(this.f30405h + ".\"", '\"' + m460i + "\".\"");
            m390f(replace);
            return C7635d.m403c(this.f30404g, replace, this.f30402e.toArray());
        }
        throw new C7618d("JOINs are not supported for DELETE queries");
    }

    /* renamed from: i */
    public List<T> m387i() {
        return m394b().m399d();
    }

    /* renamed from: j */
    public T m386j() {
        return m394b().m398e();
    }

    /* renamed from: k */
    public C7642g<T> m385k(AbstractC7644i abstractC7644i, AbstractC7644i... abstractC7644iArr) {
        this.f30400c.m384a(abstractC7644i, abstractC7644iArr);
        return this;
    }
}
