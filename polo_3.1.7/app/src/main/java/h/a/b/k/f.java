package h.a.b.k;

import h.a.b.a;
import h.a.b.j.d;
import java.util.ArrayList;
import java.util.List;

/* compiled from: QueryBuilder.java */
/* loaded from: classes2.dex */
public class f<T> {
    public static boolean j;
    public static boolean k;

    /* renamed from: a  reason: collision with root package name */
    public final g<T> f14774a;

    /* renamed from: b  reason: collision with root package name */
    public StringBuilder f14775b;

    /* renamed from: c  reason: collision with root package name */
    public final List<Object> f14776c;

    /* renamed from: d  reason: collision with root package name */
    public final List<d<T, ?>> f14777d;

    /* renamed from: e  reason: collision with root package name */
    public final a<T, ?> f14778e;

    /* renamed from: f  reason: collision with root package name */
    public final String f14779f;

    /* renamed from: g  reason: collision with root package name */
    public Integer f14780g;

    /* renamed from: h  reason: collision with root package name */
    public Integer f14781h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f14782i;

    public f(a<T, ?> aVar) {
        this(aVar, "T");
    }

    public static <T2> f<T2> a(a<T2, ?> aVar) {
        return new f<>(aVar);
    }

    public final StringBuilder b() {
        StringBuilder sb = new StringBuilder(d.a(this.f14778e.e(), this.f14779f, this.f14778e.b(), this.f14782i));
        a(sb, this.f14779f);
        StringBuilder sb2 = this.f14775b;
        if (sb2 != null && sb2.length() > 0) {
            sb.append(" ORDER BY ");
            sb.append((CharSequence) this.f14775b);
        }
        return sb;
    }

    public f(a<T, ?> aVar, String str) {
        this.f14778e = aVar;
        this.f14779f = str;
        this.f14776c = new ArrayList();
        this.f14777d = new ArrayList();
        this.f14774a = new g<>(aVar, str);
    }

    public f<T> a(h hVar, h... hVarArr) {
        this.f14774a.a(hVar, hVarArr);
        return this;
    }

    public e<T> a() {
        StringBuilder b2 = b();
        int a2 = a(b2);
        int b3 = b(b2);
        String sb = b2.toString();
        a(sb);
        return e.a(this.f14778e, sb, this.f14776c.toArray(), a2, b3);
    }

    public final int b(StringBuilder sb) {
        if (this.f14781h == null) {
            return -1;
        }
        if (this.f14780g != null) {
            sb.append(" OFFSET ?");
            this.f14776c.add(this.f14781h);
            return this.f14776c.size() - 1;
        }
        throw new IllegalStateException("Offset cannot be set without limit");
    }

    public final int a(StringBuilder sb) {
        if (this.f14780g == null) {
            return -1;
        }
        sb.append(" LIMIT ?");
        this.f14776c.add(this.f14780g);
        return this.f14776c.size() - 1;
    }

    public final void a(String str) {
        if (j) {
            h.a.b.d.a("Built SQL for query: " + str);
        }
        if (k) {
            h.a.b.d.a("Values for query: " + this.f14776c);
        }
    }

    public final void a(StringBuilder sb, String str) {
        this.f14776c.clear();
        for (d<T, ?> dVar : this.f14777d) {
            sb.append(" JOIN ");
            sb.append('\"');
            sb.append(dVar.f14767b.e());
            sb.append('\"');
            sb.append(' ');
            sb.append(dVar.f14770e);
            sb.append(" ON ");
            d.a(sb, dVar.f14766a, dVar.f14768c);
            sb.append('=');
            d.a(sb, dVar.f14770e, dVar.f14769d);
        }
        boolean z = !this.f14774a.a();
        if (z) {
            sb.append(" WHERE ");
            this.f14774a.a(sb, str, this.f14776c);
        }
        for (d<T, ?> dVar2 : this.f14777d) {
            if (!dVar2.f14771f.a()) {
                if (!z) {
                    sb.append(" WHERE ");
                    z = true;
                } else {
                    sb.append(" AND ");
                }
                dVar2.f14771f.a(sb, dVar2.f14770e, this.f14776c);
            }
        }
    }
}
