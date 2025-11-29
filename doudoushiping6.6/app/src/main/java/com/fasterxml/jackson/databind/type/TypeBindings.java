package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.util.C5105g;
import com.umeng.commonsdk.proguard.C16041ao;
import java.io.Serializable;
import java.lang.reflect.TypeVariable;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.text.C19749ac;

/* loaded from: classes3.dex */
public class TypeBindings implements Serializable {

    /* renamed from: a */
    private static final String[] f15005a = new String[0];

    /* renamed from: b */
    private static final JavaType[] f15006b = new JavaType[0];

    /* renamed from: c */
    private static final TypeBindings f15007c = new TypeBindings(f15005a, f15006b, null);
    private static final long serialVersionUID = 1;
    private final int _hashCode;
    private final String[] _names;
    private final JavaType[] _types;
    private final String[] _unboundVariables;

    private TypeBindings(String[] strArr, JavaType[] javaTypeArr, String[] strArr2) {
        this._names = strArr == null ? f15005a : strArr;
        this._types = javaTypeArr == null ? f15006b : javaTypeArr;
        int length = this._names.length;
        JavaType[] javaTypeArr2 = this._types;
        if (length == javaTypeArr2.length) {
            int length2 = javaTypeArr2.length;
            int i = 1;
            for (int i2 = 0; i2 < length2; i2++) {
                i += this._types[i2].hashCode();
            }
            this._unboundVariables = strArr2;
            this._hashCode = i;
            return;
        }
        throw new IllegalArgumentException("Mismatching names (" + this._names.length + "), types (" + this._types.length + ")");
    }

    public static TypeBindings emptyBindings() {
        return f15007c;
    }

    protected Object readResolve() {
        String[] strArr = this._names;
        return (strArr == null || strArr.length == 0) ? f15007c : this;
    }

    public static TypeBindings create(Class<?> cls, List<JavaType> list) {
        JavaType[] javaTypeArr;
        if (list == null || list.isEmpty()) {
            javaTypeArr = f15006b;
        } else {
            javaTypeArr = (JavaType[]) list.toArray(new JavaType[list.size()]);
        }
        return create(cls, javaTypeArr);
    }

