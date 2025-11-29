package com.android.p331dx;

import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.rop.type.Type;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.android.dx.TypeId */
/* loaded from: classes.dex */
public final class TypeId<T> {

    /* renamed from: a */
    public static final TypeId<Boolean> f9251a = new TypeId<>(Type.f10898b);

    /* renamed from: b */
    public static final TypeId<Byte> f9252b = new TypeId<>(Type.f10899c);

    /* renamed from: c */
    public static final TypeId<Character> f9253c = new TypeId<>(Type.f10900d);

    /* renamed from: d */
    public static final TypeId<Double> f9254d = new TypeId<>(Type.f10901e);

    /* renamed from: e */
    public static final TypeId<Float> f9255e = new TypeId<>(Type.f10902f);

    /* renamed from: f */
    public static final TypeId<Integer> f9256f = new TypeId<>(Type.f10903g);

    /* renamed from: g */
    public static final TypeId<Long> f9257g = new TypeId<>(Type.f10904h);

    /* renamed from: h */
    public static final TypeId<Short> f9258h = new TypeId<>(Type.f10905i);

    /* renamed from: i */
    public static final TypeId<Void> f9259i = new TypeId<>(Type.f10906j);

    /* renamed from: j */
    public static final TypeId<Object> f9260j = new TypeId<>(Type.f10915s);

    /* renamed from: k */
    public static final TypeId<String> f9261k = new TypeId<>(Type.f10917u);

    /* renamed from: l */
    public static final Map<Class<?>, TypeId<?>> f9262l = new HashMap();

    /* renamed from: m */
    public final String f9263m;

    /* renamed from: n */
    public final Type f9264n;

    /* renamed from: o */
    public final CstType f9265o;

    static {
        f9262l.put(Boolean.TYPE, f9251a);
        f9262l.put(Byte.TYPE, f9252b);
        f9262l.put(Character.TYPE, f9253c);
        f9262l.put(Double.TYPE, f9254d);
        f9262l.put(Float.TYPE, f9255e);
        f9262l.put(Integer.TYPE, f9256f);
        f9262l.put(Long.TYPE, f9257g);
        f9262l.put(Short.TYPE, f9258h);
        f9262l.put(Void.TYPE, f9259i);
    }

    public TypeId(Type type) {
        this(type.m33720k(), type);
    }

    /* renamed from: a */
    public static <T> TypeId<T> m35045a(String str) {
        return new TypeId<>(str, Type.m33724c(str));
    }

    public boolean equals(Object obj) {
        return (obj instanceof TypeId) && ((TypeId) obj).f9263m.equals(this.f9263m);
    }

    public int hashCode() {
        return this.f9263m.hashCode();
    }

    public String toString() {
        return this.f9263m;
    }

    public TypeId(String str, Type type) {
        if (str == null || type == null) {
            throw new NullPointerException();
        }
        this.f9263m = str;
        this.f9264n = type;
        this.f9265o = CstType.m33764b(type);
    }

    /* renamed from: a */
    public static <T> TypeId<T> m35046a(Class<T> cls) {
        if (cls.isPrimitive()) {
            return (TypeId<T>) f9262l.get(cls);
        }
        String replace = cls.getName().replace('.', '/');
        if (!cls.isArray()) {
            replace = 'L' + replace + ';';
        }
        return m35045a(replace);
    }

    /* renamed from: a */
    public <V> FieldId<T, V> m35048a(TypeId<V> typeId, String str) {
        return new FieldId<>(this, typeId, str);
    }

    /* renamed from: a */
    public MethodId<T, Void> m35044a(TypeId<?>... typeIdArr) {
        return new MethodId<>(this, f9259i, "<init>", new TypeList(typeIdArr));
    }

    /* renamed from: a */
    public <R> MethodId<T, R> m35047a(TypeId<R> typeId, String str, TypeId<?>... typeIdArr) {
        return new MethodId<>(this, typeId, str, new TypeList(typeIdArr));
    }
}
