package p468j.p469a.p470a.p472i;

import android.content.ContentResolver;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.CursorWindow;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;

/* renamed from: j.a.a.i.b */
/* loaded from: classes2.dex */
public final class C7993b implements Cursor {

    /* renamed from: a */
    private final CursorWindow f31233a;

    /* renamed from: b */
    private int f31234b;

    /* renamed from: c */
    private final int f31235c;

    public C7993b(CursorWindow cursorWindow) {
        this.f31233a = cursorWindow;
        this.f31235c = cursorWindow.getNumRows();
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
        return this.f31233a.getBlob(this.f31234b, i);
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
        return this.f31233a.getNumRows();
    }

    @Override // android.database.Cursor
    public double getDouble(int i) {
        return this.f31233a.getDouble(this.f31234b, i);
    }

    @Override // android.database.Cursor
    public Bundle getExtras() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public float getFloat(int i) {
        return this.f31233a.getFloat(this.f31234b, i);
    }

    @Override // android.database.Cursor
    public int getInt(int i) {
        return this.f31233a.getInt(this.f31234b, i);
    }

    @Override // android.database.Cursor
    public long getLong(int i) {
        return this.f31233a.getLong(this.f31234b, i);
    }

    @Override // android.database.Cursor
    public Uri getNotificationUri() {
        return null;
    }

    @Override // android.database.Cursor
    public int getPosition() {
        return this.f31234b;
    }

    @Override // android.database.Cursor
    public short getShort(int i) {
        return this.f31233a.getShort(this.f31234b, i);
    }

    @Override // android.database.Cursor
    public String getString(int i) {
        return this.f31233a.getString(this.f31234b, i);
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
        return this.f31234b == 0;
    }

    @Override // android.database.Cursor
    public boolean isLast() {
        return this.f31234b == this.f31235c - 1;
    }

    @Override // android.database.Cursor
    public boolean isNull(int i) {
        return this.f31233a.isNull(this.f31234b, i);
    }

    @Override // android.database.Cursor
    public boolean move(int i) {
        return moveToPosition(this.f31234b + i);
    }

    @Override // android.database.Cursor
    public boolean moveToFirst() {
        this.f31234b = 0;
        return this.f31235c > 0;
    }

    @Override // android.database.Cursor
    public boolean moveToLast() {
        int i = this.f31235c;
        if (i > 0) {
            this.f31234b = i - 1;
            return true;
        }
        return false;
    }

    @Override // android.database.Cursor
    public boolean moveToNext() {
        int i = this.f31234b;
        if (i < this.f31235c - 1) {
            this.f31234b = i + 1;
            return true;
        }
        return false;
    }

    @Override // android.database.Cursor
    public boolean moveToPosition(int i) {
        if (i < 0 || i >= this.f31235c) {
            return false;
        }
        this.f31234b = i;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToPrevious() {
        int i = this.f31234b;
        if (i > 0) {
            this.f31234b = i - 1;
            return true;
        }
        return false;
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
