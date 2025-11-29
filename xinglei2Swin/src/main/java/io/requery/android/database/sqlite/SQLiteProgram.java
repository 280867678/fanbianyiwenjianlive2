package io.requery.android.database.sqlite;

import androidx.core.os.CancellationSignal;
import androidx.sqlite.db.SupportSQLiteProgram;
import java.util.Arrays;

public abstract class SQLiteProgram extends SQLiteClosable implements SupportSQLiteProgram {
    private static final String[] EMPTY_STRING_ARRAY = new String[0];
    private final Object[] mBindArgs;
    private final String[] mColumnNames;
    private final SQLiteDatabase mDatabase;
    private final int mNumParameters;
    private final boolean mReadOnly;
    private final String mSql;

    SQLiteProgram(SQLiteDatabase sQLiteDatabase, String str, Object[] objArr, CancellationSignal cancellationSignal) {
        this.mDatabase = sQLiteDatabase;
        this.mSql = str.trim();
        str = SQLiteStatementType.getSqlStatementType(this.mSql);
        if (str == 4 || str == 5 || str == 6) {
            this.mReadOnly = false;
            this.mColumnNames = EMPTY_STRING_ARRAY;
            this.mNumParameters = 0;
        } else {
            boolean z = true;
            if (str != 1) {
                z = false;
            }
            str = new SQLiteStatementInfo();
            sQLiteDatabase.getThreadSession().prepare(this.mSql, sQLiteDatabase.getThreadDefaultConnectionFlags(z), cancellationSignal, str);
            this.mReadOnly = str.readOnly;
            this.mColumnNames = str.columnNames;
            this.mNumParameters = str.numParameters;
        }
        if (objArr != null) {
            if (objArr.length > this.mNumParameters) {
                str = new StringBuilder();
                str.append("Too many bind arguments.  ");
                str.append(objArr.length);
                str.append(" arguments were provided but the statement needs ");
                str.append(this.mNumParameters);
                str.append(" arguments.");
                throw new IllegalArgumentException(str.toString());
            }
        }
        sQLiteDatabase = this.mNumParameters;
        if (sQLiteDatabase != null) {
            this.mBindArgs = new Object[sQLiteDatabase];
            if (objArr != null) {
                System.arraycopy(objArr, 0, this.mBindArgs, 0, objArr.length);
                return;
            }
            return;
        }
        this.mBindArgs = null;
    }

    final SQLiteDatabase getDatabase() {
        return this.mDatabase;
    }

    final String getSql() {
        return this.mSql;
    }

    final Object[] getBindArgs() {
        return this.mBindArgs;
    }

    final String[] getColumnNames() {
        return this.mColumnNames;
    }

    protected final SQLiteSession getSession() {
        return this.mDatabase.getThreadSession();
    }

    protected final int getConnectionFlags() {
        return this.mDatabase.getThreadDefaultConnectionFlags(this.mReadOnly);
    }

    protected final void onCorruption() {
        this.mDatabase.onCorruption();
    }

    public void bindNull(int i) {
        bind(i, null);
    }

    public void bindLong(int i, long j) {
        bind(i, Long.valueOf(j));
    }

    public void bindDouble(int i, double d) {
        bind(i, Double.valueOf(d));
    }

    public void bindString(int i, String str) {
        if (str != null) {
            bind(i, str);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("the bind value at index ");
        stringBuilder.append(i);
        stringBuilder.append(" is null");
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public void bindBlob(int i, byte[] bArr) {
        if (bArr != null) {
            bind(i, bArr);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("the bind value at index ");
        stringBuilder.append(i);
        stringBuilder.append(" is null");
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public void bindObject(int i, Object obj) {
        if (obj == null) {
            bindNull(i);
            return;
        }
        if (!(obj instanceof Double)) {
            if (!(obj instanceof Float)) {
                if (obj instanceof Number) {
                    bindLong(i, ((Number) obj).longValue());
                    return;
                } else if (obj instanceof Boolean) {
                    if (((Boolean) obj).booleanValue() != null) {
                        bindLong(i, 1);
                        return;
                    } else {
                        bindLong(i, 0);
                        return;
                    }
                } else if (obj instanceof byte[]) {
                    bindBlob(i, (byte[]) obj);
                    return;
                } else {
                    bindString(i, obj.toString());
                    return;
                }
            }
        }
        bindDouble(i, ((Number) obj).doubleValue());
    }

    public void clearBindings() {
        Object[] objArr = this.mBindArgs;
        if (objArr != null) {
            Arrays.fill(objArr, null);
        }
    }

    public void bindAllArgsAsStrings(String[] strArr) {
        if (strArr != null) {
            for (int length = strArr.length; length != 0; length--) {
                bindString(length, strArr[length - 1]);
            }
        }
    }

    protected void onAllReferencesReleased() {
        clearBindings();
    }

    private void bind(int i, Object obj) {
        if (i < 1 || i > this.mNumParameters) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot bind argument at index ");
            stringBuilder.append(i);
            stringBuilder.append(" because the index is out of range.  The statement has ");
            stringBuilder.append(this.mNumParameters);
            stringBuilder.append(" parameters.");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        this.mBindArgs[i - 1] = obj;
    }
}
