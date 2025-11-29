package androidx.work.impl.n;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.e1;
import androidx.room.t1;
import b.k.a.h;
import java.util.ArrayList;
import java.util.List;

/* compiled from: DependencyDao_Impl.java */
/* loaded from: classes.dex */
public final class c implements b {

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f2274a;

    /* renamed from: b  reason: collision with root package name */
    private final e1<androidx.work.impl.n.a> f2275b;

    /* compiled from: DependencyDao_Impl.java */
    /* loaded from: classes.dex */
    class a extends e1<androidx.work.impl.n.a> {
        a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        /* renamed from: a */
        public void bind(h hVar, androidx.work.impl.n.a aVar) {
            String str = aVar.f2272a;
            if (str == null) {
                hVar.d(1);
            } else {
                hVar.a(1, str);
            }
            String str2 = aVar.f2273b;
            if (str2 == null) {
                hVar.d(2);
            } else {
                hVar.a(2, str2);
            }
        }

        @Override // androidx.room.y1
        public String createQuery() {
            return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
        }
    }

    public c(RoomDatabase roomDatabase) {
        this.f2274a = roomDatabase;
        this.f2275b = new a(roomDatabase);
    }

    @Override // androidx.work.impl.n.b
    public void a(androidx.work.impl.n.a aVar) {
        this.f2274a.assertNotSuspendingTransaction();
        this.f2274a.beginTransaction();
        try {
            this.f2275b.insert((e1<androidx.work.impl.n.a>) aVar);
            this.f2274a.setTransactionSuccessful();
        } finally {
            this.f2274a.endTransaction();
        }
    }

    @Override // androidx.work.impl.n.b
    public boolean b(String str) {
        t1 b2 = t1.b("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
        if (str == null) {
            b2.d(1);
        } else {
            b2.a(1, str);
        }
        this.f2274a.assertNotSuspendingTransaction();
        boolean z = false;
        Cursor a2 = androidx.room.c2.c.a(this.f2274a, b2, false, null);
        try {
            if (a2.moveToFirst()) {
                if (a2.getInt(0) != 0) {
                    z = true;
                }
            }
            return z;
        } finally {
            a2.close();
            b2.d();
        }
    }

    @Override // androidx.work.impl.n.b
    public boolean c(String str) {
        t1 b2 = t1.b("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            b2.d(1);
        } else {
            b2.a(1, str);
        }
        this.f2274a.assertNotSuspendingTransaction();
        boolean z = false;
        Cursor a2 = androidx.room.c2.c.a(this.f2274a, b2, false, null);
        try {
            if (a2.moveToFirst()) {
                if (a2.getInt(0) != 0) {
                    z = true;
                }
            }
            return z;
        } finally {
            a2.close();
            b2.d();
        }
    }

    @Override // androidx.work.impl.n.b
    public List<String> d(String str) {
        t1 b2 = t1.b("SELECT prerequisite_id FROM dependency WHERE work_spec_id=?", 1);
        if (str == null) {
            b2.d(1);
        } else {
            b2.a(1, str);
        }
        this.f2274a.assertNotSuspendingTransaction();
        Cursor a2 = androidx.room.c2.c.a(this.f2274a, b2, false, null);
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

    @Override // androidx.work.impl.n.b
    public List<String> a(String str) {
        t1 b2 = t1.b("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            b2.d(1);
        } else {
            b2.a(1, str);
        }
        this.f2274a.assertNotSuspendingTransaction();
        Cursor a2 = androidx.room.c2.c.a(this.f2274a, b2, false, null);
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
