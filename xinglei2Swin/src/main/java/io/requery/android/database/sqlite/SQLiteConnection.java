package io.requery.android.database.sqlite;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.database.sqlite.SQLiteBindOrColumnIndexOutOfRangeException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.os.Build.VERSION;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.util.Printer;
import androidx.collection.LruCache;
import androidx.core.os.CancellationSignal;
import androidx.core.os.CancellationSignal.OnCancelListener;
import com.alipay.sdk.util.e;
import com.amazonaws.services.s3.internal.Constants;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import com.slzhibo.library.analytics.util.DateFormatUtils;
import com.slzhibo.library.utils.ConstantUtils;
import io.requery.android.database.CursorWindow;
import io.requery.android.database.sqlite.SQLiteDebug.DbStats;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Map;
import java.util.Map.Entry;
import java.util.regex.Pattern;

public final class SQLiteConnection implements OnCancelListener {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final boolean DEBUG = false;
    private static final byte[] EMPTY_BYTE_ARRAY = new byte[0];
    private static final String[] EMPTY_STRING_ARRAY = new String[0];
    private static final String TAG = "SQLiteConnection";
    private static final Pattern TRIM_SQL_PATTERN = Pattern.compile("[\\s]*\\n+[\\s]*");
    private int mCancellationSignalAttachCount;
    private final CloseGuard mCloseGuard = CloseGuard.get();
    private final SQLiteDatabaseConfiguration mConfiguration;
    private final int mConnectionId;
    private long mConnectionPtr;
    private final boolean mIsPrimaryConnection;
    private final boolean mIsReadOnlyConnection;
    private boolean mOnlyAllowReadOnlyOperations;
    private final SQLiteConnectionPool mPool;
    private final PreparedStatementCache mPreparedStatementCache;
    private PreparedStatement mPreparedStatementPool;
    private final OperationLog mRecentOperations = new OperationLog();

    private static final class Operation {
        @SuppressLint({"SimpleDateFormat"})
        private static final SimpleDateFormat sDateFormat = new SimpleDateFormat(DateFormatUtils.YYYY_MM_DD_HH_MM_SS_SSS);
        public ArrayList<Object> mBindArgs;
        public int mCookie;
        public long mEndTime;
        public Exception mException;
        public boolean mFinished;
        public String mKind;
        public String mSql;
        public long mStartTime;

        private Operation() {
        }

        public void describe(StringBuilder stringBuilder, boolean z) {
            stringBuilder.append(this.mKind);
            if (this.mFinished) {
                stringBuilder.append(" took ");
                stringBuilder.append(this.mEndTime - this.mStartTime);
                stringBuilder.append("ms");
            } else {
                stringBuilder.append(" started ");
                stringBuilder.append(System.currentTimeMillis() - this.mStartTime);
                stringBuilder.append("ms ago");
            }
            stringBuilder.append(" - ");
            stringBuilder.append(getStatus());
            String str = "\"";
            if (this.mSql != null) {
                stringBuilder.append(", sql=\"");
                stringBuilder.append(SQLiteConnection.trimSqlForDisplay(this.mSql));
                stringBuilder.append(str);
            }
            if (z) {
                z = this.mBindArgs;
                if (z && z.size()) {
                    stringBuilder.append(", bindArgs=[");
                    z = this.mBindArgs.size();
                    for (boolean z2 = false; z2 < z; z2++) {
                        Object obj = this.mBindArgs.get(z2);
                        if (z2) {
                            stringBuilder.append(", ");
                        }
                        if (obj == null) {
                            stringBuilder.append(Constants.NULL_VERSION_ID);
                        } else if (obj instanceof byte[]) {
                            stringBuilder.append("<byte[]>");
                        } else if (obj instanceof String) {
                            stringBuilder.append(str);
                            stringBuilder.append((String) obj);
                            stringBuilder.append(str);
                        } else {
                            stringBuilder.append(obj);
                        }
                    }
                    stringBuilder.append("]");
                }
            }
            if (this.mException) {
                stringBuilder.append(", exception=\"");
                stringBuilder.append(this.mException.getMessage());
                stringBuilder.append(str);
            }
        }

        private String getStatus() {
            if (!this.mFinished) {
                return "running";
            }
            return this.mException != null ? e.a : "succeeded";
        }

        private String getFormattedStartTime() {
            return sDateFormat.format(new Date(this.mStartTime));
        }
    }

    private static final class OperationLog {
        private static final int COOKIE_GENERATION_SHIFT = 8;
        private static final int COOKIE_INDEX_MASK = 255;
        private static final int MAX_RECENT_OPERATIONS = 20;
        private int mGeneration;
        private int mIndex;
        private final Operation[] mOperations;

        private OperationLog() {
            this.mOperations = new Operation[20];
        }

        public int beginOperation(String str, String str2, Object[] objArr) {
            synchronized (this.mOperations) {
                int i = (this.mIndex + 1) % 20;
                Operation operation = this.mOperations[i];
                int i2 = 0;
                if (operation == null) {
                    operation = new Operation();
                    this.mOperations[i] = operation;
                } else {
                    operation.mFinished = false;
                    operation.mException = null;
                    if (operation.mBindArgs != null) {
                        operation.mBindArgs.clear();
                    }
                }
                operation.mStartTime = System.currentTimeMillis();
                operation.mKind = str;
                operation.mSql = str2;
                if (objArr != null) {
                    if (operation.mBindArgs == null) {
                        operation.mBindArgs = new ArrayList();
                    } else {
                        operation.mBindArgs.clear();
                    }
                    str = objArr.length;
                    while (i2 < str) {
                        str2 = objArr[i2];
                        if (str2 == null || !(str2 instanceof byte[])) {
                            operation.mBindArgs.add(str2);
                        } else {
                            operation.mBindArgs.add(SQLiteConnection.EMPTY_BYTE_ARRAY);
                        }
                        i2++;
                    }
                }
                operation.mCookie = newOperationCookieLocked(i);
                this.mIndex = i;
                str = operation.mCookie;
            }
            return str;
        }

        public void failOperation(int i, Exception exception) {
            synchronized (this.mOperations) {
                i = getOperationLocked(i);
                if (i != 0) {
                    i.mException = exception;
                }
            }
        }

        public void endOperation(int i) {
            synchronized (this.mOperations) {
                if (endOperationDeferLogLocked(i)) {
                    logOperationLocked(i, null);
                }
            }
        }

        public boolean endOperationDeferLog(int i) {
            synchronized (this.mOperations) {
                i = endOperationDeferLogLocked(i);
            }
            return i;
        }

        public void logOperation(int i, String str) {
            synchronized (this.mOperations) {
                logOperationLocked(i, str);
            }
        }

        private boolean endOperationDeferLogLocked(int i) {
            i = getOperationLocked(i);
            if (i != 0) {
                i.mEndTime = System.currentTimeMillis();
                i.mFinished = true;
            }
            return false;
        }

        private void logOperationLocked(int i, String str) {
            i = getOperationLocked(i);
            if (i != 0) {
                StringBuilder stringBuilder = new StringBuilder();
                i.describe(stringBuilder, false);
                if (str != null) {
                    stringBuilder.append(", ");
                    stringBuilder.append(str);
                }
                Log.d(SQLiteConnection.TAG, stringBuilder.toString());
            }
        }

        private int newOperationCookieLocked(int i) {
            int i2 = this.mGeneration;
            this.mGeneration = i2 + 1;
            return i | (i2 << 8);
        }

        private Operation getOperationLocked(int i) {
            Operation operation = this.mOperations[i & 255];
            return operation.mCookie == i ? operation : null;
        }

