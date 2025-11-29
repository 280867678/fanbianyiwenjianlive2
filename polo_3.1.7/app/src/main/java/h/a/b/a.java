package h.a.b;

import android.database.CrossProcessCursor;
import android.database.Cursor;
import android.database.CursorWindow;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import h.a.b.h.c;
import h.a.b.i.b;
import h.a.b.j.e;
import h.a.b.k.f;
import java.util.List;
import org.greenrobot.greendao.DaoException;

/* compiled from: AbstractDao.java */
/* loaded from: classes2.dex */
public abstract class a<T, K> {

    /* renamed from: a  reason: collision with root package name */
    public final h.a.b.j.a f14708a;

    /* renamed from: b  reason: collision with root package name */
    public final h.a.b.h.a f14709b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f14710c;

    /* renamed from: d  reason: collision with root package name */
    public final h.a.b.i.a<K, T> f14711d;

    /* renamed from: e  reason: collision with root package name */
    public final b<T> f14712e;

    /* renamed from: f  reason: collision with root package name */
    public final e f14713f;

    /* renamed from: g  reason: collision with root package name */
    public final int f14714g;

    public a(h.a.b.j.a aVar, c cVar) {
        this.f14708a = aVar;
        this.f14709b = aVar.f14732b;
        this.f14710c = this.f14709b.b() instanceof SQLiteDatabase;
        this.f14711d = (h.a.b.i.a<K, T>) aVar.a();
        h.a.b.i.a<K, T> aVar2 = this.f14711d;
        if (aVar2 instanceof b) {
            this.f14712e = (b) aVar2;
        } else {
            this.f14712e = null;
        }
        this.f14713f = aVar.j;
        f fVar = aVar.f14738h;
        this.f14714g = fVar != null ? fVar.f14719a : -1;
    }

    public abstract T a(Cursor cursor, int i2);

    public abstract K a(T t, long j);

    public List<T> a(Cursor cursor) {
        try {
            return b(cursor);
        } finally {
            cursor.close();
        }
    }

    public abstract void a(SQLiteStatement sQLiteStatement, T t);

    public abstract void a(c cVar, T t);

    public void a(T t) {
    }

    public abstract K b(Cursor cursor, int i2);

    public String[] b() {
        return this.f14708a.f14735e;
    }

    public final CursorWindow c(Cursor cursor) {
        this.f14711d.unlock();
        try {
            return cursor.moveToNext() ? ((CrossProcessCursor) cursor).getWindow() : null;
        } finally {
            this.f14711d.lock();
        }
    }

    public abstract K d(T t);

    public f[] d() {
        return this.f14708a.f14734d;
    }

    public String e() {
        return this.f14708a.f14733c;
    }

    public f<T> f() {
        return f.a(this);
    }

    public abstract boolean f(T t);

    public long g(T t) {
        return a((a<T, K>) t, this.f14713f.b(), true);
    }

    public void h(T t) {
        if (f(t)) {
            i(t);
        } else {
            g(t);
        }
    }

    public void i(T t) {
        a();
        c c2 = this.f14713f.c();
        if (this.f14709b.d()) {
            synchronized (c2) {
                if (this.f14710c) {
                    a((a<T, K>) t, (SQLiteStatement) c2.b(), true);
                } else {
                    b(t, c2, true);
                }
            }
            return;
        }
        this.f14709b.a();
        try {
            synchronized (c2) {
                b(t, c2, true);
            }
            this.f14709b.c();
        } finally {
            this.f14709b.e();
        }
    }

    public final long b(T t, c cVar) {
        synchronized (cVar) {
            if (this.f14710c) {
                SQLiteStatement sQLiteStatement = (SQLiteStatement) cVar.b();
                a(sQLiteStatement, (SQLiteStatement) t);
                return sQLiteStatement.executeInsert();
            }
            a(cVar, (c) t);
            return cVar.c();
        }
    }

    public K e(T t) {
        K d2 = d(t);
        if (d2 != null) {
            return d2;
        }
        if (t == null) {
            throw new NullPointerException("Entity may not be null");
        }
        throw new DaoException("Entity has no key");
    }

