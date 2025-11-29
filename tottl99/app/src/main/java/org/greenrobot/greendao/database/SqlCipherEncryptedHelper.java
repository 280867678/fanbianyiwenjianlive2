package org.greenrobot.greendao.database;

import android.content.Context;
import net.sqlcipher.database.SQLiteDatabase;
import net.sqlcipher.database.SQLiteOpenHelper;

/* loaded from: classes2.dex */
class SqlCipherEncryptedHelper extends SQLiteOpenHelper {
    private final AbstractC7785b delegate;

    public SqlCipherEncryptedHelper(AbstractC7785b abstractC7785b, Context context, String str, int i, boolean z) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i);
        this.delegate = abstractC7785b;
        if (z) {
            SQLiteDatabase.loadLibs(context);
        }
    }

    private AbstractC7784a wrap(SQLiteDatabase sQLiteDatabase) {
        return new C7787d(sQLiteDatabase);
    }

    public AbstractC7784a getEncryptedReadableDb(String str) {
        return wrap(getReadableDatabase(str));
    }

    public AbstractC7784a getEncryptedReadableDb(char[] cArr) {
        return wrap(getReadableDatabase(cArr));
    }

    public AbstractC7784a getEncryptedWritableDb(String str) {
        return wrap(getWritableDatabase(str));
    }

    public AbstractC7784a getEncryptedWritableDb(char[] cArr) {
        return wrap(getWritableDatabase(cArr));
    }

    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        this.delegate.mo13759b(wrap(sQLiteDatabase));
    }

    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        this.delegate.mo26475d(wrap(sQLiteDatabase));
    }

    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        this.delegate.mo13758l(wrap(sQLiteDatabase), i, i2);
    }
}
