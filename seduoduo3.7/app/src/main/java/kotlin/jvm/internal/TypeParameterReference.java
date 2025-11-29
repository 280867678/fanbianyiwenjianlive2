package kotlin.jvm.internal;

import java.util.List;
import kotlin.collections.CollectionsJVM;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KVariance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: TypeParameterReference.kt */
/* loaded from: classes.dex */
public final class TypeParameterReference implements KTypeParameter {
    @NotNull

    /* renamed from: a */
    public static final Companion f40587a = new Companion(null);

    /* renamed from: b */
    public volatile List<? extends KType> f40588b;

    /* renamed from: c */
    public final Object f40589c;
    @NotNull

    /* renamed from: d */
    public final String f40590d;
    @NotNull

    /* renamed from: e */
    public final KVariance f40591e;

    /* compiled from: TypeParameterReference.kt */
    /* loaded from: classes.dex */
    public static final class Companion {

        /* loaded from: classes.dex */
        public final /* synthetic */ class WhenMappings {

            /* renamed from: a */
            public static final /* synthetic */ int[] f40592a = new int[KVariance.values().length];

            static {
                f40592a[KVariance.INVARIANT.ordinal()] = 1;
                f40592a[KVariance.IN.ordinal()] = 2;
                f40592a[KVariance.OUT.ordinal()] = 3;
            }
        }

        public Companion() {
        }

        @NotNull
        /* renamed from: a */
        public final String m3877a(@NotNull KTypeParameter typeParameter) {
            Intrinsics.m3923c(typeParameter, "typeParameter");
            StringBuilder sb = new StringBuilder();
            int i = WhenMappings.f40592a[typeParameter.mo3822a().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    sb.append("in ");
                } else if (i == 3) {
                    sb.append("out ");
                }
            }
            sb.append(typeParameter.getName());
            String sb2 = sb.toString();
            Intrinsics.m3926b(sb2, "StringBuilder().apply(builderAction).toString()");
            return sb2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // kotlin.reflect.KTypeParameter
    @NotNull
    /* renamed from: a */
    public KVariance mo3822a() {
        return this.f40591e;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof TypeParameterReference) {
            TypeParameterReference typeParameterReference = (TypeParameterReference) obj;
            if (Intrinsics.m3933a(this.f40589c, typeParameterReference.f40589c) && Intrinsics.m3933a((Object) getName(), (Object) typeParameterReference.getName())) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.reflect.KTypeParameter
    @NotNull
    public String getName() {
        return this.f40590d;
    }

    @Override // kotlin.reflect.KTypeParameter
    @NotNull
    public List<KType> getUpperBounds() {
        List list = this.f40588b;
        if (list != null) {
            return list;
        }
        List<KType> a = CollectionsJVM.m4215a(Reflection.m3899c(Object.class));
        this.f40588b = a;
        return a;
    }

    public int hashCode() {
        Object obj = this.f40589c;
        return ((obj != null ? obj.hashCode() : 0) * 31) + getName().hashCode();
    }

    @NotNull
    public String toString() {
        return f40587a.m3877a(this);
    }
}
