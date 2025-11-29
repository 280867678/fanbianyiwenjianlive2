package org1.greenrobot.p528b;

import android.database.CrossProcessCursor;
import android.database.Cursor;
import android.database.CursorWindow;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import java.util.List;
import org.greenrobot.greendao.DaoException;
import org1.greenrobot.p528b.p530h.Database;
import org1.greenrobot.p528b.p530h.DatabaseStatement;
import org1.greenrobot.p528b.p531i.IdentityScope;
import org1.greenrobot.p528b.p531i.IdentityScopeLong;
import org1.greenrobot.p528b.p532j.DaoConfig;
import org1.greenrobot.p528b.p532j.TableStatements;
import org1.greenrobot.p528b.p533k.QueryBuilder;

/* renamed from: h.a.b.a */
/* loaded from: classes2.dex */
public abstract class AbstractDao<T, K> {

    /* renamed from: a */
    public final DaoConfig f21004a;

    /* renamed from: b */
    public final Database f21005b;

    /* renamed from: c */
    public final boolean f21006c;

    /* renamed from: d */
    public final IdentityScope<K, T> f21007d;

    /* renamed from: e */
    public final IdentityScopeLong<T> f21008e;

    /* renamed from: f */
    public final TableStatements f21009f;

    /* renamed from: g */
    public final int f21010g;

    public AbstractDao(DaoConfig aVar, AbstractDaoSession cVar) {
        this.f21004a = aVar;
        this.f21005b = aVar.f21028b;
        this.f21006c = this.f21005b.mo226b() instanceof SQLiteDatabase;
        this.f21007d = (IdentityScope<K, T>) aVar.m204a();
        IdentityScope<K, T> aVar2 = this.f21007d;
        if (aVar2 instanceof IdentityScopeLong) {
            this.f21008e = (IdentityScopeLong) aVar2;
        } else {
            this.f21008e = null;
        }
        this.f21009f = aVar.f21036j;
        Property fVar = aVar.f21034h;
        this.f21010g = fVar != null ? fVar.f21015a : -1;
    }

    /* renamed from: a */
    public abstract T mo270a(Cursor cursor, int i);

    /* renamed from: a */
    public abstract K mo264a(T t, long j);

    /* renamed from: a */
    public List<T> m271a(Cursor cursor) {
        try {
            return m257b(cursor);
        } finally {
            cursor.close();
        }
    }

    /* renamed from: a */
    public abstract void mo267a(SQLiteStatement sQLiteStatement, T t);

    /* renamed from: a */
    public abstract void mo266a(DatabaseStatement cVar, T t);

    /* renamed from: a */
    public void m265a(T t) {
    }

    /* renamed from: b */
    public abstract K mo256b(Cursor cursor, int i);

    /* renamed from: b */
    public String[] m258b() {
        return this.f21004a.f21031e;
    }

    /* renamed from: c */
    public final CursorWindow m251c(Cursor cursor) {
        this.f21007d.unlock();
        try {
            return cursor.moveToNext() ? ((CrossProcessCursor) cursor).getWindow() : null;
        } finally {
            this.f21007d.lock();
        }
    }

    /* renamed from: d */
    public abstract K mo248d(T t);

    /* renamed from: d */
    public Property[] m249d() {
        return this.f21004a.f21030d;
    }

    /* renamed from: e */
    public String m247e() {
        return this.f21004a.f21029c;
    }

    /* renamed from: f */
    public QueryBuilder<T> m245f() {
        return QueryBuilder.m173a(this);
    }

    /* renamed from: f */
    public abstract boolean mo244f(T t);

    /* renamed from: g */
    public long m243g(T t) {
        return m260a((AbstractDao<T, K>) t, this.f21009f.m183b(), true);
    }

    /* renamed from: h */
    public void m242h(T t) {
        if (mo244f(t)) {
            m241i(t);
        } else {
            m243g(t);
        }
    }

    /* renamed from: i */
    public void m241i(T t) {
        m272a();
        DatabaseStatement c = this.f21009f.m182c();
        if (this.f21005b.mo223d()) {
            synchronized (c) {
                if (this.f21006c) {
                    m262a((AbstractDao<T, K>) t, (SQLiteStatement) c.mo218b(), true);
                } else {
                    m253b(t, c, true);
                }
            }
            return;
        }
        this.f21005b.mo229a();
        try {
            synchronized (c) {
                m253b(t, c, true);
            }
            this.f21005b.mo224c();
        } finally {
            this.f21005b.mo222e();
        }
    }

