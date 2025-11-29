package org.xutils.p602db;

import android.database.Cursor;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.ArrayList;
import java.util.List;
import org.xutils.p602db.Selector;
import org.xutils.p602db.sqlite.WhereBuilder;
import org.xutils.p602db.table.DbModel;
import org.xutils.p602db.table.TableEntity;
import org.xutils.p603ex.DbException;

/* renamed from: org.xutils.db.DbModelSelector */
/* loaded from: classes3.dex */
public final class DbModelSelector {

    /* renamed from: a */
    private String[] f66865a;

    /* renamed from: b */
    private String f66866b;

    /* renamed from: c */
    private WhereBuilder f66867c;

    /* renamed from: d */
    private Selector<?> f66868d;

    private DbModelSelector(TableEntity<?> tableEntity) {
        this.f66868d = Selector.m950a(tableEntity);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public DbModelSelector(Selector<?> selector, String str) {
        this.f66868d = selector;
        this.f66866b = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public DbModelSelector(Selector<?> selector, String[] strArr) {
        this.f66868d = selector;
        this.f66865a = strArr;
    }

    /* renamed from: a */
    static DbModelSelector m953a(TableEntity<?> tableEntity) {
        return new DbModelSelector(tableEntity);
    }

    public DbModelSelector where(WhereBuilder whereBuilder) {
        this.f66868d.where(whereBuilder);
        return this;
    }

    public DbModelSelector where(String str, String str2, Object obj) {
        this.f66868d.where(str, str2, obj);
        return this;
    }

    public DbModelSelector and(String str, String str2, Object obj) {
        this.f66868d.and(str, str2, obj);
        return this;
    }

    public DbModelSelector and(WhereBuilder whereBuilder) {
        this.f66868d.and(whereBuilder);
        return this;
    }

    /* renamed from: or */
    public DbModelSelector m952or(String str, String str2, Object obj) {
        this.f66868d.m949or(str, str2, obj);
        return this;
    }

    /* renamed from: or */
    public DbModelSelector m951or(WhereBuilder whereBuilder) {
        this.f66868d.m948or(whereBuilder);
        return this;
    }

    public DbModelSelector expr(String str) {
        this.f66868d.expr(str);
        return this;
    }

    public DbModelSelector groupBy(String str) {
        this.f66866b = str;
        return this;
    }

    public DbModelSelector having(WhereBuilder whereBuilder) {
        this.f66867c = whereBuilder;
        return this;
    }

    public DbModelSelector select(String... strArr) {
        this.f66865a = strArr;
        return this;
    }

    public DbModelSelector orderBy(String str) {
        this.f66868d.orderBy(str);
        return this;
    }

    public DbModelSelector orderBy(String str, boolean z) {
        this.f66868d.orderBy(str, z);
        return this;
    }

    public DbModelSelector limit(int i) {
        this.f66868d.limit(i);
        return this;
    }

    public DbModelSelector offset(int i) {
        this.f66868d.offset(i);
        return this;
    }

    public TableEntity<?> getTable() {
        return this.f66868d.getTable();
    }

    public DbModel findFirst() throws DbException {
        DbException dbException;
        TableEntity<?> table = this.f66868d.getTable();
        if (!table.tableIsExist()) {
            return null;
        }
        limit(1);
        Cursor execQuery = table.getDb().execQuery(toString());
        if (execQuery != null) {
            try {
                if (execQuery.moveToNext()) {
                    return C21583a.m947a(execQuery);
                }
            } finally {
                try {
                } finally {
                }
            }
        }
        return null;
    }

    public List<DbModel> findAll() throws DbException {
        DbException dbException;
        TableEntity<?> table = this.f66868d.getTable();
        ArrayList arrayList = null;
        if (!table.tableIsExist()) {
            return null;
        }
        Cursor execQuery = table.getDb().execQuery(toString());
        if (execQuery != null) {
            try {
                arrayList = new ArrayList();
                while (execQuery.moveToNext()) {
                    arrayList.add(C21583a.m947a(execQuery));
                }
            } finally {
                try {
                } finally {
                }
            }
        }
        return arrayList;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT ");
        String[] strArr = this.f66865a;
        if (strArr != null && strArr.length > 0) {
            for (String str : strArr) {
                sb.append(str);
                sb.append(C16737c.f52602r);
            }
            sb.deleteCharAt(sb.length() - 1);
        } else if (!TextUtils.isEmpty(this.f66866b)) {
            sb.append(this.f66866b);
        } else {
            sb.append("*");
        }
        sb.append(" FROM ");
        sb.append("\"");
        sb.append(this.f66868d.getTable().getName());
        sb.append("\"");
        WhereBuilder whereBuilder = this.f66868d.getWhereBuilder();
        if (whereBuilder != null && whereBuilder.getWhereItemSize() > 0) {
            sb.append(" WHERE ");
            sb.append(whereBuilder.toString());
        }
        if (!TextUtils.isEmpty(this.f66866b)) {
            sb.append(" GROUP BY ");
            sb.append("\"");
            sb.append(this.f66866b);
            sb.append("\"");
            WhereBuilder whereBuilder2 = this.f66867c;
            if (whereBuilder2 != null && whereBuilder2.getWhereItemSize() > 0) {
                sb.append(" HAVING ");
                sb.append(this.f66867c.toString());
            }
        }
        List<Selector.OrderBy> orderByList = this.f66868d.getOrderByList();
        if (orderByList != null && orderByList.size() > 0) {
            for (int i = 0; i < orderByList.size(); i++) {
                sb.append(" ORDER BY ");
                sb.append(orderByList.get(i).toString());
                sb.append(',');
            }
            sb.deleteCharAt(sb.length() - 1);
        }
        if (this.f66868d.getLimit() > 0) {
            sb.append(" LIMIT ");
            sb.append(this.f66868d.getLimit());
            sb.append(" OFFSET ");
            sb.append(this.f66868d.getOffset());
        }
        return sb.toString();
    }
}
