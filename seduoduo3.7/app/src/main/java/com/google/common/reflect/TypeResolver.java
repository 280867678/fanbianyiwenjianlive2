package com.google.common.reflect;

import com.google.common.annotations.Beta;
import com.google.common.base.Joiner;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.google.common.reflect.Types;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

@Beta
/* loaded from: classes2.dex */
public final class TypeResolver {

    /* renamed from: a */
    public final TypeTable f26339a;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class WildcardCapturer {

        /* renamed from: a */
        public static final WildcardCapturer f26347a = new WildcardCapturer();

        /* renamed from: b */
        public final AtomicInteger f26348b;

        /* renamed from: a */
        public final Type m17027a(Type type) {
            Preconditions.m19035a(type);
            if ((type instanceof Class) || (type instanceof TypeVariable)) {
                return type;
            }
            if (type instanceof GenericArrayType) {
                return Types.m16973b(m17028a().m17027a(((GenericArrayType) type).getGenericComponentType()));
            }
            if (type instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) type;
                Class cls = (Class) parameterizedType.getRawType();
                TypeVariable<?>[] typeParameters = cls.getTypeParameters();
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                for (int i = 0; i < actualTypeArguments.length; i++) {
                    actualTypeArguments[i] = m17026a(typeParameters[i]).m17027a(actualTypeArguments[i]);
                }
                return Types.m16980a(m17028a().m17025b(parameterizedType.getOwnerType()), cls, actualTypeArguments);
            } else if (type instanceof WildcardType) {
                WildcardType wildcardType = (WildcardType) type;
                return wildcardType.getLowerBounds().length == 0 ? mo17024a(wildcardType.getUpperBounds()) : type;
            } else {
                throw new AssertionError("must have been one of the known types");
            }
        }

        /* renamed from: b */
        public final Type m17025b(Type type) {
            if (type == null) {
                return null;
            }
            return m17027a(type);
        }

        public WildcardCapturer() {
            this(new AtomicInteger());
        }

        public WildcardCapturer(AtomicInteger atomicInteger) {
            this.f26348b = atomicInteger;
        }

        /* renamed from: a */
        public TypeVariable<?> mo17024a(Type[] typeArr) {
            return Types.m16982a(WildcardCapturer.class, "capture#" + this.f26348b.incrementAndGet() + "-of ? extends " + Joiner.m19078a('&').m19071a((Object[]) typeArr), typeArr);
        }

