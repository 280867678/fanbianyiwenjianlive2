package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.Set;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.renderer.ClassifierNamePolicy;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes12.dex */
final class DescriptorRenderer$Companion$ONLY_NAMES_WITH_SHORT_TYPES$1 extends Lambda implements Function1<DescriptorRendererOptions, Unit> {
    public static final DescriptorRenderer$Companion$ONLY_NAMES_WITH_SHORT_TYPES$1 INSTANCE = new DescriptorRenderer$Companion$ONLY_NAMES_WITH_SHORT_TYPES$1();

    DescriptorRenderer$Companion$ONLY_NAMES_WITH_SHORT_TYPES$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(DescriptorRendererOptions descriptorRendererOptions) {
        invoke2(descriptorRendererOptions);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull DescriptorRendererOptions receiver) {
        Set<? extends DescriptorRendererModifier> emptySet;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        receiver.setWithDefinedIn(false);
        emptySet = SetsKt__SetsKt.emptySet();
        receiver.setModifiers(emptySet);
        receiver.setClassifierNamePolicy(ClassifierNamePolicy.SHORT.INSTANCE);
        receiver.setWithoutTypeParameters(true);
        receiver.setParameterNameRenderingPolicy(ParameterNameRenderingPolicy.NONE);
        receiver.setReceiverAfterName(true);
        receiver.setRenderCompanionObjectName(true);
        receiver.setWithoutSuperTypes(true);
        receiver.setStartFromName(true);
    }
}
