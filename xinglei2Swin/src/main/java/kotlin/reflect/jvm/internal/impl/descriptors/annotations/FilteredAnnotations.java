package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FilteredAnnotations implements Annotations {
    private final Annotations delegate;
    private final Function1<FqName, Boolean> fqNameFilter;
    private final boolean isDefinitelyNewInference;

    public FilteredAnnotations(@NotNull Annotations annotations, boolean z, @NotNull Function1<? super FqName, Boolean> function1) {
        Intrinsics.checkNotNullParameter(annotations, "delegate");
        Intrinsics.checkNotNullParameter(function1, "fqNameFilter");
        this.delegate = annotations;
        this.isDefinitelyNewInference = z;
        this.fqNameFilter = function1;
    }

    public FilteredAnnotations(@NotNull Annotations annotations, @NotNull Function1<? super FqName, Boolean> function1) {
        Intrinsics.checkNotNullParameter(annotations, "delegate");
        Intrinsics.checkNotNullParameter(function1, "fqNameFilter");
        this(annotations, false, function1);
    }

    public boolean hasAnnotation(@NotNull FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return ((Boolean) this.fqNameFilter.invoke(fqName)).booleanValue() ? this.delegate.hasAnnotation(fqName) : null;
    }

    @Nullable
    public AnnotationDescriptor findAnnotation(@NotNull FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return ((Boolean) this.fqNameFilter.invoke(fqName)).booleanValue() ? this.delegate.findAnnotation(fqName) : null;
    }

    @NotNull
    public Iterator<AnnotationDescriptor> iterator() {
        Iterable iterable = this.delegate;
        Object arrayList = new ArrayList();
        for (Object next : iterable) {
            if (shouldBeReturned((AnnotationDescriptor) next)) {
                arrayList.add(next);
            }
        }
        return arrayList.iterator();
    }

    public boolean isEmpty() {
        boolean z;
        Iterable<AnnotationDescriptor> iterable = this.delegate;
        if (!((iterable instanceof Collection) && ((Collection) iterable).isEmpty())) {
            for (AnnotationDescriptor shouldBeReturned : iterable) {
                if (shouldBeReturned(shouldBeReturned)) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (this.isDefinitelyNewInference) {
            return !z;
        } else {
            return z;
        }
    }

    private final boolean shouldBeReturned(AnnotationDescriptor annotationDescriptor) {
        annotationDescriptor = annotationDescriptor.getFqName();
        return (annotationDescriptor == null || ((Boolean) this.fqNameFilter.invoke(annotationDescriptor)).booleanValue() == null) ? null : true;
    }
}
