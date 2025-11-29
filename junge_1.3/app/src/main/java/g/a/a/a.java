package g.a.a;

import android.database.CrossProcessCursor;
import android.database.Cursor;
import android.database.CursorWindow;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.util.Log;
import g.a.a.h.c;
import g.a.a.i.b;
import g.a.a.j.d;
import g.a.a.j.e;
import g.a.a.k.f;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import rx.schedulers.Schedulers;

/* loaded from: classes.dex */
public abstract class a<T, K> {
    public final g.a.a.j.a config;
    public final g.a.a.h.a db;
    public final g.a.a.i.a<K, T> identityScope;
    public final b<T> identityScopeLong;
    public final boolean isStandardSQLite;
    public final int pkOrdinal;
    private volatile g.a.a.l.b<T, K> rxDao;
    private volatile g.a.a.l.b<T, K> rxDaoPlain;
    public final c session;
    public final e statements;

    public a(g.a.a.j.a aVar) {
        this(aVar, null);
    }

    public a(g.a.a.j.a aVar, c cVar) {
        this.config = aVar;
        this.session = cVar;
        g.a.a.h.a aVar2 = aVar.f3505b;
        this.db = aVar2;
        this.isStandardSQLite = aVar2.h() instanceof SQLiteDatabase;
        g.a.a.i.a<K, T> aVar3 = (g.a.a.i.a<K, T>) aVar.k;
        this.identityScope = aVar3;
        this.identityScopeLong = aVar3 instanceof b ? (b) aVar3 : null;
        this.statements = aVar.j;
        f fVar = aVar.h;
        this.pkOrdinal = fVar != null ? fVar.f3485a : -1;
    }

    private void deleteByKeyInsideSynchronized(K k, c cVar) {
        if (k instanceof Long) {
            cVar.c(1, ((Long) k).longValue());
        } else if (k != null) {
            cVar.b(1, k.toString());
        } else {
            throw new d("Cannot delete entity, key is null");
        }
        cVar.f();
    }

    private void deleteInTxInternal(Iterable<T> iterable, Iterable<K> iterable2) {
        ArrayList arrayList;
        g.a.a.i.a<K, T> aVar;
        assertSinglePk();
        c a2 = this.statements.a();
        this.db.c();
        try {
            synchronized (a2) {
                g.a.a.i.a<K, T> aVar2 = this.identityScope;
                if (aVar2 != null) {
                    aVar2.e();
                    arrayList = new ArrayList();
                } else {
                    arrayList = null;
                }
                if (iterable != null) {
                    for (T t : iterable) {
                        K keyVerified = getKeyVerified(t);
                        deleteByKeyInsideSynchronized(keyVerified, a2);
                        if (arrayList != null) {
                            arrayList.add(keyVerified);
                        }
                    }
                }
                if (iterable2 != null) {
                    for (K k : iterable2) {
                        deleteByKeyInsideSynchronized(k, a2);
                        if (arrayList != null) {
                            arrayList.add(k);
                        }
                    }
                }
                g.a.a.i.a<K, T> aVar3 = this.identityScope;
                if (aVar3 != null) {
                    aVar3.c();
                }
            }
            this.db.e();
            if (!(arrayList == null || (aVar = this.identityScope) == null)) {
                aVar.d(arrayList);
            }
        } finally {
            this.db.b();
        }
    }

    private long executeInsert(T t, c cVar, boolean z) {
        long j;
        if (this.db.a()) {
            j = insertInsideTx(t, cVar);
        } else {
            this.db.c();
            try {
                j = insertInsideTx(t, cVar);
                this.db.e();
            } finally {
                this.db.b();
            }
        }
        if (z) {
            updateKeyAfterInsertAndAttach(t, j, true);
        }
        return j;
    }

