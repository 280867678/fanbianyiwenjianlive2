package androidx.work.impl.p064b;

import android.database.Cursor;
import androidx.p043h.p044a.SupportSQLiteStatement;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.work.impl.b.o */
/* loaded from: classes.dex */
public final class WorkTagDao_Impl implements WorkTagDao {

    /* renamed from: a */
    private final RoomDatabase f8227a;

    /* renamed from: b */
    private final EntityInsertionAdapter f8228b;

    public WorkTagDao_Impl(RoomDatabase roomDatabase) {
        this.f8227a = roomDatabase;
        this.f8228b = new EntityInsertionAdapter<WorkTag>(roomDatabase) { // from class: androidx.work.impl.b.o.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR IGNORE INTO `WorkTag`(`tag`,`work_spec_id`) VALUES (?,?)";
            }

            /* renamed from: a */
            public void bind(SupportSQLiteStatement hVar, WorkTag mVar) {
                if (mVar.f8225a == null) {
                    hVar.mo31877a(1);
                } else {
                    hVar.mo31874a(1, mVar.f8225a);
                }
                if (mVar.f8226b == null) {
                    hVar.mo31877a(2);
                } else {
                    hVar.mo31874a(2, mVar.f8226b);
                }
            }
        };
    }

    @Override // androidx.work.impl.p064b.WorkTagDao
    /* renamed from: a */
    public void mo30757a(WorkTag mVar) {
        this.f8227a.beginTransaction();
        try {
            this.f8228b.insert((EntityInsertionAdapter) mVar);
            this.f8227a.setTransactionSuccessful();
        } finally {
            this.f8227a.endTransaction();
        }
    }

    @Override // androidx.work.impl.p064b.WorkTagDao
    /* renamed from: a */
    public List<String> mo30756a(String str) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m31882a("SELECT work_spec_id FROM worktag WHERE tag=?", 1);
        if (str == null) {
            a.mo31877a(1);
        } else {
            a.mo31874a(1, str);
        }
        Cursor query = this.f8227a.query(a);
        try {
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                arrayList.add(query.getString(0));
            }
            return arrayList;
        } finally {
            query.close();
            a.m31886a();
        }
    }

    @Override // androidx.work.impl.p064b.WorkTagDao
    /* renamed from: b */
    public List<String> mo30755b(String str) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m31882a("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?", 1);
        if (str == null) {
            a.mo31877a(1);
        } else {
            a.mo31874a(1, str);
        }
        Cursor query = this.f8227a.query(a);
        try {
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                arrayList.add(query.getString(0));
            }
            return arrayList;
        } finally {
            query.close();
            a.m31886a();
        }
    }
}
