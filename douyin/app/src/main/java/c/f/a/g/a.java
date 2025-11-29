package c.f.a.g;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Pair;
import c.f.a.i.d;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.Lock;

/* compiled from: BaseDao.java */
/* loaded from: classes2.dex */
public abstract class a<T> {

    /* renamed from: d  reason: collision with root package name */
    protected static String f2805d;

    /* renamed from: b  reason: collision with root package name */
    protected SQLiteOpenHelper f2807b;

    /* renamed from: a  reason: collision with root package name */
    protected Lock f2806a = e.k;

    /* renamed from: c  reason: collision with root package name */
    protected SQLiteDatabase f2808c = d();

    /* compiled from: BaseDao.java */
    /* renamed from: c.f.a.g.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface AbstractC0100a {
        void a(SQLiteDatabase sQLiteDatabase);
    }

    public a(SQLiteOpenHelper sQLiteOpenHelper) {
        f2805d = getClass().getSimpleName();
        this.f2807b = sQLiteOpenHelper;
    }

    public abstract ContentValues a(T t);

    public abstract T a(Cursor cursor);

    protected final void a(SQLiteDatabase sQLiteDatabase, Cursor cursor) {
        if (cursor != null && !cursor.isClosed()) {
            cursor.close();
        }
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            sQLiteDatabase.close();
        }
    }

    public abstract String b();

    public boolean b(T t) {
        String str;
        if (t == null) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        this.f2806a.lock();
        try {
            this.f2808c.beginTransaction();
            this.f2808c.insert(b(), null, a((a<T>) t));
            this.f2808c.setTransactionSuccessful();
            return true;
        } catch (Exception e) {
            d.a(e);
            return false;
        } finally {
            this.f2808c.endTransaction();
            this.f2806a.unlock();
            str = f2805d;
            d.d(str, (System.currentTimeMillis() - currentTimeMillis) + " insertT");
        }
    }

    public SQLiteDatabase c() {
        return this.f2807b.getReadableDatabase();
    }

    public SQLiteDatabase d() {
        return this.f2807b.getWritableDatabase();
    }

    public List<T> e() {
        return b((String) null, (String[]) null);
    }

    public abstract void f();

    public boolean c(T t) {
        String str;
        if (t == null) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        this.f2806a.lock();
        try {
            this.f2808c.beginTransaction();
            this.f2808c.replace(b(), null, a((a<T>) t));
            this.f2808c.setTransactionSuccessful();
            return true;
        } catch (Exception e) {
            d.a(e);
            return false;
        } finally {
            this.f2808c.endTransaction();
            this.f2806a.unlock();
            str = f2805d;
            d.d(str, (System.currentTimeMillis() - currentTimeMillis) + " replaceT");
        }
    }

    public long a(SQLiteDatabase sQLiteDatabase, T t) {
        return sQLiteDatabase.insert(b(), null, a((a<T>) t));
    }

    public boolean a(SQLiteDatabase sQLiteDatabase, List<T> list) {
        try {
            for (T t : list) {
                sQLiteDatabase.insert(b(), null, a((a<T>) t));
            }
            return true;
        } catch (Exception e) {
            d.a(e);
            return false;
        }
    }

    public boolean a() {
        return a((String) null, (String[]) null);
    }

    public long a(SQLiteDatabase sQLiteDatabase) {
        return a(sQLiteDatabase, (String) null, (String[]) null);
    }

    /* JADX WARN: Finally extract failed */
    public boolean a(String str, String[] strArr) {
        long currentTimeMillis = System.currentTimeMillis();
        this.f2806a.lock();
        try {
            try {
                this.f2808c.beginTransaction();
                this.f2808c.delete(b(), str, strArr);
                this.f2808c.setTransactionSuccessful();
                this.f2808c.endTransaction();
                this.f2806a.unlock();
                String str2 = f2805d;
                d.d(str2, (System.currentTimeMillis() - currentTimeMillis) + " delete");
                return true;
            } catch (Exception e) {
                d.a(e);
                this.f2808c.endTransaction();
                this.f2806a.unlock();
                String str3 = f2805d;
                d.d(str3, (System.currentTimeMillis() - currentTimeMillis) + " delete");
                return false;
            }
        } catch (Throwable th) {
            this.f2808c.endTransaction();
            this.f2806a.unlock();
            String str4 = f2805d;
            d.d(str4, (System.currentTimeMillis() - currentTimeMillis) + " delete");
            throw th;
        }
    }

    public boolean b(List<T> list) {
        String str;
        if (list == null) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        this.f2806a.lock();
        try {
            this.f2808c.beginTransaction();
            for (T t : list) {
                this.f2808c.insert(b(), null, a((a<T>) t));
            }
            this.f2808c.setTransactionSuccessful();
            return true;
        } catch (Exception e) {
            d.a(e);
            return false;
        } finally {
            this.f2808c.endTransaction();
            this.f2806a.unlock();
            str = f2805d;
            d.d(str, (System.currentTimeMillis() - currentTimeMillis) + " insertList");
        }
    }

