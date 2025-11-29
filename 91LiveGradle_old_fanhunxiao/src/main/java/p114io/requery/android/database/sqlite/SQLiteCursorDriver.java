package p114io.requery.android.database.sqlite;

import android.database.Cursor;
import p114io.requery.android.database.sqlite.SQLiteDatabase;

/* renamed from: io.requery.android.database.sqlite.SQLiteCursorDriver */
public interface SQLiteCursorDriver {
    void cursorClosed();

    void cursorDeactivated();

    void cursorRequeried(Cursor cursor);

    Cursor query(SQLiteDatabase.CursorFactory cursorFactory, Object[] objArr);

    void setBindArguments(String[] strArr);
}
