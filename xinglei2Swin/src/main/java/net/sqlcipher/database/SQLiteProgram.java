package net.sqlcipher.database;

import android.util.Log;
import org.eclipse.jetty.http.HttpMethods;

public abstract class SQLiteProgram extends SQLiteClosable {
    private static final String TAG = "SQLiteProgram";
    boolean mClosed = false;
    private SQLiteCompiledSql mCompiledSql;
    @Deprecated
    protected SQLiteDatabase mDatabase;
    final String mSql;
    @Deprecated
    protected long nHandle = 0;
    @Deprecated
    protected long nStatement = 0;

    private final native void native_clear_bindings();

    @Deprecated
    protected void compile(String str, boolean z) {
    }

    protected final native void native_bind_blob(int i, byte[] bArr);

    protected final native void native_bind_double(int i, double d);

    protected final native void native_bind_long(int i, long j);

    protected final native void native_bind_null(int i);

    protected final native void native_bind_string(int i, String str);

    @Deprecated
    protected final native void native_compile(String str);

    @Deprecated
    protected final native void native_finalize();

    SQLiteProgram(SQLiteDatabase sQLiteDatabase, String str) {
        this.mDatabase = sQLiteDatabase;
        this.mSql = str.trim();
        sQLiteDatabase.acquireReference();
        sQLiteDatabase.addSQLiteClosable(this);
        this.nHandle = sQLiteDatabase.mNativeHandle;
        String substring = this.mSql.length() >= 6 ? this.mSql.substring(0, 6) : this.mSql;
        if (substring.equalsIgnoreCase("INSERT") || substring.equalsIgnoreCase("UPDATE") || substring.equalsIgnoreCase("REPLAC") || substring.equalsIgnoreCase(HttpMethods.DELETE) || substring.equalsIgnoreCase("SELECT")) {
            this.mCompiledSql = sQLiteDatabase.getCompiledStatementForSql(str);
            SQLiteCompiledSql sQLiteCompiledSql = this.mCompiledSql;
            String str2 = TAG;
            if (sQLiteCompiledSql == null) {
                this.mCompiledSql = new SQLiteCompiledSql(sQLiteDatabase, str);
                this.mCompiledSql.acquire();
                sQLiteDatabase.addToCompiledQueries(str, this.mCompiledSql);
                if (SQLiteDebug.DEBUG_ACTIVE_CURSOR_FINALIZATION != null) {
                    sQLiteDatabase = new StringBuilder();
                    sQLiteDatabase.append("Created DbObj (id#");
                    sQLiteDatabase.append(this.mCompiledSql.nStatement);
                    sQLiteDatabase.append(") for sql: ");
                    sQLiteDatabase.append(str);
                    Log.v(str2, sQLiteDatabase.toString());
                }
            } else if (!sQLiteCompiledSql.acquire()) {
                long j = this.mCompiledSql.nStatement;
                this.mCompiledSql = new SQLiteCompiledSql(sQLiteDatabase, str);
                if (SQLiteDebug.DEBUG_ACTIVE_CURSOR_FINALIZATION != null) {
                    sQLiteDatabase = new StringBuilder();
                    sQLiteDatabase.append("** possible bug ** Created NEW DbObj (id#");
                    sQLiteDatabase.append(this.mCompiledSql.nStatement);
                    sQLiteDatabase.append(") because the previously created DbObj (id#");
                    sQLiteDatabase.append(j);
                    sQLiteDatabase.append(") was not released for sql:");
                    sQLiteDatabase.append(str);
                    Log.v(str2, sQLiteDatabase.toString());
                }
            }
            this.nStatement = this.mCompiledSql.nStatement;
            return;
        }
        this.mCompiledSql = new SQLiteCompiledSql(sQLiteDatabase, str);
        this.nStatement = this.mCompiledSql.nStatement;
    }

    protected void onAllReferencesReleased() {
        releaseCompiledSqlIfNotInCache();
        this.mDatabase.releaseReference();
        this.mDatabase.removeSQLiteClosable(this);
    }

