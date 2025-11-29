package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;

public final class JvmAnnotationNamesKt {
    @NotNull
    private static final FqName ANDROIDX_RECENTLY_NON_NULL_ANNOTATION = new FqName("androidx.annotation.RecentlyNonNull");
    @NotNull
    private static final FqName ANDROIDX_RECENTLY_NULLABLE_ANNOTATION = new FqName("androidx.annotation.RecentlyNullable");
    @NotNull
    private static final FqName COMPATQUAL_NONNULL_ANNOTATION = new FqName("org.checkerframework.checker.nullness.compatqual.NonNullDecl");
    @NotNull
    private static final FqName COMPATQUAL_NULLABLE_ANNOTATION = new FqName("org.checkerframework.checker.nullness.compatqual.NullableDecl");
    @NotNull
    private static final FqName JAVAX_CHECKFORNULL_ANNOTATION;
    @NotNull
    private static final FqName JAVAX_NONNULL_ANNOTATION = new FqName("javax.annotation.Nonnull");
    @NotNull
    private static final List<FqName> MUTABLE_ANNOTATIONS = CollectionsKt__CollectionsKt.listOf(new FqName[]{JvmAnnotationNames.JETBRAINS_MUTABLE_ANNOTATION, JvmAnnotationNames.MUTABLE_ANNOTATION});
    @NotNull
    private static final List<FqName> NOT_NULL_ANNOTATIONS;
    @NotNull
    private static final Set<FqName> NULLABILITY_ANNOTATIONS = SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(SetsKt___SetsKt.plus(new LinkedHashSet(), NULLABLE_ANNOTATIONS), JAVAX_NONNULL_ANNOTATION), NOT_NULL_ANNOTATIONS), COMPATQUAL_NULLABLE_ANNOTATION), COMPATQUAL_NONNULL_ANNOTATION), ANDROIDX_RECENTLY_NULLABLE_ANNOTATION), ANDROIDX_RECENTLY_NON_NULL_ANNOTATION);
    @NotNull
    private static final List<FqName> NULLABLE_ANNOTATIONS;
    @NotNull
    private static final List<FqName> READ_ONLY_ANNOTATIONS = CollectionsKt__CollectionsKt.listOf(new FqName[]{JvmAnnotationNames.JETBRAINS_READONLY_ANNOTATION, JvmAnnotationNames.READONLY_ANNOTATION});

    @NotNull
    public static final List<FqName> getNULLABLE_ANNOTATIONS() {
        return NULLABLE_ANNOTATIONS;
    }

    static {
        r0 = new FqName[13];
        String str = "androidx.annotation.Nullable";
        r0[1] = new FqName(str);
        r0[2] = new FqName(str);
        r0[3] = new FqName("android.annotation.Nullable");
        r0[4] = new FqName("com.android.annotations.Nullable");
        r0[5] = new FqName("org.eclipse.jdt.annotation.Nullable");
        r0[6] = new FqName("org.checkerframework.checker.nullness.qual.Nullable");
        r0[7] = new FqName("javax.annotation.Nullable");
        String str2 = "javax.annotation.CheckForNull";
        r0[8] = new FqName(str2);
        r0[9] = new FqName("edu.umd.cs.findbugs.annotations.CheckForNull");
        r0[10] = new FqName("edu.umd.cs.findbugs.annotations.Nullable");
        r0[11] = new FqName("edu.umd.cs.findbugs.annotations.PossiblyNull");
        r0[12] = new FqName("io.reactivex.annotations.Nullable");
        NULLABLE_ANNOTATIONS = CollectionsKt__CollectionsKt.listOf(r0);
        JAVAX_CHECKFORNULL_ANNOTATION = new FqName(str2);
        r0 = new FqName[10];
        str2 = "androidx.annotation.NonNull";
        r0[2] = new FqName(str2);
        r0[3] = new FqName(str2);
        r0[4] = new FqName("android.annotation.NonNull");
        r0[5] = new FqName("com.android.annotations.NonNull");
        r0[6] = new FqName("org.eclipse.jdt.annotation.NonNull");
        r0[7] = new FqName("org.checkerframework.checker.nullness.qual.NonNull");
        r0[8] = new FqName("lombok.NonNull");
        r0[9] = new FqName("io.reactivex.annotations.NonNull");
        NOT_NULL_ANNOTATIONS = CollectionsKt__CollectionsKt.listOf(r0);
    }

    @NotNull
    public static final FqName getJAVAX_NONNULL_ANNOTATION() {
        return JAVAX_NONNULL_ANNOTATION;
    }

    @NotNull
    public static final FqName getJAVAX_CHECKFORNULL_ANNOTATION() {
        return JAVAX_CHECKFORNULL_ANNOTATION;
    }

    @NotNull
    public static final List<FqName> getNOT_NULL_ANNOTATIONS() {
        return NOT_NULL_ANNOTATIONS;
    }

    @NotNull
    public static final FqName getCOMPATQUAL_NULLABLE_ANNOTATION() {
        return COMPATQUAL_NULLABLE_ANNOTATION;
    }

    @NotNull
    public static final FqName getCOMPATQUAL_NONNULL_ANNOTATION() {
        return COMPATQUAL_NONNULL_ANNOTATION;
    }

    @NotNull
    public static final FqName getANDROIDX_RECENTLY_NULLABLE_ANNOTATION() {
        return ANDROIDX_RECENTLY_NULLABLE_ANNOTATION;
    }

    @NotNull
    public static final FqName getANDROIDX_RECENTLY_NON_NULL_ANNOTATION() {
        return ANDROIDX_RECENTLY_NON_NULL_ANNOTATION;
    }

    @NotNull
    public static final List<FqName> getREAD_ONLY_ANNOTATIONS() {
        return READ_ONLY_ANNOTATIONS;
    }

    @NotNull
    public static final List<FqName> getMUTABLE_ANNOTATIONS() {
        return MUTABLE_ANNOTATIONS;
    }
}
