package androidx.work.impl.n;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.c2.c;
import androidx.room.e1;
import androidx.room.t1;
import b.k.a.h;
import java.util.ArrayList;
import java.util.List;

/* compiled from: WorkTagDao_Impl.java */
/* loaded from: classes.dex */
public final class w implements v {

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f2339a;

    /* renamed from: b  reason: collision with root package name */
    private final e1<u> f2340b;

    /* compiled from: WorkTagDao_Impl.java */
    /* loaded from: classes.dex */
    class a extends e1<u> {
        a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        /* renamed from: a */
        public void bind(h hVar, u uVar) {
            String str = uVar.f2337a;
            if (str == null) {
                hVar.d(1);
            } else {
                hVar.a(1, str);
            }
            String str2 = uVar.f2338b;
            if (str2 == null) {
                hVar.d(2);
            } else {
                hVar.a(2, str2);
            }
        }

        @Override // androidx.room.y1
        public String createQuery() {
            return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }
    }

    public w(RoomDatabase roomDatabase) {
        this.f2339a = roomDatabase;
        this.f2340b = new a(roomDatabase);
    }

    @Override // androidx.work.impl.n.v
    public void a(u uVar) {
        this.f2339a.assertNotSuspendingTransaction();
        this.f2339a.beginTransaction();
        try {
            this.f2340b.insert((e1<u>) uVar);
            this.f2339a.setTransactionSuccessful();
        } finally {
            this.f2339a.endTransaction();
        }
    }

    @Override // androidx.work.impl.n.v
    public List<String> b(String str) {
        t1 b2 = t1.b("SELECT work_spec_id FROM worktag WHERE tag=?", 1);
        if (str == null) {
            b2.d(1);
        } else {
            b2.a(1, str);
        }
        this.f2339a.assertNotSuspendingTransaction();
        Cursor a2 = c.a(this.f2339a, b2, false, null);
        try {
            ArrayList arrayList = new ArrayList(a2.getCount());
            while (a2.moveToNext()) {
                arrayList.add(a2.getString(0));
            }
            return arrayList;
        } finally {
            a2.close();
            b2.d();
        }
    }

    @Override // androidx.work.impl.n.v
    public List<String> a(String str) {
        t1 b2 = t1.b("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?", 1);
        if (str == null) {
            b2.d(1);
        } else {
            b2.a(1, str);
        }
        this.f2339a.assertNotSuspendingTransaction();
        Cursor a2 = c.a(this.f2339a, b2, false, null);
        try {
            ArrayList arrayList = new ArrayList(a2.getCount());
            while (a2.moveToNext()) {
                arrayList.add(a2.getString(0));
            }
            return arrayList;
        } finally {
            a2.close();
            b2.d();
        }
    }
}
