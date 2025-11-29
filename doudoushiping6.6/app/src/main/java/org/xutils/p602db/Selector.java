package org.xutils.p602db;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;
import org.xutils.p602db.sqlite.WhereBuilder;
import org.xutils.p602db.table.DbModel;
import org.xutils.p602db.table.TableEntity;
import org.xutils.p603ex.DbException;

/* renamed from: org.xutils.db.Selector */
/* loaded from: classes3.dex */
public final class Selector<T> {

    /* renamed from: a */
    private final TableEntity<T> f66869a;

    /* renamed from: b */
    private WhereBuilder f66870b;

    /* renamed from: c */
    private List<OrderBy> f66871c;

    /* renamed from: d */
    private int f66872d = 0;

    /* renamed from: e */
    private int f66873e = 0;

    private Selector(TableEntity<T> tableEntity) {
        this.f66869a = tableEntity;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T> Selector<T> m950a(TableEntity<T> tableEntity) {
        return new Selector<>(tableEntity);
    }

    public Selector<T> where(WhereBuilder whereBuilder) {
        this.f66870b = whereBuilder;
        return this;
    }

    public Selector<T> where(String str, String str2, Object obj) {
        this.f66870b = WhereBuilder.m942b(str, str2, obj);
        return this;
    }

    public Selector<T> and(String str, String str2, Object obj) {
        this.f66870b.and(str, str2, obj);
        return this;
    }

    public Selector<T> and(WhereBuilder whereBuilder) {
        this.f66870b.and(whereBuilder);
        return this;
    }

    /* renamed from: or */
    public Selector<T> m949or(String str, String str2, Object obj) {
        this.f66870b.m941or(str, str2, obj);
        return this;
    }

    /* renamed from: or */
    public Selector m948or(WhereBuilder whereBuilder) {
        this.f66870b.m940or(whereBuilder);
        return this;
    }

    public Selector<T> expr(String str) {
        if (this.f66870b == null) {
            this.f66870b = WhereBuilder.m943b();
        }
        this.f66870b.expr(str);
        return this;
    }

    public DbModelSelector groupBy(String str) {
        return new DbModelSelector((Selector<?>) this, str);
    }

    public DbModelSelector select(String... strArr) {
        return new DbModelSelector((Selector<?>) this, strArr);
    }

    public Selector<T> orderBy(String str) {
        if (this.f66871c == null) {
            this.f66871c = new ArrayList(5);
        }
        this.f66871c.add(new OrderBy(str));
        return this;
    }

    public Selector<T> orderBy(String str, boolean z) {
        if (this.f66871c == null) {
            this.f66871c = new ArrayList(5);
        }
        this.f66871c.add(new OrderBy(str, z));
        return this;
    }

    public Selector<T> limit(int i) {
        this.f66872d = i;
        return this;
    }

    public Selector<T> offset(int i) {
        this.f66873e = i;
        return this;
    }

    public TableEntity<T> getTable() {
        return this.f66869a;
    }

    public WhereBuilder getWhereBuilder() {
        return this.f66870b;
    }

    public List<OrderBy> getOrderByList() {
        return this.f66871c;
    }

    public int getLimit() {
        return this.f66872d;
    }

    public int getOffset() {
        return this.f66873e;
    }

    public T findFirst() throws DbException {
        DbException dbException;
        if (!this.f66869a.tableIsExist()) {
            return null;
        }
        limit(1);
        Cursor execQuery = this.f66869a.getDb().execQuery(toString());
        if (execQuery != null) {
            try {
                if (execQuery.moveToNext()) {
                    return (T) C21583a.m946a(this.f66869a, execQuery);
                }
            } finally {
                try {
                } finally {
                }
            }
        }
        return null;
    }

    public List<T> findAll() throws DbException {
        DbException dbException;
        ArrayList arrayList = null;
        if (!this.f66869a.tableIsExist()) {
            return null;
        }
        Cursor execQuery = this.f66869a.getDb().execQuery(toString());
        if (execQuery != null) {
            try {
                arrayList = new ArrayList();
                while (execQuery.moveToNext()) {
                    arrayList.add(C21583a.m946a(this.f66869a, execQuery));
                }
            } finally {
                try {
                } finally {
                }
            }
        }
        return arrayList;
    }

    public long count() throws DbException {
        if (!this.f66869a.tableIsExist()) {
            return 0L;
        }
        DbModel findFirst = select("count(\"" + this.f66869a.getId().getName() + "\") as count").findFirst();
        if (findFirst != null) {
            return findFirst.getLong("count");
        }
        return 0L;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT ");
        sb.append("*");
        sb.append(" FROM ");
        sb.append("\"");
        sb.append(this.f66869a.getName());
        sb.append("\"");
        WhereBuilder whereBuilder = this.f66870b;
        if (whereBuilder != null && whereBuilder.getWhereItemSize() > 0) {
            sb.append(" WHERE ");
            sb.append(this.f66870b.toString());
        }
        List<OrderBy> list = this.f66871c;
        if (list != null && list.size() > 0) {
            sb.append(" ORDER BY ");
            for (OrderBy orderBy : this.f66871c) {
                sb.append(orderBy.toString());
                sb.append(',');
            }
            sb.deleteCharAt(sb.length() - 1);
        }
        if (this.f66872d > 0) {
            sb.append(" LIMIT ");
            sb.append(this.f66872d);
            sb.append(" OFFSET ");
            sb.append(this.f66873e);
        }
        return sb.toString();
    }

    /* renamed from: org.xutils.db.Selector$OrderBy */
    /* loaded from: classes3.dex */
    public static class OrderBy {

        /* renamed from: a */
        private String f66874a;

        /* renamed from: b */
        private boolean f66875b;

        public OrderBy(String str) {
            this.f66874a = str;
        }

        public OrderBy(String str, boolean z) {
            this.f66874a = str;
            this.f66875b = z;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("\"");
            sb.append(this.f66874a);
            sb.append("\"");
            sb.append(this.f66875b ? " DESC" : " ASC");
            return sb.toString();
        }
    }
}
