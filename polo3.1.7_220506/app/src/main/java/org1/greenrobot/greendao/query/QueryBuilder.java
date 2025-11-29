package org1.greenrobot.greendao.query;

import java.util.ArrayList;
import java.util.List;
import org1.greenrobot.greendao.AbstractDao;
import org1.greenrobot.greendao.DaoLog;
import org1.greenrobot.greendao.p532j.SqlUtils;

/* renamed from: h.a.b.k.f */
/* loaded from: classes2.dex */
public class QueryBuilder<T> {

    /* renamed from: j */
    public static boolean f21072j;

    /* renamed from: k */
    public static boolean f21073k;

    /* renamed from: a */
    public final WhereCollector<T> f21074a;

    /* renamed from: b */
    public StringBuilder f21075b;

    /* renamed from: c */
    public final List<Object> f21076c;

    /* renamed from: d */
    public final List<Join<T, ?>> f21077d;

    /* renamed from: e */
    public final AbstractDao<T, ?> f21078e;

    /* renamed from: f */
    public final String f21079f;

    /* renamed from: g */
    public Integer f21080g;

    /* renamed from: h */
    public Integer f21081h;

    /* renamed from: i */
    public boolean f21082i;

    public QueryBuilder(AbstractDao<T, ?> aVar) {
        this(aVar, "T");
    }

    /* renamed from: a */
    public static <T2> QueryBuilder<T2> m173a(AbstractDao<T2, ?> aVar) {
        return new QueryBuilder<>(aVar);
    }

    /* renamed from: b */
    public final StringBuilder m168b() {
        StringBuilder sb = new StringBuilder(SqlUtils.m195a(this.f21078e.m247e(), this.f21079f, this.f21078e.m258b(), this.f21082i));
        m169a(sb, this.f21079f);
        StringBuilder sb2 = this.f21075b;
        if (sb2 != null && sb2.length() > 0) {
            sb.append(" ORDER BY ");
            sb.append((CharSequence) this.f21075b);
        }
        return sb;
    }

    public QueryBuilder(AbstractDao<T, ?> aVar, String str) {
        this.f21078e = aVar;
        this.f21079f = str;
        this.f21076c = new ArrayList();
        this.f21077d = new ArrayList();
        this.f21074a = new WhereCollector<>(aVar, str);
    }

    /* renamed from: a */
    public QueryBuilder<T> m172a(WhereCondition hVar, WhereCondition... hVarArr) {
        this.f21074a.m163a(hVar, hVarArr);
        return this;
    }

    /* renamed from: a */
    public Query<T> m174a() {
        StringBuilder b = m168b();
        int a = m170a(b);
        int b2 = m167b(b);
        String sb = b.toString();
        m171a(sb);
        return Query.m177a(this.f21078e, sb, this.f21076c.toArray(), a, b2);
    }

    /* renamed from: b */
    public final int m167b(StringBuilder sb) {
        if (this.f21081h == null) {
            return -1;
        }
        if (this.f21080g != null) {
            sb.append(" OFFSET ?");
            this.f21076c.add(this.f21081h);
            return this.f21076c.size() - 1;
        }
        throw new IllegalStateException("Offset cannot be set without limit");
    }

    /* renamed from: a */
    public final int m170a(StringBuilder sb) {
        if (this.f21080g == null) {
            return -1;
        }
        sb.append(" LIMIT ?");
        this.f21076c.add(this.f21080g);
        return this.f21076c.size() - 1;
    }

    /* renamed from: a */
    public final void m171a(String str) {
        if (f21072j) {
            DaoLog.m238a("Built SQL for query: " + str);
        }
        if (f21073k) {
            DaoLog.m238a("Values for query: " + this.f21076c);
        }
    }

    /* renamed from: a */
    public final void m169a(StringBuilder sb, String str) {
        this.f21076c.clear();
        for (Join<T, ?> dVar : this.f21077d) {
            sb.append(" JOIN ");
            sb.append('\"');
            sb.append(dVar.f21065b.m247e());
            sb.append('\"');
            sb.append(' ');
            sb.append(dVar.f21068e);
            sb.append(" ON ");
            SqlUtils.m190a(sb, dVar.f21064a, dVar.f21066c);
            sb.append('=');
            SqlUtils.m190a(sb, dVar.f21068e, dVar.f21067d);
        }
        boolean z = !this.f21074a.m166a();
        if (z) {
            sb.append(" WHERE ");
            this.f21074a.m162a(sb, str, this.f21076c);
        }
        for (Join<T, ?> dVar2 : this.f21077d) {
            if (!dVar2.f21069f.m166a()) {
                if (!z) {
                    sb.append(" WHERE ");
                    z = true;
                } else {
                    sb.append(" AND ");
                }
                dVar2.f21069f.m162a(sb, dVar2.f21068e, this.f21076c);
            }
        }
    }
}
