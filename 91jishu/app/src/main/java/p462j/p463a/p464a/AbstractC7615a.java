package p462j.p463a.p464a;

import android.database.CrossProcessCursor;
import android.database.Cursor;
import android.database.CursorWindow;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.greendao.database.AbstractC7812a;
import org.greenrobot.greendao.database.AbstractC7814c;
import p462j.p463a.p464a.p465h.AbstractC7622a;
import p462j.p463a.p464a.p465h.C7623b;
import p462j.p463a.p464a.p466i.C7626a;
import p462j.p463a.p464a.p466i.C7627b;
import p462j.p463a.p464a.p466i.C7631e;
import p462j.p463a.p464a.p467j.C7642g;

/* renamed from: j.a.a.a */
/* loaded from: classes2.dex */
public abstract class AbstractC7615a<T, K> {

    /* renamed from: a */
    protected final C7626a f30328a;

    /* renamed from: b */
    protected final AbstractC7812a f30329b;

    /* renamed from: c */
    protected final boolean f30330c;

    /* renamed from: d */
    protected final AbstractC7622a<K, T> f30331d;

    /* renamed from: e */
    protected final C7623b<T> f30332e;

    /* renamed from: f */
    protected final C7631e f30333f;

    /* renamed from: g */
    protected final C7617c f30334g;

    /* renamed from: h */
    protected final int f30335h;

    public AbstractC7615a(C7626a c7626a, C7617c c7617c) {
        this.f30328a = c7626a;
        this.f30334g = c7617c;
        AbstractC7812a abstractC7812a = c7626a.f30351a;
        this.f30329b = abstractC7812a;
        this.f30330c = abstractC7812a.mo116d() instanceof SQLiteDatabase;
        AbstractC7622a<K, T> abstractC7622a = (AbstractC7622a<K, T>) c7626a.m424b();
        this.f30331d = abstractC7622a;
        this.f30332e = abstractC7622a instanceof C7623b ? (C7623b) abstractC7622a : null;
        this.f30333f = c7626a.f30359i;
        C7621g c7621g = c7626a.f30357g;
        this.f30335h = c7621g != null ? c7621g.f30342a : -1;
    }

    /* renamed from: e */
    private long m464e(T t, AbstractC7814c abstractC7814c, boolean z) {
        long m458k;
        if (this.f30329b.mo112h()) {
            m458k = m458k(t, abstractC7814c);
        } else {
            this.f30329b.mo119a();
            try {
                m458k = m458k(t, abstractC7814c);
                this.f30329b.mo115e();
            } finally {
                this.f30329b.mo111i();
            }
        }
        if (z) {
            m446w(t, m458k, true);
        }
        return m458k;
    }

    /* renamed from: k */
    private long m458k(T t, AbstractC7814c abstractC7814c) {
        synchronized (abstractC7814c) {
            if (!this.f30330c) {
                mo465d(abstractC7814c, t);
                return abstractC7814c.mo106e();
            }
            SQLiteStatement sQLiteStatement = (SQLiteStatement) abstractC7814c.mo107d();
            mo466c(sQLiteStatement, t);
            return sQLiteStatement.executeInsert();
        }
    }

    /* renamed from: n */
    private void m455n(Cursor cursor, CursorWindow cursorWindow, List<T> list) {
        int startPosition = cursorWindow.getStartPosition() + cursorWindow.getNumRows();
        int i = 0;
        while (true) {
            list.add(m454o(cursor, 0, false));
            int i2 = i + 1;
            if (i2 >= startPosition) {
                CursorWindow m451r = m451r(cursor);
                if (m451r == null) {
                    return;
                }
                startPosition = m451r.getStartPosition() + m451r.getNumRows();
            } else if (!cursor.moveToNext()) {
                return;
            }
            i = i2 + 1;
        }
    }

    /* renamed from: r */
    private CursorWindow m451r(Cursor cursor) {
        this.f30331d.unlock();
        try {
            return cursor.moveToNext() ? ((CrossProcessCursor) cursor).getWindow() : null;
        } finally {
            this.f30331d.lock();
        }
    }

    /* renamed from: a */
    protected void m468a(T t) {
    }

    /* renamed from: b */
    protected final void m467b(K k, T t, boolean z) {
        m468a(t);
        AbstractC7622a<K, T> abstractC7622a = this.f30331d;
        if (abstractC7622a == null || k == null) {
            return;
        }
        if (z) {
            abstractC7622a.put(k, t);
        } else {
            abstractC7622a.mo428a(k, t);
        }
    }

    /* renamed from: c */
    protected abstract void mo466c(SQLiteStatement sQLiteStatement, T t);

    /* renamed from: d */
    protected abstract void mo465d(AbstractC7814c abstractC7814c, T t);

