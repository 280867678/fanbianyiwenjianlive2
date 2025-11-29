package net.sqlcipher.database;

import android.database.DataSetObserver;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.locks.ReentrantLock;
import net.sqlcipher.AbstractWindowedCursor;
import net.sqlcipher.CursorWindow;

public class SQLiteCursor extends AbstractWindowedCursor {
    static final int NO_COUNT = -1;
    static final String TAG = "Cursor";
    private boolean fillWindowForwardOnly;
    private Map<String, Integer> mColumnNameMap;
    private String[] mColumns;
    private int mCount = -1;
    private int mCursorState;
    private int mCursorWindowCapacity;
    private SQLiteDatabase mDatabase;
    private SQLiteCursorDriver mDriver;
    private String mEditTable;
    private int mInitialRead;
    private ReentrantLock mLock;
    private int mMaxRead;
    protected MainThreadNotificationHandler mNotificationHandler;
    private boolean mPendingData;
    private SQLiteQuery mQuery;
    private Throwable mStackTrace;

    protected static class MainThreadNotificationHandler extends Handler {
        private final WeakReference<SQLiteCursor> wrappedCursor;

        MainThreadNotificationHandler(SQLiteCursor sQLiteCursor) {
            this.wrappedCursor = new WeakReference(sQLiteCursor);
        }

        public void handleMessage(Message message) {
            SQLiteCursor sQLiteCursor = (SQLiteCursor) this.wrappedCursor.get();
            if (sQLiteCursor != null) {
                sQLiteCursor.notifyDataSetChange();
            }
        }
    }

    private final class QueryThread implements Runnable {
        private final int mThreadState;

        QueryThread(int i) {
            this.mThreadState = i;
        }

        private void sendMessage() {
            SQLiteCursor sQLiteCursor = SQLiteCursor.this;
            Handler handler = sQLiteCursor.mNotificationHandler;
            if (handler != null) {
                handler.sendEmptyMessage(1);
                SQLiteCursor.this.mPendingData = false;
                return;
            }
            sQLiteCursor.mPendingData = true;
        }

        public void run() {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r4 = this;
            r0 = net.sqlcipher.database.SQLiteCursor.this;
            r0 = r0.mWindow;
            r1 = android.os.Process.myTid();
            r2 = 10;
            android.os.Process.setThreadPriority(r1, r2);
        L_0x000f:
            r1 = net.sqlcipher.database.SQLiteCursor.this;
            r1 = r1.mLock;
            if (r1 != 0) goto L_0x0022;
        L_0x0017:
            r1 = net.sqlcipher.database.SQLiteCursor.this;
            r2 = new java.util.concurrent.locks.ReentrantLock;
            r3 = 1;
            r2.<init>(r3);
            r1.mLock = r2;
        L_0x0022:
            r1 = net.sqlcipher.database.SQLiteCursor.this;
            r1 = r1.mLock;
            r1.lock();
            r1 = net.sqlcipher.database.SQLiteCursor.this;
            r1 = r1.mCursorState;
            r2 = r4.mThreadState;
            if (r1 == r2) goto L_0x003f;
        L_0x0035:
            r0 = net.sqlcipher.database.SQLiteCursor.this;
            r0 = r0.mLock;
            r0.unlock();
            goto L_0x0096;
        L_0x003f:
            r1 = net.sqlcipher.database.SQLiteCursor.this;	 Catch:{ Exception -> 0x008d, all -> 0x0082 }
            r1 = r1.mQuery;	 Catch:{ Exception -> 0x008d, all -> 0x0082 }
            r2 = net.sqlcipher.database.SQLiteCursor.this;	 Catch:{ Exception -> 0x008d, all -> 0x0082 }
            r2 = r2.mMaxRead;	 Catch:{ Exception -> 0x008d, all -> 0x0082 }
            r3 = net.sqlcipher.database.SQLiteCursor.this;	 Catch:{ Exception -> 0x008d, all -> 0x0082 }
            r3 = r3.mCount;	 Catch:{ Exception -> 0x008d, all -> 0x0082 }
            r1 = r1.fillWindow(r0, r2, r3);	 Catch:{ Exception -> 0x008d, all -> 0x0082 }
            if (r1 == 0) goto L_0x008d;	 Catch:{ Exception -> 0x008d, all -> 0x0082 }
        L_0x0057:
            r2 = -1;	 Catch:{ Exception -> 0x008d, all -> 0x0082 }
            if (r1 != r2) goto L_0x0079;	 Catch:{ Exception -> 0x008d, all -> 0x0082 }
        L_0x005a:
            r1 = net.sqlcipher.database.SQLiteCursor.this;	 Catch:{ Exception -> 0x008d, all -> 0x0082 }
            r2 = net.sqlcipher.database.SQLiteCursor.this;	 Catch:{ Exception -> 0x008d, all -> 0x0082 }
            r2 = r2.mCount;	 Catch:{ Exception -> 0x008d, all -> 0x0082 }
            r3 = net.sqlcipher.database.SQLiteCursor.this;	 Catch:{ Exception -> 0x008d, all -> 0x0082 }
            r3 = r3.mMaxRead;	 Catch:{ Exception -> 0x008d, all -> 0x0082 }
            r2 = r2 + r3;	 Catch:{ Exception -> 0x008d, all -> 0x0082 }
            r1.mCount = r2;	 Catch:{ Exception -> 0x008d, all -> 0x0082 }
            r4.sendMessage();	 Catch:{ Exception -> 0x008d, all -> 0x0082 }
            r1 = net.sqlcipher.database.SQLiteCursor.this;
            r1 = r1.mLock;
            r1.unlock();
            goto L_0x000f;
        L_0x0079:
            r0 = net.sqlcipher.database.SQLiteCursor.this;	 Catch:{ Exception -> 0x008d, all -> 0x0082 }
            r0.mCount = r1;	 Catch:{ Exception -> 0x008d, all -> 0x0082 }
            r4.sendMessage();	 Catch:{ Exception -> 0x008d, all -> 0x0082 }
            goto L_0x008d;
        L_0x0082:
            r0 = move-exception;
            r1 = net.sqlcipher.database.SQLiteCursor.this;
            r1 = r1.mLock;
            r1.unlock();
            throw r0;
        L_0x008d:
            r0 = net.sqlcipher.database.SQLiteCursor.this;
            r0 = r0.mLock;
            r0.unlock();
        L_0x0096:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: net.sqlcipher.database.SQLiteCursor.QueryThread.run():void");
        }
    }

