package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin._Assertions;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class IndexedParametersSubstitution extends TypeSubstitution {
    private final boolean approximateCapturedTypes;
    @NotNull
    private final TypeProjection[] arguments;
    @NotNull
    private final TypeParameterDescriptor[] parameters;

    @NotNull
    public final TypeParameterDescriptor[] getParameters() {
        return this.parameters;
    }

    @NotNull
    public final TypeProjection[] getArguments() {
        return this.arguments;
    }

    public /* synthetic */ IndexedParametersSubstitution(TypeParameterDescriptor[] typeParameterDescriptorArr, TypeProjection[] typeProjectionArr, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            z = false;
        }
        this(typeParameterDescriptorArr, typeProjectionArr, z);
    }

    public IndexedParametersSubstitution(@NotNull TypeParameterDescriptor[] typeParameterDescriptorArr, @NotNull TypeProjection[] typeProjectionArr, boolean z) {
        Intrinsics.checkNotNullParameter(typeParameterDescriptorArr, "parameters");
        Intrinsics.checkNotNullParameter(typeProjectionArr, "arguments");
        this.parameters = typeParameterDescriptorArr;
        this.arguments = typeProjectionArr;
        this.approximateCapturedTypes = z;
        typeParameterDescriptorArr = this.parameters.length <= this.arguments.length ? 1 : null;
        if (_Assertions.ENABLED == null) {
            return;
        }
        if (typeParameterDescriptorArr == null) {
            typeParameterDescriptorArr = new StringBuilder();
            typeParameterDescriptorArr.append("Number of arguments should not be less then number of parameters, but: parameters=");
            typeParameterDescriptorArr.append(this.parameters.length);
            typeParameterDescriptorArr.append(", args=");
            typeParameterDescriptorArr.append(this.arguments.length);
            throw new AssertionError(typeParameterDescriptorArr.toString());
        }
    }

    public boolean isEmpty() {
        return this.arguments.length == 0;
    }

    public boolean approximateContravariantCapturedTypes() {
        return this.approximateCapturedTypes;
    }

    @Nullable
    public TypeProjection get(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "key");
        kotlinType = kotlinType.getConstructor().getDeclarationDescriptor();
        if (!(kotlinType instanceof TypeParameterDescriptor)) {
            kotlinType = null;
        }
        TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) kotlinType;
        if (typeParameterDescriptor != null) {
            int index = typeParameterDescriptor.getIndex();
            TypeParameterDescriptor[] typeParameterDescriptorArr = this.parameters;
            if (index < typeParameterDescriptorArr.length && Intrinsics.areEqual(typeParameterDescriptorArr[index].getTypeConstructor(), typeParameterDescriptor.getTypeConstructor()) != null) {
                return this.arguments[index];
            }
        }
        return null;
    }

    public IndexedParametersSubstitution(@NotNull List<? extends TypeParameterDescriptor> list, @NotNull List<? extends TypeProjection> list2) {
        Intrinsics.checkNotNullParameter(list, "parameters");
        Intrinsics.checkNotNullParameter(list2, "argumentsList");
        list = list.toArray(new TypeParameterDescriptor[0]);
        String str = "null cannot be cast to non-null type kotlin.Array<T>";
        if (list != null) {
            TypeParameterDescriptor[] typeParameterDescriptorArr = (TypeParameterDescriptor[]) list;
            list = list2.toArray(new TypeProjection[0]);
            if (list != null) {
                this(typeParameterDescriptorArr, (TypeProjection[]) list, false, 4, null);
                return;
            }
            throw new NullPointerException(str);
        }
        throw new NullPointerException(str);
    }
}
