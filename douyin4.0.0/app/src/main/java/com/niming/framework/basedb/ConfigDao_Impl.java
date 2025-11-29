package com.niming.framework.basedb;

import android.database.Cursor;
import androidx.p046h.p047a.SupportSQLiteStatement;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.p059c.CursorUtil;
import androidx.room.p059c.DBUtil;

/* renamed from: com.niming.framework.basedb.g */
/* loaded from: classes2.dex */
public final class ConfigDao_Impl implements ConfigDao {

    /* renamed from: a */
    private final RoomDatabase f28763a;

    /* renamed from: b */
    private final EntityInsertionAdapter<C5152e> f28764b;

    /* renamed from: c */
    private final SharedSQLiteStatement f28765c;

    public ConfigDao_Impl(RoomDatabase roomDatabase) {
        this.f28763a = roomDatabase;
        this.f28764b = new EntityInsertionAdapter<C5152e>(roomDatabase) { // from class: com.niming.framework.basedb.g.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `config_table` (`m_key`,`value`) VALUES (?,?)";
            }

            /* renamed from: a */
            public void bind(SupportSQLiteStatement hVar, C5152e eVar) {
                if (eVar.m12055a() == null) {
                    hVar.mo35874a(1);
                } else {
                    hVar.mo35871a(1, eVar.m12055a());
                }
                if (eVar.m12053b() == null) {
                    hVar.mo35874a(2);
                } else {
                    hVar.mo35871a(2, eVar.m12053b());
                }
            }
        };
        this.f28765c = new SharedSQLiteStatement(roomDatabase) { // from class: com.niming.framework.basedb.g.2
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "delete from config_table where m_key=?";
            }
        };
    }

    @Override // com.niming.framework.basedb.ConfigDao
    /* renamed from: a */
    public void mo12051a(C5152e eVar) {
        this.f28763a.assertNotSuspendingTransaction();
        this.f28763a.beginTransaction();
        try {
            this.f28764b.insert((EntityInsertionAdapter<C5152e>) eVar);
            this.f28763a.setTransactionSuccessful();
        } finally {
            this.f28763a.endTransaction();
        }
    }

    @Override // com.niming.framework.basedb.ConfigDao
    /* renamed from: b */
    public void mo12049b(String str) {
        this.f28763a.assertNotSuspendingTransaction();
        SupportSQLiteStatement acquire = this.f28765c.acquire();
        if (str == null) {
            acquire.mo35874a(1);
        } else {
            acquire.mo35871a(1, str);
        }
        this.f28763a.beginTransaction();
        try {
            acquire.mo37228b();
            this.f28763a.setTransactionSuccessful();
        } finally {
            this.f28763a.endTransaction();
            this.f28765c.release(acquire);
        }
    }

    @Override // com.niming.framework.basedb.ConfigDao
    /* renamed from: a */
    public C5152e mo12050a(String str) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m35879a("select * from config_table where m_key =?", 1);
        if (str == null) {
            a.mo35874a(1);
        } else {
            a.mo35871a(1, str);
        }
        this.f28763a.assertNotSuspendingTransaction();
        C5152e eVar = null;
        Cursor a2 = DBUtil.m35958a(this.f28763a, a, false, null);
        try {
            int b = CursorUtil.m35962b(a2, "m_key");
            int b2 = CursorUtil.m35962b(a2, "value");
            if (a2.moveToFirst()) {
                eVar = new C5152e();
                eVar.m12054a(a2.getString(b));
                eVar.m12052b(a2.getString(b2));
            }
            return eVar;
        } finally {
            a2.close();
            a.m35883a();
        }
    }
}
