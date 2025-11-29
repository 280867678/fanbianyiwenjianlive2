package androidx.work.impl.p066b;

import android.database.Cursor;
import androidx.p046h.p047a.SupportSQLiteStatement;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.p059c.DBUtil;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.work.impl.b.w */
/* loaded from: classes.dex */
public final class WorkTagDao_Impl implements WorkTagDao {

    /* renamed from: a */
    private final RoomDatabase f9639a;

    /* renamed from: b */
    private final EntityInsertionAdapter<WorkTag> f9640b;

    public WorkTagDao_Impl(RoomDatabase roomDatabase) {
        this.f9639a = roomDatabase;
        this.f9640b = new EntityInsertionAdapter<WorkTag>(roomDatabase) { // from class: androidx.work.impl.b.w.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
            }

            /* renamed from: a */
            public void bind(SupportSQLiteStatement hVar, WorkTag uVar) {
                if (uVar.f9637a == null) {
                    hVar.mo35874a(1);
                } else {
                    hVar.mo35871a(1, uVar.f9637a);
                }
                if (uVar.f9638b == null) {
                    hVar.mo35874a(2);
                } else {
                    hVar.mo35871a(2, uVar.f9638b);
                }
            }
        };
    }

    @Override // androidx.work.impl.p066b.WorkTagDao
    /* renamed from: a */
    public void mo34702a(WorkTag uVar) {
        this.f9639a.assertNotSuspendingTransaction();
        this.f9639a.beginTransaction();
        try {
            this.f9640b.insert((EntityInsertionAdapter<WorkTag>) uVar);
            this.f9639a.setTransactionSuccessful();
        } finally {
            this.f9639a.endTransaction();
        }
    }

    @Override // androidx.work.impl.p066b.WorkTagDao
    /* renamed from: a */
    public List<String> mo34701a(String str) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m35879a("SELECT work_spec_id FROM worktag WHERE tag=?", 1);
        if (str == null) {
            a.mo35874a(1);
        } else {
            a.mo35871a(1, str);
        }
        this.f9639a.assertNotSuspendingTransaction();
        Cursor a2 = DBUtil.m35958a(this.f9639a, a, false, null);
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

    @Override // androidx.work.impl.p066b.WorkTagDao
    /* renamed from: b */
    public List<String> mo34700b(String str) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m35879a("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?", 1);
        if (str == null) {
            a.mo35874a(1);
        } else {
            a.mo35871a(1, str);
        }
        this.f9639a.assertNotSuspendingTransaction();
        Cursor a2 = DBUtil.m35958a(this.f9639a, a, false, null);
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
}
