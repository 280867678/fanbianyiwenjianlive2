package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes12.dex */
final class CompositeAnnotations$iterator$1 extends Lambda implements Function1<Annotations, Sequence<? extends AnnotationDescriptor>> {
    public static final CompositeAnnotations$iterator$1 INSTANCE = new CompositeAnnotations$iterator$1();

    CompositeAnnotations$iterator$1() {
        super(1);
    }

    @NotNull
    public final Sequence<AnnotationDescriptor> invoke(@NotNull Annotations it2) {
        Sequence<AnnotationDescriptor> asSequence;
        Intrinsics.checkNotNullParameter(it2, "it");
        asSequence = CollectionsKt___CollectionsKt.asSequence(it2);
        return asSequence;
    }
}
