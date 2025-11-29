package org.xutils.p602db;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.xutils.C21620x;
import org.xutils.DbManager;
import org.xutils.common.util.IOUtil;
import org.xutils.common.util.KeyValue;
import org.xutils.common.util.LogUtil;
import org.xutils.p602db.sqlite.SqlInfo;
import org.xutils.p602db.sqlite.SqlInfoBuilder;
import org.xutils.p602db.sqlite.WhereBuilder;
import org.xutils.p602db.table.ColumnEntity;
import org.xutils.p602db.table.DbBase;
import org.xutils.p602db.table.DbModel;
import org.xutils.p602db.table.TableEntity;
import org.xutils.p603ex.DbException;

/* renamed from: org.xutils.db.DbManagerImpl */
/* loaded from: classes3.dex */
public final class DbManagerImpl extends DbBase {

    /* renamed from: a */
    private static final HashMap<DbManager.DaoConfig, DbManagerImpl> f66861a = new HashMap<>();

    /* renamed from: b */
    private SQLiteDatabase f66862b;

    /* renamed from: c */
    private DbManager.DaoConfig f66863c;

    /* renamed from: d */
    private boolean f66864d;

    private DbManagerImpl(DbManager.DaoConfig daoConfig) {
        if (daoConfig != null) {
            this.f66863c = daoConfig;
            this.f66864d = daoConfig.isAllowTransaction();
            this.f66862b = m958a(daoConfig);
            DbManager.DbOpenListener dbOpenListener = daoConfig.getDbOpenListener();
            if (dbOpenListener != null) {
                dbOpenListener.onDbOpened(this);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("daoConfig may not be null");
    }

    public static synchronized DbManager getInstance(DbManager.DaoConfig daoConfig) {
        DbManagerImpl dbManagerImpl;
        synchronized (DbManagerImpl.class) {
            if (daoConfig == null) {
                daoConfig = new DbManager.DaoConfig();
            }
            dbManagerImpl = f66861a.get(daoConfig);
            if (dbManagerImpl == null) {
                dbManagerImpl = new DbManagerImpl(daoConfig);
                f66861a.put(daoConfig, dbManagerImpl);
            } else {
                dbManagerImpl.f66863c = daoConfig;
            }
            SQLiteDatabase sQLiteDatabase = dbManagerImpl.f66862b;
            int version = sQLiteDatabase.getVersion();
            int dbVersion = daoConfig.getDbVersion();
            if (version != dbVersion) {
                if (version != 0) {
                    DbManager.DbUpgradeListener dbUpgradeListener = daoConfig.getDbUpgradeListener();
                    if (dbUpgradeListener != null) {
                        dbUpgradeListener.onUpgrade(dbManagerImpl, version, dbVersion);
                    } else {
                        try {
                            dbManagerImpl.dropDb();
                        } catch (DbException e) {
                            LogUtil.m973e(e.getMessage(), e);
                        }
                    }
                }
                sQLiteDatabase.setVersion(dbVersion);
            }
        }
        return dbManagerImpl;
    }

    @Override // org.xutils.DbManager
    public SQLiteDatabase getDatabase() {
        return this.f66862b;
    }

    @Override // org.xutils.DbManager
    public DbManager.DaoConfig getDaoConfig() {
        return this.f66863c;
    }

    @Override // org.xutils.DbManager
    public void saveOrUpdate(Object obj) throws DbException {
        try {
            m960a();
            if (obj instanceof List) {
                List<Object> list = (List) obj;
                if (!list.isEmpty()) {
                    TableEntity<?> table = getTable(list.get(0).getClass());
                    createTableIfNotExist(table);
                    for (Object obj2 : list) {
                        m957a(table, obj2);
                    }
                } else {
                    return;
                }
            } else {
                TableEntity<?> table2 = getTable(obj.getClass());
                createTableIfNotExist(table2);
                m957a(table2, obj);
            }
            m956b();
        } finally {
            m954c();
        }
    }

    @Override // org.xutils.DbManager
    public void replace(Object obj) throws DbException {
        try {
            m960a();
            if (obj instanceof List) {
                List<Object> list = (List) obj;
                if (!list.isEmpty()) {
                    TableEntity<?> table = getTable(list.get(0).getClass());
                    createTableIfNotExist(table);
                    for (Object obj2 : list) {
                        execNonQuery(SqlInfoBuilder.buildReplaceSqlInfo(table, obj2));
                    }
                } else {
                    return;
                }
            } else {
                TableEntity<?> table2 = getTable(obj.getClass());
                createTableIfNotExist(table2);
                execNonQuery(SqlInfoBuilder.buildReplaceSqlInfo(table2, obj));
            }
            m956b();
        } finally {
            m954c();
        }
    }

    @Override // org.xutils.DbManager
    public void save(Object obj) throws DbException {
        try {
            m960a();
            if (obj instanceof List) {
                List<Object> list = (List) obj;
                if (!list.isEmpty()) {
                    TableEntity<?> table = getTable(list.get(0).getClass());
                    createTableIfNotExist(table);
                    for (Object obj2 : list) {
                        execNonQuery(SqlInfoBuilder.buildInsertSqlInfo(table, obj2));
                    }
                } else {
                    return;
                }
            } else {
                TableEntity<?> table2 = getTable(obj.getClass());
                createTableIfNotExist(table2);
                execNonQuery(SqlInfoBuilder.buildInsertSqlInfo(table2, obj));
            }
            m956b();
        } finally {
            m954c();
        }
    }

    @Override // org.xutils.DbManager
    public boolean saveBindingId(Object obj) throws DbException {
        try {
            m960a();
            boolean z = false;
            if (obj instanceof List) {
                List<Object> list = (List) obj;
                if (list.isEmpty()) {
                    return false;
                }
                TableEntity<?> table = getTable(list.get(0).getClass());
                createTableIfNotExist(table);
                for (Object obj2 : list) {
                    if (!m955b(table, obj2)) {
                        throw new DbException("saveBindingId error, transaction will not commit!");
                    }
                }
            } else {
                TableEntity<?> table2 = getTable(obj.getClass());
                createTableIfNotExist(table2);
                z = m955b(table2, obj);
            }
            m956b();
            return z;
        } finally {
            m954c();
        }
    }

    @Override // org.xutils.DbManager
    public void deleteById(Class<?> cls, Object obj) throws DbException {
        TableEntity table = getTable(cls);
        if (table.tableIsExist()) {
            try {
                m960a();
                execNonQuery(SqlInfoBuilder.buildDeleteSqlInfoById(table, obj));
                m956b();
            } finally {
                m954c();
            }
        }
    }

    @Override // org.xutils.DbManager
    public void delete(Object obj) throws DbException {
        try {
            m960a();
            if (obj instanceof List) {
                List<Object> list = (List) obj;
                if (!list.isEmpty()) {
                    TableEntity table = getTable(list.get(0).getClass());
                    if (table.tableIsExist()) {
                        for (Object obj2 : list) {
                            execNonQuery(SqlInfoBuilder.buildDeleteSqlInfo(table, obj2));
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } else {
                TableEntity table2 = getTable(obj.getClass());
                if (table2.tableIsExist()) {
                    execNonQuery(SqlInfoBuilder.buildDeleteSqlInfo(table2, obj));
                } else {
                    return;
                }
            }
            m956b();
        } finally {
            m954c();
        }
    }

    @Override // org.xutils.DbManager
    public void delete(Class<?> cls) throws DbException {
        delete(cls, null);
    }

    @Override // org.xutils.DbManager
    public int delete(Class<?> cls, WhereBuilder whereBuilder) throws DbException {
        TableEntity table = getTable(cls);
        if (!table.tableIsExist()) {
            return 0;
        }
        try {
            m960a();
            int executeUpdateDelete = executeUpdateDelete(SqlInfoBuilder.buildDeleteSqlInfo((TableEntity<?>) table, whereBuilder));
            m956b();
            return executeUpdateDelete;
        } finally {
            m954c();
        }
    }

    @Override // org.xutils.DbManager
    public void update(Object obj, String... strArr) throws DbException {
        try {
            m960a();
            if (obj instanceof List) {
                List<Object> list = (List) obj;
                if (!list.isEmpty()) {
                    TableEntity table = getTable(list.get(0).getClass());
                    if (table.tableIsExist()) {
                        for (Object obj2 : list) {
                            execNonQuery(SqlInfoBuilder.buildUpdateSqlInfo(table, obj2, strArr));
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } else {
                TableEntity table2 = getTable(obj.getClass());
                if (table2.tableIsExist()) {
                    execNonQuery(SqlInfoBuilder.buildUpdateSqlInfo(table2, obj, strArr));
                } else {
                    return;
                }
            }
            m956b();
        } finally {
            m954c();
        }
    }

    @Override // org.xutils.DbManager
    public int update(Class<?> cls, WhereBuilder whereBuilder, KeyValue... keyValueArr) throws DbException {
        TableEntity table = getTable(cls);
        if (!table.tableIsExist()) {
            return 0;
        }
        try {
            m960a();
            int executeUpdateDelete = executeUpdateDelete(SqlInfoBuilder.buildUpdateSqlInfo(table, whereBuilder, keyValueArr));
            m956b();
            return executeUpdateDelete;
        } finally {
            m954c();
        }
    }

    @Override // org.xutils.DbManager
    public <T> T findById(Class<T> cls, Object obj) throws DbException {
        Cursor execQuery;
        DbException dbException;
        TableEntity<T> table = getTable(cls);
        if (table.tableIsExist() && (execQuery = execQuery(Selector.m950a(table).where(table.getId().getName(), "=", obj).limit(1).toString())) != null) {
            try {
                if (execQuery.moveToNext()) {
                    return (T) C21583a.m946a(table, execQuery);
                }
            } finally {
                try {
                } finally {
                }
            }
        }
        return null;
    }

    @Override // org.xutils.DbManager
    public <T> T findFirst(Class<T> cls) throws DbException {
        return selector(cls).findFirst();
    }

    @Override // org.xutils.DbManager
    public <T> List<T> findAll(Class<T> cls) throws DbException {
        return selector(cls).findAll();
    }

    @Override // org.xutils.DbManager
    public <T> Selector<T> selector(Class<T> cls) throws DbException {
        return Selector.m950a(getTable(cls));
    }

    @Override // org.xutils.DbManager
    public DbModel findDbModelFirst(SqlInfo sqlInfo) throws DbException {
        Cursor execQuery = execQuery(sqlInfo);
        if (execQuery == null) {
            return null;
        }
        try {
            if (execQuery.moveToNext()) {
                return C21583a.m947a(execQuery);
            }
            return null;
        } catch (Throwable th) {
            try {
                throw new DbException(th);
            } finally {
                IOUtil.closeQuietly(execQuery);
            }
        }
    }

    @Override // org.xutils.DbManager
    public List<DbModel> findDbModelAll(SqlInfo sqlInfo) throws DbException {
        DbException dbException;
        ArrayList arrayList = new ArrayList();
        Cursor execQuery = execQuery(sqlInfo);
        if (execQuery != null) {
            while (execQuery.moveToNext()) {
                try {
                    arrayList.add(C21583a.m947a(execQuery));
                } finally {
                    try {
                    } finally {
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private SQLiteDatabase m958a(DbManager.DaoConfig daoConfig) {
        File dbDir = daoConfig.getDbDir();
        if (dbDir == null || (!dbDir.exists() && !dbDir.mkdirs())) {
            return C21620x.app().openOrCreateDatabase(daoConfig.getDbName(), 0, null);
        }
        return SQLiteDatabase.openOrCreateDatabase(new File(dbDir, daoConfig.getDbName()), (SQLiteDatabase.CursorFactory) null);
    }

    /* renamed from: a */
    private void m957a(TableEntity<?> tableEntity, Object obj) throws DbException {
        ColumnEntity id = tableEntity.getId();
        if (!id.isAutoId()) {
            execNonQuery(SqlInfoBuilder.buildReplaceSqlInfo(tableEntity, obj));
        } else if (id.getColumnValue(obj) != null) {
            execNonQuery(SqlInfoBuilder.buildUpdateSqlInfo(tableEntity, obj, new String[0]));
        } else {
            m955b(tableEntity, obj);
        }
    }

    /* renamed from: b */
    private boolean m955b(TableEntity<?> tableEntity, Object obj) throws DbException {
        ColumnEntity id = tableEntity.getId();
        if (id.isAutoId()) {
            execNonQuery(SqlInfoBuilder.buildInsertSqlInfo(tableEntity, obj));
            long a = m959a(tableEntity.getName());
            if (a == -1) {
                return false;
            }
            id.setAutoIdValue(obj, a);
            return true;
        }
        execNonQuery(SqlInfoBuilder.buildInsertSqlInfo(tableEntity, obj));
        return true;
    }

    /* renamed from: a */
    private long m959a(String str) throws DbException {
        DbException dbException;
        Cursor execQuery = execQuery("SELECT seq FROM sqlite_sequence WHERE name='" + str + "' LIMIT 1");
        long j = -1;
        if (execQuery != null) {
            try {
                if (execQuery.moveToNext()) {
                    j = execQuery.getLong(0);
                }
            } finally {
                try {
                } finally {
                }
            }
        }
        return j;
    }

    @Override // org.xutils.DbManager, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (f66861a.containsKey(this.f66863c)) {
            f66861a.remove(this.f66863c);
            this.f66862b.close();
        }
    }

    /* renamed from: a */
    private void m960a() {
        if (!this.f66864d) {
            return;
        }
        if (Build.VERSION.SDK_INT < 16 || !this.f66862b.isWriteAheadLoggingEnabled()) {
            this.f66862b.beginTransaction();
        } else {
            this.f66862b.beginTransactionNonExclusive();
        }
    }

    /* renamed from: b */
    private void m956b() {
        if (this.f66864d) {
            this.f66862b.setTransactionSuccessful();
        }
    }

    /* renamed from: c */
    private void m954c() {
        if (this.f66864d) {
            this.f66862b.endTransaction();
        }
    }

    @Override // org.xutils.DbManager
    public int executeUpdateDelete(SqlInfo sqlInfo) throws DbException {
        DbException dbException;
        SQLiteStatement sQLiteStatement = null;
        try {
            sQLiteStatement = sqlInfo.buildStatement(this.f66862b);
            return sQLiteStatement.executeUpdateDelete();
        } finally {
            try {
            } finally {
            }
        }
    }

    @Override // org.xutils.DbManager
    public int executeUpdateDelete(String str) throws DbException {
        DbException dbException;
        SQLiteStatement sQLiteStatement = null;
        try {
            sQLiteStatement = this.f66862b.compileStatement(str);
            return sQLiteStatement.executeUpdateDelete();
        } finally {
            try {
            } finally {
            }
        }
    }

    @Override // org.xutils.DbManager
    public void execNonQuery(SqlInfo sqlInfo) throws DbException {
        SQLiteStatement sQLiteStatement = null;
        try {
            sQLiteStatement = sqlInfo.buildStatement(this.f66862b);
            sQLiteStatement.execute();
            if (sQLiteStatement != null) {
                try {
                    sQLiteStatement.releaseReference();
                } catch (Throwable th) {
                    LogUtil.m973e(th.getMessage(), th);
                }
            }
        } catch (Throwable th2) {
            try {
                throw new DbException(th2);
            } catch (Throwable th3) {
                if (sQLiteStatement != null) {
                    try {
                        sQLiteStatement.releaseReference();
                    } catch (Throwable th4) {
                        LogUtil.m973e(th4.getMessage(), th4);
                    }
                }
                throw th3;
            }
        }
    }

    @Override // org.xutils.DbManager
    public void execNonQuery(String str) throws DbException {
        try {
            this.f66862b.execSQL(str);
        } catch (Throwable th) {
            throw new DbException(th);
        }
    }

    @Override // org.xutils.DbManager
    public Cursor execQuery(SqlInfo sqlInfo) throws DbException {
        try {
            return this.f66862b.rawQuery(sqlInfo.getSql(), sqlInfo.getBindArgsAsStrArray());
        } catch (Throwable th) {
            throw new DbException(th);
        }
    }

    @Override // org.xutils.DbManager
    public Cursor execQuery(String str) throws DbException {
        try {
            return this.f66862b.rawQuery(str, null);
        } catch (Throwable th) {
            throw new DbException(th);
        }
    }
}
