package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import org.jetbrains.annotations.NotNull;

abstract class LazyJavaPackageScope$KotlinClassLookupResult {

    public static final class Found extends LazyJavaPackageScope$KotlinClassLookupResult {
        @NotNull
        private final ClassDescriptor descriptor;

        public Found(@NotNull ClassDescriptor classDescriptor) {
            Intrinsics.checkNotNullParameter(classDescriptor, "descriptor");
            super();
            this.descriptor = classDescriptor;
        }

        @NotNull
        public final ClassDescriptor getDescriptor() {
            return this.descriptor;
        }
    }

    public static final class NotFound extends LazyJavaPackageScope$KotlinClassLookupResult {
        public static final NotFound INSTANCE = new NotFound();

        private NotFound() {
            super();
        }
    }

    public static final class SyntheticClass extends LazyJavaPackageScope$KotlinClassLookupResult {
        public static final SyntheticClass INSTANCE = new SyntheticClass();

        private SyntheticClass() {
            super();
        }
    }

    private LazyJavaPackageScope$KotlinClassLookupResult() {
    }
}
