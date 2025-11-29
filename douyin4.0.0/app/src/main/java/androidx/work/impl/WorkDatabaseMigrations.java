package androidx.work.impl;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.p046h.p047a.SupportSQLiteDatabase;
import androidx.room.p057a.Migration;
import androidx.work.impl.utils.IdGenerator;
import androidx.work.impl.utils.PreferenceUtils;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.h */
/* loaded from: classes.dex */
public class WorkDatabaseMigrations {

    /* renamed from: A */
    private static final String f9825A = "ALTER TABLE workspec ADD COLUMN `run_in_foreground` INTEGER NOT NULL DEFAULT 0";

    /* renamed from: B */
    private static final String f9826B = "CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))";

    /* renamed from: a */
    public static final int f9827a = 1;

    /* renamed from: b */
    public static final int f9828b = 2;

    /* renamed from: c */
    public static final int f9829c = 3;

    /* renamed from: d */
    public static final int f9830d = 4;

    /* renamed from: e */
    public static final int f9831e = 5;

    /* renamed from: f */
    public static final int f9832f = 6;

    /* renamed from: g */
    public static final int f9833g = 7;

    /* renamed from: h */
    public static final int f9834h = 8;

    /* renamed from: i */
    public static final int f9835i = 9;

    /* renamed from: j */
    public static final int f9836j = 10;

    /* renamed from: k */
    public static final int f9837k = 11;

    /* renamed from: l */
    public static final String f9838l = "INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)";
    @NonNull

    /* renamed from: m */
    public static Migration f9839m = new Migration(1, 2) { // from class: androidx.work.impl.h.1
        @Override // androidx.room.p057a.Migration
        public void migrate(@NonNull SupportSQLiteDatabase cVar) {
            cVar.mo37264c(WorkDatabaseMigrations.f9845s);
            cVar.mo37264c(WorkDatabaseMigrations.f9846t);
            cVar.mo37264c(WorkDatabaseMigrations.f9848v);
            cVar.mo37264c("INSERT OR IGNORE INTO worktag(tag, work_spec_id) SELECT worker_class_name AS tag, id AS work_spec_id FROM workspec");
        }
    };
    @NonNull

    /* renamed from: n */
    public static Migration f9840n = new Migration(3, 4) { // from class: androidx.work.impl.h.2
        @Override // androidx.room.p057a.Migration
        public void migrate(@NonNull SupportSQLiteDatabase cVar) {
            if (Build.VERSION.SDK_INT >= 23) {
                cVar.mo37264c(WorkDatabaseMigrations.f9847u);
            }
        }
    };
    @NonNull

    /* renamed from: o */
    public static Migration f9841o = new Migration(4, 5) { // from class: androidx.work.impl.h.3
        @Override // androidx.room.p057a.Migration
        public void migrate(@NonNull SupportSQLiteDatabase cVar) {
            cVar.mo37264c(WorkDatabaseMigrations.f9849w);
            cVar.mo37264c(WorkDatabaseMigrations.f9850x);
        }
    };
    @NonNull

    /* renamed from: p */
    public static Migration f9842p = new Migration(6, 7) { // from class: androidx.work.impl.h.4
        @Override // androidx.room.p057a.Migration
        public void migrate(@NonNull SupportSQLiteDatabase cVar) {
            cVar.mo37264c(WorkDatabaseMigrations.f9851y);
        }
    };
    @NonNull

    /* renamed from: q */
    public static Migration f9843q = new Migration(7, 8) { // from class: androidx.work.impl.h.5
        @Override // androidx.room.p057a.Migration
        public void migrate(@NonNull SupportSQLiteDatabase cVar) {
            cVar.mo37264c(WorkDatabaseMigrations.f9852z);
        }
    };
    @NonNull

    /* renamed from: r */
    public static Migration f9844r = new Migration(8, 9) { // from class: androidx.work.impl.h.6
        @Override // androidx.room.p057a.Migration
        public void migrate(@NonNull SupportSQLiteDatabase cVar) {
            cVar.mo37264c(WorkDatabaseMigrations.f9825A);
        }
    };

    /* renamed from: s */
    private static final String f9845s = "CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )";

    /* renamed from: t */
    private static final String f9846t = "INSERT INTO SystemIdInfo(work_spec_id, system_id) SELECT work_spec_id, alarm_id AS system_id FROM alarmInfo";

    /* renamed from: u */
    private static final String f9847u = "UPDATE workspec SET schedule_requested_at=0 WHERE state NOT IN (2, 3, 5) AND schedule_requested_at=-1 AND interval_duration<>0";

    /* renamed from: v */
    private static final String f9848v = "DROP TABLE IF EXISTS alarmInfo";

    /* renamed from: w */
    private static final String f9849w = "ALTER TABLE workspec ADD COLUMN `trigger_content_update_delay` INTEGER NOT NULL DEFAULT -1";

    /* renamed from: x */
    private static final String f9850x = "ALTER TABLE workspec ADD COLUMN `trigger_max_content_delay` INTEGER NOT NULL DEFAULT -1";

    /* renamed from: y */
    private static final String f9851y = "CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )";

    /* renamed from: z */
    private static final String f9852z = "CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `workspec` (`period_start_time`)";

    private WorkDatabaseMigrations() {
    }

    /* compiled from: WorkDatabaseMigrations.java */
    /* renamed from: androidx.work.impl.h$a */
    /* loaded from: classes.dex */
    public static class C1368a extends Migration {

        /* renamed from: a */
        final Context f9853a;

        public C1368a(@NonNull Context context, int i, int i2) {
            super(i, i2);
            this.f9853a = context;
        }

        @Override // androidx.room.p057a.Migration
        public void migrate(@NonNull SupportSQLiteDatabase cVar) {
            if (this.endVersion >= 10) {
                cVar.mo37268b(WorkDatabaseMigrations.f9838l, new Object[]{PreferenceUtils.f9978c, 1});
            } else {
                this.f9853a.getSharedPreferences(PreferenceUtils.f9976a, 0).edit().putBoolean(PreferenceUtils.f9978c, true).apply();
            }
        }
    }

    /* compiled from: WorkDatabaseMigrations.java */
    /* renamed from: androidx.work.impl.h$b */
    /* loaded from: classes.dex */
    public static class C1369b extends Migration {

        /* renamed from: a */
        final Context f9854a;

        public C1369b(@NonNull Context context) {
            super(9, 10);
            this.f9854a = context;
        }

        @Override // androidx.room.p057a.Migration
        public void migrate(@NonNull SupportSQLiteDatabase cVar) {
            cVar.mo37264c(WorkDatabaseMigrations.f9826B);
            PreferenceUtils.m34466a(this.f9854a, cVar);
            IdGenerator.m34475a(this.f9854a, cVar);
        }
    }
}
