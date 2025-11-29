package androidx.work.impl.p064b;

import android.database.Cursor;
import androidx.p043h.p044a.SupportSQLiteStatement;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.work.impl.b.i */
/* loaded from: classes.dex */
public final class WorkNameDao_Impl implements WorkNameDao {

    /* renamed from: a */
    private final RoomDatabase f8166a;

    /* renamed from: b */
    private final EntityInsertionAdapter f8167b;

    public WorkNameDao_Impl(RoomDatabase roomDatabase) {
        this.f8166a = roomDatabase;
        this.f8167b = new EntityInsertionAdapter<WorkName>(roomDatabase) { // from class: androidx.work.impl.b.i.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR IGNORE INTO `WorkName`(`name`,`work_spec_id`) VALUES (?,?)";
            }

            /* renamed from: a */
            public void bind(SupportSQLiteStatement hVar, WorkName gVar) {
                if (gVar.f8164a == null) {
                    hVar.mo31877a(1);
                } else {
                    hVar.mo31874a(1, gVar.f8164a);
                }
                if (gVar.f8165b == null) {
                    hVar.mo31877a(2);
                } else {
                    hVar.mo31874a(2, gVar.f8165b);
                }
            }
        };
    }

    @Override // androidx.work.impl.p064b.WorkNameDao
    /* renamed from: a */
    public void mo30805a(WorkName gVar) {
        this.f8166a.beginTransaction();
        try {
            this.f8167b.insert((EntityInsertionAdapter) gVar);
            this.f8166a.setTransactionSuccessful();
        } finally {
            this.f8166a.endTransaction();
        }
    }

    @Override // androidx.work.impl.p064b.WorkNameDao
    /* renamed from: a */
    public List<String> mo30804a(String str) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m31882a("SELECT work_spec_id FROM workname WHERE name=?", 1);
        if (str == null) {
            a.mo31877a(1);
        } else {
            a.mo31874a(1, str);
        }
        Cursor query = this.f8166a.query(a);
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