    /* renamed from: f */
    public String[] m463f() {
        return this.f30328a.f30354d;
    }

    /* renamed from: g */
    public AbstractC7812a m462g() {
        return this.f30329b;
    }

    /* renamed from: h */
    public C7621g[] m461h() {
        return this.f30328a.f30353c;
    }

    /* renamed from: i */
    public String m460i() {
        return this.f30328a.f30352b;
    }

    /* renamed from: j */
    public long m459j(T t) {
        return m464e(t, this.f30333f.m408a(), true);
    }

    /* renamed from: l */
    public List<T> m457l(Cursor cursor) {
        try {
            return m456m(cursor);
        } finally {
            cursor.close();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007d  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected List<T> m456m(Cursor cursor) {
        boolean z;
        AbstractC7622a<K, T> abstractC7622a;
        int count = cursor.getCount();
        if (count == 0) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(count);
        CursorWindow cursorWindow = null;
        if ((cursor instanceof CrossProcessCursor) && (cursorWindow = ((CrossProcessCursor) cursor).getWindow()) != null) {
            if (cursorWindow.getNumRows() == count) {
                cursor = new C7627b(cursorWindow);
                z = true;
                if (cursor.moveToFirst()) {
                    AbstractC7622a<K, T> abstractC7622a2 = this.f30331d;
                    if (abstractC7622a2 != null) {
                        abstractC7622a2.lock();
                        this.f30331d.mo426c(count);
                    }
                    if (!z && cursorWindow != null) {
                        try {
                            if (this.f30331d != null) {
                                m455n(cursor, cursorWindow, arrayList);
                                if (abstractC7622a != null) {
                                    abstractC7622a.unlock();
                                }
                            }
                        } finally {
                            abstractC7622a = this.f30331d;
                            if (abstractC7622a != null) {
                                abstractC7622a.unlock();
                            }
                        }
                    }
                    do {
                        arrayList.add(m454o(cursor, 0, false));
                    } while (cursor.moveToNext());
                    if (abstractC7622a != null) {
                    }
                }
                return arrayList;
            }
            C7619e.m442a("Window vs. result size: " + cursorWindow.getNumRows() + "/" + count);
        }
        z = false;
        if (cursor.moveToFirst()) {
        }
        return arrayList;
    }

    /* renamed from: o */
    protected final T m454o(Cursor cursor, int i, boolean z) {
        if (this.f30332e != null) {
            if (i != 0 && cursor.isNull(this.f30335h + i)) {
                return null;
            }
            long j = cursor.getLong(this.f30335h + i);
            C7623b<T> c7623b = this.f30332e;
            T m435e = z ? c7623b.m435e(j) : c7623b.m434f(j);
            if (m435e != null) {
                return m435e;
            }
            T mo449t = mo449t(cursor, i);
            m468a(mo449t);
            C7623b<T> c7623b2 = this.f30332e;
            if (z) {
                c7623b2.m431i(j, mo449t);
            } else {
                c7623b2.m430j(j, mo449t);
            }
            return mo449t;
        } else if (this.f30331d == null) {
            if (i != 0 && mo448u(cursor, i) == null) {
                return null;
            }
            T mo449t2 = mo449t(cursor, i);
            m468a(mo449t2);
            return mo449t2;
        } else {
            K mo448u = mo448u(cursor, i);
            if (i != 0 && mo448u == null) {
                return null;
            }
            AbstractC7622a<K, T> abstractC7622a = this.f30331d;
            T mo427b = z ? abstractC7622a.get(mo448u) : abstractC7622a.mo427b(mo448u);
            if (mo427b != null) {
                return mo427b;
            }
            T mo449t3 = mo449t(cursor, i);
            m467b(mo448u, mo449t3, z);
            return mo449t3;
        }
    }

    /* renamed from: p */
    protected T m453p(Cursor cursor) {
        if (!cursor.moveToFirst()) {
            return null;
        }
        if (cursor.isLast()) {
            return m454o(cursor, 0, true);
        }
        throw new C7618d("Expected unique result, but count was " + cursor.getCount());
    }

    /* renamed from: q */
    public T m452q(Cursor cursor) {
        try {
            return m453p(cursor);
        } finally {
            cursor.close();
        }
    }

    /* renamed from: s */
    public C7642g<T> m450s() {
        return C7642g.m388h(this);
    }

    /* renamed from: t */
    protected abstract T mo449t(Cursor cursor, int i);

    /* renamed from: u */
    protected abstract K mo448u(Cursor cursor, int i);

    /* renamed from: v */
    protected abstract K mo447v(T t, long j);

    /* renamed from: w */
    protected void m446w(T t, long j, boolean z) {
        if (j != -1) {
            m467b(mo447v(t, j), t, z);
        } else {
            C7619e.m440c("Could not insert row (executeInsert returned -1)");
        }
    }
}
