package androidx.work.impl.n;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.c2.g;
import androidx.room.e1;
import androidx.room.t1;
import androidx.room.y1;
import androidx.work.d;
import b.k.a.h;
import java.util.ArrayList;
import java.util.List;

/* compiled from: WorkProgressDao_Impl.java */
/* loaded from: classes.dex */
public final class q implements p {

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f2301a;

    /* renamed from: b  reason: collision with root package name */
    private final e1<o> f2302b;

    /* renamed from: c  reason: collision with root package name */
    private final y1 f2303c;

    /* renamed from: d  reason: collision with root package name */
    private final y1 f2304d;

    /* compiled from: WorkProgressDao_Impl.java */
    /* loaded from: classes.dex */
    class a extends e1<o> {
        a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        /* renamed from: a */
        public void bind(h hVar, o oVar) {
            String str = oVar.f2299a;
            if (str == null) {
                hVar.d(1);
            } else {
                hVar.a(1, str);
            }
            byte[] a2 = d.a(oVar.f2300b);
            if (a2 == null) {
                hVar.d(2);
            } else {
                hVar.a(2, a2);
            }
        }

        @Override // androidx.room.y1
        public String createQuery() {
            return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
        }
    }

    /* compiled from: WorkProgressDao_Impl.java */
    /* loaded from: classes.dex */
    class b extends y1 {
        b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.y1
        public String createQuery() {
            return "DELETE from WorkProgress where work_spec_id=?";
        }
    }

    /* compiled from: WorkProgressDao_Impl.java */
    /* loaded from: classes.dex */
    class c extends y1 {
        c(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.y1
        public String createQuery() {
            return "DELETE FROM WorkProgress";
        }
    }

    public q(RoomDatabase roomDatabase) {
        this.f2301a = roomDatabase;
        this.f2302b = new a(roomDatabase);
        this.f2303c = new b(roomDatabase);
        this.f2304d = new c(roomDatabase);
    }

    @Override // androidx.work.impl.n.p
    public void a(o oVar) {
        this.f2301a.assertNotSuspendingTransaction();
        this.f2301a.beginTransaction();
        try {
            this.f2302b.insert((e1<o>) oVar);
            this.f2301a.setTransactionSuccessful();
        } finally {
            this.f2301a.endTransaction();
        }
    }

    @Override // androidx.work.impl.n.p
    public void delete(String str) {
        this.f2301a.assertNotSuspendingTransaction();
        h acquire = this.f2303c.acquire();
        if (str == null) {
            acquire.d(1);
        } else {
            acquire.a(1, str);
        }
        this.f2301a.beginTransaction();
        try {
            acquire.v();
            this.f2301a.setTransactionSuccessful();
        } finally {
            this.f2301a.endTransaction();
            this.f2303c.release(acquire);
        }
    }

    @Override // androidx.work.impl.n.p
    public void deleteAll() {
        this.f2301a.assertNotSuspendingTransaction();
        h acquire = this.f2304d.acquire();
        this.f2301a.beginTransaction();
        try {
            acquire.v();
            this.f2301a.setTransactionSuccessful();
        } finally {
            this.f2301a.endTransaction();
            this.f2304d.release(acquire);
        }
    }

    @Override // androidx.work.impl.n.p
    public d a(String str) {
        t1 b2 = t1.b("SELECT progress FROM WorkProgress WHERE work_spec_id=?", 1);
        if (str == null) {
            b2.d(1);
        } else {
            b2.a(1, str);
        }
        this.f2301a.assertNotSuspendingTransaction();
        d dVar = null;
        Cursor a2 = androidx.room.c2.c.a(this.f2301a, b2, false, null);
        try {
            if (a2.moveToFirst()) {
                dVar = d.b(a2.getBlob(0));
            }
            return dVar;
        } finally {
            a2.close();
            b2.d();
        }
    }

    @Override // androidx.work.impl.n.p
    public List<d> a(List<String> list) {
        StringBuilder a2 = g.a();
        a2.append("SELECT progress FROM WorkProgress WHERE work_spec_id IN (");
        int size = list.size();
        g.a(a2, size);
        a2.append(")");
        t1 b2 = t1.b(a2.toString(), size + 0);
        int i = 1;
        for (String str : list) {
            if (str == null) {
                b2.d(i);
            } else {
                b2.a(i, str);
            }
            i++;
        }
        this.f2301a.assertNotSuspendingTransaction();
        Cursor a3 = androidx.room.c2.c.a(this.f2301a, b2, false, null);
        try {
            ArrayList arrayList = new ArrayList(a3.getCount());
            while (a3.moveToNext()) {
                arrayList.add(d.b(a3.getBlob(0)));
            }
            return arrayList;
        } finally {
            a3.close();
            b2.d();
        }
    }
}
