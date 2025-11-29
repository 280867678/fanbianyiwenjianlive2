package com.niming.framework.basedb;

import androidx.p043h.p044a.SupportSQLiteDatabase;
import androidx.p043h.p044a.SupportSQLiteOpenHelper;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenHelper;
import androidx.room.p057c.TableInfo;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes2.dex */
public final class BaseAppDatabase_Impl extends BaseAppDatabase {

    /* renamed from: a */
    private volatile ConfigDao f26539a;

    /* renamed from: b */
    private volatile CacheDao f26540b;

    @Override // androidx.room.RoomDatabase
    protected SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration aVar) {
        return aVar.f6824a.mo33561a(SupportSQLiteOpenHelper.C0646b.m33565a(aVar.f6825b).m33562a(aVar.f6826c).m33563a(new RoomOpenHelper(aVar, new RoomOpenHelper.AbstractC0927a(1) { // from class: com.niming.framework.basedb.BaseAppDatabase_Impl.1
            @Override // androidx.room.RoomOpenHelper.AbstractC0927a
            public void createAllTables(SupportSQLiteDatabase cVar) {
                cVar.mo33588c("CREATE TABLE IF NOT EXISTS `config_table` (`m_key` TEXT NOT NULL, `value` TEXT, PRIMARY KEY(`m_key`))");
                cVar.mo33588c("CREATE TABLE IF NOT EXISTS `cache_table` (`m_key` TEXT NOT NULL, `value` TEXT, PRIMARY KEY(`m_key`))");
                cVar.mo33588c(RoomMasterTable.f6905d);
                cVar.mo33588c("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \"aa885bc81dd840d701b0c02550b23edd\")");
            }

            @Override // androidx.room.RoomOpenHelper.AbstractC0927a
            public void dropAllTables(SupportSQLiteDatabase cVar) {
                cVar.mo33588c("DROP TABLE IF EXISTS `config_table`");
                cVar.mo33588c("DROP TABLE IF EXISTS `cache_table`");
            }

            @Override // androidx.room.RoomOpenHelper.AbstractC0927a
            protected void onCreate(SupportSQLiteDatabase cVar) {
                if (BaseAppDatabase_Impl.this.mCallbacks != null) {
                    int size = BaseAppDatabase_Impl.this.mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.AbstractC0915b) BaseAppDatabase_Impl.this.mCallbacks.get(i)).m31942a(cVar);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.AbstractC0927a
            public void onOpen(SupportSQLiteDatabase cVar) {
                BaseAppDatabase_Impl.this.mDatabase = cVar;
                BaseAppDatabase_Impl.this.internalInitInvalidationTracker(cVar);
                if (BaseAppDatabase_Impl.this.mCallbacks != null) {
                    int size = BaseAppDatabase_Impl.this.mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.AbstractC0915b) BaseAppDatabase_Impl.this.mCallbacks.get(i)).mo30878b(cVar);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.AbstractC0927a
            protected void validateMigration(SupportSQLiteDatabase cVar) {
                HashMap hashMap = new HashMap(2);
                hashMap.put("m_key", new TableInfo.C0918a("m_key", "TEXT", true, 1));
                hashMap.put("value", new TableInfo.C0918a("value", "TEXT", false, 0));
                TableInfo bVar = new TableInfo("config_table", hashMap, new HashSet(0), new HashSet(0));
                TableInfo a = TableInfo.m31925a(cVar, "config_table");
                if (bVar.equals(a)) {
                    HashMap hashMap2 = new HashMap(2);
                    hashMap2.put("m_key", new TableInfo.C0918a("m_key", "TEXT", true, 1));
                    hashMap2.put("value", new TableInfo.C0918a("value", "TEXT", false, 0));
                    TableInfo bVar2 = new TableInfo("cache_table", hashMap2, new HashSet(0), new HashSet(0));
                    TableInfo a2 = TableInfo.m31925a(cVar, "cache_table");
                    if (!bVar2.equals(a2)) {
                        throw new IllegalStateException("Migration didn't properly handle cache_table(com.niming.framework.basedb.Cache).\n Expected:\n" + bVar2 + "\n Found:\n" + a2);
                    }
                    return;
                }
                throw new IllegalStateException("Migration didn't properly handle config_table(com.niming.framework.basedb.Config).\n Expected:\n" + bVar + "\n Found:\n" + a);
            }
        }, "aa885bc81dd840d701b0c02550b23edd", "4485065a747cdafec562c717c62cf6ac")).m33564a());
    }

    @Override // androidx.room.RoomDatabase
    protected InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, "config_table", "cache_table");
    }

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase b = super.getOpenHelper().mo33570b();
        try {
            super.beginTransaction();
            b.mo33588c("DELETE FROM `config_table`");
            b.mo33588c("DELETE FROM `cache_table`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            b.mo33593b("PRAGMA wal_checkpoint(FULL)").close();
            if (!b.mo33586e()) {
                b.mo33588c("VACUUM");
            }
        }
    }

    @Override // com.niming.framework.basedb.BaseAppDatabase
    /* renamed from: a */
    public ConfigDao mo9702a() {
        ConfigDao fVar;
        if (this.f26539a != null) {
            return this.f26539a;
        }
        synchronized (this) {
            if (this.f26539a == null) {
                this.f26539a = new ConfigDao_Impl(this);
            }
            fVar = this.f26539a;
        }
        return fVar;
    }

    @Override // com.niming.framework.basedb.BaseAppDatabase
    /* renamed from: b */
    public CacheDao mo9699b() {
        CacheDao bVar;
        if (this.f26540b != null) {
            return this.f26540b;
        }
        synchronized (this) {
            if (this.f26540b == null) {
                this.f26540b = new CacheDao_Impl(this);
            }
            bVar = this.f26540b;
        }
        return bVar;
    }
}
