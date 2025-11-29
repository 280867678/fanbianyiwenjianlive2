package kotlin.reflect.jvm;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KFunction;
import kotlin.reflect.KMutableProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;
import kotlin.reflect.KType;
import kotlin.reflect.TypesJVMKt;
import kotlin.reflect.full.KClasses;
import kotlin.reflect.jvm.internal.KPackageImpl;
import kotlin.reflect.jvm.internal.KTypeImpl;
import kotlin.reflect.jvm.internal.UtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectKotlinClass;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectKotlinClass.Factory;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader.Kind;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010%\u001a\u0004\u0018\u00010&*\u00020'H\u0002\"/\u0010\u0000\u001a\n\u0012\u0004\u0012\u0002H\u0002\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00038F¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u001b\u0010\b\u001a\u0004\u0018\u00010\t*\u0006\u0012\u0002\b\u00030\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\"\u001b\u0010\r\u001a\u0004\u0018\u00010\u000e*\u0006\u0012\u0002\b\u00030\n8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u001b\u0010\u0011\u001a\u0004\u0018\u00010\u000e*\u0006\u0012\u0002\b\u00030\u00038F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\"\u001b\u0010\u0014\u001a\u0004\u0018\u00010\u000e*\u0006\u0012\u0002\b\u00030\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017\"\u0015\u0010\u0018\u001a\u00020\u0019*\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c\"-\u0010\u001d\u001a\n\u0012\u0004\u0012\u0002H\u0002\u0018\u00010\u0003\"\b\b\u0000\u0010\u0002*\u00020\u001e*\b\u0012\u0004\u0012\u0002H\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 \"\u001b\u0010\u001d\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0003*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010!\"\u001b\u0010\"\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n*\u00020\t8F¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006("}, d2 = {"javaConstructor", "Ljava/lang/reflect/Constructor;", "T", "Lkotlin/reflect/KFunction;", "getJavaConstructor$annotations", "(Lkotlin/reflect/KFunction;)V", "getJavaConstructor", "(Lkotlin/reflect/KFunction;)Ljava/lang/reflect/Constructor;", "javaField", "Ljava/lang/reflect/Field;", "Lkotlin/reflect/KProperty;", "getJavaField", "(Lkotlin/reflect/KProperty;)Ljava/lang/reflect/Field;", "javaGetter", "Ljava/lang/reflect/Method;", "getJavaGetter", "(Lkotlin/reflect/KProperty;)Ljava/lang/reflect/Method;", "javaMethod", "getJavaMethod", "(Lkotlin/reflect/KFunction;)Ljava/lang/reflect/Method;", "javaSetter", "Lkotlin/reflect/KMutableProperty;", "getJavaSetter", "(Lkotlin/reflect/KMutableProperty;)Ljava/lang/reflect/Method;", "javaType", "Ljava/lang/reflect/Type;", "Lkotlin/reflect/KType;", "getJavaType", "(Lkotlin/reflect/KType;)Ljava/lang/reflect/Type;", "kotlinFunction", "", "getKotlinFunction", "(Ljava/lang/reflect/Constructor;)Lkotlin/reflect/KFunction;", "(Ljava/lang/reflect/Method;)Lkotlin/reflect/KFunction;", "kotlinProperty", "getKotlinProperty", "(Ljava/lang/reflect/Field;)Lkotlin/reflect/KProperty;", "getKPackage", "Lkotlin/reflect/KDeclarationContainer;", "Ljava/lang/reflect/Member;", "kotlin-reflection"}, k = 2, mv = {1, 4, 0})
@JvmName(name = "ReflectJvmMapping")
public final class ReflectJvmMapping {

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = new int[Kind.values().length];