    public static TypeBindings create(Class<?> cls, JavaType[] javaTypeArr) {
        String[] strArr;
        if (javaTypeArr == null) {
            javaTypeArr = f15006b;
        } else {
            int length = javaTypeArr.length;
            if (length == 1) {
                return create(cls, javaTypeArr[0]);
            }
            if (length == 2) {
                return create(cls, javaTypeArr[0], javaTypeArr[1]);
            }
        }
        TypeVariable<Class<?>>[] typeParameters = cls.getTypeParameters();
        if (typeParameters == null || typeParameters.length == 0) {
            strArr = f15005a;
        } else {
            int length2 = typeParameters.length;
            strArr = new String[length2];
            for (int i = 0; i < length2; i++) {
                strArr[i] = typeParameters[i].getName();
            }
        }
        if (strArr.length == javaTypeArr.length) {
            return new TypeBindings(strArr, javaTypeArr, null);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Cannot create TypeBindings for class ");
        sb.append(cls.getName());
        sb.append(" with ");
        sb.append(javaTypeArr.length);
        sb.append(" type parameter");
        sb.append(javaTypeArr.length == 1 ? "" : C16041ao.f49863ap);
        sb.append(": class expects ");
        sb.append(strArr.length);
        throw new IllegalArgumentException(sb.toString());
    }

    public static TypeBindings create(Class<?> cls, JavaType javaType) {
        TypeVariable<?>[] a = C5084b.m52865a(cls);
        int length = a == null ? 0 : a.length;
        if (length == 1) {
            return new TypeBindings(new String[]{a[0].getName()}, new JavaType[]{javaType}, null);
        }
        throw new IllegalArgumentException("Cannot create TypeBindings for class " + cls.getName() + " with 1 type parameter: class expects " + length);
    }

    public static TypeBindings create(Class<?> cls, JavaType javaType, JavaType javaType2) {
        TypeVariable<?>[] b = C5084b.m52864b(cls);
        int length = b == null ? 0 : b.length;
        if (length == 2) {
            return new TypeBindings(new String[]{b[0].getName(), b[1].getName()}, new JavaType[]{javaType, javaType2}, null);
        }
        throw new IllegalArgumentException("Cannot create TypeBindings for class " + cls.getName() + " with 2 type parameters: class expects " + length);
    }

    public static TypeBindings createIfNeeded(Class<?> cls, JavaType javaType) {
        TypeVariable<Class<?>>[] typeParameters = cls.getTypeParameters();
        int length = typeParameters == null ? 0 : typeParameters.length;
        if (length == 0) {
            return f15007c;
        }
        if (length == 1) {
            return new TypeBindings(new String[]{typeParameters[0].getName()}, new JavaType[]{javaType}, null);
        }
        throw new IllegalArgumentException("Cannot create TypeBindings for class " + cls.getName() + " with 1 type parameter: class expects " + length);
    }

    public static TypeBindings createIfNeeded(Class<?> cls, JavaType[] javaTypeArr) {
        TypeVariable<Class<?>>[] typeParameters = cls.getTypeParameters();
        if (typeParameters == null || typeParameters.length == 0) {
            return f15007c;
        }
        if (javaTypeArr == null) {
            javaTypeArr = f15006b;
        }
        int length = typeParameters.length;
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = typeParameters[i].getName();
        }
        if (strArr.length == javaTypeArr.length) {
            return new TypeBindings(strArr, javaTypeArr, null);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Cannot create TypeBindings for class ");
        sb.append(cls.getName());
        sb.append(" with ");
        sb.append(javaTypeArr.length);
        sb.append(" type parameter");
        sb.append(javaTypeArr.length == 1 ? "" : C16041ao.f49863ap);
        sb.append(": class expects ");
        sb.append(strArr.length);
        throw new IllegalArgumentException(sb.toString());
    }

    public TypeBindings withUnboundVariable(String str) {
        String[] strArr;
        String[] strArr2 = this._unboundVariables;
        int length = strArr2 == null ? 0 : strArr2.length;
        if (length == 0) {
            strArr = new String[1];
        } else {
            strArr = (String[]) Arrays.copyOf(this._unboundVariables, length + 1);
        }
        strArr[length] = str;
        return new TypeBindings(this._names, this._types, strArr);
    }

    public JavaType findBoundType(String str) {
        JavaType selfReferencedType;
        int length = this._names.length;
        for (int i = 0; i < length; i++) {
            if (str.equals(this._names[i])) {
                JavaType javaType = this._types[i];
                return (!(javaType instanceof ResolvedRecursiveType) || (selfReferencedType = ((ResolvedRecursiveType) javaType).getSelfReferencedType()) == null) ? javaType : selfReferencedType;
            }
        }
        return null;
    }

    public boolean isEmpty() {
        return this._types.length == 0;
    }

    public int size() {
        return this._types.length;
    }

    public String getBoundName(int i) {
        if (i < 0) {
            return null;
        }
        String[] strArr = this._names;
        if (i >= strArr.length) {
            return null;
        }
        return strArr[i];
    }

    public JavaType getBoundType(int i) {
        if (i < 0) {
            return null;
        }
        JavaType[] javaTypeArr = this._types;
        if (i >= javaTypeArr.length) {
            return null;
        }
        return javaTypeArr[i];
    }

    public List<JavaType> getTypeParameters() {
        JavaType[] javaTypeArr = this._types;
        if (javaTypeArr.length == 0) {
            return Collections.emptyList();
        }
        return Arrays.asList(javaTypeArr);
    }

    public boolean hasUnbound(String str) {
        String[] strArr = this._unboundVariables;
        if (strArr == null) {
            return false;
        }
        int length = strArr.length;
        do {
            length--;
            if (length < 0) {
                return false;
            }
        } while (!str.equals(this._unboundVariables[length]));
        return true;
    }

    public Object asKey(Class<?> cls) {
        return new C5083a(cls, this._types, this._hashCode);
    }

    public String toString() {
        if (this._types.length == 0) {
            return "<>";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(C19749ac.f60354d);
        int length = this._types.length;
        for (int i = 0; i < length; i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append(this._types[i].getGenericSignature());
        }
        sb.append(C19749ac.f60355e);
        return sb.toString();
    }

    public int hashCode() {
        return this._hashCode;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!C5105g.m52795a(obj, getClass())) {
            return false;
        }
        TypeBindings typeBindings = (TypeBindings) obj;
        int length = this._types.length;
        if (length != typeBindings.size()) {
            return false;
        }
        JavaType[] javaTypeArr = typeBindings._types;
        for (int i = 0; i < length; i++) {
            if (!javaTypeArr[i].equals(this._types[i])) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public JavaType[] typeParameterArray() {
        return this._types;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.fasterxml.jackson.databind.type.TypeBindings$b */
    /* loaded from: classes3.dex */
    public static class C5084b {

        /* renamed from: a */
        private static final TypeVariable<?>[] f15011a = AbstractList.class.getTypeParameters();

        /* renamed from: b */
        private static final TypeVariable<?>[] f15012b = Collection.class.getTypeParameters();

        /* renamed from: c */
        private static final TypeVariable<?>[] f15013c = Iterable.class.getTypeParameters();

        /* renamed from: d */
        private static final TypeVariable<?>[] f15014d = List.class.getTypeParameters();

        /* renamed from: e */
        private static final TypeVariable<?>[] f15015e = ArrayList.class.getTypeParameters();

        /* renamed from: f */
        private static final TypeVariable<?>[] f15016f = Map.class.getTypeParameters();

        /* renamed from: g */
        private static final TypeVariable<?>[] f15017g = HashMap.class.getTypeParameters();

        /* renamed from: h */
        private static final TypeVariable<?>[] f15018h = LinkedHashMap.class.getTypeParameters();

        C5084b() {
        }

        /* renamed from: a */
        public static TypeVariable<?>[] m52865a(Class<?> cls) {
            if (cls == Collection.class) {
                return f15012b;
            }
            if (cls == List.class) {
                return f15014d;
            }
            if (cls == ArrayList.class) {
                return f15015e;
            }
            if (cls == AbstractList.class) {
                return f15011a;
            }
            if (cls == Iterable.class) {
                return f15013c;
            }
            return cls.getTypeParameters();
        }

        /* renamed from: b */
        public static TypeVariable<?>[] m52864b(Class<?> cls) {
            if (cls == Map.class) {
                return f15016f;
            }
            if (cls == HashMap.class) {
                return f15017g;
            }
            if (cls == LinkedHashMap.class) {
                return f15018h;
            }
            return cls.getTypeParameters();
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.type.TypeBindings$a */
    /* loaded from: classes3.dex */
    static final class C5083a {

        /* renamed from: a */
        private final Class<?> f15008a;

        /* renamed from: b */
        private final JavaType[] f15009b;

        /* renamed from: c */
        private final int f15010c;

        public C5083a(Class<?> cls, JavaType[] javaTypeArr, int i) {
            this.f15008a = cls;
            this.f15009b = javaTypeArr;
            this.f15010c = i;
        }

        public int hashCode() {
            return this.f15010c;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != getClass()) {
                return false;
            }
            C5083a aVar = (C5083a) obj;
            if (this.f15010c == aVar.f15010c && this.f15008a == aVar.f15008a) {
                JavaType[] javaTypeArr = aVar.f15009b;
                int length = this.f15009b.length;
                if (length == javaTypeArr.length) {
                    for (int i = 0; i < length; i++) {
                        if (!this.f15009b[i].equals(javaTypeArr[i])) {
                            return false;
                        }
                    }
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return this.f15008a.getName() + "<>";
        }
    }
}
