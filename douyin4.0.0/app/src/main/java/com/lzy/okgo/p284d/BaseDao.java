package com.lzy.okgo.p284d;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Pair;
import com.lzy.okgo.p286f.OkLogger;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.Lock;

/* renamed from: com.lzy.okgo.d.a */
/* loaded from: classes2.dex */
public abstract class BaseDao<T> {

    /* renamed from: a */
    protected static String f28321a;

    /* renamed from: c */
    protected SQLiteOpenHelper f28323c;

    /* renamed from: b */
    protected Lock f28322b = DBHelper.f28338e;

    /* renamed from: d */
    protected SQLiteDatabase f28324d = m12698b();

    /* compiled from: BaseDao.java */
    /* renamed from: com.lzy.okgo.d.a$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5012a {
        /* renamed from: a */
        void m12685a(SQLiteDatabase sQLiteDatabase);
    }

    /* renamed from: a */
    public abstract T mo12649a(Cursor cursor);

    /* renamed from: c */
    public abstract ContentValues mo12643c(T t);

    /* renamed from: e */
    public abstract String mo12642e();

    /* renamed from: f */
    public abstract void mo12641f();

    public BaseDao(SQLiteOpenHelper sQLiteOpenHelper) {
        f28321a = getClass().getSimpleName();
        this.f28323c = sQLiteOpenHelper;
    }

    /* renamed from: a */
    public SQLiteDatabase m12716a() {
        return this.f28323c.getReadableDatabase();
    }

    /* renamed from: b */
    public SQLiteDatabase m12698b() {
        return this.f28323c.getWritableDatabase();
    }

    /* renamed from: a */
    protected final void m12710a(SQLiteDatabase sQLiteDatabase, Cursor cursor) {
        if (cursor != null && !cursor.isClosed()) {
            cursor.close();
        }
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            sQLiteDatabase.close();
        }
    }

    /* renamed from: a */
    public boolean m12703a(T t) {
        String str;
        if (t == null) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        this.f28322b.lock();
        try {
            this.f28324d.beginTransaction();
            this.f28324d.insert(mo12642e(), null, mo12643c((BaseDao<T>) t));
            this.f28324d.setTransactionSuccessful();
            return true;
        } catch (Exception e) {
            OkLogger.m12547a(e);
            return false;
        } finally {
            this.f28324d.endTransaction();
            this.f28322b.unlock();
            str = f28321a;
            OkLogger.m12549a(str, (System.currentTimeMillis() - currentTimeMillis) + " insertT");
        }
    }

    /* renamed from: a */
    public long m12709a(SQLiteDatabase sQLiteDatabase, T t) {
        return sQLiteDatabase.insert(mo12642e(), null, mo12643c((BaseDao<T>) t));
    }

    /* renamed from: a */
    public boolean m12700a(List<T> list) {
        String str;
        if (list == null) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        this.f28322b.lock();
        try {
            this.f28324d.beginTransaction();
            for (T t : list) {
                this.f28324d.insert(mo12642e(), null, mo12643c((BaseDao<T>) t));
            }
            this.f28324d.setTransactionSuccessful();
            return true;
        } catch (Exception e) {
            OkLogger.m12547a(e);
            return false;
        } finally {
            this.f28324d.endTransaction();
            this.f28322b.unlock();
            str = f28321a;
            OkLogger.m12549a(str, (System.currentTimeMillis() - currentTimeMillis) + " insertList");
        }
    }

    /* renamed from: a */
    public boolean m12706a(SQLiteDatabase sQLiteDatabase, List<T> list) {
        try {
            for (T t : list) {
                sQLiteDatabase.insert(mo12642e(), null, mo12643c((BaseDao<T>) t));
            }
            return true;
        } catch (Exception e) {
            OkLogger.m12547a(e);
            return false;
        }
    }

    /* renamed from: c */
    public boolean m12690c() {
        return m12701a((String) null, (String[]) null);
    }

    /* renamed from: a */
    public long m12713a(SQLiteDatabase sQLiteDatabase) {
        return m12707a(sQLiteDatabase, (String) null, (String[]) null);
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public boolean m12701a(String str, String[] strArr) {
        long currentTimeMillis = System.currentTimeMillis();
        this.f28322b.lock();
        try {
            try {
                this.f28324d.beginTransaction();
                this.f28324d.delete(mo12642e(), str, strArr);
                this.f28324d.setTransactionSuccessful();
                this.f28324d.endTransaction();
                this.f28322b.unlock();
                String str2 = f28321a;
                OkLogger.m12549a(str2, (System.currentTimeMillis() - currentTimeMillis) + " delete");
                return true;
            } catch (Exception e) {
                OkLogger.m12547a(e);
                this.f28324d.endTransaction();
                this.f28322b.unlock();
                String str3 = f28321a;
                OkLogger.m12549a(str3, (System.currentTimeMillis() - currentTimeMillis) + " delete");
                return false;
            }
        } catch (Throwable th) {
            this.f28324d.endTransaction();
            this.f28322b.unlock();
            String str4 = f28321a;
            OkLogger.m12549a(str4, (System.currentTimeMillis() - currentTimeMillis) + " delete");
            throw th;
        }
    }

    /* renamed from: a */
    public long m12707a(SQLiteDatabase sQLiteDatabase, String str, String[] strArr) {
        return sQLiteDatabase.delete(mo12642e(), str, strArr);
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: b */
    public boolean m12691b(List<Pair<String, String[]>> list) {
        long currentTimeMillis = System.currentTimeMillis();
        this.f28322b.lock();
        try {
            try {
                this.f28324d.beginTransaction();
                for (Pair<String, String[]> pair : list) {
                    this.f28324d.delete(mo12642e(), (String) pair.first, (String[]) pair.second);
                }
                this.f28324d.setTransactionSuccessful();
                this.f28324d.endTransaction();
                this.f28322b.unlock();
                String str = f28321a;
                OkLogger.m12549a(str, (System.currentTimeMillis() - currentTimeMillis) + " deleteList");
                return true;
            } catch (Exception e) {
                OkLogger.m12547a(e);
                this.f28324d.endTransaction();
                this.f28322b.unlock();
                String str2 = f28321a;
                OkLogger.m12549a(str2, (System.currentTimeMillis() - currentTimeMillis) + " deleteList");
                return false;
            }
        } catch (Throwable th) {
            this.f28324d.endTransaction();
            this.f28322b.unlock();
            String str3 = f28321a;
            OkLogger.m12549a(str3, (System.currentTimeMillis() - currentTimeMillis) + " deleteList");
            throw th;
        }
    }

    /* renamed from: b */
    public boolean m12693b(T t) {
        String str;
        if (t == null) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        this.f28322b.lock();
        try {
            this.f28324d.beginTransaction();
            this.f28324d.replace(mo12642e(), null, mo12643c((BaseDao<T>) t));
            this.f28324d.setTransactionSuccessful();
            return true;
        } catch (Exception e) {
            OkLogger.m12547a(e);
            return false;
        } finally {
            this.f28324d.endTransaction();
            this.f28322b.unlock();
            str = f28321a;
            OkLogger.m12549a(str, (System.currentTimeMillis() - currentTimeMillis) + " replaceT");
        }
    }

    /* renamed from: b */
    public long m12696b(SQLiteDatabase sQLiteDatabase, T t) {
        return sQLiteDatabase.replace(mo12642e(), null, mo12643c((BaseDao<T>) t));
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public boolean m12715a(ContentValues contentValues) {
        long currentTimeMillis = System.currentTimeMillis();
        this.f28322b.lock();
        try {
            try {
                this.f28324d.beginTransaction();
                this.f28324d.replace(mo12642e(), null, contentValues);
                this.f28324d.setTransactionSuccessful();
                this.f28324d.endTransaction();
                this.f28322b.unlock();
                String str = f28321a;
                OkLogger.m12549a(str, (System.currentTimeMillis() - currentTimeMillis) + " replaceContentValues");
                return true;
            } catch (Exception e) {
                OkLogger.m12547a(e);
                this.f28324d.endTransaction();
                this.f28322b.unlock();
                String str2 = f28321a;
                OkLogger.m12549a(str2, (System.currentTimeMillis() - currentTimeMillis) + " replaceContentValues");
                return false;
            }
        } catch (Throwable th) {
            this.f28324d.endTransaction();
            this.f28322b.unlock();
            String str3 = f28321a;
            OkLogger.m12549a(str3, (System.currentTimeMillis() - currentTimeMillis) + " replaceContentValues");
            throw th;
        }
    }

    /* renamed from: a */
    public long m12712a(SQLiteDatabase sQLiteDatabase, ContentValues contentValues) {
        return sQLiteDatabase.replace(mo12642e(), null, contentValues);
    }

    /* renamed from: c */
    public boolean m12687c(List<T> list) {
        String str;
        if (list == null) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        this.f28322b.lock();
        try {
            this.f28324d.beginTransaction();
            for (T t : list) {
                this.f28324d.replace(mo12642e(), null, mo12643c((BaseDao<T>) t));
            }
            this.f28324d.setTransactionSuccessful();
            return true;
        } catch (Exception e) {
            OkLogger.m12547a(e);
            return false;
        } finally {
            this.f28324d.endTransaction();
            this.f28322b.unlock();
            str = f28321a;
            OkLogger.m12549a(str, (System.currentTimeMillis() - currentTimeMillis) + " replaceList");
        }
    }

    /* renamed from: b */
    public boolean m12694b(SQLiteDatabase sQLiteDatabase, List<T> list) {
        try {
            for (T t : list) {
                sQLiteDatabase.replace(mo12642e(), null, mo12643c((BaseDao<T>) t));
            }
            return true;
        } catch (Exception e) {
            OkLogger.m12547a(e);
            return false;
        }
    }

    /* renamed from: a */
    public boolean m12702a(T t, String str, String[] strArr) {
        String str2;
        if (t == null) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        this.f28322b.lock();
        try {
            this.f28324d.beginTransaction();
            this.f28324d.update(mo12642e(), mo12643c((BaseDao<T>) t), str, strArr);
            this.f28324d.setTransactionSuccessful();
            return true;
        } catch (Exception e) {
            OkLogger.m12547a(e);
            return false;
        } finally {
            this.f28324d.endTransaction();
            this.f28322b.unlock();
            str2 = f28321a;
            OkLogger.m12549a(str2, (System.currentTimeMillis() - currentTimeMillis) + " updateT");
        }
    }

    /* renamed from: a */
    public long m12708a(SQLiteDatabase sQLiteDatabase, T t, String str, String[] strArr) {
        return sQLiteDatabase.update(mo12642e(), mo12643c((BaseDao<T>) t), str, strArr);
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public boolean m12714a(ContentValues contentValues, String str, String[] strArr) {
        long currentTimeMillis = System.currentTimeMillis();
        this.f28322b.lock();
        try {
            try {
                this.f28324d.beginTransaction();
                this.f28324d.update(mo12642e(), contentValues, str, strArr);
                this.f28324d.setTransactionSuccessful();
                this.f28324d.endTransaction();
                this.f28322b.unlock();
                String str2 = f28321a;
                OkLogger.m12549a(str2, (System.currentTimeMillis() - currentTimeMillis) + " updateContentValues");
                return true;
            } catch (Exception e) {
                OkLogger.m12547a(e);
                this.f28324d.endTransaction();
                this.f28322b.unlock();
                String str3 = f28321a;
                OkLogger.m12549a(str3, (System.currentTimeMillis() - currentTimeMillis) + " updateContentValues");
                return false;
            }
        } catch (Throwable th) {
            this.f28324d.endTransaction();
            this.f28322b.unlock();
            String str4 = f28321a;
            OkLogger.m12549a(str4, (System.currentTimeMillis() - currentTimeMillis) + " updateContentValues");
            throw th;
        }
    }

    /* renamed from: a */
    public long m12711a(SQLiteDatabase sQLiteDatabase, ContentValues contentValues, String str, String[] strArr) {
        return sQLiteDatabase.update(mo12642e(), contentValues, str, strArr);
    }

    /* renamed from: b */
    public List<T> m12697b(SQLiteDatabase sQLiteDatabase) {
        return m12695b(sQLiteDatabase, null, null);
    }

    /* renamed from: b */
    public List<T> m12695b(SQLiteDatabase sQLiteDatabase, String str, String[] strArr) {
        return m12705a(sQLiteDatabase, null, str, strArr, null, null, null, null);
    }

    /* renamed from: c */
    public T m12689c(SQLiteDatabase sQLiteDatabase, String str, String[] strArr) {
        List<T> a = m12705a(sQLiteDatabase, null, str, strArr, null, null, null, "1");
        if (a.size() > 0) {
            return a.get(0);
        }
        return null;
    }

    /* renamed from: a */
    public List<T> m12705a(SQLiteDatabase sQLiteDatabase, String[] strArr, String str, String[] strArr2, String str2, String str3, String str4, String str5) {
        Throwable th;
        Cursor cursor;
        Exception e;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                cursor = sQLiteDatabase.query(mo12642e(), strArr, str, strArr2, str2, str3, str4, str5);
                while (!cursor.isClosed() && cursor.moveToNext()) {
                    try {
                        arrayList.add(mo12649a(cursor));
                    } catch (Exception e2) {
                        e = e2;
                        OkLogger.m12547a(e);
                        m12710a((SQLiteDatabase) null, cursor);
                        return arrayList;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                m12710a((SQLiteDatabase) null, (Cursor) null);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            m12710a((SQLiteDatabase) null, (Cursor) null);
            throw th;
        }
        m12710a((SQLiteDatabase) null, cursor);
        return arrayList;
    }

    /* renamed from: d */
    public List<T> m12686d() {
        return m12692b((String) null, (String[]) null);
    }

    /* renamed from: b */
    public List<T> m12692b(String str, String[] strArr) {
        return m12699a(null, str, strArr, null, null, null, null);
    }

    /* renamed from: c */
    public T m12688c(String str, String[] strArr) {
        long currentTimeMillis = System.currentTimeMillis();
        List<T> a = m12699a(null, str, strArr, null, null, null, "1");
        String str2 = f28321a;
        OkLogger.m12549a(str2, (System.currentTimeMillis() - currentTimeMillis) + " queryOne");
        if (a.size() > 0) {
            return a.get(0);
        }
        return null;
    }

    /* renamed from: a */
    public List<T> m12699a(String[] strArr, String str, String[] strArr2, String str2, String str3, String str4, String str5) {
        Cursor cursor;
        Throwable th;
        StringBuilder sb;
        String str6;
        Exception e;
        long currentTimeMillis = System.currentTimeMillis();
        this.f28322b.lock();
        ArrayList arrayList = new ArrayList();
        try {
            this.f28324d.beginTransaction();
            cursor = this.f28324d.query(mo12642e(), strArr, str, strArr2, str2, str3, str4, str5);
            while (!cursor.isClosed() && cursor.moveToNext()) {
                try {
                    try {
                        arrayList.add(mo12649a(cursor));
                    } catch (Exception e2) {
                        e = e2;
                        OkLogger.m12547a(e);
                        m12710a((SQLiteDatabase) null, cursor);
                        this.f28324d.endTransaction();
                        this.f28322b.unlock();
                        str6 = f28321a;
                        sb = new StringBuilder();
                        sb.append(System.currentTimeMillis() - currentTimeMillis);
                        sb.append(" query");
                        OkLogger.m12549a(str6, sb.toString());
                        return arrayList;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    m12710a((SQLiteDatabase) null, cursor);
                    this.f28324d.endTransaction();
                    this.f28322b.unlock();
                    OkLogger.m12549a(f28321a, (System.currentTimeMillis() - currentTimeMillis) + " query");
                    throw th;
                }
            }
            this.f28324d.setTransactionSuccessful();
            m12710a((SQLiteDatabase) null, cursor);
            this.f28324d.endTransaction();
            this.f28322b.unlock();
            str6 = f28321a;
            sb = new StringBuilder();
        } catch (Exception e3) {
            e = e3;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
            m12710a((SQLiteDatabase) null, cursor);
            this.f28324d.endTransaction();
            this.f28322b.unlock();
            OkLogger.m12549a(f28321a, (System.currentTimeMillis() - currentTimeMillis) + " query");
            throw th;
        }
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        sb.append(" query");
        OkLogger.m12549a(str6, sb.toString());
        return arrayList;
    }

    /* renamed from: a */
    public void m12704a(AbstractC5012a aVar) {
        this.f28322b.lock();
        try {
            try {
                this.f28324d.beginTransaction();
                aVar.m12685a(this.f28324d);
                this.f28324d.setTransactionSuccessful();
            } catch (Exception e) {
                OkLogger.m12547a(e);
            }
        } finally {
            this.f28324d.endTransaction();
            this.f28322b.unlock();
        }
    }
}
