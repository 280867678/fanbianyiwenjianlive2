package com.kwai.filedownloader.a;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.core.app.NotificationCompat;
import com.kwai.filedownloader.a.a;
import com.kwai.filedownloader.e.f;
import com.umeng.analytics.pro.aq;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: classes6.dex */
public final class d implements com.kwai.filedownloader.a.a {

    /* renamed from: b  reason: collision with root package name */
    private static boolean f3831b;

    /* renamed from: a  reason: collision with root package name */
    private SQLiteDatabase f3832a;

    /* loaded from: classes6.dex */
    public class a implements a.AbstractC0327a {

        /* renamed from: b  reason: collision with root package name */
        private final SparseArray<com.kwai.filedownloader.c.c> f3834b;
        private b c;
        private final SparseArray<com.kwai.filedownloader.c.c> d;
        private final SparseArray<List<com.kwai.filedownloader.c.a>> e;

        a(d dVar) {
            this(null, null);
        }

        a(SparseArray<com.kwai.filedownloader.c.c> sparseArray, SparseArray<List<com.kwai.filedownloader.c.a>> sparseArray2) {
            this.f3834b = new SparseArray<>();
            this.d = sparseArray;
            this.e = sparseArray2;
        }

        @Override // com.kwai.filedownloader.a.a.AbstractC0327a
        public final void a() {
            b bVar = this.c;
            if (bVar != null) {
                bVar.a();
            }
            if (d.this.f3832a == null) {
                return;
            }
            int size = this.f3834b.size();
            try {
                if (size < 0) {
                    return;
                }
                try {
                    d.this.f3832a.beginTransaction();
                    for (int i = 0; i < size; i++) {
                        int keyAt = this.f3834b.keyAt(i);
                        com.kwai.filedownloader.c.c cVar = this.f3834b.get(keyAt);
                        d.this.f3832a.delete("ksad_file_download", "_id = ?", new String[]{String.valueOf(keyAt)});
                        d.this.f3832a.insert("ksad_file_download", null, cVar.o());
                        if (cVar.m() > 1) {
                            List<com.kwai.filedownloader.c.a> c = d.this.c(keyAt);
                            if (c.size() > 0) {
                                d.this.f3832a.delete("ksad_file_download_connection", "id = ?", new String[]{String.valueOf(keyAt)});
                                for (com.kwai.filedownloader.c.a aVar : c) {
                                    aVar.a(cVar.a());
                                    d.this.f3832a.insert("ksad_file_download_connection", null, aVar.f());
                                }
                            }
                        }
                    }
                    SparseArray<com.kwai.filedownloader.c.c> sparseArray = this.d;
                    if (sparseArray != null && this.e != null) {
                        synchronized (sparseArray) {
                            int size2 = this.d.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                int a2 = this.d.valueAt(i2).a();
                                List<com.kwai.filedownloader.c.a> c2 = d.this.c(a2);
                                if (c2 != null && c2.size() > 0) {
                                    synchronized (this.e) {
                                        this.e.put(a2, c2);
                                    }
                                }
                            }
                        }
                    }
                    d.this.f3832a.setTransactionSuccessful();
                    if (d.this.f3832a == null) {
                        return;
                    }
                    try {
                        d.this.f3832a.endTransaction();
                    } catch (Exception e) {
                        d.b(e);
                    }
                } catch (SQLiteException e2) {
                    d.this.a(e2);
                    if (d.this.f3832a == null) {
                        return;
                    }
                    try {
                        d.this.f3832a.endTransaction();
                    } catch (Exception e3) {
                        d.b(e3);
                    }
                } catch (Exception e4) {
                    d.b(e4);
                    if (d.this.f3832a == null) {
                        return;
                    }
                    try {
                        d.this.f3832a.endTransaction();
                    } catch (Exception e5) {
                        d.b(e5);
                    }
                }
            } catch (Throwable th) {
                if (d.this.f3832a != null) {
                    try {
                        d.this.f3832a.endTransaction();
                    } catch (Exception e6) {
                        d.b(e6);
                    }
                }
                throw th;
            }
        }

        @Override // com.kwai.filedownloader.a.a.AbstractC0327a
        public final void a(int i, com.kwai.filedownloader.c.c cVar) {
            this.f3834b.put(i, cVar);
        }

        @Override // com.kwai.filedownloader.a.a.AbstractC0327a
        public final void a(com.kwai.filedownloader.c.c cVar) {
            SparseArray<com.kwai.filedownloader.c.c> sparseArray = this.d;
            if (sparseArray != null) {
                synchronized (sparseArray) {
                    this.d.put(cVar.a(), cVar);
                }
            }
        }

