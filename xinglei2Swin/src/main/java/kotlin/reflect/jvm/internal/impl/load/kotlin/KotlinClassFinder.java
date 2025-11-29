package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.KotlinMetadataFinder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface KotlinClassFinder extends KotlinMetadataFinder {

    public static abstract class Result {

        public static final class ClassFileContent extends Result {
            @NotNull
            private final byte[] content;

            public boolean equals(@Nullable Object obj) {
                if (this != obj) {
                    if (obj instanceof ClassFileContent) {
                        if (Intrinsics.areEqual(this.content, ((ClassFileContent) obj).content)) {
                        }
                    }
                    return false;
                }
                return true;
            }

            public int hashCode() {
                byte[] bArr = this.content;
                return bArr != null ? Arrays.hashCode(bArr) : 0;
            }

            @NotNull
            public String toString() {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("ClassFileContent(content=");
                stringBuilder.append(Arrays.toString(this.content));
                stringBuilder.append(")");
                return stringBuilder.toString();
            }

            @NotNull
            public final byte[] getContent() {
                return this.content;
            }
        }

        public static final class KotlinClass extends Result {
            @NotNull
            private final KotlinJvmBinaryClass kotlinJvmBinaryClass;

            public boolean equals(@Nullable Object obj) {
                if (this != obj) {
                    if (obj instanceof KotlinClass) {
                        if (Intrinsics.areEqual(this.kotlinJvmBinaryClass, ((KotlinClass) obj).kotlinJvmBinaryClass)) {
                        }
                    }
                    return false;
                }
                return true;
            }

            public int hashCode() {
                KotlinJvmBinaryClass kotlinJvmBinaryClass = this.kotlinJvmBinaryClass;
                return kotlinJvmBinaryClass != null ? kotlinJvmBinaryClass.hashCode() : 0;
            }

            @NotNull
            public String toString() {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("KotlinClass(kotlinJvmBinaryClass=");
                stringBuilder.append(this.kotlinJvmBinaryClass);
                stringBuilder.append(")");
                return stringBuilder.toString();
            }

            public KotlinClass(@NotNull KotlinJvmBinaryClass kotlinJvmBinaryClass) {
                Intrinsics.checkNotNullParameter(kotlinJvmBinaryClass, "kotlinJvmBinaryClass");
                super();
                this.kotlinJvmBinaryClass = kotlinJvmBinaryClass;
            }

            @NotNull
            public final KotlinJvmBinaryClass getKotlinJvmBinaryClass() {
                return this.kotlinJvmBinaryClass;
            }
        }

        private Result() {
        }

        @Nullable
        public final KotlinJvmBinaryClass toKotlinJvmBinaryClass() {
            KotlinClass kotlinClass = (KotlinClass) (!(this instanceof KotlinClass) ? null : this);
            return kotlinClass != null ? kotlinClass.getKotlinJvmBinaryClass() : null;
        }
    }

    @Nullable
    Result findKotlinClassOrContent(@NotNull JavaClass javaClass);

    @Nullable
    Result findKotlinClassOrContent(@NotNull ClassId classId);
}