        /* renamed from: a */
        public final WildcardCapturer m17026a(final TypeVariable<?> typeVariable) {
            return new WildcardCapturer(this.f26348b) { // from class: com.google.common.reflect.TypeResolver.WildcardCapturer.1
                @Override // com.google.common.reflect.TypeResolver.WildcardCapturer
                /* renamed from: a */
                public TypeVariable<?> mo17024a(Type[] typeArr) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(Arrays.asList(typeArr));
                    linkedHashSet.addAll(Arrays.asList(typeVariable.getBounds()));
                    if (linkedHashSet.size() > 1) {
                        linkedHashSet.remove(Object.class);
                    }
                    return super.mo17024a((Type[]) linkedHashSet.toArray(new Type[0]));
                }
            };
        }

        /* renamed from: a */
        public final WildcardCapturer m17028a() {
            return new WildcardCapturer(this.f26348b);
        }
    }

    /* renamed from: b */
    public static TypeResolver m17040b(Type type) {
        return new TypeResolver().m17044a(TypeMappingIntrospector.m17035a(WildcardCapturer.f26347a.m17027a(type)));
    }

    /* renamed from: c */
    public Type m17037c(Type type) {
        Preconditions.m19035a(type);
        if (type instanceof TypeVariable) {
            return this.f26339a.m17034a((TypeVariable) type);
        }
        if (type instanceof ParameterizedType) {
            return m17047a((ParameterizedType) type);
        }
        if (type instanceof GenericArrayType) {
            return m17048a((GenericArrayType) type);
        }
        return type instanceof WildcardType ? m17045a((WildcardType) type) : type;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class TypeTable {

        /* renamed from: a */
        public final ImmutableMap<TypeVariableKey, Type> f26343a;

        public TypeTable() {
            this.f26343a = ImmutableMap.m18396j();
        }

        /* renamed from: a */
        public final TypeTable m17033a(Map<TypeVariableKey, ? extends Type> map) {
            ImmutableMap.Builder b = ImmutableMap.m18398b();
            b.mo18333a(this.f26343a);
            for (Map.Entry<TypeVariableKey, ? extends Type> entry : map.entrySet()) {
                TypeVariableKey key = entry.getKey();
                Type value = entry.getValue();
                Preconditions.m19026a(!key.m17031a(value), "Type variable %s bound to itself", key);
                b.mo18335a(key, value);
            }
            return new TypeTable(b.mo18338a());
        }

        public TypeTable(ImmutableMap<TypeVariableKey, Type> immutableMap) {
            this.f26343a = immutableMap;
        }

        /* renamed from: a */
        public final Type m17034a(final TypeVariable<?> typeVariable) {
            return mo17032a(typeVariable, new TypeTable() { // from class: com.google.common.reflect.TypeResolver.TypeTable.1
                @Override // com.google.common.reflect.TypeResolver.TypeTable
                /* renamed from: a */
                public Type mo17032a(TypeVariable<?> typeVariable2, TypeTable typeTable) {
                    return typeVariable2.getGenericDeclaration().equals(typeVariable.getGenericDeclaration()) ? typeVariable2 : this.mo17032a(typeVariable2, typeTable);
                }
            });
        }

        /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.reflect.GenericDeclaration] */
        /* renamed from: a */
        public Type mo17032a(TypeVariable<?> typeVariable, TypeTable typeTable) {
            Type type = this.f26343a.get(new TypeVariableKey(typeVariable));
            if (type != null) {
                return new TypeResolver(typeTable).m17037c(type);
            }
            Type[] bounds = typeVariable.getBounds();
            if (bounds.length == 0) {
                return typeVariable;
            }
            Type[] a = new TypeResolver(typeTable).m17042a(bounds);
            return (!Types.NativeTypeVariableEquals.f26381a || !Arrays.equals(bounds, a)) ? Types.m16982a(typeVariable.getGenericDeclaration(), typeVariable.getName(), a) : typeVariable;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class TypeVariableKey {

        /* renamed from: a */
        public final TypeVariable<?> f26346a;

        public TypeVariableKey(TypeVariable<?> typeVariable) {
            Preconditions.m19035a(typeVariable);
            this.f26346a = typeVariable;
        }

        /* renamed from: b */
        public static TypeVariableKey m17029b(Type type) {
            if (type instanceof TypeVariable) {
                return new TypeVariableKey((TypeVariable) type);
            }
            return null;
        }

        /* renamed from: a */
        public boolean m17031a(Type type) {
            if (type instanceof TypeVariable) {
                return m17030a((TypeVariable) type);
            }
            return false;
        }

        public boolean equals(Object obj) {
            if (obj instanceof TypeVariableKey) {
                return m17030a(((TypeVariableKey) obj).f26346a);
            }
            return false;
        }

        public int hashCode() {
            return Objects.m19051a(this.f26346a.getGenericDeclaration(), this.f26346a.getName());
        }

        public String toString() {
            return this.f26346a.toString();
        }

        /* renamed from: a */
        public final boolean m17030a(TypeVariable<?> typeVariable) {
            return this.f26346a.getGenericDeclaration().equals(typeVariable.getGenericDeclaration()) && this.f26346a.getName().equals(typeVariable.getName());
        }
    }

    public TypeResolver() {
        this.f26339a = new TypeTable();
    }

    /* renamed from: b */
    public static void m17039b(final Map<TypeVariableKey, Type> map, Type type, final Type type2) {
        if (!type.equals(type2)) {
            new TypeVisitor() { // from class: com.google.common.reflect.TypeResolver.1
                @Override // com.google.common.reflect.TypeVisitor
                /* renamed from: a */
                public void mo16963a(TypeVariable<?> typeVariable) {
                    map.put(new TypeVariableKey(typeVariable), type2);
                }

                @Override // com.google.common.reflect.TypeVisitor
                /* renamed from: a */
                public void mo16962a(WildcardType wildcardType) {
                    Type type3 = type2;
                    if (type3 instanceof WildcardType) {
                        WildcardType wildcardType2 = (WildcardType) type3;
                        Type[] upperBounds = wildcardType.getUpperBounds();
                        Type[] upperBounds2 = wildcardType2.getUpperBounds();
                        Type[] lowerBounds = wildcardType.getLowerBounds();
                        Type[] lowerBounds2 = wildcardType2.getLowerBounds();
                        Preconditions.m19024a(upperBounds.length == upperBounds2.length && lowerBounds.length == lowerBounds2.length, "Incompatible type: %s vs. %s", wildcardType, type2);
                        for (int i = 0; i < upperBounds.length; i++) {
                            TypeResolver.m17039b(map, upperBounds[i], upperBounds2[i]);
                        }
                        for (int i2 = 0; i2 < lowerBounds.length; i2++) {
                            TypeResolver.m17039b(map, lowerBounds[i2], lowerBounds2[i2]);
                        }
                    }
                }

                @Override // com.google.common.reflect.TypeVisitor
                /* renamed from: a */
                public void mo16988a(ParameterizedType parameterizedType) {
                    Type type3 = type2;
                    if (!(type3 instanceof WildcardType)) {
                        ParameterizedType parameterizedType2 = (ParameterizedType) TypeResolver.m17041b(ParameterizedType.class, type3);
                        if (!(parameterizedType.getOwnerType() == null || parameterizedType2.getOwnerType() == null)) {
                            TypeResolver.m17039b(map, parameterizedType.getOwnerType(), parameterizedType2.getOwnerType());
                        }
                        Preconditions.m19024a(parameterizedType.getRawType().equals(parameterizedType2.getRawType()), "Inconsistent raw type: %s vs. %s", parameterizedType, type2);
                        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                        Type[] actualTypeArguments2 = parameterizedType2.getActualTypeArguments();
                        Preconditions.m19024a(actualTypeArguments.length == actualTypeArguments2.length, "%s not compatible with %s", parameterizedType, parameterizedType2);
                        for (int i = 0; i < actualTypeArguments.length; i++) {
                            TypeResolver.m17039b(map, actualTypeArguments[i], actualTypeArguments2[i]);
                        }
                    }
                }

                @Override // com.google.common.reflect.TypeVisitor
                /* renamed from: a */
                public void mo16964a(GenericArrayType genericArrayType) {
                    Type type3 = type2;
                    if (!(type3 instanceof WildcardType)) {
                        Type a = Types.m16981a(type3);
                        Preconditions.m19026a(a != null, "%s is not an array type.", type2);
                        TypeResolver.m17039b(map, genericArrayType.getGenericComponentType(), a);
                    }
                }

                @Override // com.google.common.reflect.TypeVisitor
                /* renamed from: a */
                public void mo16965a(Class<?> cls) {
                    if (!(type2 instanceof WildcardType)) {
                        throw new IllegalArgumentException("No type mapping from " + cls + " to " + type2);
                    }
                }
            }.m16987a(type);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class TypeMappingIntrospector extends TypeVisitor {

        /* renamed from: b */
        public final Map<TypeVariableKey, Type> f26342b = Maps.m18032c();

        /* renamed from: a */
        public static ImmutableMap<TypeVariableKey, Type> m17035a(Type type) {
            Preconditions.m19035a(type);
            TypeMappingIntrospector typeMappingIntrospector = new TypeMappingIntrospector();
            typeMappingIntrospector.m16987a(type);
            return ImmutableMap.m18400a(typeMappingIntrospector.f26342b);
        }

        @Override // com.google.common.reflect.TypeVisitor
        /* renamed from: a */
        public void mo16965a(Class<?> cls) {
            m16987a(cls.getGenericSuperclass());
            m16987a(cls.getGenericInterfaces());
        }

        @Override // com.google.common.reflect.TypeVisitor
        /* renamed from: a */
        public void mo16988a(ParameterizedType parameterizedType) {
            Class cls = (Class) parameterizedType.getRawType();
            TypeVariable[] typeParameters = cls.getTypeParameters();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            Preconditions.m19019b(typeParameters.length == actualTypeArguments.length);
            for (int i = 0; i < typeParameters.length; i++) {
                m17036a(new TypeVariableKey(typeParameters[i]), actualTypeArguments[i]);
            }
            m16987a(cls);
            m16987a(parameterizedType.getOwnerType());
        }

        @Override // com.google.common.reflect.TypeVisitor
        /* renamed from: a */
        public void mo16963a(TypeVariable<?> typeVariable) {
            m16987a(typeVariable.getBounds());
        }

        @Override // com.google.common.reflect.TypeVisitor
        /* renamed from: a */
        public void mo16962a(WildcardType wildcardType) {
            m16987a(wildcardType.getUpperBounds());
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0014, code lost:
            r4 = r2.f26342b.remove(com.google.common.reflect.TypeResolver.TypeVariableKey.m17029b(r4));
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0012, code lost:
            if (r4 == null) goto L17;
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void m17036a(com.google.common.reflect.TypeResolver.TypeVariableKey r3, java.lang.reflect.Type r4) {
            /*
                r2 = this;
                java.util.Map<com.google.common.reflect.TypeResolver$TypeVariableKey, java.lang.reflect.Type> r0 = r2.f26342b
                boolean r0 = r0.containsKey(r3)
                if (r0 == 0) goto L9
                return
            L9:
                r0 = r4
            La:
                if (r0 == 0) goto L30
                boolean r1 = r3.m17031a(r0)
                if (r1 == 0) goto L23
            L12:
                if (r4 == 0) goto L22
                java.util.Map<com.google.common.reflect.TypeResolver$TypeVariableKey, java.lang.reflect.Type> r3 = r2.f26342b
                com.google.common.reflect.TypeResolver$TypeVariableKey r4 = com.google.common.reflect.TypeResolver.TypeVariableKey.m17029b(r4)
                java.lang.Object r3 = r3.remove(r4)
                r4 = r3
                java.lang.reflect.Type r4 = (java.lang.reflect.Type) r4
                goto L12
            L22:
                return
            L23:
                java.util.Map<com.google.common.reflect.TypeResolver$TypeVariableKey, java.lang.reflect.Type> r1 = r2.f26342b
                com.google.common.reflect.TypeResolver$TypeVariableKey r0 = com.google.common.reflect.TypeResolver.TypeVariableKey.m17029b(r0)
                java.lang.Object r0 = r1.get(r0)
                java.lang.reflect.Type r0 = (java.lang.reflect.Type) r0
                goto La
            L30:
                java.util.Map<com.google.common.reflect.TypeResolver$TypeVariableKey, java.lang.reflect.Type> r0 = r2.f26342b
                r0.put(r3, r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.reflect.TypeResolver.TypeMappingIntrospector.m17036a(com.google.common.reflect.TypeResolver$TypeVariableKey, java.lang.reflect.Type):void");
        }
    }

    public TypeResolver(TypeTable typeTable) {
        this.f26339a = typeTable;
    }

    /* renamed from: a */
    public static TypeResolver m17046a(Type type) {
        return new TypeResolver().m17044a(TypeMappingIntrospector.m17035a(type));
    }

    /* renamed from: a */
    public TypeResolver m17044a(Map<TypeVariableKey, ? extends Type> map) {
        return new TypeResolver(this.f26339a.m17033a(map));
    }

    /* renamed from: a */
    public final Type[] m17042a(Type[] typeArr) {
        Type[] typeArr2 = new Type[typeArr.length];
        for (int i = 0; i < typeArr.length; i++) {
            typeArr2[i] = m17037c(typeArr[i]);
        }
        return typeArr2;
    }

    /* renamed from: b */
    public Type[] m17038b(Type[] typeArr) {
        for (int i = 0; i < typeArr.length; i++) {
            typeArr[i] = m17037c(typeArr[i]);
        }
        return typeArr;
    }

    /* renamed from: b */
    public static <T> T m17041b(Class<T> cls, Object obj) {
        try {
            return cls.cast(obj);
        } catch (ClassCastException unused) {
            throw new IllegalArgumentException(obj + " is not a " + cls.getSimpleName());
        }
    }

    /* renamed from: a */
    public final WildcardType m17045a(WildcardType wildcardType) {
        return new Types.WildcardTypeImpl(m17042a(wildcardType.getLowerBounds()), m17042a(wildcardType.getUpperBounds()));
    }

    /* renamed from: a */
    public final Type m17048a(GenericArrayType genericArrayType) {
        return Types.m16973b(m17037c(genericArrayType.getGenericComponentType()));
    }

    /* renamed from: a */
    public final ParameterizedType m17047a(ParameterizedType parameterizedType) {
        Type ownerType = parameterizedType.getOwnerType();
        return Types.m16980a(ownerType == null ? null : m17037c(ownerType), (Class) m17037c(parameterizedType.getRawType()), m17042a(parameterizedType.getActualTypeArguments()));
    }
}
