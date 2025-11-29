package androidx.work.impl.p066b;

import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.app.NotificationCompat;
import androidx.p004a.p005a.p008c.Function;
import androidx.room.ColumnInfo;
import androidx.room.Embedded;
import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;
import androidx.room.Relation;
import androidx.work.BackoffPolicy;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.Logger;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkInfo;
import androidx.work.WorkRequest;
import com.alipay.sdk.util.C1705g;
import com.lzy.okgo.model.Progress;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity(indices = {@Index({"schedule_requested_at"}), @Index({"period_start_time"})})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.b.r */
/* loaded from: classes.dex */
public final class WorkSpec {

    /* renamed from: a */
    public static final long f9584a = -1;
    @NonNull
    @PrimaryKey
    @ColumnInfo(name = "id")

    /* renamed from: b */
    public String f9587b;
    @NonNull
    @ColumnInfo(name = "state")

    /* renamed from: c */
    public WorkInfo.State f9588c;
    @NonNull
    @ColumnInfo(name = "worker_class_name")

    /* renamed from: d */
    public String f9589d;
    @ColumnInfo(name = "input_merger_class_name")

    /* renamed from: e */
    public String f9590e;
    @NonNull
    @ColumnInfo(name = "input")

    /* renamed from: f */
    public Data f9591f;
    @NonNull
    @ColumnInfo(name = "output")

    /* renamed from: g */
    public Data f9592g;
    @ColumnInfo(name = "initial_delay")

    /* renamed from: h */
    public long f9593h;
    @ColumnInfo(name = "interval_duration")

    /* renamed from: i */
    public long f9594i;
    @ColumnInfo(name = "flex_duration")

    /* renamed from: j */
    public long f9595j;
    @NonNull
    @Embedded

    /* renamed from: k */
    public Constraints f9596k;
    @IntRange(from = 0)
    @ColumnInfo(name = "run_attempt_count")

    /* renamed from: l */
    public int f9597l;
    @NonNull
    @ColumnInfo(name = "backoff_policy")

    /* renamed from: m */
    public BackoffPolicy f9598m;
    @ColumnInfo(name = "backoff_delay_duration")

    /* renamed from: n */
    public long f9599n;
    @ColumnInfo(name = "period_start_time")

    /* renamed from: o */
    public long f9600o;
    @ColumnInfo(name = "minimum_retention_duration")

    /* renamed from: p */
    public long f9601p;
    @ColumnInfo(name = "schedule_requested_at")

    /* renamed from: q */
    public long f9602q;
    @ColumnInfo(name = "run_in_foreground")

    /* renamed from: r */
    public boolean f9603r;

    /* renamed from: t */
    private static final String f9586t = Logger.m34417a("WorkSpec");

    /* renamed from: s */
    public static final Function<List<C1326b>, List<WorkInfo>> f9585s = new Function<List<C1326b>, List<WorkInfo>>() { // from class: androidx.work.impl.b.r.1
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public List<WorkInfo> mo34461a(List<C1326b> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            for (C1326b bVar : list) {
                arrayList.add(bVar.m34743a());
            }
            return arrayList;
        }
    };

    public WorkSpec(@NonNull String str, @NonNull String str2) {
        this.f9588c = WorkInfo.State.ENQUEUED;
        this.f9591f = Data.f9483a;
        this.f9592g = Data.f9483a;
        this.f9596k = Constraints.f9463a;
        this.f9598m = BackoffPolicy.EXPONENTIAL;
        this.f9599n = 30000L;
        this.f9602q = -1L;
        this.f9587b = str;
        this.f9589d = str2;
    }

    public WorkSpec(@NonNull WorkSpec rVar) {
        this.f9588c = WorkInfo.State.ENQUEUED;
        this.f9591f = Data.f9483a;
        this.f9592g = Data.f9483a;
        this.f9596k = Constraints.f9463a;
        this.f9598m = BackoffPolicy.EXPONENTIAL;
        this.f9599n = 30000L;
        this.f9602q = -1L;
        this.f9587b = rVar.f9587b;
        this.f9589d = rVar.f9589d;
        this.f9588c = rVar.f9588c;
        this.f9590e = rVar.f9590e;
        this.f9591f = new Data(rVar.f9591f);
        this.f9592g = new Data(rVar.f9592g);
        this.f9593h = rVar.f9593h;
        this.f9594i = rVar.f9594i;
        this.f9595j = rVar.f9595j;
        this.f9596k = new Constraints(rVar.f9596k);
        this.f9597l = rVar.f9597l;
        this.f9598m = rVar.f9598m;
        this.f9599n = rVar.f9599n;
        this.f9600o = rVar.f9600o;
        this.f9601p = rVar.f9601p;
        this.f9602q = rVar.f9602q;
        this.f9603r = rVar.f9603r;
    }

