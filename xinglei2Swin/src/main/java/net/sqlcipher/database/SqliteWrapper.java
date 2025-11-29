package net.sqlcipher.database;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.widget.Toast;
import net.sqlcipher.Cursor;

public final class SqliteWrapper {
    private static final String SQLITE_EXCEPTION_DETAIL_MESSAGE = "unable to open database file";
    private static final String TAG = "SqliteWrapper";

    private SqliteWrapper() {
    }

    private static boolean isLowMemory(SQLiteException sQLiteException) {
        return sQLiteException.getMessage().equals(SQLITE_EXCEPTION_DETAIL_MESSAGE);
    }

    public static void checkSQLiteException(Context context, SQLiteException sQLiteException) {
        if (isLowMemory(sQLiteException)) {
            Toast.makeText(context, sQLiteException.getMessage(), 0).show();
            return;
        }
        throw sQLiteException;
    }

    public static Cursor query(Context context, ContentResolver contentResolver, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        try {
            return (Cursor) contentResolver.query(uri, strArr, str, strArr2, str2);
        } catch (ContentResolver contentResolver2) {
            Log.e(TAG, "Catch a SQLiteException when query: ", contentResolver2);
            checkSQLiteException(context, contentResolver2);
            return null;
        }
    }

    public static boolean requery(Context context, android.database.Cursor cursor) {
        try {
            context = cursor.requery();
            return context;
        } catch (android.database.Cursor cursor2) {
            Log.e(TAG, "Catch a SQLiteException when requery: ", cursor2);
            checkSQLiteException(context, cursor2);
            return null;
        }
    }

    public static int update(Context context, ContentResolver contentResolver, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        try {
            context = contentResolver.update(uri, contentValues, str, strArr);
            return context;
        } catch (ContentResolver contentResolver2) {
            Log.e(TAG, "Catch a SQLiteException when update: ", contentResolver2);
            checkSQLiteException(context, contentResolver2);
            return -1;
        }
    }

    public static int delete(Context context, ContentResolver contentResolver, Uri uri, String str, String[] strArr) {
        try {
            context = contentResolver.delete(uri, str, strArr);
            return context;
        } catch (ContentResolver contentResolver2) {
            Log.e(TAG, "Catch a SQLiteException when delete: ", contentResolver2);
            checkSQLiteException(context, contentResolver2);
            return -1;
        }
    }

    public static Uri insert(Context context, ContentResolver contentResolver, Uri uri, ContentValues contentValues) {
        try {
            context = contentResolver.insert(uri, contentValues);
            return context;
        } catch (ContentResolver contentResolver2) {
            Log.e(TAG, "Catch a SQLiteException when insert: ", contentResolver2);
            checkSQLiteException(context, contentResolver2);
            return null;
        }
    }
}
