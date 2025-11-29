package p468j.p469a.p470a;

import android.database.CrossProcessCursor;
import android.database.Cursor;
import android.database.CursorWindow;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.greendao.database.AbstractC8188a;
import org.greenrobot.greendao.database.AbstractC8190c;
import p468j.p469a.p470a.p471h.AbstractC7988a;
import p468j.p469a.p470a.p471h.C7989b;
import p468j.p469a.p470a.p472i.C7992a;
import p468j.p469a.p470a.p472i.C7993b;
import p468j.p469a.p470a.p472i.C7997e;
import p468j.p469a.p470a.p473j.C8008g;

/* renamed from: j.a.a.a */
/* loaded from: classes2.dex */
public abstract class AbstractC7981a<T, K> {

    /* renamed from: a */
    protected final C7992a f31200a;

    /* renamed from: b */
    protected final AbstractC8188a f31201b;

    /* renamed from: c */
    protected final boolean f31202c;

    /* renamed from: d */
    protected final AbstractC7988a<K, T> f31203d;

    /* renamed from: e */
    protected final C7989b<T> f31204e;

    /* renamed from: f */
    protected final C7997e f31205f;

    /* renamed from: g */
    protected final C7983c f31206g;

    /* renamed from: h */
    protected final int f31207h;

    public AbstractC7981a(C7992a c7992a, C7983c c7983c) {
        this.f31200a = c7992a;
        this.f31206g = c7983c;
        AbstractC8188a abstractC8188a = c7992a.f31223a;
        this.f31201b = abstractC8188a;
        this.f31202c = abstractC8188a.mo116d() instanceof SQLiteDatabase;
        AbstractC7988a<K, T> abstractC7988a = (AbstractC7988a<K, T>) c7992a.m456b();
        this.f31203d = abstractC7988a;
        this.f31204e = abstractC7988a instanceof C7989b ? (C7989b) abstractC7988a : null;
        this.f31205f = c7992a.f31231i;
        C7987g c7987g = c7992a.f31229g;
        this.f31207h = c7987g != null ? c7987g.f31214a : -1;
    }

    /* renamed from: e */
    private long m496e(T t, AbstractC8190c abstractC8190c, boolean z) {
        long m490k;
        if (this.f31201b.mo112h()) {
            m490k = m490k(t, abstractC8190c);
        } else {
            this.f31201b.mo119a();
            try {
                m490k = m490k(t, abstractC8190c);
                this.f31201b.mo115e();
            } finally {
                this.f31201b.mo111i();
            }
        }
        if (z) {
            m478w(t, m490k, true);
        }
        return m490k;
    }

    /* renamed from: k */
    private long m490k(T t, AbstractC8190c abstractC8190c) {
        synchronized (abstractC8190c) {
            if (!this.f31202c) {
                mo497d(abstractC8190c, t);
                return abstractC8190c.mo106e();
            }
            SQLiteStatement sQLiteStatement = (SQLiteStatement) abstractC8190c.mo107d();
            mo498c(sQLiteStatement, t);
            return sQLiteStatement.executeInsert();
        }
    }

    /* renamed from: n */
    private void m487n(Cursor cursor, CursorWindow cursorWindow, List<T> list) {
        int startPosition = cursorWindow.getStartPosition() + cursorWindow.getNumRows();
        int i = 0;
        while (true) {
            list.add(m486o(cursor, 0, false));
            int i2 = i + 1;
            if (i2 >= startPosition) {
                CursorWindow m483r = m483r(cursor);
                if (m483r == null) {
                    return;
                }
                startPosition = m483r.getStartPosition() + m483r.getNumRows();
            } else if (!cursor.moveToNext()) {
                return;
            }
            i = i2 + 1;
        }
    }

    /* renamed from: r */
    private CursorWindow m483r(Cursor cursor) {
        this.f31203d.unlock();
        try {
            return cursor.moveToNext() ? ((CrossProcessCursor) cursor).getWindow() : null;
        } finally {
            this.f31203d.lock();
        }
    }

    /* renamed from: a */
    protected void m500a(T t) {
    }

    /* renamed from: b */
    protected final void m499b(K k, T t, boolean z) {
        m500a(t);
        AbstractC7988a<K, T> abstractC7988a = this.f31203d;
        if (abstractC7988a == null || k == null) {
            return;
        }
        if (z) {
            abstractC7988a.put(k, t);
        } else {
            abstractC7988a.mo460a(k, t);
        }
    }

    /* renamed from: c */
    protected abstract void mo498c(SQLiteStatement sQLiteStatement, T t);

    /* renamed from: d */
    protected abstract void mo497d(AbstractC8190c abstractC8190c, T t);

    /* renamed from: f */
    public String[] m495f() {
        return this.f31200a.f31226d;
    }

