package kotlin.reflect.jvm.internal.impl.builtins.functions;

import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;

public final class FunctionInvokeDescriptor$Factory {
    private FunctionInvokeDescriptor$Factory() {
    }

    @NotNull
    public final FunctionInvokeDescriptor create(@NotNull FunctionClassDescriptor functionClassDescriptor, boolean z) {
        Intrinsics.checkNotNullParameter(functionClassDescriptor, "functionClass");
        List declaredTypeParameters = functionClassDescriptor.getDeclaredTypeParameters();
        FunctionDescriptorImpl functionInvokeDescriptor = new FunctionInvokeDescriptor(functionClassDescriptor, null, CallableMemberDescriptor$Kind.DECLARATION, z, null);
        ReceiverParameterDescriptor thisAsReceiverParameter = functionClassDescriptor.getThisAsReceiverParameter();
        List emptyList = CollectionsKt__CollectionsKt.emptyList();
        functionClassDescriptor = new ArrayList();
        for (Object next : declaredTypeParameters) {
            if ((((TypeParameterDescriptor) next).getVariance() == Variance.IN_VARIANCE ? 1 : null) == null) {
                break;
            }
            functionClassDescriptor.add(next);
        }
        FunctionClassDescriptor<IndexedValue> withIndex = CollectionsKt___CollectionsKt.withIndex(functionClassDescriptor);
        Object arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(withIndex, true));
        for (IndexedValue indexedValue : withIndex) {
            arrayList.add(FunctionInvokeDescriptor.Factory.createValueParameter(functionInvokeDescriptor, indexedValue.getIndex(), (TypeParameterDescriptor) indexedValue.getValue()));
        }
        functionInvokeDescriptor.initialize(null, thisAsReceiverParameter, emptyList, arrayList, ((TypeParameterDescriptor) CollectionsKt___CollectionsKt.last(declaredTypeParameters)).getDefaultType(), Modality.ABSTRACT, Visibilities.PUBLIC);
        functionInvokeDescriptor.setHasSynthesizedParameterNames(true);
        return functionInvokeDescriptor;
    }

    private final ValueParameterDescriptor createValueParameter(FunctionInvokeDescriptor functionInvokeDescriptor, int i, TypeParameterDescriptor typeParameterDescriptor) {
        Annotations empty;
        Name identifier;
        KotlinType defaultType;
        SourceElement sourceElement;
        String asString = typeParameterDescriptor.getName().asString();
        Intrinsics.checkNotNullExpressionValue(asString, "typeParameter.name.asString()");
        int hashCode = asString.hashCode();
        if (hashCode != 69) {
            if (hashCode == 84) {
                if (asString.equals(ExifInterface.GPS_DIRECTION_TRUE)) {
                    asString = "instance";
                    empty = Annotations.Companion.getEMPTY();
                    identifier = Name.identifier(asString);
                    Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(name)");
                    defaultType = typeParameterDescriptor.getDefaultType();
                    Intrinsics.checkNotNullExpressionValue(defaultType, "typeParameter.defaultType");
                    sourceElement = SourceElement.NO_SOURCE;
                    Intrinsics.checkNotNullExpressionValue(sourceElement, "SourceElement.NO_SOURCE");
                    return new ValueParameterDescriptorImpl(functionInvokeDescriptor, null, i, empty, identifier, defaultType, false, false, false, null, sourceElement);
                }
            }
        } else if (asString.equals(ExifInterface.LONGITUDE_EAST)) {
            asString = "receiver";
            empty = Annotations.Companion.getEMPTY();
            identifier = Name.identifier(asString);
            Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(name)");
            defaultType = typeParameterDescriptor.getDefaultType();
            Intrinsics.checkNotNullExpressionValue(defaultType, "typeParameter.defaultType");
            sourceElement = SourceElement.NO_SOURCE;
            Intrinsics.checkNotNullExpressionValue(sourceElement, "SourceElement.NO_SOURCE");
            return new ValueParameterDescriptorImpl(functionInvokeDescriptor, null, i, empty, identifier, defaultType, false, false, false, null, sourceElement);
        }
        if (asString != null) {
            asString = asString.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(asString, "(this as java.lang.String).toLowerCase()");
            empty = Annotations.Companion.getEMPTY();
            identifier = Name.identifier(asString);
            Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(name)");
            defaultType = typeParameterDescriptor.getDefaultType();
            Intrinsics.checkNotNullExpressionValue(defaultType, "typeParameter.defaultType");
            sourceElement = SourceElement.NO_SOURCE;
            Intrinsics.checkNotNullExpressionValue(sourceElement, "SourceElement.NO_SOURCE");
            return new ValueParameterDescriptorImpl(functionInvokeDescriptor, null, i, empty, identifier, defaultType, false, false, false, null, sourceElement);
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }
}
