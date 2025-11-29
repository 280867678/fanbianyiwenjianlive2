package p465j.p466a.p467a;

import android.database.CrossProcessCursor;
import android.database.Cursor;
import android.database.CursorWindow;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.greendao.database.AbstractC7784a;
import org.greenrobot.greendao.database.AbstractC7786c;
import p465j.p466a.p467a.p468h.AbstractC7595a;
import p465j.p466a.p467a.p468h.C7596b;
import p465j.p466a.p467a.p469i.C7599a;
import p465j.p466a.p467a.p469i.C7600b;
import p465j.p466a.p467a.p469i.C7604e;
import p465j.p466a.p467a.p470j.C7615g;

/* renamed from: j.a.a.a */
/* loaded from: classes2.dex */
public abstract class AbstractC7588a<T, K> {

    /* renamed from: a */
    protected final C7599a f27479a;

    /* renamed from: b */
    protected final AbstractC7784a f27480b;

    /* renamed from: c */
    protected final boolean f27481c;

    /* renamed from: d */
    protected final AbstractC7595a<K, T> f27482d;

    /* renamed from: e */
    protected final C7596b<T> f27483e;

    /* renamed from: f */
    protected final C7604e f27484f;

    /* renamed from: g */
    protected final C7590c f27485g;

    /* renamed from: h */
    protected final int f27486h;

    public AbstractC7588a(C7599a c7599a, C7590c c7590c) {
        this.f27479a = c7599a;
        this.f27485g = c7590c;
        AbstractC7784a abstractC7784a = c7599a.f27502a;
        this.f27480b = abstractC7784a;
        this.f27481c = abstractC7784a.mo26468d() instanceof SQLiteDatabase;
        AbstractC7595a<K, T> abstractC7595a = (AbstractC7595a<K, T>) c7599a.mo26174b();
        this.f27482d = abstractC7595a;
        this.f27483e = abstractC7595a instanceof C7596b ? (C7596b) abstractC7595a : null;
        this.f27484f = c7599a.f27510i;
        C7594g c7594g = c7599a.f27508g;
        this.f27486h = c7594g != null ? c7594g.f27493a : -1;
    }

    /* renamed from: e */
    private long m32300e(T t, AbstractC7786c abstractC7786c, boolean z) {
        long m32301k;
        if (this.f27480b.mo26472h()) {
            m32301k = m32301k(t, abstractC7786c);
        } else {
            this.f27480b.mo26465a();
            try {
                m32301k = m32301k(t, abstractC7786c);
                this.f27480b.mo26469e();
            } finally {
                this.f27480b.mo26473i();
            }
        }
        if (z) {
            mo26151w(t, m32301k, true);
        }
        return m32301k;
    }

    /* renamed from: k */
    private long m32301k(T t, AbstractC7786c abstractC7786c) {
        synchronized (abstractC7786c) {
            if (!this.f27481c) {
                mo13751d(abstractC7786c, t);
                return abstractC7786c.mo26484e();
            }
            SQLiteStatement sQLiteStatement = (SQLiteStatement) abstractC7786c.mo26483d();
            mo13750c(sQLiteStatement, t);
            return sQLiteStatement.executeInsert();
        }
    }

    /* renamed from: n */
    private void m32302n(Cursor cursor, CursorWindow cursorWindow, List<T> list) {
        int startPosition = cursorWindow.getStartPosition() + cursorWindow.getNumRows();
        int i = 0;
        while (true) {
            list.add(mo26147o(cursor, 0, false));
            int i2 = i + 1;
            if (i2 >= startPosition) {
                CursorWindow m32303r = m32303r(cursor);
                if (m32303r == null) {
                    return;
                }
                startPosition = m32303r.getStartPosition() + m32303r.getNumRows();
            } else if (!cursor.moveToNext()) {
                return;
            }
            i = i2 + 1;
        }
    }

    /* renamed from: r */
    private CursorWindow m32303r(Cursor cursor) {
        this.f27482d.unlock();
        try {
            return cursor.moveToNext() ? ((CrossProcessCursor) cursor).getWindow() : null;
        } finally {
            this.f27482d.lock();
        }
    }

    /* renamed from: a */
    protected void mo26138a(T t) {
    }

    /* renamed from: b */
    protected final void mo26139b(K k, T t, boolean z) {
        mo26138a(t);
        AbstractC7595a<K, T> abstractC7595a = this.f27482d;
        if (abstractC7595a == null || k == null) {
            return;
        }
        if (z) {
            abstractC7595a.put(k, t);
        } else {
            abstractC7595a.mo26158a(k, t);
        }
    }

    /* renamed from: c */
    protected abstract void mo13750c(SQLiteStatement sQLiteStatement, T t);

    /* renamed from: d */
    protected abstract void mo13751d(AbstractC7786c abstractC7786c, T t);

    /* renamed from: f */
    public String[] mo26140f() {
        return this.f27479a.f27505d;
    }

