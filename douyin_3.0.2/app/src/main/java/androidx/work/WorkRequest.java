package androidx.work;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.work.WorkInfo;
import androidx.work.impl.p064b.WorkSpec;
import java.time.Duration;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* renamed from: androidx.work.l */
/* loaded from: classes.dex */
public abstract class WorkRequest {

    /* renamed from: c */
    public static final long f8539c = 30000;

    /* renamed from: d */
    public static final long f8540d = 18000000;

    /* renamed from: e */
    public static final long f8541e = 10000;
    @NonNull

    /* renamed from: a */
    private UUID f8542a;
    @NonNull

    /* renamed from: b */
    private WorkSpec f8543b;
    @NonNull

    /* renamed from: f */
    private Set<String> f8544f;

    /* JADX INFO: Access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public WorkRequest(@NonNull UUID uuid, @NonNull WorkSpec jVar, @NonNull Set<String> set) {
        this.f8542a = uuid;
        this.f8543b = jVar;
        this.f8544f = set;
    }

    @NonNull
    /* renamed from: a */
    public UUID m30494a() {
        return this.f8542a;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: b */
    public String m30493b() {
        return this.f8542a.toString();
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: c */
    public WorkSpec m30492c() {
        return this.f8543b;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: d */
    public Set<String> m30491d() {
        return this.f8544f;
    }

    /* compiled from: WorkRequest.java */
    /* renamed from: androidx.work.l$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1215a<B extends AbstractC1215a, W extends WorkRequest> {

        /* renamed from: c */
        WorkSpec f8547c;

        /* renamed from: a */
        boolean f8545a = false;

        /* renamed from: d */
        Set<String> f8548d = new HashSet();

        /* renamed from: b */
        UUID f8546b = UUID.randomUUID();

        @NonNull
        /* renamed from: c */
        abstract B mo30481c();

        @NonNull
        /* renamed from: d */
        abstract W mo30479d();

        /* JADX INFO: Access modifiers changed from: package-private */
        public AbstractC1215a(@NonNull Class<? extends ListenableWorker> cls) {
            this.f8547c = new WorkSpec(this.f8546b.toString(), cls.getName());
            m30484a(cls.getName());
        }

        @NonNull
        /* renamed from: a */
        public final B m30489a(@NonNull BackoffPolicy backoffPolicy, long j, @NonNull TimeUnit timeUnit) {
            this.f8545a = true;
            WorkSpec jVar = this.f8547c;
            jVar.f8183m = backoffPolicy;
            jVar.m30801a(timeUnit.toMillis(j));
            return mo30481c();
        }

        @NonNull
        @RequiresApi(26)
        /* renamed from: a */
        public final B m30488a(@NonNull BackoffPolicy backoffPolicy, @NonNull Duration duration) {
            this.f8545a = true;
            WorkSpec jVar = this.f8547c;
            jVar.f8183m = backoffPolicy;
            jVar.m30801a(duration.toMillis());
            return mo30481c();
        }

        @NonNull
        /* renamed from: a */
        public final B m30486a(@NonNull Constraints bVar) {
            this.f8547c.f8181k = bVar;
            return mo30481c();
        }

        @NonNull
        /* renamed from: a */
        public final B m30485a(@NonNull Data dVar) {
            this.f8547c.f8176f = dVar;
            return mo30481c();
        }

        @NonNull
        /* renamed from: a */
        public final B m30484a(@NonNull String str) {
            this.f8548d.add(str);
            return mo30481c();
        }

        @NonNull
        /* renamed from: b */
        public final B m30483b(long j, @NonNull TimeUnit timeUnit) {
            this.f8547c.f8186p = timeUnit.toMillis(j);
            return mo30481c();
        }

        @NonNull
        @RequiresApi(26)
        /* renamed from: b */
        public final B m30482b(@NonNull Duration duration) {
            this.f8547c.f8186p = duration.toMillis();
            return mo30481c();
        }

        @NonNull
        /* renamed from: e */
        public final W m30477e() {
            W d = mo30479d();
            this.f8546b = UUID.randomUUID();
            this.f8547c = new WorkSpec(this.f8547c);
            this.f8547c.f8172b = this.f8546b.toString();
            return d;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        @VisibleForTesting
        /* renamed from: a */
        public final B m30487a(@NonNull WorkInfo.State state) {
            this.f8547c.f8173c = state;
            return mo30481c();
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        @VisibleForTesting
        /* renamed from: a */
        public final B m30490a(int i) {
            this.f8547c.f8182l = i;
            return mo30481c();
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        @VisibleForTesting
        /* renamed from: c */
        public final B m30480c(long j, @NonNull TimeUnit timeUnit) {
            this.f8547c.f8185o = timeUnit.toMillis(j);
            return mo30481c();
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        @VisibleForTesting
        /* renamed from: d */
        public final B m30478d(long j, @NonNull TimeUnit timeUnit) {
            this.f8547c.f8187q = timeUnit.toMillis(j);
            return mo30481c();
        }
    }
}
