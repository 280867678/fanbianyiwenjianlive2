package androidx.work.impl.p064b;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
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
import com.alipay.sdk.util.C1493g;
import com.lzy.okgo.model.Progress;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity(indices = {@Index({"schedule_requested_at"})})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.b.j */
/* loaded from: classes.dex */
public class WorkSpec {

    /* renamed from: a */
    public static final long f8169a = -1;
    @NonNull
    @PrimaryKey
    @ColumnInfo(name = "id")

    /* renamed from: b */
    public String f8172b;
    @NonNull
    @ColumnInfo(name = "state")

    /* renamed from: c */
    public WorkInfo.State f8173c;
    @NonNull
    @ColumnInfo(name = "worker_class_name")

    /* renamed from: d */
    public String f8174d;
    @ColumnInfo(name = "input_merger_class_name")

    /* renamed from: e */
    public String f8175e;
    @NonNull
    @ColumnInfo(name = "input")

    /* renamed from: f */
    public Data f8176f;
    @NonNull
    @ColumnInfo(name = "output")

    /* renamed from: g */
    public Data f8177g;
    @ColumnInfo(name = "initial_delay")

    /* renamed from: h */
    public long f8178h;
    @ColumnInfo(name = "interval_duration")

    /* renamed from: i */
    public long f8179i;
    @ColumnInfo(name = "flex_duration")

    /* renamed from: j */
    public long f8180j;
    @NonNull
    @Embedded

    /* renamed from: k */
    public Constraints f8181k;
    @ColumnInfo(name = "run_attempt_count")

    /* renamed from: l */
    public int f8182l;
    @NonNull
    @ColumnInfo(name = "backoff_policy")

    /* renamed from: m */
    public BackoffPolicy f8183m;
    @ColumnInfo(name = "backoff_delay_duration")

    /* renamed from: n */
    public long f8184n;
    @ColumnInfo(name = "period_start_time")

    /* renamed from: o */
    public long f8185o;
    @ColumnInfo(name = "minimum_retention_duration")

    /* renamed from: p */
    public long f8186p;
    @ColumnInfo(name = "schedule_requested_at")

    /* renamed from: q */
    public long f8187q;

    /* renamed from: s */
    private static final String f8171s = Logger.m30898a("WorkSpec");

    /* renamed from: r */
    public static final Function<List<C1140b>, List<WorkInfo>> f8170r = new Function<List<C1140b>, List<WorkInfo>>() { // from class: androidx.work.impl.b.j.1
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public List<WorkInfo> mo30645a(List<C1140b> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            for (C1140b bVar : list) {
                arrayList.add(bVar.m30794a());
            }
            return arrayList;
        }
    };

    public WorkSpec(@NonNull String str, @NonNull String str2) {
        this.f8173c = WorkInfo.State.ENQUEUED;
        this.f8176f = Data.f8085a;
        this.f8177g = Data.f8085a;
        this.f8181k = Constraints.f8065a;
        this.f8183m = BackoffPolicy.EXPONENTIAL;
        this.f8184n = 30000L;
        this.f8187q = -1L;
        this.f8172b = str;
        this.f8174d = str2;
    }

    public WorkSpec(@NonNull WorkSpec jVar) {
        this.f8173c = WorkInfo.State.ENQUEUED;
        this.f8176f = Data.f8085a;
        this.f8177g = Data.f8085a;
        this.f8181k = Constraints.f8065a;
        this.f8183m = BackoffPolicy.EXPONENTIAL;
        this.f8184n = 30000L;
        this.f8187q = -1L;
        this.f8172b = jVar.f8172b;
        this.f8174d = jVar.f8174d;
        this.f8173c = jVar.f8173c;
        this.f8175e = jVar.f8175e;
        this.f8176f = new Data(jVar.f8176f);
        this.f8177g = new Data(jVar.f8177g);
        this.f8178h = jVar.f8178h;
        this.f8179i = jVar.f8179i;
        this.f8180j = jVar.f8180j;
        this.f8181k = new Constraints(jVar.f8181k);
        this.f8182l = jVar.f8182l;
        this.f8183m = jVar.f8183m;
        this.f8184n = jVar.f8184n;
        this.f8185o = jVar.f8185o;
        this.f8186p = jVar.f8186p;
        this.f8187q = jVar.f8187q;
    }