    public void setFillWindowForwardOnly(boolean z) {
        this.fillWindowForwardOnly = z;
    }

    public void setLoadStyle(int i, int i2) {
        this.mMaxRead = i2;
        this.mInitialRead = i;
        this.mLock = new ReentrantLock(1);
    }

    private void queryThreadLock() {
        ReentrantLock reentrantLock = this.mLock;
        if (reentrantLock != null) {
            reentrantLock.lock();
        }
    }

    private void queryThreadUnlock() {
        ReentrantLock reentrantLock = this.mLock;
        if (reentrantLock != null) {
            reentrantLock.unlock();
        }
    }

    public void registerDataSetObserver(DataSetObserver dataSetObserver) {
        super.registerDataSetObserver(dataSetObserver);
        if (!(2147483647 == this.mMaxRead && 2147483647 == this.mInitialRead) && this.mNotificationHandler == null) {
            queryThreadLock();
            try {
                this.mNotificationHandler = new MainThreadNotificationHandler(this);
                if (this.mPendingData != null) {
                    notifyDataSetChange();
                    this.mPendingData = null;
                }
                queryThreadUnlock();
            } catch (Throwable th) {
                queryThreadUnlock();
            }
        }
    }

    public SQLiteCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        int i = 0;
        this.mCursorWindowCapacity = 0;
        this.fillWindowForwardOnly = false;
        this.mMaxRead = Integer.MAX_VALUE;
        this.mInitialRead = Integer.MAX_VALUE;
        this.mCursorState = 0;
        this.mLock = null;
        this.mPendingData = false;
        this.mStackTrace = new DatabaseObjectNotClosedException().fillInStackTrace();
        this.mDatabase = sQLiteDatabase;
        this.mDriver = sQLiteCursorDriver;
        this.mEditTable = str;
        this.mColumnNameMap = null;
        this.mQuery = sQLiteQuery;
        try {
            sQLiteDatabase.lock();
            sQLiteCursorDriver = this.mQuery.columnCountLocked();
            this.mColumns = new String[sQLiteCursorDriver];
            while (i < sQLiteCursorDriver) {
                str = this.mQuery.columnNameLocked(i);
                this.mColumns[i] = str;
                if (TransferTable.COLUMN_ID.equals(str) != null) {
                    this.mRowIdColumnIndex = i;
                }
                i++;
            }
        } finally {
            sQLiteDatabase.unlock();
        }
    }

    public SQLiteDatabase getDatabase() {
        return this.mDatabase;
    }

    public boolean onMove(int i, int i2) {
        i = this.mWindow;
        if (i == 0 || i2 < i.getStartPosition() || i2 >= this.mWindow.getStartPosition() + this.mWindow.getNumRows()) {
            fillWindow(i2);
        }
        return true;
    }

    public int getCount() {
        if (this.mCount == -1) {
            fillWindow(0);
        }
        return this.mCount;
    }

    private void fillWindow(int i) {
        int i2;
        if (this.mWindow == null) {
            this.mWindow = new CursorWindow(true);
        } else {
            this.mCursorState++;
            queryThreadLock();
            try {
                this.mWindow.clear();
            } finally {
                queryThreadUnlock();
            }
        }
        if (this.fillWindowForwardOnly) {
            i2 = i;
        } else if (this.mCount == -1) {
            i2 = cursorPickFillWindowStartPosition(i, 0);
        } else {
            i2 = cursorPickFillWindowStartPosition(i, this.mCursorWindowCapacity);
        }
        this.mWindow.setStartPosition(i2);
        this.mWindow.setRequiredPosition(i);
        this.mCount = this.mQuery.fillWindow(this.mWindow, this.mInitialRead, 0);
        if (this.mCursorWindowCapacity == 0) {
            this.mCursorWindowCapacity = this.mWindow.getNumRows();
        }
        if (this.mCount == -1) {
            this.mCount = i2 + this.mInitialRead;
            new Thread(new QueryThread(this.mCursorState), "query thread").start();
        }
    }

    public int getColumnIndex(String str) {
        if (this.mColumnNameMap == null) {
            String[] strArr = this.mColumns;
            int length = strArr.length;
            Map hashMap = new HashMap(length, 1.0f);
            for (int i = 0; i < length; i++) {
                hashMap.put(strArr[i], Integer.valueOf(i));
            }
            this.mColumnNameMap = hashMap;
        }
        if (str.lastIndexOf(46) != -1) {
            Exception exception = new Exception();
        }
        Integer num = (Integer) this.mColumnNameMap.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public boolean deleteRow() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r7 = this;
        r7.checkPosition();
        r0 = r7.mRowIdColumnIndex;
        r1 = 0;
        r2 = -1;
        if (r0 == r2) goto L_0x005b;
    L_0x0009:
        r0 = r7.mCurrentRowID;
        if (r0 != 0) goto L_0x000e;
    L_0x000d:
        goto L_0x005b;
    L_0x000e:
        r0 = r7.mDatabase;
        r0.lock();
        r0 = 1;
        r2 = r7.mDatabase;	 Catch:{ SQLException -> 0x0040 }
        r3 = r7.mEditTable;	 Catch:{ SQLException -> 0x0040 }
        r4 = new java.lang.StringBuilder;	 Catch:{ SQLException -> 0x0040 }
        r4.<init>();	 Catch:{ SQLException -> 0x0040 }
        r5 = r7.mColumns;	 Catch:{ SQLException -> 0x0040 }
        r6 = r7.mRowIdColumnIndex;	 Catch:{ SQLException -> 0x0040 }
        r5 = r5[r6];	 Catch:{ SQLException -> 0x0040 }
        r4.append(r5);	 Catch:{ SQLException -> 0x0040 }
        r5 = "=?";	 Catch:{ SQLException -> 0x0040 }
        r4.append(r5);	 Catch:{ SQLException -> 0x0040 }
        r4 = r4.toString();	 Catch:{ SQLException -> 0x0040 }
        r5 = new java.lang.String[r0];	 Catch:{ SQLException -> 0x0040 }
        r6 = r7.mCurrentRowID;	 Catch:{ SQLException -> 0x0040 }
        r6 = r6.toString();	 Catch:{ SQLException -> 0x0040 }
        r5[r1] = r6;	 Catch:{ SQLException -> 0x0040 }
        r2.delete(r3, r4, r5);	 Catch:{ SQLException -> 0x0040 }
        r2 = 1;
        goto L_0x0041;
    L_0x003e:
        r0 = move-exception;
        goto L_0x0055;
    L_0x0040:
        r2 = 0;
    L_0x0041:
        r3 = r7.mPos;	 Catch:{ all -> 0x003e }
        r7.requery();	 Catch:{ all -> 0x003e }
        r7.moveToPosition(r3);	 Catch:{ all -> 0x003e }
        r3 = r7.mDatabase;
        r3.unlock();
        if (r2 == 0) goto L_0x0054;
    L_0x0050:
        r7.onChange(r0);
        return r0;
    L_0x0054:
        return r1;
    L_0x0055:
        r1 = r7.mDatabase;
        r1.unlock();
        throw r0;
    L_0x005b:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: net.sqlcipher.database.SQLiteCursor.deleteRow():boolean");
    }

    public String[] getColumnNames() {
        return this.mColumns;
    }

    public boolean supportsUpdates() {
        return TextUtils.isEmpty(this.mEditTable) ^ 1;
    }

    public boolean commitUpdates(Map<? extends Long, ? extends Map<String, Object>> map) {
        if (!supportsUpdates()) {
            return false;
        }
        synchronized (this.mUpdatedRows) {
            if (map != null) {
                this.mUpdatedRows.putAll(map);
            }
            if (this.mUpdatedRows.size() == null) {
                return true;
            }
            this.mDatabase.beginTransaction();
            try {
                map = new StringBuilder(128);
                for (Entry entry : this.mUpdatedRows.entrySet()) {
                    Map map2 = (Map) entry.getValue();
                    Long l = (Long) entry.getKey();
                    if (l == null || map2 == null) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("null rowId or values found! rowId = ");
                        stringBuilder.append(l);
                        stringBuilder.append(", values = ");
                        stringBuilder.append(map2);
                        throw new IllegalStateException(stringBuilder.toString());
                    } else if (map2.size() != 0) {
                        long longValue = l.longValue();
                        Iterator it = map2.entrySet().iterator();
                        map.setLength(0);
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("UPDATE ");
                        stringBuilder2.append(this.mEditTable);
                        stringBuilder2.append(" SET ");
                        map.append(stringBuilder2.toString());
                        Object[] objArr = new Object[map2.size()];
                        int i = 0;
                        while (it.hasNext()) {
                            Entry entry2 = (Entry) it.next();
                            map.append((String) entry2.getKey());
                            map.append("=?");
                            objArr[i] = entry2.getValue();
                            if (it.hasNext()) {
                                map.append(", ");
                            }
                            i++;
                        }
                        StringBuilder stringBuilder3 = new StringBuilder();
                        stringBuilder3.append(" WHERE ");
                        stringBuilder3.append(this.mColumns[this.mRowIdColumnIndex]);
                        stringBuilder3.append('=');
                        stringBuilder3.append(longValue);
                        map.append(stringBuilder3.toString());
                        map.append(';');
                        this.mDatabase.execSQL(map.toString(), objArr);
                        this.mDatabase.rowUpdated(this.mEditTable, longValue);
                    }
                }
                this.mDatabase.setTransactionSuccessful();
                this.mUpdatedRows.clear();
                onChange(true);
                return true;
            } finally {
                this.mDatabase.endTransaction();
            }
        }
    }

    private void deactivateCommon() {
        this.mCursorState = 0;
        CursorWindow cursorWindow = this.mWindow;
        if (cursorWindow != null) {
            cursorWindow.close();
            this.mWindow = null;
        }
    }

    public void deactivate() {
        super.deactivate();
        deactivateCommon();
        this.mDriver.cursorDeactivated();
    }

    public void close() {
        super.close();
        deactivateCommon();
        this.mQuery.close();
        this.mDriver.cursorClosed();
    }

    public boolean requery() {
        if (isClosed()) {
            return false;
        }
        this.mDatabase.lock();
        try {
            if (this.mWindow != null) {
                this.mWindow.clear();
            }
            this.mPos = -1;
            this.mDriver.cursorRequeried(this);
            this.mCount = -1;
            this.mCursorState++;
            queryThreadLock();
            this.mQuery.requery();
            queryThreadUnlock();
            this.mDatabase.unlock();
            return super.requery();
        } catch (Throwable th) {
            this.mDatabase.unlock();
        }
    }

    public void setWindow(CursorWindow cursorWindow) {
        if (this.mWindow != null) {
            this.mCursorState++;
            queryThreadLock();
            try {
                this.mWindow.close();
                this.mCount = -1;
            } finally {
                queryThreadUnlock();
            }
        }
        this.mWindow = cursorWindow;
    }

    public void setSelectionArguments(String[] strArr) {
        this.mDriver.setBindArguments(strArr);
    }

    protected void finalize() {
        try {
            if (this.mWindow != null) {
                this.mQuery.mSql.length();
                close();
                SQLiteDebug.notifyActiveCursorFinalized();
            }
            super.finalize();
        } catch (Throwable th) {
            super.finalize();
        }
    }

    public void fillWindow(int i, android.database.CursorWindow cursorWindow) {
        if (this.mWindow == null) {
            this.mWindow = new CursorWindow(true);
        } else {
            this.mCursorState += 1;
            queryThreadLock();
            try {
                this.mWindow.clear();
            } finally {
                queryThreadUnlock();
            }
        }
        if (this.fillWindowForwardOnly != null) {
            cursorWindow = i;
        } else if (this.mCount == -1) {
            cursorWindow = cursorPickFillWindowStartPosition(i, 0);
        } else {
            cursorWindow = cursorPickFillWindowStartPosition(i, this.mCursorWindowCapacity);
        }
        this.mWindow.setStartPosition(cursorWindow);
        this.mWindow.setRequiredPosition(i);
        this.mCount = this.mQuery.fillWindow(this.mWindow, this.mInitialRead, 0);
        if (this.mCursorWindowCapacity == 0) {
            this.mCursorWindowCapacity = this.mWindow.getNumRows();
        }
        if (this.mCount == -1) {
            this.mCount = cursorWindow + this.mInitialRead;
            new Thread(new QueryThread(this.mCursorState), "query thread").start();
        }
    }

    public int cursorPickFillWindowStartPosition(int i, int i2) {
        return Math.max(i - (i2 / 3), 0);
    }
}
