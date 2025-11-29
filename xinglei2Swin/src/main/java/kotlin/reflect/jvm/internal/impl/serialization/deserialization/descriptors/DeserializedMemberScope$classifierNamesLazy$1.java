package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.Nullable;

final class DeserializedMemberScope$classifierNamesLazy$1 extends Lambda implements Function0<Set<? extends Name>> {
    final /* synthetic */ DeserializedMemberScope this$0;

    DeserializedMemberScope$classifierNamesLazy$1(DeserializedMemberScope deserializedMemberScope) {
        this.this$0 = deserializedMemberScope;
        super(0);
    }

    @Nullable
    public final Set<Name> invoke() {
        Iterable nonDeclaredClassifierNames = this.this$0.getNonDeclaredClassifierNames();
        return nonDeclaredClassifierNames != null ? SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(this.this$0.getClassNames$deserialization(), this.this$0.getTypeAliasNames()), nonDeclaredClassifierNames) : null;
    }
}
