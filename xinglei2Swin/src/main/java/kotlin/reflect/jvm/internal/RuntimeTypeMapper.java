package kotlin.reflect.jvm.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.JvmFunctionSignature.FakeJavaAnnotationConstructor;
import kotlin.reflect.jvm.internal.JvmFunctionSignature.JavaConstructor;
import kotlin.reflect.jvm.internal.JvmFunctionSignature.JavaMethod;
import kotlin.reflect.jvm.internal.JvmFunctionSignature.KotlinConstructor;
import kotlin.reflect.jvm.internal.JvmFunctionSignature.KotlinFunction;
import kotlin.reflect.jvm.internal.JvmPropertySignature.JavaField;
import kotlin.reflect.jvm.internal.JvmPropertySignature.JavaMethodProperty;
import kotlin.reflect.jvm.internal.JvmPropertySignature.KotlinProperty;
import kotlin.reflect.jvm.internal.JvmPropertySignature.MappedKotlinProperty;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.CloneableClassScope;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaConstructor;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaField;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaMethod;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAbi;
import kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElement;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaElement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Constructor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.JvmPropertySignature;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature.Method;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.GeneratedExtension;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedCallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0012\u0010\u000e\u001a\u00020\u00042\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u0014H\u0002J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u0006\u0012\u0002\b\u00030\u00078BX\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u001c"}, d2 = {"Lkotlin/reflect/jvm/internal/RuntimeTypeMapper;", "", "()V", "JAVA_LANG_VOID", "Lkotlin/reflect/jvm/internal/impl/name/ClassId;", "primitiveType", "Lkotlin/reflect/jvm/internal/impl/builtins/PrimitiveType;", "Ljava/lang/Class;", "getPrimitiveType", "(Ljava/lang/Class;)Lorg/jetbrains/kotlin/builtins/PrimitiveType;", "isKnownBuiltInFunction", "", "descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "mapJvmClassToKotlinClassId", "klass", "mapJvmFunctionSignature", "Lkotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;", "mapName", "", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "mapPropertySignature", "Lkotlin/reflect/jvm/internal/JvmPropertySignature;", "possiblyOverriddenProperty", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "mapSignature", "Lkotlin/reflect/jvm/internal/JvmFunctionSignature;", "possiblySubstitutedFunction", "kotlin-reflection"}, k = 1, mv = {1, 4, 0})
public final class RuntimeTypeMapper {
    public static final RuntimeTypeMapper INSTANCE = new RuntimeTypeMapper();
    private static final ClassId JAVA_LANG_VOID;

    static {
        ClassId topLevel = ClassId.topLevel(new FqName("java.lang.Void"));
        Intrinsics.checkNotNullExpressionValue(topLevel, "ClassId.topLevel(FqName(\"java.lang.Void\"))");
        JAVA_LANG_VOID = topLevel;
    }

    private RuntimeTypeMapper() {
    }

