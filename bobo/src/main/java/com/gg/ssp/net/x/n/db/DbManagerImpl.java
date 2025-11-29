package com.gg.ssp.net.x.n.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.os.Build;
import com.gg.ssp.net.x.a.b.d;
import com.gg.ssp.net.x.a.b.e;
import com.gg.ssp.net.x.a.b.f;
import com.gg.ssp.net.x.f.a;
import com.gg.ssp.net.x.f.b;
import com.gg.ssp.net.x.f.c;
import com.gg.ssp.net.x.n.db.sqlite.SqlInfo;
import com.gg.ssp.net.x.n.db.sqlite.SqlInfoBuilder;
import com.gg.ssp.net.x.n.db.sqlite.WhereBuilder;
import com.gg.ssp.net.x.n.db.table.ColumnEntity;
import com.gg.ssp.net.x.n.db.table.DbBase;
import com.gg.ssp.net.x.n.db.table.DbModel;
import com.gg.ssp.net.x.n.db.table.TableEntity;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DbManagerImpl extends DbBase {
    private static final HashMap<b, DbManagerImpl> DAO_MAP = new HashMap<>();
    private boolean allowTransaction;
    private b daoConfig;
    private SQLiteDatabase database;

    private DbManagerImpl(b bVar) {
        if (bVar != null) {
            this.daoConfig = bVar;
            this.allowTransaction = bVar.d();
            try {
                this.database = openOrCreateDatabase(bVar);
                c e = bVar.e();
                if (e != null) {
                    e.a(this);
                }
            } catch (com.gg.ssp.net.x.c.b e2) {
                d.a(this.database);
                throw e2;
            } catch (Throwable th) {
                d.a(this.database);
                throw new com.gg.ssp.net.x.c.b(th.getMessage(), th);
            }
        } else {
            throw new IllegalArgumentException("daoConfig may not be null");
        }
    }

    public static synchronized a getInstance(b bVar) {
        DbManagerImpl dbManagerImpl;
        synchronized (DbManagerImpl.class) {
            if (bVar == null) {
                bVar = new b();
            }
            dbManagerImpl = DAO_MAP.get(bVar);
            if (dbManagerImpl == null) {
                dbManagerImpl = new DbManagerImpl(bVar);
                DAO_MAP.put(bVar, dbManagerImpl);
            } else {
                dbManagerImpl.daoConfig = bVar;
            }
            SQLiteDatabase sQLiteDatabase = dbManagerImpl.database;
            int version = sQLiteDatabase.getVersion();
            int c = bVar.c();
            if (version != c) {
                if (version != 0) {
                    com.gg.ssp.net.x.f.d f = bVar.f();
                    if (f != null) {
                        f.a(dbManagerImpl, version, c);
                    } else {
                        dbManagerImpl.dropDb();
                    }
                }
                sQLiteDatabase.setVersion(c);
            }
        }
        return dbManagerImpl;
    }

    @Override // com.gg.ssp.net.x.f.a
    public SQLiteDatabase getDatabase() {
        return this.database;
    }

    @Override // com.gg.ssp.net.x.f.a
    public b getDaoConfig() {
        return this.daoConfig;
    }

    public void saveOrUpdate(Object obj) {
        try {
            beginTransaction();
            if (obj instanceof List) {
                List<Object> list = (List) obj;
                if (!list.isEmpty()) {
                    TableEntity<?> table = getTable(list.get(0).getClass());
                    table.createTableIfNotExists();
                    for (Object obj2 : list) {
                        saveOrUpdateWithoutTransaction(table, obj2);
                    }
                } else {
                    return;
                }
            } else {
                TableEntity<?> table2 = getTable(obj.getClass());
                table2.createTableIfNotExists();
                saveOrUpdateWithoutTransaction(table2, obj);
            }
            setTransactionSuccessful();
            endTransaction();
        } finally {
            endTransaction();
        }
    }

    @Override // com.gg.ssp.net.x.f.a
    public void replace(Object obj) {
        try {
            beginTransaction();
            if (obj instanceof List) {
                List<Object> list = (List) obj;
                if (!list.isEmpty()) {
                    TableEntity table = getTable(list.get(0).getClass());
                    table.createTableIfNotExists();
                    for (Object obj2 : list) {
                        execNonQuery(SqlInfoBuilder.buildReplaceSqlInfo(table, obj2));
                    }
                } else {
                    return;
                }
            } else {
                TableEntity table2 = getTable(obj.getClass());
                table2.createTableIfNotExists();
                execNonQuery(SqlInfoBuilder.buildReplaceSqlInfo(table2, obj));
            }
            setTransactionSuccessful();
            endTransaction();
        } finally {
            endTransaction();
        }
    }

    @Override // com.gg.ssp.net.x.f.a
    public void save(Object obj) {
        try {
            beginTransaction();
            if (obj instanceof List) {
                List<Object> list = (List) obj;
                if (!list.isEmpty()) {
                    TableEntity table = getTable(list.get(0).getClass());
                    table.createTableIfNotExists();
                    for (Object obj2 : list) {
                        execNonQuery(SqlInfoBuilder.buildInsertSqlInfo(table, obj2));
                    }
                } else {
                    return;
                }
            } else {
                TableEntity table2 = getTable(obj.getClass());
                table2.createTableIfNotExists();
                execNonQuery(SqlInfoBuilder.buildInsertSqlInfo(table2, obj));
            }
            setTransactionSuccessful();
            endTransaction();
        } finally {
            endTransaction();
        }
    }

    @Override // com.gg.ssp.net.x.f.a
    public boolean saveBindingId(Object obj) {
        try {
            beginTransaction();
            boolean z = false;
            if (obj instanceof List) {
                List<Object> list = (List) obj;
                if (list.isEmpty()) {
                    return false;
                }
                TableEntity<?> table = getTable(list.get(0).getClass());
                table.createTableIfNotExists();
                for (Object obj2 : list) {
                    if (!saveBindingIdWithoutTransaction(table, obj2)) {
                        throw new com.gg.ssp.net.x.c.b("saveBindingId error, transaction will not commit!");
                    }
                }
            } else {
                TableEntity<?> table2 = getTable(obj.getClass());
                table2.createTableIfNotExists();
                z = saveBindingIdWithoutTransaction(table2, obj);
            }
            setTransactionSuccessful();
            endTransaction();
            return z;
        } finally {
            endTransaction();
        }
    }

    public void deleteById(Class<?> cls, Object obj) {
        TableEntity table = getTable(cls);
        if (table.tableIsExists()) {
            try {
                beginTransaction();
                execNonQuery(SqlInfoBuilder.buildDeleteSqlInfoById(table, obj));
                setTransactionSuccessful();
            } finally {
                endTransaction();
            }
        }
    }

    @Override // com.gg.ssp.net.x.f.a
    public void delete(Object obj) {
        try {
            beginTransaction();
            if (obj instanceof List) {
                List<Object> list = (List) obj;
                if (!list.isEmpty()) {
                    TableEntity table = getTable(list.get(0).getClass());
                    if (!table.tableIsExists()) {
                        endTransaction();
                        return;
                    }
                    for (Object obj2 : list) {
                        execNonQuery(SqlInfoBuilder.buildDeleteSqlInfo(table, obj2));
                    }
                } else {
                    return;
                }
            } else {
                TableEntity table2 = getTable(obj.getClass());
                if (!table2.tableIsExists()) {
                    endTransaction();
                    return;
                }
                execNonQuery(SqlInfoBuilder.buildDeleteSqlInfo(table2, obj));
            }
            setTransactionSuccessful();
            endTransaction();
        } finally {
            endTransaction();
        }
    }

    @Override // com.gg.ssp.net.x.f.a
    public void delete(Class<?> cls) {
        delete(cls, null);
    }

    @Override // com.gg.ssp.net.x.f.a
    public int delete(Class<?> cls, WhereBuilder whereBuilder) {
        TableEntity table = getTable(cls);
        if (!table.tableIsExists()) {
            return 0;
        }
        try {
            beginTransaction();
            int executeUpdateDelete = executeUpdateDelete(SqlInfoBuilder.buildDeleteSqlInfo((TableEntity<?>) table, whereBuilder));
            setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            endTransaction();
        }
    }

    @Override // com.gg.ssp.net.x.f.a
    public void update(Object obj, String... strArr) {
        try {
            beginTransaction();
            if (obj instanceof List) {
                List<Object> list = (List) obj;
                if (!list.isEmpty()) {
                    TableEntity table = getTable(list.get(0).getClass());
                    if (!table.tableIsExists()) {
                        endTransaction();
                        return;
                    }
                    for (Object obj2 : list) {
                        execNonQuery(SqlInfoBuilder.buildUpdateSqlInfo(table, obj2, strArr));
                    }
                } else {
                    return;
                }
            } else {
                TableEntity table2 = getTable(obj.getClass());
                if (!table2.tableIsExists()) {
                    endTransaction();
                    return;
                }
                execNonQuery(SqlInfoBuilder.buildUpdateSqlInfo(table2, obj, strArr));
            }
            setTransactionSuccessful();
            endTransaction();
        } finally {
            endTransaction();
        }
    }

    public int update(Class<?> cls, WhereBuilder whereBuilder, e... eVarArr) {
        TableEntity table = getTable(cls);
        if (!table.tableIsExists()) {
            return 0;
        }
        try {
            beginTransaction();
            int executeUpdateDelete = executeUpdateDelete(SqlInfoBuilder.buildUpdateSqlInfo(table, whereBuilder, eVarArr));
            setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            endTransaction();
        }
    }

    public <T> T findById(Class<T> cls, Object obj) {
        Cursor execQuery;
        TableEntity<T> table = getTable(cls);
        if (table.tableIsExists() && (execQuery = execQuery(Selector.from(table).where(table.getId().getName(), "=", obj).limit(1).toString())) != null) {
            try {
                if (execQuery.moveToNext()) {
                    T t = (T) CursorUtils.getEntity(table, execQuery);
                    d.a(execQuery);
                    return t;
                }
                d.a(execQuery);
            } catch (Throwable th) {
                d.a(execQuery);
                throw th;
            }
        }
        return null;
    }

    public <T> T findFirst(Class<T> cls) {
        return selector(cls).findFirst();
    }

    @Override // com.gg.ssp.net.x.f.a
    public <T> List<T> findAll(Class<T> cls) {
        return selector(cls).findAll();
    }

    @Override // com.gg.ssp.net.x.f.a
    public <T> Selector<T> selector(Class<T> cls) {
        return Selector.from(getTable(cls));
    }

    public DbModel findDbModelFirst(SqlInfo sqlInfo) {
        Cursor execQuery = execQuery(sqlInfo);
        if (execQuery == null) {
            return null;
        }
        try {
            if (execQuery.moveToNext()) {
                DbModel dbModel = CursorUtils.getDbModel(execQuery);
                d.a(execQuery);
                return dbModel;
            }
            d.a(execQuery);
            return null;
        } catch (Throwable th) {
            d.a(execQuery);
            throw th;
        }
    }

    public List<DbModel> findDbModelAll(SqlInfo sqlInfo) {
        ArrayList arrayList = new ArrayList();
        Cursor execQuery = execQuery(sqlInfo);
        if (execQuery != null) {
            while (execQuery.moveToNext()) {
                try {
                    arrayList.add(CursorUtils.getDbModel(execQuery));
                } catch (Throwable th) {
                    d.a(execQuery);
                    throw th;
                }
            }
            d.a(execQuery);
        }
        return arrayList;
    }

    private SQLiteDatabase openOrCreateDatabase(b bVar) {
        File a = bVar.a();
        if (a == null || (!a.exists() && !a.mkdirs())) {
            return com.gg.ssp.net.x.a.b().openOrCreateDatabase(bVar.b(), 0, null);
        }
        return SQLiteDatabase.openOrCreateDatabase(new File(a, bVar.b()), (SQLiteDatabase.CursorFactory) null);
    }

    private void saveOrUpdateWithoutTransaction(TableEntity<?> tableEntity, Object obj) {
        ColumnEntity id = tableEntity.getId();
        if (!id.isAutoId()) {
            execNonQuery(SqlInfoBuilder.buildReplaceSqlInfo(tableEntity, obj));
        } else if (id.getColumnValue(obj) != null) {
            execNonQuery(SqlInfoBuilder.buildUpdateSqlInfo(tableEntity, obj, new String[0]));
        } else {
            saveBindingIdWithoutTransaction(tableEntity, obj);
        }
    }

    private boolean saveBindingIdWithoutTransaction(TableEntity<?> tableEntity, Object obj) {
        ColumnEntity id = tableEntity.getId();
        if (id.isAutoId()) {
            execNonQuery(SqlInfoBuilder.buildInsertSqlInfo(tableEntity, obj));
            long lastAutoIncrementId = getLastAutoIncrementId(tableEntity.getName());
            if (lastAutoIncrementId == -1) {
                return false;
            }
            id.setAutoIdValue(obj, lastAutoIncrementId);
            return true;
        }
        execNonQuery(SqlInfoBuilder.buildInsertSqlInfo(tableEntity, obj));
        return true;
    }

    private long getLastAutoIncrementId(String str) {
        Cursor execQuery = execQuery("SELECT seq FROM sqlite_sequence WHERE name='" + str + "' LIMIT 1");
        long j = -1;
        if (execQuery != null) {
            try {
                if (execQuery.moveToNext()) {
                    j = execQuery.getLong(0);
                }
                d.a(execQuery);
            } catch (Throwable th) {
                d.a(execQuery);
                throw th;
            }
        }
        return j;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (DAO_MAP.containsKey(this.daoConfig)) {
            DAO_MAP.remove(this.daoConfig);
            this.database.close();
        }
    }

    private void beginTransaction() {
        if (!this.allowTransaction) {
            return;
        }
        if (Build.VERSION.SDK_INT < 16 || !this.database.isWriteAheadLoggingEnabled()) {
            this.database.beginTransaction();
        } else {
            this.database.beginTransactionNonExclusive();
        }
    }

    private void setTransactionSuccessful() {
        if (this.allowTransaction) {
            this.database.setTransactionSuccessful();
        }
    }

    private void endTransaction() {
        if (this.allowTransaction) {
            this.database.endTransaction();
        }
    }

    public int executeUpdateDelete(SqlInfo sqlInfo) {
        SQLiteStatement sQLiteStatement = null;
        try {
            sQLiteStatement = sqlInfo.buildStatement(this.database);
            int executeUpdateDelete = sQLiteStatement.executeUpdateDelete();
            if (sQLiteStatement != null) {
                try {
                    sQLiteStatement.releaseReference();
                } catch (Throwable th) {
                    f.b(th.getMessage(), th);
                }
            }
            return executeUpdateDelete;
        } catch (Throwable th2) {
            f.b(th2.getMessage(), th2);
        }
        throw th;
    }

    public int executeUpdateDelete(String str) {
        SQLiteStatement sQLiteStatement = null;
        try {
            sQLiteStatement = this.database.compileStatement(str);
            int executeUpdateDelete = sQLiteStatement.executeUpdateDelete();
            if (sQLiteStatement != null) {
                try {
                    sQLiteStatement.releaseReference();
                } catch (Throwable th) {
                    f.b(th.getMessage(), th);
                }
            }
            return executeUpdateDelete;
        } catch (Throwable th2) {
            f.b(th2.getMessage(), th2);
        }
        throw th;
    }

    @Override // com.gg.ssp.net.x.f.a
    public void execNonQuery(SqlInfo sqlInfo) {
        SQLiteStatement sQLiteStatement = null;
        try {
            sQLiteStatement = sqlInfo.buildStatement(this.database);
            sQLiteStatement.execute();
            if (sQLiteStatement != null) {
                try {
                    sQLiteStatement.releaseReference();
                    return;
                } catch (Throwable th) {
                    f.b(th.getMessage(), th);
                    return;
                }
            } else {
                return;
            }
        } catch (Throwable th2) {
            f.b(th2.getMessage(), th2);
        }
        throw th;
    }

    @Override // com.gg.ssp.net.x.f.a
    public void execNonQuery(String str) {
        try {
            this.database.execSQL(str);
        } catch (Throwable th) {
            throw new com.gg.ssp.net.x.c.b(th);
        }
    }

    public Cursor execQuery(SqlInfo sqlInfo) {
        try {
            return this.database.rawQuery(sqlInfo.getSql(), sqlInfo.getBindArgsAsStrArray());
        } catch (Throwable th) {
            throw new com.gg.ssp.net.x.c.b(th);
        }
    }

    @Override // com.gg.ssp.net.x.f.a
    public Cursor execQuery(String str) {
        try {
            return this.database.rawQuery(str, null);
        } catch (Throwable th) {
            throw new com.gg.ssp.net.x.c.b(th);
        }
    }
}
