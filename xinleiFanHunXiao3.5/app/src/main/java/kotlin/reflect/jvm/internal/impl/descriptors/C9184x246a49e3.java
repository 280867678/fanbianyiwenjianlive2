package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt$computeConstructorTypeParameters$parametersFromContainingFunctions$2 */
/* loaded from: classes12.dex */
final class C9184x246a49e3 extends Lambda implements Function1<DeclarationDescriptor, Boolean> {
    public static final C9184x246a49e3 INSTANCE = new C9184x246a49e3();

    C9184x246a49e3() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(DeclarationDescriptor declarationDescriptor) {
        return Boolean.valueOf(invoke2(declarationDescriptor));
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final boolean invoke2(@NotNull DeclarationDescriptor it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return !(it2 instanceof ConstructorDescriptor);
    }
}
