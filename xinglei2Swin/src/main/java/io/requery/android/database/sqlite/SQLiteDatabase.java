package io.requery.android.database.sqlite;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal.OnCancelListener;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.EventLog;
import android.util.Log;
import android.util.Printer;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.os.CancellationSignal;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteQuery;
import io.requery.android.database.DatabaseErrorHandler;
import io.requery.android.database.DefaultDatabaseErrorHandler;
import io.requery.android.database.sqlite.SQLiteDebug.DbStats;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.WeakHashMap;

@SuppressLint({"ShiftFlags"})
public final class SQLiteDatabase extends SQLiteClosable implements SupportSQLiteDatabase {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int CONFLICT_ABORT = 2;
    public static final int CONFLICT_FAIL = 3;
    public static final int CONFLICT_IGNORE = 4;
    public static final int CONFLICT_NONE = 0;
    public static final int CONFLICT_REPLACE = 5;
    public static final int CONFLICT_ROLLBACK = 1;
    private static final String[] CONFLICT_VALUES = new String[]{"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};
    public static final int CREATE_IF_NECESSARY = 6;
    public static final int ENABLE_WRITE_AHEAD_LOGGING = 536870912;
    private static final int EVENT_DB_CORRUPT = 75004;
    public static final int MAX_SQL_CACHE_SIZE = 100;
    public static final int OPEN_CREATE = 4;
    public static final int OPEN_FULLMUTEX = 65536;
    public static final int OPEN_NOMUTEX = 32768;
    public static final int OPEN_PRIVATECACHE = 262144;
    public static final int OPEN_READONLY = 1;
    public static final int OPEN_READWRITE = 2;
    public static final int OPEN_SHAREDCACHE = 131072;
    public static final int OPEN_URI = 64;
    private static final String TAG = "SQLiteDatabase";
    private static final WeakHashMap<SQLiteDatabase, Object> sActiveDatabases = new WeakHashMap();
    private final CloseGuard mCloseGuardLocked = CloseGuard.get();
    private final SQLiteDatabaseConfiguration mConfigurationLocked;
    private SQLiteConnectionPool mConnectionPoolLocked;
    private final CursorFactory mCursorFactory;
    private final DatabaseErrorHandler mErrorHandler;
    private final Object mLock = new Object();
    private final ThreadLocal<SQLiteSession> mThreadSession = new ThreadLocal<SQLiteSession>() {
        protected SQLiteSession initialValue() {
            return SQLiteDatabase.this.createSession();
        }
    };

    public interface CursorFactory {
        Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery);
    }

    @Deprecated
    public interface CustomFunction {
        String callback(String[] strArr);
    }

    public interface Function {
        public static final int FLAG_DETERMINISTIC = 2048;

        public interface Args {
            byte[] getBlob(int i);

            double getDouble(int i);

            int getInt(int i);

            long getLong(int i);

            String getString(int i);
        }

        public interface Result {
            void set(double d);

            void set(int i);

            void set(long j);

            void set(String str);

            void set(byte[] bArr);

            void setError(String str);

            void setNull();
        }

        void callback(Args args, Result result);
    }

    static {
        Class cls = SQLiteDatabase.class;
        System.loadLibrary("sqlite3x");
    }

    private SQLiteDatabase(SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration, CursorFactory cursorFactory, DatabaseErrorHandler databaseErrorHandler) {
        this.mCursorFactory = cursorFactory;
        if (databaseErrorHandler == null) {
            databaseErrorHandler = new DefaultDatabaseErrorHandler();
        }
        this.mErrorHandler = databaseErrorHandler;
        this.mConfigurationLocked = sQLiteDatabaseConfiguration;
    }

    protected void finalize() throws Throwable {
        try {
            dispose(true);
        } finally {
            super.finalize();
        }
    }

    protected void onAllReferencesReleased() {
        dispose(false);
    }

    private void dispose(boolean z) {
        synchronized (this.mLock) {
            if (this.mCloseGuardLocked != null) {
                if (z) {
                    this.mCloseGuardLocked.warnIfOpen();
                }
                this.mCloseGuardLocked.close();
            }
            SQLiteConnectionPool sQLiteConnectionPool = this.mConnectionPoolLocked;
            this.mConnectionPoolLocked = null;
        }
        if (!z) {
            synchronized (sActiveDatabases) {
                sActiveDatabases.remove(this);
            }
            if (sQLiteConnectionPool != null) {
                sQLiteConnectionPool.close();
            }
        }
    }

    public static int releaseMemory() {
        return SQLiteGlobal.releaseMemory();
    }

    String getLabel() {
        String str;
        synchronized (this.mLock) {
            str = this.mConfigurationLocked.label;
        }
        return str;
    }

    void onCorruption() {
        EventLog.writeEvent(EVENT_DB_CORRUPT, getLabel());
        this.mErrorHandler.onCorruption(this);
    }

    SQLiteSession getThreadSession() {
        return (SQLiteSession) this.mThreadSession.get();
    }

    SQLiteSession createSession() {
        SQLiteConnectionPool sQLiteConnectionPool;
        synchronized (this.mLock) {
            throwIfNotOpenLocked();
            sQLiteConnectionPool = this.mConnectionPoolLocked;
        }
        return new SQLiteSession(sQLiteConnectionPool);
    }

    int getThreadDefaultConnectionFlags(boolean z) {
        z = z ? true : true;
        return isMainThread() ? z | 4 : z;
    }

    private static boolean isMainThread() {
        Looper myLooper = Looper.myLooper();
        return myLooper != null && myLooper == Looper.getMainLooper();
    }

    public void beginTransaction() {
        beginTransaction(null, 2);
    }

    public void beginTransactionNonExclusive() {
        beginTransaction(null, 1);
    }

