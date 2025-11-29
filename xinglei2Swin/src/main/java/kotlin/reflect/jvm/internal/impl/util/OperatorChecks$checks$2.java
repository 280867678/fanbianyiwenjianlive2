package kotlin.reflect.jvm.internal.impl.util;

import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class OperatorChecks$checks$2 extends Lambda implements Function1<FunctionDescriptor, String> {
    public static final OperatorChecks$checks$2 INSTANCE = new OperatorChecks$checks$2();

    OperatorChecks$checks$2() {
        super(1);
    }

    @Nullable
    public final String invoke(@NotNull FunctionDescriptor functionDescriptor) {
        Intrinsics.checkNotNullParameter(functionDescriptor, "$receiver");
        AnonymousClass1 anonymousClass1 = AnonymousClass1.INSTANCE;
        OperatorChecks operatorChecks = OperatorChecks.INSTANCE;
        DeclarationDescriptor containingDeclaration = functionDescriptor.getContainingDeclaration();
        Intrinsics.checkNotNullExpressionValue(containingDeclaration, "containingDeclaration");
        boolean invoke = anonymousClass1.invoke(containingDeclaration);
        Object obj = 1;
        if (!invoke) {
            FunctionDescriptor<FunctionDescriptor> overriddenDescriptors = functionDescriptor.getOverriddenDescriptors();
            Intrinsics.checkNotNullExpressionValue(overriddenDescriptors, "overriddenDescriptors");
            if (!((overriddenDescriptors instanceof Collection) && overriddenDescriptors.isEmpty())) {
                for (FunctionDescriptor functionDescriptor2 : overriddenDescriptors) {
                    AnonymousClass1 anonymousClass12 = AnonymousClass1.INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(functionDescriptor2, "it");
                    DeclarationDescriptor containingDeclaration2 = functionDescriptor2.getContainingDeclaration();
                    Intrinsics.checkNotNullExpressionValue(containingDeclaration2, "it.containingDeclaration");
                    if (anonymousClass12.invoke(containingDeclaration2)) {
                        functionDescriptor = true;
                        break;
                    }
                }
            }
            functionDescriptor = null;
            if (functionDescriptor == null) {
                obj = null;
            }
        }
        return obj == null ? "must override ''equals()'' in Any" : null;
    }
}