    /* renamed from: a */
    public void m30801a(long j) {
        if (j > WorkRequest.f8540d) {
            Logger.m30900a().mo30894d(f8171s, "Backoff delay duration exceeds maximum value", new Throwable[0]);
            j = 18000000;
        }
        if (j < WorkRequest.f8541e) {
            Logger.m30900a().mo30894d(f8171s, "Backoff delay duration less than minimum value", new Throwable[0]);
            j = 10000;
        }
        this.f8184n = j;
    }

    /* renamed from: a */
    public boolean m30802a() {
        return this.f8179i != 0;
    }

    /* renamed from: b */
    public boolean m30799b() {
        return this.f8173c == WorkInfo.State.ENQUEUED && this.f8182l > 0;
    }

    /* renamed from: b */
    public void m30798b(long j) {
        if (j < PeriodicWorkRequest.f8099a) {
            Logger.m30900a().mo30894d(f8171s, String.format("Interval duration lesser than minimum allowed value; Changed to %s", Long.valueOf((long) PeriodicWorkRequest.f8099a)), new Throwable[0]);
            j = 900000;
        }
        m30800a(j, j);
    }

    /* renamed from: a */
    public void m30800a(long j, long j2) {
        if (j < PeriodicWorkRequest.f8099a) {
            Logger.m30900a().mo30894d(f8171s, String.format("Interval duration lesser than minimum allowed value; Changed to %s", Long.valueOf((long) PeriodicWorkRequest.f8099a)), new Throwable[0]);
            j = 900000;
        }
        if (j2 < PeriodicWorkRequest.f8100b) {
            Logger.m30900a().mo30894d(f8171s, String.format("Flex duration lesser than minimum allowed value; Changed to %s", Long.valueOf((long) PeriodicWorkRequest.f8100b)), new Throwable[0]);
            j2 = 300000;
        }
        if (j2 > j) {
            Logger.m30900a().mo30894d(f8171s, String.format("Flex duration greater than interval duration; Changed to %s", Long.valueOf(j)), new Throwable[0]);
            j2 = j;
        }
        this.f8179i = j;
        this.f8180j = j2;
    }

    /* renamed from: c */
    public long m30797c() {
        long j;
        boolean z = false;
        if (m30799b()) {
            if (this.f8183m == BackoffPolicy.LINEAR) {
                z = true;
            }
            if (z) {
                j = this.f8184n * this.f8182l;
            } else {
                j = Math.scalb((float) this.f8184n, this.f8182l - 1);
            }
            return this.f8185o + Math.min((long) WorkRequest.f8540d, j);
        } else if (!m30802a()) {
            return this.f8185o + this.f8178h;
        } else {
            if (Build.VERSION.SDK_INT > 22) {
                return (this.f8185o + this.f8179i) - this.f8180j;
            }
            if (this.f8180j != this.f8179i) {
                z = true;
            }
            if (!z) {
                return this.f8185o + this.f8179i;
            }
            long j2 = this.f8185o == 0 ? (-1) * this.f8180j : 0L;
            long j3 = this.f8185o;
            if (j3 == 0) {
                j3 = System.currentTimeMillis();
            }
            return j3 + this.f8179i + j2;
        }
    }

