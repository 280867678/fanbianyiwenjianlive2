package org.greenrobot.greendao.database;

import android.content.Context;
import net.sqlcipher.database.SQLiteDatabase;
import net.sqlcipher.database.SQLiteOpenHelper;

/* loaded from: classes2.dex */
class SqlCipherEncryptedHelper extends SQLiteOpenHelper {
    private final AbstractC8189b delegate;

    public SqlCipherEncryptedHelper(AbstractC8189b abstractC8189b, Context context, String str, int i, boolean z) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i);
        this.delegate = abstractC8189b;
        if (z) {
            SQLiteDatabase.loadLibs(context);
        }
    }

    private AbstractC8188a wrap(SQLiteDatabase sQLiteDatabase) {
        return new C8191d(sQLiteDatabase);
    }

    public AbstractC8188a getEncryptedReadableDb(String str) {
        return wrap(getReadableDatabase(str));
    }

    public AbstractC8188a getEncryptedReadableDb(char[] cArr) {
        return wrap(getReadableDatabase(cArr));
    }

    public AbstractC8188a getEncryptedWritableDb(String str) {
        return wrap(getWritableDatabase(str));
    }

    public AbstractC8188a getEncryptedWritableDb(char[] cArr) {
        return wrap(getWritableDatabase(cArr));
    }

    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        this.delegate.mo122b(wrap(sQLiteDatabase));
    }

    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        this.delegate.m121d(wrap(sQLiteDatabase));
    }

    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        this.delegate.mo120n(wrap(sQLiteDatabase), i, i2);
    }
}
