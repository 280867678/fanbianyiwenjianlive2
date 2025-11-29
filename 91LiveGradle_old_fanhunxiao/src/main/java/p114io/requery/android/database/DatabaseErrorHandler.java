package p114io.requery.android.database;

import p114io.requery.android.database.sqlite.SQLiteDatabase;

/* renamed from: io.requery.android.database.DatabaseErrorHandler */
public interface DatabaseErrorHandler {
    void onCorruption(SQLiteDatabase sQLiteDatabase);
}
