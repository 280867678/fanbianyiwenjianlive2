package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentListMarker;
import kotlin.text.StringsKt__StringBuilderKt;
import org.jetbrains.annotations.NotNull;

public abstract class SimpleType extends UnwrappedType implements SimpleTypeMarker, TypeArgumentListMarker {
    @NotNull
    public abstract SimpleType makeNullableAsSpecified(boolean z);

    @NotNull
    public abstract SimpleType replaceAnnotations(@NotNull Annotations annotations);

    public SimpleType() {
        super();
    }

    @NotNull
    public String toString() {
        Appendable stringBuilder = new StringBuilder();
        for (AnnotationDescriptor annotationDescriptor : getAnnotations()) {
            StringsKt__StringBuilderKt.append(stringBuilder, new String[]{"[", DescriptorRenderer.renderAnnotation$default(DescriptorRenderer.DEBUG_TEXT, annotationDescriptor, null, 2, null), "] "});
        }
        stringBuilder.append(getConstructor());
        if ((getArguments().isEmpty() ^ 1) != 0) {
            CollectionsKt___CollectionsKt.joinTo$default(getArguments(), stringBuilder, ", ", "<", ">", 0, null, null, 112, null);
        }
        if (isMarkedNullable()) {
            stringBuilder.append("?");
        }
        String stringBuilder2 = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(stringBuilder2, "StringBuilder().apply(builderAction).toString()");
        return stringBuilder2;
    }
}
