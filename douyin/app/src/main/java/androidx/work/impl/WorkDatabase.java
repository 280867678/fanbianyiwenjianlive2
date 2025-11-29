package androidx.work.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.room.Database;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import androidx.room.q1;
import androidx.work.d;
import androidx.work.impl.h;
import androidx.work.impl.n.e;
import androidx.work.impl.n.g;
import androidx.work.impl.n.i;
import androidx.work.impl.n.j;
import androidx.work.impl.n.l;
import androidx.work.impl.n.m;
import androidx.work.impl.n.o;
import androidx.work.impl.n.p;
import androidx.work.impl.n.r;
import androidx.work.impl.n.s;
import androidx.work.impl.n.u;
import androidx.work.impl.n.v;
import androidx.work.impl.n.x;
import b.k.a.d;
import b.k.a.i.c;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

@TypeConverters({d.class, x.class})
@Database(entities = {androidx.work.impl.n.a.class, r.class, u.class, i.class, l.class, o.class, androidx.work.impl.n.d.class}, version = 11)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public abstract class WorkDatabase extends RoomDatabase {

    /* renamed from: a  reason: collision with root package name */
    private static final String f2194a = "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (period_start_time + minimum_retention_duration) < ";

    /* renamed from: b  reason: collision with root package name */
    private static final String f2195b = " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";

    /* renamed from: c  reason: collision with root package name */
    private static final long f2196c = TimeUnit.DAYS.toMillis(7);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements d.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f2197a;

        a(Context context) {
            this.f2197a = context;
        }

        @Override // b.k.a.d.c
        @NonNull
        public b.k.a.d a(@NonNull d.b bVar) {
            d.b.a a2 = d.b.a(this.f2197a);
            a2.a(bVar.f2545b).a(bVar.f2546c).a(true);
            return new c().a(a2.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends RoomDatabase.b {
        b() {
        }

        @Override // androidx.room.RoomDatabase.b
        public void c(@NonNull b.k.a.c cVar) {
            super.c(cVar);
            cVar.C();
            try {
                cVar.b(WorkDatabase.k());
                cVar.I();
            } finally {
                cVar.N();
            }
        }
    }

    @NonNull
    public static WorkDatabase a(@NonNull Context context, @NonNull Executor executor, boolean z) {
        RoomDatabase.a aVar;
        if (z) {
            aVar = q1.a(context, WorkDatabase.class).a();
        } else {
            aVar = q1.a(context, WorkDatabase.class, i.a());
            aVar.a((d.c) new a(context));
        }
        return (WorkDatabase) aVar.a(executor).a(i()).a(h.w).a(new h.g(context, 2, 3)).a(h.x).a(h.y).a(new h.g(context, 5, 6)).a(h.z).a(h.A).a(h.B).a(new h.C0069h(context)).a(new h.g(context, 10, 11)).d().b();
    }

    static RoomDatabase.b i() {
        return new b();
    }

    static long j() {
        return System.currentTimeMillis() - f2196c;
    }

    @NonNull
    static String k() {
        return f2194a + j() + f2195b;
    }

    @NonNull
    public abstract androidx.work.impl.n.b a();

    @NonNull
    public abstract e b();

    @NonNull
    public abstract g c();

    @NonNull
    public abstract j d();

    @NonNull
    public abstract m e();

    @NonNull
    public abstract p f();

    @NonNull
    public abstract s g();

    @NonNull
    public abstract v h();
}
