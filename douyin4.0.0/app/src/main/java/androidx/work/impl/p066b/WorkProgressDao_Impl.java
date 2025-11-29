package androidx.work.impl.p066b;

import android.database.Cursor;
import androidx.p046h.p047a.SupportSQLiteStatement;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.p059c.DBUtil;
import androidx.room.p059c.StringUtil;
import androidx.work.Data;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.work.impl.b.q */
/* loaded from: classes.dex */
public final class WorkProgressDao_Impl implements WorkProgressDao {

    /* renamed from: a */
    private final RoomDatabase f9577a;

    /* renamed from: b */
    private final EntityInsertionAdapter<WorkProgress> f9578b;

    /* renamed from: c */
    private final SharedSQLiteStatement f9579c;

    /* renamed from: d */
    private final SharedSQLiteStatement f9580d;

    public WorkProgressDao_Impl(RoomDatabase roomDatabase) {
        this.f9577a = roomDatabase;
        this.f9578b = new EntityInsertionAdapter<WorkProgress>(roomDatabase) { // from class: androidx.work.impl.b.q.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
            }

            /* renamed from: a */
            public void bind(SupportSQLiteStatement hVar, WorkProgress oVar) {
                if (oVar.f9575a == null) {
                    hVar.mo35874a(1);
                } else {
                    hVar.mo35871a(1, oVar.f9575a);
                }
                byte[] a = Data.m34910a(oVar.f9576b);
                if (a == null) {
                    hVar.mo35874a(2);
                } else {
                    hVar.mo35870a(2, a);
                }
            }
        };
        this.f9579c = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.b.q.2
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE from WorkProgress where work_spec_id=?";
            }
        };
        this.f9580d = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.b.q.3
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM WorkProgress";
            }
        };
    }

    @Override // androidx.work.impl.p066b.WorkProgressDao
    /* renamed from: a */
    public void mo34756a(WorkProgress oVar) {
        this.f9577a.assertNotSuspendingTransaction();
        this.f9577a.beginTransaction();
        try {
            this.f9578b.insert((EntityInsertionAdapter<WorkProgress>) oVar);
            this.f9577a.setTransactionSuccessful();
        } finally {
            this.f9577a.endTransaction();
        }
    }

    @Override // androidx.work.impl.p066b.WorkProgressDao
    /* renamed from: a */
    public void mo34755a(String str) {
        this.f9577a.assertNotSuspendingTransaction();
        SupportSQLiteStatement acquire = this.f9579c.acquire();
        if (str == null) {
            acquire.mo35874a(1);
        } else {
            acquire.mo35871a(1, str);
        }
        this.f9577a.beginTransaction();
        try {
            acquire.mo37228b();
            this.f9577a.setTransactionSuccessful();
        } finally {
            this.f9577a.endTransaction();
            this.f9579c.release(acquire);
        }
    }

    @Override // androidx.work.impl.p066b.WorkProgressDao
    /* renamed from: a */
    public void mo34757a() {
        this.f9577a.assertNotSuspendingTransaction();
        SupportSQLiteStatement acquire = this.f9580d.acquire();
        this.f9577a.beginTransaction();
        try {
            acquire.mo37228b();
            this.f9577a.setTransactionSuccessful();
        } finally {
            this.f9577a.endTransaction();
            this.f9580d.release(acquire);
        }
    }

    @Override // androidx.work.impl.p066b.WorkProgressDao
    /* renamed from: b */
    public Data mo34753b(String str) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m35879a("SELECT progress FROM WorkProgress WHERE work_spec_id=?", 1);
        if (str == null) {
            a.mo35874a(1);
        } else {
            a.mo35871a(1, str);
        }
        this.f9577a.assertNotSuspendingTransaction();
        Data dVar = null;
        Cursor a2 = DBUtil.m35958a(this.f9577a, a, false, null);
        try {
            if (a2.moveToFirst()) {
                dVar = Data.m34901a(a2.getBlob(0));
            }
            return dVar;
        } finally {
            a2.close();
            a.m35883a();
        }
    }

    @Override // androidx.work.impl.p066b.WorkProgressDao
    /* renamed from: a */
    public List<Data> mo34754a(List<String> list) {
        StringBuilder a = StringUtil.m35949a();
        a.append("SELECT progress FROM WorkProgress WHERE work_spec_id IN (");
        int size = list.size();
        StringUtil.m35947a(a, size);
        a.append(")");
        RoomSQLiteQuery a2 = RoomSQLiteQuery.m35879a(a.toString(), size + 0);
        int i = 1;
        for (String str : list) {
            if (str == null) {
                a2.mo35874a(i);
            } else {
                a2.mo35871a(i, str);
            }
            i++;
        }
        this.f9577a.assertNotSuspendingTransaction();
        Cursor a3 = DBUtil.m35958a(this.f9577a, a2, false, null);
        try {
            ArrayList arrayList = new ArrayList(a3.getCount());
            while (a3.moveToNext()) {
                arrayList.add(Data.m34901a(a3.getBlob(0)));
            }
            return arrayList;
        } finally {
            a3.close();
            a2.m35883a();
        }
    }
}
