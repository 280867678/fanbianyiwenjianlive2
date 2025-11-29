package com.niming.framework.basedb;

import android.database.Cursor;
import androidx.p043h.p044a.SupportSQLiteStatement;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;

/* renamed from: com.niming.framework.basedb.g */
/* loaded from: classes2.dex */
public final class ConfigDao_Impl implements ConfigDao {

    /* renamed from: a */
    private final RoomDatabase f26553a;

    /* renamed from: b */
    private final EntityInsertionAdapter f26554b;

    /* renamed from: c */
    private final SharedSQLiteStatement f26555c;

    public ConfigDao_Impl(RoomDatabase roomDatabase) {
        this.f26553a = roomDatabase;
        this.f26554b = new EntityInsertionAdapter<C4754e>(roomDatabase) { // from class: com.niming.framework.basedb.g.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `config_table`(`m_key`,`value`) VALUES (?,?)";
            }

            /* renamed from: a */
            public void bind(SupportSQLiteStatement hVar, C4754e eVar) {
                if (eVar.m9675a() == null) {
                    hVar.mo31877a(1);
                } else {
                    hVar.mo31874a(1, eVar.m9675a());
                }
                if (eVar.m9673b() == null) {
                    hVar.mo31877a(2);
                } else {
                    hVar.mo31874a(2, eVar.m9673b());
                }
            }
        };
        this.f26555c = new SharedSQLiteStatement(roomDatabase) { // from class: com.niming.framework.basedb.g.2
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "delete from config_table where m_key=?";
            }
        };
    }

    @Override // com.niming.framework.basedb.ConfigDao
    /* renamed from: a */
    public void mo9671a(C4754e eVar) {
        this.f26553a.beginTransaction();
        try {
            this.f26554b.insert((EntityInsertionAdapter) eVar);
            this.f26553a.setTransactionSuccessful();
        } finally {
            this.f26553a.endTransaction();
        }
    }

    @Override // com.niming.framework.basedb.ConfigDao
    /* renamed from: b */
    public void mo9669b(String str) {
        SupportSQLiteStatement acquire = this.f26555c.acquire();
        this.f26553a.beginTransaction();
        try {
            if (str == null) {
                acquire.mo31877a(1);
            } else {
                acquire.mo31874a(1, str);
            }
            acquire.mo33547b();
            this.f26553a.setTransactionSuccessful();
        } finally {
            this.f26553a.endTransaction();
            this.f26555c.release(acquire);
        }
    }

    @Override // com.niming.framework.basedb.ConfigDao
    /* renamed from: a */
    public C4754e mo9670a(String str) {
        C4754e eVar;
        RoomSQLiteQuery a = RoomSQLiteQuery.m31882a("select * from config_table where m_key =?", 1);
        if (str == null) {
            a.mo31877a(1);
        } else {
            a.mo31874a(1, str);
        }
        Cursor query = this.f26553a.query(a);
        try {
            int columnIndexOrThrow = query.getColumnIndexOrThrow("m_key");
            int columnIndexOrThrow2 = query.getColumnIndexOrThrow("value");
            if (query.moveToFirst()) {
                eVar = new C4754e();
                eVar.m9674a(query.getString(columnIndexOrThrow));
                eVar.m9672b(query.getString(columnIndexOrThrow2));
            } else {
                eVar = null;
            }
            return eVar;
        } finally {
            query.close();
            a.m31886a();
        }
    }
}