    public final long a(T t, c cVar, boolean z) {
        long j;
        if (this.f14709b.d()) {
            j = b((a<T, K>) t, cVar);
        } else {
            this.f14709b.a();
            try {
                j = b((a<T, K>) t, cVar);
                this.f14709b.c();
            } finally {
                this.f14709b.e();
            }
        }
        if (z) {
            a((a<T, K>) t, j, true);
        }
        return j;
    }

    public void c(K k) {
        a();
        c a2 = this.f14713f.a();
        if (this.f14709b.d()) {
            synchronized (a2) {
                a((a<T, K>) k, a2);
            }
        } else {
            this.f14709b.a();
            try {
                synchronized (a2) {
                    a((a<T, K>) k, a2);
                }
                this.f14709b.c();
            } finally {
                this.f14709b.e();
            }
        }
        h.a.b.i.a<K, T> aVar = this.f14711d;
        if (aVar != null) {
            aVar.remove(k);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List<T> b(android.database.Cursor r7) {
        /*
            r6 = this;
            int r0 = r7.getCount()
            if (r0 != 0) goto L_0x000c
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            return r7
        L_0x000c:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            r2 = 0
            boolean r3 = r7 instanceof android.database.CrossProcessCursor
            r4 = 0
            if (r3 == 0) goto L_0x004d
            r2 = r7
            android.database.CrossProcessCursor r2 = (android.database.CrossProcessCursor) r2
            android.database.CursorWindow r2 = r2.getWindow()
            if (r2 == 0) goto L_0x004d
            int r3 = r2.getNumRows()
            if (r3 != r0) goto L_0x002d
            h.a.b.j.b r7 = new h.a.b.j.b
            r7.<init>(r2)
            r3 = 1
            goto L_0x004e
        L_0x002d:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = "Window vs. result size: "
            r3.append(r5)
            int r5 = r2.getNumRows()
            r3.append(r5)
            java.lang.String r5 = "/"
            r3.append(r5)
            r3.append(r0)
            java.lang.String r3 = r3.toString()
            h.a.b.d.a(r3)
        L_0x004d:
            r3 = 0
        L_0x004e:
            boolean r5 = r7.moveToFirst()
            if (r5 == 0) goto L_0x008a
            h.a.b.i.a<K, T> r5 = r6.f14711d
            if (r5 == 0) goto L_0x0060
            r5.lock()
            h.a.b.i.a<K, T> r5 = r6.f14711d
            r5.a(r0)
        L_0x0060:
            if (r3 != 0) goto L_0x006c
            if (r2 == 0) goto L_0x006c
            h.a.b.i.a<K, T> r0 = r6.f14711d     // Catch: all -> 0x0081
            if (r0 == 0) goto L_0x006c
            r6.a(r7, r2, r1)     // Catch: all -> 0x0081
            goto L_0x0079
        L_0x006c:
            java.lang.Object r0 = r6.a(r7, r4, r4)     // Catch: all -> 0x0081
            r1.add(r0)     // Catch: all -> 0x0081
            boolean r0 = r7.moveToNext()     // Catch: all -> 0x0081
            if (r0 != 0) goto L_0x006c
        L_0x0079:
            h.a.b.i.a<K, T> r7 = r6.f14711d
            if (r7 == 0) goto L_0x008a
            r7.unlock()
            goto L_0x008a
        L_0x0081:
            r7 = move-exception
            h.a.b.i.a<K, T> r0 = r6.f14711d
            if (r0 == 0) goto L_0x0089
            r0.unlock()
        L_0x0089:
            throw r7
        L_0x008a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: h.a.b.a.b(android.database.Cursor):java.util.List");
    }

    public void a(T t, long j, boolean z) {
        if (j != -1) {
            a((a<T, K>) a((a<T, K>) t, j), (K) t, z);
        } else {
            d.b("Could not insert row (executeInsert returned -1)");
        }
    }

    public final void a(Cursor cursor, CursorWindow cursorWindow, List<T> list) {
        int startPosition = cursorWindow.getStartPosition() + cursorWindow.getNumRows();
        int i2 = 0;
        while (true) {
            list.add(a(cursor, 0, false));
            int i3 = i2 + 1;
            if (i3 >= startPosition) {
                CursorWindow c2 = c(cursor);
                if (c2 != null) {
                    startPosition = c2.getStartPosition() + c2.getNumRows();
                } else {
                    return;
                }
            } else if (!cursor.moveToNext()) {
                return;
            }
            i2 = i3 + 1;
        }
    }

    public final T a(Cursor cursor, int i2, boolean z) {
        if (this.f14712e != null) {
            if (i2 != 0 && cursor.isNull(this.f14714g + i2)) {
                return null;
            }
            long j = cursor.getLong(this.f14714g + i2);
            b<T> bVar = this.f14712e;
            T a2 = z ? bVar.a(j) : bVar.b(j);
            if (a2 != null) {
                return a2;
            }
            T a3 = a(cursor, i2);
            a((a<T, K>) a3);
            if (z) {
                this.f14712e.a(j, (long) a3);
            } else {
                this.f14712e.b(j, (long) a3);
            }
            return a3;
        } else if (this.f14711d != null) {
            K b2 = b(cursor, i2);
            if (i2 != 0 && b2 == null) {
                return null;
            }
            h.a.b.i.a<K, T> aVar = this.f14711d;
            T a4 = z ? aVar.get(b2) : aVar.a((h.a.b.i.a<K, T>) b2);
            if (a4 != null) {
                return a4;
            }
            T a5 = a(cursor, i2);
            a((a<T, K>) b2, (K) a5, z);
            return a5;
        } else if (i2 != 0 && b(cursor, i2) == null) {
            return null;
        } else {
            T a6 = a(cursor, i2);
            a((a<T, K>) a6);
            return a6;
        }
    }

    public h.a.b.h.a c() {
        return this.f14709b;
    }

    public void b(T t) {
        a();
        c((a<T, K>) e(t));
    }

    public void b(T t, c cVar, boolean z) {
        a(cVar, (c) t);
        int length = this.f14708a.f14735e.length + 1;
        K d2 = d(t);
        if (d2 instanceof Long) {
            cVar.a(length, ((Long) d2).longValue());
        } else if (d2 != null) {
            cVar.a(length, d2.toString());
        } else {
            throw new DaoException("Cannot update entity without key - was it inserted before?");
        }
        cVar.execute();
        a((a<T, K>) d2, (K) t, z);
    }

    public final void a(K k, c cVar) {
        if (k instanceof Long) {
            cVar.a(1, ((Long) k).longValue());
        } else if (k != null) {
            cVar.a(1, k.toString());
        } else {
            throw new DaoException("Cannot delete entity, key is null");
        }
        cVar.execute();
    }

    public void a(T t, SQLiteStatement sQLiteStatement, boolean z) {
        a(sQLiteStatement, (SQLiteStatement) t);
        int length = this.f14708a.f14735e.length + 1;
        K d2 = d(t);
        if (d2 instanceof Long) {
            sQLiteStatement.bindLong(length, ((Long) d2).longValue());
        } else if (d2 != null) {
            sQLiteStatement.bindString(length, d2.toString());
        } else {
            throw new DaoException("Cannot update entity without key - was it inserted before?");
        }
        sQLiteStatement.execute();
        a((a<T, K>) d2, (K) t, z);
    }

    public final void a(K k, T t, boolean z) {
        a((a<T, K>) t);
        h.a.b.i.a<K, T> aVar = this.f14711d;
        if (aVar != null && k != null) {
            if (z) {
                aVar.put(k, t);
            } else {
                aVar.a(k, t);
            }
        }
    }

    public void a() {
        if (this.f14708a.f14736f.length != 1) {
            throw new DaoException(this + " (" + this.f14708a.f14733c + ") does not have a single-column primary key");
        }
    }
}
