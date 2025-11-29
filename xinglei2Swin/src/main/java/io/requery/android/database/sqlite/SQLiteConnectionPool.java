package io.requery.android.database.sqlite;

import android.annotation.SuppressLint;
import android.os.SystemClock;
import android.util.Log;
import android.util.Printer;
import androidx.core.os.CancellationSignal;
import androidx.core.os.OperationCanceledException;
import com.seven.movie.common.utils.IOUtils;
import com.slzhibo.library.utils.ConstantUtils;
import io.requery.android.database.sqlite.SQLiteDebug.DbStats;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.LockSupport;

public final class SQLiteConnectionPool implements Closeable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int CONNECTION_FLAG_INTERACTIVE = 4;
    public static final int CONNECTION_FLAG_PRIMARY_CONNECTION_AFFINITY = 2;
    public static final int CONNECTION_FLAG_READ_ONLY = 1;
    private static final long CONNECTION_POOL_BUSY_MILLIS = 30000;
    private static final String TAG = "SQLiteConnectionPool";
    private final WeakHashMap<SQLiteConnection, AcquiredConnectionStatus> mAcquiredConnections = new WeakHashMap();
    private final ArrayList<SQLiteConnection> mAvailableNonPrimaryConnections = new ArrayList();
    private SQLiteConnection mAvailablePrimaryConnection;
    private final CloseGuard mCloseGuard = CloseGuard.get();
    private final SQLiteDatabaseConfiguration mConfiguration;
    private final AtomicBoolean mConnectionLeaked = new AtomicBoolean();
    private ConnectionWaiter mConnectionWaiterPool;
    private ConnectionWaiter mConnectionWaiterQueue;
    private boolean mIsOpen;
    private final Object mLock = new Object();
    private int mMaxConnectionPoolSize;
    private int mNextConnectionId;

    enum AcquiredConnectionStatus {
        NORMAL,
        RECONFIGURE,
        DISCARD
    }

    private static final class ConnectionWaiter {
        public SQLiteConnection mAssignedConnection;
        public int mConnectionFlags;
        public RuntimeException mException;
        public ConnectionWaiter mNext;
        public int mNonce;
        public int mPriority;
        public String mSql;
        public long mStartTime;
        public Thread mThread;
        public boolean mWantPrimaryConnection;

        private ConnectionWaiter() {
        }
    }

    private static int getPriority(int i) {
        return (i & 4) != 0 ? 1 : 0;
    }

    static {
        Class cls = SQLiteConnectionPool.class;
    }

    private SQLiteConnectionPool(SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration) {
        this.mConfiguration = new SQLiteDatabaseConfiguration(sQLiteDatabaseConfiguration);
        setMaxConnectionPoolSizeLocked();
    }

    protected void finalize() throws Throwable {
        try {
            dispose(true);
        } finally {
            super.finalize();
        }
    }

    public static SQLiteConnectionPool open(SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration) {
        if (sQLiteDatabaseConfiguration != null) {
            SQLiteConnectionPool sQLiteConnectionPool = new SQLiteConnectionPool(sQLiteDatabaseConfiguration);
            sQLiteConnectionPool.open();
            return sQLiteConnectionPool;
        }
        throw new IllegalArgumentException("configuration must not be null.");
    }

    private void open() {
        this.mAvailablePrimaryConnection = openConnectionLocked(this.mConfiguration, true);
        this.mIsOpen = true;
        this.mCloseGuard.open("close");
    }

    public void close() {
        dispose(false);
    }

    private void dispose(boolean z) {
        CloseGuard closeGuard = this.mCloseGuard;
        if (closeGuard != null) {
            if (z) {
                closeGuard.warnIfOpen();
            }
            this.mCloseGuard.close();
        }
        if (!z) {
            synchronized (this.mLock) {
                throwIfClosedLocked();
                this.mIsOpen = false;
                closeAvailableConnectionsAndLogExceptionsLocked();
                int size = this.mAcquiredConnections.size();
                if (size != 0) {
                    String str = TAG;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("The connection pool for ");
                    stringBuilder.append(this.mConfiguration.label);
                    stringBuilder.append(" has been closed but there are still ");
                    stringBuilder.append(size);
                    stringBuilder.append(" connections in use.  They will be closed as they are released back to the pool.");
                    Log.i(str, stringBuilder.toString());
                }
                wakeConnectionWaitersLocked();
            }
        }
    }

    @SuppressLint({"Assert"})
    public void reconfigure(SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration) {
        if (sQLiteDatabaseConfiguration != null) {
            synchronized (this.mLock) {
                throwIfClosedLocked();
                Object obj = null;
                Object obj2 = ((sQLiteDatabaseConfiguration.openFlags ^ this.mConfiguration.openFlags) & 536870912) != 0 ? 1 : null;
                if (obj2 != null) {
                    if (this.mAcquiredConnections.isEmpty()) {
                        closeAvailableNonPrimaryConnectionsAndLogExceptionsLocked();
                    } else {
                        throw new IllegalStateException("Write Ahead Logging (WAL) mode cannot be enabled or disabled while there are transactions in progress.  Finish all transactions and release all active database connections first.");
                    }
                }
                if (sQLiteDatabaseConfiguration.foreignKeyConstraintsEnabled != this.mConfiguration.foreignKeyConstraintsEnabled) {
                    obj = 1;
                }
                if (obj != null) {
                    if (!this.mAcquiredConnections.isEmpty()) {
                        throw new IllegalStateException("Foreign Key Constraints cannot be enabled or disabled while there are transactions in progress.  Finish all transactions and release all active database connections first.");
                    }
                }
                if (this.mConfiguration.openFlags != sQLiteDatabaseConfiguration.openFlags) {
                    if (obj2 != null) {
                        closeAvailableConnectionsAndLogExceptionsLocked();
                    }
                    SQLiteConnection openConnectionLocked = openConnectionLocked(sQLiteDatabaseConfiguration, true);
                    closeAvailableConnectionsAndLogExceptionsLocked();
                    discardAcquiredConnectionsLocked();
                    this.mAvailablePrimaryConnection = openConnectionLocked;
                    this.mConfiguration.updateParametersFrom(sQLiteDatabaseConfiguration);
                    setMaxConnectionPoolSizeLocked();
                } else {
                    this.mConfiguration.updateParametersFrom(sQLiteDatabaseConfiguration);
                    setMaxConnectionPoolSizeLocked();
                    closeExcessConnectionsAndLogExceptionsLocked();
                    reconfigureAllConnectionsLocked();
                }
                wakeConnectionWaitersLocked();
            }
            return;
        }
        throw new IllegalArgumentException("configuration must not be null.");
    }

    public SQLiteConnection acquireConnection(String str, int i, CancellationSignal cancellationSignal) {
        return waitForConnection(str, i, cancellationSignal);
    }

    public void releaseConnection(SQLiteConnection sQLiteConnection) {
        synchronized (this.mLock) {
            AcquiredConnectionStatus acquiredConnectionStatus = (AcquiredConnectionStatus) this.mAcquiredConnections.remove(sQLiteConnection);
            if (acquiredConnectionStatus != null) {
                if (!this.mIsOpen) {
                    closeConnectionAndLogExceptionsLocked(sQLiteConnection);
                } else if (sQLiteConnection.isPrimaryConnection()) {
                    if (recycleConnectionLocked(sQLiteConnection, acquiredConnectionStatus)) {
                        this.mAvailablePrimaryConnection = sQLiteConnection;
                    }
                    wakeConnectionWaitersLocked();
                } else if (this.mAvailableNonPrimaryConnections.size() >= this.mMaxConnectionPoolSize - 1) {
                    closeConnectionAndLogExceptionsLocked(sQLiteConnection);
                } else {
                    if (recycleConnectionLocked(sQLiteConnection, acquiredConnectionStatus)) {
                        this.mAvailableNonPrimaryConnections.add(sQLiteConnection);
                    }
                    wakeConnectionWaitersLocked();
                }
            } else {
                throw new IllegalStateException("Cannot perform this operation because the specified connection was not acquired from this pool or has already been released.");
            }
        }
    }

    private boolean recycleConnectionLocked(SQLiteConnection sQLiteConnection, AcquiredConnectionStatus acquiredConnectionStatus) {
        if (acquiredConnectionStatus == AcquiredConnectionStatus.RECONFIGURE) {
            try {
                sQLiteConnection.reconfigure(this.mConfiguration);
            } catch (AcquiredConnectionStatus acquiredConnectionStatus2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to reconfigure released connection, closing it: ");
                stringBuilder.append(sQLiteConnection);
                Log.e(TAG, stringBuilder.toString(), acquiredConnectionStatus2);
                acquiredConnectionStatus2 = AcquiredConnectionStatus.DISCARD;
            }
        }
        if (acquiredConnectionStatus2 != AcquiredConnectionStatus.DISCARD) {
            return true;
        }
        closeConnectionAndLogExceptionsLocked(sQLiteConnection);
        return null;
    }

    public boolean shouldYieldConnection(SQLiteConnection sQLiteConnection, int i) {
        synchronized (this.mLock) {
            if (!this.mAcquiredConnections.containsKey(sQLiteConnection)) {
                throw new IllegalStateException("Cannot perform this operation because the specified connection was not acquired from this pool or has already been released.");
            } else if (this.mIsOpen) {
                sQLiteConnection = isSessionBlockingImportantConnectionWaitersLocked(sQLiteConnection.isPrimaryConnection(), i);
                return sQLiteConnection;
            } else {
                return null;
            }
        }
    }

    public void collectDbStats(ArrayList<DbStats> arrayList) {
        synchronized (this.mLock) {
            if (this.mAvailablePrimaryConnection != null) {
                this.mAvailablePrimaryConnection.collectDbStats(arrayList);
            }
            Iterator it = this.mAvailableNonPrimaryConnections.iterator();
            while (it.hasNext()) {
                ((SQLiteConnection) it.next()).collectDbStats(arrayList);
            }
            for (SQLiteConnection collectDbStatsUnsafe : this.mAcquiredConnections.keySet()) {
                collectDbStatsUnsafe.collectDbStatsUnsafe(arrayList);
            }
        }
    }

    private SQLiteConnection openConnectionLocked(SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration, boolean z) {
        int i = this.mNextConnectionId;
        this.mNextConnectionId = i + 1;
        return SQLiteConnection.open(this, sQLiteDatabaseConfiguration, i, z);
    }

    void onConnectionLeaked() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("A SQLiteConnection object for database '");
        stringBuilder.append(this.mConfiguration.label);
        stringBuilder.append("' was leaked!  Please fix your application to end transactions in progress properly and to close the database when it is no longer needed.");
        Log.w(TAG, stringBuilder.toString());
        this.mConnectionLeaked.set(true);
    }

    private void closeAvailableConnectionsAndLogExceptionsLocked() {
        closeAvailableNonPrimaryConnectionsAndLogExceptionsLocked();
        SQLiteConnection sQLiteConnection = this.mAvailablePrimaryConnection;
        if (sQLiteConnection != null) {
            closeConnectionAndLogExceptionsLocked(sQLiteConnection);
            this.mAvailablePrimaryConnection = null;
        }
    }

    private void closeAvailableNonPrimaryConnectionsAndLogExceptionsLocked() {
        Iterator it = this.mAvailableNonPrimaryConnections.iterator();
        while (it.hasNext()) {
            closeConnectionAndLogExceptionsLocked((SQLiteConnection) it.next());
        }
        this.mAvailableNonPrimaryConnections.clear();
    }

    private void closeExcessConnectionsAndLogExceptionsLocked() {
        int size = this.mAvailableNonPrimaryConnections.size();
        while (true) {
            int i = size - 1;
            if (size > this.mMaxConnectionPoolSize - 1) {
                closeConnectionAndLogExceptionsLocked((SQLiteConnection) this.mAvailableNonPrimaryConnections.remove(i));
                size = i;
            } else {
                return;
            }
        }
    }

    private void closeConnectionAndLogExceptionsLocked(SQLiteConnection sQLiteConnection) {
        try {
            sQLiteConnection.close();
        } catch (Throwable e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to close connection, its fate is now in the hands of the merciful GC: ");
            stringBuilder.append(sQLiteConnection);
            Log.e(TAG, stringBuilder.toString(), e);
        }
    }

    private void discardAcquiredConnectionsLocked() {
        markAcquiredConnectionsLocked(AcquiredConnectionStatus.DISCARD);
    }

    private void reconfigureAllConnectionsLocked() {
        SQLiteConnection sQLiteConnection = this.mAvailablePrimaryConnection;
        String str = TAG;
        if (sQLiteConnection != null) {
            try {
                sQLiteConnection.reconfigure(this.mConfiguration);
            } catch (Throwable e) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to reconfigure available primary connection, closing it: ");
                stringBuilder.append(this.mAvailablePrimaryConnection);
                Log.e(str, stringBuilder.toString(), e);
                closeConnectionAndLogExceptionsLocked(this.mAvailablePrimaryConnection);
                this.mAvailablePrimaryConnection = null;
            }
        }
        int size = this.mAvailableNonPrimaryConnections.size();
        int i = 0;
        while (i < size) {
            SQLiteConnection sQLiteConnection2 = (SQLiteConnection) this.mAvailableNonPrimaryConnections.get(i);
            try {
                sQLiteConnection2.reconfigure(this.mConfiguration);
            } catch (Throwable e2) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Failed to reconfigure available non-primary connection, closing it: ");
                stringBuilder2.append(sQLiteConnection2);
                Log.e(str, stringBuilder2.toString(), e2);
                closeConnectionAndLogExceptionsLocked(sQLiteConnection2);
                int i2 = i - 1;
                this.mAvailableNonPrimaryConnections.remove(i);
                size--;
                i = i2;
            }
            i++;
        }
        markAcquiredConnectionsLocked(AcquiredConnectionStatus.RECONFIGURE);
    }

    private void markAcquiredConnectionsLocked(AcquiredConnectionStatus acquiredConnectionStatus) {
        if (!this.mAcquiredConnections.isEmpty()) {
            ArrayList arrayList = new ArrayList(this.mAcquiredConnections.size());
            for (Entry entry : this.mAcquiredConnections.entrySet()) {
                AcquiredConnectionStatus acquiredConnectionStatus2 = (AcquiredConnectionStatus) entry.getValue();
                if (!(acquiredConnectionStatus == acquiredConnectionStatus2 || acquiredConnectionStatus2 == AcquiredConnectionStatus.DISCARD)) {
                    arrayList.add(entry.getKey());
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.mAcquiredConnections.put((SQLiteConnection) it.next(), acquiredConnectionStatus);
            }
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private io.requery.android.database.sqlite.SQLiteConnection waitForConnection(java.lang.String r19, int r20, androidx.core.os.CancellationSignal r21) {
        /*
        r18 = this;
        r9 = r18;
        r0 = r20;
        r10 = r21;
        r1 = r0 & 2;
        r11 = 1;
        r12 = 0;
        if (r1 == 0) goto L_0x000e;
    L_0x000c:
        r6 = 1;
        goto L_0x000f;
    L_0x000e:
        r6 = 0;
    L_0x000f:
        r13 = r9.mLock;
        monitor-enter(r13);
        r18.throwIfClosedLocked();	 Catch:{ all -> 0x00ce }
        if (r10 == 0) goto L_0x001a;
    L_0x0017:
        r21.throwIfCanceled();	 Catch:{ all -> 0x00ce }
    L_0x001a:
        r14 = 0;
        if (r6 != 0) goto L_0x0022;
    L_0x001d:
        r1 = r18.tryAcquireNonPrimaryConnectionLocked(r19, r20);	 Catch:{ all -> 0x00ce }
        goto L_0x0023;
    L_0x0022:
        r1 = r14;
    L_0x0023:
        if (r1 != 0) goto L_0x0029;
    L_0x0025:
        r1 = r9.tryAcquirePrimaryConnectionLocked(r0);	 Catch:{ all -> 0x00ce }
    L_0x0029:
        if (r1 == 0) goto L_0x002d;
    L_0x002b:
        monitor-exit(r13);	 Catch:{ all -> 0x00ce }
        return r1;
    L_0x002d:
        r15 = getPriority(r20);	 Catch:{ all -> 0x00ce }
        r3 = android.os.SystemClock.uptimeMillis();	 Catch:{ all -> 0x00ce }
        r2 = java.lang.Thread.currentThread();	 Catch:{ all -> 0x00ce }
        r1 = r18;
        r5 = r15;
        r7 = r19;
        r8 = r20;
        r1 = r1.obtainConnectionWaiterLocked(r2, r3, r5, r6, r7, r8);	 Catch:{ all -> 0x00ce }
        r2 = r9.mConnectionWaiterQueue;	 Catch:{ all -> 0x00ce }
        r3 = r14;
    L_0x0047:
        if (r2 == 0) goto L_0x0058;
    L_0x0049:
        r4 = r2.mPriority;	 Catch:{ all -> 0x00ce }
        if (r15 <= r4) goto L_0x0050;
    L_0x004d:
        r1.mNext = r2;	 Catch:{ all -> 0x00ce }
        goto L_0x0058;
    L_0x0050:
        r3 = r2.mNext;	 Catch:{ all -> 0x00ce }
        r17 = r3;
        r3 = r2;
        r2 = r17;
        goto L_0x0047;
    L_0x0058:
        if (r3 == 0) goto L_0x005d;
    L_0x005a:
        r3.mNext = r1;	 Catch:{ all -> 0x00ce }
        goto L_0x005f;
    L_0x005d:
        r9.mConnectionWaiterQueue = r1;	 Catch:{ all -> 0x00ce }
    L_0x005f:
        r2 = r1.mNonce;	 Catch:{ all -> 0x00ce }
        monitor-exit(r13);	 Catch:{ all -> 0x00ce }
        if (r10 == 0) goto L_0x006c;
    L_0x0064:
        r3 = new io.requery.android.database.sqlite.SQLiteConnectionPool$1;
        r3.<init>(r1, r2);
        r10.setOnCancelListener(r3);
    L_0x006c:
        r2 = r1.mStartTime;	 Catch:{ all -> 0x00c7 }
        r4 = 30000; // 0x7530 float:4.2039E-41 double:1.4822E-319;
        r2 = r2 + r4;
        r6 = r2;
        r2 = r4;
    L_0x0073:
        r8 = r9.mConnectionLeaked;	 Catch:{ all -> 0x00c7 }
        r8 = r8.compareAndSet(r11, r12);	 Catch:{ all -> 0x00c7 }
        if (r8 == 0) goto L_0x0086;
    L_0x007b:
        r8 = r9.mLock;	 Catch:{ all -> 0x00c7 }
        monitor-enter(r8);	 Catch:{ all -> 0x00c7 }
        r18.wakeConnectionWaitersLocked();	 Catch:{ all -> 0x0083 }
        monitor-exit(r8);	 Catch:{ all -> 0x0083 }
        goto L_0x0086;
    L_0x0083:
        r0 = move-exception;
        monitor-exit(r8);	 Catch:{ all -> 0x0083 }
        throw r0;	 Catch:{ all -> 0x00c7 }
    L_0x0086:
        r15 = 1000000; // 0xf4240 float:1.401298E-39 double:4.940656E-318;
        r2 = r2 * r15;
        java.util.concurrent.locks.LockSupport.parkNanos(r9, r2);	 Catch:{ all -> 0x00c7 }
        java.lang.Thread.interrupted();	 Catch:{ all -> 0x00c7 }
        r2 = r9.mLock;	 Catch:{ all -> 0x00c7 }
        monitor-enter(r2);	 Catch:{ all -> 0x00c7 }
        r18.throwIfClosedLocked();	 Catch:{ all -> 0x00c4 }
        r3 = r1.mAssignedConnection;	 Catch:{ all -> 0x00c4 }
        r8 = r1.mException;	 Catch:{ all -> 0x00c4 }
        if (r3 != 0) goto L_0x00b7;
    L_0x009d:
        if (r8 == 0) goto L_0x00a0;
    L_0x009f:
        goto L_0x00b7;
    L_0x00a0:
        r15 = android.os.SystemClock.uptimeMillis();	 Catch:{ all -> 0x00c4 }
        r3 = (r15 > r6 ? 1 : (r15 == r6 ? 0 : -1));
        if (r3 >= 0) goto L_0x00aa;
    L_0x00a8:
        r15 = r15 - r6;
        goto L_0x00b4;
    L_0x00aa:
        r6 = r1.mStartTime;	 Catch:{ all -> 0x00c4 }
        r6 = r15 - r6;
        r9.logConnectionPoolBusyLocked(r6, r0);	 Catch:{ all -> 0x00c4 }
        r15 = r15 + r4;
        r6 = r15;
        r15 = r4;
    L_0x00b4:
        monitor-exit(r2);	 Catch:{ all -> 0x00c4 }
        r2 = r15;
        goto L_0x0073;
    L_0x00b7:
        r9.recycleConnectionWaiterLocked(r1);	 Catch:{ all -> 0x00c4 }
        if (r3 == 0) goto L_0x00c3;
    L_0x00bc:
        monitor-exit(r2);	 Catch:{ all -> 0x00c4 }
        if (r10 == 0) goto L_0x00c2;
    L_0x00bf:
        r10.setOnCancelListener(r14);
    L_0x00c2:
        return r3;
    L_0x00c3:
        throw r8;	 Catch:{ all -> 0x00c4 }
    L_0x00c4:
        r0 = move-exception;
        monitor-exit(r2);	 Catch:{ all -> 0x00c4 }
        throw r0;	 Catch:{ all -> 0x00c7 }
    L_0x00c7:
        r0 = move-exception;
        if (r10 == 0) goto L_0x00cd;
    L_0x00ca:
        r10.setOnCancelListener(r14);
    L_0x00cd:
        throw r0;
    L_0x00ce:
        r0 = move-exception;
        monitor-exit(r13);	 Catch:{ all -> 0x00ce }
        goto L_0x00d2;
    L_0x00d1:
        throw r0;
    L_0x00d2:
        goto L_0x00d1;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.requery.android.database.sqlite.SQLiteConnectionPool.waitForConnection(java.lang.String, int, androidx.core.os.CancellationSignal):io.requery.android.database.sqlite.SQLiteConnection");
    }

    private void cancelConnectionWaiterLocked(ConnectionWaiter connectionWaiter) {
        if (connectionWaiter.mAssignedConnection != null) {
            return;
        }
        if (connectionWaiter.mException == null) {
            ConnectionWaiter connectionWaiter2 = null;
            ConnectionWaiter connectionWaiter3 = this.mConnectionWaiterQueue;
            while (true) {
                ConnectionWaiter connectionWaiter4 = connectionWaiter3;
                connectionWaiter3 = connectionWaiter2;
                connectionWaiter2 = connectionWaiter4;
                if (connectionWaiter2 == connectionWaiter) {
                    break;
                }
                connectionWaiter3 = connectionWaiter2.mNext;
            }
            if (connectionWaiter3 != null) {
                connectionWaiter3.mNext = connectionWaiter.mNext;
            } else {
                this.mConnectionWaiterQueue = connectionWaiter.mNext;
            }
            connectionWaiter.mException = new OperationCanceledException();
            LockSupport.unpark(connectionWaiter.mThread);
            wakeConnectionWaitersLocked();
        }
    }

    private void logConnectionPoolBusyLocked(long j, int i) {
        int i2;
        Thread currentThread = Thread.currentThread();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("The connection pool for database '");
        stringBuilder.append(this.mConfiguration.label);
        stringBuilder.append("' has been unable to grant a connection to thread ");
        stringBuilder.append(currentThread.getId());
        stringBuilder.append(" (");
        stringBuilder.append(currentThread.getName());
        stringBuilder.append(") ");
        stringBuilder.append("with flags 0x");
        stringBuilder.append(Integer.toHexString(i));
        stringBuilder.append(" for ");
        stringBuilder.append(((float) j) * 0.001f);
        stringBuilder.append(" seconds.\n");
        j = new ArrayList();
        i = 0;
        if (this.mAcquiredConnections.isEmpty()) {
            i2 = 0;
        } else {
            i2 = 0;
            for (SQLiteConnection describeCurrentOperationUnsafe : this.mAcquiredConnections.keySet()) {
                String describeCurrentOperationUnsafe2 = describeCurrentOperationUnsafe.describeCurrentOperationUnsafe();
                if (describeCurrentOperationUnsafe2 != null) {
                    j.add(describeCurrentOperationUnsafe2);
                    i++;
                } else {
                    i2++;
                }
            }
        }
        int size = this.mAvailableNonPrimaryConnections.size();
        if (this.mAvailablePrimaryConnection != null) {
            size++;
        }
        stringBuilder.append("Connections: ");
        stringBuilder.append(i);
        stringBuilder.append(" active, ");
        stringBuilder.append(i2);
        stringBuilder.append(" idle, ");
        stringBuilder.append(size);
        stringBuilder.append(" available.\n");
        if (!j.isEmpty()) {
            stringBuilder.append("\nRequests in progress:\n");
            j = j.iterator();
            while (j.hasNext()) {
                String str = (String) j.next();
                stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_TWO);
                stringBuilder.append(str);
                stringBuilder.append(IOUtils.LINE_SEPARATOR_UNIX);
            }
        }
        Log.w(TAG, stringBuilder.toString());
    }

    private void wakeConnectionWaitersLocked() {
        ConnectionWaiter connectionWaiter = this.mConnectionWaiterQueue;
        ConnectionWaiter connectionWaiter2 = null;
        Object obj = null;
        Object obj2 = null;
        while (connectionWaiter != null) {
            Object obj3 = 1;
            if (this.mIsOpen) {
                try {
                    SQLiteConnection sQLiteConnection;
                    if (connectionWaiter.mWantPrimaryConnection || r3 != null) {
                        sQLiteConnection = null;
                    } else {
                        sQLiteConnection = tryAcquireNonPrimaryConnectionLocked(connectionWaiter.mSql, connectionWaiter.mConnectionFlags);
                        if (sQLiteConnection == null) {
                            obj = 1;
                        }
                    }
                    if (sQLiteConnection == null && r5 == null) {
                        sQLiteConnection = tryAcquirePrimaryConnectionLocked(connectionWaiter.mConnectionFlags);
                        if (sQLiteConnection == null) {
                            obj2 = 1;
                        }
                    }
                    if (sQLiteConnection != null) {
                        connectionWaiter.mAssignedConnection = sQLiteConnection;
                    } else if (obj == null || r5 == null) {
                        obj3 = null;
                    } else {
                        return;
                    }
                } catch (RuntimeException e) {
                    connectionWaiter.mException = e;
                }
            }
            ConnectionWaiter connectionWaiter3 = connectionWaiter.mNext;
            if (obj3 != null) {
                if (connectionWaiter2 != null) {
                    connectionWaiter2.mNext = connectionWaiter3;
                } else {
                    this.mConnectionWaiterQueue = connectionWaiter3;
                }
                connectionWaiter.mNext = null;
                LockSupport.unpark(connectionWaiter.mThread);
            } else {
                connectionWaiter2 = connectionWaiter;
            }
            connectionWaiter = connectionWaiter3;
        }
    }

    private SQLiteConnection tryAcquirePrimaryConnectionLocked(int i) {
        SQLiteConnection sQLiteConnection = this.mAvailablePrimaryConnection;
        if (sQLiteConnection != null) {
            this.mAvailablePrimaryConnection = null;
            finishAcquireConnectionLocked(sQLiteConnection, i);
            return sQLiteConnection;
        }
        for (SQLiteConnection isPrimaryConnection : this.mAcquiredConnections.keySet()) {
            if (isPrimaryConnection.isPrimaryConnection()) {
                return null;
            }
        }
        sQLiteConnection = openConnectionLocked(this.mConfiguration, true);
        finishAcquireConnectionLocked(sQLiteConnection, i);
        return sQLiteConnection;
    }

    private SQLiteConnection tryAcquireNonPrimaryConnectionLocked(String str, int i) {
        int size = this.mAvailableNonPrimaryConnections.size();
        if (size > 1 && str != null) {
            for (int i2 = 0; i2 < size; i2++) {
                SQLiteConnection sQLiteConnection = (SQLiteConnection) this.mAvailableNonPrimaryConnections.get(i2);
                if (sQLiteConnection.isPreparedStatementInCache(str)) {
                    this.mAvailableNonPrimaryConnections.remove(i2);
                    finishAcquireConnectionLocked(sQLiteConnection, i);
                    return sQLiteConnection;
                }
            }
        }
        if (size > 0) {
            SQLiteConnection sQLiteConnection2 = (SQLiteConnection) this.mAvailableNonPrimaryConnections.remove(size - 1);
            finishAcquireConnectionLocked(sQLiteConnection2, i);
            return sQLiteConnection2;
        }
        str = this.mAcquiredConnections.size();
        if (this.mAvailablePrimaryConnection != null) {
            str++;
        }
        if (str >= this.mMaxConnectionPoolSize) {
            return null;
        }
        str = openConnectionLocked(this.mConfiguration, false);
        finishAcquireConnectionLocked(str, i);
        return str;
    }

    private void finishAcquireConnectionLocked(SQLiteConnection sQLiteConnection, int i) {
        try {
            sQLiteConnection.setOnlyAllowReadOnlyOperations((i & 1) != 0);
            this.mAcquiredConnections.put(sQLiteConnection, AcquiredConnectionStatus.NORMAL);
        } catch (RuntimeException e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to prepare acquired connection for session, closing it: ");
            stringBuilder.append(sQLiteConnection);
            stringBuilder.append(", connectionFlags=");
            stringBuilder.append(i);
            Log.e(TAG, stringBuilder.toString());
            closeConnectionAndLogExceptionsLocked(sQLiteConnection);
            throw e;
        }
    }

    private boolean isSessionBlockingImportantConnectionWaitersLocked(boolean z, int i) {
        ConnectionWaiter connectionWaiter = this.mConnectionWaiterQueue;
        if (connectionWaiter != null) {
            i = getPriority(i);
            while (i <= connectionWaiter.mPriority) {
                if (!z) {
                    if (connectionWaiter.mWantPrimaryConnection) {
                        connectionWaiter = connectionWaiter.mNext;
                        if (connectionWaiter == null) {
                            break;
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    private void setMaxConnectionPoolSizeLocked() {
        if (SQLiteDatabase.hasCodec() || (this.mConfiguration.openFlags & 536870912) == 0) {
            this.mMaxConnectionPoolSize = 1;
        } else {
            this.mMaxConnectionPoolSize = SQLiteGlobal.getWALConnectionPoolSize();
        }
    }

    private void throwIfClosedLocked() {
        if (!this.mIsOpen) {
            throw new IllegalStateException("Cannot perform this operation because the connection pool has been closed.");
        }
    }

    private ConnectionWaiter obtainConnectionWaiterLocked(Thread thread, long j, int i, boolean z, String str, int i2) {
        ConnectionWaiter connectionWaiter = this.mConnectionWaiterPool;
        if (connectionWaiter != null) {
            this.mConnectionWaiterPool = connectionWaiter.mNext;
            connectionWaiter.mNext = null;
        } else {
            connectionWaiter = new ConnectionWaiter();
        }
        connectionWaiter.mThread = thread;
        connectionWaiter.mStartTime = j;
        connectionWaiter.mPriority = i;
        connectionWaiter.mWantPrimaryConnection = z;
        connectionWaiter.mSql = str;
        connectionWaiter.mConnectionFlags = i2;
        return connectionWaiter;
    }

    private void recycleConnectionWaiterLocked(ConnectionWaiter connectionWaiter) {
        connectionWaiter.mNext = this.mConnectionWaiterPool;
        connectionWaiter.mThread = null;
        connectionWaiter.mSql = null;
        connectionWaiter.mAssignedConnection = null;
        connectionWaiter.mException = null;
        connectionWaiter.mNonce++;
        this.mConnectionWaiterPool = connectionWaiter;
    }

    public void enableLocalizedCollators() {
        synchronized (this.mLock) {
            if (!this.mAcquiredConnections.isEmpty() || this.mAvailablePrimaryConnection == null) {
                throw new IllegalStateException("Cannot enable localized collators while database is in use");
            }
            this.mAvailablePrimaryConnection.enableLocalizedCollators();
        }
    }

    public void dump(Printer printer, boolean z) {
        synchronized (this.mLock) {
            Iterator it;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Connection pool for ");
            stringBuilder.append(this.mConfiguration.path);
            stringBuilder.append(":");
            printer.println(stringBuilder.toString());
            stringBuilder = new StringBuilder();
            stringBuilder.append("  Open: ");
            stringBuilder.append(this.mIsOpen);
            printer.println(stringBuilder.toString());
            stringBuilder = new StringBuilder();
            stringBuilder.append("  Max connections: ");
            stringBuilder.append(this.mMaxConnectionPoolSize);
            printer.println(stringBuilder.toString());
            printer.println("  Available primary connection:");
            if (this.mAvailablePrimaryConnection != null) {
                this.mAvailablePrimaryConnection.dump(printer, z);
            } else {
                printer.println("<none>");
            }
            printer.println("  Available non-primary connections:");
            if (this.mAvailableNonPrimaryConnections.isEmpty()) {
                printer.println("<none>");
            } else {
                it = this.mAvailableNonPrimaryConnections.iterator();
                while (it.hasNext()) {
                    ((SQLiteConnection) it.next()).dump(printer, z);
                }
            }
            printer.println("  Acquired connections:");
            if (this.mAcquiredConnections.isEmpty()) {
                printer.println("<none>");
            } else {
                for (Entry entry : this.mAcquiredConnections.entrySet()) {
                    ((SQLiteConnection) entry.getKey()).dumpUnsafe(printer, z);
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("  Status: ");
                    stringBuilder2.append(entry.getValue());
                    printer.println(stringBuilder2.toString());
                }
            }
            printer.println("  Connection waiters:");
            if (this.mConnectionWaiterQueue) {
                z = false;
                long uptimeMillis = SystemClock.uptimeMillis();
                ConnectionWaiter connectionWaiter = this.mConnectionWaiterQueue;
                while (connectionWaiter != null) {
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(z);
                    stringBuilder3.append(": waited for ");
                    stringBuilder3.append(((float) (uptimeMillis - connectionWaiter.mStartTime)) * 0.001f);
                    stringBuilder3.append(" ms - thread=");
                    stringBuilder3.append(connectionWaiter.mThread);
                    stringBuilder3.append(", priority=");
                    stringBuilder3.append(connectionWaiter.mPriority);
                    stringBuilder3.append(", sql='");
                    stringBuilder3.append(connectionWaiter.mSql);
                    stringBuilder3.append("'");
                    printer.println(stringBuilder3.toString());
                    connectionWaiter = connectionWaiter.mNext;
                    z++;
                }
            } else {
                printer.println("<none>");
            }
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SQLiteConnectionPool: ");
        stringBuilder.append(this.mConfiguration.path);
        return stringBuilder.toString();
    }
}
