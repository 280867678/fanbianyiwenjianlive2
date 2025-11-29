package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collections;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.LazyScopeAdapter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

class AbstractTypeParameterDescriptor$2 implements Function0<SimpleType> {
    final /* synthetic */ AbstractTypeParameterDescriptor this$0;
    final /* synthetic */ Name val$name;

    AbstractTypeParameterDescriptor$2(AbstractTypeParameterDescriptor abstractTypeParameterDescriptor, Name name) {
        this.this$0 = abstractTypeParameterDescriptor;
        this.val$name = name;
    }

    public SimpleType invoke() {
        return KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(Annotations.Companion.getEMPTY(), this.this$0.getTypeConstructor(), Collections.emptyList(), false, new LazyScopeAdapter(new Function0<MemberScope>() {
            public MemberScope invoke() {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Scope for type parameter ");
                stringBuilder.append(AbstractTypeParameterDescriptor$2.this.val$name.asString());
                return TypeIntersectionScope.create(stringBuilder.toString(), AbstractTypeParameterDescriptor$2.this.this$0.getUpperBounds());
            }
        }));
    }
}
