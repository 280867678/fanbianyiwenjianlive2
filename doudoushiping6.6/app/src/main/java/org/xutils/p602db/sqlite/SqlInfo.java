package org.xutils.p602db.sqlite;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import java.util.ArrayList;
import java.util.List;
import org.xutils.common.util.KeyValue;
import org.xutils.p602db.converter.ColumnConverterFactory;
import org.xutils.p602db.table.ColumnUtils;

/* renamed from: org.xutils.db.sqlite.SqlInfo */
/* loaded from: classes3.dex */
public final class SqlInfo {

    /* renamed from: a */
    private String f66878a;

    /* renamed from: b */
    private List<KeyValue> f66879b;

    public SqlInfo() {
    }

    public SqlInfo(String str) {
        this.f66878a = str;
    }

    public String getSql() {
        return this.f66878a;
    }

    public void setSql(String str) {
        this.f66878a = str;
    }

    public void addBindArg(KeyValue keyValue) {
        if (this.f66879b == null) {
            this.f66879b = new ArrayList();
        }
        this.f66879b.add(keyValue);
    }

    public void addBindArgs(List<KeyValue> list) {
        List<KeyValue> list2 = this.f66879b;
        if (list2 == null) {
            this.f66879b = list;
        } else {
            list2.addAll(list);
        }
    }

    public SQLiteStatement buildStatement(SQLiteDatabase sQLiteDatabase) {
        SQLiteStatement compileStatement = sQLiteDatabase.compileStatement(this.f66878a);
        if (this.f66879b != null) {
            for (int i = 1; i < this.f66879b.size() + 1; i++) {
                Object convert2DbValueIfNeeded = ColumnUtils.convert2DbValueIfNeeded(this.f66879b.get(i - 1).value);
                if (convert2DbValueIfNeeded == null) {
                    compileStatement.bindNull(i);
                } else {
                    int i2 = C215841.f66880a[ColumnConverterFactory.getColumnConverter(convert2DbValueIfNeeded.getClass()).getColumnDbType().ordinal()];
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
    /* loaded from: classes3.dex */
    static /* synthetic */ class C215841 {

        /* renamed from: a */
        static final /* synthetic */ int[] f66880a = new int[ColumnDbType.values().length];

        static {
            try {
                f66880a[ColumnDbType.INTEGER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f66880a[ColumnDbType.REAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f66880a[ColumnDbType.TEXT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f66880a[ColumnDbType.BLOB.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public Object[] getBindArgs() {
        List<KeyValue> list = this.f66879b;
        if (list == null) {
            return null;
        }
        Object[] objArr = new Object[list.size()];
        for (int i = 0; i < this.f66879b.size(); i++) {
            objArr[i] = ColumnUtils.convert2DbValueIfNeeded(this.f66879b.get(i).value);
        }
        return objArr;
    }

    public String[] getBindArgsAsStrArray() {
        List<KeyValue> list = this.f66879b;
        if (list == null) {
            return null;
        }
        String[] strArr = new String[list.size()];
        for (int i = 0; i < this.f66879b.size(); i++) {
            Object convert2DbValueIfNeeded = ColumnUtils.convert2DbValueIfNeeded(this.f66879b.get(i).value);
            strArr[i] = convert2DbValueIfNeeded == null ? null : convert2DbValueIfNeeded.toString();
        }
        return strArr;
    }
}
