package io.requery.android.database.sqlite;

import android.util.Log;
import android.util.SparseIntArray;
import io.requery.android.database.AbstractWindowedCursor;
import io.requery.android.database.CursorWindow;
import java.util.HashMap;

public class SQLiteCursor extends AbstractWindowedCursor {
    static final int NO_COUNT = -1;
    static final String TAG = "SQLiteCursor";
    private final CloseGuard mCloseGuard;
    private SparseIntArray mColumnNameArray;
    private HashMap<String, Integer> mColumnNameMap;
    private final String[] mColumns;
    private int mCount = -1;
    private int mCursorWindowCapacity;
    private final SQLiteCursorDriver mDriver;
    private final SQLiteQuery mQuery;

    public SQLiteCursor(SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        if (sQLiteQuery != null) {
            this.mDriver = sQLiteCursorDriver;
            this.mQuery = sQLiteQuery;
            this.mCloseGuard = CloseGuard.get();
            this.mColumns = sQLiteQuery.getColumnNames();
            return;
        }
        throw new IllegalArgumentException("query object cannot be null");
    }

    public SQLiteDatabase getDatabase() {
        return this.mQuery.getDatabase();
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

    public static int cursorPickFillWindowStartPosition(int i, int i2) {
        return Math.max(i - (i2 / 3), 0);
    }

    private void fillWindow(int i) {
        String str = TAG;
        clearOrCreateWindow(getDatabase().getPath());
        try {
            if (this.mCount == -1) {
                this.mCount = this.mQuery.fillWindow(this.mWindow, cursorPickFillWindowStartPosition(i, 0), i, true);
                this.mCursorWindowCapacity = this.mWindow.getNumRows();
                if (Log.isLoggable(str, 3) != 0) {
                    i = new StringBuilder();
                    i.append("received count(*) from native_fill_window: ");
                    i.append(this.mCount);
                    Log.d(str, i.toString());
                    return;
                }
                return;
            }
            this.mQuery.fillWindow(this.mWindow, cursorPickFillWindowStartPosition(i, this.mCursorWindowCapacity), i, false);
        } catch (int i2) {
            setWindow(null);
            throw i2;
        }
    }

    public int getColumnIndex(String str) {
        int i = -1;
        if (this.mColumnNameArray == null && this.mColumnNameMap == null) {
            Object obj;
            String[] strArr = this.mColumns;
            int length = strArr.length;
            SparseIntArray sparseIntArray = new SparseIntArray(length);
            for (int i2 = 0; i2 < length; i2++) {
                int hashCode = strArr[i2].hashCode();
                if (sparseIntArray.get(hashCode, -1) != -1) {
                    obj = 1;
                    break;
                }
                sparseIntArray.put(hashCode, i2);
            }
            obj = null;
            if (obj != null) {
                this.mColumnNameMap = new HashMap();
                for (int i3 = 0; i3 < length; i3++) {
                    this.mColumnNameMap.put(strArr[i3], Integer.valueOf(i3));
                }
            } else {
                this.mColumnNameArray = sparseIntArray;
            }
        }
        int lastIndexOf = str.lastIndexOf(46);
        if (lastIndexOf != -1) {
            Throwable exception = new Exception();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("requesting column name with table name -- ");
            stringBuilder.append(str);
            Log.e(TAG, stringBuilder.toString(), exception);
            str = str.substring(lastIndexOf + 1);
        }
        HashMap hashMap = this.mColumnNameMap;
        if (hashMap == null) {
            return this.mColumnNameArray.get(str.hashCode(), -1);
        }
        Integer num = (Integer) hashMap.get(str);
        if (num != null) {
            i = num.intValue();
        }
        return i;
    }

    public String[] getColumnNames() {
        return this.mColumns;
    }

    public void deactivate() {
        super.deactivate();
        this.mDriver.cursorDeactivated();
    }

    public void close() {
        super.close();
        synchronized (this) {
            this.mQuery.close();
            this.mDriver.cursorClosed();
        }
    }

    public boolean requery() {
        if (isClosed()) {
            return false;
        }
        synchronized (this) {
            if (this.mQuery.getDatabase().isOpen()) {
                if (this.mWindow != null) {
                    this.mWindow.clear();
                }
                this.mPos = -1;
                this.mCount = -1;
                this.mDriver.cursorRequeried(this);
                try {
                    return super.requery();
                } catch (Throwable e) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("requery() failed ");
                    stringBuilder.append(e.getMessage());
                    Log.w(TAG, stringBuilder.toString(), e);
                    return false;
                }
            }
            return false;
        }
    }

    public void setWindow(CursorWindow cursorWindow) {
        super.setWindow(cursorWindow);
        this.mCount = -1;
    }

    public void setSelectionArguments(String[] strArr) {
        this.mDriver.setBindArguments(strArr);
    }

    protected void finalize() {
        try {
            if (this.mWindow != null) {
                this.mCloseGuard.warnIfOpen();
                close();
            }
            super.finalize();
        } catch (Throwable th) {
            super.finalize();
        }
    }
}
