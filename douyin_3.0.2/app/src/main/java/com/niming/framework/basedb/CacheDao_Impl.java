package com.niming.framework.basedb;

import android.database.Cursor;
import androidx.p043h.p044a.SupportSQLiteStatement;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;

/* renamed from: com.niming.framework.basedb.c */
/* loaded from: classes2.dex */
public final class CacheDao_Impl implements CacheDao {

    /* renamed from: a */
    private final RoomDatabase f26544a;

    /* renamed from: b */
    private final EntityInsertionAdapter f26545b;

    /* renamed from: c */
    private final SharedSQLiteStatement f26546c;

    public CacheDao_Impl(RoomDatabase roomDatabase) {
        this.f26544a = roomDatabase;
        this.f26545b = new EntityInsertionAdapter<C4750a>(roomDatabase) { // from class: com.niming.framework.basedb.c.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `cache_table`(`m_key`,`value`) VALUES (?,?)";
            }

            /* renamed from: a */
            public void bind(SupportSQLiteStatement hVar, C4750a aVar) {
                if (aVar.m9692a() == null) {
                    hVar.mo31877a(1);
                } else {
                    hVar.mo31874a(1, aVar.m9692a());
                }
                if (aVar.m9690b() == null) {
                    hVar.mo31877a(2);
                } else {
                    hVar.mo31874a(2, aVar.m9690b());
                }
            }
        };
        this.f26546c = new SharedSQLiteStatement(roomDatabase) { // from class: com.niming.framework.basedb.c.2
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "delete from cache_table where m_key=?";
            }
        };
    }

    @Override // com.niming.framework.basedb.CacheDao
    /* renamed from: a */
    public void mo9688a(C4750a aVar) {
        this.f26544a.beginTransaction();
        try {
            this.f26545b.insert((EntityInsertionAdapter) aVar);
            this.f26544a.setTransactionSuccessful();
        } finally {
            this.f26544a.endTransaction();
        }
    }

    @Override // com.niming.framework.basedb.CacheDao
    /* renamed from: b */
    public void mo9686b(String str) {
        SupportSQLiteStatement acquire = this.f26546c.acquire();
        this.f26544a.beginTransaction();
        try {
            if (str == null) {
                acquire.mo31877a(1);
            } else {
                acquire.mo31874a(1, str);
            }
            acquire.mo33547b();
            this.f26544a.setTransactionSuccessful();
        } finally {
            this.f26544a.endTransaction();
            this.f26546c.release(acquire);
        }
    }

    @Override // com.niming.framework.basedb.CacheDao
    /* renamed from: a */
    public C4750a mo9687a(String str) {
        C4750a aVar;
        RoomSQLiteQuery a = RoomSQLiteQuery.m31882a("select * from cache_table where m_key =?", 1);
        if (str == null) {
            a.mo31877a(1);
        } else {
            a.mo31874a(1, str);
        }
        Cursor query = this.f26544a.query(a);
        try {
            int columnIndexOrThrow = query.getColumnIndexOrThrow("m_key");
            int columnIndexOrThrow2 = query.getColumnIndexOrThrow("value");
            if (query.moveToFirst()) {
                aVar = new C4750a();
                aVar.m9691a(query.getString(columnIndexOrThrow));
                aVar.m9689b(query.getString(columnIndexOrThrow2));
            } else {
                aVar = null;
            }
            return aVar;
        } finally {
            query.close();
            a.m31886a();
        }
    }
}
