package androidx.work;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.LiveData;
import com.alipay.p101b.p102a.p103a.p109e.p111b.C1627c;
import com.google.p177a.p178a.p179a.ListenableFuture;

/* renamed from: androidx.work.l */
/* loaded from: classes.dex */
public interface Operation {
    @SuppressLint({"SyntheticAccessor"})
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: a */
    public static final AbstractC1414a.C1417c f10051a = new AbstractC1414a.C1417c();
    @SuppressLint({"SyntheticAccessor"})
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: b */
    public static final AbstractC1414a.C1416b f10052b = new AbstractC1414a.C1416b();

    @NonNull
    /* renamed from: a */
    LiveData<AbstractC1414a> mo34406a();

    @NonNull
    /* renamed from: b */
    ListenableFuture<AbstractC1414a.C1417c> mo34405b();

    /* compiled from: Operation.java */
    /* renamed from: androidx.work.l$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1414a {
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        AbstractC1414a() {
        }

        /* compiled from: Operation.java */
        /* renamed from: androidx.work.l$a$c */
        /* loaded from: classes.dex */
        public static final class C1417c extends AbstractC1414a {
            @NonNull
            public String toString() {
                return C1627c.f11070g;
            }

            private C1417c() {
            }
        }

        /* compiled from: Operation.java */
        /* renamed from: androidx.work.l$a$b */
        /* loaded from: classes.dex */
        public static final class C1416b extends AbstractC1414a {
            @NonNull
            public String toString() {
                return "IN_PROGRESS";
            }

            private C1416b() {
            }
        }

        /* compiled from: Operation.java */
        /* renamed from: androidx.work.l$a$a */
        /* loaded from: classes.dex */
        public static final class C1415a extends AbstractC1414a {

            /* renamed from: a */
            private final Throwable f10053a;

            public C1415a(@NonNull Throwable th) {
                this.f10053a = th;
            }

            @NonNull
            /* renamed from: a */
            public Throwable m34404a() {
                return this.f10053a;
            }

            @NonNull
            public String toString() {
                return String.format("FAILURE (%s)", this.f10053a.getMessage());
            }
        }
    }
}
