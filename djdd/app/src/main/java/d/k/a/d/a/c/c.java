package d.k.a.d.a.c;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* compiled from: SqlDownloadCache.java */
/* loaded from: classes.dex */
public class c implements com.ss.android.socialbase.downloader.downloader.k {

    /* renamed from: d  reason: collision with root package name */
    private static volatile SQLiteDatabase f9797d;

    /* renamed from: a  reason: collision with root package name */
    private d.k.a.d.a.c.d f9798a;

    /* renamed from: b  reason: collision with root package name */
    private d.k.a.d.a.c.d f9799b;

    /* renamed from: c  reason: collision with root package name */
    private volatile boolean f9800c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SqlDownloadCache.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.ss.android.socialbase.downloader.f.c f9801a;

        a(com.ss.android.socialbase.downloader.f.c cVar) {
            this.f9801a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.d(this.f9801a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SqlDownloadCache.java */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f9803a;

        b(int i2) {
            this.f9803a = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.b(this.f9803a);
            c.this.e(this.f9803a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SqlDownloadCache.java */
    /* renamed from: d.k.a.d.a.c.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0289c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SparseArray f9805a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SparseArray f9806b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ d.k.a.d.a.c.b f9807c;

        RunnableC0289c(SparseArray sparseArray, SparseArray sparseArray2, d.k.a.d.a.c.b bVar) {
            this.f9805a = sparseArray;
            this.f9806b = sparseArray2;
            this.f9807c = bVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:83:0x0099 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:85:0x008d A[SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 617
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: d.k.a.d.a.c.c.RunnableC0289c.run():void");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SqlDownloadCache.java */
    /* loaded from: classes.dex */
    public class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.h();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SqlDownloadCache.java */
    /* loaded from: classes.dex */
    public class e implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f9810a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ContentValues f9811b;

        e(int i2, ContentValues contentValues) {
            this.f9810a = i2;
            this.f9811b = contentValues;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.b(this.f9810a, this.f9811b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SqlDownloadCache.java */
    /* loaded from: classes.dex */
    public class f implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f9813a;

        f(int i2) {
            this.f9813a = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                c.this.a(this.f9813a, c.this.f9799b.b());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SqlDownloadCache.java */
    /* loaded from: classes.dex */
    public class g implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.ss.android.socialbase.downloader.f.b f9815a;

        g(com.ss.android.socialbase.downloader.f.b bVar) {
            this.f9815a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                c.this.a(this.f9815a, c.this.f9799b.a());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SqlDownloadCache.java */
    /* loaded from: classes.dex */
    public class h implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f9817a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f9818b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ long f9819c;

        h(int i2, int i3, long j2) {
            this.f9817a = i2;
            this.f9818b = i3;
            this.f9819c = j2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                c.this.a(this.f9817a, this.f9818b, this.f9819c, c.this.f9799b.c());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SqlDownloadCache.java */
    /* loaded from: classes.dex */
    public class i implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f9821a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f9822b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f9823c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ long f9824d;

        i(int i2, int i3, int i4, long j2) {
            this.f9821a = i2;
            this.f9822b = i3;
            this.f9823c = i4;
            this.f9824d = j2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                c.this.a(this.f9821a, this.f9822b, this.f9823c, this.f9824d, c.this.f9799b.c());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SqlDownloadCache.java */
    /* loaded from: classes.dex */
    public class j implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f9826a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f9827b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f9828c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f9829d;

        j(int i2, int i3, int i4, int i5) {
            this.f9826a = i2;
            this.f9827b = i3;
            this.f9828c = i4;
            this.f9829d = i5;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                c.this.a(this.f9826a, this.f9827b, this.f9828c, this.f9829d, c.this.f9799b.c());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SqlDownloadCache.java */
    /* loaded from: classes.dex */
    public class k implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.ss.android.socialbase.downloader.f.c f9831a;

        k(com.ss.android.socialbase.downloader.f.c cVar) {
            this.f9831a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                c.this.a(this.f9831a, c.this.f9798a.a());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public c() {
        this(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (f9797d == null) {
            synchronized (c.class) {
                if (f9797d == null) {
                    f9797d = d.k.a.d.a.c.a.a().getWritableDatabase();
                    this.f9798a = new d.k.a.d.a.c.d(f9797d, "downloader", d.k.a.d.a.b.c.f9756a, d.k.a.d.a.b.c.f9757b);
                    this.f9799b = new d.k.a.d.a.c.d(f9797d, "downloadChunk", d.k.a.d.a.b.c.f9758c, d.k.a.d.a.b.c.f9759d);
                }
            }
        }
    }

    private void f() {
        f9797d.beginTransaction();
    }

    private void g() {
        try {
            if (f9797d != null && f9797d.inTransaction()) {
                f9797d.endTransaction();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void h() {
        f();
        f9797d.delete("downloader", null, null);
        f9797d.delete("downloadChunk", null, null);
        f9797d.setTransactionSuccessful();
        g();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c a(int i2) {
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public List<com.ss.android.socialbase.downloader.f.c> a(String str) {
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public List<com.ss.android.socialbase.downloader.f.c> b(String str) {
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void b(int i2, List<com.ss.android.socialbase.downloader.f.b> list) {
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void b(com.ss.android.socialbase.downloader.f.c cVar) {
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public List<com.ss.android.socialbase.downloader.f.c> c(String str) {
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public List<com.ss.android.socialbase.downloader.f.b> i(int i2) {
        ArrayList arrayList = new ArrayList();
        e();
        if (f9797d != null) {
            try {
                Cursor rawQuery = f9797d.rawQuery(String.format("SELECT * FROM %s WHERE %s = ?", "downloadChunk", "_id"), new String[]{Integer.toString(i2)});
                while (rawQuery.moveToNext()) {
                    arrayList.add(new com.ss.android.socialbase.downloader.f.b(rawQuery));
                }
                if (rawQuery != null) {
                    rawQuery.close();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return arrayList;
    }

    public boolean j(int i2) {
        try {
            return c(i2) != null;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public c(boolean z) {
        if (z) {
            this.f9800c = false;
            a();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void b(com.ss.android.socialbase.downloader.f.b bVar) {
        a(bVar);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c c(int i2) {
        Cursor cursor;
        Throwable th;
        e();
        try {
            if (f9797d != null) {
                try {
                    cursor = f9797d.rawQuery(String.format("SELECT * FROM %s WHERE %s = ?", "downloader", "_id"), new String[]{Integer.toString(i2)});
                    try {
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            th.printStackTrace();
                            if (cursor != null) {
                                cursor.close();
                            }
                            return null;
                        } finally {
                            if (cursor != null) {
                                try {
                                    cursor.close();
                                } catch (Throwable th3) {
                                    th3.printStackTrace();
                                }
                            }
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    cursor = null;
                }
                if (cursor.moveToNext()) {
                    return new com.ss.android.socialbase.downloader.f.c(cursor);
                }
                if (cursor != null) {
                    cursor.close();
                }
            }
        } catch (Throwable th5) {
            th5.printStackTrace();
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c f(int i2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 5);
        contentValues.put("isFirstDownload", (Integer) 0);
        a(i2, contentValues);
        return null;
    }

    private void b(com.ss.android.socialbase.downloader.f.c cVar, SQLiteStatement sQLiteStatement) {
        if (cVar != null && sQLiteStatement != null) {
            try {
                synchronized (sQLiteStatement) {
                    cVar.a(sQLiteStatement);
                    sQLiteStatement.bindLong(cVar.p0() + 1, cVar.q0());
                    sQLiteStatement.execute();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void d(com.ss.android.socialbase.downloader.f.c cVar) {
        if (cVar != null) {
            try {
                if (!j(cVar.q0())) {
                    c(cVar);
                } else if (this.f9798a != null) {
                    b(cVar, this.f9798a.c());
                }
            } finally {
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c g(int i2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 1);
        a(i2, contentValues);
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void e(int i2) {
        e();
        if (f9797d != null && this.f9799b != null) {
            if (d.k.a.d.a.i.d.e()) {
                ExecutorService m = com.ss.android.socialbase.downloader.downloader.b.m();
                if (m != null) {
                    m.execute(new f(i2));
                    return;
                }
                return;
            }
            try {
                a(i2, this.f9799b.b());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c h(int i2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) (-7));
        a(i2, contentValues);
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public boolean b(int i2) {
        d.k.a.d.a.c.d dVar;
        e();
        if (!(f9797d == null || (dVar = this.f9798a) == null)) {
            try {
                a(i2, dVar.b());
                return true;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return false;
    }

    public void a() {
        a((SparseArray<com.ss.android.socialbase.downloader.f.c>) null, (SparseArray<List<com.ss.android.socialbase.downloader.f.b>>) null, (d.k.a.d.a.c.b) null);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public boolean d(int i2) {
        if (d.k.a.d.a.i.d.e()) {
            ExecutorService m = com.ss.android.socialbase.downloader.downloader.b.m();
            if (m == null) {
                return false;
            }
            m.execute(new b(i2));
            return true;
        }
        b(i2);
        e(i2);
        return true;
    }

    public void a(SparseArray<com.ss.android.socialbase.downloader.f.c> sparseArray, SparseArray<List<com.ss.android.socialbase.downloader.f.b>> sparseArray2, d.k.a.d.a.c.b bVar) {
        try {
            RunnableC0289c cVar = new RunnableC0289c(sparseArray, sparseArray2, bVar);
            ExecutorService m = com.ss.android.socialbase.downloader.downloader.b.m();
            if (m != null) {
                m.execute(cVar);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void b() {
        e();
        if (f9797d != null) {
            if (d.k.a.d.a.i.d.e()) {
                ExecutorService m = com.ss.android.socialbase.downloader.downloader.b.m();
                if (m != null) {
                    m.execute(new d());
                    return;
                }
                return;
            }
            h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<Integer> list, SparseArray<com.ss.android.socialbase.downloader.f.c> sparseArray, SparseArray<com.ss.android.socialbase.downloader.f.c> sparseArray2, SparseArray<List<com.ss.android.socialbase.downloader.f.b>> sparseArray3) {
        int size = sparseArray.size();
        if (size >= 0 && f9797d != null) {
            synchronized (f9797d) {
                try {
                    f();
                    if (!list.isEmpty()) {
                        String join = TextUtils.join(", ", list);
                        f9797d.delete("downloader", "_id IN (?)", new String[]{join});
                        f9797d.delete("downloadChunk", "_id IN (?)", new String[]{join});
                    }
                    for (int i2 = 0; i2 < size; i2++) {
                        int keyAt = sparseArray.keyAt(i2);
                        com.ss.android.socialbase.downloader.f.c cVar = sparseArray.get(keyAt);
                        f9797d.delete("downloader", "_id = ?", new String[]{String.valueOf(keyAt)});
                        f9797d.insert("downloader", null, cVar.o0());
                        if (cVar.K() > 1) {
                            List<com.ss.android.socialbase.downloader.f.b> i3 = i(keyAt);
                            if (i3.size() > 0) {
                                f9797d.delete("downloadChunk", "_id = ?", new String[]{String.valueOf(keyAt)});
                                for (com.ss.android.socialbase.downloader.f.b bVar : i3) {
                                    bVar.b(cVar.q0());
                                    f9797d.insert("downloadChunk", null, bVar.a());
                                }
                            }
                        }
                    }
                    if (!(sparseArray2 == null || sparseArray3 == null)) {
                        synchronized (sparseArray2) {
                            int size2 = sparseArray2.size();
                            for (int i4 = 0; i4 < size2; i4++) {
                                int q0 = sparseArray2.valueAt(i4).q0();
                                List<com.ss.android.socialbase.downloader.f.b> a2 = d.k.a.d.a.i.d.a(i(q0));
                                if (a2 != null && a2.size() > 0) {
                                    sparseArray3.put(q0, a2);
                                }
                            }
                        }
                    }
                    f9797d.setTransactionSuccessful();
                    g();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c d(int i2, long j2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) (-1));
        contentValues.put("curBytes", Long.valueOf(j2));
        if (j2 > 0) {
            contentValues.put("isFirstDownload", (Integer) 0);
        }
        a(i2, contentValues);
        return null;
    }

    private void c(com.ss.android.socialbase.downloader.f.c cVar) {
        e();
        if (f9797d != null && this.f9798a != null) {
            if (d.k.a.d.a.i.d.e()) {
                ExecutorService m = com.ss.android.socialbase.downloader.downloader.b.m();
                if (m != null) {
                    m.execute(new k(cVar));
                    return;
                }
                return;
            }
            try {
                a(cVar, this.f9798a.a());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c b(int i2, long j2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) (-3));
        contentValues.put("curBytes", Long.valueOf(j2));
        contentValues.put("isFirstDownload", (Integer) 0);
        contentValues.put("isFirstSuccess", (Integer) 0);
        a(i2, contentValues);
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c c(int i2, long j2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) (-2));
        contentValues.put("curBytes", Long.valueOf(j2));
        a(i2, contentValues);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i2, ContentValues contentValues) {
        int i3 = 10;
        while (f9797d.isDbLockedByCurrentThread() && i3 - 1 >= 0) {
            try {
                Thread.sleep(5L);
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        }
        f9797d.update("downloader", contentValues, "_id = ? ", new String[]{String.valueOf(i2)});
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public boolean c() {
        return this.f9800c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, SQLiteStatement sQLiteStatement) {
        if (sQLiteStatement != null) {
            try {
                synchronized (sQLiteStatement) {
                    sQLiteStatement.bindLong(1, i2);
                    sQLiteStatement.execute();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void a(com.ss.android.socialbase.downloader.f.b bVar) {
        e();
        if (f9797d != null && this.f9799b != null) {
            if (d.k.a.d.a.i.d.e()) {
                ExecutorService m = com.ss.android.socialbase.downloader.downloader.b.m();
                if (m != null) {
                    m.execute(new g(bVar));
                    return;
                }
                return;
            }
            try {
                a(bVar, this.f9799b.a());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.ss.android.socialbase.downloader.f.c cVar, SQLiteStatement sQLiteStatement) {
        if (cVar != null && sQLiteStatement != null) {
            try {
                synchronized (sQLiteStatement) {
                    cVar.a(sQLiteStatement);
                    sQLiteStatement.executeInsert();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.ss.android.socialbase.downloader.f.b bVar, SQLiteStatement sQLiteStatement) {
        if (bVar != null && sQLiteStatement != null) {
            try {
                synchronized (sQLiteStatement) {
                    bVar.a(sQLiteStatement);
                    sQLiteStatement.executeInsert();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void a(int i2, int i3, long j2) {
        e();
        if (i2 != 0 && i3 >= 0 && j2 >= 0 && f9797d != null && this.f9799b != null) {
            if (d.k.a.d.a.i.d.e()) {
                ExecutorService m = com.ss.android.socialbase.downloader.downloader.b.m();
                if (m != null) {
                    m.execute(new h(i2, i3, j2));
                    return;
                }
                return;
            }
            try {
                a(i2, i3, j2, this.f9799b.c());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void a(int i2, int i3, int i4, long j2) {
        e();
        if (i2 != 0 && i3 >= 0 && i4 >= 0 && j2 >= 0 && f9797d != null && this.f9799b != null) {
            if (d.k.a.d.a.i.d.e()) {
                ExecutorService m = com.ss.android.socialbase.downloader.downloader.b.m();
                if (m != null) {
                    m.execute(new i(i2, i3, i4, j2));
                    return;
                }
                return;
            }
            try {
                a(i2, i3, i4, j2, this.f9799b.c());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void a(int i2, int i3, int i4, int i5) {
        e();
        if (i2 != 0 && i4 >= 0 && i5 != i3 && i5 >= 0 && f9797d != null && this.f9799b != null) {
            if (d.k.a.d.a.i.d.e()) {
                ExecutorService m = com.ss.android.socialbase.downloader.downloader.b.m();
                if (m != null) {
                    m.execute(new j(i2, i3, i4, i5));
                    return;
                }
                return;
            }
            try {
                a(i2, i3, i4, i5, this.f9799b.c());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, int i3, int i4, int i5, SQLiteStatement sQLiteStatement) {
        try {
            synchronized (sQLiteStatement) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("chunkIndex", Integer.valueOf(i5));
                f9797d.update("downloadChunk", contentValues, "_id = ? AND chunkIndex = ? AND hostChunkIndex = ?", new String[]{Integer.toString(i2), Integer.toString(i3), Integer.toString(i4)});
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, int i3, long j2, SQLiteStatement sQLiteStatement) {
        try {
            synchronized (sQLiteStatement) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("curOffset", Long.valueOf(j2));
                f9797d.update("downloadChunk", contentValues, "_id = ? AND chunkIndex = ?", new String[]{Integer.toString(i2), Integer.toString(i3)});
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, int i3, int i4, long j2, SQLiteStatement sQLiteStatement) {
        try {
            synchronized (sQLiteStatement) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("curOffset", Long.valueOf(j2));
                f9797d.update("downloadChunk", contentValues, "_id = ? AND chunkIndex = ? AND hostChunkIndex = ?", new String[]{Integer.toString(i2), Integer.toString(i3), Integer.toString(i4)});
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c a(int i2, int i3) {
        e();
        if (f9797d == null) {
            return null;
        }
        int i4 = 10;
        while (f9797d.isDbLockedByCurrentThread() && i4 - 1 >= 0) {
            try {
                Thread.sleep(5L);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("chunkCount", Integer.valueOf(i3));
        f9797d.update("downloader", contentValues, "_id = ? ", new String[]{Integer.toString(i2)});
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public boolean a(com.ss.android.socialbase.downloader.f.c cVar) {
        e();
        if (cVar == null || f9797d == null) {
            return false;
        }
        if (d.k.a.d.a.i.d.e()) {
            ExecutorService m = com.ss.android.socialbase.downloader.downloader.b.m();
            if (m == null) {
                return false;
            }
            m.execute(new a(cVar));
            return true;
        }
        d(cVar);
        return true;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c a(int i2, long j2, String str, String str2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 3);
        contentValues.put("totalBytes", Long.valueOf(j2));
        contentValues.put("eTag", str);
        if (!TextUtils.isEmpty(str2)) {
            contentValues.put("name", str2);
        }
        a(i2, contentValues);
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c a(int i2, long j2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 4);
        contentValues.put("curBytes", Long.valueOf(j2));
        a(i2, contentValues);
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void a(int i2, List<com.ss.android.socialbase.downloader.f.b> list) {
        try {
            e(i2);
            if (list != null) {
                for (com.ss.android.socialbase.downloader.f.b bVar : list) {
                    if (bVar != null) {
                        a(bVar);
                        if (bVar.g()) {
                            for (com.ss.android.socialbase.downloader.f.b bVar2 : bVar.h()) {
                                a(bVar2);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void a(int i2, ContentValues contentValues) {
        e();
        if (f9797d != null) {
            if (d.k.a.d.a.i.d.e()) {
                ExecutorService m = com.ss.android.socialbase.downloader.downloader.b.m();
                if (m != null) {
                    m.execute(new e(i2, contentValues));
                    return;
                }
                return;
            }
            b(i2, contentValues);
        }
    }
}
