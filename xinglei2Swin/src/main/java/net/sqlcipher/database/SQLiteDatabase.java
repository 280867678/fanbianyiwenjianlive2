package net.sqlcipher.database;

import android.content.ContentValues;
import android.content.Context;
import android.os.Debug;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import io.agora.rtc.Constants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Pattern;
import java.util.zip.ZipInputStream;
import net.sqlcipher.CrossProcessCursorWrapper;
import net.sqlcipher.Cursor;
import net.sqlcipher.CursorWrapper;
import net.sqlcipher.DatabaseErrorHandler;
import net.sqlcipher.DatabaseUtils;
import net.sqlcipher.SQLException;
import net.sqlcipher.database.SQLiteDebug.DbStats;

public class SQLiteDatabase extends SQLiteClosable {
    private static final String COMMIT_SQL = "COMMIT;";
    public static final int CONFLICT_ABORT = 2;
    public static final int CONFLICT_FAIL = 3;
    public static final int CONFLICT_IGNORE = 4;
    public static final int CONFLICT_NONE = 0;
    public static final int CONFLICT_REPLACE = 5;
    public static final int CONFLICT_ROLLBACK = 1;
    private static final String[] CONFLICT_VALUES = new String[]{"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};
    public static final int CREATE_IF_NECESSARY = 268435456;
    private static final Pattern EMAIL_IN_DB_PATTERN = Pattern.compile("[\\w\\.\\-]+@[\\w\\.\\-]+");
    private static final int EVENT_DB_CORRUPT = 75004;
    private static final int EVENT_DB_OPERATION = 52000;
    static final String GET_LOCK_LOG_PREFIX = "GETLOCK:";
    private static final String KEY_ENCODING = "UTF-8";
    private static final int LOCK_ACQUIRED_WARNING_THREAD_TIME_IN_MS = 100;
    private static final int LOCK_ACQUIRED_WARNING_TIME_IN_MS = 300;
    private static final int LOCK_ACQUIRED_WARNING_TIME_IN_MS_ALWAYS_PRINT = 2000;
    private static final int LOCK_WARNING_WINDOW_IN_MS = 20000;
    private static final String LOG_SLOW_QUERIES_PROPERTY = "db.log.slow_query_threshold";
    public static final int MAX_SQL_CACHE_SIZE = 250;
    private static final int MAX_WARNINGS_ON_CACHESIZE_CONDITION = 1;
    public static final String MEMORY = ":memory:";
    public static final int NO_LOCALIZED_COLLATORS = 16;
    public static final int OPEN_READONLY = 1;
    public static final int OPEN_READWRITE = 0;
    private static final int OPEN_READ_MASK = 1;
    private static final int QUERY_LOG_SQL_LENGTH = 64;
    private static final int SLEEP_AFTER_YIELD_QUANTUM = 1000;
    public static final String SQLCIPHER_ANDROID_VERSION = "4.2.0";
    public static final int SQLITE_MAX_LIKE_PATTERN_LENGTH = 50000;
    private static final String TAG = "Database";
    private static WeakHashMap<SQLiteDatabase, Object> sActiveDatabases = new WeakHashMap();
    private static int sQueryLogTimeInMillis = 0;
    private int mCacheFullWarnings;
    Map<String, SQLiteCompiledSql> mCompiledQueries;
    private final DatabaseErrorHandler mErrorHandler;
    private CursorFactory mFactory;
    private int mFlags;
    private boolean mInnerTransactionIsSuccessful;
    private long mLastLockMessageTime;
    private String mLastSqlStatement;
    private final ReentrantLock mLock;
    private long mLockAcquiredThreadTime;
    private long mLockAcquiredWallTime;
    private boolean mLockingEnabled;
    private int mMaxSqlCacheSize;
    long mNativeHandle;
    private int mNumCacheHits;
    private int mNumCacheMisses;
    private String mPath;
    private String mPathForLogs;
    private WeakHashMap<SQLiteClosable, Object> mPrograms;
    private final int mSlowQueryThreshold;
    private Throwable mStackTrace;
    private final Map<String, SyncUpdateInfo> mSyncUpdateInfo;
    int mTempTableSequence;
    private String mTimeClosed;
    private String mTimeOpened;
    private boolean mTransactionIsSuccessful;
    private SQLiteTransactionListener mTransactionListener;

    public interface LibraryLoader {
        void loadLibraries(String... strArr);
    }

    public interface CursorFactory {
        Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery);
    }

    private enum SQLiteDatabaseTransactionType {
        Deferred,
        Immediate,
        Exclusive
    }

    private static class SyncUpdateInfo {
        String deletedTable;
        String foreignKey;
        String masterTable;

        SyncUpdateInfo(String str, String str2, String str3) {
            this.masterTable = str;
            this.deletedTable = str2;
            this.foreignKey = str3;
        }
    }

    private native void dbclose();

    private native void dbopen(String str, int i);

    private native void enableSqlProfiling(String str);

    private native void enableSqlTracing(String str);

    private native void key(byte[] bArr) throws SQLException;

    private native void key_mutf8(char[] cArr) throws SQLException;

    private native int native_getDbLookaside();

    private native void native_rawExecSQL(String str);

    private native int native_status(int i, boolean z);

    private native void rekey(byte[] bArr) throws SQLException;

    public static native int releaseMemory();

    public static native void setICURoot(String str);

    native int lastChangeCount();

    native long lastInsertRow();

    native void native_execSQL(String str) throws SQLException;

    native void native_setLocale(String str, int i);

    public int status(int i, boolean z) {
        return native_status(i, z);
    }

    public void changePassword(String str) throws SQLiteException {
        if (!isOpen()) {
            throw new SQLiteException("database not open");
        } else if (str != null) {
            str = getBytes(str.toCharArray());
            rekey(str);
            Arrays.fill(str, (byte) 0);
        }
    }

    public void changePassword(char[] cArr) throws SQLiteException {
        if (!isOpen()) {
            throw new SQLiteException("database not open");
        } else if (cArr != null) {
            cArr = getBytes(cArr);
            rekey(cArr);
            Arrays.fill(cArr, (byte) 0);
        }
    }

