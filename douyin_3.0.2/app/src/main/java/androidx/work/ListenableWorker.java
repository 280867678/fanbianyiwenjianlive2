package androidx.work;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Network;
import android.net.Uri;
import androidx.annotation.Keep;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.work.impl.utils.p067b.AbstractC1201a;
import com.google.p157a.p158a.p159a.ListenableFuture;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public abstract class ListenableWorker {
    @NonNull

    /* renamed from: a */
    private Context f8027a;
    @NonNull

    /* renamed from: b */
    private WorkerParameters f8028b;

    /* renamed from: c */
    private volatile boolean f8029c;

    /* renamed from: d */
    private boolean f8030d;

    @NonNull
    @MainThread
    /* renamed from: i */
    public abstract ListenableFuture<AbstractC1103a> mo30532i();

    /* renamed from: l */
    public void mo30531l() {
    }

    @Keep
    @SuppressLint({"BanKeepAnnotation"})
    public ListenableWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        } else if (workerParameters != null) {
            this.f8027a = context;
            this.f8028b = workerParameters;
        } else {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
    }

    @NonNull
    /* renamed from: a */
    public final Context m31021a() {
        return this.f8027a;
    }

    @NonNull
    /* renamed from: b */
    public final UUID m31020b() {
        return this.f8028b.m30995a();
    }

    @NonNull
    /* renamed from: c */
    public final Data m31019c() {
        return this.f8028b.m30994b();
    }

    @NonNull
    /* renamed from: d */
    public final Set<String> m31018d() {
        return this.f8028b.m30993c();
    }

    @NonNull
    @RequiresApi(24)
    /* renamed from: e */
    public final List<Uri> m31017e() {
        return this.f8028b.m30992d();
    }

    @NonNull
    @RequiresApi(24)
    /* renamed from: f */
    public final List<String> m31016f() {
        return this.f8028b.m30991e();
    }

    @Nullable
    @RequiresApi(28)
    /* renamed from: g */
    public final Network m31015g() {
        return this.f8028b.m30990f();
    }

    /* renamed from: h */
    public final int m31014h() {
        return this.f8028b.m30989g();
    }

    /* renamed from: j */
    public final boolean m31013j() {
        return this.f8029c;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: k */
    public final void m31012k() {
        this.f8029c = true;
        mo30531l();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: m */
    public final boolean m31011m() {
        return this.f8030d;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: n */
    public final void m31010n() {
        this.f8030d = true;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: o */
    public Executor m31009o() {
        return this.f8028b.m30988h();
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: p */
    public AbstractC1201a m31008p() {
        return this.f8028b.m30987i();
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: q */
    public WorkerFactory m31007q() {
        return this.f8028b.m30986j();
    }

    /* renamed from: androidx.work.ListenableWorker$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1103a {
        @NonNull
        /* renamed from: a */
        public static AbstractC1103a m31006a() {
            return new C1106c();
        }

        @NonNull
        /* renamed from: a */
        public static AbstractC1103a m31005a(@NonNull Data dVar) {
            return new C1106c(dVar);
        }

        @NonNull
        /* renamed from: b */
        public static AbstractC1103a m31004b() {
            return new C1105b();
        }

        @NonNull
        /* renamed from: c */
        public static AbstractC1103a m31002c() {
            return new C1104a();
        }

        @NonNull
        /* renamed from: b */
        public static AbstractC1103a m31003b(@NonNull Data dVar) {
            return new C1104a(dVar);
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        AbstractC1103a() {
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: androidx.work.ListenableWorker$a$c */
        /* loaded from: classes.dex */
        public static final class C1106c extends AbstractC1103a {

            /* renamed from: a */
            private final Data f8032a;

            public C1106c() {
                this(Data.f8085a);
            }

            public C1106c(@NonNull Data dVar) {
                this.f8032a = dVar;
            }

            @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
            /* renamed from: d */
            public Data m31000d() {
                return this.f8032a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || getClass() != obj.getClass()) {
                    return false;
                }
                return this.f8032a.equals(((C1106c) obj).f8032a);
            }

            public int hashCode() {
                return (C1106c.class.getName().hashCode() * 31) + this.f8032a.hashCode();
            }

            public String toString() {
                return "Success {mOutputData=" + this.f8032a + '}';
            }
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: androidx.work.ListenableWorker$a$a */
        /* loaded from: classes.dex */
        public static final class C1104a extends AbstractC1103a {

            /* renamed from: a */
            private final Data f8031a;

            public C1104a() {
                this(Data.f8085a);
            }

            public C1104a(@NonNull Data dVar) {
                this.f8031a = dVar;
            }

            @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
            /* renamed from: d */
            public Data m31001d() {
                return this.f8031a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || getClass() != obj.getClass()) {
                    return false;
                }
                return this.f8031a.equals(((C1104a) obj).f8031a);
            }

            public int hashCode() {
                return (C1104a.class.getName().hashCode() * 31) + this.f8031a.hashCode();
            }

            public String toString() {
                return "Failure {mOutputData=" + this.f8031a + '}';
            }
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: androidx.work.ListenableWorker$a$b */
        /* loaded from: classes.dex */
        public static final class C1105b extends AbstractC1103a {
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
                return C1105b.class.getName().hashCode();
            }
        }
    }
}
