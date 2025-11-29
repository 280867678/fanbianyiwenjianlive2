package androidx.work;

import android.os.Build;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* renamed from: androidx.work.a */
/* loaded from: classes.dex */
public final class Configuration {

    /* renamed from: a */
    public static final int f8052a = 20;
    @NonNull

    /* renamed from: b */
    private final Executor f8053b;
    @NonNull

    /* renamed from: c */
    private final WorkerFactory f8054c;

    /* renamed from: d */
    private final int f8055d;

    /* renamed from: e */
    private final int f8056e;

    /* renamed from: f */
    private final int f8057f;

    /* renamed from: g */
    private final int f8058g;

    Configuration(@NonNull C1113a aVar) {
        if (aVar.f8059a == null) {
            this.f8053b = m30979g();
        } else {
            this.f8053b = aVar.f8059a;
        }
        if (aVar.f8060b == null) {
            this.f8054c = WorkerFactory.m30476a();
        } else {
            this.f8054c = aVar.f8060b;
        }
        this.f8055d = aVar.f8061c;
        this.f8056e = aVar.f8062d;
        this.f8057f = aVar.f8063e;
        this.f8058g = aVar.f8064f;
    }

    @NonNull
    /* renamed from: a */
    public Executor m30985a() {
        return this.f8053b;
    }

    @NonNull
    /* renamed from: b */
    public WorkerFactory m30984b() {
        return this.f8054c;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: c */
    public int m30983c() {
        return this.f8055d;
    }

    /* renamed from: d */
    public int m30982d() {
        return this.f8056e;
    }

    /* renamed from: e */
    public int m30981e() {
        return this.f8057f;
    }

    @IntRange(from = 20, m38905to = 50)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: f */
    public int m30980f() {
        if (Build.VERSION.SDK_INT == 23) {
            return this.f8058g / 2;
        }
        return this.f8058g;
    }

    @NonNull
    /* renamed from: g */
    private Executor m30979g() {
        return Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)));
    }

    /* compiled from: Configuration.java */
    /* renamed from: androidx.work.a$a */
    /* loaded from: classes.dex */
    public static final class C1113a {

        /* renamed from: a */
        Executor f8059a;

        /* renamed from: b */
        WorkerFactory f8060b;

        /* renamed from: c */
        int f8061c = 4;

        /* renamed from: d */
        int f8062d = 0;

        /* renamed from: e */
        int f8063e = Integer.MAX_VALUE;

        /* renamed from: f */
        int f8064f = 20;

        @NonNull
        /* renamed from: a */
        public C1113a m30975a(@NonNull WorkerFactory mVar) {
            this.f8060b = mVar;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1113a m30974a(@NonNull Executor executor) {
            this.f8059a = executor;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1113a m30976a(int i, int i2) {
            if (i2 - i >= 1000) {
                this.f8062d = i;
                this.f8063e = i2;
                return this;
            }
            throw new IllegalArgumentException("WorkManager needs a range of at least 1000 job ids.");
        }

        @NonNull
        /* renamed from: a */
        public C1113a m30977a(int i) {
            if (i >= 20) {
                this.f8064f = Math.min(i, 50);
                return this;
            }
            throw new IllegalArgumentException("WorkManager needs to be able to schedule at least 20 jobs in JobScheduler.");
        }

        @NonNull
        /* renamed from: b */
        public C1113a m30973b(int i) {
            this.f8061c = i;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public Configuration m30978a() {
            return new Configuration(this);
        }
    }
}
