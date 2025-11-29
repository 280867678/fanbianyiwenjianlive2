package net.sqlcipher.database;

import com.slzhibo.library.utils.ConstantUtils;
import net.sqlcipher.CursorWindow;

public class SQLiteQuery extends SQLiteProgram {
    private static final String TAG = "Cursor";
    private String[] mBindArgs;
    private Object[] mObjectBindArgs;
    private int mOffsetIndex;

    private final native int native_column_count();

    private final native String native_column_name(int i);

    private final native int native_fill_window(CursorWindow cursorWindow, int i, int i2, int i3, int i4, int i5);

    SQLiteQuery(SQLiteDatabase sQLiteDatabase, String str, int i, String[] strArr) {
        super(sQLiteDatabase, str);
        this.mOffsetIndex = i;
        this.mBindArgs = strArr;
    }

    SQLiteQuery(SQLiteDatabase sQLiteDatabase, String str, int i, Object[] objArr) {
        super(sQLiteDatabase, str);
        this.mOffsetIndex = i;
        this.mObjectBindArgs = objArr;
        sQLiteDatabase = this.mObjectBindArgs;
        this.mBindArgs = new String[(sQLiteDatabase != null ? sQLiteDatabase.length : null)];
    }

    int fillWindow(net.sqlcipher.CursorWindow r9, int r10, int r11) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r8 = this;
        android.os.SystemClock.uptimeMillis();
        r0 = r8.mDatabase;
        r0.lock();
        r8.acquireReference();	 Catch:{ all -> 0x005a }
        r9.acquireReference();	 Catch:{ IllegalStateException -> 0x0055, SQLiteDatabaseCorruptException -> 0x004a }
        r3 = r9.getStartPosition();	 Catch:{ IllegalStateException -> 0x0055, SQLiteDatabaseCorruptException -> 0x004a }
        r4 = r9.getRequiredPosition();	 Catch:{ IllegalStateException -> 0x0055, SQLiteDatabaseCorruptException -> 0x004a }
        r5 = r8.mOffsetIndex;	 Catch:{ IllegalStateException -> 0x0055, SQLiteDatabaseCorruptException -> 0x004a }
        r1 = r8;	 Catch:{ IllegalStateException -> 0x0055, SQLiteDatabaseCorruptException -> 0x004a }
        r2 = r9;	 Catch:{ IllegalStateException -> 0x0055, SQLiteDatabaseCorruptException -> 0x004a }
        r6 = r10;	 Catch:{ IllegalStateException -> 0x0055, SQLiteDatabaseCorruptException -> 0x004a }
        r7 = r11;	 Catch:{ IllegalStateException -> 0x0055, SQLiteDatabaseCorruptException -> 0x004a }
        r10 = r1.native_fill_window(r2, r3, r4, r5, r6, r7);	 Catch:{ IllegalStateException -> 0x0055, SQLiteDatabaseCorruptException -> 0x004a }
        r11 = net.sqlcipher.database.SQLiteDebug.DEBUG_SQL_STATEMENTS;	 Catch:{ IllegalStateException -> 0x0055, SQLiteDatabaseCorruptException -> 0x004a }
        if (r11 == 0) goto L_0x003c;	 Catch:{ IllegalStateException -> 0x0055, SQLiteDatabaseCorruptException -> 0x004a }
    L_0x0024:
        r11 = "Cursor";	 Catch:{ IllegalStateException -> 0x0055, SQLiteDatabaseCorruptException -> 0x004a }
        r0 = new java.lang.StringBuilder;	 Catch:{ IllegalStateException -> 0x0055, SQLiteDatabaseCorruptException -> 0x004a }
        r0.<init>();	 Catch:{ IllegalStateException -> 0x0055, SQLiteDatabaseCorruptException -> 0x004a }
        r1 = "fillWindow(): ";	 Catch:{ IllegalStateException -> 0x0055, SQLiteDatabaseCorruptException -> 0x004a }
        r0.append(r1);	 Catch:{ IllegalStateException -> 0x0055, SQLiteDatabaseCorruptException -> 0x004a }
        r1 = r8.mSql;	 Catch:{ IllegalStateException -> 0x0055, SQLiteDatabaseCorruptException -> 0x004a }
        r0.append(r1);	 Catch:{ IllegalStateException -> 0x0055, SQLiteDatabaseCorruptException -> 0x004a }
        r0 = r0.toString();	 Catch:{ IllegalStateException -> 0x0055, SQLiteDatabaseCorruptException -> 0x004a }
        android.util.Log.d(r11, r0);	 Catch:{ IllegalStateException -> 0x0055, SQLiteDatabaseCorruptException -> 0x004a }
    L_0x003c:
        r9.releaseReference();	 Catch:{ all -> 0x005a }
    L_0x003f:
        r8.releaseReference();
        r9 = r8.mDatabase;
        r9.unlock();
        return r10;
    L_0x0048:
        r10 = move-exception;
        goto L_0x0051;
    L_0x004a:
        r10 = move-exception;
        r11 = r8.mDatabase;	 Catch:{ all -> 0x0048 }
        r11.onCorruption();	 Catch:{ all -> 0x0048 }
        throw r10;	 Catch:{ all -> 0x0048 }
    L_0x0051:
        r9.releaseReference();	 Catch:{ all -> 0x005a }
        throw r10;	 Catch:{ all -> 0x005a }
    L_0x0055:
        r10 = 0;	 Catch:{ all -> 0x005a }
        r9.releaseReference();	 Catch:{ all -> 0x005a }
        goto L_0x003f;
    L_0x005a:
        r9 = move-exception;
        r8.releaseReference();
        r10 = r8.mDatabase;
        r10.unlock();
        goto L_0x0065;
    L_0x0064:
        throw r9;
    L_0x0065:
        goto L_0x0064;
        */
        throw new UnsupportedOperationException("Method not decompiled: net.sqlcipher.database.SQLiteQuery.fillWindow(net.sqlcipher.CursorWindow, int, int):int");
    }

    int columnCountLocked() {
        acquireReference();
        try {
            int native_column_count = native_column_count();
            return native_column_count;
        } finally {
            releaseReference();
        }
    }

    String columnNameLocked(int i) {
        acquireReference();
        try {
            i = native_column_name(i);
            return i;
        } finally {
            releaseReference();
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SQLiteQuery: ");
        stringBuilder.append(this.mSql);
        return stringBuilder.toString();
    }

    void requery() {
        String[] strArr = this.mBindArgs;
        if (strArr != null) {
            int length = strArr.length;
            int i = 0;
            try {
                if (this.mObjectBindArgs != null) {
                    bindArguments(this.mObjectBindArgs);
                    return;
                }
                int i2 = 0;
                while (i2 < length) {
                    int i3 = i2 + 1;
                    super.bindString(i3, this.mBindArgs[i2]);
                    i2 = i3;
                }
            } catch (Throwable e) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("mSql ");
                stringBuilder.append(this.mSql);
                StringBuilder stringBuilder2 = new StringBuilder(stringBuilder.toString());
                while (true) {
                    String str = ConstantUtils.PLACEHOLDER_STR_ONE;
                    if (i < length) {
                        stringBuilder2.append(str);
                        stringBuilder2.append(this.mBindArgs[i]);
                        i++;
                    } else {
                        stringBuilder2.append(str);
                        throw new IllegalStateException(stringBuilder2.toString(), e);
                    }
                }
            }
        }
    }

    public void bindNull(int i) {
        this.mBindArgs[i - 1] = null;
        if (!this.mClosed) {
            super.bindNull(i);
        }
    }

    public void bindLong(int i, long j) {
        this.mBindArgs[i - 1] = Long.toString(j);
        if (!this.mClosed) {
            super.bindLong(i, j);
        }
    }

    public void bindDouble(int i, double d) {
        this.mBindArgs[i - 1] = Double.toString(d);
        if (!this.mClosed) {
            super.bindDouble(i, d);
        }
    }

    public void bindString(int i, String str) {
        this.mBindArgs[i - 1] = str;
        if (!this.mClosed) {
            super.bindString(i, str);
        }
    }

    public void bindArguments(Object[] objArr) {
        if (objArr != null && objArr.length > 0) {
            for (int i = 0; i < objArr.length; i++) {
                Object obj = objArr[i];
                if (obj == null) {
                    bindNull(i + 1);
                } else if (obj instanceof Double) {
                    bindDouble(i + 1, ((Double) obj).doubleValue());
                } else if (obj instanceof Float) {
                    bindDouble(i + 1, Double.valueOf((double) ((Number) obj).floatValue()).doubleValue());
                } else if (obj instanceof Long) {
                    bindLong(i + 1, ((Long) obj).longValue());
                } else if (obj instanceof Integer) {
                    bindLong(i + 1, Long.valueOf((long) ((Number) obj).intValue()).longValue());
                } else if (obj instanceof Boolean) {
                    bindLong(i + 1, ((Boolean) obj).booleanValue() ? 1 : 0);
                } else if (obj instanceof byte[]) {
                    bindBlob(i + 1, (byte[]) obj);
                } else {
                    bindString(i + 1, obj.toString());
                }
            }
        }
    }
}