    /* renamed from: g */
    public AbstractC8188a m494g() {
        return this.f31201b;
    }

    /* renamed from: h */
    public C7987g[] m493h() {
        return this.f31200a.f31225c;
    }

    /* renamed from: i */
    public String m492i() {
        return this.f31200a.f31224b;
    }

    /* renamed from: j */
    public long m491j(T t) {
        return m496e(t, this.f31205f.m440a(), true);
    }

    /* renamed from: l */
    public List<T> m489l(Cursor cursor) {
        try {
            return m488m(cursor);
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
    protected List<T> m488m(Cursor cursor) {
        boolean z;
        AbstractC7988a<K, T> abstractC7988a;
        int count = cursor.getCount();
        if (count == 0) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(count);
        CursorWindow cursorWindow = null;
        if ((cursor instanceof CrossProcessCursor) && (cursorWindow = ((CrossProcessCursor) cursor).getWindow()) != null) {
            if (cursorWindow.getNumRows() == count) {
                cursor = new C7993b(cursorWindow);
                z = true;
                if (cursor.moveToFirst()) {
                    AbstractC7988a<K, T> abstractC7988a2 = this.f31203d;
                    if (abstractC7988a2 != null) {
                        abstractC7988a2.lock();
                        this.f31203d.mo458c(count);
                    }
                    if (!z && cursorWindow != null) {
                        try {
                            if (this.f31203d != null) {
                                m487n(cursor, cursorWindow, arrayList);
                                if (abstractC7988a != null) {
                                    abstractC7988a.unlock();
                                }
                            }
                        } finally {
                            abstractC7988a = this.f31203d;
                            if (abstractC7988a != null) {
                                abstractC7988a.unlock();
                            }
                        }
                    }
                    do {
                        arrayList.add(m486o(cursor, 0, false));
                    } while (cursor.moveToNext());
                    if (abstractC7988a != null) {
                    }
                }
                return arrayList;
            }
            C7985e.m474a("Window vs. result size: " + cursorWindow.getNumRows() + "/" + count);
        }
        z = false;
        if (cursor.moveToFirst()) {
        }
        return arrayList;
    }

    /* renamed from: o */
    protected final T m486o(Cursor cursor, int i, boolean z) {
        if (this.f31204e != null) {
            if (i != 0 && cursor.isNull(this.f31207h + i)) {
                return null;
            }
            long j = cursor.getLong(this.f31207h + i);
            C7989b<T> c7989b = this.f31204e;
            T m467e = z ? c7989b.m467e(j) : c7989b.m466f(j);
            if (m467e != null) {
                return m467e;
            }
            T mo481t = mo481t(cursor, i);
            m500a(mo481t);
            C7989b<T> c7989b2 = this.f31204e;
            if (z) {
                c7989b2.m463i(j, mo481t);
            } else {
                c7989b2.m462j(j, mo481t);
            }
            return mo481t;
        } else if (this.f31203d == null) {
            if (i != 0 && mo480u(cursor, i) == null) {
                return null;
            }
            T mo481t2 = mo481t(cursor, i);
            m500a(mo481t2);
            return mo481t2;
        } else {
            K mo480u = mo480u(cursor, i);
            if (i != 0 && mo480u == null) {
                return null;
            }
            AbstractC7988a<K, T> abstractC7988a = this.f31203d;
            T mo459b = z ? abstractC7988a.get(mo480u) : abstractC7988a.mo459b(mo480u);
            if (mo459b != null) {
                return mo459b;
            }
            T mo481t3 = mo481t(cursor, i);
            m499b(mo480u, mo481t3, z);
            return mo481t3;
        }
    }

    /* renamed from: p */
    protected T m485p(Cursor cursor) {
        if (!cursor.moveToFirst()) {
            return null;
        }
        if (cursor.isLast()) {
            return m486o(cursor, 0, true);
        }
        throw new C7984d("Expected unique result, but count was " + cursor.getCount());
    }

    /* renamed from: q */
    public T m484q(Cursor cursor) {
        try {
            return m485p(cursor);
        } finally {
            cursor.close();
        }
    }

    /* renamed from: s */
    public C8008g<T> m482s() {
        return C8008g.m420h(this);
    }

    /* renamed from: t */
    protected abstract T mo481t(Cursor cursor, int i);

    /* renamed from: u */
    protected abstract K mo480u(Cursor cursor, int i);

    /* renamed from: v */
    protected abstract K mo479v(T t, long j);

    /* renamed from: w */
    protected void m478w(T t, long j, boolean z) {
        if (j != -1) {
            m499b(mo479v(t, j), t, z);
        } else {
            C7985e.m472c("Could not insert row (executeInsert returned -1)");
        }
    }
}
