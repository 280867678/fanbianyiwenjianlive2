package androidx.work;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Network;
import android.net.Uri;
import androidx.annotation.IntRange;
import androidx.annotation.Keep;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.work.impl.utils.p069b.AbstractC1391a;
import com.google.p177a.p178a.p179a.ListenableFuture;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public abstract class ListenableWorker {
    @NonNull

    /* renamed from: a */
    private Context f9413a;
    @NonNull

    /* renamed from: b */
    private WorkerParameters f9414b;

    /* renamed from: c */
    private volatile boolean f9415c;

    /* renamed from: d */
    private boolean f9416d;

    /* renamed from: e */
    private boolean f9417e;

    @NonNull
    @MainThread
    /* renamed from: i */
    public abstract ListenableFuture<AbstractC1286a> mo34430i();

    /* renamed from: l */
    public void mo34429l() {
    }

    @Keep
    @SuppressLint({"BanKeepAnnotation"})
    public ListenableWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        } else if (workerParameters != null) {
            this.f9413a = context;
            this.f9414b = workerParameters;
        } else {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
    }

    @NonNull
    /* renamed from: a */
    public final Context m35006a() {
        return this.f9413a;
    }

    @NonNull
    /* renamed from: b */
    public final UUID m35003b() {
        return this.f9414b.m34977a();
    }

    @NonNull
    /* renamed from: c */
    public final Data m35002c() {
        return this.f9414b.m34976b();
    }

    @NonNull
    /* renamed from: d */
    public final Set<String> m35001d() {
        return this.f9414b.m34975c();
    }

    @NonNull
    @RequiresApi(24)
    /* renamed from: e */
    public final List<Uri> m35000e() {
        return this.f9414b.m34974d();
    }

    @NonNull
    @RequiresApi(24)
    /* renamed from: f */
    public final List<String> m34999f() {
        return this.f9414b.m34973e();
    }

    @Nullable
    @RequiresApi(28)
    /* renamed from: g */
    public final Network m34998g() {
        return this.f9414b.m34972f();
    }

    @IntRange(from = 0)
    /* renamed from: h */
    public final int m34997h() {
        return this.f9414b.m34971g();
    }

    @NonNull
    /* renamed from: a */
    public final ListenableFuture<Void> m35005a(@NonNull Data dVar) {
        return this.f9414b.m34967k().mo34401a(m35006a(), m35003b(), dVar);
    }

    @NonNull
    /* renamed from: a */
    public final ListenableFuture<Void> m35004a(@NonNull ForegroundInfo fVar) {
        this.f9417e = true;
        return this.f9414b.m34966l().mo34440a(m35006a(), m35003b(), fVar);
    }

    /* renamed from: j */
    public final boolean m34996j() {
        return this.f9415c;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: k */
    public final void m34995k() {
        this.f9415c = true;
        mo34429l();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: m */
    public final boolean m34994m() {
        return this.f9416d;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: n */
    public final void m34993n() {
        this.f9416d = true;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: o */
    public boolean mo34428o() {
        return this.f9417e;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: p */
    public Executor m34992p() {
        return this.f9414b.m34970h();
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: q */
    public AbstractC1391a mo34427q() {
        return this.f9414b.m34969i();
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: r */
    public WorkerFactory m34991r() {
        return this.f9414b.m34968j();
    }

    /* renamed from: androidx.work.ListenableWorker$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1286a {
        @NonNull
        /* renamed from: a */
        public static AbstractC1286a m34990a() {
            return new C1289c();
        }

        @NonNull
        /* renamed from: a */
        public static AbstractC1286a m34989a(@NonNull Data dVar) {
            return new C1289c(dVar);
        }

        @NonNull
        /* renamed from: b */
        public static AbstractC1286a m34988b() {
            return new C1288b();
        }

        @NonNull
        /* renamed from: c */
        public static AbstractC1286a m34986c() {
            return new C1287a();
        }

        @NonNull
        /* renamed from: b */
        public static AbstractC1286a m34987b(@NonNull Data dVar) {
            return new C1287a(dVar);
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        AbstractC1286a() {
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: androidx.work.ListenableWorker$a$c */
        /* loaded from: classes.dex */
        public static final class C1289c extends AbstractC1286a {

            /* renamed from: a */
            private final Data f9419a;

            public C1289c() {
                this(Data.f9483a);
            }

            public C1289c(@NonNull Data dVar) {
                this.f9419a = dVar;
            }

            @NonNull
            @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
            /* renamed from: d */
            public Data m34984d() {
                return this.f9419a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || getClass() != obj.getClass()) {
                    return false;
                }
                return this.f9419a.equals(((C1289c) obj).f9419a);
            }

            public int hashCode() {
                return (C1289c.class.getName().hashCode() * 31) + this.f9419a.hashCode();
            }

            public String toString() {
                return "Success {mOutputData=" + this.f9419a + '}';
            }
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: androidx.work.ListenableWorker$a$a */
        /* loaded from: classes.dex */
        public static final class C1287a extends AbstractC1286a {

            /* renamed from: a */
            private final Data f9418a;

            public C1287a() {
                this(Data.f9483a);
            }

            public C1287a(@NonNull Data dVar) {
                this.f9418a = dVar;
            }

            @NonNull
            @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
            /* renamed from: d */
            public Data m34985d() {
                return this.f9418a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || getClass() != obj.getClass()) {
                    return false;
                }
                return this.f9418a.equals(((C1287a) obj).f9418a);
            }

            public int hashCode() {
                return (C1287a.class.getName().hashCode() * 31) + this.f9418a.hashCode();
            }

            public String toString() {
                return "Failure {mOutputData=" + this.f9418a + '}';
            }
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: androidx.work.ListenableWorker$a$b */
        /* loaded from: classes.dex */
        public static final class C1288b extends AbstractC1286a {
            public String toString() {
                return "Retry";
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return obj != null && getClass() == obj.getClass();
            }

            public int hashCode() {
                return C1288b.class.getName().hashCode();
            }
        }
    }
}