    public boolean c(List<T> list) {
        String str;
        if (list == null) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        this.f2806a.lock();
        try {
            this.f2808c.beginTransaction();
            for (T t : list) {
                this.f2808c.replace(b(), null, a((a<T>) t));
            }
            this.f2808c.setTransactionSuccessful();
            return true;
        } catch (Exception e) {
            d.a(e);
            return false;
        } finally {
            this.f2808c.endTransaction();
            this.f2806a.unlock();
            str = f2805d;
            d.d(str, (System.currentTimeMillis() - currentTimeMillis) + " replaceList");
        }
    }

    public long a(SQLiteDatabase sQLiteDatabase, String str, String[] strArr) {
        return sQLiteDatabase.delete(b(), str, strArr);
    }

    /* JADX WARN: Finally extract failed */
    public boolean a(List<Pair<String, String[]>> list) {
        long currentTimeMillis = System.currentTimeMillis();
        this.f2806a.lock();
        try {
            try {
                this.f2808c.beginTransaction();
                for (Pair<String, String[]> pair : list) {
                    this.f2808c.delete(b(), (String) pair.first, (String[]) pair.second);
                }
                this.f2808c.setTransactionSuccessful();
                this.f2808c.endTransaction();
                this.f2806a.unlock();
                String str = f2805d;
                d.d(str, (System.currentTimeMillis() - currentTimeMillis) + " deleteList");
                return true;
            } catch (Exception e) {
                d.a(e);
                this.f2808c.endTransaction();
                this.f2806a.unlock();
                String str2 = f2805d;
                d.d(str2, (System.currentTimeMillis() - currentTimeMillis) + " deleteList");
                return false;
            }
        } catch (Throwable th) {
            this.f2808c.endTransaction();
            this.f2806a.unlock();
            String str3 = f2805d;
            d.d(str3, (System.currentTimeMillis() - currentTimeMillis) + " deleteList");
            throw th;
        }
    }

    public long b(SQLiteDatabase sQLiteDatabase, T t) {
        return sQLiteDatabase.replace(b(), null, a((a<T>) t));
    }

    public boolean b(SQLiteDatabase sQLiteDatabase, List<T> list) {
        try {
            for (T t : list) {
                sQLiteDatabase.replace(b(), null, a((a<T>) t));
            }
            return true;
        } catch (Exception e) {
            d.a(e);
            return false;
        }
    }

    public T c(SQLiteDatabase sQLiteDatabase, String str, String[] strArr) {
        List<T> a2 = a(sQLiteDatabase, null, str, strArr, null, null, null, "1");
        if (a2.size() > 0) {
            return a2.get(0);
        }
        return null;
    }

    public T c(String str, String[] strArr) {
        long currentTimeMillis = System.currentTimeMillis();
        List<T> a2 = a(null, str, strArr, null, null, null, "1");
        String str2 = f2805d;
        d.d(str2, (System.currentTimeMillis() - currentTimeMillis) + " queryOne");
        if (a2.size() > 0) {
            return a2.get(0);
        }
        return null;
    }

    public List<T> b(SQLiteDatabase sQLiteDatabase) {
        return b(sQLiteDatabase, null, null);
    }

    public List<T> b(SQLiteDatabase sQLiteDatabase, String str, String[] strArr) {
        return a(sQLiteDatabase, null, str, strArr, null, null, null, null);
    }

    public List<T> b(String str, String[] strArr) {
        return a(null, str, strArr, null, null, null, null);
    }

    /* JADX WARN: Finally extract failed */
    public boolean a(ContentValues contentValues) {
        long currentTimeMillis = System.currentTimeMillis();
        this.f2806a.lock();
        try {
            try {
                this.f2808c.beginTransaction();
                this.f2808c.replace(b(), null, contentValues);
                this.f2808c.setTransactionSuccessful();
                this.f2808c.endTransaction();
                this.f2806a.unlock();
                String str = f2805d;
                d.d(str, (System.currentTimeMillis() - currentTimeMillis) + " replaceContentValues");
                return true;
            } catch (Exception e) {
                d.a(e);
                this.f2808c.endTransaction();
                this.f2806a.unlock();
                String str2 = f2805d;
                d.d(str2, (System.currentTimeMillis() - currentTimeMillis) + " replaceContentValues");
                return false;
            }
        } catch (Throwable th) {
            this.f2808c.endTransaction();
            this.f2806a.unlock();
            String str3 = f2805d;
            d.d(str3, (System.currentTimeMillis() - currentTimeMillis) + " replaceContentValues");
            throw th;
        }
    }

    public long a(SQLiteDatabase sQLiteDatabase, ContentValues contentValues) {
        return sQLiteDatabase.replace(b(), null, contentValues);
    }

