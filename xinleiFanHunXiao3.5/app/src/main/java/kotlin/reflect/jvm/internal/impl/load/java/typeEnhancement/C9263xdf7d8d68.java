package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;

/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement$enhanceSignature$valueParameterEnhancements$1$enhancementResult$1 */
/* loaded from: classes12.dex */
final class C9263xdf7d8d68 extends Lambda implements Function1<CallableMemberDescriptor, KotlinType> {

    /* renamed from: $p */
    final /* synthetic */ ValueParameterDescriptor f4410$p;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9263xdf7d8d68(ValueParameterDescriptor valueParameterDescriptor) {
        super(1);
        this.f4410$p = valueParameterDescriptor;
    }

    @NotNull
    public final KotlinType invoke(@NotNull CallableMemberDescriptor it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        ValueParameterDescriptor valueParameterDescriptor = it2.getValueParameters().get(this.f4410$p.getIndex());
        Intrinsics.checkNotNullExpressionValue(valueParameterDescriptor, "it.valueParameters[p.index]");
        KotlinType type = valueParameterDescriptor.getType();
        Intrinsics.checkNotNullExpressionValue(type, "it.valueParameters[p.index].type");
        return type;
    }
}
