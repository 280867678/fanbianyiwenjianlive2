package kotlin.reflect.jvm.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KParameter.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\nJ\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0014J\u001a\u0010\u0015\u001a\u00020\u0016*\u00060\u0017j\u0002`\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002J\u0018\u0010\u001b\u001a\u00020\u0016*\u00060\u0017j\u0002`\u00182\u0006\u0010\u001c\u001a\u00020\bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lkotlin/reflect/jvm/internal/ReflectionObjectRenderer;", "", "()V", "renderer", "Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRenderer;", "renderCallable", "", "descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;", "renderFunction", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "renderLambda", "invoke", "renderParameter", "parameter", "Lkotlin/reflect/jvm/internal/KParameterImpl;", "renderProperty", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "renderType", "type", "Lkotlin/reflect/jvm/internal/impl/types/KotlinType;", "appendReceiverType", "", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "receiver", "Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;", "appendReceivers", "callable", "kotlin-reflection"}, k = 1, mv = {1, 4, 0})
public final class ReflectionObjectRenderer {
    public static final ReflectionObjectRenderer INSTANCE = new ReflectionObjectRenderer();
    private static final DescriptorRenderer renderer = DescriptorRenderer.FQ_NAMES_IN_TYPES;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = new int[Kind.values().length];

        static {
            $EnumSwitchMapping$0[Kind.EXTENSION_RECEIVER.ordinal()] = 1;
            $EnumSwitchMapping$0[Kind.INSTANCE.ordinal()] = 2;
            $EnumSwitchMapping$0[Kind.VALUE.ordinal()] = 3;
        }
    }

    private ReflectionObjectRenderer() {
    }

    private final void appendReceiverType(StringBuilder stringBuilder, ReceiverParameterDescriptor receiverParameterDescriptor) {
        if (receiverParameterDescriptor != null) {
            receiverParameterDescriptor = receiverParameterDescriptor.getType();
            Intrinsics.checkNotNullExpressionValue(receiverParameterDescriptor, "receiver.type");
            stringBuilder.append(renderType(receiverParameterDescriptor));
            stringBuilder.append(".");
        }
    }

    private final void appendReceivers(StringBuilder stringBuilder, CallableDescriptor callableDescriptor) {
        ReceiverParameterDescriptor instanceReceiverParameter = UtilKt.getInstanceReceiverParameter(callableDescriptor);
        callableDescriptor = callableDescriptor.getExtensionReceiverParameter();
        appendReceiverType(stringBuilder, instanceReceiverParameter);
        Object obj = (instanceReceiverParameter == null || callableDescriptor == null) ? null : 1;
        if (obj != null) {
            stringBuilder.append("(");
        }
        appendReceiverType(stringBuilder, callableDescriptor);
        if (obj != null) {
            stringBuilder.append(")");
        }
    }

    private final String renderCallable(CallableDescriptor callableDescriptor) {
        if (callableDescriptor instanceof PropertyDescriptor) {
            return renderProperty((PropertyDescriptor) callableDescriptor);
        }
        if (callableDescriptor instanceof FunctionDescriptor) {
            return renderFunction((FunctionDescriptor) callableDescriptor);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Illegal callable: ");
        stringBuilder.append(callableDescriptor);
        throw new IllegalStateException(stringBuilder.toString().toString());
    }

    @NotNull
    public final String renderProperty(@NotNull PropertyDescriptor propertyDescriptor) {
        Intrinsics.checkNotNullParameter(propertyDescriptor, "descriptor");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(propertyDescriptor.isVar() ? "var " : "val ");
        INSTANCE.appendReceivers(stringBuilder, propertyDescriptor);
        DescriptorRenderer descriptorRenderer = renderer;
        Name name = propertyDescriptor.getName();
        Intrinsics.checkNotNullExpressionValue(name, "descriptor.name");
        stringBuilder.append(descriptorRenderer.renderName(name, true));
        stringBuilder.append(": ");
        ReflectionObjectRenderer reflectionObjectRenderer = INSTANCE;
        propertyDescriptor = propertyDescriptor.getType();
        Intrinsics.checkNotNullExpressionValue(propertyDescriptor, "descriptor.type");
        stringBuilder.append(reflectionObjectRenderer.renderType(propertyDescriptor));
        propertyDescriptor = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(propertyDescriptor, "StringBuilder().apply(builderAction).toString()");
        return propertyDescriptor;
    }

    @NotNull
    public final String renderFunction(@NotNull FunctionDescriptor functionDescriptor) {
        Intrinsics.checkNotNullParameter(functionDescriptor, "descriptor");
        Appendable stringBuilder = new StringBuilder();
        stringBuilder.append("fun ");
        INSTANCE.appendReceivers(stringBuilder, functionDescriptor);
        DescriptorRenderer descriptorRenderer = renderer;
        Name name = functionDescriptor.getName();
        Intrinsics.checkNotNullExpressionValue(name, "descriptor.name");
        stringBuilder.append(descriptorRenderer.renderName(name, true));
        Iterable valueParameters = functionDescriptor.getValueParameters();
        Intrinsics.checkNotNullExpressionValue(valueParameters, "descriptor.valueParameters");
        Appendable appendable = stringBuilder;
        CollectionsKt___CollectionsKt.joinTo$default(valueParameters, appendable, ", ", "(", ")", 0, null, ReflectionObjectRenderer$renderFunction$1$1.INSTANCE, 48, null);
        stringBuilder.append(": ");
        ReflectionObjectRenderer reflectionObjectRenderer = INSTANCE;
        functionDescriptor = functionDescriptor.getReturnType();
        Intrinsics.checkNotNull(functionDescriptor);
        Intrinsics.checkNotNullExpressionValue(functionDescriptor, "descriptor.returnType!!");
        stringBuilder.append(reflectionObjectRenderer.renderType(functionDescriptor));
        functionDescriptor = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(functionDescriptor, "StringBuilder().apply(builderAction).toString()");
        return functionDescriptor;
    }

    @NotNull
    public final String renderLambda(@NotNull FunctionDescriptor functionDescriptor) {
        Intrinsics.checkNotNullParameter(functionDescriptor, "invoke");
        Appendable stringBuilder = new StringBuilder();
        INSTANCE.appendReceivers(stringBuilder, functionDescriptor);
        Iterable valueParameters = functionDescriptor.getValueParameters();
        Intrinsics.checkNotNullExpressionValue(valueParameters, "invoke.valueParameters");
        Appendable appendable = stringBuilder;
        CollectionsKt___CollectionsKt.joinTo$default(valueParameters, appendable, ", ", "(", ")", 0, null, ReflectionObjectRenderer$renderLambda$1$1.INSTANCE, 48, null);
        stringBuilder.append(" -> ");
        ReflectionObjectRenderer reflectionObjectRenderer = INSTANCE;
        functionDescriptor = functionDescriptor.getReturnType();
        Intrinsics.checkNotNull(functionDescriptor);
        Intrinsics.checkNotNullExpressionValue(functionDescriptor, "invoke.returnType!!");
        stringBuilder.append(reflectionObjectRenderer.renderType(functionDescriptor));
        functionDescriptor = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(functionDescriptor, "StringBuilder().apply(builderAction).toString()");
        return functionDescriptor;
    }

    @NotNull
    public final String renderParameter(@NotNull KParameterImpl kParameterImpl) {
        Intrinsics.checkNotNullParameter(kParameterImpl, "parameter");
        StringBuilder stringBuilder = new StringBuilder();
        int i = WhenMappings.$EnumSwitchMapping$0[kParameterImpl.getKind().ordinal()];
        if (i == 1) {
            stringBuilder.append("extension receiver parameter");
        } else if (i == 2) {
            stringBuilder.append("instance parameter");
        } else if (i == 3) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("parameter #");
            stringBuilder2.append(kParameterImpl.getIndex());
            stringBuilder2.append(' ');
            stringBuilder2.append(kParameterImpl.getName());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(" of ");
        stringBuilder.append(INSTANCE.renderCallable(kParameterImpl.getCallable().getDescriptor()));
        kParameterImpl = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(kParameterImpl, "StringBuilder().apply(builderAction).toString()");
        return kParameterImpl;
    }

    @NotNull
    public final String renderType(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "type");
        return renderer.renderType(kotlinType);
    }
}
