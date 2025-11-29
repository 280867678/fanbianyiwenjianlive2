package org.xutils.p121db.sqlite;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import java.util.ArrayList;
import java.util.List;
import org.xutils.common.util.KeyValue;
import org.xutils.p121db.converter.ColumnConverterFactory;
import org.xutils.p121db.table.ColumnUtils;

/* renamed from: org.xutils.db.sqlite.SqlInfo */
public final class SqlInfo {
    private List<KeyValue> bindArgs;
    private String sql;

    public SqlInfo() {
    }

    public SqlInfo(String str) {
        this.sql = str;
    }

    public String getSql() {
        return this.sql;
    }

    public void setSql(String str) {
        this.sql = str;
    }

    public void addBindArg(KeyValue keyValue) {
        if (this.bindArgs == null) {
            this.bindArgs = new ArrayList();
        }
        this.bindArgs.add(keyValue);
    }

    public void addBindArgs(List<KeyValue> list) {
        List<KeyValue> list2 = this.bindArgs;
        if (list2 == null) {
            this.bindArgs = list;
        } else {
            list2.addAll(list);
        }
    }

    public SQLiteStatement buildStatement(SQLiteDatabase sQLiteDatabase) {
        SQLiteStatement compileStatement = sQLiteDatabase.compileStatement(this.sql);
        if (this.bindArgs != null) {
            for (int i = 1; i < this.bindArgs.size() + 1; i++) {
                Object convert2DbValueIfNeeded = ColumnUtils.convert2DbValueIfNeeded(this.bindArgs.get(i - 1).value);
                if (convert2DbValueIfNeeded == null) {
                    compileStatement.bindNull(i);
                } else {
                    int i2 = C52201.$SwitchMap$org$xutils$db$sqlite$ColumnDbType[ColumnConverterFactory.getColumnConverter(convert2DbValueIfNeeded.getClass()).getColumnDbType().ordinal()];
                    if (i2 == 1) {
                        compileStatement.bindLong(i, ((Number) convert2DbValueIfNeeded).longValue());
                    } else if (i2 == 2) {
                        compileStatement.bindDouble(i, ((Number) convert2DbValueIfNeeded).doubleValue());
                    } else if (i2 == 3) {
                        compileStatement.bindString(i, convert2DbValueIfNeeded.toString());
                    } else if (i2 != 4) {
                        compileStatement.bindNull(i);
                    } else {
                        compileStatement.bindBlob(i, (byte[]) convert2DbValueIfNeeded);
                    }
                }
            }
        }
        return compileStatement;
    }

    /* renamed from: org.xutils.db.sqlite.SqlInfo$1 */
    static /* synthetic */ class C52201 {
        static final /* synthetic */ int[] $SwitchMap$org$xutils$db$sqlite$ColumnDbType = new int[ColumnDbType.values().length];

        /* JADX WARNING: Can't wrap try/catch for region: R(10:0|1|2|3|4|5|6|7|8|10) */
        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0014 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x002a */
        static {
            $SwitchMap$org$xutils$db$sqlite$ColumnDbType[ColumnDbType.INTEGER.ordinal()] = 1;
            $SwitchMap$org$xutils$db$sqlite$ColumnDbType[ColumnDbType.REAL.ordinal()] = 2;
            $SwitchMap$org$xutils$db$sqlite$ColumnDbType[ColumnDbType.TEXT.ordinal()] = 3;
            try {
                $SwitchMap$org$xutils$db$sqlite$ColumnDbType[ColumnDbType.BLOB.ordinal()] = 4;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public Object[] getBindArgs() {
        List<KeyValue> list = this.bindArgs;
        if (list == null) {
            return null;
        }
        Object[] objArr = new Object[list.size()];
        for (int i = 0; i < this.bindArgs.size(); i++) {
            objArr[i] = ColumnUtils.convert2DbValueIfNeeded(this.bindArgs.get(i).value);
        }
        return objArr;
    }

    public String[] getBindArgsAsStrArray() {
        List<KeyValue> list = this.bindArgs;
        if (list == null) {
            return null;
        }
        String[] strArr = new String[list.size()];
        for (int i = 0; i < this.bindArgs.size(); i++) {
            Object convert2DbValueIfNeeded = ColumnUtils.convert2DbValueIfNeeded(this.bindArgs.get(i).value);
            strArr[i] = convert2DbValueIfNeeded == null ? null : convert2DbValueIfNeeded.toString();
        }
        return strArr;
    }
}
