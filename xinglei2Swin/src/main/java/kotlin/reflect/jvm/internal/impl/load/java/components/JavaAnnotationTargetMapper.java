package kotlin.reflect.jvm.internal.impl.load.java.components;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.KotlinRetention;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.KotlinTarget;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaEnumValueAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class JavaAnnotationTargetMapper {
    public static final JavaAnnotationTargetMapper INSTANCE = new JavaAnnotationTargetMapper();
    private static final Map<String, KotlinRetention> retentionNameList;
    private static final Map<String, EnumSet<KotlinTarget>> targetNameLists;

    static {
        r0 = new Pair[10];
        r0[0] = TuplesKt.to("PACKAGE", EnumSet.noneOf(KotlinTarget.class));
        r0[1] = TuplesKt.to("TYPE", EnumSet.of(KotlinTarget.CLASS, KotlinTarget.FILE));
        r0[2] = TuplesKt.to("ANNOTATION_TYPE", EnumSet.of(KotlinTarget.ANNOTATION_CLASS));
        r0[3] = TuplesKt.to("TYPE_PARAMETER", EnumSet.of(KotlinTarget.TYPE_PARAMETER));
        r0[4] = TuplesKt.to("FIELD", EnumSet.of(KotlinTarget.FIELD));
        r0[5] = TuplesKt.to("LOCAL_VARIABLE", EnumSet.of(KotlinTarget.LOCAL_VARIABLE));
        r0[6] = TuplesKt.to("PARAMETER", EnumSet.of(KotlinTarget.VALUE_PARAMETER));
        r0[7] = TuplesKt.to("CONSTRUCTOR", EnumSet.of(KotlinTarget.CONSTRUCTOR));
        r0[8] = TuplesKt.to("METHOD", EnumSet.of(KotlinTarget.FUNCTION, KotlinTarget.PROPERTY_GETTER, KotlinTarget.PROPERTY_SETTER));
        r0[9] = TuplesKt.to("TYPE_USE", EnumSet.of(KotlinTarget.TYPE));
        targetNameLists = MapsKt__MapsKt.mapOf(r0);
        r0 = new Pair[3];
        r0[0] = TuplesKt.to("RUNTIME", KotlinRetention.RUNTIME);
        r0[1] = TuplesKt.to("CLASS", KotlinRetention.BINARY);
        r0[2] = TuplesKt.to("SOURCE", KotlinRetention.SOURCE);
        retentionNameList = MapsKt__MapsKt.mapOf(r0);
    }

    private JavaAnnotationTargetMapper() {
    }

    @NotNull
    public final Set<KotlinTarget> mapJavaTargetArgumentByName(@Nullable String str) {
        EnumSet enumSet = (EnumSet) targetNameLists.get(str);
        return enumSet != null ? enumSet : SetsKt__SetsKt.emptySet();
    }

    @Nullable
    public final ConstantValue<?> mapJavaRetentionArgument$descriptors_jvm(@Nullable JavaAnnotationArgument javaAnnotationArgument) {
        if (!(javaAnnotationArgument instanceof JavaEnumValueAnnotationArgument)) {
            javaAnnotationArgument = null;
        }
        JavaEnumValueAnnotationArgument javaEnumValueAnnotationArgument = (JavaEnumValueAnnotationArgument) javaAnnotationArgument;
        if (javaEnumValueAnnotationArgument == null) {
            return null;
        }
        Map map = retentionNameList;
        javaAnnotationArgument = javaEnumValueAnnotationArgument.getEntryName();
        KotlinRetention kotlinRetention = (KotlinRetention) map.get(javaAnnotationArgument != null ? javaAnnotationArgument.asString() : null);
        if (kotlinRetention == null) {
            return null;
        }
        ClassId topLevel = ClassId.topLevel(KotlinBuiltIns.FQ_NAMES.annotationRetention);
        Intrinsics.checkNotNullExpressionValue(topLevel, "ClassId.topLevel(KotlinB…AMES.annotationRetention)");
        javaAnnotationArgument = Name.identifier(kotlinRetention.name());
        Intrinsics.checkNotNullExpressionValue(javaAnnotationArgument, "Name.identifier(retention.name)");
        return new EnumValue(topLevel, javaAnnotationArgument);
    }

    @NotNull
    public final ConstantValue<?> mapJavaTargetArguments$descriptors_jvm(@NotNull List<? extends JavaAnnotationArgument> list) {
        Intrinsics.checkNotNullParameter(list, "arguments");
        Iterable<JavaEnumValueAnnotationArgument> arrayList = new ArrayList();
        for (Object next : list) {
            if (next instanceof JavaEnumValueAnnotationArgument) {
                arrayList.add(next);
            }
        }
        Collection<KotlinTarget> arrayList2 = new ArrayList();
        for (JavaEnumValueAnnotationArgument javaEnumValueAnnotationArgument : arrayList) {
            JavaAnnotationTargetMapper javaAnnotationTargetMapper = INSTANCE;
            Name entryName = javaEnumValueAnnotationArgument.getEntryName();
            CollectionsKt__MutableCollectionsKt.addAll(arrayList2, javaAnnotationTargetMapper.mapJavaTargetArgumentByName(entryName != null ? entryName.asString() : null));
        }
        Object arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        for (KotlinTarget kotlinTarget : arrayList2) {
            ClassId topLevel = ClassId.topLevel(KotlinBuiltIns.FQ_NAMES.annotationTarget);
            Intrinsics.checkNotNullExpressionValue(topLevel, "ClassId.topLevel(KotlinB…Q_NAMES.annotationTarget)");
            entryName = Name.identifier(kotlinTarget.name());
            Intrinsics.checkNotNullExpressionValue(entryName, "Name.identifier(kotlinTarget.name)");
            arrayList3.add(new EnumValue(topLevel, entryName));
        }
        return new ArrayValue(arrayList3, JavaAnnotationTargetMapper$mapJavaTargetArguments$1.INSTANCE);
    }
}
