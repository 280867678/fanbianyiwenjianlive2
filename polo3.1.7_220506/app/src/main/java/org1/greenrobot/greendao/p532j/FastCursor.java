package org1.greenrobot.greendao.p532j;

import android.content.ContentResolver;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.CursorWindow;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;

/* renamed from: h.a.b.j.b */
/* loaded from: classes2.dex */
public final class FastCursor implements Cursor {

    /* renamed from: b */
    public final CursorWindow f21038b;

    /* renamed from: c */
    public int f21039c;

    /* renamed from: d */
    public final int f21040d;

    public FastCursor(CursorWindow cursorWindow) {
        this.f21038b = cursorWindow;
        this.f21040d = cursorWindow.getNumRows();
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
        return this.f21038b.getBlob(this.f21039c, i);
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
    public String getColumnName(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public String[] getColumnNames() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public int getCount() {
        return this.f21038b.getNumRows();
    }

    @Override // android.database.Cursor
    public double getDouble(int i) {
        return this.f21038b.getDouble(this.f21039c, i);
    }

    @Override // android.database.Cursor
    public Bundle getExtras() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public float getFloat(int i) {
        return this.f21038b.getFloat(this.f21039c, i);
    }

    @Override // android.database.Cursor
    public int getInt(int i) {
        return this.f21038b.getInt(this.f21039c, i);
    }

    @Override // android.database.Cursor
    public long getLong(int i) {
        return this.f21038b.getLong(this.f21039c, i);
    }

    @Override // android.database.Cursor
    public Uri getNotificationUri() {
        return null;
    }

    @Override // android.database.Cursor
    public int getPosition() {
        return this.f21039c;
    }

    @Override // android.database.Cursor
    public short getShort(int i) {
        return this.f21038b.getShort(this.f21039c, i);
    }

    @Override // android.database.Cursor
    public String getString(int i) {
        return this.f21038b.getString(this.f21039c, i);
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
        return this.f21039c == 0;
    }

    @Override // android.database.Cursor
    public boolean isLast() {
        return this.f21039c == this.f21040d - 1;
    }

    @Override // android.database.Cursor
    public boolean isNull(int i) {
        return this.f21038b.isNull(this.f21039c, i);
    }

    @Override // android.database.Cursor
    public boolean move(int i) {
        return moveToPosition(this.f21039c + i);
    }

    @Override // android.database.Cursor
    public boolean moveToFirst() {
        this.f21039c = 0;
        return this.f21040d > 0;
    }

    @Override // android.database.Cursor
    public boolean moveToLast() {
        int i = this.f21040d;
        if (i <= 0) {
            return false;
        }
        this.f21039c = i - 1;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToNext() {
        int i = this.f21039c;
        if (i >= this.f21040d - 1) {
            return false;
        }
        this.f21039c = i + 1;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToPosition(int i) {
        if (i < 0 || i >= this.f21040d) {
            return false;
        }
        this.f21039c = i;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToPrevious() {
        int i = this.f21039c;
        if (i <= 0) {
            return false;
        }
        this.f21039c = i - 1;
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
