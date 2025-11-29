package kotlin;

import java.io.Serializable;
import kotlin.jvm.JvmInline;
import kotlin.jvm.JvmPlatformAnnotations;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Result.kt */
@JvmInline
/* loaded from: classes.dex */
public final class Result<T> implements Serializable {
    @NotNull

    /* renamed from: a */
    public static final Companion f40189a = new Companion(null);
    @Nullable

    /* renamed from: b */
    public final Object f40190b;

    /* compiled from: Result.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: Result.kt */
    /* loaded from: classes.dex */
    public static final class Failure implements Serializable {
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: a */
        public final Throwable f40191a;

        public Failure(@NotNull Throwable exception) {
            Intrinsics.m3923c(exception, "exception");
            this.f40191a = exception;
        }

        public boolean equals(@Nullable Object obj) {
            return (obj instanceof Failure) && Intrinsics.m3933a(this.f40191a, ((Failure) obj).f40191a);
        }

        public int hashCode() {
            return this.f40191a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Failure(" + this.f40191a + ')';
        }
    }

    @PublishedApi
    public /* synthetic */ Result(Object obj) {
        this.f40190b = obj;
    }

    /* renamed from: a */
    public static final /* synthetic */ Result m4418a(Object obj) {
        return new Result(obj);
    }

    /* renamed from: a */
    public static boolean m4417a(Object obj, Object obj2) {
        return (obj2 instanceof Result) && Intrinsics.m3933a(obj, ((Result) obj2).m4416b());
    }

    @PublishedApi
    @NotNull
    /* renamed from: b */
    public static Object m4415b(@Nullable Object obj) {
        return obj;
    }

    /* renamed from: c */
    public static int m4414c(Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    @NotNull
    /* renamed from: d */
    public static String m4413d(Object obj) {
        if (obj instanceof Failure) {
            return obj.toString();
        }
        return "Success(" + obj + ')';
    }

    /* renamed from: b */
    public final /* synthetic */ Object m4416b() {
        return this.f40190b;
    }

    public boolean equals(Object obj) {
        return m4417a(this.f40190b, obj);
    }

    public int hashCode() {
        return m4414c(this.f40190b);
    }

    @NotNull
    public String toString() {
        return m4413d(this.f40190b);
    }
}
