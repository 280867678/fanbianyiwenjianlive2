package net.sqlcipher;

import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.DataSetObserver;
import android.os.Bundle;
import android.util.Log;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;

public final class BulkCursorToCursorAdaptor extends AbstractWindowedCursor {
    private static final String TAG = "BulkCursor";
    private IBulkCursor mBulkCursor;
    private String[] mColumns;
    private int mCount;
    private SelfContentObserver mObserverBridge;
    private boolean mWantsAllOnMoveCalls;

    public void copyStringToBuffer(int i, CharArrayBuffer charArrayBuffer) {
    }

    public void registerContentObserver(ContentObserver contentObserver) {
    }

    public void registerDataSetObserver(DataSetObserver dataSetObserver) {
    }

    public void unregisterContentObserver(ContentObserver contentObserver) {
    }

    public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
    }

    public void set(net.sqlcipher.IBulkCursor r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r1.mBulkCursor = r2;
        r2 = r1.mBulkCursor;	 Catch:{ RemoteException -> 0x0023 }
        r2 = r2.count();	 Catch:{ RemoteException -> 0x0023 }
        r1.mCount = r2;	 Catch:{ RemoteException -> 0x0023 }
        r2 = r1.mBulkCursor;	 Catch:{ RemoteException -> 0x0023 }
        r2 = r2.getWantsAllOnMoveCalls();	 Catch:{ RemoteException -> 0x0023 }
        r1.mWantsAllOnMoveCalls = r2;	 Catch:{ RemoteException -> 0x0023 }
        r2 = r1.mBulkCursor;	 Catch:{ RemoteException -> 0x0023 }
        r2 = r2.getColumnNames();	 Catch:{ RemoteException -> 0x0023 }
        r1.mColumns = r2;	 Catch:{ RemoteException -> 0x0023 }
        r2 = r1.mColumns;	 Catch:{ RemoteException -> 0x0023 }
        r2 = findRowIdColumnIndex(r2);	 Catch:{ RemoteException -> 0x0023 }
        r1.mRowIdColumnIndex = r2;	 Catch:{ RemoteException -> 0x0023 }
        goto L_0x002a;
    L_0x0023:
        r2 = "BulkCursor";
        r0 = "Setup failed because the remote process is dead";
        android.util.Log.e(r2, r0);
    L_0x002a:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: net.sqlcipher.BulkCursorToCursorAdaptor.set(net.sqlcipher.IBulkCursor):void");
    }

    public void set(IBulkCursor iBulkCursor, int i, int i2) {
        this.mBulkCursor = iBulkCursor;
        this.mColumns = null;
        this.mCount = i;
        this.mRowIdColumnIndex = i2;
    }

    public static int findRowIdColumnIndex(String[] strArr) {
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            if (strArr[i].equals(TransferTable.COLUMN_ID)) {
                return i;
            }
        }
        return -1;
    }

    public synchronized IContentObserver getObserver() {
        if (this.mObserverBridge == null) {
            this.mObserverBridge = new SelfContentObserver(this);
        }
        return null;
    }

    public int getCount() {
        return this.mCount;
    }

    public boolean onMove(int r3, int r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r3 = 0;
        r0 = r2.mWindow;	 Catch:{ RemoteException -> 0x003f }
        if (r0 == 0) goto L_0x0030;	 Catch:{ RemoteException -> 0x003f }
    L_0x0005:
        r0 = r2.mWindow;	 Catch:{ RemoteException -> 0x003f }
        r0 = r0.getStartPosition();	 Catch:{ RemoteException -> 0x003f }
        if (r4 < r0) goto L_0x0027;	 Catch:{ RemoteException -> 0x003f }
    L_0x000d:
        r0 = r2.mWindow;	 Catch:{ RemoteException -> 0x003f }
        r0 = r0.getStartPosition();	 Catch:{ RemoteException -> 0x003f }
        r1 = r2.mWindow;	 Catch:{ RemoteException -> 0x003f }
        r1 = r1.getNumRows();	 Catch:{ RemoteException -> 0x003f }
        r0 = r0 + r1;	 Catch:{ RemoteException -> 0x003f }
        if (r4 < r0) goto L_0x001d;	 Catch:{ RemoteException -> 0x003f }
    L_0x001c:
        goto L_0x0027;	 Catch:{ RemoteException -> 0x003f }
    L_0x001d:
        r0 = r2.mWantsAllOnMoveCalls;	 Catch:{ RemoteException -> 0x003f }
        if (r0 == 0) goto L_0x0038;	 Catch:{ RemoteException -> 0x003f }
    L_0x0021:
        r0 = r2.mBulkCursor;	 Catch:{ RemoteException -> 0x003f }
        r0.onMove(r4);	 Catch:{ RemoteException -> 0x003f }
        goto L_0x0038;	 Catch:{ RemoteException -> 0x003f }
    L_0x0027:
        r0 = r2.mBulkCursor;	 Catch:{ RemoteException -> 0x003f }
        r4 = r0.getWindow(r4);	 Catch:{ RemoteException -> 0x003f }
        r2.mWindow = r4;	 Catch:{ RemoteException -> 0x003f }
        goto L_0x0038;	 Catch:{ RemoteException -> 0x003f }
    L_0x0030:
        r0 = r2.mBulkCursor;	 Catch:{ RemoteException -> 0x003f }
        r4 = r0.getWindow(r4);	 Catch:{ RemoteException -> 0x003f }
        r2.mWindow = r4;	 Catch:{ RemoteException -> 0x003f }
    L_0x0038:
        r4 = r2.mWindow;
        if (r4 != 0) goto L_0x003d;
    L_0x003c:
        return r3;
    L_0x003d:
        r3 = 1;
        return r3;
    L_0x003f:
        r4 = "BulkCursor";
        r0 = "Unable to get window because the remote process is dead";
        android.util.Log.e(r4, r0);
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: net.sqlcipher.BulkCursorToCursorAdaptor.onMove(int, int):boolean");
    }

    public void deactivate() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        super.deactivate();
        r0 = r2.mBulkCursor;	 Catch:{ RemoteException -> 0x0009 }
        r0.deactivate();	 Catch:{ RemoteException -> 0x0009 }
        goto L_0x0010;
    L_0x0009:
        r0 = "BulkCursor";
        r1 = "Remote process exception when deactivating";
        android.util.Log.w(r0, r1);
    L_0x0010:
        r0 = 0;
        r2.mWindow = r0;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: net.sqlcipher.BulkCursorToCursorAdaptor.deactivate():void");
    }

    public void close() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        super.close();
        r0 = r2.mBulkCursor;	 Catch:{ RemoteException -> 0x0009 }
        r0.close();	 Catch:{ RemoteException -> 0x0009 }
        goto L_0x0010;
    L_0x0009:
        r0 = "BulkCursor";
        r1 = "Remote process exception when closing";
        android.util.Log.w(r0, r1);
    L_0x0010:
        r0 = 0;
        r2.mWindow = r0;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: net.sqlcipher.BulkCursorToCursorAdaptor.close():void");
    }

    public boolean requery() {
        try {
            this.mCount = this.mBulkCursor.requery(getObserver(), new CursorWindow(false));
            if (this.mCount != -1) {
                this.mPos = -1;
                this.mWindow = null;
                super.requery();
                return true;
            }
            deactivate();
            return false;
        } catch (Exception e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to requery because the remote process exception ");
            stringBuilder.append(e.getMessage());
            Log.e(TAG, stringBuilder.toString());
            deactivate();
            return false;
        }
    }

    public boolean deleteRow() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = r3.mBulkCursor;	 Catch:{ RemoteException -> 0x002d }
        r1 = r3.mPos;	 Catch:{ RemoteException -> 0x002d }
        r0 = r0.deleteRow(r1);	 Catch:{ RemoteException -> 0x002d }
        if (r0 == 0) goto L_0x002c;	 Catch:{ RemoteException -> 0x002d }
    L_0x000a:
        r1 = 0;	 Catch:{ RemoteException -> 0x002d }
        r3.mWindow = r1;	 Catch:{ RemoteException -> 0x002d }
        r1 = r3.mBulkCursor;	 Catch:{ RemoteException -> 0x002d }
        r1 = r1.count();	 Catch:{ RemoteException -> 0x002d }
        r3.mCount = r1;	 Catch:{ RemoteException -> 0x002d }
        r1 = r3.mPos;	 Catch:{ RemoteException -> 0x002d }
        r2 = r3.mCount;	 Catch:{ RemoteException -> 0x002d }
        if (r1 >= r2) goto L_0x0024;	 Catch:{ RemoteException -> 0x002d }
    L_0x001b:
        r1 = r3.mPos;	 Catch:{ RemoteException -> 0x002d }
        r2 = -1;	 Catch:{ RemoteException -> 0x002d }
        r3.mPos = r2;	 Catch:{ RemoteException -> 0x002d }
        r3.moveToPosition(r1);	 Catch:{ RemoteException -> 0x002d }
        goto L_0x0028;	 Catch:{ RemoteException -> 0x002d }
    L_0x0024:
        r1 = r3.mCount;	 Catch:{ RemoteException -> 0x002d }
        r3.mPos = r1;	 Catch:{ RemoteException -> 0x002d }
    L_0x0028:
        r1 = 1;	 Catch:{ RemoteException -> 0x002d }
        r3.onChange(r1);	 Catch:{ RemoteException -> 0x002d }
    L_0x002c:
        return r0;
    L_0x002d:
        r0 = "BulkCursor";
        r1 = "Unable to delete row because the remote process is dead";
        android.util.Log.e(r0, r1);
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: net.sqlcipher.BulkCursorToCursorAdaptor.deleteRow():boolean");
    }

    public java.lang.String[] getColumnNames() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = r2.mColumns;
        if (r0 != 0) goto L_0x0016;
    L_0x0004:
        r0 = r2.mBulkCursor;	 Catch:{ RemoteException -> 0x000d }
        r0 = r0.getColumnNames();	 Catch:{ RemoteException -> 0x000d }
        r2.mColumns = r0;	 Catch:{ RemoteException -> 0x000d }
        goto L_0x0016;
    L_0x000d:
        r0 = "BulkCursor";
        r1 = "Unable to fetch column names because the remote process is dead";
        android.util.Log.e(r0, r1);
        r0 = 0;
        return r0;
    L_0x0016:
        r0 = r2.mColumns;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: net.sqlcipher.BulkCursorToCursorAdaptor.getColumnNames():java.lang.String[]");
    }

    public boolean commitUpdates(java.util.Map<? extends java.lang.Long, ? extends java.util.Map<java.lang.String, java.lang.Object>> r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = r4.supportsUpdates();
        r1 = 0;
        if (r0 != 0) goto L_0x000f;
    L_0x0007:
        r5 = "BulkCursor";
        r0 = "commitUpdates not supported on this cursor, did you include the _id column?";
        android.util.Log.e(r5, r0);
        return r1;
    L_0x000f:
        r0 = r4.mUpdatedRows;
        monitor-enter(r0);
        if (r5 == 0) goto L_0x0019;
    L_0x0014:
        r2 = r4.mUpdatedRows;	 Catch:{ all -> 0x0041 }
        r2.putAll(r5);	 Catch:{ all -> 0x0041 }
    L_0x0019:
        r5 = r4.mUpdatedRows;	 Catch:{ all -> 0x0041 }
        r5 = r5.size();	 Catch:{ all -> 0x0041 }
        if (r5 > 0) goto L_0x0023;	 Catch:{ all -> 0x0041 }
    L_0x0021:
        monitor-exit(r0);	 Catch:{ all -> 0x0041 }
        return r1;
    L_0x0023:
        r5 = r4.mBulkCursor;	 Catch:{ RemoteException -> 0x0038 }
        r2 = r4.mUpdatedRows;	 Catch:{ RemoteException -> 0x0038 }
        r5 = r5.updateRows(r2);	 Catch:{ RemoteException -> 0x0038 }
        r2 = 1;	 Catch:{ RemoteException -> 0x0038 }
        if (r5 != r2) goto L_0x0036;	 Catch:{ RemoteException -> 0x0038 }
    L_0x002e:
        r3 = r4.mUpdatedRows;	 Catch:{ RemoteException -> 0x0038 }
        r3.clear();	 Catch:{ RemoteException -> 0x0038 }
        r4.onChange(r2);	 Catch:{ RemoteException -> 0x0038 }
    L_0x0036:
        monitor-exit(r0);	 Catch:{ all -> 0x0041 }
        return r5;	 Catch:{ all -> 0x0041 }
    L_0x0038:
        r5 = "BulkCursor";	 Catch:{ all -> 0x0041 }
        r2 = "Unable to commit updates because the remote process is dead";	 Catch:{ all -> 0x0041 }
        android.util.Log.e(r5, r2);	 Catch:{ all -> 0x0041 }
        monitor-exit(r0);	 Catch:{ all -> 0x0041 }
        return r1;	 Catch:{ all -> 0x0041 }
    L_0x0041:
        r5 = move-exception;	 Catch:{ all -> 0x0041 }
        monitor-exit(r0);	 Catch:{ all -> 0x0041 }
        throw r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: net.sqlcipher.BulkCursorToCursorAdaptor.commitUpdates(java.util.Map):boolean");
    }

    public Bundle getExtras() {
        try {
            return this.mBulkCursor.getExtras();
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public Bundle respond(Bundle bundle) {
        try {
            return this.mBulkCursor.respond(bundle);
        } catch (Bundle bundle2) {
            Log.w(TAG, "respond() threw RemoteException, returning an empty bundle.", bundle2);
            return Bundle.EMPTY;
        }
    }
}