        public String describeCurrentOperation() {
            synchronized (this.mOperations) {
                Operation operation = this.mOperations[this.mIndex];
                if (operation == null || operation.mFinished) {
                    return null;
                }
                StringBuilder stringBuilder = new StringBuilder();
                operation.describe(stringBuilder, false);
                String stringBuilder2 = stringBuilder.toString();
                return stringBuilder2;
            }
        }

        public void dump(Printer printer, boolean z) {
            synchronized (this.mOperations) {
                printer.println("  Most recently executed operations:");
                int i = this.mIndex;
                Operation operation = this.mOperations[i];
                if (operation != null) {
                    int i2 = 0;
                    do {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("    ");
                        stringBuilder.append(i2);
                        stringBuilder.append(": [");
                        stringBuilder.append(operation.getFormattedStartTime());
                        stringBuilder.append("] ");
                        operation.describe(stringBuilder, z);
                        printer.println(stringBuilder.toString());
                        i = i > 0 ? i - 1 : 19;
                        i2++;
                        operation = this.mOperations[i];
                        if (operation == null) {
                            break;
                        }
                    } while (i2 < 20);
                } else {
                    printer.println("    <none>");
                }
            }
        }
    }

    private static final class PreparedStatement {
        public boolean mInCache;
        public boolean mInUse;
        public int mNumParameters;
        public PreparedStatement mPoolNext;
        public boolean mReadOnly;
        public String mSql;
        public long mStatementPtr;
        public int mType;

        private PreparedStatement() {
        }
    }

    private final class PreparedStatementCache extends LruCache<String, PreparedStatement> {
        public PreparedStatementCache(int i) {
            super(i);
        }

        protected void entryRemoved(boolean z, String str, PreparedStatement preparedStatement, PreparedStatement preparedStatement2) {
            preparedStatement.mInCache = false;
            if (!preparedStatement.mInUse) {
                SQLiteConnection.this.finalizePreparedStatement(preparedStatement);
            }
        }

        public void dump(Printer printer) {
            printer.println("  Prepared statement cache:");
            Map snapshot = snapshot();
            if (snapshot.isEmpty()) {
                printer.println("    <none>");
                return;
            }
            int i = 0;
            for (Entry entry : snapshot.entrySet()) {
                PreparedStatement preparedStatement = (PreparedStatement) entry.getValue();
                if (preparedStatement.mInCache) {
                    String str = (String) entry.getKey();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("    ");
                    stringBuilder.append(i);
                    stringBuilder.append(": statementPtr=0x");
                    stringBuilder.append(Long.toHexString(preparedStatement.mStatementPtr));
                    stringBuilder.append(", numParameters=");
                    stringBuilder.append(preparedStatement.mNumParameters);
                    stringBuilder.append(", type=");
                    stringBuilder.append(preparedStatement.mType);
                    stringBuilder.append(", readOnly=");
                    stringBuilder.append(preparedStatement.mReadOnly);
                    stringBuilder.append(", sql=\"");
                    stringBuilder.append(SQLiteConnection.trimSqlForDisplay(str));
                    stringBuilder.append("\"");
                    printer.println(stringBuilder.toString());
                }
                i++;
            }
        }
    }

    private static boolean isCacheable(int i) {
        return i != 2 ? i == 1 : true;
    }

    private static native void nativeBindBlob(long j, long j2, int i, byte[] bArr);

    private static native void nativeBindDouble(long j, long j2, int i, double d);

    private static native void nativeBindLong(long j, long j2, int i, long j3);

    private static native void nativeBindNull(long j, long j2, int i);

    private static native void nativeBindString(long j, long j2, int i, String str);

    private static native void nativeCancel(long j);

    private static native void nativeClose(long j);

    private static native void nativeExecute(long j, long j2);

    private static native int nativeExecuteForBlobFileDescriptor(long j, long j2);

    private static native int nativeExecuteForChangedRowCount(long j, long j2);

    private static native long nativeExecuteForCursorWindow(long j, long j2, long j3, int i, int i2, boolean z);

    private static native long nativeExecuteForLastInsertedRowId(long j, long j2);

    private static native long nativeExecuteForLong(long j, long j2);

    private static native String nativeExecuteForString(long j, long j2);

    private static native void nativeFinalizeStatement(long j, long j2);

    private static native int nativeGetColumnCount(long j, long j2);

    private static native String nativeGetColumnName(long j, long j2, int i);

    private static native int nativeGetDbLookaside(long j);

    private static native int nativeGetParameterCount(long j, long j2);

    private static native boolean nativeHasCodec();

    private static native boolean nativeIsReadOnly(long j, long j2);

    private static native void nativeLoadExtension(long j, String str, String str2);

    private static native long nativeOpen(String str, int i, String str2, boolean z, boolean z2);

    private static native long nativePrepareStatement(long j, String str);

    private static native void nativeRegisterCustomFunction(long j, SQLiteCustomFunction sQLiteCustomFunction);

    private static native void nativeRegisterFunction(long j, SQLiteFunction sQLiteFunction);

    private static native void nativeRegisterLocalizedCollators(long j, String str);

    private static native void nativeResetCancel(long j, boolean z);

    private static native void nativeResetStatementAndClearBindings(long j, long j2);

    public static boolean hasCodec() {
        return nativeHasCodec();
    }

    private SQLiteConnection(SQLiteConnectionPool sQLiteConnectionPool, SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration, int i, boolean z) {
        this.mPool = sQLiteConnectionPool;
        this.mConfiguration = new SQLiteDatabaseConfiguration(sQLiteDatabaseConfiguration);
        this.mConnectionId = i;
        this.mIsPrimaryConnection = z;
        sQLiteConnectionPool = sQLiteDatabaseConfiguration.openFlags;
        sQLiteDatabaseConfiguration = true;
        if ((sQLiteConnectionPool & 1) == null) {
            sQLiteDatabaseConfiguration = null;
        }
        this.mIsReadOnlyConnection = sQLiteDatabaseConfiguration;
        this.mPreparedStatementCache = new PreparedStatementCache(this.mConfiguration.maxSqlCacheSize);
        this.mCloseGuard.open("close");
    }

    protected void finalize() throws Throwable {
        try {
            if (!(this.mPool == null || this.mConnectionPtr == 0)) {
                this.mPool.onConnectionLeaked();
            }
            dispose(true);
        } finally {
            super.finalize();
        }
    }

    static SQLiteConnection open(SQLiteConnectionPool sQLiteConnectionPool, SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration, int i, boolean z) {
        SQLiteConnection sQLiteConnection = new SQLiteConnection(sQLiteConnectionPool, sQLiteDatabaseConfiguration, i, z);
        try {
            sQLiteConnection.open();
            return sQLiteConnection;
        } catch (SQLiteConnectionPool sQLiteConnectionPool2) {
            sQLiteConnection.dispose(null);
            throw sQLiteConnectionPool2;
        }
    }

    void close() {
        dispose(false);
    }

    private void open() {
        SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration = this.mConfiguration;
        this.mConnectionPtr = nativeOpen(sQLiteDatabaseConfiguration.path, sQLiteDatabaseConfiguration.openFlags & -536870913, sQLiteDatabaseConfiguration.label, SQLiteDebug.DEBUG_SQL_STATEMENTS, SQLiteDebug.DEBUG_SQL_TIME);
        setPageSize();
        setForeignKeyModeFromConfiguration();
        setJournalSizeLimit();
        setAutoCheckpointInterval();
        if (!nativeHasCodec()) {
            setWalModeFromConfiguration();
            setLocaleFromConfiguration();
        }
        int size = this.mConfiguration.customFunctions.size();
        for (int i = 0; i < size; i++) {
            nativeRegisterCustomFunction(this.mConnectionPtr, (SQLiteCustomFunction) this.mConfiguration.customFunctions.get(i));
        }
        size = this.mConfiguration.functions.size();
        for (int i2 = 0; i2 < size; i2++) {
            nativeRegisterFunction(this.mConnectionPtr, (SQLiteFunction) this.mConfiguration.functions.get(i2));
        }
        for (SQLiteCustomExtension sQLiteCustomExtension : this.mConfiguration.customExtensions) {
            nativeLoadExtension(this.mConnectionPtr, sQLiteCustomExtension.path, sQLiteCustomExtension.entryPoint);
        }
    }

