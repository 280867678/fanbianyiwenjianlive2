package org.xutils.p602db.table;

import android.database.Cursor;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;
import org.xutils.DbManager;
import org.xutils.p602db.annotation.Table;
import org.xutils.p603ex.DbException;

/* renamed from: org.xutils.db.table.TableEntity */
/* loaded from: classes3.dex */
public final class TableEntity<T> {

    /* renamed from: a */
    private final DbManager f66892a;

    /* renamed from: b */
    private final String f66893b;

    /* renamed from: c */
    private final String f66894c;

    /* renamed from: d */
    private ColumnEntity f66895d;

    /* renamed from: e */
    private Class<T> f66896e;

    /* renamed from: f */
    private Constructor<T> f66897f;

    /* renamed from: g */
    private volatile boolean f66898g;

    /* renamed from: h */
    private final LinkedHashMap<String, ColumnEntity> f66899h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public TableEntity(DbManager dbManager, Class<T> cls) throws Throwable {
        this.f66892a = dbManager;
        this.f66896e = cls;
        this.f66897f = cls.getConstructor(new Class[0]);
        this.f66897f.setAccessible(true);
        Table table = (Table) cls.getAnnotation(Table.class);
        this.f66893b = table.name();
        this.f66894c = table.onCreated();
        this.f66899h = C21585a.m933a(cls);
        for (ColumnEntity columnEntity : this.f66899h.values()) {
            if (columnEntity.isId()) {
                this.f66895d = columnEntity;
                return;
            }
        }
    }

    public T createEntity() throws Throwable {
        return this.f66897f.newInstance(new Object[0]);
    }

    public boolean tableIsExist() throws DbException {
        DbException dbException;
        if (m935a()) {
            return true;
        }
        DbManager dbManager = this.f66892a;
        Cursor execQuery = dbManager.execQuery("SELECT COUNT(*) AS c FROM sqlite_master WHERE type='table' AND name='" + this.f66893b + "'");
        if (execQuery != null) {
            try {
                if (execQuery.moveToNext() && execQuery.getInt(0) > 0) {
                    m934a(true);
                    return true;
                }
            } finally {
                try {
                } finally {
                }
            }
        }
        return false;
    }

    public DbManager getDb() {
        return this.f66892a;
    }

    public String getName() {
        return this.f66893b;
    }

    public Class<T> getEntityType() {
        return this.f66896e;
    }

    public String getOnCreated() {
        return this.f66894c;
    }

    public ColumnEntity getId() {
        return this.f66895d;
    }

    public LinkedHashMap<String, ColumnEntity> getColumnMap() {
        return this.f66899h;
    }

    /* renamed from: a */
    boolean m935a() {
        return this.f66898g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m934a(boolean z) {
        this.f66898g = z;
    }

    public String toString() {
        return this.f66893b;
    }
}
