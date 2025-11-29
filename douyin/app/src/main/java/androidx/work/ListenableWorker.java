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
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public abstract class ListenableWorker {
    @NonNull
    private Context o0;
    @NonNull
    private WorkerParameters p0;
    private volatile boolean q0;
    private boolean r0;
    private boolean s0;

    /* loaded from: classes.dex */
    public static abstract class a {

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: androidx.work.ListenableWorker$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0065a extends a {

            /* renamed from: a  reason: collision with root package name */
            private final d f2151a;

            public C0065a() {
                this(d.f2184c);
            }

            @NonNull
            @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
            public d d() {
                return this.f2151a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || C0065a.class != obj.getClass()) {
                    return false;
                }
                return this.f2151a.equals(((C0065a) obj).f2151a);
            }

            public int hashCode() {
                return (C0065a.class.getName().hashCode() * 31) + this.f2151a.hashCode();
            }

            public String toString() {
                return "Failure {mOutputData=" + this.f2151a + '}';
            }

            public C0065a(@NonNull d dVar) {
                this.f2151a = dVar;
            }
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* loaded from: classes.dex */
        public static final class b extends a {
            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return obj != null && b.class == obj.getClass();
            }

            public int hashCode() {
                return b.class.getName().hashCode();
            }

            public String toString() {
                return "Retry";
            }
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* loaded from: classes.dex */
        public static final class c extends a {

            /* renamed from: a  reason: collision with root package name */
            private final d f2152a;

            public c() {
                this(d.f2184c);
            }

            @NonNull
            @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
            public d d() {
                return this.f2152a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || c.class != obj.getClass()) {
                    return false;
                }
                return this.f2152a.equals(((c) obj).f2152a);
            }

            public int hashCode() {
                return (c.class.getName().hashCode() * 31) + this.f2152a.hashCode();
            }

            public String toString() {
                return "Success {mOutputData=" + this.f2152a + '}';
            }

            public c(@NonNull d dVar) {
                this.f2152a = dVar;
            }
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        a() {
        }

        @NonNull
        public static a a() {
            return new C0065a();
        }

        @NonNull
        public static a b(@NonNull d dVar) {
            return new c(dVar);
        }

        @NonNull
        public static a c() {
            return new c();
        }

        @NonNull
        public static a a(@NonNull d dVar) {
            return new C0065a(dVar);
        }

        @NonNull
        public static a b() {
            return new b();
        }
    }

    @Keep
    @SuppressLint({"BanKeepAnnotation"})
    public ListenableWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        } else if (workerParameters != null) {
            this.o0 = context;
            this.p0 = workerParameters;
        } else {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
    }

    @NonNull
    public final Context a() {
        return this.o0;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Executor b() {
        return this.p0.a();
    }

    @NonNull
    public final UUID c() {
        return this.p0.c();
    }

    @NonNull
    public final d d() {
        return this.p0.d();
    }

    @Nullable
    @RequiresApi(28)
    public final Network e() {
        return this.p0.e();
    }

    @IntRange(from = 0)
    public final int f() {
        return this.p0.g();
    }

    @NonNull
    public final Set<String> g() {
        return this.p0.h();
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public androidx.work.impl.utils.t.a h() {
        return this.p0.i();
    }

    @NonNull
    @RequiresApi(24)
    public final List<String> i() {
        return this.p0.j();
    }

    @NonNull
    @RequiresApi(24)
    public final List<Uri> j() {
        return this.p0.k();
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public t k() {
        return this.p0.l();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean l() {
        return this.s0;
    }

    public final boolean m() {
        return this.q0;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final boolean n() {
        return this.r0;
    }

    public void o() {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final void p() {
        this.r0 = true;
    }

    @NonNull
    @MainThread
    public abstract c.c.b.a.a.a<a> q();

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final void r() {
        this.q0 = true;
        o();
    }

    @NonNull
    public final c.c.b.a.a.a<Void> a(@NonNull d dVar) {
        return this.p0.f().a(a(), c(), dVar);
    }

    @NonNull
    public final c.c.b.a.a.a<Void> a(@NonNull f fVar) {
        this.s0 = true;
        return this.p0.b().a(a(), c(), fVar);
    }
}
