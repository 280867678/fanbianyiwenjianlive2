package kotlin.reflect.jvm.internal;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin._Assertions;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.JvmPropertySignature.JavaField;
import kotlin.reflect.jvm.internal.JvmPropertySignature.JavaMethodProperty;
import kotlin.reflect.jvm.internal.JvmPropertySignature.KotlinProperty;
import kotlin.reflect.jvm.internal.JvmPropertySignature.MappedKotlinProperty;
import kotlin.reflect.jvm.internal.KPropertyImpl.Accessor;
import kotlin.reflect.jvm.internal.calls.Caller;
import kotlin.reflect.jvm.internal.calls.CallerImpl.Method.BoundInstance;
import kotlin.reflect.jvm.internal.calls.CallerImpl.Method.BoundJvmStaticInObject;
import kotlin.reflect.jvm.internal.calls.CallerImpl.Method.BoundStatic;
import kotlin.reflect.jvm.internal.calls.CallerImpl.Method.Instance;
import kotlin.reflect.jvm.internal.calls.CallerImpl.Method.JvmStaticInObject;
import kotlin.reflect.jvm.internal.calls.CallerImpl.Method.Static;
import kotlin.reflect.jvm.internal.calls.InlineClassAwareCallerKt;
import kotlin.reflect.jvm.internal.calls.InternalUnderlyingValOfInlineClass.Bound;
import kotlin.reflect.jvm.internal.calls.InternalUnderlyingValOfInlineClass.Unbound;
import kotlin.reflect.jvm.internal.calls.ThrowingCaller;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.JvmPropertySignature;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0006*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\f\u0010\t\u001a\u00020\b*\u00020\nH\u0002\"\"\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00028@X\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u000b"}, d2 = {"boundReceiver", "", "Lkotlin/reflect/jvm/internal/KPropertyImpl$Accessor;", "getBoundReceiver", "(Lkotlin/reflect/jvm/internal/KPropertyImpl$Accessor;)Ljava/lang/Object;", "computeCallerForAccessor", "Lkotlin/reflect/jvm/internal/calls/Caller;", "isGetter", "", "isJvmFieldPropertyInCompanionObject", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "kotlin-reflection"}, k = 2, mv = {1, 4, 0})
public final class KPropertyImplKt {
    @Nullable
    public static final Object getBoundReceiver(@NotNull Accessor<?, ?> accessor) {
        Intrinsics.checkNotNullParameter(accessor, "$this$boundReceiver");
        return accessor.getProperty().getBoundReceiver();
    }