    public boolean a(T t, String str, String[] strArr) {
        String str2;
        if (t == null) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        this.f2806a.lock();
        try {
            this.f2808c.beginTransaction();
            this.f2808c.update(b(), a((a<T>) t), str, strArr);
            this.f2808c.setTransactionSuccessful();
            return true;
        } catch (Exception e) {
            d.a(e);
            return false;
        } finally {
            this.f2808c.endTransaction();
            this.f2806a.unlock();
            str2 = f2805d;
            d.d(str2, (System.currentTimeMillis() - currentTimeMillis) + " updateT");
        }
    }

    public long a(SQLiteDatabase sQLiteDatabase, T t, String str, String[] strArr) {
        return sQLiteDatabase.update(b(), a((a<T>) t), str, strArr);
    }

    /* JADX WARN: Finally extract failed */
    public boolean a(ContentValues contentValues, String str, String[] strArr) {
        long currentTimeMillis = System.currentTimeMillis();
        this.f2806a.lock();
        try {
            try {
                this.f2808c.beginTransaction();
                this.f2808c.update(b(), contentValues, str, strArr);
                this.f2808c.setTransactionSuccessful();
                this.f2808c.endTransaction();
                this.f2806a.unlock();
                String str2 = f2805d;
                d.d(str2, (System.currentTimeMillis() - currentTimeMillis) + " updateContentValues");
                return true;
            } catch (Exception e) {
                d.a(e);
                this.f2808c.endTransaction();
                this.f2806a.unlock();
                String str3 = f2805d;
                d.d(str3, (System.currentTimeMillis() - currentTimeMillis) + " updateContentValues");
                return false;
            }
        } catch (Throwable th) {
            this.f2808c.endTransaction();
            this.f2806a.unlock();
            String str4 = f2805d;
            d.d(str4, (System.currentTimeMillis() - currentTimeMillis) + " updateContentValues");
            throw th;
        }
    }

    public long a(SQLiteDatabase sQLiteDatabase, ContentValues contentValues, String str, String[] strArr) {
        return sQLiteDatabase.update(b(), contentValues, str, strArr);
    }

    public List<T> a(SQLiteDatabase sQLiteDatabase, String[] strArr, String str, String[] strArr2, String str2, String str3, String str4, String str5) {
        Throwable th;
        Cursor cursor;
        Exception e;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                cursor = sQLiteDatabase.query(b(), strArr, str, strArr2, str2, str3, str4, str5);
                while (!cursor.isClosed() && cursor.moveToNext()) {
                    try {
                        arrayList.add(a(cursor));
                    } catch (Exception e2) {
                        e = e2;
                        d.a(e);
                        a((SQLiteDatabase) null, cursor);
                        return arrayList;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                a((SQLiteDatabase) null, (Cursor) null);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            a((SQLiteDatabase) null, (Cursor) null);
            throw th;
        }
        a((SQLiteDatabase) null, cursor);
        return arrayList;
    }

    public List<T> a(String[] strArr, String str, String[] strArr2, String str2, String str3, String str4, String str5) {
        Cursor cursor;
        Throwable th;
        StringBuilder sb;
        String str6;
        Exception e;
        long currentTimeMillis = System.currentTimeMillis();
        this.f2806a.lock();
        ArrayList arrayList = new ArrayList();
        try {
            this.f2808c.beginTransaction();
            cursor = this.f2808c.query(b(), strArr, str, strArr2, str2, str3, str4, str5);
            while (!cursor.isClosed() && cursor.moveToNext()) {
                try {
                    try {
                        arrayList.add(a(cursor));
                    } catch (Exception e2) {
                        e = e2;
                        d.a(e);
                        a((SQLiteDatabase) null, cursor);
                        this.f2808c.endTransaction();
                        this.f2806a.unlock();
                        str6 = f2805d;
                        sb = new StringBuilder();
                        sb.append(System.currentTimeMillis() - currentTimeMillis);
                        sb.append(" query");
                        d.d(str6, sb.toString());
                        return arrayList;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    a((SQLiteDatabase) null, cursor);
                    this.f2808c.endTransaction();
                    this.f2806a.unlock();
                    d.d(f2805d, (System.currentTimeMillis() - currentTimeMillis) + " query");
                    throw th;
                }
            }
            this.f2808c.setTransactionSuccessful();
            a((SQLiteDatabase) null, cursor);
            this.f2808c.endTransaction();
            this.f2806a.unlock();
            str6 = f2805d;
            sb = new StringBuilder();
        } catch (Exception e3) {
            e = e3;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
            a((SQLiteDatabase) null, cursor);
            this.f2808c.endTransaction();
            this.f2806a.unlock();
            d.d(f2805d, (System.currentTimeMillis() - currentTimeMillis) + " query");
            throw th;
        }
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        sb.append(" query");
        d.d(str6, sb.toString());
        return arrayList;
    }

    public void a(AbstractC0100a aVar) {
        this.f2806a.lock();
        try {
            try {
                this.f2808c.beginTransaction();
                aVar.a(this.f2808c);
                this.f2808c.setTransactionSuccessful();
            } catch (Exception e) {
                d.a(e);
            }
        } finally {
            this.f2808c.endTransaction();
            this.f2806a.unlock();
        }
    }
}
