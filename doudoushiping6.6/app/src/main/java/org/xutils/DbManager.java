package org.xutils;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.List;
import org.xutils.common.util.KeyValue;
import org.xutils.p602db.Selector;
import org.xutils.p602db.sqlite.SqlInfo;
import org.xutils.p602db.sqlite.WhereBuilder;
import org.xutils.p602db.table.DbModel;
import org.xutils.p602db.table.TableEntity;
import org.xutils.p603ex.DbException;

/* loaded from: classes3.dex */
public interface DbManager extends Closeable {

    /* loaded from: classes2.dex */
    public interface DbOpenListener {
        void onDbOpened(DbManager dbManager);
    }

    /* loaded from: classes3.dex */
    public interface DbUpgradeListener {
        void onUpgrade(DbManager dbManager, int i, int i2);
    }

    /* loaded from: classes3.dex */
    public interface TableCreateListener {
        void onTableCreated(DbManager dbManager, TableEntity<?> tableEntity);
    }

    void addColumn(Class<?> cls, String str) throws DbException;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close() throws IOException;

    int delete(Class<?> cls, WhereBuilder whereBuilder) throws DbException;

    void delete(Class<?> cls) throws DbException;

    void delete(Object obj) throws DbException;

    void deleteById(Class<?> cls, Object obj) throws DbException;

    void dropDb() throws DbException;

    void dropTable(Class<?> cls) throws DbException;

    void execNonQuery(String str) throws DbException;

    void execNonQuery(SqlInfo sqlInfo) throws DbException;

    Cursor execQuery(String str) throws DbException;

    Cursor execQuery(SqlInfo sqlInfo) throws DbException;

    int executeUpdateDelete(String str) throws DbException;

    int executeUpdateDelete(SqlInfo sqlInfo) throws DbException;

    <T> List<T> findAll(Class<T> cls) throws DbException;

    <T> T findById(Class<T> cls, Object obj) throws DbException;

    List<DbModel> findDbModelAll(SqlInfo sqlInfo) throws DbException;

    DbModel findDbModelFirst(SqlInfo sqlInfo) throws DbException;

    <T> T findFirst(Class<T> cls) throws DbException;

    DaoConfig getDaoConfig();

    SQLiteDatabase getDatabase();

    <T> TableEntity<T> getTable(Class<T> cls) throws DbException;

    void replace(Object obj) throws DbException;

    void save(Object obj) throws DbException;

    boolean saveBindingId(Object obj) throws DbException;

    void saveOrUpdate(Object obj) throws DbException;

    <T> Selector<T> selector(Class<T> cls) throws DbException;

    int update(Class<?> cls, WhereBuilder whereBuilder, KeyValue... keyValueArr) throws DbException;

    void update(Object obj, String... strArr) throws DbException;

    /* loaded from: classes3.dex */
    public static class DaoConfig {

        /* renamed from: a */
        private File f66758a;

        /* renamed from: b */
        private String f66759b = "xUtils.db";

        /* renamed from: c */
        private int f66760c = 1;

        /* renamed from: d */
        private boolean f66761d = true;

        /* renamed from: e */
        private DbUpgradeListener f66762e;

        /* renamed from: f */
        private TableCreateListener f66763f;

        /* renamed from: g */
        private DbOpenListener f66764g;

        public DaoConfig setDbDir(File file) {
            this.f66758a = file;
            return this;
        }

        public DaoConfig setDbName(String str) {
            if (!TextUtils.isEmpty(str)) {
                this.f66759b = str;
            }
            return this;
        }

        public DaoConfig setDbVersion(int i) {
            this.f66760c = i;
            return this;
        }

        public DaoConfig setAllowTransaction(boolean z) {
            this.f66761d = z;
            return this;
        }

        public DaoConfig setDbOpenListener(DbOpenListener dbOpenListener) {
            this.f66764g = dbOpenListener;
            return this;
        }

        public DaoConfig setDbUpgradeListener(DbUpgradeListener dbUpgradeListener) {
            this.f66762e = dbUpgradeListener;
            return this;
        }

        public DaoConfig setTableCreateListener(TableCreateListener tableCreateListener) {
            this.f66763f = tableCreateListener;
            return this;
        }

        public File getDbDir() {
            return this.f66758a;
        }

        public String getDbName() {
            return this.f66759b;
        }

        public int getDbVersion() {
            return this.f66760c;
        }

        public boolean isAllowTransaction() {
            return this.f66761d;
        }

        public DbOpenListener getDbOpenListener() {
            return this.f66764g;
        }

        public DbUpgradeListener getDbUpgradeListener() {
            return this.f66762e;
        }

        public TableCreateListener getTableCreateListener() {
            return this.f66763f;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            DaoConfig daoConfig = (DaoConfig) obj;
            if (!this.f66759b.equals(daoConfig.f66759b)) {
                return false;
            }
            File file = this.f66758a;
            return file == null ? daoConfig.f66758a == null : file.equals(daoConfig.f66758a);
        }

        public int hashCode() {
            int hashCode = this.f66759b.hashCode() * 31;
            File file = this.f66758a;
            return hashCode + (file != null ? file.hashCode() : 0);
        }

        public String toString() {
            return String.valueOf(this.f66758a) + "/" + this.f66759b;
        }
    }
}
