package androidx.work.impl.n;

import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.app.NotificationCompat;
import androidx.room.ColumnInfo;
import androidx.room.Embedded;
import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;
import androidx.room.Relation;
import androidx.work.BackoffPolicy;
import androidx.work.WorkInfo;
import androidx.work.d;
import androidx.work.j;
import androidx.work.m;
import androidx.work.s;
import com.alipay.sdk.util.g;
import com.lzy.okgo.model.Progress;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* compiled from: WorkSpec.java */
@Entity(indices = {@Index({"schedule_requested_at"}), @Index({"period_start_time"})})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public final class r {
    public static final long s = -1;
    @NonNull
    @PrimaryKey
    @ColumnInfo(name = "id")

    /* renamed from: a  reason: collision with root package name */
    public String f2308a;
    @NonNull
    @ColumnInfo(name = "state")

    /* renamed from: b  reason: collision with root package name */
    public WorkInfo.State f2309b;
    @NonNull
    @ColumnInfo(name = "worker_class_name")

    /* renamed from: c  reason: collision with root package name */
    public String f2310c;
    @ColumnInfo(name = "input_merger_class_name")

    /* renamed from: d  reason: collision with root package name */
    public String f2311d;
    @NonNull
    @ColumnInfo(name = "input")
    public d e;
    @NonNull
    @ColumnInfo(name = "output")
    public d f;
    @ColumnInfo(name = "initial_delay")
    public long g;
    @ColumnInfo(name = "interval_duration")
    public long h;
    @ColumnInfo(name = "flex_duration")
    public long i;
    @NonNull
    @Embedded
    public androidx.work.b j;
    @IntRange(from = 0)
    @ColumnInfo(name = "run_attempt_count")
    public int k;
    @NonNull
    @ColumnInfo(name = "backoff_policy")
    public BackoffPolicy l;
    @ColumnInfo(name = "backoff_delay_duration")
    public long m;
    @ColumnInfo(name = "period_start_time")
    public long n;
    @ColumnInfo(name = "minimum_retention_duration")
    public long o;
    @ColumnInfo(name = "schedule_requested_at")
    public long p;
    @ColumnInfo(name = "run_in_foreground")
    public boolean q;
    private static final String r = j.a("WorkSpec");
    public static final b.a.a.d.a<List<c>, List<WorkInfo>> t = new a();

    /* compiled from: WorkSpec.java */
    /* loaded from: classes.dex */
    class a implements b.a.a.d.a<List<c>, List<WorkInfo>> {
        a() {
        }

        public List<WorkInfo> a(List<c> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            for (c cVar : list) {
                arrayList.add(cVar.a());
            }
            return arrayList;
        }
    }

    /* compiled from: WorkSpec.java */
    /* loaded from: classes.dex */
    public static class b {
        @ColumnInfo(name = "id")

        /* renamed from: a  reason: collision with root package name */
        public String f2312a;
        @ColumnInfo(name = "state")

        /* renamed from: b  reason: collision with root package name */
        public WorkInfo.State f2313b;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f2313b != bVar.f2313b) {
                return false;
            }
            return this.f2312a.equals(bVar.f2312a);
        }

        public int hashCode() {
            return (this.f2312a.hashCode() * 31) + this.f2313b.hashCode();
        }
    }

    /* compiled from: WorkSpec.java */
    /* loaded from: classes.dex */
    public static class c {
        @ColumnInfo(name = "id")

        /* renamed from: a  reason: collision with root package name */
        public String f2314a;
        @ColumnInfo(name = "state")

        /* renamed from: b  reason: collision with root package name */
        public WorkInfo.State f2315b;
        @ColumnInfo(name = "output")

        /* renamed from: c  reason: collision with root package name */
        public d f2316c;
        @ColumnInfo(name = "run_attempt_count")

        /* renamed from: d  reason: collision with root package name */
        public int f2317d;
        @Relation(entity = u.class, entityColumn = "work_spec_id", parentColumn = "id", projection = {Progress.TAG})
        public List<String> e;
        @Relation(entity = o.class, entityColumn = "work_spec_id", parentColumn = "id", projection = {NotificationCompat.l0})
        public List<d> f;

        @NonNull
        public WorkInfo a() {
            d dVar;
            List<d> list = this.f;
            if (list == null || list.isEmpty()) {
                dVar = d.f2184c;
            } else {
                dVar = this.f.get(0);
            }
            return new WorkInfo(UUID.fromString(this.f2314a), this.f2315b, this.f2316c, this.e, dVar, this.f2317d);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (this.f2317d != cVar.f2317d) {
                return false;
            }
            String str = this.f2314a;
            if (str == null ? cVar.f2314a != null : !str.equals(cVar.f2314a)) {
                return false;
            }
            if (this.f2315b != cVar.f2315b) {
                return false;
            }
            d dVar = this.f2316c;
            if (dVar == null ? cVar.f2316c != null : !dVar.equals(cVar.f2316c)) {
                return false;
            }
            List<String> list = this.e;
            if (list == null ? cVar.e != null : !list.equals(cVar.e)) {
                return false;
            }
            List<d> list2 = this.f;
            List<d> list3 = cVar.f;
            return list2 != null ? list2.equals(list3) : list3 == null;
        }

        public int hashCode() {
            String str = this.f2314a;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            WorkInfo.State state = this.f2315b;
            int hashCode2 = (hashCode + (state != null ? state.hashCode() : 0)) * 31;
            d dVar = this.f2316c;
            int hashCode3 = (((hashCode2 + (dVar != null ? dVar.hashCode() : 0)) * 31) + this.f2317d) * 31;
            List<String> list = this.e;
            int hashCode4 = (hashCode3 + (list != null ? list.hashCode() : 0)) * 31;
            List<d> list2 = this.f;
            if (list2 != null) {
                i = list2.hashCode();
            }
            return hashCode4 + i;
        }
    }

    public r(@NonNull String str, @NonNull String str2) {
        this.f2309b = WorkInfo.State.ENQUEUED;
        d dVar = d.f2184c;
        this.e = dVar;
        this.f = dVar;
        this.j = androidx.work.b.i;
        this.l = BackoffPolicy.EXPONENTIAL;
        this.m = 30000L;
        this.p = -1L;
        this.f2308a = str;
        this.f2310c = str2;
    }

    public void a(long j) {
        if (j > s.e) {
            j.a().e(r, "Backoff delay duration exceeds maximum value", new Throwable[0]);
            j = 18000000;
        }
        if (j < s.f) {
            j.a().e(r, "Backoff delay duration less than minimum value", new Throwable[0]);
            j = 10000;
        }
        this.m = j;
    }

    public void b(long j) {
        if (j < m.g) {
            j.a().e(r, String.format("Interval duration lesser than minimum allowed value; Changed to %s", Long.valueOf((long) m.g)), new Throwable[0]);
            j = 900000;
        }
        a(j, j);
    }

    public boolean c() {
        return this.f2309b == WorkInfo.State.ENQUEUED && this.k > 0;
    }

    public boolean d() {
        return this.h != 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        if (this.g != rVar.g || this.h != rVar.h || this.i != rVar.i || this.k != rVar.k || this.m != rVar.m || this.n != rVar.n || this.o != rVar.o || this.p != rVar.p || this.q != rVar.q || !this.f2308a.equals(rVar.f2308a) || this.f2309b != rVar.f2309b || !this.f2310c.equals(rVar.f2310c)) {
            return false;
        }
        String str = this.f2311d;
        if (str == null ? rVar.f2311d == null : str.equals(rVar.f2311d)) {
            return this.e.equals(rVar.e) && this.f.equals(rVar.f) && this.j.equals(rVar.j) && this.l == rVar.l;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((this.f2308a.hashCode() * 31) + this.f2309b.hashCode()) * 31) + this.f2310c.hashCode()) * 31;
        String str = this.f2311d;
        int hashCode2 = str != null ? str.hashCode() : 0;
        long j = this.g;
        long j2 = this.h;
        long j3 = this.i;
        long j4 = this.m;
        long j5 = this.n;
        long j6 = this.o;
        long j7 = this.p;
        return ((((((((((((((((((((((((((hashCode + hashCode2) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.j.hashCode()) * 31) + this.k) * 31) + this.l.hashCode()) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31) + ((int) (j6 ^ (j6 >>> 32)))) * 31) + ((int) (j7 ^ (j7 >>> 32)))) * 31) + (this.q ? 1 : 0);
    }

    @NonNull
    public String toString() {
        return "{WorkSpec: " + this.f2308a + g.f3195d;
    }

    public void a(long j, long j2) {
        if (j < m.g) {
            j.a().e(r, String.format("Interval duration lesser than minimum allowed value; Changed to %s", Long.valueOf((long) m.g)), new Throwable[0]);
            j = 900000;
        }
        if (j2 < m.h) {
            j.a().e(r, String.format("Flex duration lesser than minimum allowed value; Changed to %s", Long.valueOf((long) m.h)), new Throwable[0]);
            j2 = 300000;
        }
        if (j2 > j) {
            j.a().e(r, String.format("Flex duration greater than interval duration; Changed to %s", Long.valueOf(j)), new Throwable[0]);
            j2 = j;
        }
        this.h = j;
        this.i = j2;
    }

    public boolean b() {
        return !androidx.work.b.i.equals(this.j);
    }

    public r(@NonNull r rVar) {
        this.f2309b = WorkInfo.State.ENQUEUED;
        d dVar = d.f2184c;
        this.e = dVar;
        this.f = dVar;
        this.j = androidx.work.b.i;
        this.l = BackoffPolicy.EXPONENTIAL;
        this.m = 30000L;
        this.p = -1L;
        this.f2308a = rVar.f2308a;
        this.f2310c = rVar.f2310c;
        this.f2309b = rVar.f2309b;
        this.f2311d = rVar.f2311d;
        this.e = new d(rVar.e);
        this.f = new d(rVar.f);
        this.g = rVar.g;
        this.h = rVar.h;
        this.i = rVar.i;
        this.j = new androidx.work.b(rVar.j);
        this.k = rVar.k;
        this.l = rVar.l;
        this.m = rVar.m;
        this.n = rVar.n;
        this.o = rVar.o;
        this.p = rVar.p;
        this.q = rVar.q;
    }

    public long a() {
        long j;
        boolean z = false;
        if (c()) {
            if (this.l == BackoffPolicy.LINEAR) {
                z = true;
            }
            if (z) {
                j = this.m * this.k;
            } else {
                j = Math.scalb((float) this.m, this.k - 1);
            }
            return this.n + Math.min((long) s.e, j);
        }
        long j2 = 0;
        if (d()) {
            long currentTimeMillis = System.currentTimeMillis();
            long j3 = this.n;
            if (j3 == 0) {
                j3 = this.g + currentTimeMillis;
            }
            if (this.i != this.h) {
                z = true;
            }
            if (z) {
                if (this.n == 0) {
                    j2 = this.i * (-1);
                }
                return j3 + this.h + j2;
            }
            if (this.n != 0) {
                j2 = this.h;
            }
            return j3 + j2;
        }
        long j4 = this.n;
        if (j4 == 0) {
            j4 = System.currentTimeMillis();
        }
        return j4 + this.g;
    }
}
