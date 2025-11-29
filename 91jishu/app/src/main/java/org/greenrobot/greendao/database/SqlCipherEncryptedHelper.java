package org.greenrobot.greendao.database;

import android.content.Context;
import net.sqlcipher.database.SQLiteDatabase;
import net.sqlcipher.database.SQLiteOpenHelper;

/* loaded from: classes2.dex */
class SqlCipherEncryptedHelper extends SQLiteOpenHelper {
    private final AbstractC7813b delegate;

    public SqlCipherEncryptedHelper(AbstractC7813b abstractC7813b, Context context, String str, int i, boolean z) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i);
        this.delegate = abstractC7813b;
        if (z) {
            SQLiteDatabase.loadLibs(context);
        }
    }

    private AbstractC7812a wrap(SQLiteDatabase sQLiteDatabase) {
        return new C7815d(sQLiteDatabase);
    }

    public AbstractC7812a getEncryptedReadableDb(String str) {
        return wrap(getReadableDatabase(str));
    }

    public AbstractC7812a getEncryptedReadableDb(char[] cArr) {
        return wrap(getReadableDatabase(cArr));
    }

    public AbstractC7812a getEncryptedWritableDb(String str) {
        return wrap(getWritableDatabase(str));
    }

    public AbstractC7812a getEncryptedWritableDb(char[] cArr) {
        return wrap(getWritableDatabase(cArr));
    }

    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        this.delegate.mo122b(wrap(sQLiteDatabase));
    }

    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        this.delegate.m121d(wrap(sQLiteDatabase));
    }

    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        this.delegate.mo120l(wrap(sQLiteDatabase), i, i2);
    }
}
