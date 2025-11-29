package androidx.work;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.work.WorkInfo;
import androidx.work.impl.p066b.WorkSpec;
import java.time.Duration;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* renamed from: androidx.work.t */
/* loaded from: classes.dex */
public abstract class WorkRequest {

    /* renamed from: c */
    public static final long f10062c = 30000;
    @SuppressLint({"MinMaxConstant"})

    /* renamed from: d */
    public static final long f10063d = 18000000;
    @SuppressLint({"MinMaxConstant"})

    /* renamed from: e */
    public static final long f10064e = 10000;
    @NonNull

    /* renamed from: a */
    private UUID f10065a;
    @NonNull

    /* renamed from: b */
    private WorkSpec f10066b;
    @NonNull

    /* renamed from: f */
    private Set<String> f10067f;

    /* JADX INFO: Access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public WorkRequest(@NonNull UUID uuid, @NonNull WorkSpec rVar, @NonNull Set<String> set) {
        this.f10065a = uuid;
        this.f10066b = rVar;
        this.f10067f = set;
    }

    @NonNull
    /* renamed from: a */
    public UUID m34353a() {
        return this.f10065a;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: b */
    public String m34352b() {
        return this.f10065a.toString();
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: c */
    public WorkSpec m34351c() {
        return this.f10066b;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: d */
    public Set<String> m34350d() {
        return this.f10067f;
    }

    /* compiled from: WorkRequest.java */
    /* renamed from: androidx.work.t$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1420a<B extends AbstractC1420a<?, ?>, W extends WorkRequest> {

        /* renamed from: c */
        WorkSpec f10070c;

        /* renamed from: e */
        Class<? extends ListenableWorker> f10072e;

        /* renamed from: a */
        boolean f10068a = false;

        /* renamed from: d */
        Set<String> f10071d = new HashSet();

        /* renamed from: b */
        UUID f10069b = UUID.randomUUID();

        @NonNull
        /* renamed from: c */
        abstract B mo34338c();

        @NonNull
        /* renamed from: d */
        abstract W mo34336d();

        /* JADX INFO: Access modifiers changed from: package-private */
        public AbstractC1420a(@NonNull Class<? extends ListenableWorker> cls) {
            this.f10072e = cls;
            this.f10070c = new WorkSpec(this.f10069b.toString(), cls.getName());
            m34342a(cls.getName());
        }

        @NonNull
        /* renamed from: a */
        public final B m34347a(@NonNull BackoffPolicy backoffPolicy, long j, @NonNull TimeUnit timeUnit) {
            this.f10068a = true;
            WorkSpec rVar = this.f10070c;
            rVar.f9598m = backoffPolicy;
            rVar.m34750a(timeUnit.toMillis(j));
            return mo34338c();
        }

        @NonNull
        @RequiresApi(26)
        /* renamed from: a */
        public final B m34346a(@NonNull BackoffPolicy backoffPolicy, @NonNull Duration duration) {
            this.f10068a = true;
            WorkSpec rVar = this.f10070c;
            rVar.f9598m = backoffPolicy;
            rVar.m34750a(duration.toMillis());
            return mo34338c();
        }

        @NonNull
        /* renamed from: a */
        public final B m34344a(@NonNull Constraints bVar) {
            this.f10070c.f9596k = bVar;
            return mo34338c();
        }

        @NonNull
        /* renamed from: a */
        public final B m34343a(@NonNull Data dVar) {
            this.f10070c.f9591f = dVar;
            return mo34338c();
        }

        @NonNull
        /* renamed from: a */
        public final B m34342a(@NonNull String str) {
            this.f10071d.add(str);
            return mo34338c();
        }

        @NonNull
        /* renamed from: a */
        public final B m34348a(long j, @NonNull TimeUnit timeUnit) {
            this.f10070c.f9601p = timeUnit.toMillis(j);
            return mo34338c();
        }

        @NonNull
        @RequiresApi(26)
        /* renamed from: a */
        public final B m34341a(@NonNull Duration duration) {
            this.f10070c.f9601p = duration.toMillis();
            return mo34338c();
        }

        @NonNull
        /* renamed from: b */
        public B m34340b(long j, @NonNull TimeUnit timeUnit) {
            this.f10070c.f9593h = timeUnit.toMillis(j);
            if (Long.MAX_VALUE - System.currentTimeMillis() > this.f10070c.f9593h) {
                return mo34338c();
            }
            throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
        }

        @NonNull
        @RequiresApi(26)
        /* renamed from: b */
        public B m34339b(@NonNull Duration duration) {
            this.f10070c.f9593h = duration.toMillis();
            if (Long.MAX_VALUE - System.currentTimeMillis() > this.f10070c.f9593h) {
                return mo34338c();
            }
            throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
        }

        @NonNull
        /* renamed from: e */
        public final W m34334e() {
            W d = mo34336d();
            this.f10069b = UUID.randomUUID();
            this.f10070c = new WorkSpec(this.f10070c);
            this.f10070c.f9587b = this.f10069b.toString();
            return d;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        @VisibleForTesting
        /* renamed from: a */
        public final B m34345a(@NonNull WorkInfo.State state) {
            this.f10070c.f9588c = state;
            return mo34338c();
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        @VisibleForTesting
        /* renamed from: a */
        public final B m34349a(int i) {
            this.f10070c.f9597l = i;
            return mo34338c();
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        @VisibleForTesting
        /* renamed from: c */
        public final B m34337c(long j, @NonNull TimeUnit timeUnit) {
            this.f10070c.f9600o = timeUnit.toMillis(j);
            return mo34338c();
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        @VisibleForTesting
        /* renamed from: d */
        public final B m34335d(long j, @NonNull TimeUnit timeUnit) {
            this.f10070c.f9602q = timeUnit.toMillis(j);
            return mo34338c();
        }
    }
}