    private static final Caller<?> computeCallerForAccessor(Accessor<?, ?> accessor, boolean z) {
        if (KDeclarationContainerImpl.Companion.getLOCAL_PROPERTY_SIGNATURE$kotlin_reflection().matches(accessor.getProperty().getSignature())) {
            return ThrowingCaller.INSTANCE;
        }
        Caller boundJvmStaticInObject;
        KPropertyImplKt$computeCallerForAccessor$1 kPropertyImplKt$computeCallerForAccessor$1 = new KPropertyImplKt$computeCallerForAccessor$1(accessor);
        KPropertyImplKt$computeCallerForAccessor$3 kPropertyImplKt$computeCallerForAccessor$3 = new KPropertyImplKt$computeCallerForAccessor$3(accessor, z, new KPropertyImplKt$computeCallerForAccessor$2(accessor), kPropertyImplKt$computeCallerForAccessor$1);
        JvmPropertySignature mapPropertySignature = RuntimeTypeMapper.INSTANCE.mapPropertySignature(accessor.getProperty().getDescriptor());
        StringBuilder stringBuilder;
        if (mapPropertySignature instanceof KotlinProperty) {
            Field javaField;
            KotlinProperty kotlinProperty = (KotlinProperty) mapPropertySignature;
            JvmPropertySignature signature = kotlinProperty.getSignature();
            if (z) {
                if (signature.hasGetter()) {
                    z = signature.getGetter();
                    z = z ? accessor.getProperty().getContainer().findMethodBySignature(kotlinProperty.getNameResolver().getString(z.getName()), kotlinProperty.getNameResolver().getString(z.getDesc())) : false;
                    if (!z) {
                        if (Modifier.isStatic(z.getModifiers())) {
                            if (kPropertyImplKt$computeCallerForAccessor$1.invoke()) {
                                if (accessor.isBound()) {
                                    boundJvmStaticInObject = new BoundJvmStaticInObject(z);
                                } else {
                                    boundJvmStaticInObject = new JvmStaticInObject(z);
                                }
                            } else if (accessor.isBound()) {
                                boundJvmStaticInObject = new BoundStatic(z, getBoundReceiver(accessor));
                            } else {
                                boundJvmStaticInObject = new Static(z);
                            }
                        } else if (accessor.isBound()) {
                            boundJvmStaticInObject = new BoundInstance(z, getBoundReceiver(accessor));
                        } else {
                            boundJvmStaticInObject = new Instance(z);
                        }
                    } else if (InlineClassesUtilsKt.isUnderlyingPropertyOfInlineClass(accessor.getProperty().getDescriptor()) || !Intrinsics.areEqual(accessor.getProperty().getDescriptor().getVisibility(), Visibilities.INTERNAL)) {
                        javaField = accessor.getProperty().getJavaField();
                        if (javaField == true) {
                            boundJvmStaticInObject = kPropertyImplKt$computeCallerForAccessor$3.invoke(javaField);
                        } else {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("No accessors or field is found for property ");
                            stringBuilder.append(accessor.getProperty());
                            throw new KotlinReflectionInternalError(stringBuilder.toString());
                        }
                    } else {
                        z = InlineClassAwareCallerKt.toInlineClass(accessor.getProperty().getDescriptor().getContainingDeclaration());
                        if (z) {
                            z = InlineClassAwareCallerKt.getUnboxMethod(z, accessor.getProperty().getDescriptor());
                            if (z) {
                                if (accessor.isBound()) {
                                    boundJvmStaticInObject = new Bound(z, getBoundReceiver(accessor));
                                } else {
                                    boundJvmStaticInObject = new Unbound(z);
                                }
                            }
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Underlying property of inline class ");
                        stringBuilder.append(accessor.getProperty());
                        stringBuilder.append(" should have a field");
                        throw new KotlinReflectionInternalError(stringBuilder.toString());
                    }
                }
            } else if (signature.hasSetter()) {
                z = signature.getSetter();
                if (z) {
                }
                if (!z) {
                    if (InlineClassesUtilsKt.isUnderlyingPropertyOfInlineClass(accessor.getProperty().getDescriptor())) {
                    }
                    javaField = accessor.getProperty().getJavaField();
                    if (javaField == true) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("No accessors or field is found for property ");
                        stringBuilder.append(accessor.getProperty());
                        throw new KotlinReflectionInternalError(stringBuilder.toString());
                    }
                    boundJvmStaticInObject = kPropertyImplKt$computeCallerForAccessor$3.invoke(javaField);
                } else if (Modifier.isStatic(z.getModifiers())) {
                    if (kPropertyImplKt$computeCallerForAccessor$1.invoke()) {
                        if (accessor.isBound()) {
                            boundJvmStaticInObject = new Static(z);
                        } else {
                            boundJvmStaticInObject = new BoundStatic(z, getBoundReceiver(accessor));
                        }
                    } else if (accessor.isBound()) {
                        boundJvmStaticInObject = new JvmStaticInObject(z);
                    } else {
                        boundJvmStaticInObject = new BoundJvmStaticInObject(z);
                    }
                } else if (accessor.isBound()) {
                    boundJvmStaticInObject = new Instance(z);
                } else {
                    boundJvmStaticInObject = new BoundInstance(z, getBoundReceiver(accessor));
                }
            }
            z = false;
            if (z) {
            }
            if (!z) {
                if (InlineClassesUtilsKt.isUnderlyingPropertyOfInlineClass(accessor.getProperty().getDescriptor())) {
                }
                javaField = accessor.getProperty().getJavaField();
                if (javaField == true) {
                    boundJvmStaticInObject = kPropertyImplKt$computeCallerForAccessor$3.invoke(javaField);
                } else {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("No accessors or field is found for property ");
                    stringBuilder.append(accessor.getProperty());
                    throw new KotlinReflectionInternalError(stringBuilder.toString());
                }
            } else if (Modifier.isStatic(z.getModifiers())) {
                if (accessor.isBound()) {
                    boundJvmStaticInObject = new BoundInstance(z, getBoundReceiver(accessor));
                } else {
                    boundJvmStaticInObject = new Instance(z);
                }
            } else if (kPropertyImplKt$computeCallerForAccessor$1.invoke()) {
                if (accessor.isBound()) {
                    boundJvmStaticInObject = new BoundJvmStaticInObject(z);
                } else {
                    boundJvmStaticInObject = new JvmStaticInObject(z);
                }
            } else if (accessor.isBound()) {
                boundJvmStaticInObject = new BoundStatic(z, getBoundReceiver(accessor));
            } else {
                boundJvmStaticInObject = new Static(z);
            }
        } else if (mapPropertySignature instanceof JavaField) {
            boundJvmStaticInObject = kPropertyImplKt$computeCallerForAccessor$3.invoke(((JavaField) mapPropertySignature).getField());
        } else if (mapPropertySignature instanceof JavaMethodProperty) {
            if (z) {
                z = ((JavaMethodProperty) mapPropertySignature).getGetterMethod();
            } else {
                JavaMethodProperty javaMethodProperty = (JavaMethodProperty) mapPropertySignature;
                z = javaMethodProperty.getSetterMethod();
                if (!z) {
                    z = new StringBuilder();
                    z.append("No source found for setter of Java method property: ");
                    z.append(javaMethodProperty.getGetterMethod());
                    throw new KotlinReflectionInternalError(z.toString());
                }
            }
            if (accessor.isBound()) {
                boundJvmStaticInObject = new BoundInstance(z, getBoundReceiver(accessor));
            } else {
                boundJvmStaticInObject = new Instance(z);
            }
        } else if (mapPropertySignature instanceof MappedKotlinProperty) {
            if (z) {
                z = ((MappedKotlinProperty) mapPropertySignature).getGetterSignature();
            } else {
                z = ((MappedKotlinProperty) mapPropertySignature).getSetterSignature();
                if (!z) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("No setter found for property ");
                    stringBuilder.append(accessor.getProperty());
                    throw new KotlinReflectionInternalError(stringBuilder.toString());
                }
            }
            z = accessor.getProperty().getContainer().findMethodBySignature(z.getMethodName(), z.getMethodDesc());
            if (z) {
                Caller<?> boundInstance;
                int isStatic = Modifier.isStatic(z.getModifiers()) ^ 1;
                if (_Assertions.ENABLED) {
                    if (isStatic == 0) {
                        z = new StringBuilder();
                        z.append("Mapped property cannot have a static accessor: ");
                        z.append(accessor.getProperty());
                        throw new AssertionError(z.toString());
                    }
                }
                if (accessor.isBound()) {
                    boundInstance = new BoundInstance(z, getBoundReceiver(accessor));
                } else {
                    boundInstance = new Instance(z);
                }
                return boundInstance;
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append("No accessor found for property ");
            stringBuilder.append(accessor.getProperty());
            throw new KotlinReflectionInternalError(stringBuilder.toString());
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return InlineClassAwareCallerKt.createInlineClassAwareCallerIfNeeded$default(boundJvmStaticInObject, accessor.getDescriptor(), false, 2, null);
    }

    private static final boolean isJvmFieldPropertyInCompanionObject(PropertyDescriptor propertyDescriptor) {
        DeclarationDescriptor containingDeclaration = propertyDescriptor.getContainingDeclaration();
        Intrinsics.checkNotNullExpressionValue(containingDeclaration, "containingDeclaration");
        if (!DescriptorUtils.isCompanionObject(containingDeclaration)) {
            return false;
        }
        containingDeclaration = containingDeclaration.getContainingDeclaration();
        boolean z = true;
        if (DescriptorUtils.isInterface(containingDeclaration) || DescriptorUtils.isAnnotationClass(containingDeclaration)) {
            if (!(propertyDescriptor instanceof DeserializedPropertyDescriptor) || JvmProtoBufUtil.isMovedFromInterfaceCompanion(((DeserializedPropertyDescriptor) propertyDescriptor).getProto()) == null) {
                z = false;
            }
        }
        return z;
    }
}
