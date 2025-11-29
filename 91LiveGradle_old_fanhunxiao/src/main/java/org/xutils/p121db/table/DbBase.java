package org.xutils.p121db.table;

import android.database.Cursor;
import android.text.TextUtils;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.HashMap;
import org.xutils.DbManager;
import org.xutils.common.util.IOUtil;
import org.xutils.common.util.LogUtil;
import org.xutils.p121db.sqlite.SqlInfoBuilder;
import org.xutils.p122ex.DbException;

/* renamed from: org.xutils.db.table.DbBase */
public abstract class DbBase implements DbManager {
    private final HashMap<Class<?>, TableEntity<?>> tableMap = new HashMap<>();

    @Override // org.xutils.DbManager
    public <T> TableEntity<T> getTable(Class<T> cls) throws DbException {
        TableEntity<T> tableEntity;
        synchronized (this.tableMap) {
            tableEntity = (TableEntity<T>) this.tableMap.get(cls);
            if (tableEntity == null) {
                try {
                    tableEntity = new TableEntity<>(this, cls);
                    this.tableMap.put(cls, tableEntity);
                } catch (Throwable th) {
                    throw new DbException(th);
                }
            }
        }
        return tableEntity;
    }

    @Override // org.xutils.DbManager
    public void dropTable(Class<?> cls) throws DbException {
        TableEntity table = getTable(cls);
        if (table.tableIsExist()) {
            execNonQuery("DROP TABLE \"" + table.getName() + "\"");
            table.setCheckedDatabase(false);
            removeTable(cls);
        }
    }

    @Override // org.xutils.DbManager
    public void dropDb() throws DbException {
        Cursor execQuery = execQuery("SELECT name FROM sqlite_master WHERE type='table' AND name<>'sqlite_sequence'");
        if (execQuery != null) {
            while (execQuery.moveToNext()) {
                try {
                    try {
                        String string = execQuery.getString(0);
                        execNonQuery("DROP TABLE " + string);
                    } catch (Throwable th) {
                        LogUtil.m3353e(th.getMessage(), th);
                    }
                } catch (Throwable th2) {
                    IOUtil.closeQuietly(execQuery);
                    throw th2;
                }
            }
            synchronized (this.tableMap) {
                for (TableEntity<?> tableEntity : this.tableMap.values()) {
                    tableEntity.setCheckedDatabase(false);
                }
                this.tableMap.clear();
            }
            IOUtil.closeQuietly(execQuery);
        }
    }

    @Override // org.xutils.DbManager
    public void addColumn(Class<?> cls, String str) throws DbException {
        TableEntity table = getTable(cls);
        ColumnEntity columnEntity = table.getColumnMap().get(str);
        if (columnEntity != null) {
            execNonQuery("ALTER TABLE " + "\"" + table.getName() + "\"" + " ADD COLUMN " + "\"" + columnEntity.getName() + "\"" + ConstantUtils.PLACEHOLDER_STR_ONE + columnEntity.getColumnDbType() + ConstantUtils.PLACEHOLDER_STR_ONE + columnEntity.getProperty());
        }
    }

    /* access modifiers changed from: protected */
    public void createTableIfNotExist(TableEntity<?> tableEntity) throws DbException {
        if (!tableEntity.tableIsExist()) {
            synchronized (tableEntity.getClass()) {
                if (!tableEntity.tableIsExist()) {
                    execNonQuery(SqlInfoBuilder.buildCreateTableSqlInfo(tableEntity));
                    String onCreated = tableEntity.getOnCreated();
                    if (!TextUtils.isEmpty(onCreated)) {
                        execNonQuery(onCreated);
                    }
                    tableEntity.setCheckedDatabase(true);
                    DbManager.TableCreateListener tableCreateListener = getDaoConfig().getTableCreateListener();
                    if (tableCreateListener != null) {
                        tableCreateListener.onTableCreated(this, tableEntity);
                    }
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void removeTable(Class<?> cls) {
        synchronized (this.tableMap) {
            this.tableMap.remove(cls);
        }
    }
}
