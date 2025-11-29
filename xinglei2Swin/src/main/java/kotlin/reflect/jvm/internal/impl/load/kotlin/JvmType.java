package kotlin.reflect.jvm.internal.impl.load.kotlin;

import com.slzhibo.library.analytics.AopConstants;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class JvmType {

    public static final class Array extends JvmType {
        @NotNull
        private final JvmType elementType;

        public Array(@NotNull JvmType jvmType) {
            Intrinsics.checkNotNullParameter(jvmType, AopConstants.ELEMENT_TYPE);
            super();
            this.elementType = jvmType;
        }

        @NotNull
        public final JvmType getElementType() {
            return this.elementType;
        }
    }

    public static final class Object extends JvmType {
        @NotNull
        private final String internalName;

        public Object(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "internalName");
            super();
            this.internalName = str;
        }

        @NotNull
        public final String getInternalName() {
            return this.internalName;
        }
    }

    public static final class Primitive extends JvmType {
        @Nullable
        private final JvmPrimitiveType jvmPrimitiveType;

        public Primitive(@Nullable JvmPrimitiveType jvmPrimitiveType) {
            super();
            this.jvmPrimitiveType = jvmPrimitiveType;
        }

        @Nullable
        public final JvmPrimitiveType getJvmPrimitiveType() {
            return this.jvmPrimitiveType;
        }
    }

    private JvmType() {
    }

    @NotNull
    public String toString() {
        return JvmTypeFactoryImpl.INSTANCE.toString(this);
    }
}
