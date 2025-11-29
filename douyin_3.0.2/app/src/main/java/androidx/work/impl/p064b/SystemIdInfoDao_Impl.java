package androidx.work.impl.p064b;

import android.database.Cursor;
import androidx.p043h.p044a.SupportSQLiteStatement;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;

/* renamed from: androidx.work.impl.b.f */
/* loaded from: classes.dex */
public final class SystemIdInfoDao_Impl implements SystemIdInfoDao {

    /* renamed from: a */
    private final RoomDatabase f8159a;

    /* renamed from: b */
    private final EntityInsertionAdapter f8160b;

    /* renamed from: c */
    private final SharedSQLiteStatement f8161c;

    public SystemIdInfoDao_Impl(RoomDatabase roomDatabase) {
        this.f8159a = roomDatabase;
        this.f8160b = new EntityInsertionAdapter<SystemIdInfo>(roomDatabase) { // from class: androidx.work.impl.b.f.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `SystemIdInfo`(`work_spec_id`,`system_id`) VALUES (?,?)";
            }

            /* renamed from: a */
            public void bind(SupportSQLiteStatement hVar, SystemIdInfo dVar) {
                if (dVar.f8157a == null) {
                    hVar.mo31877a(1);
                } else {
                    hVar.mo31874a(1, dVar.f8157a);
                }
                hVar.mo31875a(2, dVar.f8158b);
            }
        };
        this.f8161c = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.b.f.2
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM SystemIdInfo where work_spec_id=?";
            }
        };
    }

    @Override // androidx.work.impl.p064b.SystemIdInfoDao
    /* renamed from: a */
    public void mo30809a(SystemIdInfo dVar) {
        this.f8159a.beginTransaction();
        try {
            this.f8160b.insert((EntityInsertionAdapter) dVar);
            this.f8159a.setTransactionSuccessful();
        } finally {
            this.f8159a.endTransaction();
        }
    }

    @Override // androidx.work.impl.p064b.SystemIdInfoDao
    /* renamed from: b */
    public void mo30807b(String str) {
        SupportSQLiteStatement acquire = this.f8161c.acquire();
        this.f8159a.beginTransaction();
        try {
            if (str == null) {
                acquire.mo31877a(1);
            } else {
                acquire.mo31874a(1, str);
            }
            acquire.mo33547b();
            this.f8159a.setTransactionSuccessful();
        } finally {
            this.f8159a.endTransaction();
            this.f8161c.release(acquire);
        }
    }

    @Override // androidx.work.impl.p064b.SystemIdInfoDao
    /* renamed from: a */
    public SystemIdInfo mo30808a(String str) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m31882a("SELECT * FROM SystemIdInfo WHERE work_spec_id=?", 1);
        if (str == null) {
            a.mo31877a(1);
        } else {
            a.mo31874a(1, str);
        }
        Cursor query = this.f8159a.query(a);
        try {
            return query.moveToFirst() ? new SystemIdInfo(query.getString(query.getColumnIndexOrThrow("work_spec_id")), query.getInt(query.getColumnIndexOrThrow("system_id"))) : null;
        } finally {
            query.close();
            a.m31886a();
        }
    }
}
