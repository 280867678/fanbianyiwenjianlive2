package kotlin.reflect.jvm.internal;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<no name provided>", "Ljava/lang/reflect/Type;", "invoke", "kotlin/reflect/jvm/internal/KTypeImpl$arguments$2$1$type$1"}, k = 3, mv = {1, 4, 0})
final class KTypeImpl$arguments$2$$special$$inlined$mapIndexed$lambda$1 extends Lambda implements Function0<Type> {
    final /* synthetic */ int $i;
    final /* synthetic */ Lazy $parameterizedTypeArguments$inlined;
    final /* synthetic */ KProperty $parameterizedTypeArguments$metadata$inlined;
    final /* synthetic */ KTypeImpl$arguments$2 this$0;

    KTypeImpl$arguments$2$$special$$inlined$mapIndexed$lambda$1(int i, KTypeImpl$arguments$2 kTypeImpl$arguments$2, Lazy lazy, KProperty kProperty) {
        this.$i = i;
        this.this$0 = kTypeImpl$arguments$2;
        this.$parameterizedTypeArguments$inlined = lazy;
        this.$parameterizedTypeArguments$metadata$inlined = kProperty;
        super(0);
    }

    @NotNull
    public final Type invoke() {
        Type javaType = this.this$0.this$0.getJavaType();
        if (javaType instanceof Class) {
            Class cls = (Class) javaType;
            if (cls.isArray()) {
                javaType = cls.getComponentType();
                Intrinsics.checkNotNullExpressionValue(javaType, "javaType.componentType");
            } else {
                javaType = Object.class;
            }
        } else if (javaType instanceof GenericArrayType) {
            if (this.$i == 0) {
                javaType = ((GenericArrayType) javaType).getGenericComponentType();
            } else {
                r1 = new StringBuilder();
                r1.append("Array type has been queried for a non-0th argument: ");
                r1.append(this.this$0.this$0);
                throw new KotlinReflectionInternalError(r1.toString());
            }
        } else if (javaType instanceof ParameterizedType) {
            javaType = (Type) ((List) this.$parameterizedTypeArguments$inlined.getValue()).get(this.$i);
            if (javaType instanceof WildcardType) {
                WildcardType wildcardType = (WildcardType) javaType;
                Object lowerBounds = wildcardType.getLowerBounds();
                Intrinsics.checkNotNullExpressionValue(lowerBounds, "argument.lowerBounds");
                Type type = (Type) ArraysKt___ArraysKt.firstOrNull(lowerBounds);
                if (type != null) {
                    javaType = type;
                } else {
                    Object[] upperBounds = wildcardType.getUpperBounds();
                    Intrinsics.checkNotNullExpressionValue(upperBounds, "argument.upperBounds");
                    javaType = (Type) ArraysKt___ArraysKt.first(upperBounds);
                }
            }
        } else {
            r1 = new StringBuilder();
            r1.append("Non-generic type has been queried for arguments: ");
            r1.append(this.this$0.this$0);
            throw new KotlinReflectionInternalError(r1.toString());
        }
        Intrinsics.checkNotNullExpressionValue(javaType, "when (val javaType = jav…s\")\n                    }");
        return javaType;
    }
}