    private static void loadICUData(Context context, File file) {
        File file2 = new File(file, "icu");
        file = new File(file2, "icudt46l.dat");
        OutputStream outputStream = null;
        ZipInputStream zipInputStream;
        try {
            if (!file2.exists()) {
                file2.mkdirs();
            }
            if (file.exists()) {
                context = null;
                zipInputStream = context;
            } else {
                zipInputStream = new ZipInputStream(context.getAssets().open("icudt46l.zip"));
                try {
                    zipInputStream.getNextEntry();
                    context = new FileOutputStream(file);
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int read = zipInputStream.read(bArr);
                            if (read <= 0) {
                                break;
                            }
                            context.write(bArr, 0, read);
                        }
                    } catch (Exception e) {
                        Exception exception = e;
                        outputStream = context;
                        context = exception;
                        try {
                            if (file.exists()) {
                                file.delete();
                            }
                            throw new RuntimeException(context);
                        } catch (Throwable th) {
                            context = th;
                            if (zipInputStream != null) {
                                try {
                                    zipInputStream.close();
                                } catch (Context context2) {
                                    throw new RuntimeException(context2);
                                }
                            }
                            if (outputStream != null) {
                                outputStream.flush();
                                outputStream.close();
                            }
                            throw context2;
                        }
                    } catch (File file3) {
                        outputStream = context2;
                        context2 = file3;
                        if (zipInputStream != null) {
                            zipInputStream.close();
                        }
                        if (outputStream != null) {
                            outputStream.flush();
                            outputStream.close();
                        }
                        throw context2;
                    }
                } catch (Exception e2) {
                    context2 = e2;
                    if (file3.exists()) {
                        file3.delete();
                    }
                    throw new RuntimeException(context2);
                }
            }
            if (zipInputStream != null) {
                try {
                    zipInputStream.close();
                } catch (Context context22) {
                    throw new RuntimeException(context22);
                }
            }
            if (context22 != null) {
                context22.flush();
                context22.close();
            }
        } catch (Exception e3) {
            context22 = e3;
            zipInputStream = null;
            if (file3.exists()) {
                file3.delete();
            }
            throw new RuntimeException(context22);
        } catch (Throwable th2) {
            context22 = th2;
            zipInputStream = null;
            if (zipInputStream != null) {
                zipInputStream.close();
            }
            if (outputStream != null) {
                outputStream.flush();
                outputStream.close();
            }
            throw context22;
        }
    }

    public static synchronized void loadLibs(Context context) {
        synchronized (SQLiteDatabase.class) {
            loadLibs(context, context.getFilesDir());
        }
    }

    public static synchronized void loadLibs(Context context, File file) {
        synchronized (SQLiteDatabase.class) {
            loadLibs(context, file, new LibraryLoader() {
                public void loadLibraries(String... strArr) {
                    for (String loadLibrary : strArr) {
                        System.loadLibrary(loadLibrary);
                    }
                }
            });
        }
    }

    public static synchronized void loadLibs(Context context, LibraryLoader libraryLoader) {
        synchronized (SQLiteDatabase.class) {
            loadLibs(context, context.getFilesDir(), libraryLoader);
        }
    }

    public static synchronized void loadLibs(Context context, File file, LibraryLoader libraryLoader) {
        synchronized (SQLiteDatabase.class) {
            libraryLoader.loadLibraries(new String[]{"sqlcipher"});
        }
    }

    void addSQLiteClosable(SQLiteClosable sQLiteClosable) {
        lock();
        try {
            this.mPrograms.put(sQLiteClosable, null);
        } finally {
            unlock();
        }
    }

    void removeSQLiteClosable(SQLiteClosable sQLiteClosable) {
        lock();
        try {
            this.mPrograms.remove(sQLiteClosable);
        } finally {
            unlock();
        }
    }

    protected void onAllReferencesReleased() {
        if (isOpen()) {
            if (SQLiteDebug.DEBUG_SQL_CACHE) {
                this.mTimeClosed = getTime();
            }
            dbclose();
            synchronized (sActiveDatabases) {
                sActiveDatabases.remove(this);
            }
        }
    }

    public void setLockingEnabled(boolean z) {
        this.mLockingEnabled = z;
    }

    void onCorruption() {
        this.mErrorHandler.onCorruption(this);
    }

    void lock() {
        if (this.mLockingEnabled) {
            this.mLock.lock();
            if (SQLiteDebug.DEBUG_LOCK_TIME_TRACKING && this.mLock.getHoldCount() == 1) {
                this.mLockAcquiredWallTime = SystemClock.elapsedRealtime();
                this.mLockAcquiredThreadTime = Debug.threadCpuTimeNanos();
            }
        }
    }

    private void lockForced() {
        this.mLock.lock();
        if (SQLiteDebug.DEBUG_LOCK_TIME_TRACKING && this.mLock.getHoldCount() == 1) {
            this.mLockAcquiredWallTime = SystemClock.elapsedRealtime();
            this.mLockAcquiredThreadTime = Debug.threadCpuTimeNanos();
        }
    }

    void unlock() {
        if (this.mLockingEnabled) {
            if (SQLiteDebug.DEBUG_LOCK_TIME_TRACKING && this.mLock.getHoldCount() == 1) {
                checkLockHoldTime();
            }
            this.mLock.unlock();
        }
    }

    private void unlockForced() {
        if (SQLiteDebug.DEBUG_LOCK_TIME_TRACKING && this.mLock.getHoldCount() == 1) {
            checkLockHoldTime();
        }
        this.mLock.unlock();
    }

    private void checkLockHoldTime() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.mLockAcquiredWallTime;
        if ((j >= 2000 || Log.isLoggable(TAG, 2) || elapsedRealtime - this.mLastLockMessageTime >= 20000) && j > 300) {
            int threadCpuTimeNanos = (int) ((Debug.threadCpuTimeNanos() - this.mLockAcquiredThreadTime) / 1000000);
            if (threadCpuTimeNanos > 100 || j > 2000) {
                this.mLastLockMessageTime = elapsedRealtime;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("lock held on ");
                stringBuilder.append(this.mPath);
                stringBuilder.append(" for ");
                stringBuilder.append(j);
                stringBuilder.append("ms. Thread time was ");
                stringBuilder.append(threadCpuTimeNanos);
                stringBuilder.append("ms");
                stringBuilder.toString();
                boolean z = SQLiteDebug.DEBUG_LOCK_TIME_TRACKING_STACK_TRACE;
            }
        }
    }

    public boolean isDatabaseIntegrityOk() {
        Pair resultFromPragma = getResultFromPragma("PRAGMA integrity_check;");
        return ((Boolean) resultFromPragma.first).booleanValue() ? ((String) resultFromPragma.second).equals("ok") : ((Boolean) resultFromPragma.first).booleanValue();
    }

    public List<Pair<String, String>> getAttachedDbs() {
        return getAttachedDbs(this);
    }

    public boolean enableWriteAheadLogging() {
        if (inTransaction()) {
            throw new IllegalStateException("Write Ahead Logging cannot be enabled while in a transaction");
        }
        List attachedDbs = getAttachedDbs(this);
        if ((attachedDbs == null || attachedDbs.size() <= 1) && !isReadOnly()) {
            if (!getPath().equals(":memory:")) {
                rawExecSQL("PRAGMA journal_mode = WAL;");
                return true;
            }
        }
        return false;
    }

    public void disableWriteAheadLogging() {
        if (inTransaction()) {
            throw new IllegalStateException("Write Ahead Logging cannot be disabled while in a transaction");
        }
        rawExecSQL("PRAGMA journal_mode = DELETE;");
    }

    public boolean isWriteAheadLoggingEnabled() {
        Pair resultFromPragma = getResultFromPragma("PRAGMA journal_mode;");
        return ((Boolean) resultFromPragma.first).booleanValue() ? ((String) resultFromPragma.second).equals("wal") : ((Boolean) resultFromPragma.first).booleanValue();
    }

    public void setForeignKeyConstraintsEnabled(boolean z) {
        if (inTransaction()) {
            throw new IllegalStateException("Foreign key constraints may not be changed while in a transaction");
        }
        Object[] objArr = new Object[1];
        objArr[0] = z ? "ON" : "OFF";
        execSQL(String.format("PRAGMA foreign_keys = %s;", objArr));
    }

    public void beginTransaction() {
        beginTransactionWithListener(null);
    }

    public void beginTransactionWithListener(SQLiteTransactionListener sQLiteTransactionListener) {
        beginTransactionWithListenerInternal(sQLiteTransactionListener, SQLiteDatabaseTransactionType.Exclusive);
    }

    public void beginTransactionNonExclusive() {
        beginTransactionWithListenerInternal(null, SQLiteDatabaseTransactionType.Immediate);
    }

    public void beginTransactionWithListenerNonExclusive(SQLiteTransactionListener sQLiteTransactionListener) {
        beginTransactionWithListenerInternal(sQLiteTransactionListener, SQLiteDatabaseTransactionType.Immediate);
    }

    public void endTransaction() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = r4.isOpen();
        if (r0 == 0) goto L_0x0069;
    L_0x0006:
        r0 = r4.mLock;
        r0 = r0.isHeldByCurrentThread();
        if (r0 == 0) goto L_0x0061;
    L_0x000e:
        r0 = 0;
        r1 = r4.mInnerTransactionIsSuccessful;	 Catch:{ all -> 0x005a }
        r2 = 0;	 Catch:{ all -> 0x005a }
        if (r1 == 0) goto L_0x0017;	 Catch:{ all -> 0x005a }
    L_0x0014:
        r4.mInnerTransactionIsSuccessful = r2;	 Catch:{ all -> 0x005a }
        goto L_0x0019;	 Catch:{ all -> 0x005a }
    L_0x0017:
        r4.mTransactionIsSuccessful = r2;	 Catch:{ all -> 0x005a }
    L_0x0019:
        r1 = r4.mLock;	 Catch:{ all -> 0x005a }
        r1 = r1.getHoldCount();	 Catch:{ all -> 0x005a }
        r3 = 1;
        if (r1 == r3) goto L_0x0028;
    L_0x0022:
        r4.mTransactionListener = r0;
        r4.unlockForced();
        return;
    L_0x0028:
        r1 = r4.mTransactionListener;	 Catch:{ all -> 0x005a }
        if (r1 == 0) goto L_0x0040;
    L_0x002c:
        r1 = r4.mTransactionIsSuccessful;	 Catch:{ RuntimeException -> 0x003c }
        if (r1 == 0) goto L_0x0036;	 Catch:{ RuntimeException -> 0x003c }
    L_0x0030:
        r1 = r4.mTransactionListener;	 Catch:{ RuntimeException -> 0x003c }
        r1.onCommit();	 Catch:{ RuntimeException -> 0x003c }
        goto L_0x0040;	 Catch:{ RuntimeException -> 0x003c }
    L_0x0036:
        r1 = r4.mTransactionListener;	 Catch:{ RuntimeException -> 0x003c }
        r1.onRollback();	 Catch:{ RuntimeException -> 0x003c }
        goto L_0x0040;
    L_0x003c:
        r1 = move-exception;
        r4.mTransactionIsSuccessful = r2;	 Catch:{ all -> 0x005a }
        goto L_0x0041;	 Catch:{ all -> 0x005a }
    L_0x0040:
        r1 = r0;	 Catch:{ all -> 0x005a }
    L_0x0041:
        r2 = r4.mTransactionIsSuccessful;	 Catch:{ all -> 0x005a }
        if (r2 == 0) goto L_0x004b;	 Catch:{ all -> 0x005a }
    L_0x0045:
        r1 = "COMMIT;";	 Catch:{ all -> 0x005a }
        r4.execSQL(r1);	 Catch:{ all -> 0x005a }
        goto L_0x0054;
    L_0x004b:
        r2 = "ROLLBACK;";	 Catch:{ SQLException -> 0x0054 }
        r4.execSQL(r2);	 Catch:{ SQLException -> 0x0054 }
        if (r1 != 0) goto L_0x0053;	 Catch:{ SQLException -> 0x0054 }
    L_0x0052:
        goto L_0x0054;	 Catch:{ SQLException -> 0x0054 }
    L_0x0053:
        throw r1;	 Catch:{ SQLException -> 0x0054 }
    L_0x0054:
        r4.mTransactionListener = r0;
        r4.unlockForced();
        return;
    L_0x005a:
        r1 = move-exception;
        r4.mTransactionListener = r0;
        r4.unlockForced();
        throw r1;
    L_0x0061:
        r0 = new java.lang.IllegalStateException;
        r1 = "no transaction pending";
        r0.<init>(r1);
        throw r0;
    L_0x0069:
        r0 = new java.lang.IllegalStateException;
        r1 = "database not open";
        r0.<init>(r1);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: net.sqlcipher.database.SQLiteDatabase.endTransaction():void");
    }

    public void setTransactionSuccessful() {
        if (!isOpen()) {
            throw new IllegalStateException("database not open");
        } else if (!this.mLock.isHeldByCurrentThread()) {
            throw new IllegalStateException("no transaction pending");
        } else if (this.mInnerTransactionIsSuccessful) {
            throw new IllegalStateException("setTransactionSuccessful may only be called once per call to beginTransaction");
        } else {
            this.mInnerTransactionIsSuccessful = true;
        }
    }

    public boolean inTransaction() {
        return this.mLock.getHoldCount() > 0;
    }

    public boolean isDbLockedByCurrentThread() {
        return this.mLock.isHeldByCurrentThread();
    }

    public boolean isDbLockedByOtherThreads() {
        return !this.mLock.isHeldByCurrentThread() && this.mLock.isLocked();
    }

    @Deprecated
    public boolean yieldIfContended() {
        if (isOpen()) {
            return yieldIfContendedHelper(false, -1);
        }
        return false;
    }

    public boolean yieldIfContendedSafely() {
        if (isOpen()) {
            return yieldIfContendedHelper(true, -1);
        }
        return false;
    }

    public boolean yieldIfContendedSafely(long j) {
        if (isOpen()) {
            return yieldIfContendedHelper(true, j);
        }
        return 0;
    }

    private boolean yieldIfContendedHelper(boolean r8, long r9) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r7 = this;
        r0 = r7.mLock;
        r0 = r0.getQueueLength();
        if (r0 != 0) goto L_0x0016;
    L_0x0008:
        r8 = android.os.SystemClock.elapsedRealtime();
        r7.mLockAcquiredWallTime = r8;
        r8 = android.os.Debug.threadCpuTimeNanos();
        r7.mLockAcquiredThreadTime = r8;
        r8 = 0;
        return r8;
    L_0x0016:
        r7.setTransactionSuccessful();
        r0 = r7.mTransactionListener;
        r7.endTransaction();
        if (r8 == 0) goto L_0x002f;
    L_0x0020:
        r8 = r7.isDbLockedByCurrentThread();
        if (r8 != 0) goto L_0x0027;
    L_0x0026:
        goto L_0x002f;
    L_0x0027:
        r8 = new java.lang.IllegalStateException;
        r9 = "Db locked more than once. yielfIfContended cannot yield";
        r8.<init>(r9);
        throw r8;
    L_0x002f:
        r1 = 0;
        r8 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1));
        if (r8 <= 0) goto L_0x0052;
    L_0x0035:
        r8 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1));
        if (r8 <= 0) goto L_0x0052;
    L_0x0039:
        r3 = 1000; // 0x3e8 float:1.401E-42 double:4.94E-321;
        r8 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1));
        if (r8 >= 0) goto L_0x0041;
    L_0x003f:
        r5 = r9;
        goto L_0x0042;
    L_0x0041:
        r5 = r3;
    L_0x0042:
        java.lang.Thread.sleep(r5);	 Catch:{ InterruptedException -> 0x0046 }
        goto L_0x0049;
    L_0x0046:
        java.lang.Thread.interrupted();
    L_0x0049:
        r9 = r9 - r3;
        r8 = r7.mLock;
        r8 = r8.getQueueLength();
        if (r8 != 0) goto L_0x0035;
    L_0x0052:
        r7.beginTransactionWithListener(r0);
        r8 = 1;
        return r8;
        */
        throw new UnsupportedOperationException("Method not decompiled: net.sqlcipher.database.SQLiteDatabase.yieldIfContendedHelper(boolean, long):boolean");
    }

    public Map<String, String> getSyncedTables() {
        Map hashMap;
        synchronized (this.mSyncUpdateInfo) {
            hashMap = new HashMap();
            for (String str : this.mSyncUpdateInfo.keySet()) {
                SyncUpdateInfo syncUpdateInfo = (SyncUpdateInfo) this.mSyncUpdateInfo.get(str);
                if (syncUpdateInfo.deletedTable != null) {
                    hashMap.put(str, syncUpdateInfo.deletedTable);
                }
            }
        }
        return hashMap;
    }

    public static SQLiteDatabase openDatabase(String str, String str2, CursorFactory cursorFactory, int i) {
        return openDatabase(str, str2, cursorFactory, i, null);
    }

    public static SQLiteDatabase openDatabase(String str, char[] cArr, CursorFactory cursorFactory, int i) {
        return openDatabase(str, cArr, cursorFactory, i, null, null);
    }

    public static SQLiteDatabase openDatabase(String str, String str2, CursorFactory cursorFactory, int i, SQLiteDatabaseHook sQLiteDatabaseHook) {
        return openDatabase(str, str2, cursorFactory, i, sQLiteDatabaseHook, null);
    }

    public static SQLiteDatabase openDatabase(String str, char[] cArr, CursorFactory cursorFactory, int i, SQLiteDatabaseHook sQLiteDatabaseHook) {
        return openDatabase(str, cArr, cursorFactory, i, sQLiteDatabaseHook, null);
    }

    public static SQLiteDatabase openDatabase(String str, String str2, CursorFactory cursorFactory, int i, SQLiteDatabaseHook sQLiteDatabaseHook, DatabaseErrorHandler databaseErrorHandler) {
        return openDatabase(str, (char[]) str2 == null ? null : str2.toCharArray(), cursorFactory, i, sQLiteDatabaseHook, databaseErrorHandler);
    }

    public static SQLiteDatabase openDatabase(String str, char[] cArr, CursorFactory cursorFactory, int i, SQLiteDatabaseHook sQLiteDatabaseHook, DatabaseErrorHandler databaseErrorHandler) {
        return openDatabase(str, getBytes(cArr), cursorFactory, i, sQLiteDatabaseHook, databaseErrorHandler);
    }

    public static net.sqlcipher.database.SQLiteDatabase openDatabase(java.lang.String r2, byte[] r3, net.sqlcipher.database.SQLiteDatabase.CursorFactory r4, int r5, net.sqlcipher.database.SQLiteDatabaseHook r6, net.sqlcipher.DatabaseErrorHandler r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        if (r7 == 0) goto L_0x0003;
    L_0x0002:
        goto L_0x0008;
    L_0x0003:
        r7 = new net.sqlcipher.DefaultDatabaseErrorHandler;
        r7.<init>();
    L_0x0008:
        r0 = 0;
        r1 = new net.sqlcipher.database.SQLiteDatabase;	 Catch:{ SQLiteDatabaseCorruptException -> 0x0012 }
        r1.<init>(r2, r4, r5, r7);	 Catch:{ SQLiteDatabaseCorruptException -> 0x0012 }
        r1.openDatabaseInternal(r3, r6);	 Catch:{ SQLiteDatabaseCorruptException -> 0x0013 }
        goto L_0x001e;
    L_0x0012:
        r1 = r0;
    L_0x0013:
        r7.onCorruption(r1);
        r1 = new net.sqlcipher.database.SQLiteDatabase;
        r1.<init>(r2, r4, r5, r7);
        r1.openDatabaseInternal(r3, r6);
    L_0x001e:
        r3 = net.sqlcipher.database.SQLiteDebug.DEBUG_SQL_STATEMENTS;
        if (r3 == 0) goto L_0x0025;
    L_0x0022:
        r1.enableSqlTracing(r2);
    L_0x0025:
        r3 = net.sqlcipher.database.SQLiteDebug.DEBUG_SQL_TIME;
        if (r3 == 0) goto L_0x002c;
    L_0x0029:
        r1.enableSqlProfiling(r2);
    L_0x002c:
        r2 = sActiveDatabases;
        monitor-enter(r2);
        r3 = sActiveDatabases;	 Catch:{ all -> 0x0036 }
        r3.put(r1, r0);	 Catch:{ all -> 0x0036 }
        monitor-exit(r2);	 Catch:{ all -> 0x0036 }
        return r1;	 Catch:{ all -> 0x0036 }
    L_0x0036:
        r3 = move-exception;	 Catch:{ all -> 0x0036 }
        monitor-exit(r2);	 Catch:{ all -> 0x0036 }
        throw r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: net.sqlcipher.database.SQLiteDatabase.openDatabase(java.lang.String, byte[], net.sqlcipher.database.SQLiteDatabase$CursorFactory, int, net.sqlcipher.database.SQLiteDatabaseHook, net.sqlcipher.DatabaseErrorHandler):net.sqlcipher.database.SQLiteDatabase");
    }

    public static SQLiteDatabase openOrCreateDatabase(File file, String str, CursorFactory cursorFactory, SQLiteDatabaseHook sQLiteDatabaseHook) {
        return openOrCreateDatabase(file, str, cursorFactory, sQLiteDatabaseHook, null);
    }

    public static SQLiteDatabase openOrCreateDatabase(File file, String str, CursorFactory cursorFactory, SQLiteDatabaseHook sQLiteDatabaseHook, DatabaseErrorHandler databaseErrorHandler) {
        return openOrCreateDatabase(file == null ? null : file.getPath(), str, cursorFactory, sQLiteDatabaseHook, databaseErrorHandler);
    }

    public static SQLiteDatabase openOrCreateDatabase(String str, String str2, CursorFactory cursorFactory, SQLiteDatabaseHook sQLiteDatabaseHook) {
        return openDatabase(str, str2, cursorFactory, 268435456, sQLiteDatabaseHook);
    }

    public static SQLiteDatabase openOrCreateDatabase(String str, String str2, CursorFactory cursorFactory, SQLiteDatabaseHook sQLiteDatabaseHook, DatabaseErrorHandler databaseErrorHandler) {
        return openDatabase(str, (char[]) str2 == null ? null : str2.toCharArray(), cursorFactory, 268435456, sQLiteDatabaseHook, databaseErrorHandler);
    }

    public static SQLiteDatabase openOrCreateDatabase(String str, char[] cArr, CursorFactory cursorFactory, SQLiteDatabaseHook sQLiteDatabaseHook) {
        return openDatabase(str, cArr, cursorFactory, 268435456, sQLiteDatabaseHook);
    }

    public static SQLiteDatabase openOrCreateDatabase(String str, char[] cArr, CursorFactory cursorFactory, SQLiteDatabaseHook sQLiteDatabaseHook, DatabaseErrorHandler databaseErrorHandler) {
        return openDatabase(str, cArr, cursorFactory, 268435456, sQLiteDatabaseHook, databaseErrorHandler);
    }

    public static SQLiteDatabase openOrCreateDatabase(String str, byte[] bArr, CursorFactory cursorFactory, SQLiteDatabaseHook sQLiteDatabaseHook) {
        return openDatabase(str, bArr, cursorFactory, 268435456, sQLiteDatabaseHook, null);
    }

    public static SQLiteDatabase openOrCreateDatabase(String str, byte[] bArr, CursorFactory cursorFactory, SQLiteDatabaseHook sQLiteDatabaseHook, DatabaseErrorHandler databaseErrorHandler) {
        return openDatabase(str, bArr, cursorFactory, 268435456, sQLiteDatabaseHook, databaseErrorHandler);
    }

    public static SQLiteDatabase openOrCreateDatabase(File file, String str, CursorFactory cursorFactory) {
        return openOrCreateDatabase(file, str, cursorFactory, null);
    }

    public static SQLiteDatabase openOrCreateDatabase(String str, String str2, CursorFactory cursorFactory) {
        return openDatabase(str, str2, cursorFactory, 268435456, null);
    }

    public static SQLiteDatabase openOrCreateDatabase(String str, char[] cArr, CursorFactory cursorFactory) {
        return openDatabase(str, cArr, cursorFactory, 268435456, null);
    }

    public static SQLiteDatabase openOrCreateDatabase(String str, byte[] bArr, CursorFactory cursorFactory) {
        return openDatabase(str, bArr, cursorFactory, 268435456, null, null);
    }

    public static SQLiteDatabase create(CursorFactory cursorFactory, String str) {
        return openDatabase(":memory:", str == null ? null : str.toCharArray(), cursorFactory, 268435456);
    }

    public static SQLiteDatabase create(CursorFactory cursorFactory, char[] cArr) {
        return openDatabase(":memory:", cArr, cursorFactory, 268435456);
    }

    public void close() {
        if (isOpen()) {
            lock();
            try {
                closeClosable();
                onAllReferencesReleased();
            } finally {
                unlock();
            }
        }
    }

    private void closeClosable() {
        deallocCachedSqlStatements();
        for (Entry key : this.mPrograms.entrySet()) {
            SQLiteClosable sQLiteClosable = (SQLiteClosable) key.getKey();
            if (sQLiteClosable != null) {
                sQLiteClosable.onAllReferencesReleasedFromContainer();
            }
        }
    }

    public int getVersion() {
        Throwable th;
        lock();
        SQLiteProgram sQLiteProgram = null;
        try {
            if (isOpen()) {
                SQLiteProgram sQLiteStatement = new SQLiteStatement(this, "PRAGMA user_version;");
                try {
                    int simpleQueryForLong = (int) sQLiteStatement.simpleQueryForLong();
                    sQLiteStatement.close();
                    unlock();
                    return simpleQueryForLong;
                } catch (Throwable th2) {
                    SQLiteProgram sQLiteProgram2 = sQLiteStatement;
                    th = th2;
                    sQLiteProgram = sQLiteProgram2;
                    if (sQLiteProgram != null) {
                        sQLiteProgram.close();
                    }
                    unlock();
                    throw th;
                }
            }
            throw new IllegalStateException("database not open");
        } catch (Throwable th3) {
            th = th3;
            if (sQLiteProgram != null) {
                sQLiteProgram.close();
            }
            unlock();
            throw th;
        }
    }

    public void setVersion(int i) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PRAGMA user_version = ");
        stringBuilder.append(i);
        execSQL(stringBuilder.toString());
    }

    public long getMaximumSize() {
        Throwable th;
        lock();
        SQLiteProgram sQLiteProgram = null;
        try {
            if (isOpen()) {
                SQLiteProgram sQLiteStatement = new SQLiteStatement(this, "PRAGMA max_page_count;");
                try {
                    long simpleQueryForLong = sQLiteStatement.simpleQueryForLong() * getPageSize();
                    sQLiteStatement.close();
                    unlock();
                    return simpleQueryForLong;
                } catch (Throwable th2) {
                    SQLiteProgram sQLiteProgram2 = sQLiteStatement;
                    th = th2;
                    sQLiteProgram = sQLiteProgram2;
                    if (sQLiteProgram != null) {
                        sQLiteProgram.close();
                    }
                    unlock();
                    throw th;
                }
            }
            throw new IllegalStateException("database not open");
        } catch (Throwable th3) {
            th = th3;
            if (sQLiteProgram != null) {
                sQLiteProgram.close();
            }
            unlock();
            throw th;
        }
    }

    public long setMaximumSize(long j) {
        Throwable th;
        lock();
        SQLiteProgram sQLiteProgram = null;
        try {
            if (isOpen()) {
                long pageSize = getPageSize();
                long j2 = j / pageSize;
                if (j % pageSize != 0) {
                    j2++;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("PRAGMA max_page_count = ");
                stringBuilder.append(j2);
                j = new SQLiteStatement(this, stringBuilder.toString());
                try {
                    j2 = j.simpleQueryForLong() * pageSize;
                    j.close();
                    unlock();
                    return j2;
                } catch (Throwable th2) {
                    th = th2;
                    sQLiteProgram = j;
                    if (sQLiteProgram != null) {
                        sQLiteProgram.close();
                    }
                    unlock();
                    throw th;
                }
            }
            throw new IllegalStateException("database not open");
        } catch (Throwable th3) {
            th = th3;
            if (sQLiteProgram != null) {
                sQLiteProgram.close();
            }
            unlock();
            throw th;
        }
    }

    public long getPageSize() {
        Throwable th;
        lock();
        SQLiteProgram sQLiteProgram = null;
        try {
            if (isOpen()) {
                SQLiteProgram sQLiteStatement = new SQLiteStatement(this, "PRAGMA page_size;");
                try {
                    long simpleQueryForLong = sQLiteStatement.simpleQueryForLong();
                    sQLiteStatement.close();
                    unlock();
                    return simpleQueryForLong;
                } catch (Throwable th2) {
                    SQLiteProgram sQLiteProgram2 = sQLiteStatement;
                    th = th2;
                    sQLiteProgram = sQLiteProgram2;
                    if (sQLiteProgram != null) {
                        sQLiteProgram.close();
                    }
                    unlock();
                    throw th;
                }
            }
            throw new IllegalStateException("database not open");
        } catch (Throwable th3) {
            th = th3;
            if (sQLiteProgram != null) {
                sQLiteProgram.close();
            }
            unlock();
            throw th;
        }
    }

    public void setPageSize(long j) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PRAGMA page_size = ");
        stringBuilder.append(j);
        execSQL(stringBuilder.toString());
    }

    public void markTableSyncable(String str, String str2) {
        if (isOpen()) {
            markTableSyncable(str, TransferTable.COLUMN_ID, str, str2);
            return;
        }
        throw new SQLiteException("database not open");
    }

    public void markTableSyncable(String str, String str2, String str3) {
        if (isOpen()) {
            markTableSyncable(str, str2, str3, null);
            return;
        }
        throw new SQLiteException("database not open");
    }

    private void markTableSyncable(String str, String str2, String str3, String str4) {
        lock();
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("SELECT _sync_dirty FROM ");
            stringBuilder.append(str3);
            stringBuilder.append(" LIMIT 0");
            native_execSQL(stringBuilder.toString());
            stringBuilder = new StringBuilder();
            stringBuilder.append("SELECT ");
            stringBuilder.append(str2);
            stringBuilder.append(" FROM ");
            stringBuilder.append(str);
            stringBuilder.append(" LIMIT 0");
            native_execSQL(stringBuilder.toString());
            SyncUpdateInfo syncUpdateInfo = new SyncUpdateInfo(str3, str4, str2);
            synchronized (this.mSyncUpdateInfo) {
                this.mSyncUpdateInfo.put(str, syncUpdateInfo);
            }
        } finally {
            unlock();
        }
    }

    void rowUpdated(String str, long j) {
        synchronized (this.mSyncUpdateInfo) {
            SyncUpdateInfo syncUpdateInfo = (SyncUpdateInfo) this.mSyncUpdateInfo.get(str);
        }
        if (syncUpdateInfo != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("UPDATE ");
            stringBuilder.append(syncUpdateInfo.masterTable);
            stringBuilder.append(" SET _sync_dirty=1 WHERE _id=(SELECT ");
            stringBuilder.append(syncUpdateInfo.foreignKey);
            stringBuilder.append(" FROM ");
            stringBuilder.append(str);
            stringBuilder.append(" WHERE _id=");
            stringBuilder.append(j);
            stringBuilder.append(")");
            execSQL(stringBuilder.toString());
        }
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
        lock();
        try {
            SQLiteStatement isOpen = isOpen();
            if (isOpen != null) {
                isOpen = new SQLiteStatement(this, str);
                return isOpen;
            }
            throw new IllegalStateException("database not open");
        } finally {
            unlock();
        }
    }

    public Cursor query(boolean z, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6) {
        return queryWithFactory(null, z, str, strArr, str2, strArr2, str3, str4, str5, str6);
    }

    public Cursor queryWithFactory(CursorFactory cursorFactory, boolean z, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6) {
        if (isOpen()) {
            SQLiteDatabase sQLiteDatabase = this;
            CursorFactory cursorFactory2 = cursorFactory;
            String[] strArr3 = strArr2;
            return rawQueryWithFactory(cursorFactory, SQLiteQueryBuilder.buildQueryString(z, str, strArr, str2, str3, str4, str5, str6), strArr2, findEditTable(str));
        }
        sQLiteDatabase = this;
        throw new IllegalStateException("database not open");
    }

    public Cursor query(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        return query(false, str, strArr, str2, strArr2, str3, str4, str5, null);
    }

    public Cursor query(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6) {
        return query(false, str, strArr, str2, strArr2, str3, str4, str5, str6);
    }

    public Cursor rawQuery(String str, String[] strArr) {
        return rawQueryWithFactory(null, str, strArr, null);
    }

    public SQLiteQueryStats getQueryStats(String str, Object[] objArr) {
        try {
            execSQL(String.format("CREATE TABLE tempstat AS %s", new Object[]{str}), objArr);
            str = rawQuery("SELECT sum(payload) FROM dbstat WHERE name = 'tempstat';", new Object[0]);
            if (str == null) {
                return new SQLiteQueryStats(0, 0);
            }
            str.moveToFirst();
            long j = str.getLong(0);
            str.close();
            str = rawQuery("SELECT max(mx_payload) FROM dbstat WHERE name = 'tempstat';", new Object[0]);
            if (str == null) {
                return new SQLiteQueryStats(j, 0);
            }
            str.moveToFirst();
            long j2 = str.getLong(0);
            str.close();
            execSQL("DROP TABLE tempstat;");
            return new SQLiteQueryStats(j, j2);
        } catch (String str2) {
            execSQL("DROP TABLE IF EXISTS tempstat;");
            throw str2;
        }
    }

    public Cursor rawQuery(String str, Object[] objArr) {
        String str2 = ", args are <redacted>, count is ";
        String str3 = " ms): ";
        String str4 = "query (";
        String str5 = TAG;
        if (isOpen()) {
            long j = 0;
            int i = -1;
            if (this.mSlowQueryThreshold != -1) {
                j = System.currentTimeMillis();
            }
            SQLiteDirectCursorDriver sQLiteDirectCursorDriver = new SQLiteDirectCursorDriver(this, str, null);
            long currentTimeMillis;
            try {
                str = sQLiteDirectCursorDriver.query(this.mFactory, objArr);
                if (this.mSlowQueryThreshold != -1) {
                    if (str != null) {
                        i = str.getCount();
                    }
                    currentTimeMillis = System.currentTimeMillis() - j;
                    if (currentTimeMillis >= ((long) this.mSlowQueryThreshold)) {
                        objArr = new StringBuilder();
                        objArr.append(str4);
                        objArr.append(currentTimeMillis);
                        objArr.append(str3);
                        objArr.append(sQLiteDirectCursorDriver.toString());
                        objArr.append(str2);
                        objArr.append(i);
                        Log.v(str5, objArr.toString());
                    }
                }
                return new CrossProcessCursorWrapper(str);
            } catch (Throwable th) {
                if (this.mSlowQueryThreshold != -1) {
                    currentTimeMillis = System.currentTimeMillis() - j;
                    if (currentTimeMillis >= ((long) this.mSlowQueryThreshold)) {
                        objArr = new StringBuilder();
                        objArr.append(str4);
                        objArr.append(currentTimeMillis);
                        objArr.append(str3);
                        objArr.append(sQLiteDirectCursorDriver.toString());
                        objArr.append(str2);
                        objArr.append(-1);
                        Log.v(str5, objArr.toString());
                    }
                }
            }
        } else {
            throw new IllegalStateException("database not open");
        }
    }

    public Cursor rawQueryWithFactory(CursorFactory cursorFactory, String str, String[] strArr, String str2) {
        long currentTimeMillis;
        if (isOpen()) {
            long j = 0;
            int i = -1;
            if (this.mSlowQueryThreshold != -1) {
                j = System.currentTimeMillis();
            }
            Object sQLiteDirectCursorDriver = new SQLiteDirectCursorDriver(this, str, str2);
            str = ", args are <redacted>, count is ";
            str2 = " ms): ";
            String str3 = "query (";
            String str4 = TAG;
            if (cursorFactory == null) {
                try {
                    cursorFactory = this.mFactory;
                } catch (Throwable th) {
                    if (this.mSlowQueryThreshold != -1) {
                        currentTimeMillis = System.currentTimeMillis() - j;
                        if (currentTimeMillis >= ((long) this.mSlowQueryThreshold)) {
                            strArr = new StringBuilder();
                            strArr.append(str3);
                            strArr.append(currentTimeMillis);
                            strArr.append(str2);
                            strArr.append(sQLiteDirectCursorDriver.toString());
                            strArr.append(str);
                            strArr.append(-1);
                            Log.v(str4, strArr.toString());
                        }
                    }
                }
            }
            cursorFactory = sQLiteDirectCursorDriver.query(cursorFactory, strArr);
            if (this.mSlowQueryThreshold != -1) {
                if (cursorFactory != null) {
                    i = cursorFactory.getCount();
                }
                currentTimeMillis = System.currentTimeMillis() - j;
                if (currentTimeMillis >= ((long) this.mSlowQueryThreshold)) {
                    strArr = new StringBuilder();
                    strArr.append(str3);
                    strArr.append(currentTimeMillis);
                    strArr.append(str2);
                    strArr.append(sQLiteDirectCursorDriver.toString());
                    strArr.append(str);
                    strArr.append(i);
                    Log.v(str4, strArr.toString());
                }
            }
            return new CrossProcessCursorWrapper(cursorFactory);
        }
        throw new IllegalStateException("database not open");
    }

    public Cursor rawQuery(String str, String[] strArr, int i, int i2) {
        CursorWrapper cursorWrapper = (CursorWrapper) rawQueryWithFactory(null, str, strArr, null);
        ((SQLiteCursor) cursorWrapper.getWrappedCursor()).setLoadStyle(i, i2);
        return cursorWrapper;
    }

    public long insert(java.lang.String r2, java.lang.String r3, android.content.ContentValues r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = 0;
        r2 = r1.insertWithOnConflict(r2, r3, r4, r0);	 Catch:{ SQLException -> 0x0006 }
        return r2;
    L_0x0006:
        r2 = -1;
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: net.sqlcipher.database.SQLiteDatabase.insert(java.lang.String, java.lang.String, android.content.ContentValues):long");
    }

    public long insertOrThrow(String str, String str2, ContentValues contentValues) throws SQLException {
        return insertWithOnConflict(str, str2, contentValues, 0);
    }

    public long replace(java.lang.String r2, java.lang.String r3, android.content.ContentValues r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = 5;
        r2 = r1.insertWithOnConflict(r2, r3, r4, r0);	 Catch:{ SQLException -> 0x0006 }
        return r2;
    L_0x0006:
        r2 = -1;
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: net.sqlcipher.database.SQLiteDatabase.replace(java.lang.String, java.lang.String, android.content.ContentValues):long");
    }

    public long replaceOrThrow(String str, String str2, ContentValues contentValues) throws SQLException {
        return insertWithOnConflict(str, str2, contentValues, 5);
    }

    public long insertWithOnConflict(String str, String str2, ContentValues contentValues, int i) {
        if (isOpen()) {
            StringBuilder stringBuilder = new StringBuilder(Constants.ERR_PUBLISH_STREAM_NUM_REACH_LIMIT);
            stringBuilder.append("INSERT");
            stringBuilder.append(CONFLICT_VALUES[i]);
            stringBuilder.append(" INTO ");
            stringBuilder.append(str);
            str = new StringBuilder(40);
            int i2 = 0;
            SQLiteProgram sQLiteProgram = null;
            if (contentValues == null || contentValues.size() <= 0) {
                contentValues = new StringBuilder();
                contentValues.append("(");
                contentValues.append(str2);
                contentValues.append(") ");
                stringBuilder.append(contentValues.toString());
                str.append("NULL");
                str2 = sQLiteProgram;
            } else {
                String<Entry> valueSet = contentValues.valueSet();
                stringBuilder.append('(');
                i = 0;
                for (Entry key : valueSet) {
                    if (i != 0) {
                        i = ", ";
                        stringBuilder.append(i);
                        str.append(i);
                    }
                    stringBuilder.append((String) key.getKey());
                    str.append(63);
                    i = 1;
                }
                stringBuilder.append(')');
            }
            stringBuilder.append(" VALUES(");
            stringBuilder.append(str);
            stringBuilder.append(");");
            lock();
            try {
                sQLiteProgram = compileStatement(stringBuilder.toString());
                if (str2 != null) {
                    str = str2.size();
                    str2 = str2.iterator();
                    while (i2 < str) {
                        i2++;
                        DatabaseUtils.bindObjectToProgram(sQLiteProgram, i2, ((Entry) str2.next()).getValue());
                    }
                }
                sQLiteProgram.execute();
                str = lastChangeCount() > null ? lastInsertRow() : -1;
                if (sQLiteProgram != null) {
                    sQLiteProgram.close();
                }
                unlock();
                return str;
            } catch (String str3) {
                onCorruption();
                throw str3;
            } catch (Throwable th) {
                if (sQLiteProgram != null) {
                    sQLiteProgram.close();
                }
                unlock();
            }
        } else {
            throw new IllegalStateException("database not open");
        }
    }

    public int delete(String str, String str2, String[] strArr) {
        lock();
        SQLiteProgram sQLiteProgram = null;
        try {
            if (isOpen()) {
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
                sQLiteProgram = compileStatement(stringBuilder.toString());
                if (strArr != null) {
                    str = strArr.length;
                    str2 = null;
                    while (str2 < str) {
                        int i = str2 + 1;
                        DatabaseUtils.bindObjectToProgram(sQLiteProgram, i, strArr[str2]);
                        str2 = i;
                    }
                }
                sQLiteProgram.execute();
                str = lastChangeCount();
                if (sQLiteProgram != null) {
                    sQLiteProgram.close();
                }
                unlock();
                return str;
            }
            throw new IllegalStateException("database not open");
        } catch (String str3) {
            onCorruption();
            throw str3;
        } catch (Throwable th) {
            if (sQLiteProgram != null) {
                sQLiteProgram.close();
            }
            unlock();
        }
    }

    public int update(String str, ContentValues contentValues, String str2, String[] strArr) {
        return updateWithOnConflict(str, contentValues, str2, strArr, 0);
    }

    public int updateWithOnConflict(String str, ContentValues contentValues, String str2, String[] strArr, int i) {
        if (contentValues == null || contentValues.size() == 0) {
            throw new IllegalArgumentException("Empty values");
        }
        StringBuilder stringBuilder = new StringBuilder(120);
        stringBuilder.append("UPDATE ");
        stringBuilder.append(CONFLICT_VALUES[i]);
        stringBuilder.append(str);
        stringBuilder.append(" SET ");
        str = contentValues.valueSet();
        contentValues = str.iterator();
        while (contentValues.hasNext() != 0) {
            stringBuilder.append((String) ((Entry) contentValues.next()).getKey());
            stringBuilder.append("=?");
            if (contentValues.hasNext() != 0) {
                stringBuilder.append(", ");
            }
        }
        if (TextUtils.isEmpty(str2) == null) {
            stringBuilder.append(" WHERE ");
            stringBuilder.append(str2);
        }
        contentValues = null;
        lock();
        try {
            if (isOpen() != null) {
                contentValues = compileStatement(stringBuilder.toString());
                str2 = str.size();
                str = str.iterator();
                int i2 = 1;
                for (int i3 = 0; i3 < str2; i3++) {
                    DatabaseUtils.bindObjectToProgram(contentValues, i2, ((Entry) str.next()).getValue());
                    i2++;
                }
                if (strArr != null) {
                    for (String str22 : strArr) {
                        contentValues.bindString(i2, str22);
                        i2++;
                    }
                }
                contentValues.execute();
                str = lastChangeCount();
                if (contentValues != null) {
                    contentValues.close();
                }
                unlock();
                return str;
            }
            throw new IllegalStateException("database not open");
        } catch (String str3) {
            onCorruption();
            throw str3;
        } catch (String str32) {
            throw str32;
        } catch (Throwable th) {
            if (contentValues != null) {
                contentValues.close();
            }
            unlock();
        }
    }

    public void execSQL(String str) throws SQLException {
        SystemClock.uptimeMillis();
        lock();
        try {
            if (isOpen()) {
                native_execSQL(str);
                unlock();
                return;
            }
            throw new IllegalStateException("database not open");
        } catch (String str2) {
            onCorruption();
            throw str2;
        } catch (Throwable th) {
            unlock();
        }
    }

    public void rawExecSQL(String str) {
        SystemClock.uptimeMillis();
        lock();
        try {
            if (isOpen()) {
                native_rawExecSQL(str);
                unlock();
                return;
            }
            throw new IllegalStateException("database not open");
        } catch (String str2) {
            onCorruption();
            throw str2;
        } catch (Throwable th) {
            unlock();
        }
    }

    public void execSQL(String str, Object[] objArr) throws SQLException {
        if (objArr != null) {
            SystemClock.uptimeMillis();
            lock();
            SQLiteProgram sQLiteProgram = null;
            try {
                if (isOpen()) {
                    sQLiteProgram = compileStatement(str);
                    if (objArr != null) {
                        str = objArr.length;
                        int i = 0;
                        while (i < str) {
                            int i2 = i + 1;
                            DatabaseUtils.bindObjectToProgram(sQLiteProgram, i2, objArr[i]);
                            i = i2;
                        }
                    }
                    sQLiteProgram.execute();
                    if (sQLiteProgram != null) {
                        sQLiteProgram.close();
                    }
                    unlock();
                    return;
                }
                throw new IllegalStateException("database not open");
            } catch (String str2) {
                onCorruption();
                throw str2;
            } catch (Throwable th) {
                if (sQLiteProgram != null) {
                    sQLiteProgram.close();
                }
                unlock();
            }
        } else {
            throw new IllegalArgumentException("Empty bindArgs");
        }
    }

    protected void finalize() {
        if (isOpen()) {
            closeClosable();
            onAllReferencesReleased();
        }
    }

    public SQLiteDatabase(String str, char[] cArr, CursorFactory cursorFactory, int i) {
        this(str, cursorFactory, i, null);
        openDatabaseInternal(cArr, null);
    }

    public SQLiteDatabase(String str, char[] cArr, CursorFactory cursorFactory, int i, SQLiteDatabaseHook sQLiteDatabaseHook) {
        this(str, cursorFactory, i, null);
        openDatabaseInternal(cArr, sQLiteDatabaseHook);
    }

    public SQLiteDatabase(String str, byte[] bArr, CursorFactory cursorFactory, int i, SQLiteDatabaseHook sQLiteDatabaseHook) {
        this(str, cursorFactory, i, null);
        openDatabaseInternal(bArr, sQLiteDatabaseHook);
    }

    private SQLiteDatabase(String str, CursorFactory cursorFactory, int i, DatabaseErrorHandler databaseErrorHandler) {
        this.mLock = new ReentrantLock(true);
        this.mLockAcquiredWallTime = 0;
        this.mLockAcquiredThreadTime = 0;
        this.mLastLockMessageTime = 0;
        this.mLastSqlStatement = null;
        this.mNativeHandle = 0;
        this.mTempTableSequence = 0;
        this.mPathForLogs = null;
        this.mCompiledQueries = new HashMap();
        this.mMaxSqlCacheSize = 250;
        this.mTimeOpened = null;
        this.mTimeClosed = null;
        this.mStackTrace = null;
        this.mLockingEnabled = true;
        this.mSyncUpdateInfo = new HashMap();
        if (str != null) {
            this.mFlags = i;
            this.mPath = str;
            this.mSlowQueryThreshold = -1;
            this.mStackTrace = new DatabaseObjectNotClosedException().fillInStackTrace();
            this.mFactory = cursorFactory;
            this.mPrograms = new WeakHashMap();
            this.mErrorHandler = databaseErrorHandler;
            return;
        }
        throw new IllegalArgumentException("path should not be null");
    }

    private void openDatabaseInternal(char[] cArr, SQLiteDatabaseHook sQLiteDatabaseHook) {
        openDatabaseInternal(getBytes(cArr), sQLiteDatabaseHook);
    }

    private void openDatabaseInternal(final byte[] bArr, SQLiteDatabaseHook sQLiteDatabaseHook) {
        dbopen(this.mPath, this.mFlags);
        Object obj = 1;
        try {
            keyDatabase(sQLiteDatabaseHook, new Runnable() {
                public void run() {
                    byte[] bArr = bArr;
                    if (bArr != null && bArr.length > 0) {
                        SQLiteDatabase.this.key(bArr);
                    }
                }
            });
            return;
        } catch (RuntimeException e) {
            final char[] chars = getChars(bArr);
            if (containsNull(chars)) {
                keyDatabase(sQLiteDatabaseHook, new Runnable() {
                    public void run() {
                        if (bArr != null) {
                            SQLiteDatabase.this.key_mutf8(chars);
                        }
                    }
                });
                if (bArr != null && bArr.length > null) {
                    rekey(bArr);
                }
                if (chars == null) {
                    return;
                }
                if (chars.length > null) {
                    Arrays.fill(chars, '\u0000');
                    return;
                }
                return;
            }
            throw e;
        } catch (Throwable th) {
            bArr = th;
            obj = null;
        }
        if (obj != null) {
            dbclose();
            if (SQLiteDebug.DEBUG_SQL_CACHE != null) {
                this.mTimeClosed = getTime();
            }
        }
        throw bArr;
    }

    private boolean containsNull(char[] cArr) {
        if (cArr == null || cArr.length <= 0) {
            return false;
        }
        for (char c : cArr) {
            if (c == '\u0000') {
                return true;
            }
        }
        return false;
    }

    private void keyDatabase(SQLiteDatabaseHook sQLiteDatabaseHook, Runnable runnable) {
        if (sQLiteDatabaseHook != null) {
            sQLiteDatabaseHook.preKey(this);
        }
        if (runnable != null) {
            runnable.run();
        }
        if (sQLiteDatabaseHook != null) {
            sQLiteDatabaseHook.postKey(this);
        }
        if (SQLiteDebug.DEBUG_SQL_CACHE != null) {
            this.mTimeOpened = getTime();
        }
        try {
            sQLiteDatabaseHook = rawQuery("select count(*) from sqlite_master;", new String[0]);
            if (sQLiteDatabaseHook != null) {
                sQLiteDatabaseHook.moveToFirst();
                sQLiteDatabaseHook.getInt(0);
                sQLiteDatabaseHook.close();
            }
        } catch (SQLiteDatabaseHook sQLiteDatabaseHook2) {
            throw sQLiteDatabaseHook2;
        }
    }

    private String getTime() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS ", Locale.US).format(Long.valueOf(System.currentTimeMillis()));
    }

    public boolean isReadOnly() {
        return (this.mFlags & 1) == 1;
    }

    public boolean isOpen() {
        return this.mNativeHandle != 0;
    }

    public boolean needUpgrade(int i) {
        return i > getVersion();
    }

    public final String getPath() {
        return this.mPath;
    }

    private String getPathForLogs() {
        String str = this.mPathForLogs;
        if (str != null) {
            return str;
        }
        str = this.mPath;
        if (str == null) {
            return null;
        }
        if (str.indexOf(64) == -1) {
            this.mPathForLogs = this.mPath;
        } else {
            this.mPathForLogs = EMAIL_IN_DB_PATTERN.matcher(this.mPath).replaceAll("XX@YY");
        }
        return this.mPathForLogs;
    }

    public void setLocale(Locale locale) {
        lock();
        try {
            native_setLocale(locale.toString(), this.mFlags);
        } finally {
            unlock();
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    void addToCompiledQueries(java.lang.String r4, net.sqlcipher.database.SQLiteCompiledSql r5) {
        /*
        r3 = this;
        r0 = r3.mMaxSqlCacheSize;
        if (r0 != 0) goto L_0x0007;
    L_0x0004:
        r4 = net.sqlcipher.database.SQLiteDebug.DEBUG_SQL_CACHE;
        return;
    L_0x0007:
        r0 = r3.mCompiledQueries;
        monitor-enter(r0);
        r1 = r3.mCompiledQueries;	 Catch:{ all -> 0x0030 }
        r1 = r1.get(r4);	 Catch:{ all -> 0x0030 }
        r1 = (net.sqlcipher.database.SQLiteCompiledSql) r1;	 Catch:{ all -> 0x0030 }
        if (r1 == 0) goto L_0x0016;
    L_0x0014:
        monitor-exit(r0);	 Catch:{ all -> 0x0030 }
        return;
    L_0x0016:
        r1 = r3.mCompiledQueries;	 Catch:{ all -> 0x0030 }
        r1 = r1.size();	 Catch:{ all -> 0x0030 }
        r2 = r3.mMaxSqlCacheSize;	 Catch:{ all -> 0x0030 }
        if (r1 != r2) goto L_0x0027;
    L_0x0020:
        r4 = r3.mCacheFullWarnings;	 Catch:{ all -> 0x0030 }
        r5 = 1;
        r4 = r4 + r5;
        r3.mCacheFullWarnings = r4;	 Catch:{ all -> 0x0030 }
        goto L_0x002e;
    L_0x0027:
        r1 = r3.mCompiledQueries;	 Catch:{ all -> 0x0030 }
        r1.put(r4, r5);	 Catch:{ all -> 0x0030 }
        r4 = net.sqlcipher.database.SQLiteDebug.DEBUG_SQL_CACHE;	 Catch:{ all -> 0x0030 }
    L_0x002e:
        monitor-exit(r0);	 Catch:{ all -> 0x0030 }
        return;
    L_0x0030:
        r4 = move-exception;
        monitor-exit(r0);	 Catch:{ all -> 0x0030 }
        throw r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: net.sqlcipher.database.SQLiteDatabase.addToCompiledQueries(java.lang.String, net.sqlcipher.database.SQLiteCompiledSql):void");
    }

    private void deallocCachedSqlStatements() {
        synchronized (this.mCompiledQueries) {
            for (SQLiteCompiledSql releaseSqlStatement : this.mCompiledQueries.values()) {
                releaseSqlStatement.releaseSqlStatement();
            }
            this.mCompiledQueries.clear();
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    net.sqlcipher.database.SQLiteCompiledSql getCompiledStatementForSql(java.lang.String r4) {
        /*
        r3 = this;
        r0 = r3.mCompiledQueries;
        monitor-enter(r0);
        r1 = r3.mMaxSqlCacheSize;	 Catch:{ all -> 0x002b }
        if (r1 != 0) goto L_0x000c;
    L_0x0007:
        r4 = net.sqlcipher.database.SQLiteDebug.DEBUG_SQL_CACHE;	 Catch:{ all -> 0x002b }
        r4 = 0;
        monitor-exit(r0);	 Catch:{ all -> 0x002b }
        return r4;
    L_0x000c:
        r1 = r3.mCompiledQueries;	 Catch:{ all -> 0x002b }
        r4 = r1.get(r4);	 Catch:{ all -> 0x002b }
        r4 = (net.sqlcipher.database.SQLiteCompiledSql) r4;	 Catch:{ all -> 0x002b }
        r1 = 1;
        if (r4 == 0) goto L_0x0019;
    L_0x0017:
        r2 = 1;
        goto L_0x001a;
    L_0x0019:
        r2 = 0;
    L_0x001a:
        monitor-exit(r0);	 Catch:{ all -> 0x002b }
        if (r2 == 0) goto L_0x0023;
    L_0x001d:
        r0 = r3.mNumCacheHits;
        r0 = r0 + r1;
        r3.mNumCacheHits = r0;
        goto L_0x0028;
    L_0x0023:
        r0 = r3.mNumCacheMisses;
        r0 = r0 + r1;
        r3.mNumCacheMisses = r0;
    L_0x0028:
        r0 = net.sqlcipher.database.SQLiteDebug.DEBUG_SQL_CACHE;
        return r4;
    L_0x002b:
        r4 = move-exception;
        monitor-exit(r0);	 Catch:{ all -> 0x002b }
        throw r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: net.sqlcipher.database.SQLiteDatabase.getCompiledStatementForSql(java.lang.String):net.sqlcipher.database.SQLiteCompiledSql");
    }

    public boolean isInCompiledSqlCache(String str) {
        synchronized (this.mCompiledQueries) {
            str = this.mCompiledQueries.containsKey(str);
        }
        return str;
    }

    public void purgeFromCompiledSqlCache(String str) {
        synchronized (this.mCompiledQueries) {
            this.mCompiledQueries.remove(str);
        }
    }

    public void resetCompiledSqlCache() {
        synchronized (this.mCompiledQueries) {
            this.mCompiledQueries.clear();
        }
    }

    public synchronized int getMaxSqlCacheSize() {
        return this.mMaxSqlCacheSize;
    }

    public synchronized void setMaxSqlCacheSize(int i) {
        if (i > 250 || i < 0) {
            throw new IllegalStateException("expected value between 0 and 250");
        } else if (i >= this.mMaxSqlCacheSize) {
            this.mMaxSqlCacheSize = i;
        } else {
            throw new IllegalStateException("cannot set cacheSize to a value less than the value set with previous setMaxSqlCacheSize() call.");
        }
    }

    public static byte[] getBytes(char[] cArr) {
        if (cArr != null) {
            if (cArr.length != 0) {
                cArr = Charset.forName("UTF-8").encode(CharBuffer.wrap(cArr));
                byte[] bArr = new byte[cArr.limit()];
                cArr.get(bArr);
                return bArr;
            }
        }
        return null;
    }

    public static char[] getChars(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length != 0) {
                bArr = Charset.forName("UTF-8").decode(ByteBuffer.wrap(bArr));
                char[] cArr = new char[bArr.limit()];
                bArr.get(cArr);
                return cArr;
            }
        }
        return null;
    }

    private void beginTransactionWithListenerInternal(SQLiteTransactionListener sQLiteTransactionListener, SQLiteDatabaseTransactionType sQLiteDatabaseTransactionType) {
        lockForced();
        if (isOpen()) {
            try {
                if (this.mLock.getHoldCount() <= 1) {
                    if (sQLiteDatabaseTransactionType == SQLiteDatabaseTransactionType.Exclusive) {
                        execSQL("BEGIN EXCLUSIVE;");
                    } else if (sQLiteDatabaseTransactionType == SQLiteDatabaseTransactionType.Immediate) {
                        execSQL("BEGIN IMMEDIATE;");
                    } else if (sQLiteDatabaseTransactionType == SQLiteDatabaseTransactionType.Deferred) {
                        execSQL("BEGIN DEFERRED;");
                    } else {
                        throw new IllegalArgumentException(String.format("%s is an unsupported transaction type", new Object[]{sQLiteDatabaseTransactionType}));
                    }
                    this.mTransactionListener = sQLiteTransactionListener;
                    this.mTransactionIsSuccessful = true;
                    this.mInnerTransactionIsSuccessful = false;
                    if (sQLiteTransactionListener != null) {
                        sQLiteTransactionListener.onBegin();
                    }
                } else if (this.mInnerTransactionIsSuccessful != null) {
                    throw new IllegalStateException("Cannot call beginTransaction between calling setTransactionSuccessful and endTransaction");
                }
            } catch (SQLiteTransactionListener sQLiteTransactionListener2) {
                execSQL("ROLLBACK;");
                throw sQLiteTransactionListener2;
            } catch (Throwable th) {
                unlockForced();
            }
        } else {
            throw new IllegalStateException("database not open");
        }
    }

    static ArrayList<DbStats> getDbStats() {
        ArrayList<DbStats> arrayList = new ArrayList();
        Iterator it = getActiveDatabases().iterator();
        while (it.hasNext()) {
            SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) it.next();
            if (sQLiteDatabase != null) {
                if (sQLiteDatabase.isOpen()) {
                    int native_getDbLookaside = sQLiteDatabase.native_getDbLookaside();
                    String path = sQLiteDatabase.getPath();
                    String str = "/";
                    int lastIndexOf = path.lastIndexOf(str);
                    path = path.substring(lastIndexOf != -1 ? lastIndexOf + 1 : 0);
                    ArrayList attachedDbs = getAttachedDbs(sQLiteDatabase);
                    if (attachedDbs != null) {
                        int i = native_getDbLookaside;
                        for (native_getDbLookaside = 0; native_getDbLookaside < attachedDbs.size(); native_getDbLookaside++) {
                            String str2;
                            Pair pair = (Pair) attachedDbs.get(native_getDbLookaside);
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append((String) pair.first);
                            stringBuilder.append(".page_count;");
                            long pragmaVal = getPragmaVal(sQLiteDatabase, stringBuilder.toString());
                            if (native_getDbLookaside == 0) {
                                str2 = path;
                            } else {
                                StringBuilder stringBuilder2 = new StringBuilder();
                                stringBuilder2.append("  (attached) ");
                                stringBuilder2.append((String) pair.first);
                                String stringBuilder3 = stringBuilder2.toString();
                                if (((String) pair.second).trim().length() > 0) {
                                    int lastIndexOf2 = ((String) pair.second).lastIndexOf(str);
                                    StringBuilder stringBuilder4 = new StringBuilder();
                                    stringBuilder4.append(stringBuilder3);
                                    stringBuilder4.append(" : ");
                                    stringBuilder4.append(((String) pair.second).substring(lastIndexOf2 != -1 ? lastIndexOf2 + 1 : 0));
                                    stringBuilder3 = stringBuilder4.toString();
                                }
                                str2 = stringBuilder3;
                                i = 0;
                            }
                            if (pragmaVal > 0) {
                                arrayList.add(new DbStats(str2, pragmaVal, sQLiteDatabase.getPageSize(), i));
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    private static ArrayList<SQLiteDatabase> getActiveDatabases() {
        ArrayList<SQLiteDatabase> arrayList = new ArrayList();
        synchronized (sActiveDatabases) {
            arrayList.addAll(sActiveDatabases.keySet());
        }
        return arrayList;
    }

    private static long getPragmaVal(SQLiteDatabase sQLiteDatabase, String str) {
        if (!sQLiteDatabase.isOpen()) {
            return null;
        }
        SQLiteProgram sQLiteProgram = null;
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("PRAGMA ");
            stringBuilder.append(str);
            SQLiteProgram sQLiteStatement = new SQLiteStatement(sQLiteDatabase, stringBuilder.toString());
            try {
                sQLiteDatabase = sQLiteStatement.simpleQueryForLong();
                sQLiteStatement.close();
                return sQLiteDatabase;
            } catch (Throwable th) {
                sQLiteDatabase = th;
                sQLiteProgram = sQLiteStatement;
                if (sQLiteProgram != null) {
                    sQLiteProgram.close();
                }
                throw sQLiteDatabase;
            }
        } catch (Throwable th2) {
            sQLiteDatabase = th2;
            if (sQLiteProgram != null) {
                sQLiteProgram.close();
            }
            throw sQLiteDatabase;
        }
    }

    private static ArrayList<Pair<String, String>> getAttachedDbs(SQLiteDatabase sQLiteDatabase) {
        if (!sQLiteDatabase.isOpen()) {
            return null;
        }
        ArrayList<Pair<String, String>> arrayList = new ArrayList();
        sQLiteDatabase = sQLiteDatabase.rawQuery("pragma database_list;", null);
        while (sQLiteDatabase.moveToNext()) {
            arrayList.add(new Pair(sQLiteDatabase.getString(1), sQLiteDatabase.getString(2)));
        }
        sQLiteDatabase.close();
        return arrayList;
    }

    private Pair<Boolean, String> getResultFromPragma(String str) {
        str = rawQuery(str, new Object[0]);
        if (str == null) {
            return new Pair(Boolean.valueOf(false), "");
        }
        str.moveToFirst();
        String string = str.getString(0);
        str.close();
        return new Pair(Boolean.valueOf(true), string);
    }
}