    @NotNull
    public final JvmFunctionSignature mapSignature(@NotNull FunctionDescriptor functionDescriptor) {
        Intrinsics.checkNotNullParameter(functionDescriptor, "possiblySubstitutedFunction");
        CallableMemberDescriptor unwrapFakeOverride = DescriptorUtils.unwrapFakeOverride(functionDescriptor);
        Intrinsics.checkNotNullExpressionValue(unwrapFakeOverride, "DescriptorUtils.unwrapFa…siblySubstitutedFunction)");
        FunctionDescriptor original = ((FunctionDescriptor) unwrapFakeOverride).getOriginal();
        Intrinsics.checkNotNullExpressionValue(original, "DescriptorUtils.unwrapFa…titutedFunction).original");
        if (original instanceof DeserializedCallableMemberDescriptor) {
            DeserializedCallableMemberDescriptor deserializedCallableMemberDescriptor = (DeserializedCallableMemberDescriptor) original;
            MessageLite proto = deserializedCallableMemberDescriptor.getProto();
            if (proto instanceof ProtoBuf$Function) {
                Method jvmMethodSignature = JvmProtoBufUtil.INSTANCE.getJvmMethodSignature((ProtoBuf$Function) proto, deserializedCallableMemberDescriptor.getNameResolver(), deserializedCallableMemberDescriptor.getTypeTable());
                if (jvmMethodSignature != null) {
                    return new KotlinFunction(jvmMethodSignature);
                }
            }
            if (proto instanceof ProtoBuf$Constructor) {
                Method jvmConstructorSignature = JvmProtoBufUtil.INSTANCE.getJvmConstructorSignature((ProtoBuf$Constructor) proto, deserializedCallableMemberDescriptor.getNameResolver(), deserializedCallableMemberDescriptor.getTypeTable());
                if (jvmConstructorSignature != null) {
                    functionDescriptor = functionDescriptor.getContainingDeclaration();
                    Intrinsics.checkNotNullExpressionValue(functionDescriptor, "possiblySubstitutedFunction.containingDeclaration");
                    if (InlineClassesUtilsKt.isInlineClass(functionDescriptor) != null) {
                        functionDescriptor = new KotlinFunction(jvmConstructorSignature);
                    } else {
                        functionDescriptor = new KotlinConstructor(jvmConstructorSignature);
                    }
                    return functionDescriptor;
                }
            }
            return mapJvmFunctionSignature(original);
        }
        FunctionDescriptor functionDescriptor2 = null;
        if ((original instanceof JavaMethodDescriptor) != null) {
            functionDescriptor = ((JavaMethodDescriptor) original).getSource();
            if (!(functionDescriptor instanceof JavaSourceElement)) {
                functionDescriptor = null;
            }
            JavaSourceElement javaSourceElement = (JavaSourceElement) functionDescriptor;
            functionDescriptor = javaSourceElement != null ? javaSourceElement.getJavaElement() : null;
            if (!(functionDescriptor instanceof ReflectJavaMethod)) {
                functionDescriptor = null;
            }
            ReflectJavaMethod reflectJavaMethod = (ReflectJavaMethod) functionDescriptor;
            if (reflectJavaMethod != null) {
                functionDescriptor = reflectJavaMethod.getMember();
                if (functionDescriptor != null) {
                    return new JavaMethod(functionDescriptor);
                }
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Incorrect resolution sequence for Java method ");
            stringBuilder.append(original);
            throw new KotlinReflectionInternalError(stringBuilder.toString());
        }
        String str = " (";
        if ((original instanceof JavaClassConstructorDescriptor) != null) {
            functionDescriptor = ((JavaClassConstructorDescriptor) original).getSource();
            if (!(functionDescriptor instanceof JavaSourceElement)) {
                functionDescriptor = null;
            }
            javaSourceElement = (JavaSourceElement) functionDescriptor;
            if (javaSourceElement != null) {
                functionDescriptor2 = javaSourceElement.getJavaElement();
            }
            if ((functionDescriptor2 instanceof ReflectJavaConstructor) != null) {
                functionDescriptor = new JavaConstructor(((ReflectJavaConstructor) functionDescriptor2).getMember());
            } else {
                if ((functionDescriptor2 instanceof ReflectJavaClass) != null) {
                    ReflectJavaClass reflectJavaClass = (ReflectJavaClass) functionDescriptor2;
                    if (reflectJavaClass.isAnnotationType()) {
                        functionDescriptor = new FakeJavaAnnotationConstructor(reflectJavaClass.getElement());
                    }
                }
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Incorrect resolution sequence for Java constructor ");
                stringBuilder2.append(original);
                stringBuilder2.append(str);
                stringBuilder2.append(functionDescriptor2);
                stringBuilder2.append(')');
                throw new KotlinReflectionInternalError(stringBuilder2.toString());
            }
            return functionDescriptor;
        } else if (isKnownBuiltInFunction(original) != null) {
            return mapJvmFunctionSignature(original);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append("Unknown origin of ");
            stringBuilder.append(original);
            stringBuilder.append(str);
            stringBuilder.append(original.getClass());
            stringBuilder.append(')');
            throw new KotlinReflectionInternalError(stringBuilder.toString());
        }
    }

    @NotNull
    public final JvmPropertySignature mapPropertySignature(@NotNull PropertyDescriptor propertyDescriptor) {
        Intrinsics.checkNotNullParameter(propertyDescriptor, "possiblyOverriddenProperty");
        propertyDescriptor = DescriptorUtils.unwrapFakeOverride(propertyDescriptor);
        Intrinsics.checkNotNullExpressionValue(propertyDescriptor, "DescriptorUtils.unwrapFa…ssiblyOverriddenProperty)");
        PropertyDescriptor original = propertyDescriptor.getOriginal();
        Intrinsics.checkNotNullExpressionValue(original, "DescriptorUtils.unwrapFa…rriddenProperty).original");
        KotlinFunction kotlinFunction = null;
        if ((original instanceof DeserializedPropertyDescriptor) != null) {
            DeserializedPropertyDescriptor deserializedPropertyDescriptor = (DeserializedPropertyDescriptor) original;
            ExtendableMessage proto = deserializedPropertyDescriptor.getProto();
            GeneratedExtension generatedExtension = JvmProtoBuf.propertySignature;
            Intrinsics.checkNotNullExpressionValue(generatedExtension, "JvmProtoBuf.propertySignature");
            JvmPropertySignature jvmPropertySignature = (JvmPropertySignature) ProtoBufUtilKt.getExtensionOrNull(proto, generatedExtension);
            if (jvmPropertySignature != null) {
                return new KotlinProperty(original, proto, jvmPropertySignature, deserializedPropertyDescriptor.getNameResolver(), deserializedPropertyDescriptor.getTypeTable());
            }
        } else if ((original instanceof JavaPropertyDescriptor) != null) {
            JvmPropertySignature javaField;
            propertyDescriptor = ((JavaPropertyDescriptor) original).getSource();
            if (!(propertyDescriptor instanceof JavaSourceElement)) {
                propertyDescriptor = null;
            }
            JavaSourceElement javaSourceElement = (JavaSourceElement) propertyDescriptor;
            propertyDescriptor = javaSourceElement != null ? javaSourceElement.getJavaElement() : null;
            if (propertyDescriptor instanceof ReflectJavaField) {
                javaField = new JavaField(((ReflectJavaField) propertyDescriptor).getMember());
            } else if (propertyDescriptor instanceof ReflectJavaMethod) {
                java.lang.reflect.Method member;
                propertyDescriptor = ((ReflectJavaMethod) propertyDescriptor).getMember();
                DeclarationDescriptorWithSource setter = original.getSetter();
                SourceElement source = setter != null ? setter.getSource() : null;
                if (!(source instanceof JavaSourceElement)) {
                    source = null;
                }
                JavaSourceElement javaSourceElement2 = (JavaSourceElement) source;
                JavaElement javaElement = javaSourceElement2 != null ? javaSourceElement2.getJavaElement() : null;
                if (!(javaElement instanceof ReflectJavaMethod)) {
                    javaElement = null;
                }
                ReflectJavaMethod reflectJavaMethod = (ReflectJavaMethod) javaElement;
                if (reflectJavaMethod != null) {
                    member = reflectJavaMethod.getMember();
                }
                javaField = new JavaMethodProperty(propertyDescriptor, member);
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Incorrect resolution sequence for Java field ");
                stringBuilder.append(original);
                stringBuilder.append(" (source = ");
                stringBuilder.append(propertyDescriptor);
                stringBuilder.append(')');
                throw new KotlinReflectionInternalError(stringBuilder.toString());
            }
            return javaField;
        }
        propertyDescriptor = original.getGetter();
        Intrinsics.checkNotNull(propertyDescriptor);
        propertyDescriptor = mapJvmFunctionSignature(propertyDescriptor);
        FunctionDescriptor setter2 = original.getSetter();
        if (setter2 != null) {
            kotlinFunction = mapJvmFunctionSignature(setter2);
        }
        return new MappedKotlinProperty(propertyDescriptor, kotlinFunction);
    }

    private final boolean isKnownBuiltInFunction(FunctionDescriptor functionDescriptor) {
        if (!DescriptorFactory.isEnumValueOfMethod(functionDescriptor)) {
            if (!DescriptorFactory.isEnumValuesMethod(functionDescriptor)) {
                if (!Intrinsics.areEqual(functionDescriptor.getName(), CloneableClassScope.Companion.getCLONE_NAME()) || functionDescriptor.getValueParameters().isEmpty() == null) {
                    return null;
                }
                return true;
            }
        }
        return true;
    }

    private final KotlinFunction mapJvmFunctionSignature(FunctionDescriptor functionDescriptor) {
        return new KotlinFunction(new Method(mapName(functionDescriptor), MethodSignatureMappingKt.computeJvmDescriptor$default(functionDescriptor, false, false, 1, null)));
    }

    private final String mapName(CallableMemberDescriptor callableMemberDescriptor) {
        String jvmMethodNameIfSpecial = SpecialBuiltinMembers.getJvmMethodNameIfSpecial(callableMemberDescriptor);
        if (jvmMethodNameIfSpecial == null) {
            if (callableMemberDescriptor instanceof PropertyGetterDescriptor) {
                callableMemberDescriptor = JvmAbi.getterName(DescriptorUtilsKt.getPropertyIfAccessor(callableMemberDescriptor).getName().asString());
            } else if (callableMemberDescriptor instanceof PropertySetterDescriptor) {
                callableMemberDescriptor = JvmAbi.setterName(DescriptorUtilsKt.getPropertyIfAccessor(callableMemberDescriptor).getName().asString());
            } else {
                callableMemberDescriptor = callableMemberDescriptor.getName().asString();
            }
            jvmMethodNameIfSpecial = callableMemberDescriptor;
            Intrinsics.checkNotNullExpressionValue(jvmMethodNameIfSpecial, "when (descriptor) {\n    …name.asString()\n        }");
        }
        return jvmMethodNameIfSpecial;
    }

    @NotNull
    public final ClassId mapJvmClassToKotlinClassId(@NotNull Class<?> cls) {
        Intrinsics.checkNotNullParameter(cls, "klass");
        if (cls.isArray()) {
            cls = getPrimitiveType(cls.getComponentType());
            if (cls != null) {
                return new ClassId(KotlinBuiltIns.BUILT_INS_PACKAGE_FQ_NAME, cls.getArrayTypeName());
            }
            cls = ClassId.topLevel(KotlinBuiltIns.FQ_NAMES.array.toSafe());
            Intrinsics.checkNotNullExpressionValue(cls, "ClassId.topLevel(KotlinB….FQ_NAMES.array.toSafe())");
            return cls;
        } else if (Intrinsics.areEqual((Object) cls, Void.TYPE)) {
            return JAVA_LANG_VOID;
        } else {
            PrimitiveType primitiveType = getPrimitiveType(cls);
            if (primitiveType != null) {
                return new ClassId(KotlinBuiltIns.BUILT_INS_PACKAGE_FQ_NAME, primitiveType.getTypeName());
            }
            cls = ReflectClassUtilKt.getClassId(cls);
            if (!cls.isLocal()) {
                JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.INSTANCE;
                FqName asSingleFqName = cls.asSingleFqName();
                Intrinsics.checkNotNullExpressionValue(asSingleFqName, "classId.asSingleFqName()");
                ClassId mapJavaToKotlin = javaToKotlinClassMap.mapJavaToKotlin(asSingleFqName);
                if (mapJavaToKotlin != null) {
                    return mapJavaToKotlin;
                }
            }
            return cls;
        }
    }

    private final PrimitiveType getPrimitiveType(Class<?> cls) {
        if (!cls.isPrimitive()) {
            return null;
        }
        cls = JvmPrimitiveType.get(cls.getSimpleName());
        Intrinsics.checkNotNullExpressionValue(cls, "JvmPrimitiveType.get(simpleName)");
        return cls.getPrimitiveType();
    }
}
