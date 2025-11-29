package com.liulishuo.filedownloader.p269b;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.SparseArray;
import com.liulishuo.filedownloader.model.ConnectionModel;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.p269b.FileDownloadDatabase;
import com.liulishuo.filedownloader.p274g.FileDownloadHelper;
import com.liulishuo.filedownloader.p274g.FileDownloadLog;
import com.liulishuo.filedownloader.p274g.FileDownloadUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.liulishuo.filedownloader.b.d */
/* loaded from: classes2.dex */
public class SqliteDatabaseImpl implements FileDownloadDatabase {

    /* renamed from: a */
    public static final String f27183a = "filedownloader";

    /* renamed from: b */
    public static final String f27184b = "filedownloaderConnection";

    /* renamed from: c */
    private final SQLiteDatabase f27185c = new SqliteDatabaseOpenHelper(FileDownloadHelper.m13752a()).getWritableDatabase();

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: a */
    public void mo14102a(int i) {
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: f */
    public void mo14078f(int i) {
    }

    /* renamed from: c */
    public static C4786c m14083c() {
        return new C4786c();
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: b */
    public FileDownloadModel mo14087b(int i) {
        Throwable th;
        Cursor cursor = null;
        try {
            Cursor rawQuery = this.f27185c.rawQuery(FileDownloadUtils.m13706a("SELECT * FROM %s WHERE %s = ?", f27183a, FileDownloadModel.f27541c), new String[]{Integer.toString(i)});
            try {
                if (rawQuery.moveToNext()) {
                    FileDownloadModel b = m14085b(rawQuery);
                    if (rawQuery != null) {
                        rawQuery.close();
                    }
                    return b;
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

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: c */
    public List<ConnectionModel> mo14082c(int i) {
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            cursor = this.f27185c.rawQuery(FileDownloadUtils.m13706a("SELECT * FROM %s WHERE %s = ?", f27184b, "id"), new String[]{Integer.toString(i)});
            while (cursor.moveToNext()) {
                ConnectionModel aVar = new ConnectionModel();
                aVar.m13546a(i);
                aVar.m13542b(cursor.getInt(cursor.getColumnIndex(ConnectionModel.f27569b)));
                aVar.m13545a(cursor.getLong(cursor.getColumnIndex(ConnectionModel.f27570c)));
                aVar.m13541b(cursor.getLong(cursor.getColumnIndex(ConnectionModel.f27571d)));
                aVar.m13539c(cursor.getLong(cursor.getColumnIndex(ConnectionModel.f27572e)));
                arrayList.add(aVar);
            }
            return arrayList;
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: d */
    public void mo14080d(int i) {
        SQLiteDatabase sQLiteDatabase = this.f27185c;
        sQLiteDatabase.execSQL("DELETE FROM filedownloaderConnection WHERE id = " + i);
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: a */
    public void mo14089a(ConnectionModel aVar) {
        this.f27185c.insert(f27184b, null, aVar.m13536f());
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: a */
    public void mo14100a(int i, int i2, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(ConnectionModel.f27571d, Long.valueOf(j));
        this.f27185c.update(f27184b, contentValues, "id = ? AND connectionIndex = ?", new String[]{Integer.toString(i), Integer.toString(i2)});
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: a */
    public void mo14101a(int i, int i2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(FileDownloadModel.f27551m, Integer.valueOf(i2));
        this.f27185c.update(f27183a, contentValues, "_id = ? ", new String[]{Integer.toString(i)});
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: a */
    public void mo14090a(FileDownloadModel fileDownloadModel) {
        this.f27185c.insert(f27183a, null, fileDownloadModel.m13563p());
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: b */
    public void mo14084b(FileDownloadModel fileDownloadModel) {
        if (fileDownloadModel == null) {
            FileDownloadLog.m13736d(this, "update but model == null!", new Object[0]);
        } else if (mo14087b(fileDownloadModel.m13589a()) != null) {
            this.f27185c.update(f27183a, fileDownloadModel.m13563p(), "_id = ? ", new String[]{String.valueOf(fileDownloadModel.m13589a())});
        } else {
            mo14090a(fileDownloadModel);
        }
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: e */
    public boolean mo14079e(int i) {
        return this.f27185c.delete(f27183a, "_id = ?", new String[]{String.valueOf(i)}) != 0;
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: a */
    public void mo14103a() {
        this.f27185c.delete(f27183a, null, null);
        this.f27185c.delete(f27184b, null, null);
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: a */
    public void mo14096a(int i, String str, long j, long j2, int i2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(FileDownloadModel.f27547i, Long.valueOf(j));
        contentValues.put(FileDownloadModel.f27548j, Long.valueOf(j2));
        contentValues.put(FileDownloadModel.f27550l, str);
        contentValues.put(FileDownloadModel.f27551m, Integer.valueOf(i2));
        m14097a(i, contentValues);
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: a */
    public void mo14098a(int i, long j, String str, String str2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Byte) (byte) 2);
        contentValues.put(FileDownloadModel.f27548j, Long.valueOf(j));
        contentValues.put(FileDownloadModel.f27550l, str);
        contentValues.put(FileDownloadModel.f27545g, str2);
        m14097a(i, contentValues);
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: a */
    public void mo14099a(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Byte) (byte) 3);
        contentValues.put(FileDownloadModel.f27547i, Long.valueOf(j));
        m14097a(i, contentValues);
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: a */
    public void mo14094a(int i, Throwable th, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(FileDownloadModel.f27549k, th.toString());
        contentValues.put("status", (Byte) (byte) -1);
        contentValues.put(FileDownloadModel.f27547i, Long.valueOf(j));
        m14097a(i, contentValues);
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: a */
    public void mo14095a(int i, Throwable th) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(FileDownloadModel.f27549k, th.toString());
        contentValues.put("status", (Byte) (byte) 5);
        m14097a(i, contentValues);
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: b */
    public void mo14086b(int i, long j) {
        mo14079e(i);
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: c */
    public void mo14081c(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Byte) (byte) -2);
        contentValues.put(FileDownloadModel.f27547i, Long.valueOf(j));
        m14097a(i, contentValues);
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: b */
    public FileDownloadDatabase.AbstractC4778a mo14088b() {
        return new C4784a(this);
    }

    /* renamed from: a */
    public FileDownloadDatabase.AbstractC4778a m14092a(SparseArray<FileDownloadModel> sparseArray, SparseArray<List<ConnectionModel>> sparseArray2) {
        return new C4784a(sparseArray, sparseArray2);
    }

    /* renamed from: a */
    private void m14097a(int i, ContentValues contentValues) {
        this.f27185c.update(f27183a, contentValues, "_id = ? ", new String[]{String.valueOf(i)});
    }

    /* compiled from: SqliteDatabaseImpl.java */
    /* renamed from: com.liulishuo.filedownloader.b.d$a */
    /* loaded from: classes2.dex */
    public class C4784a implements FileDownloadDatabase.AbstractC4778a {

        /* renamed from: b */
        private final SparseArray<FileDownloadModel> f27187b;

        /* renamed from: c */
        private C4785b f27188c;

        /* renamed from: d */
        private final SparseArray<FileDownloadModel> f27189d;

        /* renamed from: e */
        private final SparseArray<List<ConnectionModel>> f27190e;

        @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase.AbstractC4778a
        /* renamed from: a */
        public void mo14075a(FileDownloadModel fileDownloadModel) {
        }

        C4784a(SqliteDatabaseImpl dVar) {
            this(null, null);
        }

        C4784a(SparseArray<FileDownloadModel> sparseArray, SparseArray<List<ConnectionModel>> sparseArray2) {
            this.f27187b = new SparseArray<>();
            this.f27189d = sparseArray;
            this.f27190e = sparseArray2;
        }

        @Override // java.lang.Iterable
        public Iterator<FileDownloadModel> iterator() {
            C4785b bVar = new C4785b();
            this.f27188c = bVar;
            return bVar;
        }

        @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase.AbstractC4778a
        /* renamed from: a */
        public void mo14077a() {
            C4785b bVar = this.f27188c;
            if (bVar != null) {
                bVar.m14072b();
            }
            int size = this.f27187b.size();
            if (size >= 0) {
                SqliteDatabaseImpl.this.f27185c.beginTransaction();
                for (int i = 0; i < size; i++) {
                    try {
                        int keyAt = this.f27187b.keyAt(i);
                        FileDownloadModel fileDownloadModel = this.f27187b.get(keyAt);
                        SqliteDatabaseImpl.this.f27185c.delete(SqliteDatabaseImpl.f27183a, "_id = ?", new String[]{String.valueOf(keyAt)});
                        SqliteDatabaseImpl.this.f27185c.insert(SqliteDatabaseImpl.f27183a, null, fileDownloadModel.m13563p());
                        if (fileDownloadModel.m13565n() > 1) {
                            List<ConnectionModel> c = SqliteDatabaseImpl.this.mo14082c(keyAt);
                            if (c.size() > 0) {
                                SqliteDatabaseImpl.this.f27185c.delete(SqliteDatabaseImpl.f27184b, "id = ?", new String[]{String.valueOf(keyAt)});
                                for (ConnectionModel aVar : c) {
                                    aVar.m13546a(fileDownloadModel.m13589a());
                                    SqliteDatabaseImpl.this.f27185c.insert(SqliteDatabaseImpl.f27184b, null, aVar.m13536f());
                                }
                            }
                        }
                    } finally {
                        SqliteDatabaseImpl.this.f27185c.endTransaction();
                    }
                }
                if (!(this.f27189d == null || this.f27190e == null)) {
                    int size2 = this.f27189d.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        int a = this.f27189d.valueAt(i2).m13589a();
                        List<ConnectionModel> c2 = SqliteDatabaseImpl.this.mo14082c(a);
                        if (c2 != null && c2.size() > 0) {
                            this.f27190e.put(a, c2);
                        }
                    }
                }
                SqliteDatabaseImpl.this.f27185c.setTransactionSuccessful();
            }
        }

        @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase.AbstractC4778a
        /* renamed from: b */
        public void mo14074b(FileDownloadModel fileDownloadModel) {
            SparseArray<FileDownloadModel> sparseArray = this.f27189d;
            if (sparseArray != null) {
                sparseArray.put(fileDownloadModel.m13589a(), fileDownloadModel);
            }
        }

        @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase.AbstractC4778a
        /* renamed from: a */
        public void mo14076a(int i, FileDownloadModel fileDownloadModel) {
            this.f27187b.put(i, fileDownloadModel);
        }
    }

    /* compiled from: SqliteDatabaseImpl.java */
    /* renamed from: com.liulishuo.filedownloader.b.d$b */
    /* loaded from: classes2.dex */
    class C4785b implements Iterator<FileDownloadModel> {

        /* renamed from: b */
        private final Cursor f27192b;

        /* renamed from: c */
        private final List<Integer> f27193c = new ArrayList();

        /* renamed from: d */
        private int f27194d;

        C4785b() {
            this.f27192b = SqliteDatabaseImpl.this.f27185c.rawQuery("SELECT * FROM filedownloader", null);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f27192b.moveToNext();
        }

        /* renamed from: a */
        public FileDownloadModel next() {
            FileDownloadModel b = SqliteDatabaseImpl.m14085b(this.f27192b);
            this.f27194d = b.m13589a();
            return b;
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f27193c.add(Integer.valueOf(this.f27194d));
        }

        /* renamed from: b */
        void m14072b() {
            this.f27192b.close();
            if (!this.f27193c.isEmpty()) {
                String join = TextUtils.join(", ", this.f27193c);
                if (FileDownloadLog.f27424a) {
                    FileDownloadLog.m13737c(this, "delete %s", join);
                }
                SqliteDatabaseImpl.this.f27185c.execSQL(FileDownloadUtils.m13706a("DELETE FROM %s WHERE %s IN (%s);", SqliteDatabaseImpl.f27183a, FileDownloadModel.f27541c, join));
                SqliteDatabaseImpl.this.f27185c.execSQL(FileDownloadUtils.m13706a("DELETE FROM %s WHERE %s IN (%s);", SqliteDatabaseImpl.f27184b, "id", join));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static FileDownloadModel m14085b(Cursor cursor) {
        FileDownloadModel fileDownloadModel = new FileDownloadModel();
        fileDownloadModel.m13587a(cursor.getInt(cursor.getColumnIndex(FileDownloadModel.f27541c)));
        fileDownloadModel.m13585a(cursor.getString(cursor.getColumnIndex("url")));
        String string = cursor.getString(cursor.getColumnIndex(FileDownloadModel.f27543e));
        boolean z = true;
        if (cursor.getShort(cursor.getColumnIndex(FileDownloadModel.f27544f)) != 1) {
            z = false;
        }
        fileDownloadModel.m13584a(string, z);
        fileDownloadModel.m13588a((byte) cursor.getShort(cursor.getColumnIndex("status")));
        fileDownloadModel.m13586a(cursor.getLong(cursor.getColumnIndex(FileDownloadModel.f27547i)));
        fileDownloadModel.m13578c(cursor.getLong(cursor.getColumnIndex(FileDownloadModel.f27548j)));
        fileDownloadModel.m13577c(cursor.getString(cursor.getColumnIndex(FileDownloadModel.f27549k)));
        fileDownloadModel.m13580b(cursor.getString(cursor.getColumnIndex(FileDownloadModel.f27550l)));
        fileDownloadModel.m13575d(cursor.getString(cursor.getColumnIndex(FileDownloadModel.f27545g)));
        fileDownloadModel.m13582b(cursor.getInt(cursor.getColumnIndex(FileDownloadModel.f27551m)));
        return fileDownloadModel;
    }

    /* compiled from: SqliteDatabaseImpl.java */
    /* renamed from: com.liulishuo.filedownloader.b.d$c */
    /* loaded from: classes2.dex */
    public static class C4786c implements FileDownloadHelper.AbstractC4817c {
        @Override // com.liulishuo.filedownloader.p274g.FileDownloadHelper.AbstractC4817c
        /* renamed from: a */
        public FileDownloadDatabase mo13746a() {
            return new SqliteDatabaseImpl();
        }
    }
}
