package androidx.work.impl;

import android.os.Build;
import androidx.p043h.p044a.SupportSQLiteDatabase;
import androidx.p043h.p044a.SupportSQLiteOpenHelper;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenHelper;
import androidx.room.p057c.TableInfo;
import androidx.work.impl.p064b.DependencyDao;
import androidx.work.impl.p064b.DependencyDao_Impl;
import androidx.work.impl.p064b.SystemIdInfoDao;
import androidx.work.impl.p064b.SystemIdInfoDao_Impl;
import androidx.work.impl.p064b.WorkNameDao;
import androidx.work.impl.p064b.WorkNameDao_Impl;
import androidx.work.impl.p064b.WorkSpecDao;
import androidx.work.impl.p064b.WorkSpecDao_Impl;
import androidx.work.impl.p064b.WorkTagDao;
import androidx.work.impl.p064b.WorkTagDao_Impl;
import com.lzy.okgo.model.Progress;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {

    /* renamed from: a */
    private volatile WorkSpecDao f8106a;

    /* renamed from: b */
    private volatile DependencyDao f8107b;

    /* renamed from: c */
    private volatile WorkTagDao f8108c;

    /* renamed from: d */
    private volatile SystemIdInfoDao f8109d;

    /* renamed from: e */
    private volatile WorkNameDao f8110e;

    @Override // androidx.room.RoomDatabase
    protected SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration aVar) {
        return aVar.f6824a.mo33561a(SupportSQLiteOpenHelper.C0646b.m33565a(aVar.f6825b).m33562a(aVar.f6826c).m33563a(new RoomOpenHelper(aVar, new RoomOpenHelper.AbstractC0927a(5) { // from class: androidx.work.impl.WorkDatabase_Impl.1
            @Override // androidx.room.RoomOpenHelper.AbstractC0927a
            public void createAllTables(SupportSQLiteDatabase cVar) {
                cVar.mo33588c("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                cVar.mo33588c("CREATE  INDEX `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
                cVar.mo33588c("CREATE  INDEX `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
                cVar.mo33588c("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `period_start_time` INTEGER NOT NULL, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `required_network_type` INTEGER, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB, PRIMARY KEY(`id`))");
                cVar.mo33588c("CREATE  INDEX `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
                cVar.mo33588c("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                cVar.mo33588c("CREATE  INDEX `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
                cVar.mo33588c("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                cVar.mo33588c("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                cVar.mo33588c("CREATE  INDEX `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
                cVar.mo33588c(RoomMasterTable.f6905d);
                cVar.mo33588c("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \"c84d23ade98552f1cec71088c1f0794c\")");
            }

            @Override // androidx.room.RoomOpenHelper.AbstractC0927a
            public void dropAllTables(SupportSQLiteDatabase cVar) {
                cVar.mo33588c("DROP TABLE IF EXISTS `Dependency`");
                cVar.mo33588c("DROP TABLE IF EXISTS `WorkSpec`");
                cVar.mo33588c("DROP TABLE IF EXISTS `WorkTag`");
                cVar.mo33588c("DROP TABLE IF EXISTS `SystemIdInfo`");
                cVar.mo33588c("DROP TABLE IF EXISTS `WorkName`");
            }

            @Override // androidx.room.RoomOpenHelper.AbstractC0927a
            protected void onCreate(SupportSQLiteDatabase cVar) {
                if (WorkDatabase_Impl.this.mCallbacks != null) {
                    int size = WorkDatabase_Impl.this.mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.AbstractC0915b) WorkDatabase_Impl.this.mCallbacks.get(i)).m31942a(cVar);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.AbstractC0927a
            public void onOpen(SupportSQLiteDatabase cVar) {
                WorkDatabase_Impl.this.mDatabase = cVar;
                cVar.mo33588c("PRAGMA foreign_keys = ON");
                WorkDatabase_Impl.this.internalInitInvalidationTracker(cVar);
                if (WorkDatabase_Impl.this.mCallbacks != null) {
                    int size = WorkDatabase_Impl.this.mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.AbstractC0915b) WorkDatabase_Impl.this.mCallbacks.get(i)).mo30878b(cVar);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.AbstractC0927a
            protected void validateMigration(SupportSQLiteDatabase cVar) {
                HashMap hashMap = new HashMap(2);
                hashMap.put("work_spec_id", new TableInfo.C0918a("work_spec_id", "TEXT", true, 1));
                hashMap.put("prerequisite_id", new TableInfo.C0918a("prerequisite_id", "TEXT", true, 2));
                HashSet hashSet = new HashSet(2);
                hashSet.add(new TableInfo.C0919b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
                hashSet.add(new TableInfo.C0919b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList("id")));
                HashSet hashSet2 = new HashSet(2);
                hashSet2.add(new TableInfo.C0921d("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id")));
                hashSet2.add(new TableInfo.C0921d("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id")));
                TableInfo bVar = new TableInfo("Dependency", hashMap, hashSet, hashSet2);
                TableInfo a = TableInfo.m31925a(cVar, "Dependency");
                if (bVar.equals(a)) {
                    HashMap hashMap2 = new HashMap(23);
                    hashMap2.put("id", new TableInfo.C0918a("id", "TEXT", true, 1));
                    hashMap2.put("state", new TableInfo.C0918a("state", "INTEGER", true, 0));
                    hashMap2.put("worker_class_name", new TableInfo.C0918a("worker_class_name", "TEXT", true, 0));
                    hashMap2.put("input_merger_class_name", new TableInfo.C0918a("input_merger_class_name", "TEXT", false, 0));
                    hashMap2.put("input", new TableInfo.C0918a("input", "BLOB", true, 0));
                    hashMap2.put("output", new TableInfo.C0918a("output", "BLOB", true, 0));
                    hashMap2.put("initial_delay", new TableInfo.C0918a("initial_delay", "INTEGER", true, 0));
                    hashMap2.put("interval_duration", new TableInfo.C0918a("interval_duration", "INTEGER", true, 0));
                    hashMap2.put("flex_duration", new TableInfo.C0918a("flex_duration", "INTEGER", true, 0));
                    hashMap2.put("run_attempt_count", new TableInfo.C0918a("run_attempt_count", "INTEGER", true, 0));
                    hashMap2.put("backoff_policy", new TableInfo.C0918a("backoff_policy", "INTEGER", true, 0));
                    hashMap2.put("backoff_delay_duration", new TableInfo.C0918a("backoff_delay_duration", "INTEGER", true, 0));
                    hashMap2.put("period_start_time", new TableInfo.C0918a("period_start_time", "INTEGER", true, 0));
                    hashMap2.put("minimum_retention_duration", new TableInfo.C0918a("minimum_retention_duration", "INTEGER", true, 0));
                    hashMap2.put("schedule_requested_at", new TableInfo.C0918a("schedule_requested_at", "INTEGER", true, 0));
                    hashMap2.put("required_network_type", new TableInfo.C0918a("required_network_type", "INTEGER", false, 0));
                    hashMap2.put("requires_charging", new TableInfo.C0918a("requires_charging", "INTEGER", true, 0));
                    hashMap2.put("requires_device_idle", new TableInfo.C0918a("requires_device_idle", "INTEGER", true, 0));
                    hashMap2.put("requires_battery_not_low", new TableInfo.C0918a("requires_battery_not_low", "INTEGER", true, 0));
                    hashMap2.put("requires_storage_not_low", new TableInfo.C0918a("requires_storage_not_low", "INTEGER", true, 0));
                    hashMap2.put("trigger_content_update_delay", new TableInfo.C0918a("trigger_content_update_delay", "INTEGER", true, 0));
                    hashMap2.put("trigger_max_content_delay", new TableInfo.C0918a("trigger_max_content_delay", "INTEGER", true, 0));
                    hashMap2.put("content_uri_triggers", new TableInfo.C0918a("content_uri_triggers", "BLOB", false, 0));
                    HashSet hashSet3 = new HashSet(0);
                    HashSet hashSet4 = new HashSet(1);
                    hashSet4.add(new TableInfo.C0921d("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at")));
                    TableInfo bVar2 = new TableInfo("WorkSpec", hashMap2, hashSet3, hashSet4);
                    TableInfo a2 = TableInfo.m31925a(cVar, "WorkSpec");
                    if (bVar2.equals(a2)) {
                        HashMap hashMap3 = new HashMap(2);
                        hashMap3.put(Progress.TAG, new TableInfo.C0918a(Progress.TAG, "TEXT", true, 1));
                        hashMap3.put("work_spec_id", new TableInfo.C0918a("work_spec_id", "TEXT", true, 2));
                        HashSet hashSet5 = new HashSet(1);
                        hashSet5.add(new TableInfo.C0919b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
                        HashSet hashSet6 = new HashSet(1);
                        hashSet6.add(new TableInfo.C0921d("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id")));
                        TableInfo bVar3 = new TableInfo("WorkTag", hashMap3, hashSet5, hashSet6);
                        TableInfo a3 = TableInfo.m31925a(cVar, "WorkTag");
                        if (bVar3.equals(a3)) {
                            HashMap hashMap4 = new HashMap(2);
                            hashMap4.put("work_spec_id", new TableInfo.C0918a("work_spec_id", "TEXT", true, 1));
                            hashMap4.put("system_id", new TableInfo.C0918a("system_id", "INTEGER", true, 0));
                            HashSet hashSet7 = new HashSet(1);
                            hashSet7.add(new TableInfo.C0919b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
                            TableInfo bVar4 = new TableInfo("SystemIdInfo", hashMap4, hashSet7, new HashSet(0));
                            TableInfo a4 = TableInfo.m31925a(cVar, "SystemIdInfo");
                            if (bVar4.equals(a4)) {
                                HashMap hashMap5 = new HashMap(2);
                                hashMap5.put("name", new TableInfo.C0918a("name", "TEXT", true, 1));
                                hashMap5.put("work_spec_id", new TableInfo.C0918a("work_spec_id", "TEXT", true, 2));
                                HashSet hashSet8 = new HashSet(1);
                                hashSet8.add(new TableInfo.C0919b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
                                HashSet hashSet9 = new HashSet(1);
                                hashSet9.add(new TableInfo.C0921d("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id")));
                                TableInfo bVar5 = new TableInfo("WorkName", hashMap5, hashSet8, hashSet9);
                                TableInfo a5 = TableInfo.m31925a(cVar, "WorkName");
                                if (!bVar5.equals(a5)) {
                                    throw new IllegalStateException("Migration didn't properly handle WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + bVar5 + "\n Found:\n" + a5);
                                }
                                return;
                            }
                            throw new IllegalStateException("Migration didn't properly handle SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + bVar4 + "\n Found:\n" + a4);
                        }
                        throw new IllegalStateException("Migration didn't properly handle WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + bVar3 + "\n Found:\n" + a3);
                    }
                    throw new IllegalStateException("Migration didn't properly handle WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + bVar2 + "\n Found:\n" + a2);
                }
                throw new IllegalStateException("Migration didn't properly handle Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + bVar + "\n Found:\n" + a);
            }
        }, "c84d23ade98552f1cec71088c1f0794c", "1db8206f0da6aa81bbdd2d99a82d9e14")).m33564a());
    }

    @Override // androidx.room.RoomDatabase
    protected InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName");
    }

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase b = super.getOpenHelper().mo33570b();
        boolean z = Build.VERSION.SDK_INT >= 21;
        if (!z) {
            try {
                b.mo33588c("PRAGMA foreign_keys = FALSE");
            } finally {
                super.endTransaction();
                if (!z) {
                    b.mo33588c("PRAGMA foreign_keys = TRUE");
                }
                b.mo33593b("PRAGMA wal_checkpoint(FULL)").close();
                if (!b.mo33586e()) {
                    b.mo33588c("VACUUM");
                }
            }
        }
        super.beginTransaction();
        if (z) {
            b.mo33588c("PRAGMA defer_foreign_keys = TRUE");
        }
        b.mo33588c("DELETE FROM `Dependency`");
        b.mo33588c("DELETE FROM `WorkSpec`");
        b.mo33588c("DELETE FROM `WorkTag`");
        b.mo33588c("DELETE FROM `SystemIdInfo`");
        b.mo33588c("DELETE FROM `WorkName`");
        super.setTransactionSuccessful();
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: d */
    public WorkSpecDao mo30872d() {
        WorkSpecDao kVar;
        if (this.f8106a != null) {
            return this.f8106a;
        }
        synchronized (this) {
            if (this.f8106a == null) {
                this.f8106a = new WorkSpecDao_Impl(this);
            }
            kVar = this.f8106a;
        }
        return kVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: e */
    public DependencyDao mo30870e() {
        DependencyDao bVar;
        if (this.f8107b != null) {
            return this.f8107b;
        }
        synchronized (this) {
            if (this.f8107b == null) {
                this.f8107b = new DependencyDao_Impl(this);
            }
            bVar = this.f8107b;
        }
        return bVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: f */
    public WorkTagDao mo30868f() {
        WorkTagDao nVar;
        if (this.f8108c != null) {
            return this.f8108c;
        }
        synchronized (this) {
            if (this.f8108c == null) {
                this.f8108c = new WorkTagDao_Impl(this);
            }
            nVar = this.f8108c;
        }
        return nVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: g */
    public SystemIdInfoDao mo30866g() {
        SystemIdInfoDao eVar;
        if (this.f8109d != null) {
            return this.f8109d;
        }
        synchronized (this) {
            if (this.f8109d == null) {
                this.f8109d = new SystemIdInfoDao_Impl(this);
            }
            eVar = this.f8109d;
        }
        return eVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: h */
    public WorkNameDao mo30865h() {
        WorkNameDao hVar;
        if (this.f8110e != null) {
            return this.f8110e;
        }
        synchronized (this) {
            if (this.f8110e == null) {
                this.f8110e = new WorkNameDao_Impl(this);
            }
            hVar = this.f8110e;
        }
        return hVar;
    }
}
