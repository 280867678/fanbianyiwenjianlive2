package io.requery.android.database.sqlite;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import io.requery.android.database.DatabaseErrorHandler;
import io.requery.android.database.sqlite.SQLiteDatabase.CursorFactory;

public abstract class SQLiteOpenHelper implements SupportSQLiteOpenHelper {
    private static final boolean DEBUG_STRICT_READONLY = false;
    private static final String TAG = SQLiteOpenHelper.class.getSimpleName();
    private final Context mContext;
    private SQLiteDatabase mDatabase;
    private boolean mEnableWriteAheadLogging;
    private final DatabaseErrorHandler mErrorHandler;
    private final CursorFactory mFactory;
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
        this(context, str, cursorFactory, i, null);
    }

    public SQLiteOpenHelper(Context context, String str, CursorFactory cursorFactory, int i, DatabaseErrorHandler databaseErrorHandler) {
        if (i >= 1) {
            this.mContext = context;
            this.mName = str;
            this.mFactory = cursorFactory;
            this.mNewVersion = i;
            this.mErrorHandler = databaseErrorHandler;
            return;
        }
        str = new StringBuilder();
        str.append("Version must be >= 1, was ");
        str.append(i);
        throw new IllegalArgumentException(str.toString());
    }

    public String getDatabaseName() {
        return this.mName;
    }

    public void setWriteAheadLoggingEnabled(boolean z) {
        synchronized (this) {
            if (this.mEnableWriteAheadLogging != z) {
                if (!(this.mDatabase == null || !this.mDatabase.isOpen() || this.mDatabase.isReadOnly())) {
                    if (z) {
                        this.mDatabase.enableWriteAheadLogging();
                    } else {
                        this.mDatabase.disableWriteAheadLogging();
                    }
                }
                this.mEnableWriteAheadLogging = z;
            }
        }
    }

    public SQLiteDatabase getWritableDatabase() {
        SQLiteDatabase databaseLocked;
        synchronized (this) {
            databaseLocked = getDatabaseLocked(true);
        }
        return databaseLocked;
    }

    public SQLiteDatabase getReadableDatabase() {
        SQLiteDatabase databaseLocked;
        synchronized (this) {
            databaseLocked = getDatabaseLocked(false);
        }
        return databaseLocked;
    }

    private SQLiteDatabase getDatabaseLocked(boolean z) {
        SQLiteDatabase sQLiteDatabase = this.mDatabase;
        if (sQLiteDatabase != null) {
            if (!sQLiteDatabase.isOpen()) {
                this.mDatabase = null;
            } else if (!(z && this.mDatabase.isReadOnly())) {
                return this.mDatabase;
            }
        }
        if (this.mIsInitializing) {
            throw new IllegalStateException("getDatabase called recursively");
        }
        SQLiteClosable sQLiteClosable = this.mDatabase;
        try {
            this.mIsInitializing = true;
            if (sQLiteClosable != null) {
                if (sQLiteClosable.isReadOnly()) {
                    sQLiteClosable.reopenReadWrite();
                }
            } else if (this.mName == null) {
                sQLiteClosable = SQLiteDatabase.create(null);
            } else {
                sQLiteClosable = SQLiteDatabase.openDatabase(createConfiguration(this.mContext.getDatabasePath(this.mName).getPath(), (this.mEnableWriteAheadLogging ? 536870912 : 0) | 6), this.mFactory, this.mErrorHandler);
            }
        } catch (Throwable e) {
            if (z) {
                throw e;
            } else {
                z = TAG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Couldn't open ");
                stringBuilder.append(this.mName);
                stringBuilder.append(" for writing (will try read-only):");
                Log.e(z, stringBuilder.toString(), e);
                sQLiteClosable = SQLiteDatabase.openDatabase(createConfiguration(this.mContext.getDatabasePath(this.mName).getPath(), 1), this.mFactory, this.mErrorHandler);
            }
        } catch (Throwable th) {
            this.mIsInitializing = false;
            if (!(sQLiteClosable == null || sQLiteClosable == this.mDatabase)) {
                sQLiteClosable.close();
            }
        }
        onConfigure(sQLiteClosable);
        z = sQLiteClosable.getVersion();
        if (z != this.mNewVersion) {
            if (sQLiteClosable.isReadOnly()) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Can't upgrade read-only database from version ");
                stringBuilder2.append(sQLiteClosable.getVersion());
                stringBuilder2.append(" to ");
                stringBuilder2.append(this.mNewVersion);
                stringBuilder2.append(": ");
                stringBuilder2.append(this.mName);
                throw new SQLiteException(stringBuilder2.toString());
            }
            sQLiteClosable.beginTransaction();
            if (!z) {
                onCreate(sQLiteClosable);
            } else if (z > this.mNewVersion) {
                onDowngrade(sQLiteClosable, z, this.mNewVersion);
            } else {
                onUpgrade(sQLiteClosable, z, this.mNewVersion);
            }
            sQLiteClosable.setVersion(this.mNewVersion);
            sQLiteClosable.setTransactionSuccessful();
            sQLiteClosable.endTransaction();
        }
        onOpen(sQLiteClosable);
        if (sQLiteClosable.isReadOnly()) {
            z = TAG;
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Opened ");
            stringBuilder2.append(this.mName);
            stringBuilder2.append(" in read-only mode");
            Log.w(z, stringBuilder2.toString());
        }
        this.mDatabase = sQLiteClosable;
        this.mIsInitializing = false;
        if (!(sQLiteClosable == null || sQLiteClosable == this.mDatabase)) {
            sQLiteClosable.close();
        }
        return sQLiteClosable;
    }

    public synchronized void close() {
        if (this.mIsInitializing) {
            throw new IllegalStateException("Closed during initialization");
        } else if (this.mDatabase != null && this.mDatabase.isOpen()) {
            this.mDatabase.close();
            this.mDatabase = null;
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

    protected SQLiteDatabaseConfiguration createConfiguration(String str, int i) {
        return new SQLiteDatabaseConfiguration(str, i);
    }
}
