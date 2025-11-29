package io.requery.android.database.sqlite;

import android.database.Cursor;
import androidx.core.os.CancellationSignal;
import io.requery.android.database.sqlite.SQLiteDatabase.CursorFactory;

public final class SQLiteDirectCursorDriver implements SQLiteCursorDriver {
    private final CancellationSignal mCancellationSignal;
    private final SQLiteDatabase mDatabase;
    private final String mEditTable;
    private SQLiteQuery mQuery;
    private final String mSql;

    public void cursorClosed() {
    }

    public void cursorDeactivated() {
    }

    public void cursorRequeried(Cursor cursor) {
    }

    public SQLiteDirectCursorDriver(SQLiteDatabase sQLiteDatabase, String str, String str2, CancellationSignal cancellationSignal) {
        this.mDatabase = sQLiteDatabase;
        this.mEditTable = str2;
        this.mSql = str;
        this.mCancellationSignal = cancellationSignal;
    }

    public Cursor query(CursorFactory cursorFactory, Object[] objArr) {
        SQLiteClosable sQLiteQuery = new SQLiteQuery(this.mDatabase, this.mSql, objArr, this.mCancellationSignal);
        if (cursorFactory == null) {
            try {
                cursorFactory = new SQLiteCursor(this, this.mEditTable, sQLiteQuery);
            } catch (CursorFactory cursorFactory2) {
                sQLiteQuery.close();
                throw cursorFactory2;
            }
        }
        cursorFactory2 = cursorFactory2.newCursor(this.mDatabase, this, this.mEditTable, sQLiteQuery);
        this.mQuery = sQLiteQuery;
        return cursorFactory2;
    }

    public void setBindArguments(String[] strArr) {
        this.mQuery.bindAllArgsAsStrings(strArr);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SQLiteDirectCursorDriver: ");
        stringBuilder.append(this.mSql);
        return stringBuilder.toString();
    }
}
