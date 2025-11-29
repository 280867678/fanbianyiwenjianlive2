package androidx.work.impl.p066b;

import android.database.Cursor;
import androidx.p046h.p047a.SupportSQLiteStatement;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.p059c.DBUtil;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.work.impl.b.n */
/* loaded from: classes.dex */
public final class WorkNameDao_Impl implements WorkNameDao {

    /* renamed from: a */
    private final RoomDatabase f9572a;

    /* renamed from: b */
    private final EntityInsertionAdapter<WorkName> f9573b;

    public WorkNameDao_Impl(RoomDatabase roomDatabase) {
        this.f9572a = roomDatabase;
        this.f9573b = new EntityInsertionAdapter<WorkName>(roomDatabase) { // from class: androidx.work.impl.b.n.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
            }

            /* renamed from: a */
            public void bind(SupportSQLiteStatement hVar, WorkName lVar) {
                if (lVar.f9570a == null) {
                    hVar.mo35874a(1);
                } else {
                    hVar.mo35871a(1, lVar.f9570a);
                }
                if (lVar.f9571b == null) {
                    hVar.mo35874a(2);
                } else {
                    hVar.mo35871a(2, lVar.f9571b);
                }
            }
        };
    }

    @Override // androidx.work.impl.p066b.WorkNameDao
    /* renamed from: a */
    public void mo34761a(WorkName lVar) {
        this.f9572a.assertNotSuspendingTransaction();
        this.f9572a.beginTransaction();
        try {
            this.f9573b.insert((EntityInsertionAdapter<WorkName>) lVar);
            this.f9572a.setTransactionSuccessful();
        } finally {
            this.f9572a.endTransaction();
        }
    }

    @Override // androidx.work.impl.p066b.WorkNameDao
    /* renamed from: a */
    public List<String> mo34760a(String str) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m35879a("SELECT work_spec_id FROM workname WHERE name=?", 1);
        if (str == null) {
            a.mo35874a(1);
        } else {
            a.mo35871a(1, str);
        }
        this.f9572a.assertNotSuspendingTransaction();
        Cursor a2 = DBUtil.m35958a(this.f9572a, a, false, null);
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

    @Override // androidx.work.impl.p066b.WorkNameDao
    /* renamed from: b */
    public List<String> mo34759b(String str) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m35879a("SELECT name FROM workname WHERE work_spec_id=?", 1);
        if (str == null) {
            a.mo35874a(1);
        } else {
            a.mo35871a(1, str);
        }
        this.f9572a.assertNotSuspendingTransaction();
        Cursor a2 = DBUtil.m35958a(this.f9572a, a, false, null);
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