    /* renamed from: b */
    public final long m254b(T t, DatabaseStatement cVar) {
        synchronized (cVar) {
            if (this.f21006c) {
                SQLiteStatement sQLiteStatement = (SQLiteStatement) cVar.mo218b();
                mo267a(sQLiteStatement, (SQLiteStatement) t);
                return sQLiteStatement.executeInsert();
            }
            mo266a(cVar, (DatabaseStatement) t);
            return cVar.mo217c();
        }
    }

    /* renamed from: e */
    public K m246e(T t) {
        K d = mo248d(t);
        if (d != null) {
            return d;
        }
        if (t == null) {
            throw new NullPointerException("Entity may not be null");
        }
        throw new DaoException("Entity has no key");
    }

    /* renamed from: a */
    public final long m260a(T t, DatabaseStatement cVar, boolean z) {
        long j;
        if (this.f21005b.mo223d()) {
            j = m254b((AbstractDao<T, K>) t, cVar);
        } else {
            this.f21005b.mo229a();
            try {
                j = m254b((AbstractDao<T, K>) t, cVar);
                this.f21005b.mo224c();
            } finally {
                this.f21005b.mo222e();
            }
        }
        if (z) {
            m263a((AbstractDao<T, K>) t, j, true);
        }
        return j;
    }