    /* renamed from: a */
    public void m34750a(long j) {
        if (j > WorkRequest.f10063d) {
            Logger.m34419a().mo34413d(f9586t, "Backoff delay duration exceeds maximum value", new Throwable[0]);
            j = 18000000;
        }
        if (j < WorkRequest.f10064e) {
            Logger.m34419a().mo34413d(f9586t, "Backoff delay duration less than minimum value", new Throwable[0]);
            j = 10000;
        }
        this.f9599n = j;
    }

    /* renamed from: a */
    public boolean m34751a() {
        return this.f9594i != 0;
    }

    /* renamed from: b */
    public boolean m34748b() {
        return this.f9588c == WorkInfo.State.ENQUEUED && this.f9597l > 0;
    }

    /* renamed from: b */
    public void m34747b(long j) {
        if (j < PeriodicWorkRequest.f10054a) {
            Logger.m34419a().mo34413d(f9586t, String.format("Interval duration lesser than minimum allowed value; Changed to %s", Long.valueOf((long) PeriodicWorkRequest.f10054a)), new Throwable[0]);
            j = 900000;
        }
        m34749a(j, j);
    }

    /* renamed from: a */
    public void m34749a(long j, long j2) {
        if (j < PeriodicWorkRequest.f10054a) {
            Logger.m34419a().mo34413d(f9586t, String.format("Interval duration lesser than minimum allowed value; Changed to %s", Long.valueOf((long) PeriodicWorkRequest.f10054a)), new Throwable[0]);
            j = 900000;
        }
        if (j2 < PeriodicWorkRequest.f10055b) {
            Logger.m34419a().mo34413d(f9586t, String.format("Flex duration lesser than minimum allowed value; Changed to %s", Long.valueOf((long) PeriodicWorkRequest.f10055b)), new Throwable[0]);
            j2 = 300000;
        }
        if (j2 > j) {
            Logger.m34419a().mo34413d(f9586t, String.format("Flex duration greater than interval duration; Changed to %s", Long.valueOf(j)), new Throwable[0]);
            j2 = j;
        }
        this.f9594i = j;
        this.f9595j = j2;
    }

    /* renamed from: c */
    public long m34746c() {
        long j;
        boolean z = false;
        if (m34748b()) {
            if (this.f9598m == BackoffPolicy.LINEAR) {
                z = true;
            }
            if (z) {
                j = this.f9599n * this.f9597l;
            } else {
                j = Math.scalb((float) this.f9599n, this.f9597l - 1);
            }
            return this.f9600o + Math.min((long) WorkRequest.f10063d, j);
        }
        long j2 = 0;
        if (m34751a()) {
            long currentTimeMillis = System.currentTimeMillis();
            long j3 = this.f9600o;
            if (j3 == 0) {
                j3 = this.f9593h + currentTimeMillis;
            }
            if (this.f9595j != this.f9594i) {
                z = true;
            }
            if (z) {
                if (this.f9600o == 0) {
                    j2 = this.f9595j * (-1);
                }
                return j3 + this.f9594i + j2;
            }
            if (this.f9600o != 0) {
                j2 = this.f9594i;
            }
            return j3 + j2;
        }
        long j4 = this.f9600o;
        if (j4 == 0) {
            j4 = System.currentTimeMillis();
        }
        return j4 + this.f9593h;
    }

