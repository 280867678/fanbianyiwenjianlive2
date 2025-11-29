package io.requery.android.database.sqlite;

import android.util.Log;
import androidx.core.os.CancellationSignal;
import io.requery.android.database.CursorWindow;

public final class SQLiteQuery extends SQLiteProgram {
    private static final String TAG = "SQLiteQuery";
    private final CancellationSignal mCancellationSignal;

    SQLiteQuery(SQLiteDatabase sQLiteDatabase, String str, Object[] objArr, CancellationSignal cancellationSignal) {
        super(sQLiteDatabase, str, objArr, cancellationSignal);
        this.mCancellationSignal = cancellationSignal;
    }

    int fillWindow(CursorWindow cursorWindow, int i, int i2, boolean z) {
        acquireReference();
        try {
            cursorWindow.acquireReference();
            i = getSession().executeForCursorWindow(getSql(), getBindArgs(), cursorWindow, i, i2, z, getConnectionFlags(), this.mCancellationSignal);
            cursorWindow.releaseReference();
            releaseReference();
            return i;
        } catch (int i3) {
            onCorruption();
            throw i3;
        } catch (int i32) {
            i2 = TAG;
            z = new StringBuilder();
            z.append("exception: ");
            z.append(i32.getMessage());
            z.append("; query: ");
            z.append(getSql());
            Log.e(i2, z.toString());
            throw i32;
        } catch (Throwable th) {
            releaseReference();
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SQLiteQuery: ");
        stringBuilder.append(getSql());
        return stringBuilder.toString();
    }
}
