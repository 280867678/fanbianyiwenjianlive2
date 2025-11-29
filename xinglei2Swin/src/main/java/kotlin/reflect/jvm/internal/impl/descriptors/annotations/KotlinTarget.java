package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import org.jetbrains.annotations.NotNull;

public enum KotlinTarget {
    ;
    
    @NotNull
    private static final Set<KotlinTarget> ALL_TARGET_SET = null;
    public static final Companion Companion = null;
    @NotNull
    private static final Set<KotlinTarget> DEFAULT_TARGET_SET = null;
    @NotNull
    private static final Map<AnnotationUseSiteTarget, KotlinTarget> USE_SITE_MAPPING = null;
    private static final HashMap<String, KotlinTarget> map = null;
    @NotNull
    private final String description;
    private final boolean isDefault;

    public static final class Companion {
        private Companion() {
        }
    }

    private KotlinTarget(String str, boolean z) {
        this.description = str;
        this.isDefault = z;
    }

    static {
        Companion = new Companion();
        map = new HashMap();
        for (Enum enumR : values()) {
            map.put(enumR.name(), enumR);
        }
        KotlinTarget[] values = values();
        Iterable arrayList = new ArrayList();
        for (KotlinTarget kotlinTarget : values) {
            if (kotlinTarget.isDefault) {
                arrayList.add(kotlinTarget);
            }
        }
        DEFAULT_TARGET_SET = CollectionsKt___CollectionsKt.toSet(arrayList);
        ALL_TARGET_SET = ArraysKt___ArraysKt.toSet(values());
        USE_SITE_MAPPING = MapsKt__MapsKt.mapOf(new Pair[]{TuplesKt.to(AnnotationUseSiteTarget.CONSTRUCTOR_PARAMETER, VALUE_PARAMETER), TuplesKt.to(AnnotationUseSiteTarget.FIELD, FIELD), TuplesKt.to(AnnotationUseSiteTarget.PROPERTY, PROPERTY), TuplesKt.to(AnnotationUseSiteTarget.FILE, FILE), TuplesKt.to(AnnotationUseSiteTarget.PROPERTY_GETTER, PROPERTY_GETTER), TuplesKt.to(AnnotationUseSiteTarget.PROPERTY_SETTER, PROPERTY_SETTER), TuplesKt.to(AnnotationUseSiteTarget.RECEIVER, VALUE_PARAMETER), TuplesKt.to(AnnotationUseSiteTarget.SETTER_PARAMETER, VALUE_PARAMETER), TuplesKt.to(AnnotationUseSiteTarget.PROPERTY_DELEGATE_FIELD, FIELD)});
    }
}
