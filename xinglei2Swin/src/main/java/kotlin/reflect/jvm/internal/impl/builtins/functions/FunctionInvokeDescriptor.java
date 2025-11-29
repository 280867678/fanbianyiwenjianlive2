package kotlin.reflect.jvm.internal.impl.builtins.functions;

import com.slzhibo.library.utils.LogConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin._Assertions;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl$CopyConfiguration;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.util.OperatorNameConventions;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FunctionInvokeDescriptor extends SimpleFunctionDescriptorImpl {
    public static final FunctionInvokeDescriptor$Factory Factory = new FunctionInvokeDescriptor$Factory(null);

    public boolean isExternal() {
        return false;
    }

    public boolean isInline() {
        return false;
    }

    public boolean isTailrec() {
        return false;
    }

    private FunctionInvokeDescriptor(DeclarationDescriptor declarationDescriptor, FunctionInvokeDescriptor functionInvokeDescriptor, CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, boolean z) {
        super(declarationDescriptor, functionInvokeDescriptor, Annotations.Companion.getEMPTY(), OperatorNameConventions.INVOKE, callableMemberDescriptor$Kind, SourceElement.NO_SOURCE);
        setOperator(true);
        setSuspend(z);
        setHasStableParameterNames(null);
    }

    @Nullable
    protected FunctionDescriptor doSubstitute(@NotNull FunctionDescriptorImpl$CopyConfiguration functionDescriptorImpl$CopyConfiguration) {
        Intrinsics.checkNotNullParameter(functionDescriptorImpl$CopyConfiguration, "configuration");
        FunctionInvokeDescriptor functionInvokeDescriptor = (FunctionInvokeDescriptor) super.doSubstitute(functionDescriptorImpl$CopyConfiguration);
        if (functionInvokeDescriptor == null) {
            return null;
        }
        Iterable<ValueParameterDescriptor> valueParameters = functionInvokeDescriptor.getValueParameters();
        String str = "substituted.valueParameters";
        Intrinsics.checkNotNullExpressionValue(valueParameters, str);
        String str2 = "it.type";
        String str3 = "it";
        Object obj = 1;
        if (!(valueParameters instanceof Collection) || !valueParameters.isEmpty()) {
            for (ValueParameterDescriptor valueParameterDescriptor : valueParameters) {
                KotlinType type;
                Object obj2;
                Intrinsics.checkNotNullExpressionValue(valueParameterDescriptor, str3);
                type = valueParameterDescriptor.getType();
                Intrinsics.checkNotNullExpressionValue(type, str2);
                if (FunctionTypesKt.extractParameterNameFromFunctionTypeArgument(type) != null) {
                    obj2 = 1;
                    continue;
                } else {
                    obj2 = null;
                    continue;
                }
                if (obj2 != null) {
                    obj = null;
                    break;
                }
            }
        }
        if (obj != null) {
            return functionInvokeDescriptor;
        }
        valueParameters = functionInvokeDescriptor.getValueParameters();
        Intrinsics.checkNotNullExpressionValue(valueParameters, str);
        Object arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(valueParameters, 10));
        for (ValueParameterDescriptor valueParameterDescriptor2 : valueParameters) {
            Intrinsics.checkNotNullExpressionValue(valueParameterDescriptor2, str3);
            type = valueParameterDescriptor2.getType();
            Intrinsics.checkNotNullExpressionValue(type, str2);
            arrayList.add(FunctionTypesKt.extractParameterNameFromFunctionTypeArgument(type));
        }
        return functionInvokeDescriptor.replaceParameterNames(arrayList);
    }

    @NotNull
    protected FunctionDescriptorImpl createSubstitutedCopy(@NotNull DeclarationDescriptor declarationDescriptor, @Nullable FunctionDescriptor functionDescriptor, @NotNull CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, @Nullable Name name, @NotNull Annotations annotations, @NotNull SourceElement sourceElement) {
        Intrinsics.checkNotNullParameter(declarationDescriptor, "newOwner");
        Intrinsics.checkNotNullParameter(callableMemberDescriptor$Kind, "kind");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(sourceElement, LogConstants.ENTER_SOURCE);
        return new FunctionInvokeDescriptor(declarationDescriptor, (FunctionInvokeDescriptor) functionDescriptor, callableMemberDescriptor$Kind, isSuspend());
    }

    private final FunctionDescriptor replaceParameterNames(List<Name> list) {
        Object obj;
        Iterable<ValueParameterDescriptor> valueParameters;
        Object arrayList;
        Name name;
        int i;
        Name name2;
        FunctionDescriptorImpl$CopyConfiguration newCopyBuilder;
        int size = getValueParameters().size() - list.size();
        boolean z = false;
        if (size != 0) {
            if (size != 1) {
                obj = null;
                if (_Assertions.ENABLED) {
                    if (obj != null) {
                        throw new AssertionError("Assertion failed");
                    }
                }
                valueParameters = getValueParameters();
                Intrinsics.checkNotNullExpressionValue(valueParameters, "valueParameters");
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(valueParameters, 10));
                for (ValueParameterDescriptor valueParameterDescriptor : valueParameters) {
                    Intrinsics.checkNotNullExpressionValue(valueParameterDescriptor, "it");
                    name = valueParameterDescriptor.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "it.name");
                    int index = valueParameterDescriptor.getIndex();
                    i = index - size;
                    if (i >= 0) {
                        name2 = (Name) list.get(i);
                        if (name2 != null) {
                            name = name2;
                        }
                    }
                    arrayList.add(valueParameterDescriptor.copy(this, name, index));
                }
                newCopyBuilder = newCopyBuilder(TypeSubstitutor.EMPTY);
                if ((list instanceof Collection) || !list.isEmpty()) {
                    for (Name name3 : list) {
                        if (name3 != null) {
                            obj = 1;
                            continue;
                        } else {
                            obj = null;
                            continue;
                        }
                        if (obj != null) {
                            z = true;
                            break;
                        }
                    }
                }
                list = newCopyBuilder.setHasSynthesizedParameterNames(z).setValueParameters(arrayList).setOriginal(getOriginal());
                Intrinsics.checkNotNullExpressionValue(list, "newCopyBuilder(TypeSubst…   .setOriginal(original)");
                list = super.doSubstitute(list);
                Intrinsics.checkNotNull(list);
                return list;
            }
        }
        obj = 1;
        if (_Assertions.ENABLED) {
            if (obj != null) {
                throw new AssertionError("Assertion failed");
            }
        }
        valueParameters = getValueParameters();
        Intrinsics.checkNotNullExpressionValue(valueParameters, "valueParameters");
        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(valueParameters, 10));
        for (ValueParameterDescriptor valueParameterDescriptor2 : valueParameters) {
            Intrinsics.checkNotNullExpressionValue(valueParameterDescriptor2, "it");
            name = valueParameterDescriptor2.getName();
            Intrinsics.checkNotNullExpressionValue(name, "it.name");
            int index2 = valueParameterDescriptor2.getIndex();
            i = index2 - size;
            if (i >= 0) {
                name2 = (Name) list.get(i);
                if (name2 != null) {
                    name = name2;
                }
            }
            arrayList.add(valueParameterDescriptor2.copy(this, name, index2));
        }
        newCopyBuilder = newCopyBuilder(TypeSubstitutor.EMPTY);
        if (list instanceof Collection) {
        }
        while (list.hasNext()) {
            if (name3 != null) {
                obj = null;
                continue;
            } else {
                obj = 1;
                continue;
            }
            if (obj != null) {
                z = true;
                break;
            }
        }
        list = newCopyBuilder.setHasSynthesizedParameterNames(z).setValueParameters(arrayList).setOriginal(getOriginal());
        Intrinsics.checkNotNullExpressionValue(list, "newCopyBuilder(TypeSubst…   .setOriginal(original)");
        list = super.doSubstitute(list);
        Intrinsics.checkNotNull(list);
        return list;
    }
}
