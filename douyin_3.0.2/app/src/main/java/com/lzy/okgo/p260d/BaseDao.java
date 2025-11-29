package com.lzy.okgo.p260d;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Pair;
import com.lzy.okgo.p262f.OkLogger;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.Lock;

/* renamed from: com.lzy.okgo.d.a */
/* loaded from: classes2.dex */
public abstract class BaseDao<T> {

    /* renamed from: a */
    protected static String f26137a;

    /* renamed from: c */
    protected SQLiteOpenHelper f26139c;

    /* renamed from: b */
    protected Lock f26138b = DBHelper.f26154e;

    /* renamed from: d */
    protected SQLiteDatabase f26140d = m10285b();

    /* compiled from: BaseDao.java */
    /* renamed from: com.lzy.okgo.d.a$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4623a {
        /* renamed from: a */
        void m10272a(SQLiteDatabase sQLiteDatabase);
    }

    /* renamed from: a */
    public abstract T mo10236a(Cursor cursor);

    /* renamed from: c */
    public abstract ContentValues mo10230c(T t);

    /* renamed from: e */
    public abstract String mo10229e();

    /* renamed from: f */
    public abstract void mo10228f();

    public BaseDao(SQLiteOpenHelper sQLiteOpenHelper) {
        f26137a = getClass().getSimpleName();
        this.f26139c = sQLiteOpenHelper;
    }

    /* renamed from: a */
    public SQLiteDatabase m10303a() {
        return this.f26139c.getReadableDatabase();
    }

    /* renamed from: b */
    public SQLiteDatabase m10285b() {
        return this.f26139c.getWritableDatabase();
    }

    /* renamed from: a */
    protected final void m10297a(SQLiteDatabase sQLiteDatabase, Cursor cursor) {
        if (cursor != null && !cursor.isClosed()) {
            cursor.close();
        }
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            sQLiteDatabase.close();
        }
    }

    /* renamed from: a */
    public boolean m10290a(T t) {
        String str;
        if (t == null) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        this.f26138b.lock();
        try {
            this.f26140d.beginTransaction();
            this.f26140d.insert(mo10229e(), null, mo10230c((BaseDao<T>) t));
            this.f26140d.setTransactionSuccessful();
            return true;
        } catch (Exception e) {
            OkLogger.m10135a(e);
            return false;
        } finally {
            this.f26140d.endTransaction();
            this.f26138b.unlock();
            str = f26137a;
            OkLogger.m10137a(str, (System.currentTimeMillis() - currentTimeMillis) + " insertT");
        }
    }

    /* renamed from: a */
    public long m10296a(SQLiteDatabase sQLiteDatabase, T t) {
        return sQLiteDatabase.insert(mo10229e(), null, mo10230c((BaseDao<T>) t));
    }

    /* renamed from: a */
    public boolean m10287a(List<T> list) {
        String str;
        if (list == null) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        this.f26138b.lock();
        try {
            this.f26140d.beginTransaction();
            for (T t : list) {
                this.f26140d.insert(mo10229e(), null, mo10230c((BaseDao<T>) t));
            }
            this.f26140d.setTransactionSuccessful();
            return true;
        } catch (Exception e) {
            OkLogger.m10135a(e);
            return false;
        } finally {
            this.f26140d.endTransaction();
            this.f26138b.unlock();
            str = f26137a;
            OkLogger.m10137a(str, (System.currentTimeMillis() - currentTimeMillis) + " insertList");
        }
    }

    /* renamed from: a */
    public boolean m10293a(SQLiteDatabase sQLiteDatabase, List<T> list) {
        try {
            for (T t : list) {
                sQLiteDatabase.insert(mo10229e(), null, mo10230c((BaseDao<T>) t));
            }
            return true;
        } catch (Exception e) {
            OkLogger.m10135a(e);
            return false;
        }
    }

    /* renamed from: c */
    public boolean m10277c() {
        return m10288a((String) null, (String[]) null);
    }

    /* renamed from: a */
    public long m10300a(SQLiteDatabase sQLiteDatabase) {
        return m10294a(sQLiteDatabase, (String) null, (String[]) null);
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public boolean m10288a(String str, String[] strArr) {
        long currentTimeMillis = System.currentTimeMillis();
        this.f26138b.lock();
        try {
            try {
                this.f26140d.beginTransaction();
                this.f26140d.delete(mo10229e(), str, strArr);
                this.f26140d.setTransactionSuccessful();
                this.f26140d.endTransaction();
                this.f26138b.unlock();
                String str2 = f26137a;
                OkLogger.m10137a(str2, (System.currentTimeMillis() - currentTimeMillis) + " delete");
                return true;
            } catch (Exception e) {
                OkLogger.m10135a(e);
                this.f26140d.endTransaction();
                this.f26138b.unlock();
                String str3 = f26137a;
                OkLogger.m10137a(str3, (System.currentTimeMillis() - currentTimeMillis) + " delete");
                return false;
            }
        } catch (Throwable th) {
            this.f26140d.endTransaction();
            this.f26138b.unlock();
            String str4 = f26137a;
            OkLogger.m10137a(str4, (System.currentTimeMillis() - currentTimeMillis) + " delete");
            throw th;
        }
    }

    /* renamed from: a */
    public long m10294a(SQLiteDatabase sQLiteDatabase, String str, String[] strArr) {
        return sQLiteDatabase.delete(mo10229e(), str, strArr);
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: b */
    public boolean m10278b(List<Pair<String, String[]>> list) {
        long currentTimeMillis = System.currentTimeMillis();
        this.f26138b.lock();
        try {
            try {
                this.f26140d.beginTransaction();
                for (Pair<String, String[]> pair : list) {
                    this.f26140d.delete(mo10229e(), (String) pair.first, (String[]) pair.second);
                }
                this.f26140d.setTransactionSuccessful();
                this.f26140d.endTransaction();
                this.f26138b.unlock();
                String str = f26137a;
                OkLogger.m10137a(str, (System.currentTimeMillis() - currentTimeMillis) + " deleteList");
                return true;
            } catch (Exception e) {
                OkLogger.m10135a(e);
                this.f26140d.endTransaction();
                this.f26138b.unlock();
                String str2 = f26137a;
                OkLogger.m10137a(str2, (System.currentTimeMillis() - currentTimeMillis) + " deleteList");
                return false;
            }
        } catch (Throwable th) {
            this.f26140d.endTransaction();
            this.f26138b.unlock();
            String str3 = f26137a;
            OkLogger.m10137a(str3, (System.currentTimeMillis() - currentTimeMillis) + " deleteList");
            throw th;
        }
    }

    /* renamed from: b */
    public boolean m10280b(T t) {
        String str;
        if (t == null) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        this.f26138b.lock();
        try {
            this.f26140d.beginTransaction();
            this.f26140d.replace(mo10229e(), null, mo10230c((BaseDao<T>) t));
            this.f26140d.setTransactionSuccessful();
            return true;
        } catch (Exception e) {
            OkLogger.m10135a(e);
            return false;
        } finally {
            this.f26140d.endTransaction();
            this.f26138b.unlock();
            str = f26137a;
            OkLogger.m10137a(str, (System.currentTimeMillis() - currentTimeMillis) + " replaceT");
        }
    }

    /* renamed from: b */
    public long m10283b(SQLiteDatabase sQLiteDatabase, T t) {
        return sQLiteDatabase.replace(mo10229e(), null, mo10230c((BaseDao<T>) t));
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public boolean m10302a(ContentValues contentValues) {
        long currentTimeMillis = System.currentTimeMillis();
        this.f26138b.lock();
        try {
            try {
                this.f26140d.beginTransaction();
                this.f26140d.replace(mo10229e(), null, contentValues);
                this.f26140d.setTransactionSuccessful();
                this.f26140d.endTransaction();
                this.f26138b.unlock();
                String str = f26137a;
                OkLogger.m10137a(str, (System.currentTimeMillis() - currentTimeMillis) + " replaceContentValues");
                return true;
            } catch (Exception e) {
                OkLogger.m10135a(e);
                this.f26140d.endTransaction();
                this.f26138b.unlock();
                String str2 = f26137a;
                OkLogger.m10137a(str2, (System.currentTimeMillis() - currentTimeMillis) + " replaceContentValues");
                return false;
            }
        } catch (Throwable th) {
            this.f26140d.endTransaction();
            this.f26138b.unlock();
            String str3 = f26137a;
            OkLogger.m10137a(str3, (System.currentTimeMillis() - currentTimeMillis) + " replaceContentValues");
            throw th;
        }
    }

    /* renamed from: a */
    public long m10299a(SQLiteDatabase sQLiteDatabase, ContentValues contentValues) {
        return sQLiteDatabase.replace(mo10229e(), null, contentValues);
    }

    /* renamed from: c */
    public boolean m10274c(List<T> list) {
        String str;
        if (list == null) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        this.f26138b.lock();
        try {
            this.f26140d.beginTransaction();
            for (T t : list) {
                this.f26140d.replace(mo10229e(), null, mo10230c((BaseDao<T>) t));
            }
            this.f26140d.setTransactionSuccessful();
            return true;
        } catch (Exception e) {
            OkLogger.m10135a(e);
            return false;
        } finally {
            this.f26140d.endTransaction();
            this.f26138b.unlock();
            str = f26137a;
            OkLogger.m10137a(str, (System.currentTimeMillis() - currentTimeMillis) + " replaceList");
        }
    }

    /* renamed from: b */
    public boolean m10281b(SQLiteDatabase sQLiteDatabase, List<T> list) {
        try {
            for (T t : list) {
                sQLiteDatabase.replace(mo10229e(), null, mo10230c((BaseDao<T>) t));
            }
            return true;
        } catch (Exception e) {
            OkLogger.m10135a(e);
            return false;
        }
    }

    /* renamed from: a */
    public boolean m10289a(T t, String str, String[] strArr) {
        String str2;
        if (t == null) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        this.f26138b.lock();
        try {
            this.f26140d.beginTransaction();
            this.f26140d.update(mo10229e(), mo10230c((BaseDao<T>) t), str, strArr);
            this.f26140d.setTransactionSuccessful();
            return true;
        } catch (Exception e) {
            OkLogger.m10135a(e);
            return false;
        } finally {
            this.f26140d.endTransaction();
            this.f26138b.unlock();
            str2 = f26137a;
            OkLogger.m10137a(str2, (System.currentTimeMillis() - currentTimeMillis) + " updateT");
        }
    }

    /* renamed from: a */
    public long m10295a(SQLiteDatabase sQLiteDatabase, T t, String str, String[] strArr) {
        return sQLiteDatabase.update(mo10229e(), mo10230c((BaseDao<T>) t), str, strArr);
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public boolean m10301a(ContentValues contentValues, String str, String[] strArr) {
        long currentTimeMillis = System.currentTimeMillis();
        this.f26138b.lock();
        try {
            try {
                this.f26140d.beginTransaction();
                this.f26140d.update(mo10229e(), contentValues, str, strArr);
                this.f26140d.setTransactionSuccessful();
                this.f26140d.endTransaction();
                this.f26138b.unlock();
                String str2 = f26137a;
                OkLogger.m10137a(str2, (System.currentTimeMillis() - currentTimeMillis) + " updateContentValues");
                return true;
            } catch (Exception e) {
                OkLogger.m10135a(e);
                this.f26140d.endTransaction();
                this.f26138b.unlock();
                String str3 = f26137a;
                OkLogger.m10137a(str3, (System.currentTimeMillis() - currentTimeMillis) + " updateContentValues");
                return false;
            }
        } catch (Throwable th) {
            this.f26140d.endTransaction();
            this.f26138b.unlock();
            String str4 = f26137a;
            OkLogger.m10137a(str4, (System.currentTimeMillis() - currentTimeMillis) + " updateContentValues");
            throw th;
        }
    }

    /* renamed from: a */
    public long m10298a(SQLiteDatabase sQLiteDatabase, ContentValues contentValues, String str, String[] strArr) {
        return sQLiteDatabase.update(mo10229e(), contentValues, str, strArr);
    }

    /* renamed from: b */
    public List<T> m10284b(SQLiteDatabase sQLiteDatabase) {
        return m10282b(sQLiteDatabase, null, null);
    }

    /* renamed from: b */
    public List<T> m10282b(SQLiteDatabase sQLiteDatabase, String str, String[] strArr) {
        return m10292a(sQLiteDatabase, null, str, strArr, null, null, null, null);
    }

    /* renamed from: c */
    public T m10276c(SQLiteDatabase sQLiteDatabase, String str, String[] strArr) {
        List<T> a = m10292a(sQLiteDatabase, null, str, strArr, null, null, null, "1");
        if (a.size() > 0) {
            return a.get(0);
        }
        return null;
    }

    /* renamed from: a */
    public List<T> m10292a(SQLiteDatabase sQLiteDatabase, String[] strArr, String str, String[] strArr2, String str2, String str3, String str4, String str5) {
        Throwable th;
        Cursor cursor;
        Exception e;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                cursor = sQLiteDatabase.query(mo10229e(), strArr, str, strArr2, str2, str3, str4, str5);
                while (!cursor.isClosed() && cursor.moveToNext()) {
                    try {
                        arrayList.add(mo10236a(cursor));
                    } catch (Exception e2) {
                        e = e2;
                        OkLogger.m10135a(e);
                        m10297a((SQLiteDatabase) null, cursor);
                        return arrayList;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                m10297a((SQLiteDatabase) null, (Cursor) null);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            m10297a((SQLiteDatabase) null, (Cursor) null);
            throw th;
        }
        m10297a((SQLiteDatabase) null, cursor);
        return arrayList;
    }

    /* renamed from: d */
    public List<T> m10273d() {
        return m10279b((String) null, (String[]) null);
    }

    /* renamed from: b */
    public List<T> m10279b(String str, String[] strArr) {
        return m10286a(null, str, strArr, null, null, null, null);
    }

    /* renamed from: c */
    public T m10275c(String str, String[] strArr) {
        long currentTimeMillis = System.currentTimeMillis();
        List<T> a = m10286a(null, str, strArr, null, null, null, "1");
        String str2 = f26137a;
        OkLogger.m10137a(str2, (System.currentTimeMillis() - currentTimeMillis) + " queryOne");
        if (a.size() > 0) {
            return a.get(0);
        }
        return null;
    }

    /* renamed from: a */
    public List<T> m10286a(String[] strArr, String str, String[] strArr2, String str2, String str3, String str4, String str5) {
        Cursor cursor;
        Throwable th;
        StringBuilder sb;
        String str6;
        Exception e;
        long currentTimeMillis = System.currentTimeMillis();
        this.f26138b.lock();
        ArrayList arrayList = new ArrayList();
        try {
            this.f26140d.beginTransaction();
            cursor = this.f26140d.query(mo10229e(), strArr, str, strArr2, str2, str3, str4, str5);
            while (!cursor.isClosed() && cursor.moveToNext()) {
                try {
                    try {
                        arrayList.add(mo10236a(cursor));
                    } catch (Exception e2) {
                        e = e2;
                        OkLogger.m10135a(e);
                        m10297a((SQLiteDatabase) null, cursor);
                        this.f26140d.endTransaction();
                        this.f26138b.unlock();
                        str6 = f26137a;
                        sb = new StringBuilder();
                        sb.append(System.currentTimeMillis() - currentTimeMillis);
                        sb.append(" query");
                        OkLogger.m10137a(str6, sb.toString());
                        return arrayList;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    m10297a((SQLiteDatabase) null, cursor);
                    this.f26140d.endTransaction();
                    this.f26138b.unlock();
                    OkLogger.m10137a(f26137a, (System.currentTimeMillis() - currentTimeMillis) + " query");
                    throw th;
                }
            }
            this.f26140d.setTransactionSuccessful();
            m10297a((SQLiteDatabase) null, cursor);
            this.f26140d.endTransaction();
            this.f26138b.unlock();
            str6 = f26137a;
            sb = new StringBuilder();
        } catch (Exception e3) {
            e = e3;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
            m10297a((SQLiteDatabase) null, cursor);
            this.f26140d.endTransaction();
            this.f26138b.unlock();
            OkLogger.m10137a(f26137a, (System.currentTimeMillis() - currentTimeMillis) + " query");
            throw th;
        }
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        sb.append(" query");
        OkLogger.m10137a(str6, sb.toString());
        return arrayList;
    }

    /* renamed from: a */
    public void m10291a(AbstractC4623a aVar) {
        this.f26138b.lock();
        try {
            try {
                this.f26140d.beginTransaction();
                aVar.m10272a(this.f26140d);
                this.f26140d.setTransactionSuccessful();
            } catch (Exception e) {
                OkLogger.m10135a(e);
            }
        } finally {
            this.f26140d.endTransaction();
            this.f26138b.unlock();
        }
    }
}
