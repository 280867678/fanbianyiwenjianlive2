package com.niming.framework.basedb;

import androidx.room.RoomDatabase;
import androidx.room.b1;
import androidx.room.c2.h;
import androidx.room.i1;
import androidx.room.r1;
import androidx.room.s1;
import b.k.a.c;
import b.k.a.d;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public final class BaseAppDatabase_Impl extends BaseAppDatabase {

    /* renamed from: b  reason: collision with root package name */
    private volatile f f8272b;

    /* renamed from: c  reason: collision with root package name */
    private volatile b f8273c;

    /* loaded from: classes2.dex */
    class a extends s1.a {
        a(int i) {
            super(i);
        }

        @Override // androidx.room.s1.a
        public void createAllTables(c cVar) {
            cVar.b("CREATE TABLE IF NOT EXISTS `config_table` (`m_key` TEXT NOT NULL, `value` TEXT, PRIMARY KEY(`m_key`))");
            cVar.b("CREATE TABLE IF NOT EXISTS `cache_table` (`m_key` TEXT NOT NULL, `value` TEXT, PRIMARY KEY(`m_key`))");
            cVar.b(r1.f);
            cVar.b("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'aa885bc81dd840d701b0c02550b23edd')");
        }

        @Override // androidx.room.s1.a
        public void dropAllTables(c cVar) {
            cVar.b("DROP TABLE IF EXISTS `config_table`");
            cVar.b("DROP TABLE IF EXISTS `cache_table`");
            if (((RoomDatabase) BaseAppDatabase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) BaseAppDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) BaseAppDatabase_Impl.this).mCallbacks.get(i)).b(cVar);
                }
            }
        }

        @Override // androidx.room.s1.a
        protected void onCreate(c cVar) {
            if (((RoomDatabase) BaseAppDatabase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) BaseAppDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) BaseAppDatabase_Impl.this).mCallbacks.get(i)).a(cVar);
                }
            }
        }

        @Override // androidx.room.s1.a
        public void onOpen(c cVar) {
            ((RoomDatabase) BaseAppDatabase_Impl.this).mDatabase = cVar;
            BaseAppDatabase_Impl.this.internalInitInvalidationTracker(cVar);
            if (((RoomDatabase) BaseAppDatabase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) BaseAppDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) BaseAppDatabase_Impl.this).mCallbacks.get(i)).c(cVar);
                }
            }
        }

        @Override // androidx.room.s1.a
        public void onPostMigrate(c cVar) {
        }

        @Override // androidx.room.s1.a
        public void onPreMigrate(c cVar) {
            androidx.room.c2.c.a(cVar);
        }

        @Override // androidx.room.s1.a
        protected s1.b onValidateSchema(c cVar) {
            HashMap hashMap = new HashMap(2);
            hashMap.put("m_key", new h.a("m_key", "TEXT", true, 1, null, 1));
            hashMap.put("value", new h.a("value", "TEXT", false, 0, null, 1));
            h hVar = new h("config_table", hashMap, new HashSet(0), new HashSet(0));
            h a2 = h.a(cVar, "config_table");
            if (!hVar.equals(a2)) {
                return new s1.b(false, "config_table(com.niming.framework.basedb.Config).\n Expected:\n" + hVar + "\n Found:\n" + a2);
            }
            HashMap hashMap2 = new HashMap(2);
            hashMap2.put("m_key", new h.a("m_key", "TEXT", true, 1, null, 1));
            hashMap2.put("value", new h.a("value", "TEXT", false, 0, null, 1));
            h hVar2 = new h("cache_table", hashMap2, new HashSet(0), new HashSet(0));
            h a3 = h.a(cVar, "cache_table");
            if (hVar2.equals(a3)) {
                return new s1.b(true, null);
            }
            return new s1.b(false, "cache_table(com.niming.framework.basedb.Cache).\n Expected:\n" + hVar2 + "\n Found:\n" + a3);
        }
    }

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        c A = super.getOpenHelper().A();
        try {
            super.beginTransaction();
            A.b("DELETE FROM `config_table`");
            A.b("DELETE FROM `cache_table`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            A.d("PRAGMA wal_checkpoint(FULL)").close();
            if (!A.O()) {
                A.b("VACUUM");
            }
        }
    }

    @Override // androidx.room.RoomDatabase
    protected i1 createInvalidationTracker() {
        return new i1(this, new HashMap(0), new HashMap(0), "config_table", "cache_table");
    }

    @Override // androidx.room.RoomDatabase
    protected d createOpenHelper(b1 b1Var) {
        return b1Var.f1803a.a(d.b.a(b1Var.f1804b).a(b1Var.f1805c).a(new s1(b1Var, new a(1), "aa885bc81dd840d701b0c02550b23edd", "4485065a747cdafec562c717c62cf6ac")).a());
    }

    @Override // androidx.room.RoomDatabase
    protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap hashMap = new HashMap();
        hashMap.put(f.class, g.a());
        hashMap.put(b.class, c.a());
        return hashMap;
    }

    @Override // com.niming.framework.basedb.BaseAppDatabase
    public b a() {
        b bVar;
        if (this.f8273c != null) {
            return this.f8273c;
        }
        synchronized (this) {
            if (this.f8273c == null) {
                this.f8273c = new c(this);
            }
            bVar = this.f8273c;
        }
        return bVar;
    }

    @Override // com.niming.framework.basedb.BaseAppDatabase
    public f b() {
        f fVar;
        if (this.f8272b != null) {
            return this.f8272b;
        }
        synchronized (this) {
            if (this.f8272b == null) {
                this.f8272b = new g(this);
            }
            fVar = this.f8272b;
        }
        return fVar;
    }
}
