package androidx.work.impl.n;

import android.database.Cursor;
import androidx.lifecycle.LiveData;
import androidx.room.RoomDatabase;
import androidx.room.c2.c;
import androidx.room.e1;
import androidx.room.t1;
import b.k.a.h;
import java.util.concurrent.Callable;

/* compiled from: PreferenceDao_Impl.java */
/* loaded from: classes.dex */
public final class f implements e {

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f2279a;

    /* renamed from: b  reason: collision with root package name */
    private final e1<d> f2280b;

    /* compiled from: PreferenceDao_Impl.java */
    /* loaded from: classes.dex */
    class a extends e1<d> {
        a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        /* renamed from: a */
        public void bind(h hVar, d dVar) {
            String str = dVar.f2277a;
            if (str == null) {
                hVar.d(1);
            } else {
                hVar.a(1, str);
            }
            Long l = dVar.f2278b;
            if (l == null) {
                hVar.d(2);
            } else {
                hVar.a(2, l.longValue());
            }
        }

        @Override // androidx.room.y1
        public String createQuery() {
            return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
        }
    }

    /* compiled from: PreferenceDao_Impl.java */
    /* loaded from: classes.dex */
    class b implements Callable<Long> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ t1 f2282a;

        b(t1 t1Var) {
            this.f2282a = t1Var;
        }

        protected void finalize() {
            this.f2282a.d();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Long call() throws Exception {
            Long l = null;
            Cursor a2 = c.a(f.this.f2279a, this.f2282a, false, null);
            try {
                if (a2.moveToFirst() && !a2.isNull(0)) {
                    l = Long.valueOf(a2.getLong(0));
                }
                return l;
            } finally {
                a2.close();
            }
        }
    }

    public f(RoomDatabase roomDatabase) {
        this.f2279a = roomDatabase;
        this.f2280b = new a(roomDatabase);
    }

    @Override // androidx.work.impl.n.e
    public Long b(String str) {
        t1 b2 = t1.b("SELECT long_value FROM Preference where `key`=?", 1);
        if (str == null) {
            b2.d(1);
        } else {
            b2.a(1, str);
        }
        this.f2279a.assertNotSuspendingTransaction();
        Long l = null;
        Cursor a2 = c.a(this.f2279a, b2, false, null);
        try {
            if (a2.moveToFirst() && !a2.isNull(0)) {
                l = Long.valueOf(a2.getLong(0));
            }
            return l;
        } finally {
            a2.close();
            b2.d();
        }
    }

    @Override // androidx.work.impl.n.e
    public void a(d dVar) {
        this.f2279a.assertNotSuspendingTransaction();
        this.f2279a.beginTransaction();
        try {
            this.f2280b.insert((e1<d>) dVar);
            this.f2279a.setTransactionSuccessful();
        } finally {
            this.f2279a.endTransaction();
        }
    }

    @Override // androidx.work.impl.n.e
    public LiveData<Long> a(String str) {
        t1 b2 = t1.b("SELECT long_value FROM Preference where `key`=?", 1);
        if (str == null) {
            b2.d(1);
        } else {
            b2.a(1, str);
        }
        return this.f2279a.getInvalidationTracker().a(new String[]{"Preference"}, false, (Callable) new b(b2));
    }
}
