package androidx.work;

import android.annotation.SuppressLint;
import android.os.Build;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.impl.DefaultRunnableScheduler;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* renamed from: androidx.work.a */
/* loaded from: classes.dex */
public final class Configuration {
    @SuppressLint({"MinMaxConstant"})

    /* renamed from: a */
    public static final int f9443a = 20;
    @NonNull

    /* renamed from: b */
    final Executor f9444b;
    @NonNull

    /* renamed from: c */
    final Executor f9445c;
    @NonNull

    /* renamed from: d */
    final WorkerFactory f9446d;
    @NonNull

    /* renamed from: e */
    final InputMergerFactory f9447e;
    @NonNull

    /* renamed from: f */
    final RunnableScheduler f9448f;

    /* renamed from: g */
    final int f9449g;

    /* renamed from: h */
    final int f9450h;

    /* renamed from: i */
    final int f9451i;

    /* renamed from: j */
    final int f9452j;

    /* renamed from: k */
    private final boolean f9453k;

    /* compiled from: Configuration.java */
    /* renamed from: androidx.work.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC1297b {
        @NonNull
        /* renamed from: a */
        Configuration m34945a();
    }

    Configuration(@NonNull C1296a aVar) {
        if (aVar.f9454a == null) {
            this.f9444b = m34955k();
        } else {
            this.f9444b = aVar.f9454a;
        }
        if (aVar.f9457d == null) {
            this.f9453k = true;
            this.f9445c = m34955k();
        } else {
            this.f9453k = false;
            this.f9445c = aVar.f9457d;
        }
        if (aVar.f9455b == null) {
            this.f9446d = WorkerFactory.m34333b();
        } else {
            this.f9446d = aVar.f9455b;
        }
        if (aVar.f9456c == null) {
            this.f9447e = InputMergerFactory.m34860a();
        } else {
            this.f9447e = aVar.f9456c;
        }
        if (aVar.f9458e == null) {
            this.f9448f = new DefaultRunnableScheduler();
        } else {
            this.f9448f = aVar.f9458e;
        }
        this.f9449g = aVar.f9459f;
        this.f9450h = aVar.f9460g;
        this.f9451i = aVar.f9461h;
        this.f9452j = aVar.f9462i;
    }

    @NonNull
    /* renamed from: a */
    public Executor m34965a() {
        return this.f9444b;
    }

    @NonNull
    /* renamed from: b */
    public Executor m34964b() {
        return this.f9445c;
    }

    @NonNull
    /* renamed from: c */
    public WorkerFactory m34963c() {
        return this.f9446d;
    }

    @NonNull
    /* renamed from: d */
    public InputMergerFactory m34962d() {
        return this.f9447e;
    }

    @NonNull
    /* renamed from: e */
    public RunnableScheduler m34961e() {
        return this.f9448f;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: f */
    public int m34960f() {
        return this.f9449g;
    }

    /* renamed from: g */
    public int m34959g() {
        return this.f9450h;
    }

    /* renamed from: h */
    public int m34958h() {
        return this.f9451i;
    }

    @IntRange(from = 20, m43838to = 50)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: i */
    public int m34957i() {
        if (Build.VERSION.SDK_INT == 23) {
            return this.f9452j / 2;
        }
        return this.f9452j;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: j */
    public boolean m34956j() {
        return this.f9453k;
    }

    @NonNull
    /* renamed from: k */
    private Executor m34955k() {
        return Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)));
    }

    /* compiled from: Configuration.java */
    /* renamed from: androidx.work.a$a */
    /* loaded from: classes.dex */
    public static final class C1296a {

        /* renamed from: a */
        Executor f9454a;

        /* renamed from: b */
        WorkerFactory f9455b;

        /* renamed from: c */
        InputMergerFactory f9456c;

        /* renamed from: d */
        Executor f9457d;

        /* renamed from: e */
        RunnableScheduler f9458e;

        /* renamed from: f */
        int f9459f;

        /* renamed from: g */
        int f9460g;

        /* renamed from: h */
        int f9461h;

        /* renamed from: i */
        int f9462i;

        public C1296a() {
            this.f9459f = 4;
            this.f9460g = 0;
            this.f9461h = Integer.MAX_VALUE;
            this.f9462i = 20;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public C1296a(@NonNull Configuration aVar) {
            this.f9454a = aVar.f9444b;
            this.f9455b = aVar.f9446d;
            this.f9456c = aVar.f9447e;
            this.f9457d = aVar.f9445c;
            this.f9459f = aVar.f9449g;
            this.f9460g = aVar.f9450h;
            this.f9461h = aVar.f9451i;
            this.f9462i = aVar.f9452j;
            this.f9458e = aVar.f9448f;
        }

        @NonNull
        /* renamed from: a */
        public C1296a m34949a(@NonNull WorkerFactory uVar) {
            this.f9455b = uVar;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1296a m34951a(@NonNull InputMergerFactory iVar) {
            this.f9456c = iVar;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1296a m34948a(@NonNull Executor executor) {
            this.f9454a = executor;
            return this;
        }

        @NonNull
        /* renamed from: b */
        public C1296a m34946b(@NonNull Executor executor) {
            this.f9457d = executor;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1296a m34952a(int i, int i2) {
            if (i2 - i >= 1000) {
                this.f9460g = i;
                this.f9461h = i2;
                return this;
            }
            throw new IllegalArgumentException("WorkManager needs a range of at least 1000 job ids.");
        }

        @NonNull
        /* renamed from: a */
        public C1296a m34953a(int i) {
            if (i >= 20) {
                this.f9462i = Math.min(i, 50);
                return this;
            }
            throw new IllegalArgumentException("WorkManager needs to be able to schedule at least 20 jobs in JobScheduler.");
        }

        @NonNull
        /* renamed from: b */
        public C1296a m34947b(int i) {
            this.f9459f = i;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1296a m34950a(@NonNull RunnableScheduler oVar) {
            this.f9458e = oVar;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public Configuration m34954a() {
            return new Configuration(this);
        }
    }
}
