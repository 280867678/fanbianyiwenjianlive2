package com.niming.framework.basedb;

import android.database.Cursor;
import androidx.p046h.p047a.SupportSQLiteStatement;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.p059c.CursorUtil;
import androidx.room.p059c.DBUtil;

/* renamed from: com.niming.framework.basedb.c */
/* loaded from: classes2.dex */
public final class CacheDao_Impl implements CacheDao {

    /* renamed from: a */
    private final RoomDatabase f28754a;

    /* renamed from: b */
    private final EntityInsertionAdapter<C5148a> f28755b;

    /* renamed from: c */
    private final SharedSQLiteStatement f28756c;

    public CacheDao_Impl(RoomDatabase roomDatabase) {
        this.f28754a = roomDatabase;
        this.f28755b = new EntityInsertionAdapter<C5148a>(roomDatabase) { // from class: com.niming.framework.basedb.c.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `cache_table` (`m_key`,`value`) VALUES (?,?)";
            }

            /* renamed from: a */
            public void bind(SupportSQLiteStatement hVar, C5148a aVar) {
                if (aVar.m12072a() == null) {
                    hVar.mo35874a(1);
                } else {
                    hVar.mo35871a(1, aVar.m12072a());
                }
                if (aVar.m12070b() == null) {
                    hVar.mo35874a(2);
                } else {
                    hVar.mo35871a(2, aVar.m12070b());
                }
            }
        };
        this.f28756c = new SharedSQLiteStatement(roomDatabase) { // from class: com.niming.framework.basedb.c.2
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "delete from cache_table where m_key=?";
            }
        };
    }

    @Override // com.niming.framework.basedb.CacheDao
    /* renamed from: a */
    public void mo12068a(C5148a aVar) {
        this.f28754a.assertNotSuspendingTransaction();
        this.f28754a.beginTransaction();
        try {
            this.f28755b.insert((EntityInsertionAdapter<C5148a>) aVar);
            this.f28754a.setTransactionSuccessful();
        } finally {
            this.f28754a.endTransaction();
        }
    }

    @Override // com.niming.framework.basedb.CacheDao
    /* renamed from: b */
    public void mo12066b(String str) {
        this.f28754a.assertNotSuspendingTransaction();
        SupportSQLiteStatement acquire = this.f28756c.acquire();
        if (str == null) {
            acquire.mo35874a(1);
        } else {
            acquire.mo35871a(1, str);
        }
        this.f28754a.beginTransaction();
        try {
            acquire.mo37228b();
            this.f28754a.setTransactionSuccessful();
        } finally {
            this.f28754a.endTransaction();
            this.f28756c.release(acquire);
        }
    }

    @Override // com.niming.framework.basedb.CacheDao
    /* renamed from: a */
    public C5148a mo12067a(String str) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m35879a("select * from cache_table where m_key =?", 1);
        if (str == null) {
            a.mo35874a(1);
        } else {
            a.mo35871a(1, str);
        }
        this.f28754a.assertNotSuspendingTransaction();
        C5148a aVar = null;
        Cursor a2 = DBUtil.m35958a(this.f28754a, a, false, null);
        try {
            int b = CursorUtil.m35962b(a2, "m_key");
            int b2 = CursorUtil.m35962b(a2, "value");
            if (a2.moveToFirst()) {
                aVar = new C5148a();
                aVar.m12071a(a2.getString(b));
                aVar.m12069b(a2.getString(b2));
            }
            return aVar;
        } finally {
            a2.close();
            a.m35883a();
        }
    }
}
