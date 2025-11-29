package com.liulishuo.filedownloader.p245b;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.SparseArray;
import com.liulishuo.filedownloader.model.ConnectionModel;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.p245b.FileDownloadDatabase;
import com.liulishuo.filedownloader.p250g.FileDownloadHelper;
import com.liulishuo.filedownloader.p250g.FileDownloadLog;
import com.liulishuo.filedownloader.p250g.FileDownloadUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.liulishuo.filedownloader.b.d */
/* loaded from: classes2.dex */
public class SqliteDatabaseImpl implements FileDownloadDatabase {

    /* renamed from: a */
    public static final String f24999a = "filedownloader";

    /* renamed from: b */
    public static final String f25000b = "filedownloaderConnection";

    /* renamed from: c */
    private final SQLiteDatabase f25001c = new SqliteDatabaseOpenHelper(FileDownloadHelper.m11350a()).getWritableDatabase();

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: a */
    public void mo11700a(int i) {
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: f */
    public void mo11676f(int i) {
    }

    /* renamed from: c */
    public static C4397c m11681c() {
        return new C4397c();
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: b */
    public FileDownloadModel mo11685b(int i) {
        Throwable th;
        Cursor cursor = null;
        try {
            Cursor rawQuery = this.f25001c.rawQuery(FileDownloadUtils.m11304a("SELECT * FROM %s WHERE %s = ?", f24999a, FileDownloadModel.f25357c), new String[]{Integer.toString(i)});
            try {
                if (rawQuery.moveToNext()) {
                    FileDownloadModel b = m11683b(rawQuery);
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

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: c */
    public List<ConnectionModel> mo11680c(int i) {
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            cursor = this.f25001c.rawQuery(FileDownloadUtils.m11304a("SELECT * FROM %s WHERE %s = ?", f25000b, "id"), new String[]{Integer.toString(i)});
            while (cursor.moveToNext()) {
                ConnectionModel aVar = new ConnectionModel();
                aVar.m11144a(i);
                aVar.m11140b(cursor.getInt(cursor.getColumnIndex(ConnectionModel.f25385b)));
                aVar.m11143a(cursor.getLong(cursor.getColumnIndex(ConnectionModel.f25386c)));
                aVar.m11139b(cursor.getLong(cursor.getColumnIndex(ConnectionModel.f25387d)));
                aVar.m11137c(cursor.getLong(cursor.getColumnIndex(ConnectionModel.f25388e)));
                arrayList.add(aVar);
            }
            return arrayList;
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: d */
    public void mo11678d(int i) {
        SQLiteDatabase sQLiteDatabase = this.f25001c;
        sQLiteDatabase.execSQL("DELETE FROM filedownloaderConnection WHERE id = " + i);
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: a */
    public void mo11687a(ConnectionModel aVar) {
        this.f25001c.insert(f25000b, null, aVar.m11134f());
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: a */
    public void mo11698a(int i, int i2, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(ConnectionModel.f25387d, Long.valueOf(j));
        this.f25001c.update(f25000b, contentValues, "id = ? AND connectionIndex = ?", new String[]{Integer.toString(i), Integer.toString(i2)});
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: a */
    public void mo11699a(int i, int i2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(FileDownloadModel.f25367m, Integer.valueOf(i2));
        this.f25001c.update(f24999a, contentValues, "_id = ? ", new String[]{Integer.toString(i)});
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: a */
    public void mo11688a(FileDownloadModel fileDownloadModel) {
        this.f25001c.insert(f24999a, null, fileDownloadModel.m11161p());
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: b */
    public void mo11682b(FileDownloadModel fileDownloadModel) {
        if (fileDownloadModel == null) {
            FileDownloadLog.m11334d(this, "update but model == null!", new Object[0]);
        } else if (mo11685b(fileDownloadModel.m11187a()) != null) {
            this.f25001c.update(f24999a, fileDownloadModel.m11161p(), "_id = ? ", new String[]{String.valueOf(fileDownloadModel.m11187a())});
        } else {
            mo11688a(fileDownloadModel);
        }
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: e */
    public boolean mo11677e(int i) {
        return this.f25001c.delete(f24999a, "_id = ?", new String[]{String.valueOf(i)}) != 0;
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: a */
    public void mo11701a() {
        this.f25001c.delete(f24999a, null, null);
        this.f25001c.delete(f25000b, null, null);
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: a */
    public void mo11694a(int i, String str, long j, long j2, int i2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(FileDownloadModel.f25363i, Long.valueOf(j));
        contentValues.put(FileDownloadModel.f25364j, Long.valueOf(j2));
        contentValues.put(FileDownloadModel.f25366l, str);
        contentValues.put(FileDownloadModel.f25367m, Integer.valueOf(i2));
        m11695a(i, contentValues);
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: a */
    public void mo11696a(int i, long j, String str, String str2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Byte) (byte) 2);
        contentValues.put(FileDownloadModel.f25364j, Long.valueOf(j));
        contentValues.put(FileDownloadModel.f25366l, str);
        contentValues.put(FileDownloadModel.f25361g, str2);
        m11695a(i, contentValues);
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: a */
    public void mo11697a(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Byte) (byte) 3);
        contentValues.put(FileDownloadModel.f25363i, Long.valueOf(j));
        m11695a(i, contentValues);
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: a */
    public void mo11692a(int i, Throwable th, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(FileDownloadModel.f25365k, th.toString());
        contentValues.put("status", (Byte) (byte) -1);
        contentValues.put(FileDownloadModel.f25363i, Long.valueOf(j));
        m11695a(i, contentValues);
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: a */
    public void mo11693a(int i, Throwable th) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(FileDownloadModel.f25365k, th.toString());
        contentValues.put("status", (Byte) (byte) 5);
        m11695a(i, contentValues);
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: b */
    public void mo11684b(int i, long j) {
        mo11677e(i);
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: c */
    public void mo11679c(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Byte) (byte) -2);
        contentValues.put(FileDownloadModel.f25363i, Long.valueOf(j));
        m11695a(i, contentValues);
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: b */
    public FileDownloadDatabase.AbstractC4389a mo11686b() {
        return new C4395a(this);
    }

    /* renamed from: a */
    public FileDownloadDatabase.AbstractC4389a m11690a(SparseArray<FileDownloadModel> sparseArray, SparseArray<List<ConnectionModel>> sparseArray2) {
        return new C4395a(sparseArray, sparseArray2);
    }

    /* renamed from: a */
    private void m11695a(int i, ContentValues contentValues) {
        this.f25001c.update(f24999a, contentValues, "_id = ? ", new String[]{String.valueOf(i)});
    }

    /* compiled from: SqliteDatabaseImpl.java */
    /* renamed from: com.liulishuo.filedownloader.b.d$a */
    /* loaded from: classes2.dex */
    public class C4395a implements FileDownloadDatabase.AbstractC4389a {

        /* renamed from: b */
        private final SparseArray<FileDownloadModel> f25003b;

        /* renamed from: c */
        private C4396b f25004c;

        /* renamed from: d */
        private final SparseArray<FileDownloadModel> f25005d;

        /* renamed from: e */
        private final SparseArray<List<ConnectionModel>> f25006e;

        @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase.AbstractC4389a
        /* renamed from: a */
        public void mo11673a(FileDownloadModel fileDownloadModel) {
        }

        C4395a(SqliteDatabaseImpl dVar) {
            this(null, null);
        }

        C4395a(SparseArray<FileDownloadModel> sparseArray, SparseArray<List<ConnectionModel>> sparseArray2) {
            this.f25003b = new SparseArray<>();
            this.f25005d = sparseArray;
            this.f25006e = sparseArray2;
        }

        @Override // java.lang.Iterable
        public Iterator<FileDownloadModel> iterator() {
            C4396b bVar = new C4396b();
            this.f25004c = bVar;
            return bVar;
        }

        @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase.AbstractC4389a
        /* renamed from: a */
        public void mo11675a() {
            C4396b bVar = this.f25004c;
            if (bVar != null) {
                bVar.m11670b();
            }
            int size = this.f25003b.size();
            if (size >= 0) {
                SqliteDatabaseImpl.this.f25001c.beginTransaction();
                for (int i = 0; i < size; i++) {
                    try {
                        int keyAt = this.f25003b.keyAt(i);
                        FileDownloadModel fileDownloadModel = this.f25003b.get(keyAt);
                        SqliteDatabaseImpl.this.f25001c.delete(SqliteDatabaseImpl.f24999a, "_id = ?", new String[]{String.valueOf(keyAt)});
                        SqliteDatabaseImpl.this.f25001c.insert(SqliteDatabaseImpl.f24999a, null, fileDownloadModel.m11161p());
                        if (fileDownloadModel.m11163n() > 1) {
                            List<ConnectionModel> c = SqliteDatabaseImpl.this.mo11680c(keyAt);
                            if (c.size() > 0) {
                                SqliteDatabaseImpl.this.f25001c.delete(SqliteDatabaseImpl.f25000b, "id = ?", new String[]{String.valueOf(keyAt)});
                                for (ConnectionModel aVar : c) {
                                    aVar.m11144a(fileDownloadModel.m11187a());
                                    SqliteDatabaseImpl.this.f25001c.insert(SqliteDatabaseImpl.f25000b, null, aVar.m11134f());
                                }
                            }
                        }
                    } finally {
                        SqliteDatabaseImpl.this.f25001c.endTransaction();
                    }
                }
                if (!(this.f25005d == null || this.f25006e == null)) {
                    int size2 = this.f25005d.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        int a = this.f25005d.valueAt(i2).m11187a();
                        List<ConnectionModel> c2 = SqliteDatabaseImpl.this.mo11680c(a);
                        if (c2 != null && c2.size() > 0) {
                            this.f25006e.put(a, c2);
                        }
                    }
                }
                SqliteDatabaseImpl.this.f25001c.setTransactionSuccessful();
            }
        }

        @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase.AbstractC4389a
        /* renamed from: b */
        public void mo11672b(FileDownloadModel fileDownloadModel) {
            SparseArray<FileDownloadModel> sparseArray = this.f25005d;
            if (sparseArray != null) {
                sparseArray.put(fileDownloadModel.m11187a(), fileDownloadModel);
            }
        }

        @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase.AbstractC4389a
        /* renamed from: a */
        public void mo11674a(int i, FileDownloadModel fileDownloadModel) {
            this.f25003b.put(i, fileDownloadModel);
        }
    }

    /* compiled from: SqliteDatabaseImpl.java */
    /* renamed from: com.liulishuo.filedownloader.b.d$b */
    /* loaded from: classes2.dex */
    class C4396b implements Iterator<FileDownloadModel> {

        /* renamed from: b */
        private final Cursor f25008b;

        /* renamed from: c */
        private final List<Integer> f25009c = new ArrayList();

        /* renamed from: d */
        private int f25010d;

        C4396b() {
            this.f25008b = SqliteDatabaseImpl.this.f25001c.rawQuery("SELECT * FROM filedownloader", null);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f25008b.moveToNext();
        }

        /* renamed from: a */
        public FileDownloadModel next() {
            FileDownloadModel b = SqliteDatabaseImpl.m11683b(this.f25008b);
            this.f25010d = b.m11187a();
            return b;
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f25009c.add(Integer.valueOf(this.f25010d));
        }

        /* renamed from: b */
        void m11670b() {
            this.f25008b.close();
            if (!this.f25009c.isEmpty()) {
                String join = TextUtils.join(", ", this.f25009c);
                if (FileDownloadLog.f25240a) {
                    FileDownloadLog.m11335c(this, "delete %s", join);
                }
                SqliteDatabaseImpl.this.f25001c.execSQL(FileDownloadUtils.m11304a("DELETE FROM %s WHERE %s IN (%s);", SqliteDatabaseImpl.f24999a, FileDownloadModel.f25357c, join));
                SqliteDatabaseImpl.this.f25001c.execSQL(FileDownloadUtils.m11304a("DELETE FROM %s WHERE %s IN (%s);", SqliteDatabaseImpl.f25000b, "id", join));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static FileDownloadModel m11683b(Cursor cursor) {
        FileDownloadModel fileDownloadModel = new FileDownloadModel();
        fileDownloadModel.m11185a(cursor.getInt(cursor.getColumnIndex(FileDownloadModel.f25357c)));
        fileDownloadModel.m11183a(cursor.getString(cursor.getColumnIndex("url")));
        String string = cursor.getString(cursor.getColumnIndex(FileDownloadModel.f25359e));
        boolean z = true;
        if (cursor.getShort(cursor.getColumnIndex(FileDownloadModel.f25360f)) != 1) {
            z = false;
        }
        fileDownloadModel.m11182a(string, z);
        fileDownloadModel.m11186a((byte) cursor.getShort(cursor.getColumnIndex("status")));
        fileDownloadModel.m11184a(cursor.getLong(cursor.getColumnIndex(FileDownloadModel.f25363i)));
        fileDownloadModel.m11176c(cursor.getLong(cursor.getColumnIndex(FileDownloadModel.f25364j)));
        fileDownloadModel.m11175c(cursor.getString(cursor.getColumnIndex(FileDownloadModel.f25365k)));
        fileDownloadModel.m11178b(cursor.getString(cursor.getColumnIndex(FileDownloadModel.f25366l)));
        fileDownloadModel.m11173d(cursor.getString(cursor.getColumnIndex(FileDownloadModel.f25361g)));
        fileDownloadModel.m11180b(cursor.getInt(cursor.getColumnIndex(FileDownloadModel.f25367m)));
        return fileDownloadModel;
    }

    /* compiled from: SqliteDatabaseImpl.java */
    /* renamed from: com.liulishuo.filedownloader.b.d$c */
    /* loaded from: classes2.dex */
    public static class C4397c implements FileDownloadHelper.AbstractC4428c {
        @Override // com.liulishuo.filedownloader.p250g.FileDownloadHelper.AbstractC4428c
        /* renamed from: a */
        public FileDownloadDatabase mo11344a() {
            return new SqliteDatabaseImpl();
        }
    }
}
