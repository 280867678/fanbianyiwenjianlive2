package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import kotlin._Assertions;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.CompanionObjectMapping;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.FqNamesUtilKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class JavaToKotlinClassMap {
    private static final ClassId FUNCTION_N_CLASS_ID;
    @NotNull
    private static final FqName FUNCTION_N_FQ_NAME;
    public static final JavaToKotlinClassMap INSTANCE;
    private static final ClassId K_FUNCTION_CLASS_ID;
    private static final String NUMBERED_FUNCTION_PREFIX;
    private static final String NUMBERED_K_FUNCTION_PREFIX;
    private static final String NUMBERED_K_SUSPEND_FUNCTION_PREFIX;
    private static final String NUMBERED_SUSPEND_FUNCTION_PREFIX;
    private static final HashMap<FqNameUnsafe, ClassId> javaToKotlin = new HashMap();
    private static final HashMap<FqNameUnsafe, ClassId> kotlinToJava = new HashMap();
    @NotNull
    private static final List<PlatformMutabilityMapping> mutabilityMappings;
    private static final HashMap<FqNameUnsafe, FqName> mutableToReadOnly = new HashMap();
    private static final HashMap<FqNameUnsafe, FqName> readOnlyToMutable = new HashMap();

    public static final class PlatformMutabilityMapping {
        @NotNull
        private final ClassId javaClass;
        @NotNull
        private final ClassId kotlinMutable;
        @NotNull
        private final ClassId kotlinReadOnly;

        @NotNull
        public final ClassId component1() {
            return this.javaClass;
        }

        @NotNull
        public final ClassId component2() {
            return this.kotlinReadOnly;
        }

        @NotNull
        public final ClassId component3() {
            return this.kotlinMutable;
        }

        public boolean equals(@Nullable Object obj) {
            if (this != obj) {
                if (obj instanceof PlatformMutabilityMapping) {
                    PlatformMutabilityMapping platformMutabilityMapping = (PlatformMutabilityMapping) obj;
                    if (Intrinsics.areEqual(this.javaClass, platformMutabilityMapping.javaClass) && Intrinsics.areEqual(this.kotlinReadOnly, platformMutabilityMapping.kotlinReadOnly) && Intrinsics.areEqual(this.kotlinMutable, platformMutabilityMapping.kotlinMutable)) {
                    }
                }
                return false;
            }
            return true;
        }

        public int hashCode() {
            ClassId classId = this.javaClass;
            int i = 0;
            int hashCode = (classId != null ? classId.hashCode() : 0) * 31;
            ClassId classId2 = this.kotlinReadOnly;
            hashCode = (hashCode + (classId2 != null ? classId2.hashCode() : 0)) * 31;
            classId2 = this.kotlinMutable;
            if (classId2 != null) {
                i = classId2.hashCode();
            }
            return hashCode + i;
        }

        @NotNull
        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("PlatformMutabilityMapping(javaClass=");
            stringBuilder.append(this.javaClass);
            stringBuilder.append(", kotlinReadOnly=");
            stringBuilder.append(this.kotlinReadOnly);
            stringBuilder.append(", kotlinMutable=");
            stringBuilder.append(this.kotlinMutable);
            stringBuilder.append(")");
            return stringBuilder.toString();
        }

        public PlatformMutabilityMapping(@NotNull ClassId classId, @NotNull ClassId classId2, @NotNull ClassId classId3) {
            Intrinsics.checkNotNullParameter(classId, "javaClass");
            Intrinsics.checkNotNullParameter(classId2, "kotlinReadOnly");
            Intrinsics.checkNotNullParameter(classId3, "kotlinMutable");
            this.javaClass = classId;
            this.kotlinReadOnly = classId2;
            this.kotlinMutable = classId3;
        }

        @NotNull
        public final ClassId getJavaClass() {
            return this.javaClass;
        }
    }

    static {
        int i;
        JavaToKotlinClassMap javaToKotlinClassMap = new JavaToKotlinClassMap();
        INSTANCE = javaToKotlinClassMap;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(FunctionClassDescriptor$Kind.Function.getPackageFqName().toString());
        String str = ".";
        stringBuilder.append(str);
        stringBuilder.append(FunctionClassDescriptor$Kind.Function.getClassNamePrefix());
        NUMBERED_FUNCTION_PREFIX = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(FunctionClassDescriptor$Kind.KFunction.getPackageFqName().toString());
        stringBuilder.append(str);
        stringBuilder.append(FunctionClassDescriptor$Kind.KFunction.getClassNamePrefix());
        NUMBERED_K_FUNCTION_PREFIX = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(FunctionClassDescriptor$Kind.SuspendFunction.getPackageFqName().toString());
        stringBuilder.append(str);
        stringBuilder.append(FunctionClassDescriptor$Kind.SuspendFunction.getClassNamePrefix());
        NUMBERED_SUSPEND_FUNCTION_PREFIX = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(FunctionClassDescriptor$Kind.KSuspendFunction.getPackageFqName().toString());
        stringBuilder.append(str);
        stringBuilder.append(FunctionClassDescriptor$Kind.KSuspendFunction.getClassNamePrefix());
        NUMBERED_K_SUSPEND_FUNCTION_PREFIX = stringBuilder.toString();
        ClassId topLevel = ClassId.topLevel(new FqName("kotlin.jvm.functions.FunctionN"));
        Intrinsics.checkNotNullExpressionValue(topLevel, "ClassId.topLevel(FqName(…vm.functions.FunctionN\"))");
        FUNCTION_N_CLASS_ID = topLevel;
        FqName asSingleFqName = FUNCTION_N_CLASS_ID.asSingleFqName();
        Intrinsics.checkNotNullExpressionValue(asSingleFqName, "FUNCTION_N_CLASS_ID.asSingleFqName()");
        FUNCTION_N_FQ_NAME = asSingleFqName;
        topLevel = ClassId.topLevel(new FqName("kotlin.reflect.KFunction"));
        Intrinsics.checkNotNullExpressionValue(topLevel, "ClassId.topLevel(FqName(…tlin.reflect.KFunction\"))");
        K_FUNCTION_CLASS_ID = topLevel;
        Object[] objArr = new PlatformMutabilityMapping[8];
        ClassId topLevel2 = ClassId.topLevel(KotlinBuiltIns.FQ_NAMES.iterable);
        Intrinsics.checkNotNullExpressionValue(topLevel2, "ClassId.topLevel(FQ_NAMES.iterable)");
        FqName fqName = KotlinBuiltIns.FQ_NAMES.mutableIterable;
        Intrinsics.checkNotNullExpressionValue(fqName, "FQ_NAMES.mutableIterable");
        FqName packageFqName = topLevel2.getPackageFqName();
        FqName packageFqName2 = topLevel2.getPackageFqName();
        String str2 = "kotlinReadOnly.packageFqName";
        Intrinsics.checkNotNullExpressionValue(packageFqName2, str2);
        fqName = FqNamesUtilKt.tail(fqName, packageFqName2);
        int i2 = 0;
        objArr[0] = new PlatformMutabilityMapping(javaToKotlinClassMap.classId(Iterable.class), topLevel2, new ClassId(packageFqName, fqName, false));
        topLevel2 = ClassId.topLevel(KotlinBuiltIns.FQ_NAMES.iterator);
        Intrinsics.checkNotNullExpressionValue(topLevel2, "ClassId.topLevel(FQ_NAMES.iterator)");
        fqName = KotlinBuiltIns.FQ_NAMES.mutableIterator;
        Intrinsics.checkNotNullExpressionValue(fqName, "FQ_NAMES.mutableIterator");
        packageFqName = topLevel2.getPackageFqName();
        FqName packageFqName3 = topLevel2.getPackageFqName();
        Intrinsics.checkNotNullExpressionValue(packageFqName3, str2);
        objArr[1] = new PlatformMutabilityMapping(javaToKotlinClassMap.classId(Iterator.class), topLevel2, new ClassId(packageFqName, FqNamesUtilKt.tail(fqName, packageFqName3), false));
        topLevel2 = ClassId.topLevel(KotlinBuiltIns.FQ_NAMES.collection);
        Intrinsics.checkNotNullExpressionValue(topLevel2, "ClassId.topLevel(FQ_NAMES.collection)");
        fqName = KotlinBuiltIns.FQ_NAMES.mutableCollection;
        Intrinsics.checkNotNullExpressionValue(fqName, "FQ_NAMES.mutableCollection");
        packageFqName = topLevel2.getPackageFqName();
        packageFqName3 = topLevel2.getPackageFqName();
        Intrinsics.checkNotNullExpressionValue(packageFqName3, str2);
        objArr[2] = new PlatformMutabilityMapping(javaToKotlinClassMap.classId(Collection.class), topLevel2, new ClassId(packageFqName, FqNamesUtilKt.tail(fqName, packageFqName3), false));
        topLevel2 = ClassId.topLevel(KotlinBuiltIns.FQ_NAMES.list);
        Intrinsics.checkNotNullExpressionValue(topLevel2, "ClassId.topLevel(FQ_NAMES.list)");
        fqName = KotlinBuiltIns.FQ_NAMES.mutableList;
        Intrinsics.checkNotNullExpressionValue(fqName, "FQ_NAMES.mutableList");
        packageFqName = topLevel2.getPackageFqName();
        packageFqName3 = topLevel2.getPackageFqName();
        Intrinsics.checkNotNullExpressionValue(packageFqName3, str2);
        objArr[3] = new PlatformMutabilityMapping(javaToKotlinClassMap.classId(List.class), topLevel2, new ClassId(packageFqName, FqNamesUtilKt.tail(fqName, packageFqName3), false));
        topLevel2 = ClassId.topLevel(KotlinBuiltIns.FQ_NAMES.set);
        Intrinsics.checkNotNullExpressionValue(topLevel2, "ClassId.topLevel(FQ_NAMES.set)");
        fqName = KotlinBuiltIns.FQ_NAMES.mutableSet;
        Intrinsics.checkNotNullExpressionValue(fqName, "FQ_NAMES.mutableSet");
        packageFqName = topLevel2.getPackageFqName();
        packageFqName3 = topLevel2.getPackageFqName();
        Intrinsics.checkNotNullExpressionValue(packageFqName3, str2);
        objArr[4] = new PlatformMutabilityMapping(javaToKotlinClassMap.classId(Set.class), topLevel2, new ClassId(packageFqName, FqNamesUtilKt.tail(fqName, packageFqName3), false));
        topLevel2 = ClassId.topLevel(KotlinBuiltIns.FQ_NAMES.listIterator);
        Intrinsics.checkNotNullExpressionValue(topLevel2, "ClassId.topLevel(FQ_NAMES.listIterator)");
        fqName = KotlinBuiltIns.FQ_NAMES.mutableListIterator;
        Intrinsics.checkNotNullExpressionValue(fqName, "FQ_NAMES.mutableListIterator");
        packageFqName = topLevel2.getPackageFqName();
        packageFqName3 = topLevel2.getPackageFqName();
        Intrinsics.checkNotNullExpressionValue(packageFqName3, str2);
        objArr[5] = new PlatformMutabilityMapping(javaToKotlinClassMap.classId(ListIterator.class), topLevel2, new ClassId(packageFqName, FqNamesUtilKt.tail(fqName, packageFqName3), false));
        topLevel2 = ClassId.topLevel(KotlinBuiltIns.FQ_NAMES.map);
        Intrinsics.checkNotNullExpressionValue(topLevel2, "ClassId.topLevel(FQ_NAMES.map)");
        fqName = KotlinBuiltIns.FQ_NAMES.mutableMap;
        Intrinsics.checkNotNullExpressionValue(fqName, "FQ_NAMES.mutableMap");
        packageFqName = topLevel2.getPackageFqName();
        packageFqName3 = topLevel2.getPackageFqName();
        Intrinsics.checkNotNullExpressionValue(packageFqName3, str2);
        objArr[6] = new PlatformMutabilityMapping(javaToKotlinClassMap.classId(Map.class), topLevel2, new ClassId(packageFqName, FqNamesUtilKt.tail(fqName, packageFqName3), false));
        topLevel2 = ClassId.topLevel(KotlinBuiltIns.FQ_NAMES.map).createNestedClassId(KotlinBuiltIns.FQ_NAMES.mapEntry.shortName());
        Intrinsics.checkNotNullExpressionValue(topLevel2, "ClassId.topLevel(FQ_NAME…MES.mapEntry.shortName())");
        fqName = KotlinBuiltIns.FQ_NAMES.mutableMapEntry;
        Intrinsics.checkNotNullExpressionValue(fqName, "FQ_NAMES.mutableMapEntry");
        packageFqName = topLevel2.getPackageFqName();
        packageFqName3 = topLevel2.getPackageFqName();
        Intrinsics.checkNotNullExpressionValue(packageFqName3, str2);
        objArr[7] = new PlatformMutabilityMapping(javaToKotlinClassMap.classId(Entry.class), topLevel2, new ClassId(packageFqName, FqNamesUtilKt.tail(fqName, packageFqName3), false));
        mutabilityMappings = CollectionsKt__CollectionsKt.listOf(objArr);
        FqNameUnsafe fqNameUnsafe = KotlinBuiltIns.FQ_NAMES.any;
        Intrinsics.checkNotNullExpressionValue(fqNameUnsafe, "FQ_NAMES.any");
        javaToKotlinClassMap.addTopLevel(Object.class, fqNameUnsafe);
        fqNameUnsafe = KotlinBuiltIns.FQ_NAMES.string;
        Intrinsics.checkNotNullExpressionValue(fqNameUnsafe, "FQ_NAMES.string");
        javaToKotlinClassMap.addTopLevel(String.class, fqNameUnsafe);
        fqNameUnsafe = KotlinBuiltIns.FQ_NAMES.charSequence;
        Intrinsics.checkNotNullExpressionValue(fqNameUnsafe, "FQ_NAMES.charSequence");
        javaToKotlinClassMap.addTopLevel(CharSequence.class, fqNameUnsafe);
        FqName fqName2 = KotlinBuiltIns.FQ_NAMES.throwable;
        Intrinsics.checkNotNullExpressionValue(fqName2, "FQ_NAMES.throwable");
        javaToKotlinClassMap.addTopLevel(Throwable.class, fqName2);
        fqNameUnsafe = KotlinBuiltIns.FQ_NAMES.cloneable;
        Intrinsics.checkNotNullExpressionValue(fqNameUnsafe, "FQ_NAMES.cloneable");
        javaToKotlinClassMap.addTopLevel(Cloneable.class, fqNameUnsafe);
        fqNameUnsafe = KotlinBuiltIns.FQ_NAMES.number;
        Intrinsics.checkNotNullExpressionValue(fqNameUnsafe, "FQ_NAMES.number");
        javaToKotlinClassMap.addTopLevel(Number.class, fqNameUnsafe);
        fqName2 = KotlinBuiltIns.FQ_NAMES.comparable;
        Intrinsics.checkNotNullExpressionValue(fqName2, "FQ_NAMES.comparable");
        javaToKotlinClassMap.addTopLevel(Comparable.class, fqName2);
        fqNameUnsafe = KotlinBuiltIns.FQ_NAMES._enum;
        Intrinsics.checkNotNullExpressionValue(fqNameUnsafe, "FQ_NAMES._enum");
        javaToKotlinClassMap.addTopLevel(Enum.class, fqNameUnsafe);
        fqName2 = KotlinBuiltIns.FQ_NAMES.annotation;
        Intrinsics.checkNotNullExpressionValue(fqName2, "FQ_NAMES.annotation");
        javaToKotlinClassMap.addTopLevel(Annotation.class, fqName2);
        for (PlatformMutabilityMapping addMapping : mutabilityMappings) {
            javaToKotlinClassMap.addMapping(addMapping);
        }
        for (JvmPrimitiveType jvmPrimitiveType : JvmPrimitiveType.values()) {
            ClassId topLevel3 = ClassId.topLevel(jvmPrimitiveType.getWrapperFqName());
            Intrinsics.checkNotNullExpressionValue(topLevel3, "ClassId.topLevel(jvmType.wrapperFqName)");
            ClassId topLevel4 = ClassId.topLevel(KotlinBuiltIns.getPrimitiveFqName(jvmPrimitiveType.getPrimitiveType()));
            Intrinsics.checkNotNullExpressionValue(topLevel4, "ClassId.topLevel(KotlinB…e(jvmType.primitiveType))");
            javaToKotlinClassMap.add(topLevel3, topLevel4);
        }
        for (ClassId topLevel22 : CompanionObjectMapping.INSTANCE.allClassesWithIntrinsicCompanions()) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("kotlin.jvm.internal.");
            stringBuilder2.append(topLevel22.getShortClassName().asString());
            stringBuilder2.append("CompanionObject");
            ClassId topLevel5 = ClassId.topLevel(new FqName(stringBuilder2.toString()));
            Intrinsics.checkNotNullExpressionValue(topLevel5, "ClassId.topLevel(FqName(…g() + \"CompanionObject\"))");
            topLevel22 = topLevel22.createNestedClassId(SpecialNames.DEFAULT_NAME_FOR_COMPANION_OBJECT);
            Intrinsics.checkNotNullExpressionValue(topLevel22, "classId.createNestedClas…AME_FOR_COMPANION_OBJECT)");
            javaToKotlinClassMap.add(topLevel5, topLevel22);
        }
        for (i = 0; i < 23; i++) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("kotlin.jvm.functions.Function");
            stringBuilder2.append(i);
            topLevel5 = ClassId.topLevel(new FqName(stringBuilder2.toString()));
            Intrinsics.checkNotNullExpressionValue(topLevel5, "ClassId.topLevel(FqName(…m.functions.Function$i\"))");
            topLevel4 = KotlinBuiltIns.getFunctionClassId(i);
            Intrinsics.checkNotNullExpressionValue(topLevel4, "KotlinBuiltIns.getFunctionClassId(i)");
            javaToKotlinClassMap.add(topLevel5, topLevel4);
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(NUMBERED_K_FUNCTION_PREFIX);
            stringBuilder2.append(i);
            javaToKotlinClassMap.addKotlinToJava(new FqName(stringBuilder2.toString()), K_FUNCTION_CLASS_ID);
        }
        while (i2 < 22) {
            FunctionClassDescriptor$Kind functionClassDescriptor$Kind = FunctionClassDescriptor$Kind.KSuspendFunction;
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(functionClassDescriptor$Kind.getPackageFqName().toString());
            stringBuilder3.append(str);
            stringBuilder3.append(functionClassDescriptor$Kind.getClassNamePrefix());
            String stringBuilder4 = stringBuilder3.toString();
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(stringBuilder4);
            stringBuilder2.append(i2);
            javaToKotlinClassMap.addKotlinToJava(new FqName(stringBuilder2.toString()), K_FUNCTION_CLASS_ID);
            i2++;
        }
        asSingleFqName = KotlinBuiltIns.FQ_NAMES.nothing.toSafe();
        Intrinsics.checkNotNullExpressionValue(asSingleFqName, "FQ_NAMES.nothing.toSafe()");
        javaToKotlinClassMap.addKotlinToJava(asSingleFqName, javaToKotlinClassMap.classId(Void.class));
    }

    private JavaToKotlinClassMap() {
    }

    @NotNull
    public final FqName getFUNCTION_N_FQ_NAME() {
        return FUNCTION_N_FQ_NAME;
    }

    @NotNull
    public final List<PlatformMutabilityMapping> getMutabilityMappings() {
        return mutabilityMappings;
    }

    @Nullable
    public final ClassId mapJavaToKotlin(@NotNull FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return (ClassId) javaToKotlin.get(fqName.toUnsafe());
    }

    public static /* synthetic */ ClassDescriptor mapJavaToKotlin$default(JavaToKotlinClassMap javaToKotlinClassMap, FqName fqName, KotlinBuiltIns kotlinBuiltIns, Integer num, int i, Object obj) {
        if ((i & 4) != 0) {
            num = null;
        }
        return javaToKotlinClassMap.mapJavaToKotlin(fqName, kotlinBuiltIns, num);
    }

    @Nullable
    public final ClassDescriptor mapJavaToKotlin(@NotNull FqName fqName, @NotNull KotlinBuiltIns kotlinBuiltIns, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(kotlinBuiltIns, "builtIns");
        if (num == null || !Intrinsics.areEqual((Object) fqName, FUNCTION_N_FQ_NAME)) {
            fqName = mapJavaToKotlin(fqName);
        } else {
            fqName = KotlinBuiltIns.getFunctionClassId(num.intValue());
        }
        return fqName != null ? kotlinBuiltIns.getBuiltInClassByFqName(fqName.asSingleFqName()) : null;
    }

    @Nullable
    public final ClassId mapKotlinToJava(@NotNull FqNameUnsafe fqNameUnsafe) {
        Intrinsics.checkNotNullParameter(fqNameUnsafe, "kotlinFqName");
        if (isKotlinFunctionWithBigArity(fqNameUnsafe, NUMBERED_FUNCTION_PREFIX)) {
            return FUNCTION_N_CLASS_ID;
        }
        if (isKotlinFunctionWithBigArity(fqNameUnsafe, NUMBERED_SUSPEND_FUNCTION_PREFIX)) {
            return FUNCTION_N_CLASS_ID;
        }
        if (isKotlinFunctionWithBigArity(fqNameUnsafe, NUMBERED_K_FUNCTION_PREFIX)) {
            return K_FUNCTION_CLASS_ID;
        }
        if (isKotlinFunctionWithBigArity(fqNameUnsafe, NUMBERED_K_SUSPEND_FUNCTION_PREFIX)) {
            return K_FUNCTION_CLASS_ID;
        }
        return (ClassId) kotlinToJava.get(fqNameUnsafe);
    }

    private final boolean isKotlinFunctionWithBigArity(FqNameUnsafe fqNameUnsafe, String str) {
        fqNameUnsafe = fqNameUnsafe.asString();
        Intrinsics.checkNotNullExpressionValue(fqNameUnsafe, "kotlinFqName.asString()");
        CharSequence substringAfter = StringsKt__StringsKt.substringAfter((String) fqNameUnsafe, str, "");
        boolean z = true;
        if ((substringAfter.length() > null ? true : null) == null || StringsKt__StringsKt.startsWith$default(substringAfter, '0', false, 2, null) != null) {
            return false;
        }
        fqNameUnsafe = StringsKt__StringNumberConversionsKt.toIntOrNull(substringAfter);
        if (fqNameUnsafe == null || fqNameUnsafe.intValue() < 23) {
            z = false;
        }
        return z;
    }

    private final void addMapping(PlatformMutabilityMapping platformMutabilityMapping) {
        ClassId component1 = platformMutabilityMapping.component1();
        ClassId component2 = platformMutabilityMapping.component2();
        platformMutabilityMapping = platformMutabilityMapping.component3();
        add(component1, component2);
        FqName asSingleFqName = platformMutabilityMapping.asSingleFqName();
        String str = "mutableClassId.asSingleFqName()";
        Intrinsics.checkNotNullExpressionValue(asSingleFqName, str);
        addKotlinToJava(asSingleFqName, component1);
        FqName asSingleFqName2 = component2.asSingleFqName();
        Intrinsics.checkNotNullExpressionValue(asSingleFqName2, "readOnlyClassId.asSingleFqName()");
        FqName asSingleFqName3 = platformMutabilityMapping.asSingleFqName();
        Intrinsics.checkNotNullExpressionValue(asSingleFqName3, str);
        Map map = mutableToReadOnly;
        platformMutabilityMapping = platformMutabilityMapping.asSingleFqName().toUnsafe();
        Intrinsics.checkNotNullExpressionValue(platformMutabilityMapping, "mutableClassId.asSingleFqName().toUnsafe()");
        map.put(platformMutabilityMapping, asSingleFqName2);
        platformMutabilityMapping = readOnlyToMutable;
        FqNameUnsafe toUnsafe = asSingleFqName2.toUnsafe();
        Intrinsics.checkNotNullExpressionValue(toUnsafe, "readOnlyFqName.toUnsafe()");
        platformMutabilityMapping.put(toUnsafe, asSingleFqName3);
    }

    private final void add(ClassId classId, ClassId classId2) {
        addJavaToKotlin(classId, classId2);
        classId2 = classId2.asSingleFqName();
        Intrinsics.checkNotNullExpressionValue(classId2, "kotlinClassId.asSingleFqName()");
        addKotlinToJava(classId2, classId);
    }

    private final void addTopLevel(Class<?> cls, FqNameUnsafe fqNameUnsafe) {
        FqName toSafe = fqNameUnsafe.toSafe();
        Intrinsics.checkNotNullExpressionValue(toSafe, "kotlinFqName.toSafe()");
        addTopLevel((Class) cls, toSafe);
    }

    private final void addTopLevel(Class<?> cls, FqName fqName) {
        cls = classId(cls);
        fqName = ClassId.topLevel(fqName);
        Intrinsics.checkNotNullExpressionValue(fqName, "ClassId.topLevel(kotlinFqName)");
        add(cls, fqName);
    }

    private final void addJavaToKotlin(ClassId classId, ClassId classId2) {
        Map map = javaToKotlin;
        classId = classId.asSingleFqName().toUnsafe();
        Intrinsics.checkNotNullExpressionValue(classId, "javaClassId.asSingleFqName().toUnsafe()");
        map.put(classId, classId2);
    }

    private final void addKotlinToJava(FqName fqName, ClassId classId) {
        Map map = kotlinToJava;
        fqName = fqName.toUnsafe();
        Intrinsics.checkNotNullExpressionValue(fqName, "kotlinFqNameUnsafe.toUnsafe()");
        map.put(fqName, classId);
    }

    @NotNull
    public final Collection<ClassDescriptor> mapPlatformClass(@NotNull FqName fqName, @NotNull KotlinBuiltIns kotlinBuiltIns) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(kotlinBuiltIns, "builtIns");
        Object mapJavaToKotlin$default = mapJavaToKotlin$default(this, fqName, kotlinBuiltIns, null, 4, null);
        if (mapJavaToKotlin$default == null) {
            return SetsKt__SetsKt.emptySet();
        }
        FqName fqName2 = (FqName) readOnlyToMutable.get(DescriptorUtilsKt.getFqNameUnsafe(mapJavaToKotlin$default));
        if (fqName2 == null) {
            return SetsKt__SetsJVMKt.setOf(mapJavaToKotlin$default);
        }
        Intrinsics.checkNotNullExpressionValue(fqName2, "readOnlyToMutable[kotlin…eturn setOf(kotlinAnalog)");
        Object[] objArr = new ClassDescriptor[2];
        objArr[0] = mapJavaToKotlin$default;
        kotlinBuiltIns = kotlinBuiltIns.getBuiltInClassByFqName(fqName2);
        Intrinsics.checkNotNullExpressionValue(kotlinBuiltIns, "builtIns.getBuiltInClass…otlinMutableAnalogFqName)");
        objArr[1] = kotlinBuiltIns;
        return CollectionsKt__CollectionsKt.listOf(objArr);
    }

    public final boolean isMutable(@Nullable FqNameUnsafe fqNameUnsafe) {
        Map map = mutableToReadOnly;
        if (map != null) {
            return map.containsKey(fqNameUnsafe);
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<K, *>");
    }

    public final boolean isMutable(@NotNull ClassDescriptor classDescriptor) {
        Intrinsics.checkNotNullParameter(classDescriptor, "mutable");
        return isMutable(DescriptorUtils.getFqName(classDescriptor));
    }

    public final boolean isMutable(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "type");
        ClassDescriptor classDescriptor = TypeUtils.getClassDescriptor(kotlinType);
        return (classDescriptor == null || isMutable(classDescriptor) == null) ? null : true;
    }

    public final boolean isReadOnly(@Nullable FqNameUnsafe fqNameUnsafe) {
        Map map = readOnlyToMutable;
        if (map != null) {
            return map.containsKey(fqNameUnsafe);
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<K, *>");
    }

    public final boolean isReadOnly(@NotNull ClassDescriptor classDescriptor) {
        Intrinsics.checkNotNullParameter(classDescriptor, "readOnly");
        return isReadOnly(DescriptorUtils.getFqName(classDescriptor));
    }

    public final boolean isReadOnly(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "type");
        ClassDescriptor classDescriptor = TypeUtils.getClassDescriptor(kotlinType);
        return (classDescriptor == null || isReadOnly(classDescriptor) == null) ? null : true;
    }

    @NotNull
    public final ClassDescriptor convertMutableToReadOnly(@NotNull ClassDescriptor classDescriptor) {
        String str = "mutable";
        Intrinsics.checkNotNullParameter(classDescriptor, str);
        return convertToOppositeMutability(classDescriptor, mutableToReadOnly, str);
    }

    @NotNull
    public final ClassDescriptor convertReadOnlyToMutable(@NotNull ClassDescriptor classDescriptor) {
        Intrinsics.checkNotNullParameter(classDescriptor, "readOnly");
        return convertToOppositeMutability(classDescriptor, readOnlyToMutable, "read-only");
    }

    private final ClassId classId(Class<?> cls) {
        Object obj = (cls.isPrimitive() || cls.isArray()) ? null : 1;
        if (_Assertions.ENABLED) {
            if (obj == null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Invalid class: ");
                stringBuilder.append(cls);
                throw new AssertionError(stringBuilder.toString());
            }
        }
        Class declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            cls = ClassId.topLevel(new FqName(cls.getCanonicalName()));
            Intrinsics.checkNotNullExpressionValue(cls, "ClassId.topLevel(FqName(clazz.canonicalName))");
            return cls;
        }
        cls = classId(declaringClass).createNestedClassId(Name.identifier(cls.getSimpleName()));
        Intrinsics.checkNotNullExpressionValue(cls, "classId(outer).createNes…tifier(clazz.simpleName))");
        return cls;
    }

    private final ClassDescriptor convertToOppositeMutability(ClassDescriptor classDescriptor, Map<FqNameUnsafe, FqName> map, String str) {
        FqName fqName = (FqName) map.get(DescriptorUtils.getFqName(classDescriptor));
        if (fqName != null) {
            classDescriptor = DescriptorUtilsKt.getBuiltIns(classDescriptor).getBuiltInClassByFqName(fqName);
            Intrinsics.checkNotNullExpressionValue(classDescriptor, "descriptor.builtIns.getB…Name(oppositeClassFqName)");
            return classDescriptor;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Given class ");
        stringBuilder.append(classDescriptor);
        stringBuilder.append(" is not a ");
        stringBuilder.append(str);
        stringBuilder.append(" collection");
        throw new IllegalArgumentException(stringBuilder.toString());
    }
}
