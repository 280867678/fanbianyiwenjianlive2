package androidx.work.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.p043h.p044a.SupportSQLiteDatabase;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import androidx.work.Data;
import androidx.work.impl.WorkDatabaseMigrations;
import androidx.work.impl.p064b.Dependency;
import androidx.work.impl.p064b.DependencyDao;
import androidx.work.impl.p064b.SystemIdInfo;
import androidx.work.impl.p064b.SystemIdInfoDao;
import androidx.work.impl.p064b.WorkName;
import androidx.work.impl.p064b.WorkNameDao;
import androidx.work.impl.p064b.WorkSpec;
import androidx.work.impl.p064b.WorkSpecDao;
import androidx.work.impl.p064b.WorkTag;
import androidx.work.impl.p064b.WorkTagDao;
import androidx.work.impl.p064b.WorkTypeConverters;
import java.util.concurrent.TimeUnit;

@TypeConverters({Data.class, WorkTypeConverters.class})
@Database(entities = {Dependency.class, WorkSpec.class, WorkTag.class, SystemIdInfo.class, WorkName.class}, version = 5)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public abstract class WorkDatabase extends RoomDatabase {

    /* renamed from: a */
    private static final String f8101a = "androidx.work.workdb";

    /* renamed from: b */
    private static final String f8102b = "UPDATE workspec SET state=0, schedule_requested_at=-1 WHERE state=1";

    /* renamed from: c */
    private static final String f8103c = "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (period_start_time + minimum_retention_duration) < ";

    /* renamed from: d */
    private static final String f8104d = " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";

    /* renamed from: e */
    private static final long f8105e = TimeUnit.DAYS.toMillis(7);

    /* renamed from: d */
    public abstract WorkSpecDao mo30872d();

    /* renamed from: e */
    public abstract DependencyDao mo30870e();

    /* renamed from: f */
    public abstract WorkTagDao mo30868f();

    /* renamed from: g */
    public abstract SystemIdInfoDao mo30866g();

    /* renamed from: h */
    public abstract WorkNameDao mo30865h();

    /* renamed from: a */
    public static WorkDatabase m30881a(Context context, boolean z) {
        RoomDatabase.C0914a aVar;
        if (z) {
            aVar = Room.m31899a(context, WorkDatabase.class).m31951a();
        } else {
            aVar = Room.m31898a(context, WorkDatabase.class, f8101a);
        }
        return (WorkDatabase) aVar.m31948a(m30882a()).m31945a(WorkDatabaseMigrations.f8367f).m31945a(new WorkDatabaseMigrations.C1177a(context, 2, 3)).m31945a(WorkDatabaseMigrations.f8368g).m31945a(WorkDatabaseMigrations.f8369h).m31944b().m31943c();
    }

    /* renamed from: a */
    static RoomDatabase.AbstractC0915b m30882a() {
        return new RoomDatabase.AbstractC0915b() { // from class: androidx.work.impl.WorkDatabase.1
            @Override // androidx.room.RoomDatabase.AbstractC0915b
            /* renamed from: b */
            public void mo30878b(@NonNull SupportSQLiteDatabase cVar) {
                super.mo30878b(cVar);
                cVar.mo33610a();
                try {
                    cVar.mo33588c(WorkDatabase.f8102b);
                    cVar.mo33588c(WorkDatabase.m30880b());
                    cVar.mo33587d();
                } finally {
                    cVar.mo33591c();
                }
            }
        };
    }

    /* renamed from: b */
    static String m30880b() {
        return f8103c + m30879c() + f8104d;
    }

    /* renamed from: c */
    static long m30879c() {
        return System.currentTimeMillis() - f8105e;
    }
}
