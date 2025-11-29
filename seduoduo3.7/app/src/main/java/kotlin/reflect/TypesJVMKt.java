package kotlin.reflect;

import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.ExperimentalStdlibApi;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections._Collections;
import kotlin.jvm.JvmClassMapping;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences._Sequences;
import kotlin.text.StringsJVM;

/* compiled from: TypesJVM.kt */
/* loaded from: classes.dex */
public final class TypesJVMKt {

    /* loaded from: classes.dex */
    public final /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f40701a = new int[KVariance.values().length];

        /* renamed from: b */
        public static final /* synthetic */ int[] f40702b = new int[KVariance.values().length];

        static {
            f40701a[KVariance.IN.ordinal()] = 1;
            f40701a[KVariance.INVARIANT.ordinal()] = 2;
            f40701a[KVariance.OUT.ordinal()] = 3;
            f40702b[KVariance.INVARIANT.ordinal()] = 1;
            f40702b[KVariance.IN.ordinal()] = 2;
            f40702b[KVariance.OUT.ordinal()] = 3;
        }
    }

    @ExperimentalStdlibApi
    /* renamed from: b */
    public static final Type m3810b(KType kType, boolean z) {
        int i;
        KClassifier c = kType.mo3823c();
        if (c instanceof KTypeParameter) {
            return new TypeVariableImpl((KTypeParameter) c);
        }
        if (c instanceof KClass) {
            Class b = z ? JvmClassMapping.m3962b((KClass) c) : JvmClassMapping.m3963a((KClass) c);
            List<KTypeProjection> a = kType.mo3824a();
            if (a.isEmpty()) {
                return b;
            }
            if (!b.isArray()) {
                return m3816a(b, a);
            }
            Class<?> componentType = b.getComponentType();
            Intrinsics.m3926b(componentType, "jClass.componentType");
            if (componentType.isPrimitive()) {
                return b;
            }
            KTypeProjection kTypeProjection = (KTypeProjection) _Collections.m4180h(a);
            if (kTypeProjection != null) {
                KVariance a2 = kTypeProjection.m3821a();
                KType b2 = kTypeProjection.m3820b();
                if (a2 == null || (i = WhenMappings.f40701a[a2.ordinal()]) == 1) {
                    return b;
                }
                if (i == 2 || i == 3) {
                    Intrinsics.m3934a(b2);
                    Type a3 = m3813a(b2, false, 1, null);
                    return a3 instanceof Class ? b : new TypesJVM(a3);
                }
                throw new NoWhenBranchMatchedException();
            }
            throw new IllegalArgumentException("kotlin.Array must have exactly one type argument: " + kType);
        }
        throw new UnsupportedOperationException("Unsupported type classifier: " + kType);
    }

    /* renamed from: a */
    public static /* synthetic */ Type m3813a(KType kType, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return m3810b(kType, z);
    }

    @ExperimentalStdlibApi
    /* renamed from: a */
    public static final Type m3816a(Class<?> cls, List<KTypeProjection> list) {
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.m4204a(list, 10));
            for (KTypeProjection kTypeProjection : list) {
                arrayList.add(m3812a(kTypeProjection));
            }
            return new ParameterizedTypeImpl(cls, null, arrayList);
        } else if (Modifier.isStatic(cls.getModifiers())) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.m4204a(list, 10));
            for (KTypeProjection kTypeProjection2 : list) {
                arrayList2.add(m3812a(kTypeProjection2));
            }
            return new ParameterizedTypeImpl(cls, declaringClass, arrayList2);
        } else {
            int length = cls.getTypeParameters().length;
            Type a = m3816a(declaringClass, list.subList(length, list.size()));
            List<KTypeProjection> subList = list.subList(0, length);
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.m4204a(subList, 10));
            for (KTypeProjection kTypeProjection3 : subList) {
                arrayList3.add(m3812a(kTypeProjection3));
            }
            return new ParameterizedTypeImpl(cls, a, arrayList3);
        }
    }

    /* renamed from: b */
    public static final String m3811b(Type type) {
        String str;
        if (!(type instanceof Class)) {
            return type.toString();
        }
        Class cls = (Class) type;
        if (cls.isArray()) {
            Sequence a = SequencesKt__SequencesKt.m3775a(type, TypesJVMKt$typeToString$unwrap$1.f40703j);
            str = ((Class) _Sequences.m3767c(a)).getName() + StringsJVM.m3710a("[]", _Sequences.m3769b(a));
        } else {
            str = cls.getName();
        }
        Intrinsics.m3926b(str, "if (type.isArray) {\n    …\n        } else type.name");
        return str;
    }

    /* renamed from: a */
    public static final Type m3812a(KTypeProjection kTypeProjection) {
        KVariance d = kTypeProjection.m3818d();
        if (d == null) {
            return WildcardTypeImpl.f40705b.m3807a();
        }
        KType c = kTypeProjection.m3819c();
        Intrinsics.m3934a(c);
        int i = WhenMappings.f40702b[d.ordinal()];
        if (i == 1) {
            return m3810b(c, true);
        }
        if (i == 2) {
            return new WildcardTypeImpl(null, m3810b(c, true));
        }
        if (i == 3) {
            return new WildcardTypeImpl(m3810b(c, true), null);
        }
        throw new NoWhenBranchMatchedException();
    }
}