    private void dispose(boolean z) {
        CloseGuard closeGuard = this.mCloseGuard;
        if (closeGuard != null) {
            if (z) {
                closeGuard.warnIfOpen();
            }
            this.mCloseGuard.close();
        }
        if (this.mConnectionPtr != 0) {
            z = this.mRecentOperations.beginOperation("close", null, null);
            try {
                this.mPreparedStatementCache.evictAll();
                nativeClose(this.mConnectionPtr);
                this.mConnectionPtr = 0;
            } finally {
                this.mRecentOperations.endOperation(z);
            }
        }
    }

    private void setPageSize() {
        if (!this.mConfiguration.isInMemoryDb() && !this.mIsReadOnlyConnection) {
            long defaultPageSize = (long) SQLiteGlobal.getDefaultPageSize();
            if (executeForLong("PRAGMA page_size", null, null) != defaultPageSize) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("PRAGMA page_size=");
                stringBuilder.append(defaultPageSize);
                execute(stringBuilder.toString(), null, null);
            }
        }
    }

    private void setAutoCheckpointInterval() {
        if (!this.mConfiguration.isInMemoryDb() && !this.mIsReadOnlyConnection) {
            long wALAutoCheckpoint = (long) SQLiteGlobal.getWALAutoCheckpoint();
            if (executeForLong("PRAGMA wal_autocheckpoint", null, null) != wALAutoCheckpoint) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("PRAGMA wal_autocheckpoint=");
                stringBuilder.append(wALAutoCheckpoint);
                executeForLong(stringBuilder.toString(), null, null);
            }
        }
    }

    private void setJournalSizeLimit() {
        if (!this.mConfiguration.isInMemoryDb() && !this.mIsReadOnlyConnection) {
            long journalSizeLimit = (long) SQLiteGlobal.getJournalSizeLimit();
            if (executeForLong("PRAGMA journal_size_limit", null, null) != journalSizeLimit) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("PRAGMA journal_size_limit=");
                stringBuilder.append(journalSizeLimit);
                executeForLong(stringBuilder.toString(), null, null);
            }
        }
    }

    private void setForeignKeyModeFromConfiguration() {
        if (!this.mIsReadOnlyConnection) {
            long j = this.mConfiguration.foreignKeyConstraintsEnabled ? 1 : 0;
            if (executeForLong("PRAGMA foreign_keys", null, null) != j) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("PRAGMA foreign_keys=");
                stringBuilder.append(j);
                execute(stringBuilder.toString(), null, null);
            }
        }
    }

    private void setWalModeFromConfiguration() {
        if (!this.mConfiguration.isInMemoryDb() && !this.mIsReadOnlyConnection) {
            if ((this.mConfiguration.openFlags & 536870912) != 0) {
                setJournalMode("WAL");
                setSyncMode(SQLiteGlobal.getWALSyncMode());
                return;
            }
            setJournalMode(SQLiteGlobal.getDefaultJournalMode());
            setSyncMode(SQLiteGlobal.getDefaultSyncMode());
        }
    }

    private void setSyncMode(String str) {
        if (!canonicalizeSyncMode(executeForString("PRAGMA synchronous", null, null)).equalsIgnoreCase(canonicalizeSyncMode(str))) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("PRAGMA synchronous=");
            stringBuilder.append(str);
            execute(stringBuilder.toString(), null, null);
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String canonicalizeSyncMode(java.lang.String r3) {
        /*
        r0 = r3.hashCode();
        r1 = 2;
        r2 = 1;
        switch(r0) {
            case 48: goto L_0x001e;
            case 49: goto L_0x0014;
            case 50: goto L_0x000a;
            default: goto L_0x0009;
        };
    L_0x0009:
        goto L_0x0028;
    L_0x000a:
        r0 = "2";
        r0 = r3.equals(r0);
        if (r0 == 0) goto L_0x0028;
    L_0x0012:
        r0 = 2;
        goto L_0x0029;
    L_0x0014:
        r0 = "1";
        r0 = r3.equals(r0);
        if (r0 == 0) goto L_0x0028;
    L_0x001c:
        r0 = 1;
        goto L_0x0029;
    L_0x001e:
        r0 = "0";
        r0 = r3.equals(r0);
        if (r0 == 0) goto L_0x0028;
    L_0x0026:
        r0 = 0;
        goto L_0x0029;
    L_0x0028:
        r0 = -1;
    L_0x0029:
        if (r0 == 0) goto L_0x0036;
    L_0x002b:
        if (r0 == r2) goto L_0x0033;
    L_0x002d:
        if (r0 == r1) goto L_0x0030;
    L_0x002f:
        return r3;
    L_0x0030:
        r3 = "FULL";
        return r3;
    L_0x0033:
        r3 = "NORMAL";
        return r3;
    L_0x0036:
        r3 = "OFF";
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.requery.android.database.sqlite.SQLiteConnection.canonicalizeSyncMode(java.lang.String):java.lang.String");
    }

    private void setJournalMode(String str) {
        String executeForString = executeForString("PRAGMA journal_mode", null, null);
        if (!executeForString.equalsIgnoreCase(str)) {
            try {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("PRAGMA journal_mode=");
                stringBuilder.append(str);
                if (executeForString(stringBuilder.toString(), null, null).equalsIgnoreCase(str)) {
                    return;
                }
            } catch (SQLiteException e) {
                if (!(e instanceof SQLiteDatabaseLockedException)) {
                    throw e;
                }
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Could not change the database journal mode of '");
            stringBuilder2.append(this.mConfiguration.label);
            stringBuilder2.append("' from '");
            stringBuilder2.append(executeForString);
            stringBuilder2.append("' to '");
            stringBuilder2.append(str);
            stringBuilder2.append("' because the database is locked.  This usually means that there are other open connections to the database which prevents the database from enabling or disabling write-ahead logging mode.  Proceeding without changing the journal mode.");
            Log.w(TAG, stringBuilder2.toString());
        }
    }

    private void setLocaleFromConfiguration() {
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
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r5 = this;
        r0 = r5.mConfiguration;
        r0 = r0.locale;
        r0 = r0.toString();
        r1 = r5.mConnectionPtr;
        nativeRegisterLocalizedCollators(r1, r0);
        r1 = r5.mIsReadOnlyConnection;
        if (r1 == 0) goto L_0x0012;
    L_0x0011:
        return;
    L_0x0012:
        r1 = "CREATE TABLE IF NOT EXISTS android_metadata (locale TEXT)";	 Catch:{ RuntimeException -> 0x004e }
        r2 = 0;	 Catch:{ RuntimeException -> 0x004e }
        r5.execute(r1, r2, r2);	 Catch:{ RuntimeException -> 0x004e }
        r1 = "SELECT locale FROM android_metadata UNION SELECT NULL ORDER BY locale DESC LIMIT 1";	 Catch:{ RuntimeException -> 0x004e }
        r1 = r5.executeForString(r1, r2, r2);	 Catch:{ RuntimeException -> 0x004e }
        if (r1 == 0) goto L_0x0027;	 Catch:{ RuntimeException -> 0x004e }
    L_0x0020:
        r1 = r1.equals(r0);	 Catch:{ RuntimeException -> 0x004e }
        if (r1 == 0) goto L_0x0027;	 Catch:{ RuntimeException -> 0x004e }
    L_0x0026:
        return;	 Catch:{ RuntimeException -> 0x004e }
    L_0x0027:
        r1 = "BEGIN";	 Catch:{ RuntimeException -> 0x004e }
        r5.execute(r1, r2, r2);	 Catch:{ RuntimeException -> 0x004e }
        r1 = "DELETE FROM android_metadata";	 Catch:{ all -> 0x0047 }
        r5.execute(r1, r2, r2);	 Catch:{ all -> 0x0047 }
        r1 = "INSERT INTO android_metadata (locale) VALUES(?)";	 Catch:{ all -> 0x0047 }
        r3 = 1;	 Catch:{ all -> 0x0047 }
        r3 = new java.lang.Object[r3];	 Catch:{ all -> 0x0047 }
        r4 = 0;	 Catch:{ all -> 0x0047 }
        r3[r4] = r0;	 Catch:{ all -> 0x0047 }
        r5.execute(r1, r3, r2);	 Catch:{ all -> 0x0047 }
        r1 = "REINDEX LOCALIZED";	 Catch:{ all -> 0x0047 }
        r5.execute(r1, r2, r2);	 Catch:{ all -> 0x0047 }
        r1 = "COMMIT";	 Catch:{ RuntimeException -> 0x004e }
        r5.execute(r1, r2, r2);	 Catch:{ RuntimeException -> 0x004e }
        return;	 Catch:{ RuntimeException -> 0x004e }
    L_0x0047:
        r1 = move-exception;	 Catch:{ RuntimeException -> 0x004e }
        r3 = "ROLLBACK";	 Catch:{ RuntimeException -> 0x004e }
        r5.execute(r3, r2, r2);	 Catch:{ RuntimeException -> 0x004e }
        throw r1;	 Catch:{ RuntimeException -> 0x004e }
    L_0x004e:
        r1 = new android.database.sqlite.SQLiteException;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "Failed to change locale for db '";
        r2.append(r3);
        r3 = r5.mConfiguration;
        r3 = r3.label;
        r2.append(r3);
        r3 = "' to '";
        r2.append(r3);
        r2.append(r0);
        r0 = "'.";
        r2.append(r0);
        r0 = r2.toString();
        r1.<init>(r0);
        throw r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.requery.android.database.sqlite.SQLiteConnection.setLocaleFromConfiguration():void");
    }

    public void enableLocalizedCollators() {
        if (nativeHasCodec()) {
            setLocaleFromConfiguration();
        }
    }

    void reconfigure(SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration) {
        int i;
        boolean z = false;
        this.mOnlyAllowReadOnlyOperations = false;
        int size = sQLiteDatabaseConfiguration.customFunctions.size();
        for (i = 0; i < size; i++) {
            SQLiteCustomFunction sQLiteCustomFunction = (SQLiteCustomFunction) sQLiteDatabaseConfiguration.customFunctions.get(i);
            if (!this.mConfiguration.customFunctions.contains(sQLiteCustomFunction)) {
                nativeRegisterCustomFunction(this.mConnectionPtr, sQLiteCustomFunction);
            }
        }
        size = sQLiteDatabaseConfiguration.functions.size();
        for (i = 0; i < size; i++) {
            SQLiteFunction sQLiteFunction = (SQLiteFunction) sQLiteDatabaseConfiguration.functions.get(i);
            if (!this.mConfiguration.functions.contains(sQLiteFunction)) {
                nativeRegisterFunction(this.mConnectionPtr, sQLiteFunction);
            }
        }
        Object obj = sQLiteDatabaseConfiguration.foreignKeyConstraintsEnabled != this.mConfiguration.foreignKeyConstraintsEnabled ? 1 : null;
        if (((sQLiteDatabaseConfiguration.openFlags ^ this.mConfiguration.openFlags) & 536870912) != 0) {
            z = true;
        }
        i = sQLiteDatabaseConfiguration.locale.equals(this.mConfiguration.locale) ^ 1;
        this.mConfiguration.updateParametersFrom(sQLiteDatabaseConfiguration);
        if (obj != null) {
            setForeignKeyModeFromConfiguration();
        }
        if (z) {
            setWalModeFromConfiguration();
        }
        if (i != 0) {
            setLocaleFromConfiguration();
        }
    }

    void setOnlyAllowReadOnlyOperations(boolean z) {
        this.mOnlyAllowReadOnlyOperations = z;
    }

    boolean isPreparedStatementInCache(String str) {
        return this.mPreparedStatementCache.get(str) != null ? true : null;
    }

    public boolean isPrimaryConnection() {
        return this.mIsPrimaryConnection;
    }

    public void prepare(String str, SQLiteStatementInfo sQLiteStatementInfo) {
        if (str != null) {
            int beginOperation = this.mRecentOperations.beginOperation(PlayRecord.FLOW_TAG_PREPARE, str, null);
            try {
                str = acquirePreparedStatement(str);
                if (sQLiteStatementInfo != null) {
                    sQLiteStatementInfo.numParameters = str.mNumParameters;
                    sQLiteStatementInfo.readOnly = str.mReadOnly;
                    int nativeGetColumnCount = nativeGetColumnCount(this.mConnectionPtr, str.mStatementPtr);
                    if (nativeGetColumnCount == 0) {
                        sQLiteStatementInfo.columnNames = EMPTY_STRING_ARRAY;
                    } else {
                        sQLiteStatementInfo.columnNames = new String[nativeGetColumnCount];
                        for (int i = 0; i < nativeGetColumnCount; i++) {
                            sQLiteStatementInfo.columnNames[i] = nativeGetColumnName(this.mConnectionPtr, str.mStatementPtr, i);
                        }
                    }
                }
                releasePreparedStatement(str);
                this.mRecentOperations.endOperation(beginOperation);
            } catch (String str2) {
                try {
                    this.mRecentOperations.failOperation(beginOperation, str2);
                    throw str2;
                } catch (Throwable th) {
                    this.mRecentOperations.endOperation(beginOperation);
                }
            } catch (Throwable th2) {
                releasePreparedStatement(str2);
            }
        } else {
            throw new IllegalArgumentException("sql must not be null.");
        }
    }

    public void execute(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        if (str != null) {
            int beginOperation = this.mRecentOperations.beginOperation("execute", str, objArr);
            try {
                str = acquirePreparedStatement(str);
                try {
                    throwIfStatementForbidden(str);
                    bindArguments(str, objArr);
                    applyBlockGuardPolicy(str);
                    attachCancellationSignal(cancellationSignal);
                    nativeExecute(this.mConnectionPtr, str.mStatementPtr);
                    detachCancellationSignal(cancellationSignal);
                    releasePreparedStatement(str);
                    this.mRecentOperations.endOperation(beginOperation);
                } catch (Throwable th) {
                    releasePreparedStatement(str);
                }
            } catch (String str2) {
                try {
                    this.mRecentOperations.failOperation(beginOperation, str2);
                    throw str2;
                } catch (Throwable th2) {
                    this.mRecentOperations.endOperation(beginOperation);
                }
            }
        } else {
            throw new IllegalArgumentException("sql must not be null.");
        }
    }

    public long executeForLong(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        if (str != null) {
            int beginOperation = this.mRecentOperations.beginOperation("executeForLong", str, objArr);
            try {
                str = acquirePreparedStatement(str);
                try {
                    throwIfStatementForbidden(str);
                    bindArguments(str, objArr);
                    applyBlockGuardPolicy(str);
                    attachCancellationSignal(cancellationSignal);
                    long nativeExecuteForLong = nativeExecuteForLong(this.mConnectionPtr, str.mStatementPtr);
                    detachCancellationSignal(cancellationSignal);
                    releasePreparedStatement(str);
                    this.mRecentOperations.endOperation(beginOperation);
                    return nativeExecuteForLong;
                } catch (Throwable th) {
                    releasePreparedStatement(str);
                }
            } catch (String str2) {
                try {
                    this.mRecentOperations.failOperation(beginOperation, str2);
                    throw str2;
                } catch (Throwable th2) {
                    this.mRecentOperations.endOperation(beginOperation);
                }
            }
        } else {
            throw new IllegalArgumentException("sql must not be null.");
        }
    }

    public String executeForString(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        if (str != null) {
            int beginOperation = this.mRecentOperations.beginOperation("executeForString", str, objArr);
            try {
                str = acquirePreparedStatement(str);
                try {
                    throwIfStatementForbidden(str);
                    bindArguments(str, objArr);
                    applyBlockGuardPolicy(str);
                    attachCancellationSignal(cancellationSignal);
                    objArr = nativeExecuteForString(this.mConnectionPtr, str.mStatementPtr);
                    detachCancellationSignal(cancellationSignal);
                    releasePreparedStatement(str);
                    this.mRecentOperations.endOperation(beginOperation);
                    return objArr;
                } catch (Throwable th) {
                    releasePreparedStatement(str);
                }
            } catch (String str2) {
                try {
                    this.mRecentOperations.failOperation(beginOperation, str2);
                    throw str2;
                } catch (Throwable th2) {
                    this.mRecentOperations.endOperation(beginOperation);
                }
            }
        } else {
            throw new IllegalArgumentException("sql must not be null.");
        }
    }

    public ParcelFileDescriptor executeForBlobFileDescriptor(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        if (str != null) {
            int beginOperation = this.mRecentOperations.beginOperation("executeForBlobFileDescriptor", str, objArr);
            try {
                str = acquirePreparedStatement(str);
                try {
                    throwIfStatementForbidden(str);
                    bindArguments(str, objArr);
                    applyBlockGuardPolicy(str);
                    attachCancellationSignal(cancellationSignal);
                    objArr = nativeExecuteForBlobFileDescriptor(this.mConnectionPtr, str.mStatementPtr);
                    if (VERSION.SDK_INT >= 13) {
                        objArr = objArr >= null ? ParcelFileDescriptor.adoptFd(objArr) : null;
                        detachCancellationSignal(cancellationSignal);
                        releasePreparedStatement(str);
                        this.mRecentOperations.endOperation(beginOperation);
                        return objArr;
                    }
                    throw new UnsupportedOperationException();
                } catch (Throwable th) {
                    releasePreparedStatement(str);
                }
            } catch (String str2) {
                try {
                    this.mRecentOperations.failOperation(beginOperation, str2);
                    throw str2;
                } catch (Throwable th2) {
                    this.mRecentOperations.endOperation(beginOperation);
                }
            }
        } else {
            throw new IllegalArgumentException("sql must not be null.");
        }
    }

    public int executeForChangedRowCount(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        String str2 = "changedRows=";
        if (str != null) {
            int i = 0;
            int beginOperation = this.mRecentOperations.beginOperation("executeForChangedRowCount", str, objArr);
            try {
                str = acquirePreparedStatement(str);
                try {
                    throwIfStatementForbidden(str);
                    bindArguments(str, objArr);
                    applyBlockGuardPolicy(str);
                    attachCancellationSignal(cancellationSignal);
                    i = nativeExecuteForChangedRowCount(this.mConnectionPtr, str.mStatementPtr);
                    detachCancellationSignal(cancellationSignal);
                    releasePreparedStatement(str);
                    if (this.mRecentOperations.endOperationDeferLog(beginOperation) != null) {
                        str = this.mRecentOperations;
                        objArr = new StringBuilder();
                        objArr.append(str2);
                        objArr.append(i);
                        str.logOperation(beginOperation, objArr.toString());
                    }
                    return i;
                } catch (Throwable th) {
                    releasePreparedStatement(str);
                }
            } catch (String str3) {
                try {
                    this.mRecentOperations.failOperation(beginOperation, str3);
                    throw str3;
                } catch (Throwable th2) {
                    if (this.mRecentOperations.endOperationDeferLog(beginOperation) != null) {
                        objArr = this.mRecentOperations;
                        cancellationSignal = new StringBuilder();
                        cancellationSignal.append(str2);
                        cancellationSignal.append(i);
                        objArr.logOperation(beginOperation, cancellationSignal.toString());
                    }
                }
            }
        } else {
            throw new IllegalArgumentException("sql must not be null.");
        }
    }

    public long executeForLastInsertedRowId(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        if (str != null) {
            int beginOperation = this.mRecentOperations.beginOperation("executeForLastInsertedRowId", str, objArr);
            try {
                str = acquirePreparedStatement(str);
                try {
                    throwIfStatementForbidden(str);
                    bindArguments(str, objArr);
                    applyBlockGuardPolicy(str);
                    attachCancellationSignal(cancellationSignal);
                    long nativeExecuteForLastInsertedRowId = nativeExecuteForLastInsertedRowId(this.mConnectionPtr, str.mStatementPtr);
                    detachCancellationSignal(cancellationSignal);
                    releasePreparedStatement(str);
                    this.mRecentOperations.endOperation(beginOperation);
                    return nativeExecuteForLastInsertedRowId;
                } catch (Throwable th) {
                    releasePreparedStatement(str);
                }
            } catch (String str2) {
                try {
                    this.mRecentOperations.failOperation(beginOperation, str2);
                    throw str2;
                } catch (Throwable th2) {
                    this.mRecentOperations.endOperation(beginOperation);
                }
            }
        } else {
            throw new IllegalArgumentException("sql must not be null.");
        }
    }

    public int executeForCursorWindow(String str, Object[] objArr, CursorWindow cursorWindow, int i, int i2, boolean z, CancellationSignal cancellationSignal) {
        int i3;
        String str2;
        Throwable th;
        int i4;
        String str3;
        PreparedStatement preparedStatement;
        String str4;
        int i5;
        String str5;
        Exception e;
        OperationLog operationLog;
        StringBuilder stringBuilder;
        SQLiteConnection sQLiteConnection = this;
        String str6 = str;
        Object[] objArr2 = objArr;
        CursorWindow cursorWindow2 = cursorWindow;
        int i6 = i;
        CancellationSignal cancellationSignal2 = cancellationSignal;
        String str7 = ", countedRows=";
        String str8 = ", filledRows=";
        String str9 = ", actualPos=";
        String str10 = "', startPos=";
        String str11 = "window='";
        if (str6 == null) {
            throw new IllegalArgumentException("sql must not be null.");
        } else if (cursorWindow2 != null) {
            cursorWindow.acquireReference();
            try {
                int beginOperation = sQLiteConnection.mRecentOperations.beginOperation("executeForCursorWindow", str6, objArr2);
                int i7 = -1;
                int i8;
                int i9;
                int i10;
                try {
                    PreparedStatement acquirePreparedStatement = acquirePreparedStatement(str);
                    try {
                        throwIfStatementForbidden(acquirePreparedStatement);
                        bindArguments(acquirePreparedStatement, objArr2);
                        applyBlockGuardPolicy(acquirePreparedStatement);
                        attachCancellationSignal(cancellationSignal2);
                        try {
                            String str12 = str11;
                            try {
                                i3 = beginOperation;
                                str2 = str10;
                            } catch (Throwable th2) {
                                th = th2;
                                i4 = i6;
                                str3 = str8;
                                str8 = str12;
                                preparedStatement = acquirePreparedStatement;
                                str4 = str10;
                                str10 = str3;
                                String str13 = str7;
                                i5 = beginOperation;
                                str5 = str9;
                                str9 = str13;
                                i8 = -1;
                                i9 = -1;
                                try {
                                    detachCancellationSignal(cancellationSignal2);
                                    throw th;
                                } catch (Throwable th3) {
                                    th = th3;
                                    try {
                                        releasePreparedStatement(preparedStatement);
                                        throw th;
                                    } catch (RuntimeException e2) {
                                        e = e2;
                                        try {
                                            sQLiteConnection.mRecentOperations.failOperation(i5, e);
                                            throw e;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            i10 = i7;
                                            if (sQLiteConnection.mRecentOperations.endOperationDeferLog(i5)) {
                                                operationLog = sQLiteConnection.mRecentOperations;
                                                stringBuilder = new StringBuilder();
                                                stringBuilder.append(str8);
                                                stringBuilder.append(cursorWindow2);
                                                stringBuilder.append(str4);
                                                stringBuilder.append(i4);
                                                stringBuilder.append(str5);
                                                stringBuilder.append(i10);
                                                stringBuilder.append(str10);
                                                stringBuilder.append(i8);
                                                stringBuilder.append(str9);
                                                stringBuilder.append(i9);
                                                operationLog.logOperation(i5, stringBuilder.toString());
                                            }
                                            throw th;
                                        }
                                    }
                                }
                            }
                            try {
                                str = str12;
                                preparedStatement = acquirePreparedStatement;
                                String str14 = str;
                                String str15 = str7;
                                i5 = i3;
                                String str16 = str2;
                                String str17 = str9;
                                String str18 = str8;
                                try {
                                    long nativeExecuteForCursorWindow = nativeExecuteForCursorWindow(sQLiteConnection.mConnectionPtr, acquirePreparedStatement.mStatementPtr, cursorWindow2.mWindowPtr, i, i2, z);
                                    i10 = (int) (nativeExecuteForCursorWindow >> 32);
                                    i9 = (int) nativeExecuteForCursorWindow;
                                } catch (Throwable th5) {
                                    th = th5;
                                    i4 = i;
                                    str8 = str14;
                                    str9 = str15;
                                    str4 = str16;
                                    str5 = str17;
                                    str10 = str18;
                                    i8 = -1;
                                    i9 = -1;
                                    detachCancellationSignal(cancellationSignal2);
                                    throw th;
                                }
                                try {
                                    i8 = cursorWindow.getNumRows();
                                    try {
                                        cursorWindow2.setStartPosition(i10);
                                        try {
                                            detachCancellationSignal(cancellationSignal2);
                                            try {
                                                releasePreparedStatement(preparedStatement);
                                                if (sQLiteConnection.mRecentOperations.endOperationDeferLog(i5)) {
                                                    OperationLog operationLog2 = sQLiteConnection.mRecentOperations;
                                                    StringBuilder stringBuilder2 = new StringBuilder();
                                                    stringBuilder2.append(str14);
                                                    stringBuilder2.append(cursorWindow2);
                                                    stringBuilder2.append(str16);
                                                    stringBuilder2.append(i);
                                                    stringBuilder2.append(str17);
                                                    stringBuilder2.append(i10);
                                                    stringBuilder2.append(str18);
                                                    stringBuilder2.append(i8);
                                                    stringBuilder2.append(str15);
                                                    stringBuilder2.append(i9);
                                                    operationLog2.logOperation(i5, stringBuilder2.toString());
                                                }
                                                cursorWindow.releaseReference();
                                                return i9;
                                            } catch (RuntimeException e3) {
                                                e = e3;
                                                i4 = i;
                                                str8 = str14;
                                                str9 = str15;
                                                str4 = str16;
                                                str5 = str17;
                                                str10 = str18;
                                                i7 = i10;
                                                sQLiteConnection.mRecentOperations.failOperation(i5, e);
                                                throw e;
                                            } catch (Throwable th6) {
                                                th = th6;
                                                i4 = i;
                                                str8 = str14;
                                                str9 = str15;
                                                str4 = str16;
                                                str5 = str17;
                                                str10 = str18;
                                                if (sQLiteConnection.mRecentOperations.endOperationDeferLog(i5)) {
                                                    operationLog = sQLiteConnection.mRecentOperations;
                                                    stringBuilder = new StringBuilder();
                                                    stringBuilder.append(str8);
                                                    stringBuilder.append(cursorWindow2);
                                                    stringBuilder.append(str4);
                                                    stringBuilder.append(i4);
                                                    stringBuilder.append(str5);
                                                    stringBuilder.append(i10);
                                                    stringBuilder.append(str10);
                                                    stringBuilder.append(i8);
                                                    stringBuilder.append(str9);
                                                    stringBuilder.append(i9);
                                                    operationLog.logOperation(i5, stringBuilder.toString());
                                                }
                                                throw th;
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            i4 = i;
                                            str8 = str14;
                                            str9 = str15;
                                            str4 = str16;
                                            str5 = str17;
                                            str10 = str18;
                                            i7 = i10;
                                            releasePreparedStatement(preparedStatement);
                                            throw th;
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        i4 = i;
                                        str8 = str14;
                                        str9 = str15;
                                        str4 = str16;
                                        str5 = str17;
                                        str10 = str18;
                                        i7 = i10;
                                        detachCancellationSignal(cancellationSignal2);
                                        throw th;
                                    }
                                } catch (Throwable th9) {
                                    th = th9;
                                    i4 = i;
                                    str8 = str14;
                                    str9 = str15;
                                    str4 = str16;
                                    str5 = str17;
                                    str10 = str18;
                                    i7 = i10;
                                    i8 = -1;
                                    detachCancellationSignal(cancellationSignal2);
                                    throw th;
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                str5 = str9;
                                str10 = str8;
                                i4 = i6;
                                str9 = str7;
                                i5 = i3;
                                str8 = str12;
                                preparedStatement = acquirePreparedStatement;
                                str4 = str2;
                                i8 = -1;
                                i9 = -1;
                                detachCancellationSignal(cancellationSignal2);
                                throw th;
                            }
                        } catch (Throwable th11) {
                            th = th11;
                            preparedStatement = acquirePreparedStatement;
                            str4 = str10;
                            str10 = str8;
                            str8 = str11;
                            i4 = i6;
                            str3 = str7;
                            i5 = beginOperation;
                            str5 = str9;
                            str9 = str3;
                            i8 = -1;
                            i9 = -1;
                            detachCancellationSignal(cancellationSignal2);
                            throw th;
                        }
                    } catch (Throwable th12) {
                        th = th12;
                        preparedStatement = acquirePreparedStatement;
                        str4 = str10;
                        str10 = str8;
                        str8 = str11;
                        i4 = i6;
                        str3 = str7;
                        i5 = beginOperation;
                        str5 = str9;
                        str9 = str3;
                        i8 = -1;
                        i9 = -1;
                        releasePreparedStatement(preparedStatement);
                        throw th;
                    }
                } catch (RuntimeException e4) {
                    e = e4;
                    str4 = str10;
                    str10 = str8;
                    str8 = str11;
                    i4 = i6;
                    str3 = str7;
                    i5 = beginOperation;
                    str5 = str9;
                    str9 = str3;
                    i8 = -1;
                    i9 = -1;
                    sQLiteConnection.mRecentOperations.failOperation(i5, e);
                    throw e;
                } catch (Throwable th13) {
                    th = th13;
                    str4 = str10;
                    str10 = str8;
                    str8 = str11;
                    i4 = i6;
                    str3 = str7;
                    i5 = beginOperation;
                    str5 = str9;
                    str9 = str3;
                    i8 = -1;
                    i9 = -1;
                    i10 = -1;
                    if (sQLiteConnection.mRecentOperations.endOperationDeferLog(i5)) {
                        operationLog = sQLiteConnection.mRecentOperations;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(str8);
                        stringBuilder.append(cursorWindow2);
                        stringBuilder.append(str4);
                        stringBuilder.append(i4);
                        stringBuilder.append(str5);
                        stringBuilder.append(i10);
                        stringBuilder.append(str10);
                        stringBuilder.append(i8);
                        stringBuilder.append(str9);
                        stringBuilder.append(i9);
                        operationLog.logOperation(i5, stringBuilder.toString());
                    }
                    throw th;
                }
            } catch (Throwable th14) {
                cursorWindow.releaseReference();
            }
        } else {
            throw new IllegalArgumentException("window must not be null.");
        }
    }

    private PreparedStatement acquirePreparedStatement(String str) {
        Object obj;
        PreparedStatement preparedStatement = (PreparedStatement) this.mPreparedStatementCache.get(str);
        if (preparedStatement == null) {
            obj = null;
        } else if (!preparedStatement.mInUse) {
            return preparedStatement;
        } else {
            obj = 1;
        }
        long nativePrepareStatement = nativePrepareStatement(this.mConnectionPtr, str);
        try {
            int nativeGetParameterCount = nativeGetParameterCount(this.mConnectionPtr, nativePrepareStatement);
            int sqlStatementType = SQLiteStatementType.getSqlStatementType(str);
            preparedStatement = obtainPreparedStatement(str, nativePrepareStatement, nativeGetParameterCount, sqlStatementType, nativeIsReadOnly(this.mConnectionPtr, nativePrepareStatement));
            if (obj == null && isCacheable(sqlStatementType)) {
                this.mPreparedStatementCache.put(str, preparedStatement);
                preparedStatement.mInCache = true;
            }
            preparedStatement.mInUse = true;
            return preparedStatement;
        } catch (String str2) {
            if (preparedStatement == null || !preparedStatement.mInCache) {
                nativeFinalizeStatement(this.mConnectionPtr, nativePrepareStatement);
            }
            throw str2;
        }
    }

    private void releasePreparedStatement(io.requery.android.database.sqlite.SQLiteConnection.PreparedStatement r5) {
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
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r4 = this;
        r0 = 0;
        r5.mInUse = r0;
        r0 = r5.mInCache;
        if (r0 == 0) goto L_0x0017;
    L_0x0007:
        r0 = r4.mConnectionPtr;	 Catch:{ SQLiteException -> 0x000f }
        r2 = r5.mStatementPtr;	 Catch:{ SQLiteException -> 0x000f }
        nativeResetStatementAndClearBindings(r0, r2);	 Catch:{ SQLiteException -> 0x000f }
        goto L_0x001a;
    L_0x000f:
        r0 = r4.mPreparedStatementCache;
        r5 = r5.mSql;
        r0.remove(r5);
        goto L_0x001a;
    L_0x0017:
        r4.finalizePreparedStatement(r5);
    L_0x001a:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.requery.android.database.sqlite.SQLiteConnection.releasePreparedStatement(io.requery.android.database.sqlite.SQLiteConnection$PreparedStatement):void");
    }

    private void finalizePreparedStatement(PreparedStatement preparedStatement) {
        nativeFinalizeStatement(this.mConnectionPtr, preparedStatement.mStatementPtr);
        recyclePreparedStatement(preparedStatement);
    }

    private void attachCancellationSignal(CancellationSignal cancellationSignal) {
        if (cancellationSignal != null) {
            cancellationSignal.throwIfCanceled();
            this.mCancellationSignalAttachCount++;
            if (this.mCancellationSignalAttachCount == 1) {
                nativeResetCancel(this.mConnectionPtr, true);
                cancellationSignal.setOnCancelListener(this);
            }
        }
    }

    @SuppressLint({"Assert"})
    private void detachCancellationSignal(CancellationSignal cancellationSignal) {
        if (cancellationSignal != null) {
            this.mCancellationSignalAttachCount--;
            if (this.mCancellationSignalAttachCount == 0) {
                cancellationSignal.setOnCancelListener(null);
                nativeResetCancel(this.mConnectionPtr, null);
            }
        }
    }

    public void onCancel() {
        nativeCancel(this.mConnectionPtr);
    }

    private void bindArguments(PreparedStatement preparedStatement, Object[] objArr) {
        int length = objArr != null ? objArr.length : 0;
        if (length != preparedStatement.mNumParameters) {
            objArr = new StringBuilder();
            objArr.append("Expected ");
            objArr.append(preparedStatement.mNumParameters);
            objArr.append(" bind arguments but ");
            objArr.append(length);
            objArr.append(" were provided.");
            preparedStatement = objArr.toString();
            if (VERSION.SDK_INT >= 11) {
                throw new SQLiteBindOrColumnIndexOutOfRangeException(preparedStatement);
            }
            throw new SQLiteException(preparedStatement);
        } else if (length != 0) {
            long j = preparedStatement.mStatementPtr;
            for (int i = 0; i < length; i++) {
                preparedStatement = objArr[i];
                int typeOfObject = getTypeOfObject(preparedStatement);
                if (typeOfObject == 0) {
                    nativeBindNull(this.mConnectionPtr, j, i + 1);
                } else if (typeOfObject == 1) {
                    nativeBindLong(this.mConnectionPtr, j, i + 1, ((Number) preparedStatement).longValue());
                } else if (typeOfObject == 2) {
                    nativeBindDouble(this.mConnectionPtr, j, i + 1, ((Number) preparedStatement).doubleValue());
                } else if (typeOfObject == 4) {
                    nativeBindBlob(this.mConnectionPtr, j, i + 1, (byte[]) preparedStatement);
                } else if (preparedStatement instanceof Boolean) {
                    nativeBindLong(this.mConnectionPtr, j, i + 1, ((Boolean) preparedStatement).booleanValue() != null ? 1 : 0);
                } else {
                    nativeBindString(this.mConnectionPtr, j, i + 1, preparedStatement.toString());
                }
            }
        }
    }

    @TargetApi(11)
    private static int getTypeOfObject(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            return 4;
        }
        if (!(obj instanceof Float)) {
            if (!(obj instanceof Double)) {
                if (!((obj instanceof Long) || (obj instanceof Integer) || (obj instanceof Short))) {
                    if ((obj instanceof Byte) == null) {
                        return 3;
                    }
                }
                return 1;
            }
        }
        return 2;
    }

    private void throwIfStatementForbidden(PreparedStatement preparedStatement) {
        if (!this.mOnlyAllowReadOnlyOperations) {
            return;
        }
        if (preparedStatement.mReadOnly == null) {
            throw new SQLiteException("Cannot execute this statement because it might modify the database but the connection is read-only.");
        }
    }

    private void applyBlockGuardPolicy(PreparedStatement preparedStatement) {
        if (!this.mConfiguration.isInMemoryDb() && SQLiteDebug.DEBUG_SQL_LOG && Looper.myLooper() == Looper.getMainLooper()) {
            preparedStatement = preparedStatement.mReadOnly;
            String str = TAG;
            if (preparedStatement != null) {
                Log.w(str, "Reading from disk on main thread");
            } else {
                Log.w(str, "Writing to disk on main thread");
            }
        }
    }

    public void dump(Printer printer, boolean z) {
        dumpUnsafe(printer, z);
    }

    void dumpUnsafe(Printer printer, boolean z) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Connection #");
        stringBuilder.append(this.mConnectionId);
        stringBuilder.append(":");
        printer.println(stringBuilder.toString());
        if (z) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("  connectionPtr: 0x");
            stringBuilder.append(Long.toHexString(this.mConnectionPtr));
            printer.println(stringBuilder.toString());
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("  isPrimaryConnection: ");
        stringBuilder.append(this.mIsPrimaryConnection);
        printer.println(stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append("  onlyAllowReadOnlyOperations: ");
        stringBuilder.append(this.mOnlyAllowReadOnlyOperations);
        printer.println(stringBuilder.toString());
        this.mRecentOperations.dump(printer, z);
        if (z) {
            this.mPreparedStatementCache.dump(printer);
        }
    }

    String describeCurrentOperationUnsafe() {
        return this.mRecentOperations.describeCurrentOperation();
    }

    void collectDbStats(java.util.ArrayList<io.requery.android.database.sqlite.SQLiteDebug.DbStats> r26) {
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
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r25 = this;
        r9 = r25;
        r0 = r26;
        r10 = "PRAGMA ";
        r1 = r9.mConnectionPtr;
        r2 = nativeGetDbLookaside(r1);
        r11 = 0;
        r13 = 0;
        r1 = "PRAGMA page_count;";	 Catch:{ SQLiteException -> 0x001c }
        r3 = r9.executeForLong(r1, r13, r13);	 Catch:{ SQLiteException -> 0x001c }
        r1 = "PRAGMA page_size;";	 Catch:{ SQLiteException -> 0x001d }
        r5 = r9.executeForLong(r1, r13, r13);	 Catch:{ SQLiteException -> 0x001d }
        goto L_0x001e;
    L_0x001c:
        r3 = r11;
    L_0x001d:
        r5 = r11;
    L_0x001e:
        r1 = r25;
        r1 = r1.getMainDbStatsUnsafe(r2, r3, r5);
        r0.add(r1);
        r14 = new io.requery.android.database.CursorWindow;
        r1 = "collectDbStats";
        r14.<init>(r1);
        r2 = "PRAGMA database_list;";	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
        r3 = 0;	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
        r5 = 0;	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
        r6 = 0;	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
        r7 = 0;	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
        r8 = 0;	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
        r1 = r25;	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
        r4 = r14;	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
        r1.executeForCursorWindow(r2, r3, r4, r5, r6, r7, r8);	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
        r1 = 1;	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
        r2 = 1;	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
    L_0x003d:
        r3 = r14.getNumRows();	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
        if (r2 >= r3) goto L_0x00cd;	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
    L_0x0043:
        r3 = r14.getString(r2, r1);	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
        r4 = 2;	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
        r4 = r14.getString(r2, r4);	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
        r5 = new java.lang.StringBuilder;	 Catch:{ SQLiteException -> 0x0081, all -> 0x00c8 }
        r5.<init>();	 Catch:{ SQLiteException -> 0x0081, all -> 0x00c8 }
        r5.append(r10);	 Catch:{ SQLiteException -> 0x0081, all -> 0x00c8 }
        r5.append(r3);	 Catch:{ SQLiteException -> 0x0081, all -> 0x00c8 }
        r6 = ".page_count;";	 Catch:{ SQLiteException -> 0x0081, all -> 0x00c8 }
        r5.append(r6);	 Catch:{ SQLiteException -> 0x0081, all -> 0x00c8 }
        r5 = r5.toString();	 Catch:{ SQLiteException -> 0x0081, all -> 0x00c8 }
        r5 = r9.executeForLong(r5, r13, r13);	 Catch:{ SQLiteException -> 0x0081, all -> 0x00c8 }
        r7 = new java.lang.StringBuilder;	 Catch:{ SQLiteException -> 0x0082, all -> 0x00c8 }
        r7.<init>();	 Catch:{ SQLiteException -> 0x0082, all -> 0x00c8 }
        r7.append(r10);	 Catch:{ SQLiteException -> 0x0082, all -> 0x00c8 }
        r7.append(r3);	 Catch:{ SQLiteException -> 0x0082, all -> 0x00c8 }
        r8 = ".page_size;";	 Catch:{ SQLiteException -> 0x0082, all -> 0x00c8 }
        r7.append(r8);	 Catch:{ SQLiteException -> 0x0082, all -> 0x00c8 }
        r7 = r7.toString();	 Catch:{ SQLiteException -> 0x0082, all -> 0x00c8 }
        r7 = r9.executeForLong(r7, r13, r13);	 Catch:{ SQLiteException -> 0x0082, all -> 0x00c8 }
        r17 = r5;
        r19 = r7;
        goto L_0x0086;
    L_0x0081:
        r5 = r11;
    L_0x0082:
        r17 = r5;
        r19 = r11;
    L_0x0086:
        r5 = new java.lang.StringBuilder;	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
        r5.<init>();	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
        r6 = "  (attached) ";	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
        r5.append(r6);	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
        r5.append(r3);	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
        r3 = r5.toString();	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
        r5 = r4.isEmpty();	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
        if (r5 != 0) goto L_0x00b1;	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
    L_0x009d:
        r5 = new java.lang.StringBuilder;	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
        r5.<init>();	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
        r5.append(r3);	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
        r3 = ": ";	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
        r5.append(r3);	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
        r5.append(r4);	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
        r3 = r5.toString();	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
    L_0x00b1:
        r16 = r3;	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
        r3 = new io.requery.android.database.sqlite.SQLiteDebug$DbStats;	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
        r21 = 0;	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
        r22 = 0;	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
        r23 = 0;	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
        r24 = 0;	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
        r15 = r3;	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
        r15.<init>(r16, r17, r19, r21, r22, r23, r24);	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
        r0.add(r3);	 Catch:{ SQLiteException -> 0x00cd, all -> 0x00c8 }
        r2 = r2 + 1;
        goto L_0x003d;
    L_0x00c8:
        r0 = move-exception;
        r14.close();
        throw r0;
    L_0x00cd:
        r14.close();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.requery.android.database.sqlite.SQLiteConnection.collectDbStats(java.util.ArrayList):void");
    }

    void collectDbStatsUnsafe(ArrayList<DbStats> arrayList) {
        arrayList.add(getMainDbStatsUnsafe(0, 0, 0));
    }

    private DbStats getMainDbStatsUnsafe(int i, long j, long j2) {
        String str = this.mConfiguration.path;
        if (!this.mIsPrimaryConnection) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(" (");
            stringBuilder.append(r0.mConnectionId);
            stringBuilder.append(")");
            str = stringBuilder.toString();
        }
        return new DbStats(str, j, j2, i, r0.mPreparedStatementCache.hitCount(), r0.mPreparedStatementCache.missCount(), r0.mPreparedStatementCache.size());
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SQLiteConnection: ");
        stringBuilder.append(this.mConfiguration.path);
        stringBuilder.append(" (");
        stringBuilder.append(this.mConnectionId);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    private PreparedStatement obtainPreparedStatement(String str, long j, int i, int i2, boolean z) {
        PreparedStatement preparedStatement = this.mPreparedStatementPool;
        if (preparedStatement != null) {
            this.mPreparedStatementPool = preparedStatement.mPoolNext;
            preparedStatement.mPoolNext = null;
            preparedStatement.mInCache = false;
        } else {
            preparedStatement = new PreparedStatement();
        }
        preparedStatement.mSql = str;
        preparedStatement.mStatementPtr = j;
        preparedStatement.mNumParameters = i;
        preparedStatement.mType = i2;
        preparedStatement.mReadOnly = z;
        return preparedStatement;
    }

    private void recyclePreparedStatement(PreparedStatement preparedStatement) {
        preparedStatement.mSql = null;
        preparedStatement.mPoolNext = this.mPreparedStatementPool;
        this.mPreparedStatementPool = preparedStatement;
    }

    private static String trimSqlForDisplay(String str) {
        return TRIM_SQL_PATTERN.matcher(str).replaceAll(ConstantUtils.PLACEHOLDER_STR_ONE);
    }
}