    private void executeInsertInTx(c cVar, Iterable<T> iterable, boolean z) {
        this.db.c();
        try {
            synchronized (cVar) {
                g.a.a.i.a<K, T> aVar = this.identityScope;
                if (aVar != null) {
                    aVar.e();
                }
                if (this.isStandardSQLite) {
                    SQLiteStatement sQLiteStatement = (SQLiteStatement) cVar.e();
                    for (T t : iterable) {
                        bindValues(sQLiteStatement, (SQLiteStatement) t);
                        if (z) {
                            updateKeyAfterInsertAndAttach(t, sQLiteStatement.executeInsert(), false);
                        } else {
                            sQLiteStatement.execute();
                        }
                    }
                } else {
                    for (T t2 : iterable) {
                        bindValues(cVar, (c) t2);
                        if (z) {
                            updateKeyAfterInsertAndAttach(t2, cVar.g(), false);
                        } else {
                            cVar.f();
                        }
                    }
                }
                g.a.a.i.a<K, T> aVar2 = this.identityScope;
                if (aVar2 != null) {
                    aVar2.c();
                }
            }
            this.db.e();
        } finally {
            this.db.b();
        }
    }

    private long insertInsideTx(T t, c cVar) {
        synchronized (cVar) {
            if (this.isStandardSQLite) {
                SQLiteStatement sQLiteStatement = (SQLiteStatement) cVar.e();
                bindValues(sQLiteStatement, (SQLiteStatement) t);
                return sQLiteStatement.executeInsert();
            }
            bindValues(cVar, (c) t);
            return cVar.g();
        }
    }

    private void loadAllUnlockOnWindowBounds(Cursor cursor, CursorWindow cursorWindow, List<T> list) {
        int numRows = cursorWindow.getNumRows() + cursorWindow.getStartPosition();
        int i = 0;
        while (true) {
            list.add(loadCurrent(cursor, 0, false));
            int i2 = i + 1;
            if (i2 >= numRows) {
                CursorWindow moveToNextUnlocked = moveToNextUnlocked(cursor);
                if (moveToNextUnlocked != null) {
                    numRows = moveToNextUnlocked.getNumRows() + moveToNextUnlocked.getStartPosition();
                } else {
                    return;
                }
            } else if (!cursor.moveToNext()) {
                return;
            }
            i = i2 + 1;
        }
    }

    private CursorWindow moveToNextUnlocked(Cursor cursor) {
        this.identityScope.c();
        try {
            return cursor.moveToNext() ? ((CrossProcessCursor) cursor).getWindow() : null;
        } finally {
            this.identityScope.e();
        }
    }

    public void assertSinglePk() {
        if (this.config.f3509f.length != 1) {
            StringBuilder sb = new StringBuilder();
            sb.append(this);
            sb.append(" (");
            throw new d(b.a.a.a.a.g(sb, this.config.f3506c, ") does not have a single-column primary key"));
        }
    }

    public void attachEntity(T t) {
    }

    public final void attachEntity(K k, T t, boolean z) {
        attachEntity(t);
        g.a.a.i.a<K, T> aVar = this.identityScope;
        if (aVar != null && k != null) {
            if (z) {
                aVar.put(k, t);
            } else {
                aVar.a(k, t);
            }
        }
    }

    public abstract void bindValues(SQLiteStatement sQLiteStatement, T t);

    public abstract void bindValues(c cVar, T t);

    public long count() {
        e eVar = this.statements;
        if (eVar.i == null) {
            String str = eVar.f3523b;
            int i = d.f3521a;
            eVar.i = eVar.f3522a.g("SELECT COUNT(*) FROM \"" + str + '\"');
        }
        return eVar.i.a();
    }

    public void delete(T t) {
        assertSinglePk();
        deleteByKey(getKeyVerified(t));
    }

    public void deleteAll() {
        g.a.a.h.a aVar = this.db;
        StringBuilder i = b.a.a.a.a.i("DELETE FROM '");
        i.append(this.config.f3506c);
        i.append("'");
        aVar.d(i.toString());
        g.a.a.i.a<K, T> aVar2 = this.identityScope;
        if (aVar2 != null) {
            aVar2.clear();
        }
    }

