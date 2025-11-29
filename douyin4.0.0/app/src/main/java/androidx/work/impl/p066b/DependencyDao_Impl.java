package androidx.work.impl.p066b;

import android.database.Cursor;
import androidx.p046h.p047a.SupportSQLiteStatement;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.p059c.DBUtil;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.work.impl.b.c */
/* loaded from: classes.dex */
public final class DependencyDao_Impl implements DependencyDao {

    /* renamed from: a */
    private final RoomDatabase f9550a;

    /* renamed from: b */
    private final EntityInsertionAdapter<C1313a> f9551b;

    public DependencyDao_Impl(RoomDatabase roomDatabase) {
        this.f9550a = roomDatabase;
        this.f9551b = new EntityInsertionAdapter<C1313a>(roomDatabase) { // from class: androidx.work.impl.b.c.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
            }

            /* renamed from: a */
            public void bind(SupportSQLiteStatement hVar, C1313a aVar) {
                if (aVar.f9548a == null) {
                    hVar.mo35874a(1);
                } else {
                    hVar.mo35871a(1, aVar.f9548a);
                }
                if (aVar.f9549b == null) {
                    hVar.mo35874a(2);
                } else {
                    hVar.mo35871a(2, aVar.f9549b);
                }
            }
        };
    }

    @Override // androidx.work.impl.p066b.DependencyDao
    /* renamed from: a */
    public void mo34785a(C1313a aVar) {
        this.f9550a.assertNotSuspendingTransaction();
        this.f9550a.beginTransaction();
        try {
            this.f9551b.insert((EntityInsertionAdapter<C1313a>) aVar);
            this.f9550a.setTransactionSuccessful();
        } finally {
            this.f9550a.endTransaction();
        }
    }

    @Override // androidx.work.impl.p066b.DependencyDao
    /* renamed from: a */
    public boolean mo34784a(String str) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m35879a("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
        if (str == null) {
            a.mo35874a(1);
        } else {
            a.mo35871a(1, str);
        }
        this.f9550a.assertNotSuspendingTransaction();
        boolean z = false;
        Cursor a2 = DBUtil.m35958a(this.f9550a, a, false, null);
        try {
            if (a2.moveToFirst()) {
                if (a2.getInt(0) != 0) {
                    z = true;
                }
            }
            return z;
        } finally {
            a2.close();
            a.m35883a();
        }
    }

    @Override // androidx.work.impl.p066b.DependencyDao
    /* renamed from: b */
    public List<String> mo34783b(String str) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m35879a("SELECT prerequisite_id FROM dependency WHERE work_spec_id=?", 1);
        if (str == null) {
            a.mo35874a(1);
        } else {
            a.mo35871a(1, str);
        }
        this.f9550a.assertNotSuspendingTransaction();
        Cursor a2 = DBUtil.m35958a(this.f9550a, a, false, null);
        try {
            ArrayList arrayList = new ArrayList(a2.getCount());
            while (a2.moveToNext()) {
                arrayList.add(a2.getString(0));
            }
            return arrayList;
        } finally {
            a2.close();
            a.m35883a();
        }
    }

    @Override // androidx.work.impl.p066b.DependencyDao
    /* renamed from: c */
    public List<String> mo34782c(String str) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m35879a("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            a.mo35874a(1);
        } else {
            a.mo35871a(1, str);
        }
        this.f9550a.assertNotSuspendingTransaction();
        Cursor a2 = DBUtil.m35958a(this.f9550a, a, false, null);
        try {
            ArrayList arrayList = new ArrayList(a2.getCount());
            while (a2.moveToNext()) {
                arrayList.add(a2.getString(0));
            }
            return arrayList;
        } finally {
            a2.close();
            a.m35883a();
        }
    }

    @Override // androidx.work.impl.p066b.DependencyDao
    /* renamed from: d */
    public boolean mo34781d(String str) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m35879a("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            a.mo35874a(1);
        } else {
            a.mo35871a(1, str);
        }
        this.f9550a.assertNotSuspendingTransaction();
        boolean z = false;
        Cursor a2 = DBUtil.m35958a(this.f9550a, a, false, null);
        try {
            if (a2.moveToFirst()) {
                if (a2.getInt(0) != 0) {
                    z = true;
                }
            }
            return z;
        } finally {
            a2.close();
            a.m35883a();
        }
    }
}
