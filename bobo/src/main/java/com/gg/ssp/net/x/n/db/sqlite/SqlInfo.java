package com.gg.ssp.net.x.n.db.sqlite;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import com.gg.ssp.net.x.a.b.e;
import com.gg.ssp.net.x.n.db.converter.ColumnConverter;
import com.gg.ssp.net.x.n.db.converter.ColumnConverterFactory;
import com.gg.ssp.net.x.n.db.table.ColumnUtils;
import java.util.ArrayList;
import java.util.List;

public final class SqlInfo {
    private List<e> bindArgs;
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

    public void addBindArg(e eVar) {
        if (this.bindArgs == null) {
            this.bindArgs = new ArrayList();
        }
        this.bindArgs.add(eVar);
    }

    public void addBindArgs(List<e> list) {
        List<e> list2 = this.bindArgs;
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
                e eVar = this.bindArgs.get(i - 1);
                if (eVar.b == null) {
                    compileStatement.bindNull(i);
                } else {
                    ColumnConverter columnConverter = ColumnConverterFactory.getColumnConverter(eVar.b.getClass());
                    Object fieldValue2DbValue = columnConverter.fieldValue2DbValue(eVar.b);
                    int i2 = AnonymousClass1.$SwitchMap$com$gg$ssp$net$x$n$db$sqlite$ColumnDbType[columnConverter.getColumnDbType().ordinal()];
                    if (i2 == 1) {
                        compileStatement.bindLong(i, ((Number) fieldValue2DbValue).longValue());
                    } else if (i2 == 2) {
                        compileStatement.bindDouble(i, ((Number) fieldValue2DbValue).doubleValue());
                    } else if (i2 == 3) {
                        compileStatement.bindString(i, fieldValue2DbValue.toString());
                    } else if (i2 != 4) {
                        compileStatement.bindNull(i);
                    } else {
                        compileStatement.bindBlob(i, (byte[]) fieldValue2DbValue);
                    }
                }
            }
        }
        return compileStatement;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: com.gg.ssp.net.x.n.db.sqlite.SqlInfo$1  reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$gg$ssp$net$x$n$db$sqlite$ColumnDbType = new int[ColumnDbType.values().length];

        /* JADX WARNING: Can't wrap try/catch for region: R(10:0|1|2|3|4|5|6|7|8|10) */
        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0014 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x002a */
        static {
            $SwitchMap$com$gg$ssp$net$x$n$db$sqlite$ColumnDbType[ColumnDbType.INTEGER.ordinal()] = 1;
            $SwitchMap$com$gg$ssp$net$x$n$db$sqlite$ColumnDbType[ColumnDbType.REAL.ordinal()] = 2;
            $SwitchMap$com$gg$ssp$net$x$n$db$sqlite$ColumnDbType[ColumnDbType.TEXT.ordinal()] = 3;
            try {
                $SwitchMap$com$gg$ssp$net$x$n$db$sqlite$ColumnDbType[ColumnDbType.BLOB.ordinal()] = 4;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public Object[] getBindArgs() {
        List<e> list = this.bindArgs;
        if (list == null) {
            return null;
        }
        Object[] objArr = new Object[list.size()];
        for (int i = 0; i < this.bindArgs.size(); i++) {
            objArr[i] = ColumnUtils.convert2DbValueIfNeeded(this.bindArgs.get(i).b);
        }
        return objArr;
    }

    public String[] getBindArgsAsStrArray() {
        List<e> list = this.bindArgs;
        if (list == null) {
            return null;
        }
        String[] strArr = new String[list.size()];
        for (int i = 0; i < this.bindArgs.size(); i++) {
            Object convert2DbValueIfNeeded = ColumnUtils.convert2DbValueIfNeeded(this.bindArgs.get(i).b);
            strArr[i] = convert2DbValueIfNeeded == null ? null : convert2DbValueIfNeeded.toString();
        }
        return strArr;
    }
}
