package com.liulishuo.filedownloader.i0;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.SparseArray;
import com.liulishuo.filedownloader.i0.a;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.n0.d;
import com.liulishuo.filedownloader.n0.e;
import com.liulishuo.filedownloader.n0.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: SqliteDatabaseImpl.java */
/* loaded from: classes2.dex */
public class d implements com.liulishuo.filedownloader.i0.a {

    /* renamed from: b  reason: collision with root package name */
    public static final String f7883b = "filedownloader";

    /* renamed from: c  reason: collision with root package name */
    public static final String f7884c = "filedownloaderConnection";

    /* renamed from: a  reason: collision with root package name */
    private final SQLiteDatabase f7885a = new e(com.liulishuo.filedownloader.n0.d.a()).getWritableDatabase();

    /* compiled from: SqliteDatabaseImpl.java */
    /* loaded from: classes2.dex */
    public class a implements a.AbstractC0260a {
        private final SparseArray<FileDownloadModel> o0;
        private b p0;
        private final SparseArray<FileDownloadModel> q0;
        private final SparseArray<List<com.liulishuo.filedownloader.model.a>> r0;

        a(d dVar) {
            this(null, null);
        }

        @Override // com.liulishuo.filedownloader.i0.a.AbstractC0260a
        public void T() {
            b bVar = this.p0;
            if (bVar != null) {
                bVar.a();
            }
            int size = this.o0.size();
            if (size >= 0) {
                d.this.f7885a.beginTransaction();
                for (int i = 0; i < size; i++) {
                    try {
                        int keyAt = this.o0.keyAt(i);
                        FileDownloadModel fileDownloadModel = this.o0.get(keyAt);
                        d.this.f7885a.delete(d.f7883b, "_id = ?", new String[]{String.valueOf(keyAt)});
                        d.this.f7885a.insert(d.f7883b, null, fileDownloadModel.t());
                        if (fileDownloadModel.d() > 1) {
                            List<com.liulishuo.filedownloader.model.a> d2 = d.this.d(keyAt);
                            if (d2.size() > 0) {
                                d.this.f7885a.delete(d.f7884c, "id = ?", new String[]{String.valueOf(keyAt)});
                                for (com.liulishuo.filedownloader.model.a aVar : d2) {
                                    aVar.a(fileDownloadModel.h());
                                    d.this.f7885a.insert(d.f7884c, null, aVar.f());
                                }
                            }
                        }
                    } finally {
                        d.this.f7885a.endTransaction();
                    }
                }
                if (!(this.q0 == null || this.r0 == null)) {
                    int size2 = this.q0.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        int h = this.q0.valueAt(i2).h();
                        List<com.liulishuo.filedownloader.model.a> d3 = d.this.d(h);
                        if (d3 != null && d3.size() > 0) {
                            this.r0.put(h, d3);
                        }
                    }
                }
                d.this.f7885a.setTransactionSuccessful();
            }
        }

        @Override // com.liulishuo.filedownloader.i0.a.AbstractC0260a
        public void a(int i, FileDownloadModel fileDownloadModel) {
            this.o0.put(i, fileDownloadModel);
        }

        @Override // com.liulishuo.filedownloader.i0.a.AbstractC0260a
        public void a(FileDownloadModel fileDownloadModel) {
        }

        @Override // com.liulishuo.filedownloader.i0.a.AbstractC0260a
        public void b(FileDownloadModel fileDownloadModel) {
            SparseArray<FileDownloadModel> sparseArray = this.q0;
            if (sparseArray != null) {
                sparseArray.put(fileDownloadModel.h(), fileDownloadModel);
            }
        }

        @Override // java.lang.Iterable
        public Iterator<FileDownloadModel> iterator() {
            b bVar = new b();
            this.p0 = bVar;
            return bVar;
        }

