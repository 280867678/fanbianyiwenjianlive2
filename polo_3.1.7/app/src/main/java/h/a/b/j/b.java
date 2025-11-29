package h.a.b.j;

import android.content.ContentResolver;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.CursorWindow;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;

/* compiled from: FastCursor.java */
/* loaded from: classes2.dex */
public final class b implements Cursor {

    /* renamed from: b  reason: collision with root package name */
    public final CursorWindow f14740b;

    /* renamed from: c  reason: collision with root package name */
    public int f14741c;

    /* renamed from: d  reason: collision with root package name */
    public final int f14742d;

    public b(CursorWindow cursorWindow) {
        this.f14740b = cursorWindow;
        this.f14742d = cursorWindow.getNumRows();
    }

    @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public void copyStringToBuffer(int i2, CharArrayBuffer charArrayBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public void deactivate() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public byte[] getBlob(int i2) {
        return this.f14740b.getBlob(this.f14741c, i2);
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
    public int getColumnIndexOrThrow(String str) throws IllegalArgumentException {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public String getColumnName(int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public String[] getColumnNames() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public int getCount() {
        return this.f14740b.getNumRows();
    }

    @Override // android.database.Cursor
    public double getDouble(int i2) {
        return this.f14740b.getDouble(this.f14741c, i2);
    }

    @Override // android.database.Cursor
    public Bundle getExtras() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public float getFloat(int i2) {
        return this.f14740b.getFloat(this.f14741c, i2);
    }

    @Override // android.database.Cursor
    public int getInt(int i2) {
        return this.f14740b.getInt(this.f14741c, i2);
    }

    @Override // android.database.Cursor
    public long getLong(int i2) {
        return this.f14740b.getLong(this.f14741c, i2);
    }

    @Override // android.database.Cursor
    public Uri getNotificationUri() {
        return null;
    }

    @Override // android.database.Cursor
    public int getPosition() {
        return this.f14741c;
    }

    @Override // android.database.Cursor
    public short getShort(int i2) {
        return this.f14740b.getShort(this.f14741c, i2);
    }

    @Override // android.database.Cursor
    public String getString(int i2) {
        return this.f14740b.getString(this.f14741c, i2);
    }

    @Override // android.database.Cursor
    public int getType(int i2) {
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
        return this.f14741c == 0;
    }

    @Override // android.database.Cursor
    public boolean isLast() {
        return this.f14741c == this.f14742d - 1;
    }

    @Override // android.database.Cursor
    public boolean isNull(int i2) {
        return this.f14740b.isNull(this.f14741c, i2);
    }

    @Override // android.database.Cursor
    public boolean move(int i2) {
        return moveToPosition(this.f14741c + i2);
    }

    @Override // android.database.Cursor
    public boolean moveToFirst() {
        this.f14741c = 0;
        return this.f14742d > 0;
    }

    @Override // android.database.Cursor
    public boolean moveToLast() {
        int i2 = this.f14742d;
        if (i2 <= 0) {
            return false;
        }
        this.f14741c = i2 - 1;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToNext() {
        int i2 = this.f14741c;
        if (i2 >= this.f14742d - 1) {
            return false;
        }
        this.f14741c = i2 + 1;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToPosition(int i2) {
        if (i2 < 0 || i2 >= this.f14742d) {
            return false;
        }
        this.f14741c = i2;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToPrevious() {
        int i2 = this.f14741c;
        if (i2 <= 0) {
            return false;
        }
        this.f14741c = i2 - 1;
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