    public void deleteByKey(K k) {
        assertSinglePk();
        c a2 = this.statements.a();
        if (this.db.a()) {
            synchronized (a2) {
                deleteByKeyInsideSynchronized(k, a2);
            }
        } else {
            this.db.c();
            try {
                synchronized (a2) {
                    deleteByKeyInsideSynchronized(k, a2);
                }
                this.db.e();
            } finally {
                this.db.b();
            }
        }
        g.a.a.i.a<K, T> aVar = this.identityScope;
        if (aVar != null) {
            aVar.remove(k);
        }
    }

    public void deleteByKeyInTx(Iterable<K> iterable) {
        deleteInTxInternal(null, iterable);
    }

    public void deleteByKeyInTx(K... kArr) {
        deleteInTxInternal(null, Arrays.asList(kArr));
    }

    public void deleteInTx(Iterable<T> iterable) {
        deleteInTxInternal(iterable, null);
    }

    public void deleteInTx(T... tArr) {
        deleteInTxInternal(Arrays.asList(tArr), null);
    }

    public boolean detach(T t) {
        if (this.identityScope == null) {
            return false;
        }
        return this.identityScope.b(getKeyVerified(t), t);
    }

    public void detachAll() {
        g.a.a.i.a<K, T> aVar = this.identityScope;
        if (aVar != null) {
            aVar.clear();
        }
    }

    public String[] getAllColumns() {
        return this.config.f3508e;
    }

    public g.a.a.h.a getDatabase() {
        return this.db;
    }

    public abstract K getKey(T t);

    public K getKeyVerified(T t) {
        K key = getKey(t);
        if (key != null) {
            return key;
        }
        if (t == null) {
            throw new NullPointerException("Entity may not be null");
        }
        throw new d("Entity has no key");
    }

    public String[] getNonPkColumns() {
        return this.config.f3510g;
    }

    public String[] getPkColumns() {
        return this.config.f3509f;
    }

    public f getPkProperty() {
        return this.config.h;
    }

    public f[] getProperties() {
        return this.config.f3507d;
    }

    public c getSession() {
        return this.session;
    }

    public e getStatements() {
        return this.config.j;
    }

    public String getTablename() {
        return this.config.f3506c;
    }

    public abstract boolean hasKey(T t);

    public long insert(T t) {
        return executeInsert(t, this.statements.c(), true);
    }

    public void insertInTx(Iterable<T> iterable) {
        insertInTx(iterable, isEntityUpdateable());
    }

    public void insertInTx(Iterable<T> iterable, boolean z) {
        executeInsertInTx(this.statements.c(), iterable, z);
    }

    public void insertInTx(T... tArr) {
        insertInTx(Arrays.asList(tArr), isEntityUpdateable());
    }

    public long insertOrReplace(T t) {
        return executeInsert(t, this.statements.b(), true);
    }

    public void insertOrReplaceInTx(Iterable<T> iterable) {
        insertOrReplaceInTx(iterable, isEntityUpdateable());
    }

    public void insertOrReplaceInTx(Iterable<T> iterable, boolean z) {
        executeInsertInTx(this.statements.b(), iterable, z);
    }

    public void insertOrReplaceInTx(T... tArr) {
        insertOrReplaceInTx(Arrays.asList(tArr), isEntityUpdateable());
    }

    public long insertWithoutSettingPk(T t) {
        return executeInsert(t, this.statements.b(), false);
    }

    public abstract boolean isEntityUpdateable();

    public T load(K k) {
        T t;
        assertSinglePk();
        if (k == null) {
            return null;
        }
        g.a.a.i.a<K, T> aVar = this.identityScope;
        return (aVar == null || (t = aVar.get(k)) == null) ? loadUniqueAndCloseCursor(this.db.f(this.statements.e(), new String[]{k.toString()})) : t;
    }

    public List<T> loadAll() {
        return loadAllAndCloseCursor(this.db.f(this.statements.d(), null));
    }

