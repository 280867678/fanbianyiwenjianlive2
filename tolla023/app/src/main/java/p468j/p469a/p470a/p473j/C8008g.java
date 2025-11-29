package p468j.p469a.p470a.p473j;

import java.util.ArrayList;
import java.util.List;
import p468j.p469a.p470a.AbstractC7981a;
import p468j.p469a.p470a.C7984d;
import p468j.p469a.p470a.C7985e;
import p468j.p469a.p470a.p472i.C7996d;

/* renamed from: j.a.a.j.g */
/* loaded from: classes2.dex */
public class C8008g<T> {

    /* renamed from: a */
    public static boolean f31270a;

    /* renamed from: b */
    public static boolean f31271b;

    /* renamed from: c */
    private final C8009h<T> f31272c;

    /* renamed from: d */
    private StringBuilder f31273d;

    /* renamed from: e */
    private final List<Object> f31274e;

    /* renamed from: f */
    private final List<C8004e<T, ?>> f31275f;

    /* renamed from: g */
    private final AbstractC7981a<T, ?> f31276g;

    /* renamed from: h */
    private final String f31277h;

    /* renamed from: i */
    private Integer f31278i;

    /* renamed from: j */
    private Integer f31279j;

    /* renamed from: k */
    private boolean f31280k;

    /* renamed from: l */
    private String f31281l;

    protected C8008g(AbstractC7981a<T, ?> abstractC7981a) {
        this(abstractC7981a, "T");
    }

    protected C8008g(AbstractC7981a<T, ?> abstractC7981a, String str) {
        this.f31276g = abstractC7981a;
        this.f31277h = str;
        this.f31274e = new ArrayList();
        this.f31275f = new ArrayList();
        this.f31272c = new C8009h<>(abstractC7981a, str);
        this.f31281l = " COLLATE NOCASE";
    }

    /* renamed from: a */
    private void m427a(StringBuilder sb, String str) {
        this.f31274e.clear();
        for (C8004e<T, ?> c8004e : this.f31275f) {
            sb.append(" JOIN ");
            sb.append('\"');
            sb.append(c8004e.f31262b.m492i());
            sb.append('\"');
            sb.append(' ');
            sb.append(c8004e.f31265e);
            sb.append(" ON ");
            C7996d.m444f(sb, c8004e.f31261a, c8004e.f31263c).append('=');
            C7996d.m444f(sb, c8004e.f31265e, c8004e.f31264d);
        }
        boolean z = !this.f31272c.m412e();
        if (z) {
            sb.append(" WHERE ");
            this.f31272c.m415b(sb, str, this.f31274e);
        }
        for (C8004e<T, ?> c8004e2 : this.f31275f) {
            if (!c8004e2.f31266f.m412e()) {
                if (!z) {
                    sb.append(" WHERE ");
                    z = true;
                } else {
                    sb.append(" AND ");
                }
                c8004e2.f31266f.m415b(sb, c8004e2.f31265e, this.f31274e);
            }
        }
    }

    /* renamed from: d */
    private int m424d(StringBuilder sb) {
        if (this.f31278i != null) {
            sb.append(" LIMIT ?");
            this.f31274e.add(this.f31278i);
            return this.f31274e.size() - 1;
        }
        return -1;
    }

    /* renamed from: e */
    private int m423e(StringBuilder sb) {
        if (this.f31279j != null) {
            if (this.f31278i == null) {
                throw new IllegalStateException("Offset cannot be set without limit");
            }
            sb.append(" OFFSET ?");
            this.f31274e.add(this.f31279j);
            return this.f31274e.size() - 1;
        }
        return -1;
    }

    /* renamed from: f */
    private void m422f(String str) {
        if (f31270a) {
            C7985e.m474a("Built SQL for query: " + str);
        }
        if (f31271b) {
            C7985e.m474a("Values for query: " + this.f31274e);
        }
    }

    /* renamed from: g */
    private StringBuilder m421g() {
        StringBuilder sb = new StringBuilder(C7996d.m441i(this.f31276g.m492i(), this.f31277h, this.f31276g.m495f(), this.f31280k));
        m427a(sb, this.f31277h);
        StringBuilder sb2 = this.f31273d;
        if (sb2 != null && sb2.length() > 0) {
            sb.append(" ORDER BY ");
            sb.append((CharSequence) this.f31273d);
        }
        return sb;
    }

    /* renamed from: h */
    public static <T2> C8008g<T2> m420h(AbstractC7981a<T2, ?> abstractC7981a) {
        return new C8008g<>(abstractC7981a);
    }

    /* renamed from: b */
    public C8005f<T> m426b() {
        StringBuilder m421g = m421g();
        int m424d = m424d(m421g);
        int m423e = m423e(m421g);
        String sb = m421g.toString();
        m422f(sb);
        return C8005f.m432c(this.f31276g, sb, this.f31274e.toArray(), m424d, m423e);
    }

    /* renamed from: c */
    public C8001d<T> m425c() {
        if (this.f31275f.isEmpty()) {
            String m492i = this.f31276g.m492i();
            StringBuilder sb = new StringBuilder(C7996d.m443g(m492i, null));
            m427a(sb, this.f31277h);
            String replace = sb.toString().replace(this.f31277h + ".\"", '\"' + m492i + "\".\"");
            m422f(replace);
            return C8001d.m435c(this.f31276g, replace, this.f31274e.toArray());
        }
        throw new C7984d("JOINs are not supported for DELETE queries");
    }

    /* renamed from: i */
    public List<T> m419i() {
        return m426b().m431d();
    }

    /* renamed from: j */
    public T m418j() {
        return m426b().m430e();
    }

    /* renamed from: k */
    public C8008g<T> m417k(AbstractC8010i abstractC8010i, AbstractC8010i... abstractC8010iArr) {
        this.f31272c.m416a(abstractC8010i, abstractC8010iArr);
        return this;
    }
}
