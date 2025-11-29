package androidx.work.impl.n;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.c2.c;
import androidx.room.e1;
import androidx.room.t1;
import androidx.room.y1;
import b.k.a.h;

/* compiled from: SystemIdInfoDao_Impl.java */
/* loaded from: classes.dex */
public final class k implements j {

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f2289a;

    /* renamed from: b  reason: collision with root package name */
    private final e1<i> f2290b;

    /* renamed from: c  reason: collision with root package name */
    private final y1 f2291c;

    /* compiled from: SystemIdInfoDao_Impl.java */
    /* loaded from: classes.dex */
    class a extends e1<i> {
        a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        /* renamed from: a */
        public void bind(h hVar, i iVar) {
            String str = iVar.f2287a;
            if (str == null) {
                hVar.d(1);
            } else {
                hVar.a(1, str);
            }
            hVar.a(2, iVar.f2288b);
        }

        @Override // androidx.room.y1
        public String createQuery() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`system_id`) VALUES (?,?)";
        }
    }

    /* compiled from: SystemIdInfoDao_Impl.java */
    /* loaded from: classes.dex */
    class b extends y1 {
        b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.y1
        public String createQuery() {
            return "DELETE FROM SystemIdInfo where work_spec_id=?";
        }
    }

    public k(RoomDatabase roomDatabase) {
        this.f2289a = roomDatabase;
        this.f2290b = new a(roomDatabase);
        this.f2291c = new b(roomDatabase);
    }

    @Override // androidx.work.impl.n.j
    public void a(i iVar) {
        this.f2289a.assertNotSuspendingTransaction();
        this.f2289a.beginTransaction();
        try {
            this.f2290b.insert((e1<i>) iVar);
            this.f2289a.setTransactionSuccessful();
        } finally {
            this.f2289a.endTransaction();
        }
    }

    @Override // androidx.work.impl.n.j
    public void b(String str) {
        this.f2289a.assertNotSuspendingTransaction();
        h acquire = this.f2291c.acquire();
        if (str == null) {
            acquire.d(1);
        } else {
            acquire.a(1, str);
        }
        this.f2289a.beginTransaction();
        try {
            acquire.v();
            this.f2289a.setTransactionSuccessful();
        } finally {
            this.f2289a.endTransaction();
            this.f2291c.release(acquire);
        }
    }

    @Override // androidx.work.impl.n.j
    public i a(String str) {
        t1 b2 = t1.b("SELECT `SystemIdInfo`.`work_spec_id` AS `work_spec_id`, `SystemIdInfo`.`system_id` AS `system_id` FROM SystemIdInfo WHERE work_spec_id=?", 1);
        if (str == null) {
            b2.d(1);
        } else {
            b2.a(1, str);
        }
        this.f2289a.assertNotSuspendingTransaction();
        i iVar = null;
        Cursor a2 = c.a(this.f2289a, b2, false, null);
        try {
            int c2 = androidx.room.c2.b.c(a2, "work_spec_id");
            int c3 = androidx.room.c2.b.c(a2, "system_id");
            if (a2.moveToFirst()) {
                iVar = new i(a2.getString(c2), a2.getInt(c3));
            }
            return iVar;
        } finally {
            a2.close();
            b2.d();
        }
    }
}