    protected void onAllReferencesReleasedFromContainer() {
        releaseCompiledSqlIfNotInCache();
        this.mDatabase.releaseReference();
    }

    private void releaseCompiledSqlIfNotInCache() {
        if (this.mCompiledSql != null) {
            synchronized (this.mDatabase.mCompiledQueries) {
                if (this.mDatabase.mCompiledQueries.containsValue(this.mCompiledSql)) {
                    this.mCompiledSql.release();
                } else {
                    this.mCompiledSql.releaseSqlStatement();
                    this.mCompiledSql = null;
                    this.nStatement = 0;
                }
            }
        }
    }

    public final long getUniqueId() {
        return this.nStatement;
    }

    String getSqlString() {
        return this.mSql;
    }

    public void bindNull(int i) {
        if (this.mClosed) {
            throw new IllegalStateException("program already closed");
        } else if (this.mDatabase.isOpen()) {
            acquireReference();
            try {
                native_bind_null(i);
            } finally {
                releaseReference();
            }
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("database ");
            stringBuilder.append(this.mDatabase.getPath());
            stringBuilder.append(" already closed");
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public void bindLong(int i, long j) {
        if (this.mClosed) {
            throw new IllegalStateException("program already closed");
        } else if (this.mDatabase.isOpen()) {
            acquireReference();
            try {
                native_bind_long(i, j);
            } finally {
                releaseReference();
            }
        } else {
            j = new StringBuilder();
            j.append("database ");
            j.append(this.mDatabase.getPath());
            j.append(" already closed");
            throw new IllegalStateException(j.toString());
        }
    }

    public void bindDouble(int i, double d) {
        if (this.mClosed) {
            throw new IllegalStateException("program already closed");
        } else if (this.mDatabase.isOpen()) {
            acquireReference();
            try {
                native_bind_double(i, d);
            } finally {
                releaseReference();
            }
        } else {
            d = new StringBuilder();
            d.append("database ");
            d.append(this.mDatabase.getPath());
            d.append(" already closed");
            throw new IllegalStateException(d.toString());
        }
    }

    public void bindString(int i, String str) {
        if (str == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("the bind value at index ");
            stringBuilder.append(i);
            stringBuilder.append(" is null");
            throw new IllegalArgumentException(stringBuilder.toString());
        } else if (this.mClosed) {
            throw new IllegalStateException("program already closed");
        } else if (this.mDatabase.isOpen()) {
            acquireReference();
            try {
                native_bind_string(i, str);
            } finally {
                releaseReference();
            }
        } else {
            str = new StringBuilder();
            str.append("database ");
            str.append(this.mDatabase.getPath());
            str.append(" already closed");
            throw new IllegalStateException(str.toString());
        }
    }

    public void bindBlob(int i, byte[] bArr) {
        if (bArr == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("the bind value at index ");
            stringBuilder.append(i);
            stringBuilder.append(" is null");
            throw new IllegalArgumentException(stringBuilder.toString());
        } else if (this.mClosed) {
            throw new IllegalStateException("program already closed");
        } else if (this.mDatabase.isOpen()) {
            acquireReference();
            try {
                native_bind_blob(i, bArr);
            } finally {
                releaseReference();
            }
        } else {
            bArr = new StringBuilder();
            bArr.append("database ");
            bArr.append(this.mDatabase.getPath());
            bArr.append(" already closed");
            throw new IllegalStateException(bArr.toString());
        }
    }

    public void clearBindings() {
        if (this.mClosed) {
            throw new IllegalStateException("program already closed");
        } else if (this.mDatabase.isOpen()) {
            acquireReference();
            try {
                native_clear_bindings();
            } finally {
                releaseReference();
            }
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("database ");
            stringBuilder.append(this.mDatabase.getPath());
            stringBuilder.append(" already closed");
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public void close() {
        if (!this.mClosed && this.mDatabase.isOpen()) {
            this.mDatabase.lock();
            try {
                releaseReference();
                this.mClosed = true;
            } finally {
                this.mDatabase.unlock();
            }
        }
    }
}
