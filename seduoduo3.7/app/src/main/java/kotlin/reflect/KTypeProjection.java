package kotlin.reflect;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmPlatformAnnotations;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: KTypeProjection.kt */
/* loaded from: classes.dex */
public final class KTypeProjection {
    @Nullable

    /* renamed from: c */
    public final KVariance f40684c;
    @Nullable

    /* renamed from: d */
    public final KType f40685d;
    @NotNull

    /* renamed from: b */
    public static final Companion f40683b = new Companion(null);
    @JvmPlatformAnnotations
    @NotNull

    /* renamed from: a */
    public static final KTypeProjection f40682a = new KTypeProjection(null, null);

    /* compiled from: KTypeProjection.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public final /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f40686a = new int[KVariance.values().length];

        static {
            f40686a[KVariance.INVARIANT.ordinal()] = 1;
            f40686a[KVariance.IN.ordinal()] = 2;
            f40686a[KVariance.OUT.ordinal()] = 3;
        }
    }

    public KTypeProjection(@Nullable KVariance kVariance, @Nullable KType kType) {
        String str;
        this.f40684c = kVariance;
        this.f40685d = kType;
        if (!((this.f40684c == null) != (this.f40685d == null) ? false : true)) {
            if (this.f40684c == null) {
                str = "Star projection must have no type specified.";
            } else {
                str = "The projection variance " + this.f40684c + " requires type to be specified.";
            }
            throw new IllegalArgumentException(str.toString());
        }
    }

    @Nullable
    /* renamed from: a */
    public final KVariance m3821a() {
        return this.f40684c;
    }

    @Nullable
    /* renamed from: b */
    public final KType m3820b() {
        return this.f40685d;
    }

    @Nullable
    /* renamed from: c */
    public final KType m3819c() {
        return this.f40685d;
    }

    @Nullable
    /* renamed from: d */
    public final KVariance m3818d() {
        return this.f40684c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KTypeProjection)) {
            return false;
        }
        KTypeProjection kTypeProjection = (KTypeProjection) obj;
        return Intrinsics.m3933a(this.f40684c, kTypeProjection.f40684c) && Intrinsics.m3933a(this.f40685d, kTypeProjection.f40685d);
    }

    public int hashCode() {
        KVariance kVariance = this.f40684c;
        int i = 0;
        int hashCode = (kVariance != null ? kVariance.hashCode() : 0) * 31;
        KType kType = this.f40685d;
        if (kType != null) {
            i = kType.hashCode();
        }
        return hashCode + i;
    }

    @NotNull
    public String toString() {
        KVariance kVariance = this.f40684c;
        if (kVariance == null) {
            return "*";
        }
        int i = WhenMappings.f40686a[kVariance.ordinal()];
        if (i == 1) {
            return String.valueOf(this.f40685d);
        }
        if (i == 2) {
            return "in " + this.f40685d;
        } else if (i == 3) {
            return "out " + this.f40685d;
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }
}
