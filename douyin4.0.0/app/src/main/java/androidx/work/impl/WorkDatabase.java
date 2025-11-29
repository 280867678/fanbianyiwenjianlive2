package androidx.work.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.p046h.p047a.SupportSQLiteDatabase;
import androidx.p046h.p047a.SupportSQLiteOpenHelper;
import androidx.p046h.p047a.p048a.FrameworkSQLiteOpenHelperFactory;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import androidx.work.Data;
import androidx.work.impl.WorkDatabaseMigrations;
import androidx.work.impl.p066b.C1313a;
import androidx.work.impl.p066b.DependencyDao;
import androidx.work.impl.p066b.Preference;
import androidx.work.impl.p066b.PreferenceDao;
import androidx.work.impl.p066b.RawWorkInfoDao;
import androidx.work.impl.p066b.SystemIdInfo;
import androidx.work.impl.p066b.SystemIdInfoDao;
import androidx.work.impl.p066b.WorkName;
import androidx.work.impl.p066b.WorkNameDao;
import androidx.work.impl.p066b.WorkProgress;
import androidx.work.impl.p066b.WorkProgressDao;
import androidx.work.impl.p066b.WorkSpec;
import androidx.work.impl.p066b.WorkSpecDao;
import androidx.work.impl.p066b.WorkTag;
import androidx.work.impl.p066b.WorkTagDao;
import androidx.work.impl.p066b.WorkTypeConverters;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

@TypeConverters({Data.class, WorkTypeConverters.class})
@Database(entities = {C1313a.class, WorkSpec.class, WorkTag.class, SystemIdInfo.class, WorkName.class, WorkProgress.class, Preference.class}, version = 11)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public abstract class WorkDatabase extends RoomDatabase {

    /* renamed from: a */
    private static final String f9494a = "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (period_start_time + minimum_retention_duration) < ";

    /* renamed from: b */
    private static final String f9495b = " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";

    /* renamed from: c */
    private static final long f9496c = TimeUnit.DAYS.toMillis(7);

    @NonNull
    /* renamed from: d */
    public abstract WorkSpecDao mo34846d();

    @NonNull
    /* renamed from: e */
    public abstract DependencyDao mo34844e();

    @NonNull
    /* renamed from: f */
    public abstract WorkTagDao mo34842f();

    @NonNull
    /* renamed from: g */
    public abstract SystemIdInfoDao mo34840g();

    @NonNull
    /* renamed from: h */
    public abstract WorkNameDao mo34838h();

    @NonNull
    /* renamed from: i */
    public abstract WorkProgressDao mo34836i();

    @NonNull
    /* renamed from: j */
    public abstract PreferenceDao mo34834j();

    @NonNull
    /* renamed from: k */
    public abstract RawWorkInfoDao mo34833k();

    @NonNull
    /* renamed from: a */
    public static WorkDatabase m34856a(@NonNull final Context context, @NonNull Executor executor, boolean z) {
        RoomDatabase.C1058a aVar;
        if (z) {
            aVar = Room.m35897a(context, WorkDatabase.class).m35996a();
        } else {
            aVar = Room.m35896a(context, WorkDatabase.class, WorkDatabasePathHelper.m34580a());
            aVar.m35995a(new SupportSQLiteOpenHelper.AbstractC0783c() { // from class: androidx.work.impl.WorkDatabase.1
                @Override // androidx.p046h.p047a.SupportSQLiteOpenHelper.AbstractC0783c
                @NonNull
                /* renamed from: a */
                public SupportSQLiteOpenHelper mo34853a(@NonNull SupportSQLiteOpenHelper.C0781b bVar) {
                    SupportSQLiteOpenHelper.C0781b.C0782a a = SupportSQLiteOpenHelper.C0781b.m37246a(context);
                    a.m37243a(bVar.f6896b).m37244a(bVar.f6897c).m37242a(true);
                    return new FrameworkSQLiteOpenHelperFactory().mo34853a(a.m37245a());
                }
            });
        }
        return (WorkDatabase) aVar.m35990a(executor).m35993a(m34857a()).m35988a(WorkDatabaseMigrations.f9839m).m35988a(new WorkDatabaseMigrations.C1368a(context, 2, 3)).m35988a(WorkDatabaseMigrations.f9840n).m35988a(WorkDatabaseMigrations.f9841o).m35988a(new WorkDatabaseMigrations.C1368a(context, 5, 6)).m35988a(WorkDatabaseMigrations.f9842p).m35988a(WorkDatabaseMigrations.f9843q).m35988a(WorkDatabaseMigrations.f9844r).m35988a(new WorkDatabaseMigrations.C1369b(context)).m35988a(new WorkDatabaseMigrations.C1368a(context, 10, 11)).m35985c().m35983e();
    }

    /* renamed from: a */
    static RoomDatabase.AbstractC1059b m34857a() {
        return new RoomDatabase.AbstractC1059b() { // from class: androidx.work.impl.WorkDatabase.2
            @Override // androidx.room.RoomDatabase.AbstractC1059b
            /* renamed from: b */
            public void mo34852b(@NonNull SupportSQLiteDatabase cVar) {
                super.mo34852b(cVar);
                cVar.mo37286a();
                try {
                    cVar.mo37264c(WorkDatabase.m34855b());
                    cVar.mo37263d();
                } finally {
                    cVar.mo37267c();
                }
            }
        };
    }

    @NonNull
    /* renamed from: b */
    static String m34855b() {
        return f9494a + m34854c() + f9495b;
    }

    /* renamed from: c */
    static long m34854c() {
        return System.currentTimeMillis() - f9496c;
    }
}