    public void beginTransactionDeferred() {
        beginTransaction(null, 0);
    }

    public void beginTransactionWithListenerDeferred(SQLiteTransactionListener sQLiteTransactionListener) {
        beginTransaction(sQLiteTransactionListener, 0);
    }

    public void beginTransactionWithListener(SQLiteTransactionListener sQLiteTransactionListener) {
        beginTransaction(sQLiteTransactionListener, 2);
    }

    public void beginTransactionWithListenerNonExclusive(SQLiteTransactionListener sQLiteTransactionListener) {
        beginTransaction(sQLiteTransactionListener, 1);
    }

    private void beginTransaction(SQLiteTransactionListener sQLiteTransactionListener, int i) {
        acquireReference();
        try {
            getThreadSession().beginTransaction(i, sQLiteTransactionListener, getThreadDefaultConnectionFlags(false), null);
        } finally {
            releaseReference();
        }
    }

    public void endTransaction() {
        acquireReference();
        try {
            getThreadSession().endTransaction(null);
        } finally {
            releaseReference();
        }
    }

    public void setTransactionSuccessful() {
        acquireReference();
        try {
            getThreadSession().setTransactionSuccessful();
        } finally {
            releaseReference();
        }
    }

    public boolean inTransaction() {
        acquireReference();
        try {
            boolean hasTransaction = getThreadSession().hasTransaction();
            return hasTransaction;
        } finally {
            releaseReference();
        }
    }

    public boolean isDbLockedByCurrentThread() {
        acquireReference();
        try {
            boolean hasConnection = getThreadSession().hasConnection();
            return hasConnection;
        } finally {
            releaseReference();
        }
    }

    public boolean yieldIfContendedSafely() {
        return yieldIfContendedHelper(true, -1);
    }

    public boolean yieldIfContendedSafely(long j) {
        return yieldIfContendedHelper(true, j);
    }

    private boolean yieldIfContendedHelper(boolean z, long j) {
        acquireReference();
        try {
            z = getThreadSession().yieldTransaction(j, z, null);
            return z;
        } finally {
            releaseReference();
        }
    }

    public static SQLiteDatabase openDatabase(String str, CursorFactory cursorFactory, int i) {
        return openDatabase(str, cursorFactory, i, null);
    }

    public static SQLiteDatabase openDatabase(String str, CursorFactory cursorFactory, int i, DatabaseErrorHandler databaseErrorHandler) {
        str = new SQLiteDatabase(new SQLiteDatabaseConfiguration(str, i), cursorFactory, databaseErrorHandler);
        str.open();
        return str;
    }

    public static SQLiteDatabase openDatabase(SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration, CursorFactory cursorFactory, DatabaseErrorHandler databaseErrorHandler) {
        SQLiteDatabase sQLiteDatabase = new SQLiteDatabase(sQLiteDatabaseConfiguration, cursorFactory, databaseErrorHandler);
        sQLiteDatabase.open();
        return sQLiteDatabase;
    }

    public static SQLiteDatabase openOrCreateDatabase(File file, CursorFactory cursorFactory) {
        return openOrCreateDatabase(file.getPath(), cursorFactory);
    }

    public static SQLiteDatabase openOrCreateDatabase(String str, CursorFactory cursorFactory) {
        return openDatabase(str, cursorFactory, 6, null);
    }

    public static SQLiteDatabase openOrCreateDatabase(String str, CursorFactory cursorFactory, DatabaseErrorHandler databaseErrorHandler) {
        return openDatabase(str, cursorFactory, 6, databaseErrorHandler);
    }

