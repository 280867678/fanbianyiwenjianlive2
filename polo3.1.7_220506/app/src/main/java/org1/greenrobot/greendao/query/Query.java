package org1.greenrobot.greendao.query;

import java.util.List;
import org1.greenrobot.greendao.AbstractDao;

/* renamed from: h.a.b.k.e */
/* loaded from: classes2.dex */
public class Query<T> extends AbstractQueryWithLimit<T> {

    /* compiled from: Query.java */
    /* renamed from: h.a.b.k.e$b */
    /* loaded from: classes2.dex */
    public static final class C6270b<T2> extends AbstractQueryData<T2, Query<T2>> {

        /* renamed from: e */
        public final int f21070e;

        /* renamed from: f */
        public final int f21071f;

        public C6270b(AbstractDao<T2, ?> aVar, String str, String[] strArr, int i, int i2) {
            super(aVar, str, strArr);
            this.f21070e = i;
            this.f21071f = i2;
        }

        @Override // p522h.p523a.p528b.p533k.AbstractQueryData
        /* renamed from: a */
        public Query<T2> mo175a() {
            return new Query<>(this, this.f21061b, this.f21060a, (String[]) this.f21062c.clone(), this.f21070e, this.f21071f);
        }
    }

    /* renamed from: a */
    public static <T2> Query<T2> m177a(AbstractDao<T2, ?> aVar, String str, Object[] objArr, int i, int i2) {
        return new C6270b(aVar, str, AbstractQuery.m180a(objArr), i, i2).m179b();
    }

    /* renamed from: b */
    public List<T> m176b() {
        m181a();
        return this.f21056b.m235a(this.f21055a.m252c().mo227a(this.f21057c, this.f21058d));
    }

    public Query(C6270b<T> bVar, AbstractDao<T, ?> aVar, String str, String[] strArr, int i, int i2) {
        super(aVar, str, strArr, i, i2);
    }
}
