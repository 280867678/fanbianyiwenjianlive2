package com.niming.framework.basedb;

import androidx.p046h.p047a.SupportSQLiteDatabase;
import androidx.p046h.p047a.SupportSQLiteOpenHelper;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenHelper;
import androidx.room.p059c.DBUtil;
import androidx.room.p059c.TableInfo;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes2.dex */
public final class BaseAppDatabase_Impl extends BaseAppDatabase {

    /* renamed from: a */
    private volatile ConfigDao f28749a;

    /* renamed from: b */
    private volatile CacheDao f28750b;

    @Override // androidx.room.RoomDatabase
    protected SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration aVar) {
        return aVar.f8129a.mo34853a(SupportSQLiteOpenHelper.C0781b.m37246a(aVar.f8130b).m37243a(aVar.f8131c).m37244a(new RoomOpenHelper(aVar, new RoomOpenHelper.AbstractC1083a(1) { // from class: com.niming.framework.basedb.BaseAppDatabase_Impl.1
            @Override // androidx.room.RoomOpenHelper.AbstractC1083a
            public void onPostMigrate(SupportSQLiteDatabase cVar) {
            }

            @Override // androidx.room.RoomOpenHelper.AbstractC1083a
            public void createAllTables(SupportSQLiteDatabase cVar) {
                cVar.mo37264c("CREATE TABLE IF NOT EXISTS `config_table` (`m_key` TEXT NOT NULL, `value` TEXT, PRIMARY KEY(`m_key`))");
                cVar.mo37264c("CREATE TABLE IF NOT EXISTS `cache_table` (`m_key` TEXT NOT NULL, `value` TEXT, PRIMARY KEY(`m_key`))");
                cVar.mo37264c(RoomMasterTable.f8261d);
                cVar.mo37264c("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'aa885bc81dd840d701b0c02550b23edd')");
            }

            @Override // androidx.room.RoomOpenHelper.AbstractC1083a
            public void dropAllTables(SupportSQLiteDatabase cVar) {
                cVar.mo37264c("DROP TABLE IF EXISTS `config_table`");
                cVar.mo37264c("DROP TABLE IF EXISTS `cache_table`");
                if (BaseAppDatabase_Impl.this.mCallbacks != null) {
                    int size = BaseAppDatabase_Impl.this.mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.AbstractC1059b) BaseAppDatabase_Impl.this.mCallbacks.get(i)).m35981c(cVar);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.AbstractC1083a
            protected void onCreate(SupportSQLiteDatabase cVar) {
                if (BaseAppDatabase_Impl.this.mCallbacks != null) {
                    int size = BaseAppDatabase_Impl.this.mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.AbstractC1059b) BaseAppDatabase_Impl.this.mCallbacks.get(i)).m35982a(cVar);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.AbstractC1083a
            public void onOpen(SupportSQLiteDatabase cVar) {
                BaseAppDatabase_Impl.this.mDatabase = cVar;
                BaseAppDatabase_Impl.this.internalInitInvalidationTracker(cVar);
                if (BaseAppDatabase_Impl.this.mCallbacks != null) {
                    int size = BaseAppDatabase_Impl.this.mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.AbstractC1059b) BaseAppDatabase_Impl.this.mCallbacks.get(i)).mo34852b(cVar);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.AbstractC1083a
            public void onPreMigrate(SupportSQLiteDatabase cVar) {
                DBUtil.m35960a(cVar);
            }

            @Override // androidx.room.RoomOpenHelper.AbstractC1083a
            protected RoomOpenHelper.C1084b onValidateSchema(SupportSQLiteDatabase cVar) {
                HashMap hashMap = new HashMap(2);
                hashMap.put("m_key", new TableInfo.C1062a("m_key", "TEXT", true, 1, null, 1));
                hashMap.put("value", new TableInfo.C1062a("value", "TEXT", false, 0, null, 1));
                TableInfo hVar = new TableInfo("config_table", hashMap, new HashSet(0), new HashSet(0));
                TableInfo a = TableInfo.m35944a(cVar, "config_table");
                if (!hVar.equals(a)) {
                    return new RoomOpenHelper.C1084b(false, "config_table(com.niming.framework.basedb.Config).\n Expected:\n" + hVar + "\n Found:\n" + a);
                }
                HashMap hashMap2 = new HashMap(2);
                hashMap2.put("m_key", new TableInfo.C1062a("m_key", "TEXT", true, 1, null, 1));
                hashMap2.put("value", new TableInfo.C1062a("value", "TEXT", false, 0, null, 1));
                TableInfo hVar2 = new TableInfo("cache_table", hashMap2, new HashSet(0), new HashSet(0));
                TableInfo a2 = TableInfo.m35944a(cVar, "cache_table");
                if (hVar2.equals(a2)) {
                    return new RoomOpenHelper.C1084b(true, null);
                }
                return new RoomOpenHelper.C1084b(false, "cache_table(com.niming.framework.basedb.Cache).\n Expected:\n" + hVar2 + "\n Found:\n" + a2);
            }
        }, "aa885bc81dd840d701b0c02550b23edd", "4485065a747cdafec562c717c62cf6ac")).m37245a());
    }

    @Override // androidx.room.RoomDatabase
    protected InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "config_table", "cache_table");
    }

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase b = super.getOpenHelper().mo35860b();
        try {
            super.beginTransaction();
            b.mo37264c("DELETE FROM `config_table`");
            b.mo37264c("DELETE FROM `cache_table`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            b.mo37269b("PRAGMA wal_checkpoint(FULL)").close();
            if (!b.mo37262e()) {
                b.mo37264c("VACUUM");
            }
        }
    }

    @Override // com.niming.framework.basedb.BaseAppDatabase
    /* renamed from: a */
    public ConfigDao mo12085a() {
        ConfigDao fVar;
        if (this.f28749a != null) {
            return this.f28749a;
        }
        synchronized (this) {
            if (this.f28749a == null) {
                this.f28749a = new ConfigDao_Impl(this);
            }
            fVar = this.f28749a;
        }
        return fVar;
    }

    @Override // com.niming.framework.basedb.BaseAppDatabase
    /* renamed from: b */
    public CacheDao mo12082b() {
        CacheDao bVar;
        if (this.f28750b != null) {
            return this.f28750b;
        }
        synchronized (this) {
            if (this.f28750b == null) {
                this.f28750b = new CacheDao_Impl(this);
            }
            bVar = this.f28750b;
        }
        return bVar;
    }
}
