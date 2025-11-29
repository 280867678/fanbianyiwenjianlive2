package androidx.work.impl.n;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.c2.c;
import androidx.room.e1;
import androidx.room.t1;
import b.k.a.h;
import java.util.ArrayList;
import java.util.List;

/* compiled from: WorkNameDao_Impl.java */
/* loaded from: classes.dex */
public final class n implements m {

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f2296a;

    /* renamed from: b  reason: collision with root package name */
    private final e1<l> f2297b;

    /* compiled from: WorkNameDao_Impl.java */
    /* loaded from: classes.dex */
    class a extends e1<l> {
        a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        /* renamed from: a */
        public void bind(h hVar, l lVar) {
            String str = lVar.f2294a;
            if (str == null) {
                hVar.d(1);
            } else {
                hVar.a(1, str);
            }
            String str2 = lVar.f2295b;
            if (str2 == null) {
                hVar.d(2);
            } else {
                hVar.a(2, str2);
            }
        }

        @Override // androidx.room.y1
        public String createQuery() {
            return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
        }
    }

    public n(RoomDatabase roomDatabase) {
        this.f2296a = roomDatabase;
        this.f2297b = new a(roomDatabase);
    }

    @Override // androidx.work.impl.n.m
    public void a(l lVar) {
        this.f2296a.assertNotSuspendingTransaction();
        this.f2296a.beginTransaction();
        try {
            this.f2297b.insert((e1<l>) lVar);
            this.f2296a.setTransactionSuccessful();
        } finally {
            this.f2296a.endTransaction();
        }
    }

    @Override // androidx.work.impl.n.m
    public List<String> b(String str) {
        t1 b2 = t1.b("SELECT name FROM workname WHERE work_spec_id=?", 1);
        if (str == null) {
            b2.d(1);
        } else {
            b2.a(1, str);
        }
        this.f2296a.assertNotSuspendingTransaction();
        Cursor a2 = c.a(this.f2296a, b2, false, null);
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

    @Override // androidx.work.impl.n.m
    public List<String> a(String str) {
        t1 b2 = t1.b("SELECT work_spec_id FROM workname WHERE name=?", 1);
        if (str == null) {
            b2.d(1);
        } else {
            b2.a(1, str);
        }
        this.f2296a.assertNotSuspendingTransaction();
        Cursor a2 = c.a(this.f2296a, b2, false, null);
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
