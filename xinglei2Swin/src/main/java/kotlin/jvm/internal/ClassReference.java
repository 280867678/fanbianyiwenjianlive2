package kotlin.jvm.internal;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.Function;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.SinceKotlin;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.KotlinReflectionNotSupportedError;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function10;
import kotlin.jvm.functions.Function11;
import kotlin.jvm.functions.Function12;
import kotlin.jvm.functions.Function13;
import kotlin.jvm.functions.Function14;
import kotlin.jvm.functions.Function15;
import kotlin.jvm.functions.Function16;
import kotlin.jvm.functions.Function17;
import kotlin.jvm.functions.Function18;
import kotlin.jvm.functions.Function19;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function20;
import kotlin.jvm.functions.Function21;
import kotlin.jvm.functions.Function22;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.functions.Function9;
import kotlin.reflect.KCallable;
import kotlin.reflect.KClass;
import kotlin.reflect.KFunction;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KVisibility;
import kotlin.text.Typography;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 M2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001MB\u0011\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010D\u001a\u00020\u00122\b\u0010E\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010F\u001a\u00020GH\u0002J\b\u0010H\u001a\u00020IH\u0016J\u0012\u0010J\u001a\u00020\u00122\b\u0010K\u001a\u0004\u0018\u00010\u0002H\u0017J\b\u0010L\u001a\u00020/H\u0016R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b8VX\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR \u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u000e0\r8VX\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u00128VX\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u00128VX\u0004¢\u0006\f\u0012\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0016\u0010\u0015R\u001a\u0010\u0018\u001a\u00020\u00128VX\u0004¢\u0006\f\u0012\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0018\u0010\u0015R\u001a\u0010\u001a\u001a\u00020\u00128VX\u0004¢\u0006\f\u0012\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001a\u0010\u0015R\u001a\u0010\u001c\u001a\u00020\u00128VX\u0004¢\u0006\f\u0012\u0004\b\u001d\u0010\u0014\u001a\u0004\b\u001c\u0010\u0015R\u001a\u0010\u001e\u001a\u00020\u00128VX\u0004¢\u0006\f\u0012\u0004\b\u001f\u0010\u0014\u001a\u0004\b\u001e\u0010\u0015R\u001a\u0010 \u001a\u00020\u00128VX\u0004¢\u0006\f\u0012\u0004\b!\u0010\u0014\u001a\u0004\b \u0010\u0015R\u001a\u0010\"\u001a\u00020\u00128VX\u0004¢\u0006\f\u0012\u0004\b#\u0010\u0014\u001a\u0004\b\"\u0010\u0015R\u0018\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005X\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u001e\u0010&\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030'0\r8VX\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\u0010R\u001e\u0010)\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\r8VX\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\u0010R\u0016\u0010+\u001a\u0004\u0018\u00010\u00028VX\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0016\u0010.\u001a\u0004\u0018\u00010/8VX\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R(\u00102\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00010\b8VX\u0004¢\u0006\f\u0012\u0004\b3\u0010\u0014\u001a\u0004\b4\u0010\u000bR\u0016\u00105\u001a\u0004\u0018\u00010/8VX\u0004¢\u0006\u0006\u001a\u0004\b6\u00101R \u00107\u001a\b\u0012\u0004\u0012\u0002080\b8VX\u0004¢\u0006\f\u0012\u0004\b9\u0010\u0014\u001a\u0004\b:\u0010\u000bR \u0010;\u001a\b\u0012\u0004\u0012\u00020<0\b8VX\u0004¢\u0006\f\u0012\u0004\b=\u0010\u0014\u001a\u0004\b>\u0010\u000bR\u001c\u0010?\u001a\u0004\u0018\u00010@8VX\u0004¢\u0006\f\u0012\u0004\bA\u0010\u0014\u001a\u0004\bB\u0010C¨\u0006N"}, d2 = {"Lkotlin/jvm/internal/ClassReference;", "Lkotlin/reflect/KClass;", "", "Lkotlin/jvm/internal/ClassBasedDeclarationContainer;", "jClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)V", "annotations", "", "", "getAnnotations", "()Ljava/util/List;", "constructors", "", "Lkotlin/reflect/KFunction;", "getConstructors", "()Ljava/util/Collection;", "isAbstract", "", "isAbstract$annotations", "()V", "()Z", "isCompanion", "isCompanion$annotations", "isData", "isData$annotations", "isFinal", "isFinal$annotations", "isFun", "isFun$annotations", "isInner", "isInner$annotations", "isOpen", "isOpen$annotations", "isSealed", "isSealed$annotations", "getJClass", "()Ljava/lang/Class;", "members", "Lkotlin/reflect/KCallable;", "getMembers", "nestedClasses", "getNestedClasses", "objectInstance", "getObjectInstance", "()Ljava/lang/Object;", "qualifiedName", "", "getQualifiedName", "()Ljava/lang/String;", "sealedSubclasses", "getSealedSubclasses$annotations", "getSealedSubclasses", "simpleName", "getSimpleName", "supertypes", "Lkotlin/reflect/KType;", "getSupertypes$annotations", "getSupertypes", "typeParameters", "Lkotlin/reflect/KTypeParameter;", "getTypeParameters$annotations", "getTypeParameters", "visibility", "Lkotlin/reflect/KVisibility;", "getVisibility$annotations", "getVisibility", "()Lkotlin/reflect/KVisibility;", "equals", "other", "error", "", "hashCode", "", "isInstance", "value", "toString", "Companion", "kotlin-stdlib"}, k = 1, mv = {1, 4, 0})
public final class ClassReference implements KClass<Object>, ClassBasedDeclarationContainer {
    public static final Companion Companion = new Companion();
    private static final Map<Class<? extends Function<?>>, Integer> FUNCTION_CLASSES;
    private static final HashMap<String, String> classFqNames;
    private static final HashMap<String, String> primitiveFqNames;
    private static final HashMap<String, String> primitiveWrapperFqNames;
    private static final Map<String, String> simpleNames;
    @NotNull
    private final Class<?> jClass;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u000f\u001a\u0004\u0018\u00010\n2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u0005J\u0014\u0010\u0011\u001a\u0004\u0018\u00010\n2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u0005J\u001c\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00012\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u0005R&\u0010\u0003\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005\u0012\u0004\u0012\u00020\u00070\u0004X\u0004¢\u0006\u0002\n\u0000R*\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tj\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n`\u000bX\u0004¢\u0006\u0002\n\u0000R*\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tj\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n`\u000bX\u0004¢\u0006\u0002\n\u0000R*\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tj\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n`\u000bX\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0004X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lkotlin/jvm/internal/ClassReference$Companion;", "", "()V", "FUNCTION_CLASSES", "", "Ljava/lang/Class;", "Lkotlin/Function;", "", "classFqNames", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "primitiveFqNames", "primitiveWrapperFqNames", "simpleNames", "getClassQualifiedName", "jClass", "getClassSimpleName", "isInstance", "", "value", "kotlin-stdlib"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }

        @Nullable
        public final String getClassSimpleName(@NotNull Class<?> cls) {
            Intrinsics.checkNotNullParameter(cls, "jClass");
            String str = "Array";
            String str2 = null;
            if (!cls.isAnonymousClass()) {
                if (cls.isLocalClass()) {
                    String simpleName = cls.getSimpleName();
                    Method enclosingMethod = cls.getEnclosingMethod();
                    String str3 = "$";
                    String str4 = "name";
                    if (enclosingMethod != null) {
                        Intrinsics.checkNotNullExpressionValue(simpleName, str4);
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(enclosingMethod.getName());
                        stringBuilder.append(str3);
                        str = StringsKt__StringsKt.substringAfter$default(simpleName, stringBuilder.toString(), null, 2, null);
                        if (str != null) {
                            if (str != null) {
                                return str;
                            }
                            Intrinsics.checkNotNullExpressionValue(simpleName, str4);
                            return StringsKt__StringsKt.substringAfter$default(simpleName, (char) Typography.dollar, null, 2, null);
                        }
                    }
                    cls = cls.getEnclosingConstructor();
                    if (cls != null) {
                        Intrinsics.checkNotNullExpressionValue(simpleName, str4);
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append(cls.getName());
                        stringBuilder2.append(str3);
                        str = StringsKt__StringsKt.substringAfter$default(simpleName, stringBuilder2.toString(), null, 2, null);
                    } else {
                        str = null;
                    }
                    if (str != null) {
                        return str;
                    }
                    Intrinsics.checkNotNullExpressionValue(simpleName, str4);
                    return StringsKt__StringsKt.substringAfter$default(simpleName, (char) Typography.dollar, null, 2, null);
                } else if (cls.isArray()) {
                    cls = cls.getComponentType();
                    if (cls.isPrimitive()) {
                        String str5 = (String) ClassReference.simpleNames.get(cls.getName());
                        if (str5 != null) {
                            StringBuilder stringBuilder3 = new StringBuilder();
                            stringBuilder3.append(str5);
                            stringBuilder3.append(str);
                            str2 = stringBuilder3.toString();
                        }
                    }
                    if (str2 == null) {
                        return str;
                    }
                } else {
                    str = (String) ClassReference.simpleNames.get(cls.getName());
                    return str != null ? str : cls.getSimpleName();
                }
            }
            return str2;
        }

        @Nullable
        public final String getClassQualifiedName(@NotNull Class<?> cls) {
            Intrinsics.checkNotNullParameter(cls, "jClass");
            String str = null;
            if (cls.isAnonymousClass()) {
                return null;
            }
            if (cls.isLocalClass()) {
                return null;
            }
            if (cls.isArray()) {
                cls = cls.getComponentType();
                if (cls.isPrimitive()) {
                    String str2 = (String) ClassReference.classFqNames.get(cls.getName());
                    if (str2 != null) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(str2);
                        stringBuilder.append("Array");
                        str = stringBuilder.toString();
                    }
                }
                if (str != null) {
                    return str;
                }
                return "kotlin.Array";
            }
            str = (String) ClassReference.classFqNames.get(cls.getName());
            return str != null ? str : cls.getCanonicalName();
        }

        public final boolean isInstance(@Nullable Object obj, @NotNull Class<?> cls) {
            Intrinsics.checkNotNullParameter(cls, "jClass");
            Map access$getFUNCTION_CLASSES$cp = ClassReference.FUNCTION_CLASSES;
            if (access$getFUNCTION_CLASSES$cp != null) {
                Integer num = (Integer) access$getFUNCTION_CLASSES$cp.get(cls);
                if (num != null) {
                    return TypeIntrinsics.isFunctionOfArity(obj, num.intValue());
                }
                if (cls.isPrimitive()) {
                    cls = JvmClassMappingKt.getJavaObjectType(JvmClassMappingKt.getKotlinClass(cls));
                }
                return cls.isInstance(obj);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<K, V>");
        }
    }

    @SinceKotlin(version = "1.3")
    public static /* synthetic */ void getSealedSubclasses$annotations() {
    }

    @SinceKotlin(version = "1.1")
    public static /* synthetic */ void getSupertypes$annotations() {
    }

    @SinceKotlin(version = "1.1")
    public static /* synthetic */ void getTypeParameters$annotations() {
    }

    @SinceKotlin(version = "1.1")
    public static /* synthetic */ void getVisibility$annotations() {
    }

    @SinceKotlin(version = "1.1")
    public static /* synthetic */ void isAbstract$annotations() {
    }

    @SinceKotlin(version = "1.1")
    public static /* synthetic */ void isCompanion$annotations() {
    }

    @SinceKotlin(version = "1.1")
    public static /* synthetic */ void isData$annotations() {
    }

    @SinceKotlin(version = "1.1")
    public static /* synthetic */ void isFinal$annotations() {
    }

    @SinceKotlin(version = "1.4")
    public static /* synthetic */ void isFun$annotations() {
    }

    @SinceKotlin(version = "1.1")
    public static /* synthetic */ void isInner$annotations() {
    }

    @SinceKotlin(version = "1.1")
    public static /* synthetic */ void isOpen$annotations() {
    }

    @SinceKotlin(version = "1.1")
    public static /* synthetic */ void isSealed$annotations() {
    }

    public ClassReference(@NotNull Class<?> cls) {
        Intrinsics.checkNotNullParameter(cls, "jClass");
        this.jClass = cls;
    }

    @NotNull
    public Class<?> getJClass() {
        return this.jClass;
    }

    @Nullable
    public String getSimpleName() {
        return Companion.getClassSimpleName(getJClass());
    }

    @Nullable
    public String getQualifiedName() {
        return Companion.getClassQualifiedName(getJClass());
    }

    @NotNull
    public Collection<KCallable<?>> getMembers() {
        error();
        throw new KotlinNothingValueException();
    }

    @NotNull
    public Collection<KFunction<Object>> getConstructors() {
        error();
        throw new KotlinNothingValueException();
    }

    @NotNull
    public Collection<KClass<?>> getNestedClasses() {
        error();
        throw new KotlinNothingValueException();
    }

    @NotNull
    public List<Annotation> getAnnotations() {
        error();
        throw new KotlinNothingValueException();
    }

    @Nullable
    public Object getObjectInstance() {
        error();
        throw new KotlinNothingValueException();
    }

    @SinceKotlin(version = "1.1")
    public boolean isInstance(@Nullable Object obj) {
        return Companion.isInstance(obj, getJClass());
    }

    @NotNull
    public List<KTypeParameter> getTypeParameters() {
        error();
        throw new KotlinNothingValueException();
    }

    @NotNull
    public List<KType> getSupertypes() {
        error();
        throw new KotlinNothingValueException();
    }

    @NotNull
    public List<KClass<? extends Object>> getSealedSubclasses() {
        error();
        throw new KotlinNothingValueException();
    }

    @Nullable
    public KVisibility getVisibility() {
        error();
        throw new KotlinNothingValueException();
    }

    public boolean isFinal() {
        error();
        throw new KotlinNothingValueException();
    }

    public boolean isOpen() {
        error();
        throw new KotlinNothingValueException();
    }

    public boolean isAbstract() {
        error();
        throw new KotlinNothingValueException();
    }

    public boolean isSealed() {
        error();
        throw new KotlinNothingValueException();
    }

    public boolean isData() {
        error();
        throw new KotlinNothingValueException();
    }

    public boolean isInner() {
        error();
        throw new KotlinNothingValueException();
    }

    public boolean isCompanion() {
        error();
        throw new KotlinNothingValueException();
    }

    public boolean isFun() {
        error();
        throw new KotlinNothingValueException();
    }

    private final Void error() {
        throw new KotlinReflectionNotSupportedError();
    }

    public boolean equals(@Nullable Object obj) {
        return (!(obj instanceof ClassReference) || Intrinsics.areEqual(JvmClassMappingKt.getJavaObjectType(this), JvmClassMappingKt.getJavaObjectType((KClass) obj)) == null) ? null : true;
    }

    public int hashCode() {
        return JvmClassMappingKt.getJavaObjectType(this).hashCode();
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getJClass().toString());
        stringBuilder.append(" (Kotlin reflection is not available)");
        return stringBuilder.toString();
    }

    static {
        r0 = new Class[23];
        int i = 0;
        r0[0] = Function0.class;
        r0[1] = Function1.class;
        r0[2] = Function2.class;
        r0[3] = Function3.class;
        r0[4] = Function4.class;
        r0[5] = Function5.class;
        r0[6] = Function6.class;
        r0[7] = Function7.class;
        r0[8] = Function8.class;
        r0[9] = Function9.class;
        r0[10] = Function10.class;
        r0[11] = Function11.class;
        r0[12] = Function12.class;
        r0[13] = Function13.class;
        r0[14] = Function14.class;
        r0[15] = Function15.class;
        r0[16] = Function16.class;
        r0[17] = Function17.class;
        r0[18] = Function18.class;
        r0[19] = Function19.class;
        r0[20] = Function20.class;
        r0[21] = Function21.class;
        r0[22] = Function22.class;
        Iterable listOf = CollectionsKt__CollectionsKt.listOf(r0);
        Iterable arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listOf, 10));
        for (Object next : listOf) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(TuplesKt.to((Class) next, Integer.valueOf(i)));
            i = i2;
        }
        FUNCTION_CLASSES = MapsKt__MapsKt.toMap(arrayList);
        HashMap hashMap = new HashMap();
        String str = "kotlin.Boolean";
        hashMap.put("boolean", str);
        String str2 = "kotlin.Char";
        hashMap.put("char", str2);
        String str3 = "kotlin.Byte";
        hashMap.put("byte", str3);
        String str4 = "kotlin.Short";
        hashMap.put("short", str4);
        String str5 = "kotlin.Int";
        hashMap.put("int", str5);
        String str6 = "kotlin.Float";
        hashMap.put("float", str6);
        String str7 = "kotlin.Long";
        hashMap.put("long", str7);
        String str8 = "kotlin.Double";
        hashMap.put("double", str8);
        primitiveFqNames = hashMap;
        hashMap = new HashMap();
        hashMap.put("java.lang.Boolean", str);
        hashMap.put("java.lang.Character", str2);
        hashMap.put("java.lang.Byte", str3);
        hashMap.put("java.lang.Short", str4);
        hashMap.put("java.lang.Integer", str5);
        hashMap.put("java.lang.Float", str6);
        hashMap.put("java.lang.Long", str7);
        hashMap.put("java.lang.Double", str8);
        primitiveWrapperFqNames = hashMap;
        hashMap = new HashMap();
        hashMap.put("java.lang.Object", "kotlin.Any");
        hashMap.put("java.lang.String", "kotlin.String");
        hashMap.put("java.lang.CharSequence", "kotlin.CharSequence");
        hashMap.put("java.lang.Throwable", "kotlin.Throwable");
        hashMap.put("java.lang.Cloneable", "kotlin.Cloneable");
        hashMap.put("java.lang.Number", "kotlin.Number");
        hashMap.put("java.lang.Comparable", "kotlin.Comparable");
        hashMap.put("java.lang.Enum", "kotlin.Enum");
        hashMap.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        hashMap.put("java.lang.Iterable", "kotlin.collections.Iterable");
        hashMap.put("java.util.Iterator", "kotlin.collections.Iterator");
        hashMap.put("java.util.Collection", "kotlin.collections.Collection");
        hashMap.put("java.util.List", "kotlin.collections.List");
        hashMap.put("java.util.Set", "kotlin.collections.Set");
        hashMap.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        hashMap.put("java.util.Map", "kotlin.collections.Map");
        hashMap.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        hashMap.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        hashMap.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        hashMap.putAll(primitiveFqNames);
        hashMap.putAll(primitiveWrapperFqNames);
        Iterable<String> values = primitiveFqNames.values();
        Intrinsics.checkNotNullExpressionValue(values, "primitiveFqNames.values");
        for (String str22 : values) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("kotlin.jvm.internal.");
            Intrinsics.checkNotNullExpressionValue(str22, "kotlinName");
            stringBuilder.append(StringsKt__StringsKt.substringAfterLast$default(str22, '.', null, 2, null));
            stringBuilder.append("CompanionObject");
            str3 = stringBuilder.toString();
            stringBuilder = new StringBuilder();
            stringBuilder.append(str22);
            stringBuilder.append(".Companion");
            Pair to = TuplesKt.to(str3, stringBuilder.toString());
            hashMap.put(to.getFirst(), to.getSecond());
        }
        for (Entry entry : FUNCTION_CLASSES.entrySet()) {
            Class cls = (Class) entry.getKey();
            i = ((Number) entry.getValue()).intValue();
            str4 = cls.getName();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("kotlin.Function");
            stringBuilder2.append(i);
            hashMap.put(str4, stringBuilder2.toString());
        }
        classFqNames = hashMap;
        Map map = classFqNames;
        Map linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        for (Entry entry2 : map.entrySet()) {
            linkedHashMap.put(entry2.getKey(), StringsKt__StringsKt.substringAfterLast$default((String) entry2.getValue(), '.', null, 2, null));
        }
        simpleNames = linkedHashMap;
    }
}
