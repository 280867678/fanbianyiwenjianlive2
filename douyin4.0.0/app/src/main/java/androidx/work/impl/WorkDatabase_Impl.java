package androidx.work.impl;

import android.os.Build;
import androidx.core.app.NotificationCompat;
import androidx.p046h.p047a.SupportSQLiteDatabase;
import androidx.p046h.p047a.SupportSQLiteOpenHelper;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenHelper;
import androidx.room.p059c.DBUtil;
import androidx.room.p059c.TableInfo;
import androidx.work.impl.p066b.DependencyDao;
import androidx.work.impl.p066b.DependencyDao_Impl;
import androidx.work.impl.p066b.PreferenceDao;
import androidx.work.impl.p066b.PreferenceDao_Impl;
import androidx.work.impl.p066b.RawWorkInfoDao;
import androidx.work.impl.p066b.RawWorkInfoDao_Impl;
import androidx.work.impl.p066b.SystemIdInfoDao;
import androidx.work.impl.p066b.SystemIdInfoDao_Impl;
import androidx.work.impl.p066b.WorkNameDao;
import androidx.work.impl.p066b.WorkNameDao_Impl;
import androidx.work.impl.p066b.WorkProgressDao;
import androidx.work.impl.p066b.WorkProgressDao_Impl;
import androidx.work.impl.p066b.WorkSpecDao;
import androidx.work.impl.p066b.WorkSpecDao_Impl;
import androidx.work.impl.p066b.WorkTagDao;
import androidx.work.impl.p066b.WorkTagDao_Impl;
import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.model.Progress;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {

    /* renamed from: a */
    private volatile WorkSpecDao f9498a;

    /* renamed from: b */
    private volatile DependencyDao f9499b;

    /* renamed from: c */
    private volatile WorkTagDao f9500c;

    /* renamed from: d */
    private volatile SystemIdInfoDao f9501d;

    /* renamed from: e */
    private volatile WorkNameDao f9502e;

    /* renamed from: f */
    private volatile WorkProgressDao f9503f;

    /* renamed from: g */
    private volatile PreferenceDao f9504g;

    /* renamed from: h */
    private volatile RawWorkInfoDao f9505h;

    @Override // androidx.room.RoomDatabase
    protected SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration aVar) {
        return aVar.f8129a.mo34853a(SupportSQLiteOpenHelper.C0781b.m37246a(aVar.f8130b).m37243a(aVar.f8131c).m37244a(new RoomOpenHelper(aVar, new RoomOpenHelper.AbstractC1083a(11) { // from class: androidx.work.impl.WorkDatabase_Impl.1
            @Override // androidx.room.RoomOpenHelper.AbstractC1083a
            public void onPostMigrate(SupportSQLiteDatabase cVar) {
            }

            @Override // androidx.room.RoomOpenHelper.AbstractC1083a
            public void createAllTables(SupportSQLiteDatabase cVar) {
                cVar.mo37264c("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                cVar.mo37264c("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
                cVar.mo37264c("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
                cVar.mo37264c("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `period_start_time` INTEGER NOT NULL, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `required_network_type` INTEGER, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB, PRIMARY KEY(`id`))");
                cVar.mo37264c("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
                cVar.mo37264c("CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `WorkSpec` (`period_start_time`)");
                cVar.mo37264c("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                cVar.mo37264c("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
                cVar.mo37264c("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                cVar.mo37264c("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                cVar.mo37264c("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
                cVar.mo37264c("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                cVar.mo37264c("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
                cVar.mo37264c(RoomMasterTable.f8261d);
                cVar.mo37264c("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'cf029002fffdcadf079e8d0a1c9a70ac')");
            }

            @Override // androidx.room.RoomOpenHelper.AbstractC1083a
            public void dropAllTables(SupportSQLiteDatabase cVar) {
                cVar.mo37264c("DROP TABLE IF EXISTS `Dependency`");
                cVar.mo37264c("DROP TABLE IF EXISTS `WorkSpec`");
                cVar.mo37264c("DROP TABLE IF EXISTS `WorkTag`");
                cVar.mo37264c("DROP TABLE IF EXISTS `SystemIdInfo`");
                cVar.mo37264c("DROP TABLE IF EXISTS `WorkName`");
                cVar.mo37264c("DROP TABLE IF EXISTS `WorkProgress`");
                cVar.mo37264c("DROP TABLE IF EXISTS `Preference`");
                if (WorkDatabase_Impl.this.mCallbacks != null) {
                    int size = WorkDatabase_Impl.this.mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.AbstractC1059b) WorkDatabase_Impl.this.mCallbacks.get(i)).m35981c(cVar);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.AbstractC1083a
            protected void onCreate(SupportSQLiteDatabase cVar) {
                if (WorkDatabase_Impl.this.mCallbacks != null) {
                    int size = WorkDatabase_Impl.this.mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.AbstractC1059b) WorkDatabase_Impl.this.mCallbacks.get(i)).m35982a(cVar);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.AbstractC1083a
            public void onOpen(SupportSQLiteDatabase cVar) {
                WorkDatabase_Impl.this.mDatabase = cVar;
                cVar.mo37264c("PRAGMA foreign_keys = ON");
                WorkDatabase_Impl.this.internalInitInvalidationTracker(cVar);
                if (WorkDatabase_Impl.this.mCallbacks != null) {
                    int size = WorkDatabase_Impl.this.mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.AbstractC1059b) WorkDatabase_Impl.this.mCallbacks.get(i)).mo34852b(cVar);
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
                hashMap.put("work_spec_id", new TableInfo.C1062a("work_spec_id", "TEXT", true, 1, null, 1));
                hashMap.put("prerequisite_id", new TableInfo.C1062a("prerequisite_id", "TEXT", true, 2, null, 1));
                HashSet hashSet = new HashSet(2);
                hashSet.add(new TableInfo.C1063b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
                hashSet.add(new TableInfo.C1063b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList("id")));
                HashSet hashSet2 = new HashSet(2);
                hashSet2.add(new TableInfo.C1065d("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id")));
                hashSet2.add(new TableInfo.C1065d("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id")));
                TableInfo hVar = new TableInfo("Dependency", hashMap, hashSet, hashSet2);
                TableInfo a = TableInfo.m35944a(cVar, "Dependency");
                if (!hVar.equals(a)) {
                    return new RoomOpenHelper.C1084b(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + hVar + "\n Found:\n" + a);
                }
                HashMap hashMap2 = new HashMap(24);
                hashMap2.put("id", new TableInfo.C1062a("id", "TEXT", true, 1, null, 1));
                hashMap2.put("state", new TableInfo.C1062a("state", "INTEGER", true, 0, null, 1));
                hashMap2.put("worker_class_name", new TableInfo.C1062a("worker_class_name", "TEXT", true, 0, null, 1));
                hashMap2.put("input_merger_class_name", new TableInfo.C1062a("input_merger_class_name", "TEXT", false, 0, null, 1));
                hashMap2.put("input", new TableInfo.C1062a("input", "BLOB", true, 0, null, 1));
                hashMap2.put("output", new TableInfo.C1062a("output", "BLOB", true, 0, null, 1));
                hashMap2.put("initial_delay", new TableInfo.C1062a("initial_delay", "INTEGER", true, 0, null, 1));
                hashMap2.put("interval_duration", new TableInfo.C1062a("interval_duration", "INTEGER", true, 0, null, 1));
                hashMap2.put("flex_duration", new TableInfo.C1062a("flex_duration", "INTEGER", true, 0, null, 1));
                hashMap2.put("run_attempt_count", new TableInfo.C1062a("run_attempt_count", "INTEGER", true, 0, null, 1));
                hashMap2.put("backoff_policy", new TableInfo.C1062a("backoff_policy", "INTEGER", true, 0, null, 1));
                hashMap2.put("backoff_delay_duration", new TableInfo.C1062a("backoff_delay_duration", "INTEGER", true, 0, null, 1));
                hashMap2.put("period_start_time", new TableInfo.C1062a("period_start_time", "INTEGER", true, 0, null, 1));
                hashMap2.put("minimum_retention_duration", new TableInfo.C1062a("minimum_retention_duration", "INTEGER", true, 0, null, 1));
                hashMap2.put("schedule_requested_at", new TableInfo.C1062a("schedule_requested_at", "INTEGER", true, 0, null, 1));
                hashMap2.put("run_in_foreground", new TableInfo.C1062a("run_in_foreground", "INTEGER", true, 0, null, 1));
                hashMap2.put("required_network_type", new TableInfo.C1062a("required_network_type", "INTEGER", false, 0, null, 1));
                hashMap2.put("requires_charging", new TableInfo.C1062a("requires_charging", "INTEGER", true, 0, null, 1));
                hashMap2.put("requires_device_idle", new TableInfo.C1062a("requires_device_idle", "INTEGER", true, 0, null, 1));
                hashMap2.put("requires_battery_not_low", new TableInfo.C1062a("requires_battery_not_low", "INTEGER", true, 0, null, 1));
                hashMap2.put("requires_storage_not_low", new TableInfo.C1062a("requires_storage_not_low", "INTEGER", true, 0, null, 1));
                hashMap2.put("trigger_content_update_delay", new TableInfo.C1062a("trigger_content_update_delay", "INTEGER", true, 0, null, 1));
                hashMap2.put("trigger_max_content_delay", new TableInfo.C1062a("trigger_max_content_delay", "INTEGER", true, 0, null, 1));
                hashMap2.put("content_uri_triggers", new TableInfo.C1062a("content_uri_triggers", "BLOB", false, 0, null, 1));
                HashSet hashSet3 = new HashSet(0);
                HashSet hashSet4 = new HashSet(2);
                hashSet4.add(new TableInfo.C1065d("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at")));
                hashSet4.add(new TableInfo.C1065d("index_WorkSpec_period_start_time", false, Arrays.asList("period_start_time")));
                TableInfo hVar2 = new TableInfo("WorkSpec", hashMap2, hashSet3, hashSet4);
                TableInfo a2 = TableInfo.m35944a(cVar, "WorkSpec");
                if (!hVar2.equals(a2)) {
                    return new RoomOpenHelper.C1084b(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + hVar2 + "\n Found:\n" + a2);
                }
                HashMap hashMap3 = new HashMap(2);
                hashMap3.put(Progress.TAG, new TableInfo.C1062a(Progress.TAG, "TEXT", true, 1, null, 1));
                hashMap3.put("work_spec_id", new TableInfo.C1062a("work_spec_id", "TEXT", true, 2, null, 1));
                HashSet hashSet5 = new HashSet(1);
                hashSet5.add(new TableInfo.C1063b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
                HashSet hashSet6 = new HashSet(1);
                hashSet6.add(new TableInfo.C1065d("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id")));
                TableInfo hVar3 = new TableInfo("WorkTag", hashMap3, hashSet5, hashSet6);
                TableInfo a3 = TableInfo.m35944a(cVar, "WorkTag");
                if (!hVar3.equals(a3)) {
                    return new RoomOpenHelper.C1084b(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + hVar3 + "\n Found:\n" + a3);
                }
                HashMap hashMap4 = new HashMap(2);
                hashMap4.put("work_spec_id", new TableInfo.C1062a("work_spec_id", "TEXT", true, 1, null, 1));
                hashMap4.put("system_id", new TableInfo.C1062a("system_id", "INTEGER", true, 0, null, 1));
                HashSet hashSet7 = new HashSet(1);
                hashSet7.add(new TableInfo.C1063b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
                TableInfo hVar4 = new TableInfo("SystemIdInfo", hashMap4, hashSet7, new HashSet(0));
                TableInfo a4 = TableInfo.m35944a(cVar, "SystemIdInfo");
                if (!hVar4.equals(a4)) {
                    return new RoomOpenHelper.C1084b(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + hVar4 + "\n Found:\n" + a4);
                }
                HashMap hashMap5 = new HashMap(2);
                hashMap5.put("name", new TableInfo.C1062a("name", "TEXT", true, 1, null, 1));
                hashMap5.put("work_spec_id", new TableInfo.C1062a("work_spec_id", "TEXT", true, 2, null, 1));
                HashSet hashSet8 = new HashSet(1);
                hashSet8.add(new TableInfo.C1063b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
                HashSet hashSet9 = new HashSet(1);
                hashSet9.add(new TableInfo.C1065d("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id")));
                TableInfo hVar5 = new TableInfo("WorkName", hashMap5, hashSet8, hashSet9);
                TableInfo a5 = TableInfo.m35944a(cVar, "WorkName");
                if (!hVar5.equals(a5)) {
                    return new RoomOpenHelper.C1084b(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + hVar5 + "\n Found:\n" + a5);
                }
                HashMap hashMap6 = new HashMap(2);
                hashMap6.put("work_spec_id", new TableInfo.C1062a("work_spec_id", "TEXT", true, 1, null, 1));
                hashMap6.put(NotificationCompat.f4168al, new TableInfo.C1062a(NotificationCompat.f4168al, "BLOB", true, 0, null, 1));
                HashSet hashSet10 = new HashSet(1);
                hashSet10.add(new TableInfo.C1063b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
                TableInfo hVar6 = new TableInfo("WorkProgress", hashMap6, hashSet10, new HashSet(0));
                TableInfo a6 = TableInfo.m35944a(cVar, "WorkProgress");
                if (!hVar6.equals(a6)) {
                    return new RoomOpenHelper.C1084b(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + hVar6 + "\n Found:\n" + a6);
                }
                HashMap hashMap7 = new HashMap(2);
                hashMap7.put(CacheEntity.KEY, new TableInfo.C1062a(CacheEntity.KEY, "TEXT", true, 1, null, 1));
                hashMap7.put("long_value", new TableInfo.C1062a("long_value", "INTEGER", false, 0, null, 1));
                TableInfo hVar7 = new TableInfo("Preference", hashMap7, new HashSet(0), new HashSet(0));
                TableInfo a7 = TableInfo.m35944a(cVar, "Preference");
                if (hVar7.equals(a7)) {
                    return new RoomOpenHelper.C1084b(true, null);
                }
                return new RoomOpenHelper.C1084b(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + hVar7 + "\n Found:\n" + a7);
            }
        }, "cf029002fffdcadf079e8d0a1c9a70ac", "8aff2efc47fafe870c738f727dfcfc6e")).m37245a());
    }

    @Override // androidx.room.RoomDatabase
    protected InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase b = super.getOpenHelper().mo35860b();
        boolean z = Build.VERSION.SDK_INT >= 21;
        if (!z) {
            try {
                b.mo37264c("PRAGMA foreign_keys = FALSE");
            } finally {
                super.endTransaction();
                if (!z) {
                    b.mo37264c("PRAGMA foreign_keys = TRUE");
                }
                b.mo37269b("PRAGMA wal_checkpoint(FULL)").close();
                if (!b.mo37262e()) {
                    b.mo37264c("VACUUM");
                }
            }
        }
        super.beginTransaction();
        if (z) {
            b.mo37264c("PRAGMA defer_foreign_keys = TRUE");
        }
        b.mo37264c("DELETE FROM `Dependency`");
        b.mo37264c("DELETE FROM `WorkSpec`");
        b.mo37264c("DELETE FROM `WorkTag`");
        b.mo37264c("DELETE FROM `SystemIdInfo`");
        b.mo37264c("DELETE FROM `WorkName`");
        b.mo37264c("DELETE FROM `WorkProgress`");
        b.mo37264c("DELETE FROM `Preference`");
        super.setTransactionSuccessful();
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: d */
    public WorkSpecDao mo34846d() {
        WorkSpecDao sVar;
        if (this.f9498a != null) {
            return this.f9498a;
        }
        synchronized (this) {
            if (this.f9498a == null) {
                this.f9498a = new WorkSpecDao_Impl(this);
            }
            sVar = this.f9498a;
        }
        return sVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: e */
    public DependencyDao mo34844e() {
        DependencyDao bVar;
        if (this.f9499b != null) {
            return this.f9499b;
        }
        synchronized (this) {
            if (this.f9499b == null) {
                this.f9499b = new DependencyDao_Impl(this);
            }
            bVar = this.f9499b;
        }
        return bVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: f */
    public WorkTagDao mo34842f() {
        WorkTagDao vVar;
        if (this.f9500c != null) {
            return this.f9500c;
        }
        synchronized (this) {
            if (this.f9500c == null) {
                this.f9500c = new WorkTagDao_Impl(this);
            }
            vVar = this.f9500c;
        }
        return vVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: g */
    public SystemIdInfoDao mo34840g() {
        SystemIdInfoDao jVar;
        if (this.f9501d != null) {
            return this.f9501d;
        }
        synchronized (this) {
            if (this.f9501d == null) {
                this.f9501d = new SystemIdInfoDao_Impl(this);
            }
            jVar = this.f9501d;
        }
        return jVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: h */
    public WorkNameDao mo34838h() {
        WorkNameDao mVar;
        if (this.f9502e != null) {
            return this.f9502e;
        }
        synchronized (this) {
            if (this.f9502e == null) {
                this.f9502e = new WorkNameDao_Impl(this);
            }
            mVar = this.f9502e;
        }
        return mVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: i */
    public WorkProgressDao mo34836i() {
        WorkProgressDao pVar;
        if (this.f9503f != null) {
            return this.f9503f;
        }
        synchronized (this) {
            if (this.f9503f == null) {
                this.f9503f = new WorkProgressDao_Impl(this);
            }
            pVar = this.f9503f;
        }
        return pVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: j */
    public PreferenceDao mo34834j() {
        PreferenceDao eVar;
        if (this.f9504g != null) {
            return this.f9504g;
        }
        synchronized (this) {
            if (this.f9504g == null) {
                this.f9504g = new PreferenceDao_Impl(this);
            }
            eVar = this.f9504g;
        }
        return eVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: k */
    public RawWorkInfoDao mo34833k() {
        RawWorkInfoDao gVar;
        if (this.f9505h != null) {
            return this.f9505h;
        }
        synchronized (this) {
            if (this.f9505h == null) {
                this.f9505h = new RawWorkInfoDao_Impl(this);
            }
            gVar = this.f9505h;
        }
        return gVar;
    }
}
