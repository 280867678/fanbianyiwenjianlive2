package com.android.p331dx.stock;

import com.android.p331dx.MethodId;
import com.android.p331dx.TypeId;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.android.dx.stock.ProxyBuilder */
/* loaded from: classes.dex */
public final class ProxyBuilder<T> {

    /* renamed from: a */
    public static final Map<ProxiedClass<?>, Class<?>> f11100a = Collections.synchronizedMap(new HashMap());

    /* renamed from: b */
    public static final Map<Class<?>, Class<?>> f11101b = new HashMap();

    /* renamed from: c */
    public static final Map<TypeId<?>, MethodId<?, ?>> f11102c = new HashMap();

    /* renamed from: d */
    public static final Map<Class<?>, MethodId<?, ?>> f11103d;

    /* renamed from: com.android.dx.stock.ProxyBuilder$1 */
    /* loaded from: classes.dex */
    public class C27951 implements Comparator<Method> {
        /* renamed from: a */
        public int compare(Method method, Method method2) {
            return (method.getDeclaringClass() + method.getName() + Arrays.toString(method.getParameterTypes()) + method.getReturnType()).compareTo(method2.getDeclaringClass() + method2.getName() + Arrays.toString(method2.getParameterTypes()) + method2.getReturnType());
        }
    }

    /* renamed from: com.android.dx.stock.ProxyBuilder$MethodSetEntry */
    /* loaded from: classes.dex */
    public static class MethodSetEntry {

        /* renamed from: a */
        public final String f11104a;

        /* renamed from: b */
        public final Class<?>[] f11105b;

        /* renamed from: c */
        public final Class<?> f11106c;

        public boolean equals(Object obj) {
            if (!(obj instanceof MethodSetEntry)) {
                return false;
            }
            MethodSetEntry methodSetEntry = (MethodSetEntry) obj;
            return this.f11104a.equals(methodSetEntry.f11104a) && this.f11106c.equals(methodSetEntry.f11106c) && Arrays.equals(this.f11105b, methodSetEntry.f11105b);
        }

        public int hashCode() {
            int hashCode = 527 + this.f11104a.hashCode() + 17;
            int hashCode2 = hashCode + (hashCode * 31) + this.f11106c.hashCode();
            return hashCode2 + (hashCode2 * 31) + Arrays.hashCode(this.f11105b);
        }
    }

    /* renamed from: com.android.dx.stock.ProxyBuilder$ProxiedClass */
    /* loaded from: classes.dex */
    private static class ProxiedClass<U> {

        /* renamed from: a */
        public final Class<U> f11107a;

        /* renamed from: b */
        public final List<Class<?>> f11108b;

        /* renamed from: c */
        public final ClassLoader f11109c;

        /* renamed from: d */
        public final boolean f11110d;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || ProxiedClass.class != obj.getClass()) {
                return false;
            }
            ProxiedClass proxiedClass = (ProxiedClass) obj;
            return this.f11107a == proxiedClass.f11107a && this.f11108b.equals(proxiedClass.f11108b) && this.f11109c == proxiedClass.f11109c && this.f11110d == proxiedClass.f11110d;
        }

        public int hashCode() {
            return this.f11107a.hashCode() + this.f11108b.hashCode() + this.f11109c.hashCode() + (this.f11110d ? 1 : 0);
        }
    }

    static {
        f11101b.put(Boolean.TYPE, Boolean.class);
        f11101b.put(Integer.TYPE, Integer.class);
        f11101b.put(Byte.TYPE, Byte.class);
        f11101b.put(Long.TYPE, Long.class);
        f11101b.put(Short.TYPE, Short.class);
        f11101b.put(Float.TYPE, Float.class);
        f11101b.put(Double.TYPE, Double.class);
        f11101b.put(Character.TYPE, Character.class);
        for (Map.Entry<Class<?>, Class<?>> entry : f11101b.entrySet()) {
            TypeId<?> a = TypeId.m35046a(entry.getKey());
            TypeId a2 = TypeId.m35046a(entry.getValue());
            f11102c.put(a, a2.m35047a(a2, "valueOf", a));
        }
        HashMap hashMap = new HashMap();
        hashMap.put(Boolean.TYPE, TypeId.m35046a(Boolean.class).m35047a(TypeId.f9251a, "booleanValue", new TypeId[0]));
        hashMap.put(Integer.TYPE, TypeId.m35046a(Integer.class).m35047a(TypeId.f9256f, "intValue", new TypeId[0]));
        hashMap.put(Byte.TYPE, TypeId.m35046a(Byte.class).m35047a(TypeId.f9252b, "byteValue", new TypeId[0]));
        hashMap.put(Long.TYPE, TypeId.m35046a(Long.class).m35047a(TypeId.f9257g, "longValue", new TypeId[0]));
        hashMap.put(Short.TYPE, TypeId.m35046a(Short.class).m35047a(TypeId.f9258h, "shortValue", new TypeId[0]));
        hashMap.put(Float.TYPE, TypeId.m35046a(Float.class).m35047a(TypeId.f9255e, "floatValue", new TypeId[0]));
        hashMap.put(Double.TYPE, TypeId.m35046a(Double.class).m35047a(TypeId.f9254d, "doubleValue", new TypeId[0]));
        hashMap.put(Character.TYPE, TypeId.m35046a(Character.class).m35047a(TypeId.f9253c, "charValue", new TypeId[0]));
        f11103d = hashMap;
    }
}
