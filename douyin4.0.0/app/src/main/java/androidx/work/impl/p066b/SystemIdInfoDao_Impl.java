package androidx.work.impl.p066b;

import android.database.Cursor;
import androidx.p046h.p047a.SupportSQLiteStatement;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.p059c.CursorUtil;
import androidx.room.p059c.DBUtil;

/* renamed from: androidx.work.impl.b.k */
/* loaded from: classes.dex */
public final class SystemIdInfoDao_Impl implements SystemIdInfoDao {

    /* renamed from: a */
    private final RoomDatabase f9565a;

    /* renamed from: b */
    private final EntityInsertionAdapter<SystemIdInfo> f9566b;

    /* renamed from: c */
    private final SharedSQLiteStatement f9567c;

    public SystemIdInfoDao_Impl(RoomDatabase roomDatabase) {
        this.f9565a = roomDatabase;
        this.f9566b = new EntityInsertionAdapter<SystemIdInfo>(roomDatabase) { // from class: androidx.work.impl.b.k.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`system_id`) VALUES (?,?)";
            }

            /* renamed from: a */
            public void bind(SupportSQLiteStatement hVar, SystemIdInfo iVar) {
                if (iVar.f9563a == null) {
                    hVar.mo35874a(1);
                } else {
                    hVar.mo35871a(1, iVar.f9563a);
                }
                hVar.mo35872a(2, iVar.f9564b);
            }
        };
        this.f9567c = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.b.k.2
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM SystemIdInfo where work_spec_id=?";
            }
        };
    }

    @Override // androidx.work.impl.p066b.SystemIdInfoDao
    /* renamed from: a */
    public void mo34765a(SystemIdInfo iVar) {
        this.f9565a.assertNotSuspendingTransaction();
        this.f9565a.beginTransaction();
        try {
            this.f9566b.insert((EntityInsertionAdapter<SystemIdInfo>) iVar);
            this.f9565a.setTransactionSuccessful();
        } finally {
            this.f9565a.endTransaction();
        }
    }

    @Override // androidx.work.impl.p066b.SystemIdInfoDao
    /* renamed from: b */
    public void mo34763b(String str) {
        this.f9565a.assertNotSuspendingTransaction();
        SupportSQLiteStatement acquire = this.f9567c.acquire();
        if (str == null) {
            acquire.mo35874a(1);
        } else {
            acquire.mo35871a(1, str);
        }
        this.f9565a.beginTransaction();
        try {
            acquire.mo37228b();
            this.f9565a.setTransactionSuccessful();
        } finally {
            this.f9565a.endTransaction();
            this.f9567c.release(acquire);
        }
    }

    @Override // androidx.work.impl.p066b.SystemIdInfoDao
    /* renamed from: a */
    public SystemIdInfo mo34764a(String str) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m35879a("SELECT `SystemIdInfo`.`work_spec_id` AS `work_spec_id`, `SystemIdInfo`.`system_id` AS `system_id` FROM SystemIdInfo WHERE work_spec_id=?", 1);
        if (str == null) {
            a.mo35874a(1);
        } else {
            a.mo35871a(1, str);
        }
        this.f9565a.assertNotSuspendingTransaction();
        SystemIdInfo iVar = null;
        Cursor a2 = DBUtil.m35958a(this.f9565a, a, false, null);
        try {
            int b = CursorUtil.m35962b(a2, "work_spec_id");
            int b2 = CursorUtil.m35962b(a2, "system_id");
            if (a2.moveToFirst()) {
                iVar = new SystemIdInfo(a2.getString(b), a2.getInt(b2));
            }
            return iVar;
        } finally {
            a2.close();
            a.m35883a();
        }
    }
}
