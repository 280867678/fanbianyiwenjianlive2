package g.a.a.j;

import android.content.ContentResolver;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.CursorWindow;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;

/* loaded from: classes.dex */
public final class b implements Cursor {

    /* renamed from: b  reason: collision with root package name */
    public final CursorWindow f3511b;

    /* renamed from: c  reason: collision with root package name */
    public int f3512c;

    /* renamed from: d  reason: collision with root package name */
    public final int f3513d;

    public b(CursorWindow cursorWindow) {
        this.f3511b = cursorWindow;
        this.f3513d = cursorWindow.getNumRows();
    }

    @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public void copyStringToBuffer(int i, CharArrayBuffer charArrayBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public void deactivate() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public byte[] getBlob(int i) {
        return this.f3511b.getBlob(this.f3512c, i);
    }

    @Override // android.database.Cursor
    public int getColumnCount() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public int getColumnIndex(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public int getColumnIndexOrThrow(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public String getColumnName(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public String[] getColumnNames() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public int getCount() {
        return this.f3511b.getNumRows();
    }

    @Override // android.database.Cursor
    public double getDouble(int i) {
        return this.f3511b.getDouble(this.f3512c, i);
    }

    @Override // android.database.Cursor
    public Bundle getExtras() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public float getFloat(int i) {
        return this.f3511b.getFloat(this.f3512c, i);
    }

    @Override // android.database.Cursor
    public int getInt(int i) {
        return this.f3511b.getInt(this.f3512c, i);
    }

    @Override // android.database.Cursor
    public long getLong(int i) {
        return this.f3511b.getLong(this.f3512c, i);
    }

    @Override // android.database.Cursor
    public Uri getNotificationUri() {
        return null;
    }

    @Override // android.database.Cursor
    public int getPosition() {
        return this.f3512c;
    }

    @Override // android.database.Cursor
    public short getShort(int i) {
        return this.f3511b.getShort(this.f3512c, i);
    }

    @Override // android.database.Cursor
    public String getString(int i) {
        return this.f3511b.getString(this.f3512c, i);
    }

    @Override // android.database.Cursor
    public int getType(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public boolean getWantsAllOnMoveCalls() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public boolean isAfterLast() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public boolean isBeforeFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public boolean isClosed() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public boolean isFirst() {
        return this.f3512c == 0;
    }

    @Override // android.database.Cursor
    public boolean isLast() {
        return this.f3512c == this.f3513d - 1;
    }

    @Override // android.database.Cursor
    public boolean isNull(int i) {
        return this.f3511b.isNull(this.f3512c, i);
    }

    @Override // android.database.Cursor
    public boolean move(int i) {
        return moveToPosition(this.f3512c + i);
    }

    @Override // android.database.Cursor
    public boolean moveToFirst() {
        this.f3512c = 0;
        return this.f3513d > 0;
    }

    @Override // android.database.Cursor
    public boolean moveToLast() {
        int i = this.f3513d;
        if (i <= 0) {
            return false;
        }
        this.f3512c = i - 1;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToNext() {
        int i = this.f3512c;
        if (i >= this.f3513d - 1) {
            return false;
        }
        this.f3512c = i + 1;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToPosition(int i) {
        if (i < 0 || i >= this.f3513d) {
            return false;
        }
        this.f3512c = i;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToPrevious() {
        int i = this.f3512c;
        if (i <= 0) {
            return false;
        }
        this.f3512c = i - 1;
        return true;
    }

    @Override // android.database.Cursor
    public void registerContentObserver(ContentObserver contentObserver) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public void registerDataSetObserver(DataSetObserver dataSetObserver) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public boolean requery() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public Bundle respond(Bundle bundle) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public void setNotificationUri(ContentResolver contentResolver, Uri uri) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public void unregisterContentObserver(ContentObserver contentObserver) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
        throw new UnsupportedOperationException();
    }
}
