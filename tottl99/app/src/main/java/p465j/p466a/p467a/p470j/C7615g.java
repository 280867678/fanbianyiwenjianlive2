package p465j.p466a.p467a.p470j;

import java.util.ArrayList;
import java.util.List;
import p465j.p466a.p467a.AbstractC7588a;
import p465j.p466a.p467a.C7591d;
import p465j.p466a.p467a.C7592e;
import p465j.p466a.p467a.p469i.C7603d;

/* renamed from: j.a.a.j.g */
/* loaded from: classes2.dex */
public class C7615g<T> {

    /* renamed from: a */
    public static boolean f27549a;

    /* renamed from: b */
    public static boolean f27550b;

    /* renamed from: c */
    private final C7616h<T> f27551c;

    /* renamed from: d */
    private StringBuilder f27552d;

    /* renamed from: e */
    private final List<Object> f27553e;

    /* renamed from: f */
    private final List<C7611e<T, ?>> f27554f;

    /* renamed from: g */
    private final AbstractC7588a<T, ?> f27555g;

    /* renamed from: h */
    private final String f27556h;

    /* renamed from: i */
    private Integer f27557i;

    /* renamed from: j */
    private Integer f27558j;

    /* renamed from: k */
    private boolean f27559k;

    /* renamed from: l */
    private String f27560l;

    protected C7615g(AbstractC7588a<T, ?> abstractC7588a) {
        this(abstractC7588a, "T");
    }

    protected C7615g(AbstractC7588a<T, ?> abstractC7588a, String str) {
        this.f27555g = abstractC7588a;
        this.f27556h = str;
        this.f27553e = new ArrayList();
        this.f27554f = new ArrayList();
        this.f27551c = new C7616h<>(abstractC7588a, str);
        this.f27560l = " COLLATE NOCASE";
    }

    /* renamed from: a */
    private void m32381a(StringBuilder sb, String str) {
        this.f27553e.clear();
        for (C7611e<T, ?> c7611e : this.f27554f) {
            sb.append(" JOIN ");
            sb.append('\"');
            sb.append(c7611e.f27541b.mo26143i());
            sb.append('\"');
            sb.append(' ');
            sb.append(c7611e.f27544e);
            sb.append(" ON ");
            C7603d.m32362f(sb, c7611e.f27540a, c7611e.f27542c).append('=');
            C7603d.m32362f(sb, c7611e.f27544e, c7611e.f27543d);
        }
        boolean z = !this.f27551c.mo26240e();
        if (z) {
            sb.append(" WHERE ");
            this.f27551c.mo26237b(sb, str, this.f27553e);
        }
        for (C7611e<T, ?> c7611e2 : this.f27554f) {
            if (!c7611e2.f27545f.mo26240e()) {
                if (!z) {
                    sb.append(" WHERE ");
                    z = true;
                } else {
                    sb.append(" AND ");
                }
                c7611e2.f27545f.mo26237b(sb, c7611e2.f27544e, this.f27553e);
            }
        }
    }

    /* renamed from: d */
    private int m32382d(StringBuilder sb) {
        if (this.f27557i != null) {
            sb.append(" LIMIT ?");
            this.f27553e.add(this.f27557i);
            return this.f27553e.size() - 1;
        }
        return -1;
    }

    /* renamed from: e */
    private int m32383e(StringBuilder sb) {
        if (this.f27558j != null) {
            if (this.f27557i == null) {
                throw new IllegalStateException("Offset cannot be set without limit");
            }
            sb.append(" OFFSET ?");
            this.f27553e.add(this.f27558j);
            return this.f27553e.size() - 1;
        }
        return -1;
    }

    /* renamed from: f */
    private void m32384f(String str) {
        if (f27549a) {
            C7592e.m32326a("Built SQL for query: " + str);
        }
        if (f27550b) {
            C7592e.m32326a("Values for query: " + this.f27553e);
        }
    }

    /* renamed from: g */
    private StringBuilder m32385g() {
        StringBuilder sb = new StringBuilder(C7603d.m32365i(this.f27555g.mo26143i(), this.f27556h, this.f27555g.mo26140f(), this.f27559k));
        m32381a(sb, this.f27556h);
        StringBuilder sb2 = this.f27552d;
        if (sb2 != null && sb2.length() > 0) {
            sb.append(" ORDER BY ");
            sb.append((CharSequence) this.f27552d);
        }
        return sb;
    }

    /* renamed from: h */
    public static <T2> C7615g<T2> m32386h(AbstractC7588a<T2, ?> abstractC7588a) {
        return new C7615g<>(abstractC7588a);
    }

    /* renamed from: b */
    public C7612f<T> mo26231b() {
        StringBuilder m32385g = m32385g();
        int m32382d = m32382d(m32385g);
        int m32383e = m32383e(m32385g);
        String sb = m32385g.toString();
        m32384f(sb);
        return C7612f.m32376c(this.f27555g, sb, this.f27553e.toArray(), m32382d, m32383e);
    }

    /* renamed from: c */
    public C7608d<T> mo26232c() {
        if (this.f27554f.isEmpty()) {
            String mo26143i = this.f27555g.mo26143i();
            StringBuilder sb = new StringBuilder(C7603d.m32363g(mo26143i, null));
            m32381a(sb, this.f27556h);
            String replace = sb.toString().replace(this.f27556h + ".\"", '\"' + mo26143i + "\".\"");
            m32384f(replace);
            return C7608d.m32372c(this.f27555g, replace, this.f27553e.toArray());
        }
        throw new C7591d("JOINs are not supported for DELETE queries");
    }

    /* renamed from: i */
    public List<T> mo26233i() {
        return mo26231b().mo26228d();
    }

    /* renamed from: j */
    public T mo26234j() {
        return mo26231b().mo26229e();
    }

    /* renamed from: k */
    public C7615g<T> mo26235k(AbstractC7617i abstractC7617i, AbstractC7617i... abstractC7617iArr) {
        this.f27551c.mo26236a(abstractC7617i, abstractC7617iArr);
        return this;
    }
}
