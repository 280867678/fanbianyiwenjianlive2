package com.gg.ssp.net.x.n.db.table;

import android.database.Cursor;
import com.gg.ssp.net.x.a.b.d;
import com.gg.ssp.net.x.a.b.f;
import com.gg.ssp.net.x.c.b;
import com.gg.ssp.net.x.f.a;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.HashMap;

public abstract class DbBase implements a {
    private final HashMap<Class<?>, TableEntity<?>> tableMap = new HashMap<>();

    public <T> TableEntity<T> getTable(Class<T> cls) {
        TableEntity<T> tableEntity;
        synchronized (this.tableMap) {
            tableEntity = (TableEntity<T>) this.tableMap.get(cls);
            if (tableEntity == null) {
                try {
                    tableEntity = new TableEntity<>(this, cls);
                    this.tableMap.put(cls, tableEntity);
                } catch (b e) {
                    throw e;
                } catch (Throwable th) {
                    throw new b(th);
                }
            }
        }
        return tableEntity;
    }

    public void dropTable(Class<?> cls) {
        TableEntity table = getTable(cls);
        if (table.tableIsExists()) {
            execNonQuery("DROP TABLE \"" + table.getName() + "\"");
            table.setTableCheckedStatus(false);
            removeTable(cls);
        }
    }

    @Override // com.gg.ssp.net.x.f.a
    public void dropDb() {
        Cursor execQuery = execQuery("SELECT name FROM sqlite_master WHERE type='table' AND name<>'sqlite_sequence'");
        if (execQuery != null) {
            while (execQuery.moveToNext()) {
                try {
                    try {
                        String string = execQuery.getString(0);
                        execNonQuery("DROP TABLE " + string);
                    } catch (Throwable th) {
                        f.b(th.getMessage(), th);
                    }
                } catch (Throwable th2) {
                    d.a(execQuery);
                    throw th2;
                }
            }
            synchronized (this.tableMap) {
                for (TableEntity<?> tableEntity : this.tableMap.values()) {
                    tableEntity.setTableCheckedStatus(false);
                }
                this.tableMap.clear();
            }
            d.a(execQuery);
        }
    }

    public void addColumn(Class<?> cls, String str) {
        TableEntity table = getTable(cls);
        ColumnEntity columnEntity = table.getColumnMap().get(str);
        if (columnEntity == null) {
            throw new b("the column(" + str + ") is not defined in table: " + table.getName());
        } else if (table.tableIsExists()) {
            execNonQuery("ALTER TABLE " + "\"" + table.getName() + "\"" + " ADD COLUMN " + "\"" + columnEntity.getName() + "\"" + ConstantUtils.PLACEHOLDER_STR_ONE + columnEntity.getColumnDbType() + ConstantUtils.PLACEHOLDER_STR_ONE + columnEntity.getProperty());
        }
    }

    /* access modifiers changed from: protected */
    public void removeTable(Class<?> cls) {
        synchronized (this.tableMap) {
            this.tableMap.remove(cls);
        }
    }
}