    public List<T> loadAllAndCloseCursor(Cursor cursor) {
        try {
            return loadAllFromCursor(cursor);
        } finally {
            cursor.close();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List<T> loadAllFromCursor(android.database.Cursor r7) {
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
            if (r3 == 0) goto L_0x0049
            r2 = r7
            android.database.CrossProcessCursor r2 = (android.database.CrossProcessCursor) r2
            android.database.CursorWindow r2 = r2.getWindow()
            if (r2 == 0) goto L_0x0049
            int r3 = r2.getNumRows()
            if (r3 != r0) goto L_0x002d
            g.a.a.j.b r7 = new g.a.a.j.b
            r7.<init>(r2)
            r3 = 1
            goto L_0x004a
        L_0x002d:
            java.lang.String r3 = "Window vs. result size: "
            java.lang.StringBuilder r3 = b.a.a.a.a.i(r3)
            int r5 = r2.getNumRows()
            r3.append(r5)
            java.lang.String r5 = "/"
            r3.append(r5)
            r3.append(r0)
            java.lang.String r3 = r3.toString()
            b.b.a.a.a.o(r3)
        L_0x0049:
            r3 = 0
        L_0x004a:
            boolean r5 = r7.moveToFirst()
            if (r5 == 0) goto L_0x0086
            g.a.a.i.a<K, T> r5 = r6.identityScope
            if (r5 == 0) goto L_0x005c
            r5.e()
            g.a.a.i.a<K, T> r5 = r6.identityScope
            r5.g(r0)
        L_0x005c:
            if (r3 != 0) goto L_0x0068
            if (r2 == 0) goto L_0x0068
            g.a.a.i.a<K, T> r0 = r6.identityScope     // Catch: all -> 0x007d
            if (r0 == 0) goto L_0x0068
            r6.loadAllUnlockOnWindowBounds(r7, r2, r1)     // Catch: all -> 0x007d
            goto L_0x0075
        L_0x0068:
            java.lang.Object r0 = r6.loadCurrent(r7, r4, r4)     // Catch: all -> 0x007d
            r1.add(r0)     // Catch: all -> 0x007d
            boolean r0 = r7.moveToNext()     // Catch: all -> 0x007d
            if (r0 != 0) goto L_0x0068
        L_0x0075:
            g.a.a.i.a<K, T> r7 = r6.identityScope
            if (r7 == 0) goto L_0x0086
            r7.c()
            goto L_0x0086
        L_0x007d:
            r7 = move-exception
            g.a.a.i.a<K, T> r0 = r6.identityScope
            if (r0 == 0) goto L_0x0085
            r0.c()
        L_0x0085:
            throw r7
        L_0x0086:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: g.a.a.a.loadAllFromCursor(android.database.Cursor):java.util.List");
    }

    public T loadByRowId(long j) {
        String[] strArr = {Long.toString(j)};
        g.a.a.h.a aVar = this.db;
        e eVar = this.statements;
        if (eVar.l == null) {
            eVar.l = eVar.d() + "WHERE ROWID=?";
        }
        return loadUniqueAndCloseCursor(aVar.f(eVar.l, strArr));
    }

    public final T loadCurrent(Cursor cursor, int i, boolean z) {
        T t = null;
        if (this.identityScopeLong != null) {
            if (i != 0 && cursor.isNull(this.pkOrdinal + i)) {
                return null;
            }
            long j = cursor.getLong(this.pkOrdinal + i);
            b<T> bVar = this.identityScopeLong;
            if (z) {
                t = bVar.h(j);
            } else {
                Reference<T> a2 = bVar.f3498a.a(j);
                if (a2 != null) {
                    t = a2.get();
                }
            }
            if (t != null) {
                return t;
            }
            T readEntity = readEntity(cursor, i);
            attachEntity(readEntity);
            b<T> bVar2 = this.identityScopeLong;
            if (z) {
                bVar2.i(j, readEntity);
            } else {
                bVar2.f3498a.b(j, new WeakReference(readEntity));
            }
            return readEntity;
        } else if (this.identityScope != null) {
            K readKey = readKey(cursor, i);
            if (i != 0 && readKey == null) {
                return null;
            }
            g.a.a.i.a<K, T> aVar = this.identityScope;
            T f2 = z ? aVar.get(readKey) : aVar.f(readKey);
            if (f2 != null) {
                return f2;
            }
            T readEntity2 = readEntity(cursor, i);
            attachEntity(readKey, readEntity2, z);
            return readEntity2;
        } else if (i != 0 && readKey(cursor, i) == null) {
            return null;
        } else {
            T readEntity3 = readEntity(cursor, i);
            attachEntity(readEntity3);
            return readEntity3;
        }
    }

    public final <O> O loadCurrentOther(a<O, ?> aVar, Cursor cursor, int i) {
        return aVar.loadCurrent(cursor, i, true);
    }

    public T loadUnique(Cursor cursor) {
        if (!cursor.moveToFirst()) {
            return null;
        }
        if (cursor.isLast()) {
            return loadCurrent(cursor, 0, true);
        }
        StringBuilder i = b.a.a.a.a.i("Expected unique result, but count was ");
        i.append(cursor.getCount());
        throw new d(i.toString());
    }

    public T loadUniqueAndCloseCursor(Cursor cursor) {
        try {
            return loadUnique(cursor);
        } finally {
            cursor.close();
        }
    }

    public f<T> queryBuilder() {
        return new f<>(this);
    }

    public List<T> queryRaw(String str, String... strArr) {
        g.a.a.h.a aVar = this.db;
        return loadAllAndCloseCursor(aVar.f(this.statements.d() + str, strArr));
    }

    public g.a.a.k.e<T> queryRawCreate(String str, Object... objArr) {
        return queryRawCreateListArgs(str, Arrays.asList(objArr));
    }

    public g.a.a.k.e<T> queryRawCreateListArgs(String str, Collection<Object> collection) {
        return g.a.a.k.e.a(this, this.statements.d() + str, collection.toArray(), -1, -1);
    }

    public abstract T readEntity(Cursor cursor, int i);

    public abstract void readEntity(Cursor cursor, T t, int i);

    public abstract K readKey(Cursor cursor, int i);

    public void refresh(T t) {
        assertSinglePk();
        K keyVerified = getKeyVerified(t);
        Cursor f2 = this.db.f(this.statements.e(), new String[]{keyVerified.toString()});
        try {
            if (!f2.moveToFirst()) {
                throw new d("Entity does not exist in the database anymore: " + t.getClass() + " with key " + keyVerified);
            } else if (f2.isLast()) {
                readEntity(f2, t, 0);
                attachEntity(keyVerified, t, true);
            } else {
                throw new d("Expected unique result, but count was " + f2.getCount());
            }
        } finally {
            f2.close();
        }
    }

    public g.a.a.l.b<T, K> rx() {
        if (this.rxDao == null) {
            this.rxDao = new g.a.a.l.b<>(this, Schedulers.io());
        }
        return this.rxDao;
    }

    public g.a.a.l.b<T, K> rxPlain() {
        if (this.rxDaoPlain == null) {
            this.rxDaoPlain = new g.a.a.l.b<>(this);
        }
        return this.rxDaoPlain;
    }

    public void save(T t) {
        if (hasKey(t)) {
            update(t);
        } else {
            insert(t);
        }
    }

    public void saveInTx(Iterable<T> iterable) {
        int i = 0;
        int i2 = 0;
        for (T t : iterable) {
            if (hasKey(t)) {
                i++;
            } else {
                i2++;
            }
        }
        if (i > 0 && i2 > 0) {
            ArrayList arrayList = new ArrayList(i);
            ArrayList arrayList2 = new ArrayList(i2);
            for (T t2 : iterable) {
                if (hasKey(t2)) {
                    arrayList.add(t2);
                } else {
                    arrayList2.add(t2);
                }
            }
            this.db.c();
            try {
                updateInTx(arrayList);
                insertInTx(arrayList2);
                this.db.e();
            } finally {
                this.db.b();
            }
        } else if (i2 > 0) {
            insertInTx(iterable);
        } else if (i > 0) {
            updateInTx(iterable);
        }
    }

    public void saveInTx(T... tArr) {
        saveInTx(Arrays.asList(tArr));
    }

    public void update(T t) {
        assertSinglePk();
        c f2 = this.statements.f();
        if (this.db.a()) {
            synchronized (f2) {
                if (this.isStandardSQLite) {
                    updateInsideSynchronized((a<T, K>) t, (SQLiteStatement) f2.e(), true);
                } else {
                    updateInsideSynchronized((a<T, K>) t, f2, true);
                }
            }
            return;
        }
        this.db.c();
        try {
            synchronized (f2) {
                updateInsideSynchronized((a<T, K>) t, f2, true);
            }
            this.db.e();
        } finally {
            this.db.b();
        }
    }

    public void updateInTx(Iterable<T> iterable) {
        RuntimeException e2;
        c f2 = this.statements.f();
        this.db.c();
        try {
            synchronized (f2) {
                g.a.a.i.a<K, T> aVar = this.identityScope;
                if (aVar != null) {
                    aVar.e();
                }
                if (this.isStandardSQLite) {
                    SQLiteStatement sQLiteStatement = (SQLiteStatement) f2.e();
                    for (T t : iterable) {
                        updateInsideSynchronized((a<T, K>) t, sQLiteStatement, false);
                    }
                } else {
                    for (T t2 : iterable) {
                        updateInsideSynchronized((a<T, K>) t2, f2, false);
                    }
                }
                g.a.a.i.a<K, T> aVar2 = this.identityScope;
                if (aVar2 != null) {
                    aVar2.c();
                }
            }
            this.db.e();
        } catch (RuntimeException e3) {
            e2 = e3;
            try {
                this.db.b();
            } catch (RuntimeException e4) {
                b.b.a.a.a.W("Could not end transaction (rethrowing initial exception)", e4);
                throw e2;
            }
        } catch (Throwable th) {
            try {
                this.db.b();
                throw th;
            } catch (RuntimeException e5) {
                throw e5;
            }
        }
        try {
            this.db.b();
            e2 = null;
            if (e2 != null) {
                throw e2;
            }
        } catch (RuntimeException e6) {
            throw e6;
        }
    }

    public void updateInTx(T... tArr) {
        updateInTx(Arrays.asList(tArr));
    }

    public void updateInsideSynchronized(T t, SQLiteStatement sQLiteStatement, boolean z) {
        bindValues(sQLiteStatement, (SQLiteStatement) t);
        int length = this.config.f3508e.length + 1;
        K key = getKey(t);
        if (key instanceof Long) {
            sQLiteStatement.bindLong(length, ((Long) key).longValue());
        } else if (key != null) {
            sQLiteStatement.bindString(length, key.toString());
        } else {
            throw new d("Cannot update entity without key - was it inserted before?");
        }
        sQLiteStatement.execute();
        attachEntity(key, t, z);
    }

    public void updateInsideSynchronized(T t, c cVar, boolean z) {
        bindValues(cVar, (c) t);
        int length = this.config.f3508e.length + 1;
        K key = getKey(t);
        if (key instanceof Long) {
            cVar.c(length, ((Long) key).longValue());
        } else if (key != null) {
            cVar.b(length, key.toString());
        } else {
            throw new d("Cannot update entity without key - was it inserted before?");
        }
        cVar.f();
        attachEntity(key, t, z);
    }

    public abstract K updateKeyAfterInsert(T t, long j);

    public void updateKeyAfterInsertAndAttach(T t, long j, boolean z) {
        if (j != -1) {
            attachEntity(updateKeyAfterInsert(t, j), t, z);
        } else {
            Log.w("greenDAO", "Could not insert row (executeInsert returned -1)");
        }
    }
}