    /* renamed from: d */
    public boolean m34745d() {
        return !Constraints.f9463a.equals(this.f9596k);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WorkSpec)) {
            return false;
        }
        WorkSpec rVar = (WorkSpec) obj;
        if (this.f9593h != rVar.f9593h || this.f9594i != rVar.f9594i || this.f9595j != rVar.f9595j || this.f9597l != rVar.f9597l || this.f9599n != rVar.f9599n || this.f9600o != rVar.f9600o || this.f9601p != rVar.f9601p || this.f9602q != rVar.f9602q || this.f9603r != rVar.f9603r || !this.f9587b.equals(rVar.f9587b) || this.f9588c != rVar.f9588c || !this.f9589d.equals(rVar.f9589d)) {
            return false;
        }
        String str = this.f9590e;
        if (str == null ? rVar.f9590e == null : str.equals(rVar.f9590e)) {
            return this.f9591f.equals(rVar.f9591f) && this.f9592g.equals(rVar.f9592g) && this.f9596k.equals(rVar.f9596k) && this.f9598m == rVar.f9598m;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((this.f9587b.hashCode() * 31) + this.f9588c.hashCode()) * 31) + this.f9589d.hashCode()) * 31;
        String str = this.f9590e;
        int hashCode2 = str != null ? str.hashCode() : 0;
        long j = this.f9593h;
        long j2 = this.f9594i;
        long j3 = this.f9595j;
        long j4 = this.f9599n;
        long j5 = this.f9600o;
        long j6 = this.f9601p;
        long j7 = this.f9602q;
        return ((((((((((((((((((((((((((hashCode + hashCode2) * 31) + this.f9591f.hashCode()) * 31) + this.f9592g.hashCode()) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.f9596k.hashCode()) * 31) + this.f9597l) * 31) + this.f9598m.hashCode()) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31) + ((int) (j6 ^ (j6 >>> 32)))) * 31) + ((int) (j7 ^ (j7 >>> 32)))) * 31) + (this.f9603r ? 1 : 0);
    }

    @NonNull
    public String toString() {
        return "{WorkSpec: " + this.f9587b + C1705g.f11538d;
    }

    /* compiled from: WorkSpec.java */
    /* renamed from: androidx.work.impl.b.r$a */
    /* loaded from: classes.dex */
    public static class C1325a {
        @ColumnInfo(name = "id")

        /* renamed from: a */
        public String f9604a;
        @ColumnInfo(name = "state")

        /* renamed from: b */
        public WorkInfo.State f9605b;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1325a)) {
                return false;
            }
            C1325a aVar = (C1325a) obj;
            if (this.f9605b != aVar.f9605b) {
                return false;
            }
            return this.f9604a.equals(aVar.f9604a);
        }

        public int hashCode() {
            return (this.f9604a.hashCode() * 31) + this.f9605b.hashCode();
        }
    }

    /* compiled from: WorkSpec.java */
    /* renamed from: androidx.work.impl.b.r$b */
    /* loaded from: classes.dex */
    public static class C1326b {
        @ColumnInfo(name = "id")

        /* renamed from: a */
        public String f9606a;
        @ColumnInfo(name = "state")

        /* renamed from: b */
        public WorkInfo.State f9607b;
        @ColumnInfo(name = "output")

        /* renamed from: c */
        public Data f9608c;
        @ColumnInfo(name = "run_attempt_count")

        /* renamed from: d */
        public int f9609d;
        @Relation(entity = WorkTag.class, entityColumn = "work_spec_id", parentColumn = "id", projection = {Progress.TAG})

        /* renamed from: e */
        public List<String> f9610e;
        @Relation(entity = WorkProgress.class, entityColumn = "work_spec_id", parentColumn = "id", projection = {NotificationCompat.f4168al})

        /* renamed from: f */
        public List<Data> f9611f;

        @NonNull
        /* renamed from: a */
        public WorkInfo m34743a() {
            Data dVar;
            List<Data> list = this.f9611f;
            if (list == null || list.isEmpty()) {
                dVar = Data.f9483a;
            } else {
                dVar = this.f9611f.get(0);
            }
            return new WorkInfo(UUID.fromString(this.f9606a), this.f9607b, this.f9608c, this.f9610e, dVar, this.f9609d);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1326b)) {
                return false;
            }
            C1326b bVar = (C1326b) obj;
            if (this.f9609d != bVar.f9609d) {
                return false;
            }
            String str = this.f9606a;
            if (str == null ? bVar.f9606a != null : !str.equals(bVar.f9606a)) {
                return false;
            }
            if (this.f9607b != bVar.f9607b) {
                return false;
            }
            Data dVar = this.f9608c;
            if (dVar == null ? bVar.f9608c != null : !dVar.equals(bVar.f9608c)) {
                return false;
            }
            List<String> list = this.f9610e;
            if (list == null ? bVar.f9610e != null : !list.equals(bVar.f9610e)) {
                return false;
            }
            List<Data> list2 = this.f9611f;
            return list2 != null ? list2.equals(bVar.f9611f) : bVar.f9611f == null;
        }

        public int hashCode() {
            String str = this.f9606a;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            WorkInfo.State state = this.f9607b;
            int hashCode2 = (hashCode + (state != null ? state.hashCode() : 0)) * 31;
            Data dVar = this.f9608c;
            int hashCode3 = (((hashCode2 + (dVar != null ? dVar.hashCode() : 0)) * 31) + this.f9609d) * 31;
            List<String> list = this.f9610e;
            int hashCode4 = (hashCode3 + (list != null ? list.hashCode() : 0)) * 31;
            List<Data> list2 = this.f9611f;
            if (list2 != null) {
                i = list2.hashCode();
            }
            return hashCode4 + i;
        }
    }
}
