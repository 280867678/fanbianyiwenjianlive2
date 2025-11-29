package androidx.work.impl;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* compiled from: WorkDatabaseMigrations.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    public static final int f2227a = 1;

    /* renamed from: b  reason: collision with root package name */
    public static final int f2228b = 2;

    /* renamed from: c  reason: collision with root package name */
    public static final int f2229c = 3;

    /* renamed from: d  reason: collision with root package name */
    public static final int f2230d = 4;
    public static final int e = 5;
    public static final int f = 6;
    public static final int g = 7;
    public static final int h = 8;
    public static final int i = 9;
    public static final int j = 10;
    public static final int k = 11;
    private static final String l = "CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )";
    private static final String m = "INSERT INTO SystemIdInfo(work_spec_id, system_id) SELECT work_spec_id, alarm_id AS system_id FROM alarmInfo";
    private static final String n = "UPDATE workspec SET schedule_requested_at=0 WHERE state NOT IN (2, 3, 5) AND schedule_requested_at=-1 AND interval_duration<>0";
    private static final String o = "DROP TABLE IF EXISTS alarmInfo";
    private static final String p = "ALTER TABLE workspec ADD COLUMN `trigger_content_update_delay` INTEGER NOT NULL DEFAULT -1";
    private static final String q = "ALTER TABLE workspec ADD COLUMN `trigger_max_content_delay` INTEGER NOT NULL DEFAULT -1";
    private static final String r = "CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )";
    private static final String s = "CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `workspec` (`period_start_time`)";
    private static final String t = "ALTER TABLE workspec ADD COLUMN `run_in_foreground` INTEGER NOT NULL DEFAULT 0";
    public static final String u = "INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)";
    private static final String v = "CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))";
    @NonNull
    public static androidx.room.a2.c w = new a(1, 2);
    @NonNull
    public static androidx.room.a2.c x = new b(3, 4);
    @NonNull
    public static androidx.room.a2.c y = new c(4, 5);
    @NonNull
    public static androidx.room.a2.c z = new d(6, 7);
    @NonNull
    public static androidx.room.a2.c A = new e(7, 8);
    @NonNull
    public static androidx.room.a2.c B = new f(8, 9);

    /* compiled from: WorkDatabaseMigrations.java */
    /* loaded from: classes.dex */
    class a extends androidx.room.a2.c {
        a(int i, int i2) {
            super(i, i2);
        }

        @Override // androidx.room.a2.c
        public void migrate(@NonNull b.k.a.c cVar) {
            cVar.b(h.l);
            cVar.b(h.m);
            cVar.b(h.o);
            cVar.b("INSERT OR IGNORE INTO worktag(tag, work_spec_id) SELECT worker_class_name AS tag, id AS work_spec_id FROM workspec");
        }
    }

    /* compiled from: WorkDatabaseMigrations.java */
    /* loaded from: classes.dex */
    class b extends androidx.room.a2.c {
        b(int i, int i2) {
            super(i, i2);
        }

        @Override // androidx.room.a2.c
        public void migrate(@NonNull b.k.a.c cVar) {
            if (Build.VERSION.SDK_INT >= 23) {
                cVar.b(h.n);
            }
        }
    }

    /* compiled from: WorkDatabaseMigrations.java */
    /* loaded from: classes.dex */
    class c extends androidx.room.a2.c {
        c(int i, int i2) {
            super(i, i2);
        }

        @Override // androidx.room.a2.c
        public void migrate(@NonNull b.k.a.c cVar) {
            cVar.b(h.p);
            cVar.b(h.q);
        }
    }

    /* compiled from: WorkDatabaseMigrations.java */
    /* loaded from: classes.dex */
    class d extends androidx.room.a2.c {
        d(int i, int i2) {
            super(i, i2);
        }

        @Override // androidx.room.a2.c
        public void migrate(@NonNull b.k.a.c cVar) {
            cVar.b(h.r);
        }
    }

    /* compiled from: WorkDatabaseMigrations.java */
    /* loaded from: classes.dex */
    class e extends androidx.room.a2.c {
        e(int i, int i2) {
            super(i, i2);
        }

        @Override // androidx.room.a2.c
        public void migrate(@NonNull b.k.a.c cVar) {
            cVar.b(h.s);
        }
    }

    /* compiled from: WorkDatabaseMigrations.java */
    /* loaded from: classes.dex */
    class f extends androidx.room.a2.c {
        f(int i, int i2) {
            super(i, i2);
        }

        @Override // androidx.room.a2.c
        public void migrate(@NonNull b.k.a.c cVar) {
            cVar.b(h.t);
        }
    }

    /* compiled from: WorkDatabaseMigrations.java */
    /* loaded from: classes.dex */
    public static class g extends androidx.room.a2.c {

        /* renamed from: a  reason: collision with root package name */
        final Context f2231a;

        public g(@NonNull Context context, int i, int i2) {
            super(i, i2);
            this.f2231a = context;
        }

        @Override // androidx.room.a2.c
        public void migrate(@NonNull b.k.a.c cVar) {
            if (this.endVersion >= 10) {
                cVar.b(h.u, new Object[]{androidx.work.impl.utils.f.f2367d, 1});
            } else {
                this.f2231a.getSharedPreferences(androidx.work.impl.utils.f.f2365b, 0).edit().putBoolean(androidx.work.impl.utils.f.f2367d, true).apply();
            }
        }
    }

    /* compiled from: WorkDatabaseMigrations.java */
    /* renamed from: androidx.work.impl.h$h  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0069h extends androidx.room.a2.c {

        /* renamed from: a  reason: collision with root package name */
        final Context f2232a;

        public C0069h(@NonNull Context context) {
            super(9, 10);
            this.f2232a = context;
        }

        @Override // androidx.room.a2.c
        public void migrate(@NonNull b.k.a.c cVar) {
            cVar.b(h.v);
            androidx.work.impl.utils.f.a(this.f2232a, cVar);
            androidx.work.impl.utils.c.a(this.f2232a, cVar);
        }
    }

    private h() {
    }
}
