package kotlin.jvm.internal;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections._Collections;
import kotlin.jvm.JvmClassMapping;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.KVariance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: TypeReference.kt */
/* loaded from: classes.dex */
public final class TypeReference implements KType {
    @NotNull

    /* renamed from: a */
    public final KClassifier f40593a;
    @NotNull

    /* renamed from: b */
    public final List<KTypeProjection> f40594b;

    /* renamed from: c */
    public final boolean f40595c;

    /* loaded from: classes.dex */
    public final /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f40596a = new int[KVariance.values().length];

        static {
            f40596a[KVariance.INVARIANT.ordinal()] = 1;
            f40596a[KVariance.IN.ordinal()] = 2;
            f40596a[KVariance.OUT.ordinal()] = 3;
        }
    }

    public TypeReference(@NotNull KClassifier classifier, @NotNull List<KTypeProjection> arguments, boolean z) {
        Intrinsics.m3923c(classifier, "classifier");
        Intrinsics.m3923c(arguments, "arguments");
        this.f40593a = classifier;
        this.f40594b = arguments;
        this.f40595c = z;
    }

    /* renamed from: b */
    public final String m3873b() {
        String str;
        KClassifier c = mo3823c();
        Class<?> cls = null;
        if (!(c instanceof KClass)) {
            c = null;
        }
        KClass kClass = (KClass) c;
        if (kClass != null) {
            cls = JvmClassMapping.m3963a(kClass);
        }
        if (cls == null) {
            str = mo3823c().toString();
        } else {
            str = cls.isArray() ? m3876a(cls) : cls.getName();
        }
        String str2 = "";
        String a = mo3824a().isEmpty() ? str2 : _Collections.m4192a(mo3824a(), ", ", "<", ">", 0, null, new TypeReference$asString$args$1(this), 24, null);
        if (m3872d()) {
            str2 = "?";
        }
        return str + a + str2;
    }

    @Override // kotlin.reflect.KType
    @NotNull
    /* renamed from: c */
    public KClassifier mo3823c() {
        return this.f40593a;
    }

    /* renamed from: d */
    public boolean m3872d() {
        return this.f40595c;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof TypeReference) {
            TypeReference typeReference = (TypeReference) obj;
            if (Intrinsics.m3933a(mo3823c(), typeReference.mo3823c()) && Intrinsics.m3933a(mo3824a(), typeReference.mo3824a()) && m3872d() == typeReference.m3872d()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((mo3823c().hashCode() * 31) + mo3824a().hashCode()) * 31) + Boolean.valueOf(m3872d()).hashCode();
    }

    @NotNull
    public String toString() {
        return m3873b() + " (Kotlin reflection is not available)";
    }

    @Override // kotlin.reflect.KType
    @NotNull
    /* renamed from: a */
    public List<KTypeProjection> mo3824a() {
        return this.f40594b;
    }

    /* renamed from: a */
    public final String m3876a(Class<?> cls) {
        return Intrinsics.m3933a(cls, boolean[].class) ? "kotlin.BooleanArray" : Intrinsics.m3933a(cls, char[].class) ? "kotlin.CharArray" : Intrinsics.m3933a(cls, byte[].class) ? "kotlin.ByteArray" : Intrinsics.m3933a(cls, short[].class) ? "kotlin.ShortArray" : Intrinsics.m3933a(cls, int[].class) ? "kotlin.IntArray" : Intrinsics.m3933a(cls, float[].class) ? "kotlin.FloatArray" : Intrinsics.m3933a(cls, long[].class) ? "kotlin.LongArray" : Intrinsics.m3933a(cls, double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
    }

    /* renamed from: a */
    public final String m3874a(KTypeProjection kTypeProjection) {
        String str;
        if (kTypeProjection.m3818d() == null) {
            return "*";
        }
        KType c = kTypeProjection.m3819c();
        if (!(c instanceof TypeReference)) {
            c = null;
        }
        TypeReference typeReference = (TypeReference) c;
        if (typeReference == null || (str = typeReference.m3873b()) == null) {
            str = String.valueOf(kTypeProjection.m3819c());
        }
        KVariance d = kTypeProjection.m3818d();
        if (d != null) {
            int i = WhenMappings.f40596a[d.ordinal()];
            if (i == 1) {
                return str;
            }
            if (i == 2) {
                return "in " + str;
            } else if (i == 3) {
                return "out " + str;
            }
        }
        throw new NoWhenBranchMatchedException();
    }
}
