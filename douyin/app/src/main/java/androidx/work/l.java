package androidx.work;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.LiveData;

/* compiled from: Operation.java */
/* loaded from: classes.dex */
public interface l {
    @SuppressLint({"SyntheticAccessor"})
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: a  reason: collision with root package name */
    public static final b.c f2406a = new b.c();
    @SuppressLint({"SyntheticAccessor"})
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: b  reason: collision with root package name */
    public static final b.C0075b f2407b = new b.C0075b();

    /* compiled from: Operation.java */
    /* loaded from: classes.dex */
    public static abstract class b {

        /* compiled from: Operation.java */
        /* loaded from: classes.dex */
        public static final class a extends b {

            /* renamed from: a  reason: collision with root package name */
            private final Throwable f2408a;

            public a(@NonNull Throwable th) {
                this.f2408a = th;
            }

            @NonNull
            public Throwable a() {
                return this.f2408a;
            }

            @NonNull
            public String toString() {
                return String.format("FAILURE (%s)", this.f2408a.getMessage());
            }
        }

        /* compiled from: Operation.java */
        /* renamed from: androidx.work.l$b$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0075b extends b {
            @NonNull
            public String toString() {
                return "IN_PROGRESS";
            }

            private C0075b() {
            }
        }

        /* compiled from: Operation.java */
        /* loaded from: classes.dex */
        public static final class c extends b {
            @NonNull
            public String toString() {
                return c.a.c.a.a.e.f.c.p;
            }

            private c() {
            }
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        b() {
        }
    }

    @NonNull
    c.c.b.a.a.a<b.c> a();

    @NonNull
    LiveData<b> getState();
}