        @Override // java.lang.Iterable
        public final Iterator<com.kwai.filedownloader.c.c> iterator() {
            b bVar = new b();
            this.c = bVar;
            return bVar;
        }
    }

    /* loaded from: classes6.dex */
    class b implements Iterator<com.kwai.filedownloader.c.c> {

        /* renamed from: b  reason: collision with root package name */
        private Cursor f3836b;
        private final List<Integer> c = new ArrayList();
        private int d;

        b() {
            if (d.this.f3832a != null) {
                try {
                    this.f3836b = d.this.f3832a.rawQuery("SELECT * FROM ksad_file_download", null);
                } catch (SQLiteException e) {
                    d.this.a(e);
                } catch (Exception e2) {
                    d.b(e2);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // java.util.Iterator
        /* renamed from: b */
        public com.kwai.filedownloader.c.c next() {
            com.kwai.filedownloader.c.c b2 = d.b(this.f3836b);
            this.d = b2.a();
            return b2;
        }

        final void a() {
            Cursor cursor;
            if (d.this.f3832a == null || (cursor = this.f3836b) == null) {
                return;
            }
            cursor.close();
            if (this.c.isEmpty()) {
                return;
            }
            String join = TextUtils.join(", ", this.c);
            if (com.kwai.filedownloader.e.d.f3885a) {
                com.kwai.filedownloader.e.d.c(this, "delete %s", join);
            }
            try {
                d.this.f3832a.execSQL(f.a("DELETE FROM %s WHERE %s IN (%s);", "ksad_file_download", aq.d, join));
                d.this.f3832a.execSQL(f.a("DELETE FROM %s WHERE %s IN (%s);", "ksad_file_download_connection", "id", join));
            } catch (SQLiteException e) {
                d.this.a(e);
            } catch (Exception e2) {
                d.b(e2);
            }
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            Cursor cursor = this.f3836b;
            if (cursor != null) {
                return cursor.moveToNext();
            }
            return false;
        }

        @Override // java.util.Iterator
        public final void remove() {
            this.c.add(Integer.valueOf(this.d));
        }
    }

    public d() {
        try {
            this.f3832a = new e(com.kwai.filedownloader.e.c.a()).getWritableDatabase();
        } catch (SQLiteException e) {
            a(e);
        }
    }

    private void a(int i, ContentValues contentValues) {
        SQLiteDatabase sQLiteDatabase = this.f3832a;
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.update("ksad_file_download", contentValues, "_id = ? ", new String[]{String.valueOf(i)});
            } catch (SQLiteException e) {
                a(i, e);
            } catch (Exception e2) {
                b(e2);
            }
        }
    }

    private void a(int i, SQLiteException sQLiteException) {
        if (!(sQLiteException instanceof SQLiteFullException)) {
            b(sQLiteException);
            return;
        }
        if (i != -1) {
            e(i);
            d(i);
        }
        c(sQLiteException);
        f3831b = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(SQLiteException sQLiteException) {
        a(-1, sQLiteException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.kwai.filedownloader.c.c b(Cursor cursor) {
        com.kwai.filedownloader.c.c cVar = new com.kwai.filedownloader.c.c();
        if (cursor == null) {
            return cVar;
        }
        cVar.a(cursor.getInt(cursor.getColumnIndex(aq.d)));
        cVar.a(cursor.getString(cursor.getColumnIndex(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL)));
        String string = cursor.getString(cursor.getColumnIndex("path"));
        boolean z = true;
        if (cursor.getShort(cursor.getColumnIndex("pathAsDirectory")) != 1) {
            z = false;
        }
        cVar.a(string, z);
        cVar.a((byte) cursor.getShort(cursor.getColumnIndex(NotificationCompat.CATEGORY_STATUS)));
        cVar.a(cursor.getLong(cursor.getColumnIndex("sofar")));
        cVar.c(cursor.getLong(cursor.getColumnIndex("total")));
        cVar.c(cursor.getString(cursor.getColumnIndex("errMsg")));
        cVar.b(cursor.getString(cursor.getColumnIndex("etag")));
        cVar.d(cursor.getString(cursor.getColumnIndex("filename")));
        cVar.b(cursor.getInt(cursor.getColumnIndex("connectionCount")));
        return cVar;
    }

    private void b(com.kwai.filedownloader.c.c cVar) {
        SQLiteDatabase sQLiteDatabase = this.f3832a;
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.insert("ksad_file_download", null, cVar.o());
            } catch (SQLiteException e) {
                cVar.c(e.toString());
                cVar.a((byte) -1);
                a(cVar.a(), e);
            } catch (Exception e2) {
                b(e2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Throwable th) {
        c(th);
    }

    private static void c(Throwable th) {
        if (th != null) {
            th.printStackTrace();
        }
    }

    public final a.AbstractC0327a a(SparseArray<com.kwai.filedownloader.c.c> sparseArray, SparseArray<List<com.kwai.filedownloader.c.a>> sparseArray2) {
        return new a(sparseArray, sparseArray2);
    }

    @Override // com.kwai.filedownloader.a.a
    public final void a() {
        SQLiteDatabase sQLiteDatabase = this.f3832a;
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.delete("ksad_file_download", null, null);
            } catch (SQLiteException e) {
                a(e);
            }
            try {
                this.f3832a.delete("ksad_file_download_connection", null, null);
            } catch (SQLiteException e2) {
                a(e2);
            }
        }
    }

    @Override // com.kwai.filedownloader.a.a
    public final void a(int i) {
    }

    @Override // com.kwai.filedownloader.a.a
    public final void a(int i, int i2) {
        if (this.f3832a == null) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("connectionCount", Integer.valueOf(i2));
        try {
            this.f3832a.update("ksad_file_download", contentValues, "_id = ? ", new String[]{Integer.toString(i)});
        } catch (SQLiteException e) {
            a(i, e);
        } catch (Exception e2) {
            b(e2);
        }
    }

    @Override // com.kwai.filedownloader.a.a
    public final void a(int i, int i2, long j) {
        if (this.f3832a == null) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("currentOffset", Long.valueOf(j));
        try {
            this.f3832a.update("ksad_file_download_connection", contentValues, "id = ? AND connectionIndex = ?", new String[]{Integer.toString(i), Integer.toString(i2)});
        } catch (SQLiteException e) {
            a(i, e);
        } catch (Exception e2) {
            b(e2);
        }
    }

    @Override // com.kwai.filedownloader.a.a
    public final void a(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(NotificationCompat.CATEGORY_STATUS, (Byte) (byte) 3);
        contentValues.put("sofar", Long.valueOf(j));
        a(i, contentValues);
    }

    @Override // com.kwai.filedownloader.a.a
    public final void a(int i, long j, String str, String str2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(NotificationCompat.CATEGORY_STATUS, (Byte) (byte) 2);
        contentValues.put("total", Long.valueOf(j));
        contentValues.put("etag", str);
        contentValues.put("filename", str2);
        a(i, contentValues);
    }

    @Override // com.kwai.filedownloader.a.a
    public final void a(int i, String str, long j, long j2, int i2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("sofar", Long.valueOf(j));
        contentValues.put("total", Long.valueOf(j2));
        contentValues.put("etag", str);
        contentValues.put("connectionCount", Integer.valueOf(i2));
        a(i, contentValues);
    }

    @Override // com.kwai.filedownloader.a.a
    public final void a(int i, Throwable th) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("errMsg", th.toString());
        contentValues.put(NotificationCompat.CATEGORY_STATUS, (Byte) (byte) 5);
        a(i, contentValues);
    }

    @Override // com.kwai.filedownloader.a.a
    public final void a(int i, Throwable th, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("errMsg", th.toString());
        contentValues.put(NotificationCompat.CATEGORY_STATUS, (Byte) (byte) -1);
        contentValues.put("sofar", Long.valueOf(j));
        a(i, contentValues);
    }

    @Override // com.kwai.filedownloader.a.a
    public final void a(com.kwai.filedownloader.c.a aVar) {
        SQLiteDatabase sQLiteDatabase;
        if (aVar == null || (sQLiteDatabase = this.f3832a) == null) {
            return;
        }
        try {
            sQLiteDatabase.insert("ksad_file_download_connection", null, aVar.f());
        } catch (SQLiteException e) {
            a(aVar.a(), e);
        } catch (Exception e2) {
            b(e2);
        }
    }

    @Override // com.kwai.filedownloader.a.a
    public final void a(com.kwai.filedownloader.c.c cVar) {
        if (this.f3832a == null) {
            return;
        }
        if (cVar == null) {
            com.kwai.filedownloader.e.d.d(this, "update but model == null!", new Object[0]);
        } else if (b(cVar.a()) == null) {
            b(cVar);
        } else {
            try {
                this.f3832a.update("ksad_file_download", cVar.o(), "_id = ? ", new String[]{String.valueOf(cVar.a())});
            } catch (SQLiteException e) {
                cVar.c(e.toString());
                cVar.a((byte) -1);
                a(cVar.a(), e);
            } catch (Exception e2) {
                b(e2);
            }
        }
    }

    @Override // com.kwai.filedownloader.a.a
    public final a.AbstractC0327a b() {
        return new a(this);
    }

    @Override // com.kwai.filedownloader.a.a
    public final com.kwai.filedownloader.c.c b(int i) {
        Cursor cursor;
        SQLiteDatabase sQLiteDatabase = this.f3832a;
        SQLiteDatabase sQLiteDatabase2 = null;
        try {
            if (sQLiteDatabase == null) {
                return null;
            }
            try {
                cursor = sQLiteDatabase.rawQuery(f.a("SELECT * FROM %s WHERE %s = ?", "ksad_file_download", aq.d), new String[]{Integer.toString(i)});
                try {
                    if (cursor.moveToNext()) {
                        com.kwai.filedownloader.c.c b2 = b(cursor);
                        com.kwad.sdk.crash.utils.b.a(cursor);
                        return b2;
                    }
                } catch (SQLiteException e) {
                    e = e;
                    a(i, e);
                    com.kwad.sdk.crash.utils.b.a(cursor);
                    return null;
                } catch (Exception e2) {
                    e = e2;
                    b(e);
                    com.kwad.sdk.crash.utils.b.a(cursor);
                    return null;
                }
            } catch (SQLiteException e3) {
                e = e3;
                cursor = null;
            } catch (Exception e4) {
                e = e4;
                cursor = null;
            } catch (Throwable th) {
                th = th;
                com.kwad.sdk.crash.utils.b.a(sQLiteDatabase2);
                throw th;
            }
            com.kwad.sdk.crash.utils.b.a(cursor);
            return null;
        } catch (Throwable th2) {
            th = th2;
            sQLiteDatabase2 = sQLiteDatabase;
        }
    }

    @Override // com.kwai.filedownloader.a.a
    public final void b(int i, long j) {
        e(i);
    }

    @Override // com.kwai.filedownloader.a.a
    public final List<com.kwai.filedownloader.c.a> c(int i) {
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase sQLiteDatabase = this.f3832a;
        if (sQLiteDatabase == null) {
            return arrayList;
        }
        Cursor cursor = null;
        try {
            try {
                try {
                    cursor = sQLiteDatabase.rawQuery(f.a("SELECT * FROM %s WHERE %s = ?", "ksad_file_download_connection", "id"), new String[]{Integer.toString(i)});
                    while (cursor.moveToNext()) {
                        com.kwai.filedownloader.c.a aVar = new com.kwai.filedownloader.c.a();
                        aVar.a(i);
                        aVar.b(cursor.getInt(cursor.getColumnIndex("connectionIndex")));
                        aVar.a(cursor.getLong(cursor.getColumnIndex("startOffset")));
                        aVar.b(cursor.getLong(cursor.getColumnIndex("currentOffset")));
                        aVar.c(cursor.getLong(cursor.getColumnIndex("endOffset")));
                        arrayList.add(aVar);
                    }
                } catch (SQLiteException e) {
                    a(i, e);
                }
            } catch (Exception e2) {
                b(e2);
            }
            return arrayList;
        } finally {
            com.kwad.sdk.crash.utils.b.a(cursor);
        }
    }

    @Override // com.kwai.filedownloader.a.a
    public final void c(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(NotificationCompat.CATEGORY_STATUS, (Byte) (byte) -2);
        contentValues.put("sofar", Long.valueOf(j));
        a(i, contentValues);
    }

    @Override // com.kwai.filedownloader.a.a
    public final void d(int i) {
        SQLiteDatabase sQLiteDatabase = this.f3832a;
        if (sQLiteDatabase == null) {
            return;
        }
        try {
            sQLiteDatabase.execSQL("DELETE FROM ksad_file_download_connection WHERE id = " + i);
        } catch (SQLiteException e) {
            b(e);
        } catch (Exception e2) {
            b(e2);
        }
    }

    @Override // com.kwai.filedownloader.a.a
    public final boolean e(int i) {
        SQLiteDatabase sQLiteDatabase = this.f3832a;
        if (sQLiteDatabase == null) {
            return false;
        }
        try {
            return sQLiteDatabase.delete("ksad_file_download", "_id = ?", new String[]{String.valueOf(i)}) != 0;
        } catch (SQLiteException | Exception e) {
            b(e);
            return false;
        }
    }

    @Override // com.kwai.filedownloader.a.a
    public final void f(int i) {
    }
}
