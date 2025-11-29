package androidx.work.impl;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.p043h.p044a.SupportSQLiteDatabase;
import androidx.room.p055a.Migration;
import androidx.work.impl.utils.Preferences;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.g */
/* loaded from: classes.dex */
public class WorkDatabaseMigrations {

    /* renamed from: a */
    public static final int f8362a = 1;

    /* renamed from: b */
    public static final int f8363b = 2;

    /* renamed from: c */
    public static final int f8364c = 3;

    /* renamed from: d */
    public static final int f8365d = 4;

    /* renamed from: e */
    public static final int f8366e = 5;

    /* renamed from: f */
    public static Migration f8367f = new Migration(1, 2) { // from class: androidx.work.impl.g.1
        @Override // androidx.room.p055a.Migration
        public void migrate(@NonNull SupportSQLiteDatabase cVar) {
            cVar.mo33588c(WorkDatabaseMigrations.f8370i);
            cVar.mo33588c(WorkDatabaseMigrations.f8371j);
            cVar.mo33588c(WorkDatabaseMigrations.f8373l);
            cVar.mo33588c("INSERT OR IGNORE INTO worktag(tag, work_spec_id) SELECT worker_class_name AS tag, id AS work_spec_id FROM workspec");
        }
    };

    /* renamed from: g */
    public static Migration f8368g = new Migration(3, 4) { // from class: androidx.work.impl.g.2
        @Override // androidx.room.p055a.Migration
        public void migrate(@NonNull SupportSQLiteDatabase cVar) {
            if (Build.VERSION.SDK_INT >= 23) {
                cVar.mo33588c(WorkDatabaseMigrations.f8372k);
            }
        }
    };

    /* renamed from: h */
    public static Migration f8369h = new Migration(4, 5) { // from class: androidx.work.impl.g.3
        @Override // androidx.room.p055a.Migration
        public void migrate(@NonNull SupportSQLiteDatabase cVar) {
            cVar.mo33588c(WorkDatabaseMigrations.f8374m);
            cVar.mo33588c(WorkDatabaseMigrations.f8375n);
        }
    };

    /* renamed from: i */
    private static final String f8370i = "CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )";

    /* renamed from: j */
    private static final String f8371j = "INSERT INTO SystemIdInfo(work_spec_id, system_id) SELECT work_spec_id, alarm_id AS system_id FROM alarmInfo";

    /* renamed from: k */
    private static final String f8372k = "UPDATE workspec SET schedule_requested_at=0 WHERE state NOT IN (2, 3, 5) AND schedule_requested_at=-1 AND interval_duration<>0";

    /* renamed from: l */
    private static final String f8373l = "DROP TABLE IF EXISTS alarmInfo";

    /* renamed from: m */
    private static final String f8374m = "ALTER TABLE workspec ADD COLUMN `trigger_content_update_delay` INTEGER NOT NULL DEFAULT -1";

    /* renamed from: n */
    private static final String f8375n = "ALTER TABLE workspec ADD COLUMN `trigger_max_content_delay` INTEGER NOT NULL DEFAULT -1";

    private WorkDatabaseMigrations() {
    }

    /* compiled from: WorkDatabaseMigrations.java */
    /* renamed from: androidx.work.impl.g$a */
    /* loaded from: classes.dex */
    public static class C1177a extends Migration {

        /* renamed from: a */
        final Context f8376a;

        public C1177a(@NonNull Context context, int i, int i2) {
            super(i, i2);
            this.f8376a = context;
        }

        @Override // androidx.room.p055a.Migration
        public void migrate(@NonNull SupportSQLiteDatabase cVar) {
            new Preferences(this.f8376a).m30553a(true);
        }
    }
}
