package net.sqlcipher.database;

import android.content.Context;
import android.util.Log;
import java.io.File;
import net.sqlcipher.DatabaseErrorHandler;
import net.sqlcipher.DefaultDatabaseErrorHandler;
import net.sqlcipher.database.SQLiteDatabase.CursorFactory;

public abstract class SQLiteOpenHelper {
    private static final String TAG = "SQLiteOpenHelper";
    private final Context mContext;
    private SQLiteDatabase mDatabase;
    private boolean mDeferSetWriteAheadLoggingEnabled;
    private boolean mEnableWriteAheadLogging;
    private final DatabaseErrorHandler mErrorHandler;
    private final CursorFactory mFactory;
    private final SQLiteDatabaseHook mHook;
    private boolean mIsInitializing;
    private final String mName;
    private final int mNewVersion;

    public void onConfigure(SQLiteDatabase sQLiteDatabase) {
    }

    public abstract void onCreate(SQLiteDatabase sQLiteDatabase);

    public void onOpen(SQLiteDatabase sQLiteDatabase) {
    }

    public abstract void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2);

    public SQLiteOpenHelper(Context context, String str, CursorFactory cursorFactory, int i) {
        this(context, str, cursorFactory, i, null, new DefaultDatabaseErrorHandler());
    }

    public SQLiteOpenHelper(Context context, String str, CursorFactory cursorFactory, int i, SQLiteDatabaseHook sQLiteDatabaseHook) {
        this(context, str, cursorFactory, i, sQLiteDatabaseHook, new DefaultDatabaseErrorHandler());
    }

    public SQLiteOpenHelper(Context context, String str, CursorFactory cursorFactory, int i, SQLiteDatabaseHook sQLiteDatabaseHook, DatabaseErrorHandler databaseErrorHandler) {
        this.mDatabase = null;
        this.mIsInitializing = false;
        if (i < 1) {
            str = new StringBuilder();
            str.append("Version must be >= 1, was ");
            str.append(i);
            throw new IllegalArgumentException(str.toString());
        } else if (databaseErrorHandler != null) {
            this.mContext = context;
            this.mName = str;
            this.mFactory = cursorFactory;
            this.mNewVersion = i;
            this.mHook = sQLiteDatabaseHook;
            this.mErrorHandler = databaseErrorHandler;
        } else {
            throw new IllegalArgumentException("DatabaseErrorHandler param value can't be null.");
        }
    }

    public synchronized SQLiteDatabase getWritableDatabase(String str) {
        return getWritableDatabase(str == null ? null : str.toCharArray());
    }

    public synchronized SQLiteDatabase getWritableDatabase(char[] cArr) {
        return getWritableDatabase(cArr == null ? null : SQLiteDatabase.getBytes(cArr));
    }

    public synchronized net.sqlcipher.database.SQLiteDatabase getWritableDatabase(byte[] r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        monitor-enter(r6);
        r0 = r6.mDatabase;	 Catch:{ all -> 0x00cf }
        if (r0 == 0) goto L_0x0019;	 Catch:{ all -> 0x00cf }
    L_0x0005:
        r0 = r6.mDatabase;	 Catch:{ all -> 0x00cf }
        r0 = r0.isOpen();	 Catch:{ all -> 0x00cf }
        if (r0 == 0) goto L_0x0019;	 Catch:{ all -> 0x00cf }
    L_0x000d:
        r0 = r6.mDatabase;	 Catch:{ all -> 0x00cf }
        r0 = r0.isReadOnly();	 Catch:{ all -> 0x00cf }
        if (r0 != 0) goto L_0x0019;	 Catch:{ all -> 0x00cf }
    L_0x0015:
        r7 = r6.mDatabase;	 Catch:{ all -> 0x00cf }
        monitor-exit(r6);
        return r7;
    L_0x0019:
        r0 = r6.mIsInitializing;	 Catch:{ all -> 0x00cf }
        if (r0 != 0) goto L_0x00c7;	 Catch:{ all -> 0x00cf }
    L_0x001d:
        r0 = r6.mDatabase;	 Catch:{ all -> 0x00cf }
        if (r0 == 0) goto L_0x0026;	 Catch:{ all -> 0x00cf }
    L_0x0021:
        r0 = r6.mDatabase;	 Catch:{ all -> 0x00cf }
        r0.lock();	 Catch:{ all -> 0x00cf }
    L_0x0026:
        r0 = 1;
        r1 = 0;
        r2 = 0;
        r6.mIsInitializing = r0;	 Catch:{ all -> 0x00b5 }
        r0 = r6.mName;	 Catch:{ all -> 0x00b5 }
        if (r0 != 0) goto L_0x0037;	 Catch:{ all -> 0x00b5 }
    L_0x002f:
        r7 = "";	 Catch:{ all -> 0x00b5 }
        r7 = net.sqlcipher.database.SQLiteDatabase.create(r2, r7);	 Catch:{ all -> 0x00b5 }
    L_0x0035:
        r2 = r7;	 Catch:{ all -> 0x00b5 }
        goto L_0x0060;	 Catch:{ all -> 0x00b5 }
    L_0x0037:
        r0 = r6.mContext;	 Catch:{ all -> 0x00b5 }
        r3 = r6.mName;	 Catch:{ all -> 0x00b5 }
        r0 = r0.getDatabasePath(r3);	 Catch:{ all -> 0x00b5 }
        r0 = r0.getPath();	 Catch:{ all -> 0x00b5 }
        r3 = new java.io.File;	 Catch:{ all -> 0x00b5 }
        r3.<init>(r0);	 Catch:{ all -> 0x00b5 }
        r4 = r3.exists();	 Catch:{ all -> 0x00b5 }
        if (r4 != 0) goto L_0x0055;	 Catch:{ all -> 0x00b5 }
    L_0x004e:
        r3 = r3.getParentFile();	 Catch:{ all -> 0x00b5 }
        r3.mkdirs();	 Catch:{ all -> 0x00b5 }
    L_0x0055:
        r3 = r6.mFactory;	 Catch:{ all -> 0x00b5 }
        r4 = r6.mHook;	 Catch:{ all -> 0x00b5 }
        r5 = r6.mErrorHandler;	 Catch:{ all -> 0x00b5 }
        r7 = net.sqlcipher.database.SQLiteDatabase.openOrCreateDatabase(r0, r7, r3, r4, r5);	 Catch:{ all -> 0x00b5 }
        goto L_0x0035;	 Catch:{ all -> 0x00b5 }
    L_0x0060:
        r7 = r6.mDeferSetWriteAheadLoggingEnabled;	 Catch:{ all -> 0x00b5 }
        if (r7 == 0) goto L_0x006a;	 Catch:{ all -> 0x00b5 }
    L_0x0064:
        r7 = r2.enableWriteAheadLogging();	 Catch:{ all -> 0x00b5 }
        r6.mEnableWriteAheadLogging = r7;	 Catch:{ all -> 0x00b5 }
    L_0x006a:
        r6.onConfigure(r2);	 Catch:{ all -> 0x00b5 }
        r7 = r2.getVersion();	 Catch:{ all -> 0x00b5 }
        r0 = r6.mNewVersion;	 Catch:{ all -> 0x00b5 }
        if (r7 == r0) goto L_0x009e;	 Catch:{ all -> 0x00b5 }
    L_0x0075:
        r2.beginTransaction();	 Catch:{ all -> 0x00b5 }
        if (r7 != 0) goto L_0x007e;
    L_0x007a:
        r6.onCreate(r2);	 Catch:{ all -> 0x0099 }
        goto L_0x008d;	 Catch:{ all -> 0x0099 }
    L_0x007e:
        r0 = r6.mNewVersion;	 Catch:{ all -> 0x0099 }
        if (r7 <= r0) goto L_0x0088;	 Catch:{ all -> 0x0099 }
    L_0x0082:
        r0 = r6.mNewVersion;	 Catch:{ all -> 0x0099 }
        r6.onDowngrade(r2, r7, r0);	 Catch:{ all -> 0x0099 }
        goto L_0x008d;	 Catch:{ all -> 0x0099 }
    L_0x0088:
        r0 = r6.mNewVersion;	 Catch:{ all -> 0x0099 }
        r6.onUpgrade(r2, r7, r0);	 Catch:{ all -> 0x0099 }
    L_0x008d:
        r7 = r6.mNewVersion;	 Catch:{ all -> 0x0099 }
        r2.setVersion(r7);	 Catch:{ all -> 0x0099 }
        r2.setTransactionSuccessful();	 Catch:{ all -> 0x0099 }
        r2.endTransaction();	 Catch:{ all -> 0x00b5 }
        goto L_0x009e;	 Catch:{ all -> 0x00b5 }
    L_0x0099:
        r7 = move-exception;	 Catch:{ all -> 0x00b5 }
        r2.endTransaction();	 Catch:{ all -> 0x00b5 }
        throw r7;	 Catch:{ all -> 0x00b5 }
    L_0x009e:
        r6.onOpen(r2);	 Catch:{ all -> 0x00b5 }
        r6.mIsInitializing = r1;	 Catch:{ all -> 0x00cf }
        r7 = r6.mDatabase;	 Catch:{ all -> 0x00cf }
        if (r7 == 0) goto L_0x00b1;
    L_0x00a7:
        r7 = r6.mDatabase;	 Catch:{ Exception -> 0x00ac }
        r7.close();	 Catch:{ Exception -> 0x00ac }
    L_0x00ac:
        r7 = r6.mDatabase;	 Catch:{ all -> 0x00cf }
        r7.unlock();	 Catch:{ all -> 0x00cf }
    L_0x00b1:
        r6.mDatabase = r2;	 Catch:{ all -> 0x00cf }
        monitor-exit(r6);
        return r2;
    L_0x00b5:
        r7 = move-exception;
        r6.mIsInitializing = r1;	 Catch:{ all -> 0x00cf }
        r0 = r6.mDatabase;	 Catch:{ all -> 0x00cf }
        if (r0 == 0) goto L_0x00c1;	 Catch:{ all -> 0x00cf }
    L_0x00bc:
        r0 = r6.mDatabase;	 Catch:{ all -> 0x00cf }
        r0.unlock();	 Catch:{ all -> 0x00cf }
    L_0x00c1:
        if (r2 == 0) goto L_0x00c6;	 Catch:{ all -> 0x00cf }
    L_0x00c3:
        r2.close();	 Catch:{ all -> 0x00cf }
    L_0x00c6:
        throw r7;	 Catch:{ all -> 0x00cf }
    L_0x00c7:
        r7 = new java.lang.IllegalStateException;	 Catch:{ all -> 0x00cf }
        r0 = "getWritableDatabase called recursively";	 Catch:{ all -> 0x00cf }
        r7.<init>(r0);	 Catch:{ all -> 0x00cf }
        throw r7;	 Catch:{ all -> 0x00cf }
    L_0x00cf:
        r7 = move-exception;
        monitor-exit(r6);
        goto L_0x00d3;
    L_0x00d2:
        throw r7;
    L_0x00d3:
        goto L_0x00d2;
        */
        throw new UnsupportedOperationException("Method not decompiled: net.sqlcipher.database.SQLiteOpenHelper.getWritableDatabase(byte[]):net.sqlcipher.database.SQLiteDatabase");
    }

    public synchronized SQLiteDatabase getReadableDatabase(String str) {
        return getReadableDatabase(str == null ? null : str.toCharArray());
    }

    public synchronized SQLiteDatabase getReadableDatabase(char[] cArr) {
        return getReadableDatabase(cArr == null ? null : SQLiteDatabase.getBytes(cArr));
    }

    public synchronized SQLiteDatabase getReadableDatabase(byte[] bArr) {
        SQLiteDatabase sQLiteDatabase;
        if (this.mDatabase != null && this.mDatabase.isOpen()) {
            return this.mDatabase;
        } else if (this.mIsInitializing) {
            throw new IllegalStateException("getReadableDatabase called recursively");
        } else {
            try {
                bArr = getWritableDatabase(bArr);
                return bArr;
            } catch (Throwable e) {
                if (this.mName != null) {
                    String str = TAG;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Couldn't open ");
                    stringBuilder.append(this.mName);
                    stringBuilder.append(" for writing (will try read-only):");
                    Log.e(str, stringBuilder.toString(), e);
                    sQLiteDatabase = null;
                    this.mIsInitializing = true;
                    String path = this.mContext.getDatabasePath(this.mName).getPath();
                    File file = new File(path);
                    File file2 = new File(this.mContext.getDatabasePath(this.mName).getParent());
                    if (!file2.exists()) {
                        file2.mkdirs();
                    }
                    if (!file.exists()) {
                        this.mIsInitializing = false;
                        sQLiteDatabase = getWritableDatabase(bArr);
                        this.mIsInitializing = true;
                        sQLiteDatabase.close();
                    }
                    sQLiteDatabase = SQLiteDatabase.openDatabase(path, bArr, this.mFactory, 1, this.mHook, this.mErrorHandler);
                    StringBuilder stringBuilder2;
                    if (sQLiteDatabase.getVersion() == this.mNewVersion) {
                        onOpen(sQLiteDatabase);
                        bArr = TAG;
                        stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("Opened ");
                        stringBuilder2.append(this.mName);
                        stringBuilder2.append(" in read-only mode");
                        Log.w(bArr, stringBuilder2.toString());
                        this.mDatabase = sQLiteDatabase;
                        bArr = this.mDatabase;
                        return bArr;
                    }
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Can't upgrade read-only database from version ");
                    stringBuilder2.append(sQLiteDatabase.getVersion());
                    stringBuilder2.append(" to ");
                    stringBuilder2.append(this.mNewVersion);
                    stringBuilder2.append(": ");
                    stringBuilder2.append(path);
                    throw new SQLiteException(stringBuilder2.toString());
                }
                throw e;
            } finally {
                this.mIsInitializing = false;
                if (!(sQLiteDatabase == null || sQLiteDatabase == this.mDatabase)) {
                    sQLiteDatabase.close();
                }
            }
        }
    }

    public synchronized void close() {
        if (this.mIsInitializing) {
            throw new IllegalStateException("Closed during initialization");
        } else if (this.mDatabase != null && this.mDatabase.isOpen()) {
            this.mDatabase.close();
            this.mDatabase = null;
        }
    }

    public String getDatabaseName() {
        return this.mName;
    }

    public void setWriteAheadLoggingEnabled(boolean z) {
        synchronized (this) {
            if (this.mEnableWriteAheadLogging != z) {
                if (this.mDatabase == null || !this.mDatabase.isOpen() || this.mDatabase.isReadOnly()) {
                    this.mDeferSetWriteAheadLoggingEnabled = z;
                } else {
                    if (z) {
                        this.mDatabase.enableWriteAheadLogging();
                    } else {
                        this.mDatabase.disableWriteAheadLogging();
                    }
                    this.mEnableWriteAheadLogging = z;
                }
            }
        }
    }

    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Can't downgrade database from version ");
        stringBuilder.append(i);
        stringBuilder.append(" to ");
        stringBuilder.append(i2);
        throw new SQLiteException(stringBuilder.toString());
    }
}