    /* renamed from: d */
    public boolean m30796d() {
        return !Constraints.f8065a.equals(this.f8181k);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        WorkSpec jVar = (WorkSpec) obj;
        if (this.f8178h != jVar.f8178h || this.f8179i != jVar.f8179i || this.f8180j != jVar.f8180j || this.f8182l != jVar.f8182l || this.f8184n != jVar.f8184n || this.f8185o != jVar.f8185o || this.f8186p != jVar.f8186p || this.f8187q != jVar.f8187q || !this.f8172b.equals(jVar.f8172b) || this.f8173c != jVar.f8173c || !this.f8174d.equals(jVar.f8174d)) {
            return false;
        }
        String str = this.f8175e;
        if (str == null ? jVar.f8175e == null : str.equals(jVar.f8175e)) {
            return this.f8176f.equals(jVar.f8176f) && this.f8177g.equals(jVar.f8177g) && this.f8181k.equals(jVar.f8181k) && this.f8183m == jVar.f8183m;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((this.f8172b.hashCode() * 31) + this.f8173c.hashCode()) * 31) + this.f8174d.hashCode()) * 31;
        String str = this.f8175e;
        int hashCode2 = str != null ? str.hashCode() : 0;
        long j = this.f8178h;
        long j2 = this.f8179i;
        long j3 = this.f8180j;
        long j4 = this.f8184n;
        long j5 = this.f8185o;
        long j6 = this.f8186p;
        long j7 = this.f8187q;
        return ((((((((((((((((((((((((hashCode + hashCode2) * 31) + this.f8176f.hashCode()) * 31) + this.f8177g.hashCode()) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.f8181k.hashCode()) * 31) + this.f8182l) * 31) + this.f8183m.hashCode()) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31) + ((int) (j6 ^ (j6 >>> 32)))) * 31) + ((int) (j7 ^ (j7 >>> 32)));
    }

    public String toString() {
        return "{WorkSpec: " + this.f8172b + C1493g.f10008d;
    }

    /* compiled from: WorkSpec.java */
    /* renamed from: androidx.work.impl.b.j$a */
    /* loaded from: classes.dex */
    public static class C1139a {
        @ColumnInfo(name = "id")

        /* renamed from: a */
        public String f8188a;
        @ColumnInfo(name = "state")

        /* renamed from: b */
        public WorkInfo.State f8189b;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C1139a aVar = (C1139a) obj;
            if (this.f8189b != aVar.f8189b) {
                return false;
            }
            return this.f8188a.equals(aVar.f8188a);
        }

        public int hashCode() {
            return (this.f8188a.hashCode() * 31) + this.f8189b.hashCode();
        }
    }

    /* compiled from: WorkSpec.java */
    /* renamed from: androidx.work.impl.b.j$b */
    /* loaded from: classes.dex */
    public static class C1140b {
        @ColumnInfo(name = "id")

        /* renamed from: a */
        public String f8190a;
        @ColumnInfo(name = "state")

        /* renamed from: b */
        public WorkInfo.State f8191b;
        @ColumnInfo(name = "output")

        /* renamed from: c */
        public Data f8192c;
        @Relation(entity = WorkTag.class, entityColumn = "work_spec_id", parentColumn = "id", projection = {Progress.TAG})

        /* renamed from: d */
        public List<String> f8193d;

        /* renamed from: a */
        public WorkInfo m30794a() {
            return new WorkInfo(UUID.fromString(this.f8190a), this.f8191b, this.f8192c, this.f8193d);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C1140b bVar = (C1140b) obj;
            String str = this.f8190a;
            if (str == null ? bVar.f8190a != null : !str.equals(bVar.f8190a)) {
                return false;
            }
            if (this.f8191b != bVar.f8191b) {
                return false;
            }
            Data dVar = this.f8192c;
            if (dVar == null ? bVar.f8192c != null : !dVar.equals(bVar.f8192c)) {
                return false;
            }
            List<String> list = this.f8193d;
            return list != null ? list.equals(bVar.f8193d) : bVar.f8193d == null;
        }

        public int hashCode() {
            String str = this.f8190a;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            WorkInfo.State state = this.f8191b;
            int hashCode2 = (hashCode + (state != null ? state.hashCode() : 0)) * 31;
            Data dVar = this.f8192c;
            int hashCode3 = (hashCode2 + (dVar != null ? dVar.hashCode() : 0)) * 31;
            List<String> list = this.f8193d;
            if (list != null) {
                i = list.hashCode();
            }
            return hashCode3 + i;
        }
    }
}
