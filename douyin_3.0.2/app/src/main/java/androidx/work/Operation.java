package androidx.work;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.LiveData;
import com.alipay.p094b.p095a.p096a.p102e.p104b.C1415c;
import com.google.p157a.p158a.p159a.ListenableFuture;

/* renamed from: androidx.work.h */
/* loaded from: classes.dex */
public interface Operation {
    @SuppressLint({"SyntheticAccessor"})
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: a */
    public static final AbstractC1120a.C1123c f8096a = new AbstractC1120a.C1123c();
    @SuppressLint({"SyntheticAccessor"})
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: b */
    public static final AbstractC1120a.C1122b f8097b = new AbstractC1120a.C1122b();

    @NonNull
    /* renamed from: a */
    LiveData<AbstractC1120a> mo30818a();

    @NonNull
    /* renamed from: b */
    ListenableFuture<AbstractC1120a.C1123c> mo30816b();

    /* compiled from: Operation.java */
    /* renamed from: androidx.work.h$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1120a {
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        AbstractC1120a() {
        }

        /* compiled from: Operation.java */
        /* renamed from: androidx.work.h$a$c */
        /* loaded from: classes.dex */
        public static final class C1123c extends AbstractC1120a {
            @NonNull
            public String toString() {
                return C1415c.f9540g;
            }

            private C1123c() {
            }
        }

        /* compiled from: Operation.java */
        /* renamed from: androidx.work.h$a$b */
        /* loaded from: classes.dex */
        public static final class C1122b extends AbstractC1120a {
            @NonNull
            public String toString() {
                return "IN_PROGRESS";
            }

            private C1122b() {
            }
        }

        /* compiled from: Operation.java */
        /* renamed from: androidx.work.h$a$a */
        /* loaded from: classes.dex */
        public static final class C1121a extends AbstractC1120a {

            /* renamed from: a */
            private final Throwable f8098a;

            public C1121a(@NonNull Throwable th) {
                this.f8098a = th;
            }

            @NonNull
            /* renamed from: a */
            public Throwable m30885a() {
                return this.f8098a;
            }

            @NonNull
            public String toString() {
                return String.format("FAILURE (%s)", this.f8098a.getMessage());
            }
        }
    }
}
