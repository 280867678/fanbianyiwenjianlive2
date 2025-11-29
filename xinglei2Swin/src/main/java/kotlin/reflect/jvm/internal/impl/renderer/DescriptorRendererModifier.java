package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

public enum DescriptorRendererModifier {
    ;
    
    @NotNull
    @JvmField
    public static final Set<DescriptorRendererModifier> ALL = null;
    @NotNull
    @JvmField
    public static final Set<DescriptorRendererModifier> ALL_EXCEPT_ANNOTATIONS = null;
    public static final Companion Companion = null;
    private final boolean includeByDefault;

    public static final class Companion {
        private Companion() {
        }
    }

    private DescriptorRendererModifier(boolean z) {
        this.includeByDefault = z;
    }

    static {
        Companion = new Companion();
        DescriptorRendererModifier[] values = values();
        Iterable arrayList = new ArrayList();
        int length = values.length;
        int i;
        while (i < length) {
            DescriptorRendererModifier descriptorRendererModifier = values[i];
            if (descriptorRendererModifier.includeByDefault) {
                arrayList.add(descriptorRendererModifier);
            }
            i++;
        }
        ALL_EXCEPT_ANNOTATIONS = CollectionsKt___CollectionsKt.toSet(arrayList);
        ALL = ArraysKt___ArraysKt.toSet(values());
    }
}
