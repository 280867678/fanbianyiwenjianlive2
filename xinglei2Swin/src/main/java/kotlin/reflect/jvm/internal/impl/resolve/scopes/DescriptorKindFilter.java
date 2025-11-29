package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class DescriptorKindFilter {
    @NotNull
    @JvmField
    public static final DescriptorKindFilter ALL = new DescriptorKindFilter(ALL_KINDS_MASK, null, 2, null);
    private static final int ALL_KINDS_MASK = (Companion.nextMask() - 1);
    @NotNull
    @JvmField
    public static final DescriptorKindFilter CALLABLES = new DescriptorKindFilter(CALLABLES_MASK, null, 2, null);
    private static final int CALLABLES_MASK;
    @NotNull
    @JvmField
    public static final DescriptorKindFilter CLASSIFIERS = new DescriptorKindFilter(CLASSIFIERS_MASK, null, 2, null);
    private static final int CLASSIFIERS_MASK;
    public static final Companion Companion = new Companion();
    private static final List<MaskToName> DEBUG_MASK_BIT_NAMES;
    private static final List<MaskToName> DEBUG_PREDEFINED_FILTERS_MASK_NAMES;
    @NotNull
    @JvmField
    public static final DescriptorKindFilter FUNCTIONS = new DescriptorKindFilter(FUNCTIONS_MASK, null, 2, null);
    private static final int FUNCTIONS_MASK = Companion.nextMask();
    @NotNull
    @JvmField
    public static final DescriptorKindFilter NON_SINGLETON_CLASSIFIERS = new DescriptorKindFilter(NON_SINGLETON_CLASSIFIERS_MASK, null, 2, null);
    private static final int NON_SINGLETON_CLASSIFIERS_MASK = Companion.nextMask();
    @NotNull
    @JvmField
    public static final DescriptorKindFilter PACKAGES = new DescriptorKindFilter(PACKAGES_MASK, null, 2, null);
    private static final int PACKAGES_MASK = Companion.nextMask();
    @NotNull
    @JvmField
    public static final DescriptorKindFilter SINGLETON_CLASSIFIERS = new DescriptorKindFilter(SINGLETON_CLASSIFIERS_MASK, null, 2, null);
    private static final int SINGLETON_CLASSIFIERS_MASK = Companion.nextMask();
    @NotNull
    @JvmField
    public static final DescriptorKindFilter TYPE_ALIASES = new DescriptorKindFilter(TYPE_ALIASES_MASK, null, 2, null);
    private static final int TYPE_ALIASES_MASK = Companion.nextMask();
    @NotNull
    @JvmField
    public static final DescriptorKindFilter VALUES = new DescriptorKindFilter(VALUES_MASK, null, 2, null);
    private static final int VALUES_MASK;
    @NotNull
    @JvmField
    public static final DescriptorKindFilter VARIABLES = new DescriptorKindFilter(VARIABLES_MASK, null, 2, null);
    private static final int VARIABLES_MASK = Companion.nextMask();
    private static int nextMaskValue = 1;
    @NotNull
    private final List<DescriptorKindExclude> excludes;
    private final int kindMask;

    public static final class Companion {

        private static final class MaskToName {
            private final int mask;
            @NotNull
            private final String name;

            public MaskToName(int i, @NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "name");
                this.mask = i;
                this.name = str;
            }

            public final int getMask() {
                return this.mask;
            }

            @NotNull
            public final String getName() {
                return this.name;
            }
        }

        private Companion() {
        }

        private final int nextMask() {
            int access$getNextMaskValue$cp = DescriptorKindFilter.nextMaskValue;
            DescriptorKindFilter.nextMaskValue = DescriptorKindFilter.nextMaskValue << 1;
            return access$getNextMaskValue$cp;
        }

        public final int getNON_SINGLETON_CLASSIFIERS_MASK() {
            return DescriptorKindFilter.NON_SINGLETON_CLASSIFIERS_MASK;
        }

        public final int getSINGLETON_CLASSIFIERS_MASK() {
            return DescriptorKindFilter.SINGLETON_CLASSIFIERS_MASK;
        }

        public final int getTYPE_ALIASES_MASK() {
            return DescriptorKindFilter.TYPE_ALIASES_MASK;
        }

        public final int getPACKAGES_MASK() {
            return DescriptorKindFilter.PACKAGES_MASK;
        }

        public final int getFUNCTIONS_MASK() {
            return DescriptorKindFilter.FUNCTIONS_MASK;
        }

        public final int getVARIABLES_MASK() {
            return DescriptorKindFilter.VARIABLES_MASK;
        }

        public final int getALL_KINDS_MASK() {
            return DescriptorKindFilter.ALL_KINDS_MASK;
        }

        public final int getCLASSIFIERS_MASK() {
            return DescriptorKindFilter.CLASSIFIERS_MASK;
        }
    }

    public DescriptorKindFilter(int i, @NotNull List<? extends DescriptorKindExclude> list) {
        Intrinsics.checkNotNullParameter(list, "excludes");
        this.excludes = list;
        for (DescriptorKindExclude fullyExcludedDescriptorKinds : this.excludes) {
            i &= fullyExcludedDescriptorKinds.getFullyExcludedDescriptorKinds() ^ -1;
        }
        this.kindMask = i;
    }

    public /* synthetic */ DescriptorKindFilter(int i, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        this(i, list);
    }

    @NotNull
    public final List<DescriptorKindExclude> getExcludes() {
        return this.excludes;
    }

    public final int getKindMask() {
        return this.kindMask;
    }

    public final boolean acceptsKinds(int i) {
        return (i & this.kindMask) != 0;
    }

    @Nullable
    public final DescriptorKindFilter restrictedToKindsOrNull(int i) {
        i &= this.kindMask;
        if (i == 0) {
            return 0;
        }
        return new DescriptorKindFilter(i, this.excludes);
    }

    @NotNull
    public String toString() {
        for (Object next : DEBUG_PREDEFINED_FILTERS_MASK_NAMES) {
            Object obj;
            if (((MaskToName) next).getMask() == this.kindMask) {
                obj = 1;
                continue;
            } else {
                obj = null;
                continue;
            }
            if (obj != null) {
                break;
            }
        }
        Object next2 = null;
        MaskToName maskToName = (MaskToName) next2;
        String name = maskToName != null ? maskToName.getName() : null;
        if (name == null) {
            Iterable<MaskToName> iterable = DEBUG_MASK_BIT_NAMES;
            Iterable arrayList = new ArrayList();
            for (MaskToName maskToName2 : iterable) {
                next2 = acceptsKinds(maskToName2.getMask()) ? maskToName2.getName() : null;
                if (next2 != null) {
                    arrayList.add(next2);
                }
            }
            name = CollectionsKt___CollectionsKt.joinToString$default(arrayList, " | ", null, null, 0, null, null, 62, null);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DescriptorKindFilter(");
        stringBuilder.append(name);
        stringBuilder.append(", ");
        stringBuilder.append(this.excludes);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }

    static {
        Class cls = DescriptorKindFilter.class;
        int i = NON_SINGLETON_CLASSIFIERS_MASK;
        int i2 = SINGLETON_CLASSIFIERS_MASK;
        CLASSIFIERS_MASK = (i | i2) | TYPE_ALIASES_MASK;
        i = FUNCTIONS_MASK;
        i2 |= i;
        int i3 = VARIABLES_MASK;
        VALUES_MASK = i2 | i3;
        CALLABLES_MASK = i | i3;
        Object fields = cls.getFields();
        String str = "T::class.java.fields";
        Intrinsics.checkNotNullExpressionValue(fields, str);
        Iterable arrayList = new ArrayList();
        int length = fields.length;
        int i4 = 0;
        while (true) {
            String str2 = "it";
            if (i4 >= length) {
                break;
            }
            Field field = fields[i4];
            Intrinsics.checkNotNullExpressionValue(field, str2);
            if (Modifier.isStatic(field.getModifiers())) {
                arrayList.add(field);
            }
            i4++;
        }
        fields = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            String str3 = "field.name";
            String str4 = "field";
            if (!it.hasNext()) {
                break;
            }
            Object maskToName;
            Field field2 = (Field) it.next();
            Object obj = field2.get(null);
            if (!(obj instanceof DescriptorKindFilter)) {
                obj = null;
            }
            DescriptorKindFilter descriptorKindFilter = (DescriptorKindFilter) obj;
            if (descriptorKindFilter != null) {
                int i5 = descriptorKindFilter.kindMask;
                Intrinsics.checkNotNullExpressionValue(field2, str4);
                String name = field2.getName();
                Intrinsics.checkNotNullExpressionValue(name, str3);
                maskToName = new MaskToName(i5, name);
            } else {
                maskToName = null;
            }
            if (maskToName != null) {
                fields.add(maskToName);
            }
        }
        DEBUG_PREDEFINED_FILTERS_MASK_NAMES = fields;
        Object fields2 = cls.getFields();
        Intrinsics.checkNotNullExpressionValue(fields2, str);
        Iterable arrayList2 = new ArrayList();
        for (Field field22 : fields2) {
            Intrinsics.checkNotNullExpressionValue(field22, str2);
            if (Modifier.isStatic(field22.getModifiers())) {
                arrayList2.add(field22);
            }
        }
        Iterable<Field> arrayList3 = new ArrayList();
        for (Object next : arrayList2) {
            Field field3 = (Field) next;
            Intrinsics.checkNotNullExpressionValue(field3, str2);
            if (Intrinsics.areEqual(field3.getType(), Integer.TYPE)) {
                arrayList3.add(next);
            }
        }
        fields = new ArrayList();
        for (Field field4 : arrayList3) {
            Object obj2 = field4.get(null);
            if (obj2 != null) {
                Object maskToName2;
                i3 = ((Integer) obj2).intValue();
                if ((i3 == ((-i3) & i3) ? 1 : null) != null) {
                    Intrinsics.checkNotNullExpressionValue(field4, str4);
                    str = field4.getName();
                    Intrinsics.checkNotNullExpressionValue(str, str3);
                    maskToName2 = new MaskToName(i3, str);
                } else {
                    maskToName2 = null;
                }
                if (maskToName2 != null) {
                    fields.add(maskToName2);
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
        }
        DEBUG_MASK_BIT_NAMES = fields;
    }
}