        static {
            $EnumSwitchMapping$0[Kind.FILE_FACADE.ordinal()] = 1;
            $EnumSwitchMapping$0[Kind.MULTIFILE_CLASS.ordinal()] = 2;
            $EnumSwitchMapping$0[Kind.MULTIFILE_CLASS_PART.ordinal()] = 3;
        }
    }

    public static /* synthetic */ void getJavaConstructor$annotations(KFunction kFunction) {
    }

    @Nullable
    public static final Field getJavaField(@NotNull KProperty<?> kProperty) {
        Intrinsics.checkNotNullParameter(kProperty, "$this$javaField");
        kProperty = UtilKt.asKPropertyImpl(kProperty);
        return kProperty != null ? kProperty.getJavaField() : null;
    }

    @Nullable
    public static final Method getJavaGetter(@NotNull KProperty<?> kProperty) {
        Intrinsics.checkNotNullParameter(kProperty, "$this$javaGetter");
        return getJavaMethod(kProperty.getGetter());
    }

    @Nullable
    public static final Method getJavaSetter(@NotNull KMutableProperty<?> kMutableProperty) {
        Intrinsics.checkNotNullParameter(kMutableProperty, "$this$javaSetter");
        return getJavaMethod(kMutableProperty.getSetter());
    }

    @Nullable
    public static final Method getJavaMethod(@NotNull KFunction<?> kFunction) {
        Intrinsics.checkNotNullParameter(kFunction, "$this$javaMethod");
        kFunction = UtilKt.asKCallableImpl(kFunction);
        if (kFunction != null) {
            kFunction = kFunction.getCaller();
            if (kFunction != null) {
                kFunction = kFunction.getMember();
                if (!(kFunction instanceof Method)) {
                    kFunction = null;
                }
                return (Method) kFunction;
            }
        }
        kFunction = null;
        if (kFunction instanceof Method) {
            kFunction = null;
        }
        return (Method) kFunction;
    }

    @Nullable
    public static final <T> Constructor<T> getJavaConstructor(@NotNull KFunction<? extends T> kFunction) {
        Intrinsics.checkNotNullParameter(kFunction, "$this$javaConstructor");
        kFunction = UtilKt.asKCallableImpl(kFunction);
        if (kFunction != null) {
            kFunction = kFunction.getCaller();
            if (kFunction != null) {
                kFunction = kFunction.getMember();
                if (!(kFunction instanceof Constructor)) {
                    kFunction = null;
                }
                return (Constructor) kFunction;
            }
        }
        kFunction = null;
        if (kFunction instanceof Constructor) {
            kFunction = null;
        }
        return (Constructor) kFunction;
    }

    @NotNull
    public static final Type getJavaType(@NotNull KType kType) {
        Intrinsics.checkNotNullParameter(kType, "$this$javaType");
        Type javaType = ((KTypeImpl) kType).getJavaType();
        return javaType != null ? javaType : TypesJVMKt.getJavaType(kType);
    }

    @Nullable
    public static final KProperty<?> getKotlinProperty(@NotNull Field field) {
        Intrinsics.checkNotNullParameter(field, "$this$kotlinProperty");
        KProperty<?> kProperty = null;
        if (field.isSynthetic()) {
            return null;
        }
        KDeclarationContainer kPackage = getKPackage(field);
        if (kPackage != null) {
            Iterable members = kPackage.getMembers();
            Iterable arrayList = new ArrayList();
            for (Object next : members) {
                if (next instanceof KProperty) {
                    arrayList.add(next);
                }
            }
            for (KProperty<?> next2 : arrayList) {
                if (Intrinsics.areEqual(getJavaField(next2), (Object) field)) {
                    kProperty = next2;
                    break;
                }
            }
            return kProperty;
        }
        for (KProperty<?> next22 : KClasses.getMemberProperties(JvmClassMappingKt.getKotlinClass(field.getDeclaringClass()))) {
            if (Intrinsics.areEqual(getJavaField((KProperty1) next22), (Object) field)) {
                kProperty = next22;
                break;
            }
        }
        return kProperty;
    }

    private static final KDeclarationContainer getKPackage(Member member) {
        Enum kind;
        Factory factory = ReflectKotlinClass.Factory;
        Class declaringClass = member.getDeclaringClass();
        String str = "declaringClass";
        Intrinsics.checkNotNullExpressionValue(declaringClass, str);
        ReflectKotlinClass create = factory.create(declaringClass);
        if (create != null) {
            KotlinClassHeader classHeader = create.getClassHeader();
            if (classHeader != null) {
                kind = classHeader.getKind();
                if (kind == null) {
                    int i = WhenMappings.$EnumSwitchMapping$0[kind.ordinal()];
                    if (i == 1 || i == 2 || i == 3) {
                        member = member.getDeclaringClass();
                        Intrinsics.checkNotNullExpressionValue(member, str);
                        return new KPackageImpl(member, null, 2, null);
                    }
                }
                return null;
            }
        }
        kind = null;
        if (kind == null) {
            int i2 = WhenMappings.$EnumSwitchMapping$0[kind.ordinal()];
            member = member.getDeclaringClass();
            Intrinsics.checkNotNullExpressionValue(member, str);
            return new KPackageImpl(member, null, 2, null);
        }
        return null;
    }

    @Nullable
    public static final KFunction<?> getKotlinFunction(@NotNull Method method) {
        Object obj;
        Intrinsics.checkNotNullParameter(method, "$this$kotlinFunction");
        Object obj2 = null;
        if (Modifier.isStatic(method.getModifiers())) {
            KDeclarationContainer kPackage = getKPackage(method);
            Object obj3;
            if (kPackage != null) {
                Iterable members = kPackage.getMembers();
                Iterable arrayList = new ArrayList();
                for (Object obj32 : members) {
                    if (obj32 instanceof KFunction) {
                        arrayList.add(obj32);
                    }
                }
                for (Object obj4 : arrayList) {
                    if (Intrinsics.areEqual(getJavaMethod((KFunction) obj4), (Object) method)) {
                        obj2 = obj4;
                        break;
                    }
                }
                return (KFunction) obj2;
            }
            KClass companionObject = KClasses.getCompanionObject(JvmClassMappingKt.getKotlinClass(method.getDeclaringClass()));
            if (companionObject != null) {
                for (Object obj42 : KClasses.getFunctions(companionObject)) {
                    Method javaMethod = getJavaMethod((KFunction) obj42);
                    if (javaMethod != null && Intrinsics.areEqual(javaMethod.getName(), method.getName())) {
                        Object parameterTypes = javaMethod.getParameterTypes();
                        Intrinsics.checkNotNull(parameterTypes);
                        if (Arrays.equals(parameterTypes, method.getParameterTypes()) && Intrinsics.areEqual(javaMethod.getReturnType(), method.getReturnType())) {
                            obj32 = 1;
                            continue;
                            if (obj32 != null) {
                                break;
                            }
                        }
                    }
                    obj32 = null;
                    continue;
                    if (obj32 != null) {
                        break;
                    }
                }
                obj42 = null;
                KFunction<?> kFunction = (KFunction) obj42;
                if (kFunction != null) {
                    return kFunction;
                }
            }
        }
        for (Object obj422 : KClasses.getFunctions(JvmClassMappingKt.getKotlinClass(method.getDeclaringClass()))) {
            if (Intrinsics.areEqual(getJavaMethod((KFunction) obj422), (Object) method)) {
                obj2 = obj422;
                break;
            }
        }
        return (KFunction) obj2;
    }

    @Nullable
    public static final <T> KFunction<T> getKotlinFunction(@NotNull Constructor<T> constructor) {
        Intrinsics.checkNotNullParameter(constructor, "$this$kotlinFunction");
        Class declaringClass = constructor.getDeclaringClass();
        Intrinsics.checkNotNullExpressionValue(declaringClass, "declaringClass");
        for (Object next : JvmClassMappingKt.getKotlinClass(declaringClass).getConstructors()) {
            if (Intrinsics.areEqual(getJavaConstructor((KFunction) next), (Object) constructor)) {
                break;
            }
        }
        Object next2 = null;
        return (KFunction) next2;
    }
}