        a(SparseArray<FileDownloadModel> sparseArray, SparseArray<List<com.liulishuo.filedownloader.model.a>> sparseArray2) {
            this.o0 = new SparseArray<>();
            this.q0 = sparseArray;
            this.r0 = sparseArray2;
        }
    }

    /* compiled from: SqliteDatabaseImpl.java */
    /* loaded from: classes2.dex */
    class b implements Iterator<FileDownloadModel> {
        private final Cursor o0;
        private final List<Integer> p0 = new ArrayList();
        private int q0;

        b() {
            this.o0 = d.this.f7885a.rawQuery("SELECT * FROM filedownloader", null);
        }

        void a() {
            this.o0.close();
            if (!this.p0.isEmpty()) {
                String join = TextUtils.join(", ", this.p0);
                if (e.f7971a) {
                    e.a(this, "delete %s", join);
                }
                d.this.f7885a.execSQL(h.a("DELETE FROM %s WHERE %s IN (%s);", d.f7883b, FileDownloadModel.C0, join));
                d.this.f7885a.execSQL(h.a("DELETE FROM %s WHERE %s IN (%s);", d.f7884c, "id", join));
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.o0.moveToNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.p0.add(Integer.valueOf(this.q0));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public FileDownloadModel next() {
            FileDownloadModel b2 = d.b(this.o0);
            this.q0 = b2.h();
            return b2;
        }
    }

    /* compiled from: SqliteDatabaseImpl.java */
    /* loaded from: classes2.dex */
    public static class c implements d.c {
        @Override // com.liulishuo.filedownloader.n0.d.c
        public com.liulishuo.filedownloader.i0.a a() {
            return new d();
        }
    }

    public static c b() {
        return new c();
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void a(int i) {
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void c(int i) {
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void c(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Byte) (byte) -2);
        contentValues.put(FileDownloadModel.I0, Long.valueOf(j));
        a(i, contentValues);
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void clear() {
        this.f7885a.delete(f7883b, null, null);
        this.f7885a.delete(f7884c, null, null);
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public List<com.liulishuo.filedownloader.model.a> d(int i) {
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            cursor = this.f7885a.rawQuery(h.a("SELECT * FROM %s WHERE %s = ?", f7884c, "id"), new String[]{Integer.toString(i)});
            while (cursor.moveToNext()) {
                com.liulishuo.filedownloader.model.a aVar = new com.liulishuo.filedownloader.model.a();
                aVar.a(i);
                aVar.b(cursor.getInt(cursor.getColumnIndex(com.liulishuo.filedownloader.model.a.g)));
                aVar.c(cursor.getLong(cursor.getColumnIndex(com.liulishuo.filedownloader.model.a.h)));
                aVar.a(cursor.getLong(cursor.getColumnIndex(com.liulishuo.filedownloader.model.a.i)));
                aVar.b(cursor.getLong(cursor.getColumnIndex(com.liulishuo.filedownloader.model.a.j)));
                arrayList.add(aVar);
            }
            return arrayList;
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public FileDownloadModel e(int i) {
        Throwable th;
        Cursor cursor = null;
        try {
            Cursor rawQuery = this.f7885a.rawQuery(h.a("SELECT * FROM %s WHERE %s = ?", f7883b, FileDownloadModel.C0), new String[]{Integer.toString(i)});
            try {
                if (rawQuery.moveToNext()) {
                    FileDownloadModel b2 = b(rawQuery);
                    if (rawQuery != null) {
                        rawQuery.close();
                    }
                    return b2;
                }
                if (rawQuery != null) {
                    rawQuery.close();
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                cursor = rawQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public boolean remove(int i) {
        return this.f7885a.delete(f7883b, "_id = ?", new String[]{String.valueOf(i)}) != 0;
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void b(int i) {
        SQLiteDatabase sQLiteDatabase = this.f7885a;
        sQLiteDatabase.execSQL("DELETE FROM filedownloaderConnection WHERE id = " + i);
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void a(com.liulishuo.filedownloader.model.a aVar) {
        this.f7885a.insert(f7884c, null, aVar.f());
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void b(FileDownloadModel fileDownloadModel) {
        if (fileDownloadModel == null) {
            e.e(this, "update but model == null!", new Object[0]);
        } else if (e(fileDownloadModel.h()) != null) {
            this.f7885a.update(f7883b, fileDownloadModel.t(), "_id = ? ", new String[]{String.valueOf(fileDownloadModel.h())});
        } else {
            a(fileDownloadModel);
        }
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void a(int i, int i2, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(com.liulishuo.filedownloader.model.a.i, Long.valueOf(j));
        this.f7885a.update(f7884c, contentValues, "id = ? AND connectionIndex = ?", new String[]{Integer.toString(i), Integer.toString(i2)});
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void a(int i, int i2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(FileDownloadModel.M0, Integer.valueOf(i2));
        this.f7885a.update(f7883b, contentValues, "_id = ? ", new String[]{Integer.toString(i)});
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void b(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Byte) (byte) 3);
        contentValues.put(FileDownloadModel.I0, Long.valueOf(j));
        a(i, contentValues);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static FileDownloadModel b(Cursor cursor) {
        FileDownloadModel fileDownloadModel = new FileDownloadModel();
        fileDownloadModel.b(cursor.getInt(cursor.getColumnIndex(FileDownloadModel.C0)));
        fileDownloadModel.d(cursor.getString(cursor.getColumnIndex("url")));
        String string = cursor.getString(cursor.getColumnIndex(FileDownloadModel.E0));
        boolean z = true;
        if (cursor.getShort(cursor.getColumnIndex(FileDownloadModel.F0)) != 1) {
            z = false;
        }
        fileDownloadModel.a(string, z);
        fileDownloadModel.a((byte) cursor.getShort(cursor.getColumnIndex("status")));
        fileDownloadModel.b(cursor.getLong(cursor.getColumnIndex(FileDownloadModel.I0)));
        fileDownloadModel.c(cursor.getLong(cursor.getColumnIndex(FileDownloadModel.J0)));
        fileDownloadModel.b(cursor.getString(cursor.getColumnIndex(FileDownloadModel.K0)));
        fileDownloadModel.a(cursor.getString(cursor.getColumnIndex(FileDownloadModel.L0)));
        fileDownloadModel.c(cursor.getString(cursor.getColumnIndex(FileDownloadModel.G0)));
        fileDownloadModel.a(cursor.getInt(cursor.getColumnIndex(FileDownloadModel.M0)));
        return fileDownloadModel;
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void a(FileDownloadModel fileDownloadModel) {
        this.f7885a.insert(f7883b, null, fileDownloadModel.t());
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void a(int i, String str, long j, long j2, int i2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(FileDownloadModel.I0, Long.valueOf(j));
        contentValues.put(FileDownloadModel.J0, Long.valueOf(j2));
        contentValues.put(FileDownloadModel.L0, str);
        contentValues.put(FileDownloadModel.M0, Integer.valueOf(i2));
        a(i, contentValues);
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void a(int i, long j, String str, String str2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Byte) (byte) 2);
        contentValues.put(FileDownloadModel.J0, Long.valueOf(j));
        contentValues.put(FileDownloadModel.L0, str);
        contentValues.put(FileDownloadModel.G0, str2);
        a(i, contentValues);
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void a(int i, Throwable th, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(FileDownloadModel.K0, th.toString());
        contentValues.put("status", (Byte) (byte) -1);
        contentValues.put(FileDownloadModel.I0, Long.valueOf(j));
        a(i, contentValues);
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void a(int i, Throwable th) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(FileDownloadModel.K0, th.toString());
        contentValues.put("status", (Byte) (byte) 5);
        a(i, contentValues);
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void a(int i, long j) {
        remove(i);
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public a.AbstractC0260a a() {
        return new a(this);
    }

    public a.AbstractC0260a a(SparseArray<FileDownloadModel> sparseArray, SparseArray<List<com.liulishuo.filedownloader.model.a>> sparseArray2) {
        return new a(sparseArray, sparseArray2);
    }

    private void a(int i, ContentValues contentValues) {
        this.f7885a.update(f7883b, contentValues, "_id = ? ", new String[]{String.valueOf(i)});
    }
}