    public static boolean deleteDatabase(File file) {
        if (file != null) {
            boolean delete = file.delete();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(file.getPath());
            stringBuilder.append("-journal");
            int delete2 = delete | new File(stringBuilder.toString()).delete();
            stringBuilder = new StringBuilder();
            stringBuilder.append(file.getPath());
            stringBuilder.append("-shm");
            delete2 |= new File(stringBuilder.toString()).delete();
            stringBuilder = new StringBuilder();
            stringBuilder.append(file.getPath());
            stringBuilder.append("-wal");
            delete = delete2 | new File(stringBuilder.toString()).delete();
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(file.getName());
                stringBuilder.append("-mj");
                file = stringBuilder.toString();
                file = parentFile.listFiles(new FileFilter() {
                    public boolean accept(File file) {
                        return file.getName().startsWith(file);
                    }
                });
                for (File delete3 : file) {
                    delete |= delete3.delete();
                }
            }
            return delete;
        }
        throw new IllegalArgumentException("file must not be null");
    }

    public void reopenReadWrite() {
        synchronized (this.mLock) {
            throwIfNotOpenLocked();
            if (isReadOnlyLocked()) {
                int i = this.mConfigurationLocked.openFlags;
                this.mConfigurationLocked.openFlags &= -2;
                try {
                    this.mConnectionPoolLocked.reconfigure(this.mConfigurationLocked);
                    return;
                } catch (RuntimeException e) {
                    this.mConfigurationLocked.openFlags = i;
                    throw e;
                }
            }
        }
    }

    private void open() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r3 = this;
        r0 = r3.mConfigurationLocked;	 Catch:{ SQLiteException -> 0x0022 }
        r0 = r0.isInMemoryDb();	 Catch:{ SQLiteException -> 0x0022 }
        if (r0 != 0) goto L_0x0017;	 Catch:{ SQLiteException -> 0x0022 }
    L_0x0008:
        r0 = r3.mConfigurationLocked;	 Catch:{ SQLiteException -> 0x0022 }
        r0 = r0.openFlags;	 Catch:{ SQLiteException -> 0x0022 }
        r0 = r0 & 4;	 Catch:{ SQLiteException -> 0x0022 }
        if (r0 == 0) goto L_0x0017;	 Catch:{ SQLiteException -> 0x0022 }
    L_0x0010:
        r0 = r3.mConfigurationLocked;	 Catch:{ SQLiteException -> 0x0022 }
        r0 = r0.path;	 Catch:{ SQLiteException -> 0x0022 }
        ensureFile(r0);	 Catch:{ SQLiteException -> 0x0022 }
    L_0x0017:
        r3.openInner();	 Catch:{ SQLiteDatabaseCorruptException -> 0x001b }
        goto L_0x0021;
    L_0x001b:
        r3.onCorruption();	 Catch:{ SQLiteException -> 0x0022 }
        r3.openInner();	 Catch:{ SQLiteException -> 0x0022 }
    L_0x0021:
        return;
    L_0x0022:
        r0 = move-exception;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Failed to open database '";
        r1.append(r2);
        r2 = r3.getLabel();
        r1.append(r2);
        r2 = "'.";
        r1.append(r2);
        r1 = r1.toString();
        r2 = "SQLiteDatabase";
        android.util.Log.e(r2, r1, r0);
        r3.close();
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.requery.android.database.sqlite.SQLiteDatabase.open():void");
    }

    private static void ensureFile(String str) {
        String str2 = TAG;
        File file = new File(str);
        if (file.exists() == null) {
            try {
                if (file.getParentFile().mkdirs() == null) {
                    str = new StringBuilder();
                    str.append("Couldn't mkdirs ");
                    str.append(file);
                    Log.e(str2, str.toString());
                }
                if (file.createNewFile() == null) {
                    str = new StringBuilder();
                    str.append("Couldn't create ");
                    str.append(file);
                    Log.e(str2, str.toString());
                }
            } catch (String str3) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Couldn't ensure file ");
                stringBuilder.append(file);
                Log.e(str2, stringBuilder.toString(), str3);
            }
        }
    }

    private void openInner() {
        synchronized (this.mLock) {
            this.mConnectionPoolLocked = SQLiteConnectionPool.open(this.mConfigurationLocked);
            this.mCloseGuardLocked.open("close");
        }
        synchronized (sActiveDatabases) {
            sActiveDatabases.put(this, null);
        }
    }

    public static SQLiteDatabase create(CursorFactory cursorFactory) {
        return openDatabase(":memory:", cursorFactory, 6);
    }

    @Deprecated
    public void addCustomFunction(String str, int i, CustomFunction customFunction) {
        SQLiteCustomFunction sQLiteCustomFunction = new SQLiteCustomFunction(str, i, customFunction);
        synchronized (this.mLock) {
            throwIfNotOpenLocked();
            this.mConfigurationLocked.customFunctions.add(sQLiteCustomFunction);
            try {
                this.mConnectionPoolLocked.reconfigure(this.mConfigurationLocked);
            } catch (int i2) {
                this.mConfigurationLocked.customFunctions.remove(sQLiteCustomFunction);
                throw i2;
            }
        }
    }

    public void addFunction(String str, int i, Function function) {
        addFunction(str, i, function, 0);
    }

    public void addFunction(String str, int i, Function function, int i2) {
        SQLiteFunction sQLiteFunction = new SQLiteFunction(str, i, function, i2);
        synchronized (this.mLock) {
            throwIfNotOpenLocked();
            this.mConfigurationLocked.functions.add(sQLiteFunction);
            try {
                this.mConnectionPoolLocked.reconfigure(this.mConfigurationLocked);
            } catch (int i3) {
                this.mConfigurationLocked.functions.remove(sQLiteFunction);
                throw i3;
            }
        }
    }

    public int getVersion() {
        return Long.valueOf(longForQuery("PRAGMA user_version;", null)).intValue();
    }

    public void setVersion(int i) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PRAGMA user_version = ");
        stringBuilder.append(i);
        execSQL(stringBuilder.toString());
    }

    public long getMaximumSize() {
        return longForQuery("PRAGMA max_page_count;", null) * getPageSize();
    }

    public long setMaximumSize(long j) {
        long pageSize = getPageSize();
        long j2 = j / pageSize;
        if (j % pageSize != 0) {
            j2++;
        }
        j = new StringBuilder();
        j.append("PRAGMA max_page_count = ");
        j.append(j2);
        return longForQuery(j.toString(), null) * pageSize;
    }

    public long getPageSize() {
        return longForQuery("PRAGMA page_size;", null);
    }

    public void setPageSize(long j) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PRAGMA page_size = ");
        stringBuilder.append(j);
        execSQL(stringBuilder.toString());
    }

    public static String findEditTable(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalStateException("Invalid tables");
        }
        int indexOf = str.indexOf(32);
        int indexOf2 = str.indexOf(44);
        if (indexOf > 0 && (indexOf < indexOf2 || indexOf2 < 0)) {
            return str.substring(0, indexOf);
        }
        if (indexOf2 > 0 && (indexOf2 < indexOf || indexOf < 0)) {
            str = str.substring(0, indexOf2);
        }
        return str;
    }

    public SQLiteStatement compileStatement(String str) throws SQLException {
        acquireReference();
        try {
            SQLiteStatement sQLiteStatement = new SQLiteStatement(this, str, null);
            return sQLiteStatement;
        } finally {
            releaseReference();
        }
    }

    public Cursor query(boolean z, String str, String[] strArr, String str2, Object[] objArr, String str3, String str4, String str5, String str6) {
        return queryWithFactory(null, z, str, strArr, str2, objArr, str3, str4, str5, str6, null);
    }

    public Cursor query(boolean z, String str, String[] strArr, String str2, Object[] objArr, String str3, String str4, String str5, String str6, CancellationSignal cancellationSignal) {
        return queryWithFactory(null, z, str, strArr, str2, objArr, str3, str4, str5, str6, cancellationSignal);
    }

    public Cursor queryWithFactory(CursorFactory cursorFactory, boolean z, String str, String[] strArr, String str2, Object[] objArr, String str3, String str4, String str5, String str6) {
        return queryWithFactory(cursorFactory, z, str, strArr, str2, objArr, str3, str4, str5, str6, null);
    }

    public Cursor queryWithFactory(CursorFactory cursorFactory, boolean z, String str, String[] strArr, String str2, Object[] objArr, String str3, String str4, String str5, String str6, CancellationSignal cancellationSignal) {
        acquireReference();
        try {
            Cursor rawQueryWithFactory = rawQueryWithFactory(cursorFactory, SQLiteQueryBuilder.buildQueryString(z, str, strArr, str2, str3, str4, str5, str6), objArr, findEditTable(str), cancellationSignal);
            return rawQueryWithFactory;
        } finally {
            releaseReference();
        }
    }

    public Cursor query(String str, String[] strArr, String str2, Object[] objArr, String str3, String str4, String str5) {
        return query(false, str, strArr, str2, objArr, str3, str4, str5, null);
    }

    public Cursor query(String str, String[] strArr, String str2, Object[] objArr, String str3, String str4, String str5, String str6) {
        return query(false, str, strArr, str2, objArr, str3, str4, str5, str6);
    }

    public Cursor query(String str) {
        return rawQueryWithFactory(null, str, null, null, null);
    }

    public Cursor query(String str, Object[] objArr) {
        return rawQueryWithFactory(null, str, objArr, null, null);
    }

    public Cursor query(SupportSQLiteQuery supportSQLiteQuery) {
        return query(supportSQLiteQuery, null);
    }

    @RequiresApi(api = 16)
    public Cursor query(SupportSQLiteQuery supportSQLiteQuery, android.os.CancellationSignal cancellationSignal) {
        final CancellationSignal cancellationSignal2 = new CancellationSignal();
        cancellationSignal.setOnCancelListener(new OnCancelListener() {
            public void onCancel() {
                cancellationSignal2.cancel();
            }
        });
        return query(supportSQLiteQuery, cancellationSignal2);
    }

    public Cursor query(final SupportSQLiteQuery supportSQLiteQuery, CancellationSignal cancellationSignal) {
        return rawQueryWithFactory(new CursorFactory() {
            public Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                supportSQLiteQuery.bindTo(sQLiteQuery);
                return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, supportSQLiteQuery.getSql(), new String[null], null, cancellationSignal);
    }

    public Cursor rawQuery(String str, Object[] objArr) {
        return rawQueryWithFactory(null, str, objArr, null, null);
    }

    public Cursor rawQuery(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        return rawQueryWithFactory(null, str, objArr, null, cancellationSignal);
    }

    public Cursor rawQueryWithFactory(CursorFactory cursorFactory, String str, Object[] objArr, String str2) {
        return rawQueryWithFactory(cursorFactory, str, objArr, str2, null);
    }

    public Cursor rawQueryWithFactory(CursorFactory cursorFactory, String str, Object[] objArr, String str2, CancellationSignal cancellationSignal) {
        acquireReference();
        try {
            SQLiteCursorDriver sQLiteDirectCursorDriver = new SQLiteDirectCursorDriver(this, str, str2, cancellationSignal);
            if (cursorFactory == null) {
                cursorFactory = this.mCursorFactory;
            }
            cursorFactory = sQLiteDirectCursorDriver.query(cursorFactory, objArr);
            return cursorFactory;
        } finally {
            releaseReference();
        }
    }

    public long insert(String str, String str2, ContentValues contentValues) {
        try {
            return insertWithOnConflict(str, str2, contentValues, 0);
        } catch (String str3) {
            str2 = new StringBuilder();
            str2.append("Error inserting ");
            str2.append(contentValues);
            Log.e(TAG, str2.toString(), str3);
            return -1;
        }
    }

    public long insertOrThrow(String str, String str2, ContentValues contentValues) throws SQLException {
        return insertWithOnConflict(str, str2, contentValues, 0);
    }

    public long replace(String str, String str2, ContentValues contentValues) {
        try {
            return insertWithOnConflict(str, str2, contentValues, 5);
        } catch (String str3) {
            str2 = new StringBuilder();
            str2.append("Error inserting ");
            str2.append(contentValues);
            Log.e(TAG, str2.toString(), str3);
            return -1;
        }
    }

    public long replaceOrThrow(String str, String str2, ContentValues contentValues) throws SQLException {
        return insertWithOnConflict(str, str2, contentValues, 5);
    }

    public long insert(String str, int i, ContentValues contentValues) throws SQLException {
        return insertWithOnConflict(str, null, contentValues, i);
    }

    public long insertWithOnConflict(String str, String str2, ContentValues contentValues, int i) {
        acquireReference();
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("INSERT");
            stringBuilder.append(CONFLICT_VALUES[i]);
            stringBuilder.append(" INTO ");
            stringBuilder.append(str);
            stringBuilder.append('(');
            str = null;
            i = 0;
            int size = (contentValues == null || contentValues.size() <= 0) ? 0 : contentValues.size();
            if (size > 0) {
                str = new Object[size];
                contentValues = null;
                for (Entry entry : contentValues.valueSet()) {
                    stringBuilder.append(contentValues > null ? "," : "");
                    stringBuilder.append((String) entry.getKey());
                    int i2 = contentValues + 1;
                    str[contentValues] = entry.getValue();
                    contentValues = i2;
                }
                stringBuilder.append(')');
                stringBuilder.append(" VALUES (");
                while (i < size) {
                    stringBuilder.append(i > 0 ? ",?" : "?");
                    i++;
                }
            } else {
                contentValues = new StringBuilder();
                contentValues.append(str2);
                contentValues.append(") VALUES (NULL");
                stringBuilder.append(contentValues.toString());
            }
            stringBuilder.append(')');
            str2 = new SQLiteStatement(this, stringBuilder.toString(), str);
            contentValues = str2.executeInsert();
            str2.close();
            releaseReference();
            return contentValues;
        } catch (Throwable th) {
            releaseReference();
        }
    }

    public int delete(String str, String str2, String[] strArr) {
        acquireReference();
        SQLiteClosable sQLiteStatement;
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("DELETE FROM ");
            stringBuilder.append(str);
            if (TextUtils.isEmpty(str2) == null) {
                str = new StringBuilder();
                str.append(" WHERE ");
                str.append(str2);
                str = str.toString();
            } else {
                str = "";
            }
            stringBuilder.append(str);
            sQLiteStatement = new SQLiteStatement(this, stringBuilder.toString(), strArr);
            str = sQLiteStatement.executeUpdateDelete();
            sQLiteStatement.close();
            releaseReference();
            return str;
        } catch (Throwable th) {
            releaseReference();
        }
    }

    public int delete(String str, String str2, Object[] objArr) {
        acquireReference();
        SQLiteClosable sQLiteStatement;
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("DELETE FROM ");
            stringBuilder.append(str);
            if (TextUtils.isEmpty(str2) == null) {
                str = new StringBuilder();
                str.append(" WHERE ");
                str.append(str2);
                str = str.toString();
            } else {
                str = "";
            }
            stringBuilder.append(str);
            sQLiteStatement = new SQLiteStatement(this, stringBuilder.toString(), objArr);
            str = sQLiteStatement.executeUpdateDelete();
            sQLiteStatement.close();
            releaseReference();
            return str;
        } catch (Throwable th) {
            releaseReference();
        }
    }

    public int update(String str, ContentValues contentValues, String str2, String[] strArr) {
        return updateWithOnConflict(str, contentValues, str2, strArr, 0);
    }

    public int update(String str, int i, ContentValues contentValues, String str2, Object[] objArr) {
        if (contentValues == null || contentValues.size() == 0) {
            throw new IllegalArgumentException("Empty values");
        }
        acquireReference();
        try {
            StringBuilder stringBuilder = new StringBuilder(120);
            stringBuilder.append("UPDATE ");
            stringBuilder.append(CONFLICT_VALUES[i]);
            stringBuilder.append(str);
            stringBuilder.append(" SET ");
            str = contentValues.size();
            if (objArr == null) {
                i = str;
            } else {
                i = objArr.length + str;
            }
            Object[] objArr2 = new Object[i];
            int i2 = 0;
            for (Entry entry : contentValues.valueSet()) {
                stringBuilder.append(i2 > 0 ? "," : "");
                stringBuilder.append((String) entry.getKey());
                int i3 = i2 + 1;
                objArr2[i2] = entry.getValue();
                stringBuilder.append("=?");
                i2 = i3;
            }
            if (objArr != null) {
                for (contentValues = str; contentValues < i; contentValues++) {
                    objArr2[contentValues] = objArr[contentValues - str];
                }
            }
            if (TextUtils.isEmpty(str2) == null) {
                stringBuilder.append(" WHERE ");
                stringBuilder.append(str2);
            }
            str = new SQLiteStatement(this, stringBuilder.toString(), objArr2);
            i = str.executeUpdateDelete();
            str.close();
            releaseReference();
            return i;
        } catch (Throwable th) {
            releaseReference();
        }
    }

    public int updateWithOnConflict(String str, ContentValues contentValues, String str2, String[] strArr, int i) {
        if (contentValues == null || contentValues.size() == 0) {
            throw new IllegalArgumentException("Empty values");
        }
        acquireReference();
        try {
            StringBuilder stringBuilder = new StringBuilder(120);
            stringBuilder.append("UPDATE ");
            stringBuilder.append(CONFLICT_VALUES[i]);
            stringBuilder.append(str);
            stringBuilder.append(" SET ");
            str = contentValues.size();
            if (strArr == null) {
                i = str;
            } else {
                i = strArr.length + str;
            }
            Object[] objArr = new Object[i];
            int i2 = 0;
            for (Entry entry : contentValues.valueSet()) {
                stringBuilder.append(i2 > 0 ? "," : "");
                stringBuilder.append((String) entry.getKey());
                int i3 = i2 + 1;
                objArr[i2] = entry.getValue();
                stringBuilder.append("=?");
                i2 = i3;
            }
            if (strArr != null) {
                for (contentValues = str; contentValues < i; contentValues++) {
                    objArr[contentValues] = strArr[contentValues - str];
                }
            }
            if (TextUtils.isEmpty(str2) == null) {
                stringBuilder.append(" WHERE ");
                stringBuilder.append(str2);
            }
            str = new SQLiteStatement(this, stringBuilder.toString(), objArr);
            contentValues = str.executeUpdateDelete();
            str.close();
            releaseReference();
            return contentValues;
        } catch (Throwable th) {
            releaseReference();
        }
    }

    public void execSQL(String str) throws SQLException {
        executeSql(str, null);
    }

    public void execSQL(String str, Object[] objArr) throws SQLException {
        if (objArr != null) {
            executeSql(str, objArr);
            return;
        }
        throw new IllegalArgumentException("Empty bindArgs");
    }

    private int executeSql(String str, Object[] objArr) throws SQLException {
        acquireReference();
        SQLiteClosable sQLiteStatement;
        try {
            sQLiteStatement = new SQLiteStatement(this, str, objArr);
            str = sQLiteStatement.executeUpdateDelete();
            sQLiteStatement.close();
            releaseReference();
            return str;
        } catch (Throwable th) {
            releaseReference();
        }
    }

    public void validateSql(@NonNull String str, @Nullable CancellationSignal cancellationSignal) {
        getThreadSession().prepare(str, getThreadDefaultConnectionFlags(true), cancellationSignal, null);
    }

    public boolean isReadOnly() {
        boolean isReadOnlyLocked;
        synchronized (this.mLock) {
            isReadOnlyLocked = isReadOnlyLocked();
        }
        return isReadOnlyLocked;
    }

    private boolean isReadOnlyLocked() {
        return (this.mConfigurationLocked.openFlags & 1) == 1;
    }

    public boolean isInMemoryDatabase() {
        boolean isInMemoryDb;
        synchronized (this.mLock) {
            isInMemoryDb = this.mConfigurationLocked.isInMemoryDb();
        }
        return isInMemoryDb;
    }

    public boolean isOpen() {
        boolean z;
        synchronized (this.mLock) {
            z = this.mConnectionPoolLocked != null;
        }
        return z;
    }

    public boolean needUpgrade(int i) {
        return i > getVersion();
    }

    public final String getPath() {
        String str;
        synchronized (this.mLock) {
            str = this.mConfigurationLocked.path;
        }
        return str;
    }

    public void setLocale(Locale locale) {
        if (locale != null) {
            synchronized (this.mLock) {
                throwIfNotOpenLocked();
                Locale locale2 = this.mConfigurationLocked.locale;
                this.mConfigurationLocked.locale = locale;
                try {
                    this.mConnectionPoolLocked.reconfigure(this.mConfigurationLocked);
                } catch (Locale locale3) {
                    this.mConfigurationLocked.locale = locale2;
                    throw locale3;
                }
            }
            return;
        }
        throw new IllegalArgumentException("locale must not be null.");
    }

    public void setMaxSqlCacheSize(int i) {
        if (i > 100 || i < 0) {
            throw new IllegalStateException("expected value between 0 and 100");
        }
        synchronized (this.mLock) {
            throwIfNotOpenLocked();
            int i2 = this.mConfigurationLocked.maxSqlCacheSize;
            this.mConfigurationLocked.maxSqlCacheSize = i;
            try {
                this.mConnectionPoolLocked.reconfigure(this.mConfigurationLocked);
            } catch (int i3) {
                this.mConfigurationLocked.maxSqlCacheSize = i2;
                throw i3;
            }
        }
    }

    public void setForeignKeyConstraintsEnabled(boolean z) {
        synchronized (this.mLock) {
            throwIfNotOpenLocked();
            if (this.mConfigurationLocked.foreignKeyConstraintsEnabled == z) {
                return;
            }
            this.mConfigurationLocked.foreignKeyConstraintsEnabled = z;
            try {
                this.mConnectionPoolLocked.reconfigure(this.mConfigurationLocked);
            } catch (RuntimeException e) {
                this.mConfigurationLocked.foreignKeyConstraintsEnabled = !z;
                throw e;
            }
        }
    }

    public boolean enableWriteAheadLogging() {
        synchronized (this.mLock) {
            throwIfNotOpenLocked();
            if ((this.mConfigurationLocked.openFlags & 536870912) != 0) {
                return true;
            } else if (isReadOnlyLocked()) {
                return false;
            } else if (this.mConfigurationLocked.isInMemoryDb()) {
                Log.i(TAG, "can't enable WAL for memory databases.");
                return false;
            } else {
                SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration = this.mConfigurationLocked;
                sQLiteDatabaseConfiguration.openFlags = 536870912 | sQLiteDatabaseConfiguration.openFlags;
                try {
                    this.mConnectionPoolLocked.reconfigure(this.mConfigurationLocked);
                    return true;
                } catch (RuntimeException e) {
                    SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration2 = this.mConfigurationLocked;
                    sQLiteDatabaseConfiguration2.openFlags &= -536870913;
                    throw e;
                }
            }
        }
    }

    public void disableWriteAheadLogging() {
        synchronized (this.mLock) {
            throwIfNotOpenLocked();
            if ((this.mConfigurationLocked.openFlags & 536870912) == 0) {
                return;
            }
            SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration = this.mConfigurationLocked;
            sQLiteDatabaseConfiguration.openFlags &= -536870913;
            try {
                this.mConnectionPoolLocked.reconfigure(this.mConfigurationLocked);
            } catch (RuntimeException e) {
                SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration2 = this.mConfigurationLocked;
                sQLiteDatabaseConfiguration2.openFlags = 536870912 | sQLiteDatabaseConfiguration2.openFlags;
                throw e;
            }
        }
    }

    public boolean isWriteAheadLoggingEnabled() {
        boolean z;
        synchronized (this.mLock) {
            throwIfNotOpenLocked();
            z = (this.mConfigurationLocked.openFlags & 536870912) != 0;
        }
        return z;
    }

    static ArrayList<DbStats> getDbStats() {
        ArrayList<DbStats> arrayList = new ArrayList();
        Iterator it = getActiveDatabases().iterator();
        while (it.hasNext()) {
            ((SQLiteDatabase) it.next()).collectDbStats(arrayList);
        }
        return arrayList;
    }

    private void collectDbStats(ArrayList<DbStats> arrayList) {
        synchronized (this.mLock) {
            if (this.mConnectionPoolLocked != null) {
                this.mConnectionPoolLocked.collectDbStats(arrayList);
            }
        }
    }

    private static ArrayList<SQLiteDatabase> getActiveDatabases() {
        ArrayList<SQLiteDatabase> arrayList = new ArrayList();
        synchronized (sActiveDatabases) {
            arrayList.addAll(sActiveDatabases.keySet());
        }
        return arrayList;
    }

    static void dumpAll(Printer printer, boolean z) {
        Iterator it = getActiveDatabases().iterator();
        while (it.hasNext()) {
            ((SQLiteDatabase) it.next()).dump(printer, z);
        }
    }

    private void dump(Printer printer, boolean z) {
        synchronized (this.mLock) {
            if (this.mConnectionPoolLocked != null) {
                printer.println("");
                this.mConnectionPoolLocked.dump(printer, z);
            }
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<android.util.Pair<java.lang.String, java.lang.String>> getAttachedDbs() {
        /*
        r5 = this;
        r0 = new java.util.ArrayList;
        r0.<init>();
        r1 = r5.mLock;
        monitor-enter(r1);
        r2 = r5.mConnectionPoolLocked;	 Catch:{ all -> 0x0047 }
        r3 = 0;
        if (r2 != 0) goto L_0x000f;
    L_0x000d:
        monitor-exit(r1);	 Catch:{ all -> 0x0047 }
        return r3;
    L_0x000f:
        r5.acquireReference();	 Catch:{ all -> 0x0047 }
        monitor-exit(r1);	 Catch:{ all -> 0x0047 }
        r1 = "pragma database_list;";
        r3 = r5.rawQuery(r1, r3);	 Catch:{ all -> 0x003b }
    L_0x0019:
        r1 = r3.moveToNext();	 Catch:{ all -> 0x003b }
        if (r1 == 0) goto L_0x0032;
    L_0x001f:
        r1 = new android.util.Pair;	 Catch:{ all -> 0x003b }
        r2 = 1;
        r2 = r3.getString(r2);	 Catch:{ all -> 0x003b }
        r4 = 2;
        r4 = r3.getString(r4);	 Catch:{ all -> 0x003b }
        r1.<init>(r2, r4);	 Catch:{ all -> 0x003b }
        r0.add(r1);	 Catch:{ all -> 0x003b }
        goto L_0x0019;
    L_0x0032:
        if (r3 == 0) goto L_0x0037;
    L_0x0034:
        r3.close();	 Catch:{ all -> 0x0042 }
    L_0x0037:
        r5.releaseReference();
        return r0;
    L_0x003b:
        r0 = move-exception;
        if (r3 == 0) goto L_0x0041;
    L_0x003e:
        r3.close();	 Catch:{ all -> 0x0042 }
    L_0x0041:
        throw r0;	 Catch:{ all -> 0x0042 }
    L_0x0042:
        r0 = move-exception;
        r5.releaseReference();
        throw r0;
    L_0x0047:
        r0 = move-exception;
        monitor-exit(r1);	 Catch:{ all -> 0x0047 }
        goto L_0x004b;
    L_0x004a:
        throw r0;
    L_0x004b:
        goto L_0x004a;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.requery.android.database.sqlite.SQLiteDatabase.getAttachedDbs():java.util.List<android.util.Pair<java.lang.String, java.lang.String>>");
    }

    public boolean isDatabaseIntegrityOk() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r6 = this;
        r6.acquireReference();
        r0 = r6.getAttachedDbs();	 Catch:{ SQLiteException -> 0x002d }
        if (r0 == 0) goto L_0x000a;	 Catch:{ SQLiteException -> 0x002d }
    L_0x0009:
        goto L_0x0040;	 Catch:{ SQLiteException -> 0x002d }
    L_0x000a:
        r0 = new java.lang.IllegalStateException;	 Catch:{ SQLiteException -> 0x002d }
        r1 = new java.lang.StringBuilder;	 Catch:{ SQLiteException -> 0x002d }
        r1.<init>();	 Catch:{ SQLiteException -> 0x002d }
        r2 = "databaselist for: ";	 Catch:{ SQLiteException -> 0x002d }
        r1.append(r2);	 Catch:{ SQLiteException -> 0x002d }
        r2 = r6.getPath();	 Catch:{ SQLiteException -> 0x002d }
        r1.append(r2);	 Catch:{ SQLiteException -> 0x002d }
        r2 = " couldn't be retrieved. probably because the database is closed";	 Catch:{ SQLiteException -> 0x002d }
        r1.append(r2);	 Catch:{ SQLiteException -> 0x002d }
        r1 = r1.toString();	 Catch:{ SQLiteException -> 0x002d }
        r0.<init>(r1);	 Catch:{ SQLiteException -> 0x002d }
        throw r0;	 Catch:{ SQLiteException -> 0x002d }
    L_0x002a:
        r0 = move-exception;
        goto L_0x00b9;
    L_0x002d:
        r0 = new java.util.ArrayList;	 Catch:{ all -> 0x002a }
        r0.<init>();	 Catch:{ all -> 0x002a }
        r1 = new android.util.Pair;	 Catch:{ all -> 0x002a }
        r2 = "main";	 Catch:{ all -> 0x002a }
        r3 = r6.getPath();	 Catch:{ all -> 0x002a }
        r1.<init>(r2, r3);	 Catch:{ all -> 0x002a }
        r0.add(r1);	 Catch:{ all -> 0x002a }
    L_0x0040:
        r0 = r0.iterator();	 Catch:{ all -> 0x002a }
    L_0x0044:
        r1 = r0.hasNext();	 Catch:{ all -> 0x002a }
        if (r1 == 0) goto L_0x00b4;	 Catch:{ all -> 0x002a }
    L_0x004a:
        r1 = r0.next();	 Catch:{ all -> 0x002a }
        r1 = (android.util.Pair) r1;	 Catch:{ all -> 0x002a }
        r2 = 0;
        r3 = new java.lang.StringBuilder;	 Catch:{ all -> 0x00ad }
        r3.<init>();	 Catch:{ all -> 0x00ad }
        r4 = "PRAGMA ";	 Catch:{ all -> 0x00ad }
        r3.append(r4);	 Catch:{ all -> 0x00ad }
        r4 = r1.first;	 Catch:{ all -> 0x00ad }
        r4 = (java.lang.String) r4;	 Catch:{ all -> 0x00ad }
        r3.append(r4);	 Catch:{ all -> 0x00ad }
        r4 = ".integrity_check(1);";	 Catch:{ all -> 0x00ad }
        r3.append(r4);	 Catch:{ all -> 0x00ad }
        r3 = r3.toString();	 Catch:{ all -> 0x00ad }
        r2 = r6.compileStatement(r3);	 Catch:{ all -> 0x00ad }
        r3 = r2.simpleQueryForString();	 Catch:{ all -> 0x00ad }
        r4 = "ok";	 Catch:{ all -> 0x00ad }
        r4 = r3.equalsIgnoreCase(r4);	 Catch:{ all -> 0x00ad }
        if (r4 != 0) goto L_0x00a7;	 Catch:{ all -> 0x00ad }
    L_0x007b:
        r0 = "SQLiteDatabase";	 Catch:{ all -> 0x00ad }
        r4 = new java.lang.StringBuilder;	 Catch:{ all -> 0x00ad }
        r4.<init>();	 Catch:{ all -> 0x00ad }
        r5 = "PRAGMA integrity_check on ";	 Catch:{ all -> 0x00ad }
        r4.append(r5);	 Catch:{ all -> 0x00ad }
        r1 = r1.second;	 Catch:{ all -> 0x00ad }
        r1 = (java.lang.String) r1;	 Catch:{ all -> 0x00ad }
        r4.append(r1);	 Catch:{ all -> 0x00ad }
        r1 = " returned: ";	 Catch:{ all -> 0x00ad }
        r4.append(r1);	 Catch:{ all -> 0x00ad }
        r4.append(r3);	 Catch:{ all -> 0x00ad }
        r1 = r4.toString();	 Catch:{ all -> 0x00ad }
        android.util.Log.e(r0, r1);	 Catch:{ all -> 0x00ad }
        r0 = 0;
        if (r2 == 0) goto L_0x00a3;
    L_0x00a0:
        r2.close();	 Catch:{ all -> 0x002a }
    L_0x00a3:
        r6.releaseReference();
        return r0;
    L_0x00a7:
        if (r2 == 0) goto L_0x0044;
    L_0x00a9:
        r2.close();	 Catch:{ all -> 0x002a }
        goto L_0x0044;	 Catch:{ all -> 0x002a }
    L_0x00ad:
        r0 = move-exception;	 Catch:{ all -> 0x002a }
        if (r2 == 0) goto L_0x00b3;	 Catch:{ all -> 0x002a }
    L_0x00b0:
        r2.close();	 Catch:{ all -> 0x002a }
    L_0x00b3:
        throw r0;	 Catch:{ all -> 0x002a }
    L_0x00b4:
        r6.releaseReference();
        r0 = 1;
        return r0;
    L_0x00b9:
        r6.releaseReference();
        goto L_0x00be;
    L_0x00bd:
        throw r0;
    L_0x00be:
        goto L_0x00bd;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.requery.android.database.sqlite.SQLiteDatabase.isDatabaseIntegrityOk():boolean");
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SQLiteDatabase: ");
        stringBuilder.append(getPath());
        return stringBuilder.toString();
    }

    private void throwIfNotOpenLocked() {
        if (this.mConnectionPoolLocked == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("The database '");
            stringBuilder.append(this.mConfigurationLocked.label);
            stringBuilder.append("' is not open.");
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    static boolean hasCodec() {
        return SQLiteConnection.hasCodec();
    }

    void enableLocalizedCollators() {
        this.mConnectionPoolLocked.enableLocalizedCollators();
    }

    public long queryNumEntries(String str) {
        return queryNumEntries(str, null, null);
    }

    public long queryNumEntries(String str, String str2) {
        return queryNumEntries(str, str2, null);
    }

    public long queryNumEntries(String str, String str2, String[] strArr) {
        StringBuilder stringBuilder;
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(" where ");
            stringBuilder.append(str2);
            str2 = stringBuilder.toString();
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("select count(*) from ");
        stringBuilder.append(str);
        stringBuilder.append(str2);
        return longForQuery(stringBuilder.toString(), strArr);
    }

    public long longForQuery(String str, String[] strArr) {
        SQLiteStatement compileStatement = compileStatement(str);
        try {
            long longForQuery = longForQuery(compileStatement, strArr);
            return longForQuery;
        } finally {
            compileStatement.close();
        }
    }

    private static long longForQuery(SQLiteStatement sQLiteStatement, String[] strArr) {
        sQLiteStatement.bindAllArgsAsStrings(strArr);
        return sQLiteStatement.simpleQueryForLong();
    }

    public String stringForQuery(String str, String[] strArr) {
        SQLiteStatement compileStatement = compileStatement(str);
        try {
            strArr = stringForQuery(compileStatement, strArr);
            return strArr;
        } finally {
            compileStatement.close();
        }
    }

    public static String stringForQuery(SQLiteStatement sQLiteStatement, String[] strArr) {
        sQLiteStatement.bindAllArgsAsStrings(strArr);
        return sQLiteStatement.simpleQueryForString();
    }

    public ParcelFileDescriptor blobFileDescriptorForQuery(String str, String[] strArr) {
        SQLiteStatement compileStatement = compileStatement(str);
        try {
            strArr = blobFileDescriptorForQuery(compileStatement, strArr);
            return strArr;
        } finally {
            compileStatement.close();
        }
    }

    public static ParcelFileDescriptor blobFileDescriptorForQuery(SQLiteStatement sQLiteStatement, String[] strArr) {
        sQLiteStatement.bindAllArgsAsStrings(strArr);
        return sQLiteStatement.simpleQueryForBlobFileDescriptor();
    }
}
