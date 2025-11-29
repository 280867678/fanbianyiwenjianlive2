package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class KClassValue extends ConstantValue<Value> {
    public static final Companion Companion = new Companion();

    public static final class Companion {
        private Companion() {
        }

        @Nullable
        public final ConstantValue<?> create(@NotNull KotlinType kotlinType) {
            Intrinsics.checkNotNullParameter(kotlinType, "argumentType");
            ConstantValue<?> constantValue = null;
            if (KotlinTypeKt.isError(kotlinType)) {
                return null;
            }
            KotlinType kotlinType2 = kotlinType;
            int i = 0;
            while (KotlinBuiltIns.isArray(kotlinType2)) {
                kotlinType2 = ((TypeProjection) CollectionsKt___CollectionsKt.single(kotlinType2.getArguments())).getType();
                Intrinsics.checkNotNullExpressionValue(kotlinType2, "type.arguments.single().type");
                i++;
            }
            ClassifierDescriptor declarationDescriptor = kotlinType2.getConstructor().getDeclarationDescriptor();
            if (declarationDescriptor instanceof ClassDescriptor) {
                ClassId classId = DescriptorUtilsKt.getClassId(declarationDescriptor);
                if (classId == null) {
                    return new KClassValue(new LocalClass(kotlinType));
                }
                constantValue = new KClassValue(classId, i);
            } else if ((declarationDescriptor instanceof TypeParameterDescriptor) != null) {
                kotlinType = ClassId.topLevel(KotlinBuiltIns.FQ_NAMES.any.toSafe());
                Intrinsics.checkNotNullExpressionValue(kotlinType, "ClassId.topLevel(KotlinB…ns.FQ_NAMES.any.toSafe())");
                constantValue = new KClassValue(kotlinType, 0);
            }
            return constantValue;
        }
    }

    public static abstract class Value {

        public static final class LocalClass extends Value {
            @NotNull
            private final KotlinType type;

            public boolean equals(@Nullable Object obj) {
                if (this != obj) {
                    if (obj instanceof LocalClass) {
                        if (Intrinsics.areEqual(this.type, ((LocalClass) obj).type)) {
                        }
                    }
                    return false;
                }
                return true;
            }

            public int hashCode() {
                KotlinType kotlinType = this.type;
                return kotlinType != null ? kotlinType.hashCode() : 0;
            }

            @NotNull
            public String toString() {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("LocalClass(type=");
                stringBuilder.append(this.type);
                stringBuilder.append(")");
                return stringBuilder.toString();
            }

            public LocalClass(@NotNull KotlinType kotlinType) {
                Intrinsics.checkNotNullParameter(kotlinType, "type");
                super();
                this.type = kotlinType;
            }

            @NotNull
            public final KotlinType getType() {
                return this.type;
            }
        }

        public static final class NormalClass extends Value {
            @NotNull
            private final ClassLiteralValue value;

            public boolean equals(@Nullable Object obj) {
                if (this != obj) {
                    if (obj instanceof NormalClass) {
                        if (Intrinsics.areEqual(this.value, ((NormalClass) obj).value)) {
                        }
                    }
                    return false;
                }
                return true;
            }

            public int hashCode() {
                ClassLiteralValue classLiteralValue = this.value;
                return classLiteralValue != null ? classLiteralValue.hashCode() : 0;
            }

            @NotNull
            public String toString() {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("NormalClass(value=");
                stringBuilder.append(this.value);
                stringBuilder.append(")");
                return stringBuilder.toString();
            }

            public NormalClass(@NotNull ClassLiteralValue classLiteralValue) {
                Intrinsics.checkNotNullParameter(classLiteralValue, "value");
                super();
                this.value = classLiteralValue;
            }

            @NotNull
            public final ClassLiteralValue getValue() {
                return this.value;
            }

            @NotNull
            public final ClassId getClassId() {
                return this.value.getClassId();
            }

            public final int getArrayDimensions() {
                return this.value.getArrayNestedness();
            }
        }

        private Value() {
        }
    }

    public KClassValue(@NotNull Value value) {
        Intrinsics.checkNotNullParameter(value, "value");
        super(value);
    }

    public KClassValue(@NotNull ClassLiteralValue classLiteralValue) {
        Intrinsics.checkNotNullParameter(classLiteralValue, "value");
        this(new NormalClass(classLiteralValue));
    }

    public KClassValue(@NotNull ClassId classId, int i) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        this(new ClassLiteralValue(classId, i));
    }

    @NotNull
    public KotlinType getType(@NotNull ModuleDescriptor moduleDescriptor) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "module");
        Annotations empty = Annotations.Companion.getEMPTY();
        ClassDescriptor kClass = moduleDescriptor.getBuiltIns().getKClass();
        Intrinsics.checkNotNullExpressionValue(kClass, "module.builtIns.kClass");
        return KotlinTypeFactory.simpleNotNullType(empty, kClass, CollectionsKt__CollectionsJVMKt.listOf(new TypeProjectionImpl(getArgumentType(moduleDescriptor))));
    }

    @NotNull
    public final KotlinType getArgumentType(@NotNull ModuleDescriptor moduleDescriptor) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "module");
        Value value = (Value) getValue();
        if (value instanceof LocalClass) {
            return ((LocalClass) getValue()).getType();
        }
        if (value instanceof NormalClass) {
            ClassLiteralValue value2 = ((NormalClass) getValue()).getValue();
            ClassId component1 = value2.component1();
            int component2 = value2.component2();
            ClassDescriptor findClassAcrossModuleDependencies = FindClassInModuleKt.findClassAcrossModuleDependencies(moduleDescriptor, component1);
            if (findClassAcrossModuleDependencies != null) {
                KotlinType defaultType = findClassAcrossModuleDependencies.getDefaultType();
                Intrinsics.checkNotNullExpressionValue(defaultType, "descriptor.defaultType");
                defaultType = TypeUtilsKt.replaceArgumentsWithStarProjections(defaultType);
                for (int i = 0; i < component2; i++) {
                    defaultType = moduleDescriptor.getBuiltIns().getArrayType(Variance.INVARIANT, defaultType);
                    Intrinsics.checkNotNullExpressionValue(defaultType, "module.builtIns.getArray…Variance.INVARIANT, type)");
                }
                return defaultType;
            }
            moduleDescriptor = new StringBuilder();
            moduleDescriptor.append("Unresolved type: ");
            moduleDescriptor.append(component1);
            moduleDescriptor.append(" (arrayDimensions=");
            moduleDescriptor.append(component2);
            moduleDescriptor.append(')');
            moduleDescriptor = ErrorUtils.createErrorType(moduleDescriptor.toString());
            Intrinsics.checkNotNullExpressionValue(moduleDescriptor, "ErrorUtils.createErrorTy…sions=$arrayDimensions)\")");
            return moduleDescriptor;
        }
        throw new NoWhenBranchMatchedException();
    }
}
