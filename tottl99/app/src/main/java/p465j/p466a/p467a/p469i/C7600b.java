package p465j.p466a.p467a.p469i;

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
public final class C7600b implements Cursor {

    /* renamed from: a */
    private final CursorWindow f27512a;

    /* renamed from: b */
    private int f27513b;

    /* renamed from: c */
    private final int f27514c;

    public C7600b(CursorWindow cursorWindow) {
        this.f27512a = cursorWindow;
        this.f27514c = cursorWindow.getNumRows();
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
        return this.f27512a.getBlob(this.f27513b, i);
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
        return this.f27512a.getNumRows();
    }

    @Override // android.database.Cursor
    public double getDouble(int i) {
        return this.f27512a.getDouble(this.f27513b, i);
    }

    @Override // android.database.Cursor
    public Bundle getExtras() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public float getFloat(int i) {
        return this.f27512a.getFloat(this.f27513b, i);
    }

    @Override // android.database.Cursor
    public int getInt(int i) {
        return this.f27512a.getInt(this.f27513b, i);
    }

    @Override // android.database.Cursor
    public long getLong(int i) {
        return this.f27512a.getLong(this.f27513b, i);
    }

    @Override // android.database.Cursor
    public Uri getNotificationUri() {
        return null;
    }

    @Override // android.database.Cursor
    public int getPosition() {
        return this.f27513b;
    }

    @Override // android.database.Cursor
    public short getShort(int i) {
        return this.f27512a.getShort(this.f27513b, i);
    }

    @Override // android.database.Cursor
    public String getString(int i) {
        return this.f27512a.getString(this.f27513b, i);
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
        return this.f27513b == 0;
    }

    @Override // android.database.Cursor
    public boolean isLast() {
        return this.f27513b == this.f27514c - 1;
    }

    @Override // android.database.Cursor
    public boolean isNull(int i) {
        return this.f27512a.isNull(this.f27513b, i);
    }

    @Override // android.database.Cursor
    public boolean move(int i) {
        return moveToPosition(this.f27513b + i);
    }

    @Override // android.database.Cursor
    public boolean moveToFirst() {
        this.f27513b = 0;
        return this.f27514c > 0;
    }

    @Override // android.database.Cursor
    public boolean moveToLast() {
        int i = this.f27514c;
        if (i > 0) {
            this.f27513b = i - 1;
            return true;
        }
        return false;
    }

    @Override // android.database.Cursor
    public boolean moveToNext() {
        int i = this.f27513b;
        if (i < this.f27514c - 1) {
            this.f27513b = i + 1;
            return true;
        }
        return false;
    }

    @Override // android.database.Cursor
    public boolean moveToPosition(int i) {
        if (i < 0 || i >= this.f27514c) {
            return false;
        }
        this.f27513b = i;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToPrevious() {
        int i = this.f27513b;
        if (i > 0) {
            this.f27513b = i - 1;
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
