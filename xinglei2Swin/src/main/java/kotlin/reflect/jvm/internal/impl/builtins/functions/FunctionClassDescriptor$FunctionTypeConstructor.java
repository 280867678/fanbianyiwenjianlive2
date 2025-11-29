package kotlin.reflect.jvm.internal.impl.builtins.functions;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker.EMPTY;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import org.jetbrains.annotations.NotNull;

final class FunctionClassDescriptor$FunctionTypeConstructor extends AbstractClassTypeConstructor {
    final /* synthetic */ FunctionClassDescriptor this$0;

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = new int[FunctionClassDescriptor$Kind.values().length];

        static {
            $EnumSwitchMapping$0[FunctionClassDescriptor$Kind.Function.ordinal()] = 1;
            $EnumSwitchMapping$0[FunctionClassDescriptor$Kind.KFunction.ordinal()] = 2;
            $EnumSwitchMapping$0[FunctionClassDescriptor$Kind.SuspendFunction.ordinal()] = 3;
            $EnumSwitchMapping$0[FunctionClassDescriptor$Kind.KSuspendFunction.ordinal()] = 4;
        }
    }

    public boolean isDenotable() {
        return true;
    }

    public FunctionClassDescriptor$FunctionTypeConstructor(FunctionClassDescriptor functionClassDescriptor) {
        this.this$0 = functionClassDescriptor;
        super(FunctionClassDescriptor.access$getStorageManager$p(functionClassDescriptor));
    }

    @NotNull
    protected Collection<KotlinType> computeSupertypes() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.this$0.getFunctionKind().ordinal()];
        Iterable listOf;
        if (i == 1) {
            listOf = CollectionsKt__CollectionsJVMKt.listOf(FunctionClassDescriptor.access$getFunctionClassId$cp());
        } else if (i == 2) {
            listOf = CollectionsKt__CollectionsKt.listOf(new ClassId[]{FunctionClassDescriptor.access$getKFunctionClassId$cp(), new ClassId(KotlinBuiltIns.BUILT_INS_PACKAGE_FQ_NAME, FunctionClassDescriptor$Kind.Function.numberedClassName(this.this$0.getArity()))});
        } else if (i == 3) {
            listOf = CollectionsKt__CollectionsJVMKt.listOf(FunctionClassDescriptor.access$getFunctionClassId$cp());
        } else if (i == 4) {
            listOf = CollectionsKt__CollectionsKt.listOf(new ClassId[]{FunctionClassDescriptor.access$getKFunctionClassId$cp(), new ClassId(DescriptorUtils.COROUTINES_PACKAGE_FQ_NAME_RELEASE, FunctionClassDescriptor$Kind.SuspendFunction.numberedClassName(this.this$0.getArity()))});
        } else {
            throw new NoWhenBranchMatchedException();
        }
        ModuleDescriptor containingDeclaration = FunctionClassDescriptor.access$getContainingDeclaration$p(this.this$0).getContainingDeclaration();
        Iterable arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(r0, 10));
        for (ClassId classId : r0) {
            Object findClassAcrossModuleDependencies = FindClassInModuleKt.findClassAcrossModuleDependencies(containingDeclaration, classId);
            if (findClassAcrossModuleDependencies != null) {
                List parameters = getParameters();
                TypeConstructor typeConstructor = findClassAcrossModuleDependencies.getTypeConstructor();
                Intrinsics.checkNotNullExpressionValue(typeConstructor, "descriptor.typeConstructor");
                Iterable<TypeParameterDescriptor> takeLast = CollectionsKt___CollectionsKt.takeLast(parameters, typeConstructor.getParameters().size());
                Object arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(takeLast, 10));
                for (TypeParameterDescriptor defaultType : takeLast) {
                    arrayList2.add(new TypeProjectionImpl(defaultType.getDefaultType()));
                }
                arrayList.add(KotlinTypeFactory.simpleNotNullType(Annotations.Companion.getEMPTY(), findClassAcrossModuleDependencies, arrayList2));
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Built-in class ");
                stringBuilder.append(classId);
                stringBuilder.append(" not found");
                throw new IllegalStateException(stringBuilder.toString().toString());
            }
        }
        return CollectionsKt___CollectionsKt.toList(arrayList);
    }

    @NotNull
    public List<TypeParameterDescriptor> getParameters() {
        return FunctionClassDescriptor.access$getParameters$p(this.this$0);
    }

    @NotNull
    public FunctionClassDescriptor getDeclarationDescriptor() {
        return this.this$0;
    }

    @NotNull
    public String toString() {
        return getDeclarationDescriptor().toString();
    }

    @NotNull
    protected SupertypeLoopChecker getSupertypeLoopChecker() {
        return EMPTY.INSTANCE;
    }
}