    /* renamed from: c */
    public void m250c(K k) {
        m272a();
        DatabaseStatement a = this.f21009f.m184a();
        if (this.f21005b.mo223d()) {
            synchronized (a) {
                m261a((AbstractDao<T, K>) k, a);
            }
        } else {
            this.f21005b.mo229a();
            try {
                synchronized (a) {
                    m261a((AbstractDao<T, K>) k, a);
                }
                this.f21005b.mo224c();
            } finally {
                this.f21005b.mo222e();
            }
        }
        IdentityScope<K, T> aVar = this.f21007d;
        if (aVar != null) {
            aVar.remove(k);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007d  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List<T> m257b(android.database.Cursor r7) {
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
            p522h.p523a.p528b.DaoLog.m238a(r3)
        L_0x004d:
            r3 = 0
        L_0x004e:
            boolean r5 = r7.moveToFirst()
            if (r5 == 0) goto L_0x008a
            h.a.b.i.a<K, T> r5 = r6.f21007d
            if (r5 == 0) goto L_0x0060
            r5.lock()
            h.a.b.i.a<K, T> r5 = r6.f21007d
            r5.mo207a(r0)
        L_0x0060:
            if (r3 != 0) goto L_0x006c
            if (r2 == 0) goto L_0x006c
            h.a.b.i.a<K, T> r0 = r6.f21007d     // Catch: all -> 0x0081
            if (r0 == 0) goto L_0x006c
            r6.m268a(r7, r2, r1)     // Catch: all -> 0x0081
            goto L_0x0079
        L_0x006c:
            java.lang.Object r0 = r6.m269a(r7, r4, r4)     // Catch: all -> 0x0081
            r1.add(r0)     // Catch: all -> 0x0081
            boolean r0 = r7.moveToNext()     // Catch: all -> 0x0081
            if (r0 != 0) goto L_0x006c
        L_0x0079:
            h.a.b.i.a<K, T> r7 = r6.f21007d
            if (r7 == 0) goto L_0x008a
            r7.unlock()
            goto L_0x008a
        L_0x0081:
            r7 = move-exception
            h.a.b.i.a<K, T> r0 = r6.f21007d
            if (r0 == 0) goto L_0x0089
            r0.unlock()
        L_0x0089:
            throw r7
        L_0x008a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p522h.p523a.p528b.AbstractDao.m257b(android.database.Cursor):java.util.List");
    }

    /* renamed from: a */
    public void m263a(T t, long j, boolean z) {
        if (j != -1) {
            m259a((AbstractDao<T, K>) mo264a((AbstractDao<T, K>) t, j), (K) t, z);
        } else {
            DaoLog.m236b("Could not insert row (executeInsert returned -1)");
        }
    }

    /* renamed from: a */
    public final void m268a(Cursor cursor, CursorWindow cursorWindow, List<T> list) {
        int startPosition = cursorWindow.getStartPosition() + cursorWindow.getNumRows();
        int i = 0;
        while (true) {
            list.add(m269a(cursor, 0, false));
            int i2 = i + 1;
            if (i2 >= startPosition) {
                CursorWindow c = m251c(cursor);
                if (c != null) {
                    startPosition = c.getStartPosition() + c.getNumRows();
                } else {
                    return;
                }
            } else if (!cursor.moveToNext()) {
                return;
            }
            i = i2 + 1;
        }
    }

    /* renamed from: a */
    public final T m269a(Cursor cursor, int i, boolean z) {
        if (this.f21008e != null) {
            if (i != 0 && cursor.isNull(this.f21010g + i)) {
                return null;
            }
            long j = cursor.getLong(this.f21010g + i);
            IdentityScopeLong<T> bVar = this.f21008e;
            T a = z ? bVar.m216a(j) : bVar.m212b(j);
            if (a != null) {
                return a;
            }
            T a2 = mo270a(cursor, i);
            m265a((AbstractDao<T, K>) a2);
            if (z) {
                this.f21008e.m215a(j, (long) a2);
            } else {
                this.f21008e.m211b(j, (long) a2);
            }
            return a2;
        } else if (this.f21007d != null) {
            K b = mo256b(cursor, i);
            if (i != 0 && b == null) {
                return null;
            }
            IdentityScope<K, T> aVar = this.f21007d;
            T a3 = z ? aVar.get(b) : aVar.mo206a((IdentityScope<K, T>) b);
            if (a3 != null) {
                return a3;
            }
            T a4 = mo270a(cursor, i);
            m259a((AbstractDao<T, K>) b, (K) a4, z);
            return a4;
        } else if (i != 0 && mo256b(cursor, i) == null) {
            return null;
        } else {
            T a5 = mo270a(cursor, i);
            m265a((AbstractDao<T, K>) a5);
            return a5;
        }
    }

    /* renamed from: c */
    public Database m252c() {
        return this.f21005b;
    }

    /* renamed from: b */
    public void m255b(T t) {
        m272a();
        m250c((AbstractDao<T, K>) m246e(t));
    }

    /* renamed from: b */
    public void m253b(T t, DatabaseStatement cVar, boolean z) {
        mo266a(cVar, (DatabaseStatement) t);
        int length = this.f21004a.f21031e.length + 1;
        K d = mo248d(t);
        if (d instanceof Long) {
            cVar.mo220a(length, ((Long) d).longValue());
        } else if (d != null) {
            cVar.mo219a(length, d.toString());
        } else {
            throw new DaoException("Cannot update entity without key - was it inserted before?");
        }
        cVar.execute();
        m259a((AbstractDao<T, K>) d, (K) t, z);
    }

    /* renamed from: a */
    public final void m261a(K k, DatabaseStatement cVar) {
        if (k instanceof Long) {
            cVar.mo220a(1, ((Long) k).longValue());
        } else if (k != null) {
            cVar.mo219a(1, k.toString());
        } else {
            throw new DaoException("Cannot delete entity, key is null");
        }
        cVar.execute();
    }

    /* renamed from: a */
    public void m262a(T t, SQLiteStatement sQLiteStatement, boolean z) {
        mo267a(sQLiteStatement, (SQLiteStatement) t);
        int length = this.f21004a.f21031e.length + 1;
        K d = mo248d(t);
        if (d instanceof Long) {
            sQLiteStatement.bindLong(length, ((Long) d).longValue());
        } else if (d != null) {
            sQLiteStatement.bindString(length, d.toString());
        } else {
            throw new DaoException("Cannot update entity without key - was it inserted before?");
        }
        sQLiteStatement.execute();
        m259a((AbstractDao<T, K>) d, (K) t, z);
    }

    /* renamed from: a */
    public final void m259a(K k, T t, boolean z) {
        m265a((AbstractDao<T, K>) t);
        IdentityScope<K, T> aVar = this.f21007d;
        if (aVar != null && k != null) {
            if (z) {
                aVar.put(k, t);
            } else {
                aVar.mo205a(k, t);
            }
        }
    }

    /* renamed from: a */
    public void m272a() {
        if (this.f21004a.f21032f.length != 1) {
            throw new DaoException(this + " (" + this.f21004a.f21029c + ") does not have a single-column primary key");
        }
    }
}
