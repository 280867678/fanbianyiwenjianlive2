package androidx.work;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.work.WorkInfo;
import androidx.work.impl.n.r;
import java.time.Duration;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* compiled from: WorkRequest.java */
/* loaded from: classes.dex */
public abstract class s {

    /* renamed from: d  reason: collision with root package name */
    public static final long f2415d = 30000;
    @SuppressLint({"MinMaxConstant"})
    public static final long e = 18000000;
    @SuppressLint({"MinMaxConstant"})
    public static final long f = 10000;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private UUID f2416a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private r f2417b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private Set<String> f2418c;

    /* JADX INFO: Access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public s(@NonNull UUID uuid, @NonNull r rVar, @NonNull Set<String> set) {
        this.f2416a = uuid;
        this.f2417b = rVar;
        this.f2418c = set;
    }

    @NonNull
    public UUID a() {
        return this.f2416a;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public String b() {
        return this.f2416a.toString();
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Set<String> c() {
        return this.f2418c;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public r d() {
        return this.f2417b;
    }

    /* compiled from: WorkRequest.java */
    /* loaded from: classes.dex */
    public static abstract class a<B extends a<?, ?>, W extends s> {

        /* renamed from: c  reason: collision with root package name */
        r f2421c;
        Class<? extends ListenableWorker> e;

        /* renamed from: a  reason: collision with root package name */
        boolean f2419a = false;

        /* renamed from: d  reason: collision with root package name */
        Set<String> f2422d = new HashSet();

        /* renamed from: b  reason: collision with root package name */
        UUID f2420b = UUID.randomUUID();

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(@NonNull Class<? extends ListenableWorker> cls) {
            this.e = cls;
            this.f2421c = new r(this.f2420b.toString(), cls.getName());
            a(cls.getName());
        }

        @NonNull
        public final B a(@NonNull BackoffPolicy backoffPolicy, long j, @NonNull TimeUnit timeUnit) {
            this.f2419a = true;
            r rVar = this.f2421c;
            rVar.l = backoffPolicy;
            rVar.a(timeUnit.toMillis(j));
            return c();
        }

        @NonNull
        public B b(long j, @NonNull TimeUnit timeUnit) {
            this.f2421c.g = timeUnit.toMillis(j);
            if (Long.MAX_VALUE - System.currentTimeMillis() > this.f2421c.g) {
                return c();
            }
            throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
        }

        @NonNull
        abstract W b();

        @NonNull
        abstract B c();

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        @VisibleForTesting
        public final B c(long j, @NonNull TimeUnit timeUnit) {
            this.f2421c.n = timeUnit.toMillis(j);
            return c();
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        @VisibleForTesting
        public final B d(long j, @NonNull TimeUnit timeUnit) {
            this.f2421c.p = timeUnit.toMillis(j);
            return c();
        }

        @NonNull
        @RequiresApi(26)
        public final B a(@NonNull BackoffPolicy backoffPolicy, @NonNull Duration duration) {
            this.f2419a = true;
            r rVar = this.f2421c;
            rVar.l = backoffPolicy;
            rVar.a(duration.toMillis());
            return c();
        }

        @NonNull
        @RequiresApi(26)
        public B b(@NonNull Duration duration) {
            this.f2421c.g = duration.toMillis();
            if (Long.MAX_VALUE - System.currentTimeMillis() > this.f2421c.g) {
                return c();
            }
            throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
        }

        @NonNull
        public final B a(@NonNull b bVar) {
            this.f2421c.j = bVar;
            return c();
        }

        @NonNull
        public final B a(@NonNull d dVar) {
            this.f2421c.e = dVar;
            return c();
        }

        @NonNull
        public final B a(@NonNull String str) {
            this.f2422d.add(str);
            return c();
        }

        @NonNull
        public final B a(long j, @NonNull TimeUnit timeUnit) {
            this.f2421c.o = timeUnit.toMillis(j);
            return c();
        }

        @NonNull
        @RequiresApi(26)
        public final B a(@NonNull Duration duration) {
            this.f2421c.o = duration.toMillis();
            return c();
        }

        @NonNull
        public final W a() {
            W b2 = b();
            this.f2420b = UUID.randomUUID();
            this.f2421c = new r(this.f2421c);
            this.f2421c.f2308a = this.f2420b.toString();
            return b2;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        @VisibleForTesting
        public final B a(@NonNull WorkInfo.State state) {
            this.f2421c.f2309b = state;
            return c();
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        @VisibleForTesting
        public final B a(int i) {
            this.f2421c.k = i;
            return c();
        }
    }
}
