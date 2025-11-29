package com.gg.ssp.net.x.n.db.table;

import android.database.Cursor;
import android.text.TextUtils;
import com.gg.ssp.net.x.a.b.d;
import com.gg.ssp.net.x.a.b.f;
import com.gg.ssp.net.x.c.b;
import com.gg.ssp.net.x.f.a;
import com.gg.ssp.net.x.f.e;
import com.gg.ssp.net.x.n.db.annotation.Table;
import com.gg.ssp.net.x.n.db.sqlite.SqlInfoBuilder;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;

public final class TableEntity<T> {
    private final LinkedHashMap<String, ColumnEntity> columnMap;
    private final Constructor<T> constructor;
    private final a db;
    private final Class<T> entityType;
    private ColumnEntity id;
    private final String name;
    private final String onCreated;
    private volatile Boolean tableCheckedStatus;

    TableEntity(a aVar, Class<T> cls) {
        this.db = aVar;
        this.entityType = cls;
        Table table = (Table) cls.getAnnotation(Table.class);
        if (table != null) {
            this.name = table.name();
            this.onCreated = table.onCreated();
            try {
                this.constructor = cls.getConstructor(new Class[0]);
                this.constructor.setAccessible(true);
                this.columnMap = TableUtils.findColumnMap(cls);
                for (ColumnEntity columnEntity : this.columnMap.values()) {
                    if (columnEntity.isId()) {
                        this.id = columnEntity;
                        return;
                    }
                }
            } catch (Throwable unused) {
                throw new b("missing no-argument constructor for the table: " + this.name);
            }
        } else {
            throw new b("missing @Table on " + cls.getName());
        }
    }

    public T createEntity() {
        return this.constructor.newInstance(new Object[0]);
    }

    public boolean tableIsExists() {
        return tableIsExists(false);
    }

    public boolean tableIsExists(boolean z) {
        if (this.tableCheckedStatus != null && (this.tableCheckedStatus.booleanValue() || !z)) {
            return this.tableCheckedStatus.booleanValue();
        }
        a aVar = this.db;
        Cursor execQuery = aVar.execQuery("SELECT COUNT(*) AS c FROM sqlite_master WHERE type='table' AND name='" + this.name + "'");
        if (execQuery != null) {
            try {
                if (!execQuery.moveToNext() || execQuery.getInt(0) <= 0) {
                    d.a(execQuery);
                } else {
                    this.tableCheckedStatus = true;
                    boolean booleanValue = this.tableCheckedStatus.booleanValue();
                    d.a(execQuery);
                    return booleanValue;
                }
            } catch (Throwable th) {
                d.a(execQuery);
                throw th;
            }
        }
        this.tableCheckedStatus = false;
        return this.tableCheckedStatus.booleanValue();
    }

    public void createTableIfNotExists() {
        if (this.tableCheckedStatus == null || !this.tableCheckedStatus.booleanValue()) {
            synchronized (this.entityType) {
                if (!tableIsExists(true)) {
                    this.db.execNonQuery(SqlInfoBuilder.buildCreateTableSqlInfo(this));
                    this.tableCheckedStatus = true;
                    if (!TextUtils.isEmpty(this.onCreated)) {
                        this.db.execNonQuery(this.onCreated);
                    }
                    e g = this.db.getDaoConfig().g();
                    if (g != null) {
                        try {
                            g.a(this.db, this);
                        } catch (Throwable th) {
                            f.b(th.getMessage(), th);
                        }
                    }
                }
            }
        }
    }

    public a getDb() {
        return this.db;
    }

    public String getName() {
        return this.name;
    }

    public Class<T> getEntityType() {
        return this.entityType;
    }

    public String getOnCreated() {
        return this.onCreated;
    }

    public ColumnEntity getId() {
        return this.id;
    }

    public LinkedHashMap<String, ColumnEntity> getColumnMap() {
        return this.columnMap;
    }

    /* access modifiers changed from: package-private */
    public void setTableCheckedStatus(boolean z) {
        this.tableCheckedStatus = Boolean.valueOf(z);
    }

    public String toString() {
        return this.name;
    }
}