    /* renamed from: g */
    public AbstractC7784a mo26141g() {
        return this.f27480b;
    }

    /* renamed from: h */
    public C7594g[] mo26142h() {
        return this.f27479a.f27504c;
    }

    /* renamed from: i */
    public String mo26143i() {
        return this.f27479a.f27503b;
    }

    /* renamed from: j */
    public long mo26144j(T t) {
        return m32300e(t, this.f27484f.mo26221a(), true);
    }

    /* renamed from: l */
    public List<T> mo26145l(Cursor cursor) {
        try {
            return mo26146m(cursor);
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
    protected List<T> mo26146m(Cursor cursor) {
        boolean z;
        AbstractC7595a<K, T> abstractC7595a;
        int count = cursor.getCount();
        if (count == 0) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(count);
        CursorWindow cursorWindow = null;
        if ((cursor instanceof CrossProcessCursor) && (cursorWindow = ((CrossProcessCursor) cursor).getWindow()) != null) {
            if (cursorWindow.getNumRows() == count) {
                cursor = new C7600b(cursorWindow);
                z = true;
                if (cursor.moveToFirst()) {
                    AbstractC7595a<K, T> abstractC7595a2 = this.f27482d;
                    if (abstractC7595a2 != null) {
                        abstractC7595a2.lock();
                        this.f27482d.mo26160c(count);
                    }
                    if (!z && cursorWindow != null) {
                        try {
                            if (this.f27482d != null) {
                                m32302n(cursor, cursorWindow, arrayList);
                                if (abstractC7595a != null) {
                                    abstractC7595a.unlock();
                                }
                            }
                        } finally {
                            abstractC7595a = this.f27482d;
                            if (abstractC7595a != null) {
                                abstractC7595a.unlock();
                            }
                        }
                    }
                    do {
                        arrayList.add(mo26147o(cursor, 0, false));
                    } while (cursor.moveToNext());
                    if (abstractC7595a != null) {
                    }
                }
                return arrayList;
            }
            C7592e.m32326a("Window vs. result size: " + cursorWindow.getNumRows() + "/" + count);
        }
        z = false;
        if (cursor.moveToFirst()) {
        }
        return arrayList;
    }

    /* renamed from: o */
    protected final T mo26147o(Cursor cursor, int i, boolean z) {
        if (this.f27483e != null) {
            if (i != 0 && cursor.isNull(this.f27486h + i)) {
                return null;
            }
            long j = cursor.getLong(this.f27486h + i);
            C7596b<T> c7596b = this.f27483e;
            T mo26166e = z ? c7596b.mo26166e(j) : c7596b.mo26167f(j);
            if (mo26166e != null) {
                return mo26166e;
            }
            T mo13752t = mo13752t(cursor, i);
            mo26138a(mo13752t);
            C7596b<T> c7596b2 = this.f27483e;
            if (z) {
                c7596b2.mo26170i(j, mo13752t);
            } else {
                c7596b2.mo26171j(j, mo13752t);
            }
            return mo13752t;
        } else if (this.f27482d == null) {
            if (i != 0 && mo13753u(cursor, i) == null) {
                return null;
            }
            T mo13752t2 = mo13752t(cursor, i);
            mo26138a(mo13752t2);
            return mo13752t2;
        } else {
            K mo13753u = mo13753u(cursor, i);
            if (i != 0 && mo13753u == null) {
                return null;
            }
            AbstractC7595a<K, T> abstractC7595a = this.f27482d;
            T mo26159b = z ? abstractC7595a.get(mo13753u) : abstractC7595a.mo26159b(mo13753u);
            if (mo26159b != null) {
                return mo26159b;
            }
            T mo13752t3 = mo13752t(cursor, i);
            mo26139b(mo13753u, mo13752t3, z);
            return mo13752t3;
        }
    }

    /* renamed from: p */
    protected T mo26148p(Cursor cursor) {
        if (!cursor.moveToFirst()) {
            return null;
        }
        if (cursor.isLast()) {
            return mo26147o(cursor, 0, true);
        }
        throw new C7591d("Expected unique result, but count was " + cursor.getCount());
    }

    /* renamed from: q */
    public T mo26149q(Cursor cursor) {
        try {
            return mo26148p(cursor);
        } finally {
            cursor.close();
        }
    }

    /* renamed from: s */
    public C7615g<T> mo26150s() {
        return C7615g.m32386h(this);
    }

    /* renamed from: t */
    protected abstract T mo13752t(Cursor cursor, int i);

    /* renamed from: u */
    protected abstract K mo13753u(Cursor cursor, int i);

    /* renamed from: v */
    protected abstract K mo13754v(T t, long j);

    /* renamed from: w */
    protected void mo26151w(T t, long j, boolean z) {
        if (j != -1) {
            mo26139b(mo13754v(t, j), t, z);
        } else {
            C7592e.m32328c("Could not insert row (executeInsert returned -1)");
        }
    }
}
